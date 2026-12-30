#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Decompile APKs pulled from device (device_apks/) into apps/<pkg>/sources (serial, resumable)."""
import os, sys, re, time, glob, zipfile, subprocess, shutil, zlib, hashlib, struct

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
DEV = os.path.join(FULL, "device_apks")
APPS = os.path.join(FULL, "apps")
TMP = os.path.join(FULL, "_tmp")
LOGS = os.path.join(FULL, "logs")
JADX = "/home/ashm/tools/jadx/bin/jadx"
AAPT = "/home/ashm/Android/Sdk/build-tools/36.0.0/aapt2"
STATUS = os.path.join(FULL, "device_decompile_status.tsv")
os.makedirs(TMP, exist_ok=True)
os.makedirs(LOGS, exist_ok=True)

def fix_checksum(p):
    with open(p, 'r+b') as f:
        d = bytearray(f.read())
        if d[:4] != b'dex\n':
            return False
        # signature first (covers bytes[32:]), then checksum (covers bytes[12:])
        d[12:32] = hashlib.sha1(bytes(d[32:])).digest()
        d[8:12] = struct.pack('<I', zlib.adler32(bytes(d[12:])) & 0xffffffff)
        f.seek(0); f.write(d); f.flush()
    return True

def java_count(src):
    return sum(1 for _ in glob.iglob(os.path.join(src, '**', '*.java'), recursive=True))

def run_meta(pkg, base_apk, dname):
    base = os.path.join(APPS, dname)
    os.makedirs(base, exist_ok=True)
    env = dict(os.environ); env['TMPDIR'] = TMP
    badging = subprocess.run([AAPT, 'dump', 'badging', base_apk], stdout=subprocess.PIPE, stderr=subprocess.PIPE, env=env).stdout
    open(os.path.join(base, 'badging.txt'), 'wb').write(badging)
    manifest = subprocess.run([AAPT, 'dump', 'xmltree', '--file', 'AndroidManifest.xml', base_apk], stdout=subprocess.PIPE, stderr=subprocess.PIPE, env=env).stdout
    open(os.path.join(base, 'manifest.txt'), 'wb').write(manifest)
    perms = subprocess.run([AAPT, 'dump', 'permissions', base_apk], stdout=subprocess.PIPE, stderr=subprocess.PIPE, env=env).stdout
    open(os.path.join(base, 'permissions.txt'), 'wb').write(perms)
    t = badging.decode(errors='replace')
    ver = ''
    m = re.search(r"versionName='([^']*)'", t)
    if m: ver = m.group(1)
    open(os.path.join(base, 'META.txt'), 'w').write(
        f"pkg={pkg}\nver={ver}\napk={os.path.basename(base_apk)}\nsource=device_apks/{pkg}\n")

def extract_dexes(pkg, apks):
    """Return list of (dex_path, apk_name) in base-first order."""
    tmpdir = os.path.join(TMP, 'dev_' + re.sub(r'[^A-Za-z0-9_.-]', '_', pkg))
    shutil.rmtree(tmpdir, ignore_errors=True)
    os.makedirs(tmpdir, exist_ok=True)
    out = []
    ordered = sorted(apks, key=lambda a: (0 if os.path.basename(a) == 'base.apk' else 1, os.path.basename(a)))
    for apk in ordered:
        try:
            z = zipfile.ZipFile(apk)
        except Exception as e:
            print('BAD_ZIP', apk, e, flush=True)
            continue
        names = [n for n in z.namelist() if re.match(r'classes\d*\.dex$', n)]
        names.sort(key=lambda n: (0 if n == 'classes.dex' else 1, int(re.sub(r'\D', '', n) or 0)))
        stem = os.path.basename(apk)[:-4]
        for n in names:
            data = z.read(n)
            if data[:4] != b'dex\n':
                print('NON_DEX', pkg, apk, n, data[:8], flush=True)
                continue
            # only rename if multiple apks could collide
            fn = n if len(ordered) == 1 else f'{stem}__{n}'
            outp = os.path.join(tmpdir, fn)
            with open(outp, 'wb') as w:
                w.write(data)
            fix_checksum(outp)
            out.append(outp)
    return out, tmpdir

def jadx_one(inp, src, logf, timeout=1800):
    env = dict(os.environ); env['JAVA_OPTS'] = '-Xmx800m'; env['TMPDIR'] = TMP
    cmd = [JADX, '-j', '1', '--no-res', '--show-bad-code', '-d', src, inp]
    t0 = time.time()
    rc = 0
    try:
        r = subprocess.run(cmd, env=env, stdout=logf, stderr=subprocess.STDOUT, timeout=timeout)
        rc = r.returncode
    except subprocess.TimeoutExpired:
        logf.write('\n### TIMEOUT\n'); rc = 124
    except Exception as e:
        logf.write(f'\n### ERR {e}\n'); rc = 1
    logf.flush()
    return rc, time.time() - t0

def baksmali_fallback(dp, src, base_log, tag):
    smali = dp + '.smali'
    shutil.rmtree(smali, ignore_errors=True)
    env = dict(os.environ); env['TMPDIR'] = TMP
    cmd = ['java', '-Xmx800m', '-cp', '/home/ashm/tools/jadx/lib/*', 'org.jf.baksmali.Main', 'd', dp, '-o', smali]
    try:
        r = subprocess.run(cmd, env=env, stdout=base_log, stderr=subprocess.STDOUT, timeout=1200)
        base_log.write(f'\n### baksmali exit={r.returncode}\n'); base_log.flush()
        if r.returncode == 0 and os.path.isdir(smali):
            rc, secs = jadx_one(smali, src, base_log)
            base_log.write(f'### smali-jadx exit={rc} t={secs:.0f}s\n'); base_log.flush()
            return rc
    except Exception as e:
        base_log.write(f'\n### baksmali ERR {e}\n'); base_log.flush()
    return 1

def log_status(row):
    with open(STATUS, 'a') as f:
        f.write('\t'.join(str(x) for x in row) + '\n')

def main():
    only = set(sys.argv[1:])
    pkgs = []
    for d in sorted(os.listdir(DEV)):
        pdir = os.path.join(DEV, d)
        if not os.path.isdir(pdir):
            continue
        if only and d not in only:
            continue
        apks = sorted(glob.glob(os.path.join(pdir, '*.apk')))
        if not apks:
            continue
        apks = [a for a in apks if os.path.getsize(a) > 0]
        sz = sum(os.path.getsize(a) for a in apks)
        pkgs.append((sz, d, apks))
    pkgs.sort()
    print(f'DEVICE TASKS {len(pkgs)}', flush=True)
    if not os.path.exists(STATUS):
        open(STATUS, 'w').write('time\tkind\tkey\tdex_n\tsecs\texitcode\tjava\n')
    for sz, pkg, apks in pkgs:
        base = os.path.join(APPS, pkg)
        if os.path.exists(os.path.join(base, '.done')):
            print('SKIP_DONE', pkg, flush=True)
            continue
        base_apk = None
        for a in apks:
            if os.path.basename(a) == 'base.apk':
                base_apk = a; break
        if not base_apk:
            base_apk = apks[0]
        try:
            run_meta(pkg, base_apk, pkg)
        except Exception as e:
            print('META_ERR', pkg, e, flush=True)
        dexes, tmpdir = extract_dexes(pkg, apks)
        if not dexes:
            os.makedirs(base, exist_ok=True)
            open(os.path.join(base, 'NO_DEX.txt'), 'w').write(f'no classes*.dex in {len(apks)} apk(s)\n')
            log_status((time.strftime('%F %T'), 'device-nodex', pkg, 0, 0, 0, 0))
            print('NO_DEX', pkg, flush=True)
            continue
        src = os.path.join(base, 'sources')
        shutil.rmtree(src, ignore_errors=True)
        logpath = os.path.join(LOGS, f'dev_{pkg}.log')
        t0 = time.time()
        total_rc = 0
        with open(logpath, 'w') as lf:
            lf.write(f'### pkg={pkg} apks={[os.path.basename(a) for a in apks]} dexes={len(dexes)}\n'); lf.flush()
            for i, dp in enumerate(dexes):
                before = java_count(src)
                lf.write(f'### [{i+1}/{len(dexes)}] {os.path.basename(dp)} {os.path.getsize(dp)/1e6:.1f}MB\n'); lf.flush()
                rc, secs = jadx_one(dp, base, lf)
                after = java_count(src)
                lf.write(f'### exit={rc} t={secs:.0f}s java_delta={after-before}\n'); lf.flush()
                total_rc = total_rc or rc
                if after - before == 0:
                    lf.write('### fallback baksmali\n'); lf.flush()
                    brc = baksmali_fallback(dp, base, lf, pkg)
                    total_rc = total_rc or brc
                # cleanup dex and smali to keep tmp small
                try:
                    os.remove(dp)
                    shutil.rmtree(dp + '.smali', ignore_errors=True)
                except OSError:
                    pass
        secs = time.time() - t0
        jc = java_count(src)
        log_status((time.strftime('%F %T'), 'device', pkg, len(dexes), f'{secs:.0f}', total_rc, jc))
        print(f'{time.strftime("%T")} DONE {pkg} apks={len(apks)} dex={len(dexes)} secs={secs:.0f} rc={total_rc} java={jc}', flush=True)
        if jc > 0:
            open(os.path.join(base, '.done'), 'w').write(str(jc))
        shutil.rmtree(tmpdir, ignore_errors=True)
    print('ALL_DEVICE_DONE', flush=True)

if __name__ == '__main__':
    main()
