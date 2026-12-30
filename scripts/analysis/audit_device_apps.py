#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Scan device_apks/ for commercial packers, encrypted assets and unusual native libraries."""
import os, glob, zipfile, re, json, collections

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
DEV = os.path.join(FULL, "device_apks")

MARKERS = {
    'SecNeo_梆梆': [b'com/secneo/apkwrapper', b'com.secneo.apkwrapper', b'libDexHelper', b'libdexvmp'],
    'NetEase_Yidun易盾': [b'com/netease/nis/wrapper', b'com.netease.nis.wrapper', b'libnesec', b'libnetmobsec', b'libpoison'],
    'Tencent_乐固': [b'com/tencent/StubShell', b'com.tencent.StubShell', b'libshella', b'libshellx', b'libshell-super'],
    'Qihoo_360加固': [b'com/qihoo/util', b'com.qihoo.util', b'libjiagu', b'libprotectClass'],
    'Alibaba_阿里加固': [b'com/ali/mobisecenhance', b'com.ali.mobisecenhance', b'libmobisec', b'libsgmain', b'com/alibaba/wireless/security'],
    'Baidu_百度加固': [b'com/baidu/protect', b'com.baidu.protect', b'libbaiduprotect'],
    'Ijiami_爱加密': [b'com/shell/sdk', b'com.shell.sdk', b'libexec.so', b'libexecmain'],
    'Bangcle_梆梆旧': [b'com/bangcle', b'com.bangcle', b'libsecexe', b'libsecmain'],
    'Naga_娜迦': [b'libchaosvmp', b'libddog', b'libfdog', b'com/nagain'],
    'Dingxiang_顶象': [b'libdxvmp', b'com/dingxiang'],
    'Tencent_Tinker热修': [b'com/tencent/tinker', b'com.tencent.tinker'],
    'XTC_SecurityGuard': [b'com/xtc/security', b'libxtcSecurity', b'libxtcResGuard'],
}
SKIP_ASSET_EXT = ('.png', '.jpg', '.jpeg', '.webp', '.gif', '.bmp', '.ttf', '.otf', '.mp3', '.mp4',
                  '.ogg', '.wav', '.aac', '.m4a', '.json', '.txt', '.xml', '.html', '.htm', '.js',
                  '.css', '.svg', '.ico', '.properties', '.lottie', '.webp')

def entropy(b):
    if not b: return 0.0
    c = collections.Counter(b); n = len(b)
    import math
    return -sum((v/n)*math.log2(v/n) for v in c.values())

out = []
for pdir in sorted(glob.glob(os.path.join(DEV, '*'))):
    if not os.path.isdir(pdir): continue
    pkg = os.path.basename(pdir)
    apks = sorted(glob.glob(os.path.join(pdir, '*.apk')))
    dex_n = 0; dex_bytes = 0; lib_n = 0; sigs = set(); susp = []
    all_dex = b''
    for apk in apks:
        try: z = zipfile.ZipFile(apk)
        except Exception as e:
            susp.append(f'badzip:{os.path.basename(apk)}'); continue
        for n in z.namelist():
            if re.match(r'classes\d*\.dex$', n):
                d = z.read(n); dex_n += 1; dex_bytes += len(d)
                if d[:4] != b'dex\n':
                    susp.append(f'nondex:{n}:{d[:8]!r}')
                all_dex += d[:4000000]  # cap scan per dex
            elif n.startswith('lib/') and n.endswith('.so'):
                lib_n += 1
                d = z.read(n)
                if d[:4] != b'\x7fELF':
                    if d[:2] == b'PK':
                        susp.append(f'zip-as-so:{n}')
                    elif len(d) == 0:
                        susp.append(f'empty-so:{n}')
                    else:
                        susp.append(f'nonelf-so:{n}:{len(d)}:{d[:8].hex()}')
                # high-entropy or tiny stub lib names
                base = os.path.basename(n)
                if re.search(r'(shell|jiagu|protect|dexhelper|dexvmp|mobisec|nesec|poison|sgmain|exec)', base, re.I):
                    susp.append(f'protect-so:{base}')
            elif n.startswith('assets/'):
                low = n.lower()
                if low.endswith(SKIP_ASSET_EXT): continue
                if any(k in low for k in ('.dex', '.jar', '.apk', '.zip', '.dat', '.bin', '.so', 'encrypt', 'secure', 'shell', 'payload', 'mainplugin', 'blank')):
                    info = z.getinfo(n)
                    if info.file_size > 100000 or low.endswith(('.dex', '.jar', '.apk', '.zip', '.so')):
                        d = z.read(n)[:8]
                        susp.append(f'asset:{n}:{info.file_size}:{d.hex()}')
    for name, pats in MARKERS.items():
        for p in pats:
            if p in all_dex:
                sigs.add(name)
                break
        else:
            continue
    out.append(dict(pkg=pkg, apks=len(apks), dex_n=dex_n, dex_mb=round(dex_bytes/1e6, 2), lib_n=lib_n,
                    packers=','.join(sorted(sigs)), suspicious=';'.join(susp[:12]),
                    susp_n=len(susp)))

with open(os.path.join(FULL, 'device_apps_audit.tsv'), 'w') as w:
    w.write('pkg\tapks\tdex_n\tdex_mb\tlib_n\tpackers\tsusp_n\tsuspicious\n')
    for r in out:
        w.write(f"{r['pkg']}\t{r['apks']}\t{r['dex_n']}\t{r['dex_mb']}\t{r['lib_n']}\t{r['packers']}\t{r['susp_n']}\t{r['suspicious']}\n")
print('apps', len(out), 'packers:', [(r['pkg'], r['packers']) for r in out if r['packers']])
print('apps with suspicious:', sum(1 for r in out if r['susp_n']))
for r in out:
    if r['susp_n']:
        print(r['pkg'], r['susp_n'], r['suspicious'][:300])
