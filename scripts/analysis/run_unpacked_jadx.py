#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Decompile runtime-unpacked DEX files (360 Jiagu VIP / Tencent Legu) into apps/<pkg>."""
import os, re, glob, time, shutil, subprocess, zlib, hashlib, struct

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
UNPACKED = os.path.join(FULL, "unpacked")
APPS = os.path.join(FULL, "apps")
TMP = os.path.join(FULL, "_tmp")
LOGS = os.path.join(FULL, "logs")
DEV = os.path.join(FULL, "device_apks")
JADX = "/home/ashm/tools/jadx/bin/jadx"
AAPT = "/home/ashm/Android/Sdk/build-tools/36.0.0/aapt2"
STATUS = os.path.join(FULL, "device_decompile_status.tsv")

def fix_checksum(p):
    with open(p, 'r+b') as f:
        d = bytearray(f.read())
        if d[:4] != b'dex\n':
            return False
        d[12:32] = hashlib.sha1(bytes(d[32:])).digest()
        d[8:12] = struct.pack('<I', zlib.adler32(bytes(d[12:])) & 0xffffffff)
        f.seek(0); f.write(d); f.flush()
    return True

def java_count(src):
    return sum(1 for _ in glob.iglob(os.path.join(src, '**', '*.java'), recursive=True))

def ensure_meta(pkg):
    base = os.path.join(APPS, pkg)
    os.makedirs(base, exist_ok=True)
    apks = sorted(glob.glob(os.path.join(DEV, pkg, '*.apk')))
    base_apk = os.path.join(DEV, pkg, 'base.apk')
    if not os.path.exists(base_apk):
        base_apk = apks[0] if apks else ''
    if base_apk and not os.path.exists(os.path.join(base, 'badging.txt')):
        env = dict(os.environ); env['TMPDIR'] = TMP
        for name, args in [('badging.txt', ['dump', 'badging', base_apk]),
                           ('manifest.txt', ['dump', 'xmltree', '--file', 'AndroidManifest.xml', base_apk]),
                           ('permissions.txt', ['dump', 'permissions', base_apk])]:
            with open(os.path.join(base, name), 'wb') as w:
                subprocess.run([AAPT] + args, stdout=w, stderr=subprocess.DEVNULL, env=env)
        t = open(os.path.join(base, 'badging.txt'), errors='replace').read()
        m = re.search(r"versionName='([^']*)'", t)
        ver = m.group(1) if m else ''
        open(os.path.join(base, 'META.txt'), 'w').write(
            f"pkg={pkg}\nver={ver}\napk={os.path.basename(base_apk)}\nsource=device_apks/{pkg}\n")

def record_status(row):
    with open(STATUS, 'a') as f:
        f.write('\t'.join(str(x) for x in row) + '\n')

def process(pkg):
    dexes = sorted(glob.glob(os.path.join(UNPACKED, pkg + '__*.dex')))
    if not dexes:
        print('NO_DEX', pkg, flush=True); return
    base = os.path.join(APPS, pkg)
    ensure_meta(pkg)
    src = os.path.join(base, 'sources')
    shutil.rmtree(src, ignore_errors=True)
    tmp = os.path.join(TMP, 'unpacked_' + re.sub(r'[^A-Za-z0-9_.-]', '_', pkg))
    shutil.rmtree(tmp, ignore_errors=True); os.makedirs(tmp, exist_ok=True)
    copies = []
    for i, dp in enumerate(dexes):
        outp = os.path.join(tmp, f'classes{i}.dex')
        shutil.copyfile(dp, outp)
        fix_checksum(outp)
        copies.append(outp)
    logpath = os.path.join(LOGS, f'unpacked_{pkg}.log')
    t0 = time.time(); total_rc = 0
    with open(logpath, 'w') as lf:
        lf.write(f'### runtime-unpacked dexes for {pkg}: {[os.path.basename(x) for x in dexes]}\n'); lf.flush()
        for i, dp in enumerate(copies):
            env = dict(os.environ); env['JAVA_OPTS'] = '-Xmx1500m'; env['TMPDIR'] = TMP
            cmd = [JADX, '-j', '1', '--no-res', '--show-bad-code', '--no-inline-anonymous', '--no-inline-methods', '-d', base, dp]
            lf.write(f'### [{i+1}/{len(copies)}] classes{i}.dex {os.path.getsize(dp)/1e6:.1f}MB\n'); lf.flush()
            s0 = time.time(); rc = 0
            try:
                r = subprocess.run(cmd, env=env, stdout=lf, stderr=subprocess.STDOUT, timeout=2400)
                rc = r.returncode
            except subprocess.TimeoutExpired:
                lf.write('### TIMEOUT\n'); rc = 124
            except Exception as e:
                lf.write(f'### ERR {e}\n'); rc = 1
            lf.write(f'### exit={rc} t={time.time()-s0:.0f}s\n'); lf.flush()
            total_rc = total_rc or rc
            if java_count(src) == 0:
                lf.write('### no java produced\n'); lf.flush()
    secs = time.time() - t0
    jc = java_count(src)
    open(os.path.join(base, 'UNPACKED_SOURCE.txt'), 'w').write(
        f'pkg={pkg}\nunpacked_dex={[os.path.basename(x) for x in dexes]}\n'
        f'classes_total={sum(struct.unpack_from("<I", open(x,"rb").read(0x70), 0x60)[0] for x in dexes)}\n'
        f'note=runtime decrypted dex (360 Jiagu VIP RWX memory / Tencent Legu prodexdir firstLoad)\n')
    record_status((time.strftime('%F %T'), 'unpacked', pkg, len(dexes), f'{secs:.0f}', total_rc, jc))
    print(f'{time.strftime("%T")} UNPACKED_DONE {pkg} dex={len(dexes)} secs={secs:.0f} rc={total_rc} java={jc}', flush=True)
    if jc > 0:
        open(os.path.join(base, '.done'), 'w').write(str(jc))
    shutil.rmtree(tmp, ignore_errors=True)

if __name__ == '__main__':
    import sys
    if len(sys.argv) > 1:
        pkgs = sys.argv[1:]
    else:
        pkgs = sorted({os.path.basename(f).split('__')[0] for f in glob.glob(os.path.join(UNPACKED, '*.dex'))})
    for p in pkgs:
        if os.path.exists(os.path.join(APPS, p, 'UNPACKED_SOURCE.txt')) and os.path.exists(os.path.join(APPS, p, '.done')):
            print('SKIP_UNPACKED_DONE', p, flush=True)
            continue
        process(p)
    print('ALL_UNPACKED_DONE', flush=True)
