#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Extract .so files from device_apks/ into so/device/<pkg>/<abi>/ and write so_device_index.tsv."""
import os, glob, zipfile, hashlib

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
SO_DIR = os.path.join(FULL, "so")
DEV = os.path.join(FULL, "device_apks")
os.makedirs(os.path.join(SO_DIR, 'device'), exist_ok=True)

rows = []
for pdir in sorted(glob.glob(os.path.join(DEV, '*'))):
    if not os.path.isdir(pdir):
        continue
    pkg = os.path.basename(pdir)
    # parse version from META if present (written by run_device_jadx.py, may not exist yet)
    ver = ''
    meta = os.path.join(FULL, 'apps', pkg, 'META.txt')
    if os.path.exists(meta):
        for l in open(meta, errors='replace'):
            if l.startswith('ver='):
                ver = l.strip().split('=', 1)[1]
    for apk in sorted(glob.glob(os.path.join(pdir, '*.apk'))):
        try:
            z = zipfile.ZipFile(apk)
        except Exception as e:
            print('ERR', apk, e, flush=True); continue
        for n in z.namelist():
            if n.endswith('.so') and (n.startswith('lib/') or n.startswith('assets/')):
                parts = n.split('/')
                abi = 'assets' if n.startswith('assets/') else (parts[1] if len(parts) > 2 else 'flat')
                so = parts[-1]
                dst_dir = os.path.join(SO_DIR, 'device', pkg, abi)
                os.makedirs(dst_dir, exist_ok=True)
                dst = os.path.join(dst_dir, so)
                data = z.read(n)
                if os.path.exists(dst):
                    old = open(dst, 'rb').read()
                    if old != data:
                        # disambiguate split apk duplicate name
                        stem = os.path.basename(apk)[:-4]
                        dst = os.path.join(dst_dir, f'{stem}__{so}')
                        so = os.path.basename(dst)
                        with open(dst, 'wb') as w:
                            w.write(data)
                else:
                    with open(dst, 'wb') as w:
                        w.write(data)
                rows.append(dict(group='device', app=pkg, pkg=pkg, ver=ver, abi=abi, so=so,
                                 path=os.path.relpath(dst, FULL), size=len(data),
                                 sha1=hashlib.sha1(data).hexdigest(), elf=data[:4] == b'\x7fELF'))

with open(os.path.join(SO_DIR, 'so_device_index.tsv'), 'w') as w:
    w.write("group\tapp\tpkg\tver\tabi\tso\tpath\tsize\tsha1\telf\n")
    for r in sorted(rows, key=lambda x: (x['app'], x['so'], x['abi'])):
        w.write("\t".join(str(r[k]) for k in ('group', 'app', 'pkg', 'ver', 'abi', 'so', 'path', 'size', 'sha1', 'elf')) + "\n")
print("device so extracted", len(rows), "unique names", len(set(r['so'] for r in rows)), "non-elf", sum(1 for r in rows if not r['elf']), flush=True)
