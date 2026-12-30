#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Runtime-unpack 360 Jiagu VIP apps: launch app, dump RWX memory region, carve decrypted dexes."""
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

def read_mem(pid, addr, size, timeout=180):
    skip = addr // 4096
    cnt = size // 4096
    cmd = f"su -c 'dd if=/proc/{pid}/mem bs=4096 skip={skip} count={cnt} 2>/dev/null | base64'"
    p = subprocess.run(['adb', 'exec-out', cmd], stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=timeout)
    return base64.b64decode(p.stdout)

def carve_dexes(d, pkg):
    found = []
    pos = 0
    while True:
        i = d.find(b'dex\n', pos)
        if i < 0:
            break
        if i + 0x70 <= len(d) and re.match(rb'dex\n0\d\d\x00', d[i:i+8]):
            try:
                fs, hsz, endian = struct.unpack_from('<III', d, i + 0x20)
                cls = struct.unpack_from('<I', d, i + 0x60)[0]
                if hsz == 0x70 and endian == 0x12345678 and 0 < fs <= len(d) - i and cls > 0:
                    found.append((i, fs, cls))
            except Exception:
                pass
        pos = i + 1
    saved = []
    for idx, (off, fs, cls) in enumerate(found):
        outp = os.path.join(OUT, f'{pkg}__{idx}.dex')
        open(outp, 'wb').write(d[off:off+fs])
        saved.append((outp, fs, cls))
    return saved

def unpack(pkg):
    print('===', pkg, flush=True)
    # force-stop then launch
    adb(['shell', 'su', '-c', f'am force-stop {pkg}'])
    time.sleep(0.5)
    adb(['shell', 'su', '-c', f'monkey -p {pkg} -c android.intent.category.LAUNCHER 1'])
    pid = ''
    for _ in range(15):
        time.sleep(1.5)
        pid = get_pid(pkg)
        if pid:
            break
    if not pid:
        print('NO_PID', pkg, flush=True); return False
    print('pid', pid, flush=True)
    # wait for RWX dex region to appear
    saved = []
    for attempt in range(10):
        time.sleep(1.5)
        maps = adb(['shell', 'su', '-c', f'cat /proc/{pid}/maps']).splitlines()
        cands = []
        for l in maps:
            p = l.split()
            if len(p) < 2: continue
            perms = p[1]
            if 'rwx' not in perms: continue
            try:
                a, b = [int(x, 16) for x in p[0].split('-')]
            except Exception:
                continue
            sz = b - a
            name = ' '.join(p[5:]) if len(p) > 5 else ''
            if 1048576 <= sz <= 80 * 1048576 and 'dalvik' not in name and '.art' not in name:
                cands.append((a, sz, name))
        print('rwx candidates', [(hex(a), sz, n) for a, sz, n in cands], flush=True)
        for a, sz, name in cands:
            try:
                head = read_mem(pid, a, 4096, timeout=30)
            except Exception as e:
                print('head err', e, flush=True); continue
            if head[:4] != b'dex\n':
                continue
            print('dumping rwx', hex(a), sz, flush=True)
            data = read_mem(pid, a, sz, timeout=300)
            r = carve_dexes(data, pkg)
            print('carved', [(os.path.basename(x), fs, c) for x, fs, c in r], flush=True)
            if r:
                saved = r; break
        if saved:
            break
    adb(['shell', 'su', '-c', f'am force-stop {pkg}'])
    return bool(saved)

if __name__ == '__main__':
    pkgs = sys.argv[1:]
    for pkg in pkgs:
        try:
            unpack(pkg)
        except Exception as e:
            print('ERR', pkg, e, flush=True)
