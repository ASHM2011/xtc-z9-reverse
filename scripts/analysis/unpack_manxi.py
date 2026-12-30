#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Runtime-unpack Manxi-shell apps (com.manxi.shell / com.mx.shell): dump big dalvik-DEX data ashmem regions."""
import os, subprocess, base64, struct, time, re, sys

FULL = "/home/ashm/xtc-z9-dump-20261227/analysis/rev/full"
OUT = os.path.join(FULL, 'unpacked')
os.makedirs(OUT, exist_ok=True)

def adb(args, timeout=60, binary=False):
    p = subprocess.run(['adb'] + args, stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=timeout)
    return p.stdout if binary else p.stdout.decode(errors='replace')

def get_pid(pkg):
    out = adb(['shell', 'su', '-c', f'pidof {pkg}']).strip()
    return out.split()[0] if out else ''

def read_mem(pid, addr, size, timeout=300):
    skip = addr // 4096
    cnt = size // 4096
    cmd = f"su -c 'dd if=/proc/{pid}/mem bs=4096 skip={skip} count={cnt} 2>/dev/null | base64'"
    p = subprocess.run(['adb', 'exec-out', cmd], stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=timeout)
    return base64.b64decode(p.stdout)

def carve(d, pkg, existing):
    found = []
    pos = 0; idx = len(existing)
    while True:
        i = d.find(b'dex\n', pos)
        if i < 0: break
        if i + 0x70 <= len(d) and re.match(rb'dex\n0\d\d\x00', d[i:i+8]):
            fs, hsz, endian = struct.unpack_from('<III', d, i + 0x20)
            if hsz == 0x70 and endian == 0x12345678 and 0 < fs <= len(d) - i:
                blk = d[i:i+fs]
                key = (fs, len(blk))
                # avoid duplicate
                if blk[:32] not in [e[:32] for e in existing]:
                    outp = os.path.join(OUT, f'{pkg}__{len(existing)}.dex')
                    open(outp, 'wb').write(blk)
                    existing.append(blk)
                    found.append((outp, fs))
        pos = i + 1
    return found

def unpack(pkg):
    print('===', pkg, flush=True)
    adb(['shell', 'su', '-c', f'am force-stop {pkg}'])
    time.sleep(0.5)
    adb(['shell', 'su', '-c', f'monkey -p {pkg} -c android.intent.category.LAUNCHER 1'])
    pid = ''
    for _ in range(15):
        time.sleep(1)
        pid = get_pid(pkg)
        if pid: break
    if not pid:
        print('NO_PID', flush=True); return False
    time.sleep(2)
    existing = []
    for attempt in range(6):
        maps = adb(['shell', 'su', '-c', f'cat /proc/{pid}/maps']).splitlines()
        cands = []
        for l in maps:
            p = l.split()
            if len(p) < 2 or 'dalvik-DEX data' not in l: continue
            a, b = [int(x, 16) for x in p[0].split('-')]
            sz = b - a
            if 200*1024 <= sz <= 64*1024*1024:
                cands.append((a, sz))
        print('big DEX data maps', [(hex(a), sz) for a, sz in cands], flush=True)
        for a, sz in cands:
            head = read_mem(pid, a, 4096, timeout=30)
            if head[:4] != b'dex\n': continue
            data = read_mem(pid, a, sz)
            r = carve(data, pkg, existing)
            print('carved', [(os.path.basename(x), fs) for x, fs in r], flush=True)
        if existing: break
        time.sleep(1.5)
    adb(['shell', 'su', '-c', f'am force-stop {pkg}'])
    return bool(existing)

if __name__ == '__main__':
    for pkg in sys.argv[1:]:
        try:
            unpack(pkg)
        except Exception as e:
            print('ERR', pkg, e, flush=True)
