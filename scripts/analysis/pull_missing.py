#!/usr/bin/env python3
"""Pull missing /data/app packages directly to host (never writes to device)."""
import os, re, subprocess, sys, time

ROOT = '/home/ashm/xtc-z9-dump-20261227/analysis/rev/full'
OUT = os.path.join(ROOT, 'device_apks')
LOG = os.path.join(ROOT, '_tmp', 'pull_missing.log')
TARGET_FILE = os.path.join(ROOT, '_tmp', 'missing_data_pkgs.txt')

def sh(args, timeout=120, binary=False):
    p = subprocess.run(args, stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=timeout)
    if p.returncode != 0:
        raise RuntimeError(f"{' '.join(args)}: {p.stderr.decode(errors='replace')[:300]}")
    return p.stdout if binary else p.stdout.decode(errors='replace')

def log(msg):
    line = f"[{time.strftime('%H:%M:%S')}] {msg}"
    print(line, flush=True)
    with open(LOG, 'a') as f:
        f.write(line + '\n')

def device_size(path):
    return int(sh(['adb', 'shell', 'su', '-c', f"stat -c %s '{path}'"]).strip())

def main():
    os.makedirs(OUT, exist_ok=True)
    os.makedirs(os.path.dirname(LOG), exist_ok=True)
    if not sh(['adb', 'devices']).strip().count('\tdevice'):
        log('ERROR: no adb device online')
        sys.exit(1)
    with open(TARGET_FILE) as f:
        pkgs = [l.strip().split('\t')[0] for l in f if l.strip()]
    log(f'start pull {len(pkgs)} packages -> {OUT}')
    manifest = []
    for i, pkg in enumerate(pkgs, 1):
        d = os.path.join(OUT, pkg)
        os.makedirs(d, exist_ok=True)
        try:
            paths = []
            out = sh(['adb', 'shell', 'pm', 'path', pkg]).strip().splitlines()
            for line in out:
                line = line.strip()
                if line.startswith('package:'):
                    p = line[len('package:'):]
                    if p.startswith('/data/app/'):
                        paths.append(p)
            if not paths:
                log(f'[{i}/{len(pkgs)}] {pkg}: NO DATA PATHS ({out[:2]})')
                continue
            saved = []
            for p in paths:
                name = os.path.basename(p)
                local = os.path.join(d, name)
                sz = device_size(p)
                if os.path.exists(local) and os.path.getsize(local) == sz:
                    saved.append((p, local, sz, 'cached'))
                    continue
                tmp = local + '.part'
                if os.path.exists(tmp):
                    os.remove(tmp)
                pr = subprocess.run(['adb', 'pull', p, tmp], stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=600)
                remote_md5 = sh(['adb', 'shell', 'su', '-c', f"md5sum '{p}'"]).split()[0].strip()
                local_md5 = sh(['md5sum', tmp]).split()[0].strip() if os.path.exists(tmp) else ''
                if pr.returncode != 0 or not os.path.exists(tmp) or os.path.getsize(tmp) != sz or local_md5 != remote_md5:
                    log(f'[{i}/{len(pkgs)}] {pkg}: FAIL {name} size {os.path.getsize(tmp) if os.path.exists(tmp) else -1}/{sz} md5 {local_md5}/{remote_md5} err={pr.stderr.decode(errors="replace")[:120]}')
                    try: os.remove(tmp)
                    except OSError: pass
                    continue
                os.replace(tmp, local)
                saved.append((p, local, sz, 'pulled'))
            if saved:
                with open(os.path.join(d, 'apk_paths.txt'), 'w') as f:
                    for p, local, sz, st in saved:
                        f.write(f'{p}\t{os.path.basename(local)}\t{sz}\t{st}\n')
                manifest.append((pkg, len(saved), sum(x[2] for x in saved)))
                log(f'[{i}/{len(pkgs)}] {pkg}: ok {len(saved)} apk(s), {sum(x[2] for x in saved)/1048576:.1f} MB')
            else:
                log(f'[{i}/{len(pkgs)}] {pkg}: NO APK SAVED')
        except Exception as e:
            log(f'[{i}/{len(pkgs)}] {pkg}: EXC {e}')
        time.sleep(0.05)
    with open(os.path.join(OUT, 'MANIFEST.tsv'), 'w') as f:
        for pkg, n, sz in manifest:
            f.write(f'{pkg}\t{n}\t{sz}\n')
    log(f'done: {len(manifest)}/{len(pkgs)} packages pulled')

if __name__ == '__main__':
    main()
