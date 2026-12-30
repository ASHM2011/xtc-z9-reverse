#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Batch decompile ALL system apps + carved APKs to java sources (resumable, serial)."""
import os, sys, glob, re, time, json, zipfile, subprocess, shutil, zlib, hashlib, struct

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
SYS_SRC = os.path.join(ROOT, "analysis/rev/sys")
CARVED = os.path.join(ROOT, "analysis/carved_ud")
JADX = "/home/ashm/tools/jadx/bin/jadx"
TMP = os.path.join(FULL, "_tmp")
os.makedirs(TMP, exist_ok=True)
os.makedirs(os.path.join(FULL, "logs"), exist_ok=True)
STATUS = os.path.join(FULL, "decompile_status.tsv")

EXISTING = {"AppQualitySupervisor", "XTCAlarmClock", "XTCBleAddFriends", "XTCCloudService", "XTCFunPhoto",
            "XTCMmiTest", "XTCPersonalCenter", "XTCPhotoLearn", "XTCSelfTest", "XTCSport", "XTCSysAgent",
            "XTCValidationTest", "XTCAlbum"}
REDO = {"XTCFunPhoto", "XTCAlarmClock", "XTCCloudService", "XTCPersonalCenter"}  # earlier runs were partial/OOM

def fix_checksum(p):
    with open(p, 'r+b') as f:
        d = bytearray(f.read())
        if d[:4] != b'dex\n':
            return False
        d[8:12] = struct.pack('<I', zlib.adler32(bytes(d[12:])) & 0xffffffff)
        d[12:32] = hashlib.sha1(bytes(d[32:])).digest()
        f.seek(0); f.write(d); f.flush()
    return True

def java_count(src):
    return sum(1 for _ in glob.iglob(os.path.join(src, '**', '*.java'), recursive=True))

def run_jadx(dex_paths, outdir, logpath):
    t0 = time.time()
    with open(logpath, 'w') as lf:
        for i, dp in enumerate(dex_paths):
            if dp.endswith('.dex') and not dp.startswith(('classes', os.path.join(TMP, ''))):
                pass
            # fix checksum for sys dex before loading
            if '/analysis/rev/sys/' in dp or dp.startswith(SYS_SRC):
                fix_checksum(dp)
            env = dict(os.environ)
            env['JAVA_OPTS'] = '-Xmx800m'
            env['TMPDIR'] = TMP
            cmd = [JADX, '-j', '1', '--no-res', '--show-bad-code', '-d', outdir, dp]
            lf.write(f"### [{i+1}/{len(dex_paths)}] {dp}\n"); lf.flush()
            try:
                r = subprocess.run(cmd, env=env, stdout=lf, stderr=subprocess.STDOUT, timeout=1500)
                lf.write(f"### exit={r.returncode} t={time.time()-t0:.0f}s\n"); lf.flush()
            except subprocess.TimeoutExpired:
                lf.write("### TIMEOUT\n"); lf.flush()
            except Exception as e:
                lf.write(f"### ERR {e}\n"); lf.flush()
    return time.time() - t0

def log_status(kind, key, dex_n, secs, exitcode, jc):
    with open(STATUS, 'a') as f:
        f.write(f"{time.strftime('%F %T')}\t{kind}\t{key}\t{dex_n}\t{secs:.0f}\t{exitcode}\t{jc}\n")

def main():
    # 1) mark already-existing sources done (except redo set)
    for d in sorted(os.listdir(os.path.join(FULL, 'sys'))):
        base = os.path.join(FULL, 'sys', d)
        src = os.path.join(base, 'sources')
        if d == 'XTCService':
            if not os.path.exists(os.path.join(base, '.done')):
                open(os.path.join(base, '.done'), 'w').write(str(java_count(src)))
            continue
        if d in EXISTING and d not in REDO:
            if not os.path.exists(os.path.join(base, '.done')) and os.path.isdir(src):
                open(os.path.join(base, '.done'), 'w').write(str(java_count(src)))
    # 2) build tasks
    tasks = []  # (size_mb, kind, key, payload dict)
    for d in sorted(os.listdir(SYS_SRC)):
        if not os.path.isdir(os.path.join(SYS_SRC, d)):
            continue
        if d in EXISTING and d not in REDO:
            continue
        dexs = sorted(glob.glob(os.path.join(SYS_SRC, d, 'dex', 'classes*.dex')))
        if not dexs:
            continue
        out = os.path.join(FULL, 'sys', d, 'sources')
        if os.path.exists(os.path.join(FULL, 'sys', d, '.done')) and d != 'XTCAlbum':
            continue  # XTCAlbum sources exist but no .done yet -> will mark below
        size = sum(os.path.getsize(x) for x in dexs) / 1e6
        tasks.append((size, 'sys', d, dict(dexs=dexs, out=out, log=os.path.join(FULL, 'logs', f'sys_{d}.log'))))
    # apk tasks
    seen = {}
    entries = []
    for l in open(os.path.join(CARVED, 'pkgs.txt')):
        p = [x.strip() for x in l.strip().split('|')]
        if len(p) < 3 or not p[0].endswith('.apk'):
            continue
        fn, pkg, ver = p
        seen.setdefault(pkg, []).append(fn)
    used_dirs = set()
    done_pairs = set()
    for l in open(os.path.join(CARVED, 'pkgs.txt')):
        p = [x.strip() for x in l.strip().split('|')]
        if len(p) < 3 or not p[0].endswith('.apk'):
            continue
        fn, pkg, ver = p
        if (pkg, ver) in done_pairs:
            continue
        done_pairs.add((pkg, ver))
        dname = pkg
        if len(seen[pkg]) > 1:
            dname = pkg + '__' + ver
        dname = re.sub(r'[^A-Za-z0-9_.@-]', '_', dname)
        base = os.path.join(FULL, 'apps', dname)
        if os.path.exists(os.path.join(base, '.done')):
            continue
        apk = os.path.join(CARVED, fn)
        z = zipfile.ZipFile(apk)
        dexs = [n for n in z.namelist() if re.match(r'classes\d*\.dex$', n)]
        if not dexs:
            os.makedirs(base, exist_ok=True)
            open(os.path.join(base, 'NO_DEX.txt'), 'w').write(f"{fn} {pkg} {ver} has no classes*.dex\n")
            log_status('apk-nodex', dname, 0, 0, 0, 0)
            continue
        sz = sum(z.getinfo(n).file_size for n in dexs) / 1e6
        tasks.append((sz, 'apk', dname, dict(apk=apk, fn=fn, pkg=pkg, ver=ver, dexs=dexs,
                                             out=os.path.join(base, 'sources'),
                                             log=os.path.join(FULL, 'logs', f'apk_{dname}.log'))))
    tasks.sort(key=lambda x: x[0])
    print(f"TASKS {len(tasks)}", flush=True)
    for size, kind, key, pl in tasks:
        base = os.path.join(FULL, 'sys' if kind == 'sys' else 'apps', key)
        os.makedirs(base, exist_ok=True)
        src = pl['out']
        if os.path.isdir(src) and java_count(src) > 0 and kind == 'apk':
            # keep partial? remove stale to redo cleanly
            pass
        if kind == 'apk':
            dex_paths = []
        else:
            dex_paths = list(pl.get('dexs'))
        tmpdir = None
        if kind == 'apk':
            tmpdir = os.path.join(TMP, key)
            shutil.rmtree(tmpdir, ignore_errors=True)
            os.makedirs(tmpdir, exist_ok=True)
            with zipfile.ZipFile(pl['apk']) as z:
                names = sorted(pl['dexs'], key=lambda n: (0 if n == 'classes.dex' else 1, int(re.sub(r'\D', '', n) or 0)))
                for n in names:
                    outp = os.path.join(tmpdir, n)
                    with open(outp, 'wb') as w:
                        w.write(z.read(n))
                    dex_paths.append(outp)
            open(os.path.join(base, 'META.txt'), 'w').write(
                f"pkg={pl['pkg']}\nver={pl['ver']}\napk={pl['fn']}\npkg_from_badging={pl['pkg']}\n")
        if os.path.exists(os.path.join(base, '.done')):
            continue
        shutil.rmtree(src, ignore_errors=True)
        t0 = time.time()
        logpath = pl['log']
        total_secs = 0
        with open(logpath, 'w') as lf:
            for i, dp in enumerate(dex_paths):
                if kind == 'sys':
                    fix_checksum(dp)
                env = dict(os.environ); env['JAVA_OPTS'] = '-Xmx800m'; env['TMPDIR'] = TMP
                cmd = [JADX, '-j', '1', '--no-res', '--show-bad-code', '-d', src, dp]
                lf.write(f"### [{i+1}/{len(dex_paths)}] {os.path.basename(dp)} {os.path.getsize(dp)/1e6:.1f}MB\n"); lf.flush()
                s0 = time.time()
                rc = 0
                try:
                    r = subprocess.run(cmd, env=env, stdout=lf, stderr=subprocess.STDOUT, timeout=1500)
                    rc = r.returncode
                except subprocess.TimeoutExpired:
                    lf.write("### TIMEOUT\n"); rc = 124
                except Exception as e:
                    lf.write(f"### ERR {e}\n"); rc = 1
                lf.write(f"### exit={rc} t={time.time()-s0:.0f}s\n"); lf.flush()
        secs = time.time() - t0
        jc = java_count(src)
        msg = f"{time.strftime('%T')} DONE {kind} {key} size={size:.1f}MB dex={len(dex_paths)} secs={secs:.0f} rc={rc} java={jc}"
        print(msg, flush=True)
        log_status(kind, key, len(dex_paths), secs, rc, jc)
        if jc > 0:
            open(os.path.join(base, '.done'), 'w').write(str(jc))
        if tmpdir:
            shutil.rmtree(tmpdir, ignore_errors=True)
    print("ALL_DONE", flush=True)

if __name__ == '__main__':
    main()
