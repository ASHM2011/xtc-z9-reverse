#!/usr/bin/env python3
# -*- coding: utf-8 -*-
import os, struct, math, re, collections, json

FULL = "/home/ashm/xtc-z9-dump-20261227/analysis/rev/full"
SO = os.path.join(FULL, 'so')
rows = []
for fn in ('so_index.tsv', 'so_device_index.tsv'):
    fp = os.path.join(SO, fn)
    if not os.path.exists(fp):
        continue
    for l in open(fp):
        if l.startswith('group\t'):
            continue
        p = l.rstrip('\n').split('\t')
        rows.append(dict(zip(['group','app','pkg','ver','abi','so','path','size','sha1','elf'], p)))

def entropy(b):
    if not b:
        return 0.0
    c = collections.Counter(b)
    n = len(b)
    return -sum((v/n) * math.log2(v/n) for v in c.values())

PROTECT_RE = re.compile(r'(nesec|netmobsec|poison|patcher|sgmain|mobisec|jiagu|shell|dexhelper|dexvmp|protect|tersafe|msaoaid|exec\.so|nefilter|fpGenerate|NCMSDK|nesdk|nefpr)', re.I)

def elf_sections(data):
    if len(data) < 52 or data[:4] != b'\x7fELF':
        return None
    cls = data[4]
    try:
        if cls == 1:  # ELF32
            e_shoff = struct.unpack_from('<I', data, 0x20)[0]
            e_shentsize, e_shnum, e_shstrndx = struct.unpack_from('<HHH', data, 0x2E)
            def sh(i):
                return struct.unpack_from('<IIIIIIIIII', data, e_shoff + i*e_shentsize)
            def sh32(i):
                return struct.unpack_from('<IIIIIIIIII', data, e_shoff + i*e_shentsize)[:6]
        elif cls == 2:  # ELF64
            e_shoff = struct.unpack_from('<Q', data, 0x28)[0]
            e_shentsize, e_shnum, e_shstrndx = struct.unpack_from('<HHH', data, 0x3A)
            def sh32(i):
                f = struct.unpack_from('<IIQQQQIIQQ', data, e_shoff + i*e_shentsize)
                return (f[0], f[1], f[4], f[5], f[6], f[9])
        else:
            return None
    except Exception:
        return None
    secs = {}
    try:
        shstr = None
        strtab = b''
        for i in range(e_shnum):
            nm, typ, flags, addr, off, size = sh32(i)
            if i == e_shstrndx:
                strtab = data[off:off+size]
                break
        out = {}
        for i in range(e_shnum):
            nm, typ, flags, addr, off, size = sh32(i)
            if i == e_shstrndx:
                continue
            if not strtab:
                continue
            e = strtab.find(b'\x00', nm)
            sname = strtab[nm:e].decode('latin1') if e > nm else ''
            if sname in ('.rodata', '.text', '.data', '.data.rel.ro', '.dynstr', '.dynsym', '.init_array'):
                out[sname] = (off, size)
        return out
    except Exception:
        return None

out_rows = []
for r in sorted(rows, key=lambda x: (x['group'], x['app'], x['so'], x['abi'])):
    p = os.path.join(FULL, r['path'])
    data = open(p, 'rb').read() if os.path.exists(p) else b''
    flags = []
    if not data:
        flags.append('EMPTY')
        ent_f = ent_r = 0.0
    elif data[:4] != b'\x7fELF':
        if data[:2] == b'PK':
            flags.append('ZIP_AS_SO')
        elif data[:4] == b'MLSD' or 'vad' in r['so'] or r['so'].endswith('.dat.so'):
            flags.append('MODEL_DATA')
        else:
            flags.append('NON_ELF')
        ent_f = entropy(data); ent_r = 0.0
    else:
        secs = elf_sections(data)
        ent_f = entropy(data)
        ro = secs.get('.rodata') if secs else None
        ent_r = entropy(data[ro[0]:ro[0]+ro[1]]) if ro and ro[1] > 0 else 0.0
        secnames = ','.join(secs.keys()) if secs else ''
        if not secs:
            flags.append('NO_SECS')
        # suspicious encrypted .rodata
        if ro and ro[1] > 4096 and ent_r > 7.3:
            flags.append('HIGH_ENT_RODATA')
        if b'UPX!' in data[:0x1000] or b'UPX0' in data[:0x1000]:
            flags.append('UPX')
    if PROTECT_RE.search(r['so']):
        flags.append('PROTECT_NAME')
    out_rows.append(dict(r, flags=','.join(flags), ent_f=round(ent_f, 2), ent_ro=round(ent_r, 2)))

with open(os.path.join(SO, 'so_audit.tsv'), 'w') as w:
    w.write("group\tapp\tabi\tso\tsize\telf\tent_f\tent_ro\tflags\n")
    for r in out_rows:
        w.write(f"{r['group']}\t{r['app']}\t{r['abi']}\t{r['so']}\t{r['size']}\t{r['elf']}\t{r['ent_f']}\t{r['ent_ro']}\t{r['flags']}\n")

from collections import Counter
print("total", len(out_rows), "flags:", Counter(f for r in out_rows for f in (r['flags'].split(',') if r['flags'] else [])))
print("HIGH_ENT_RODATA:", [(r['app'], r['so'], r['ent_ro']) for r in out_rows if 'HIGH_ENT_RODATA' in r['flags']][:30])
print("NON_ELF non-empty:", [(r['app'], r['so'], r['size'], r['flags']) for r in out_rows if r['flags'] and 'EMPTY' not in r['flags'] and not r['elf']][:30])
