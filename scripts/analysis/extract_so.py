#!/usr/bin/env python3
# -*- coding: utf-8 -*-
import os, re, glob, zipfile, hashlib, shutil, json

ROOT = "/home/ashm/xtc-z9-dump-20261227"
FULL = os.path.join(ROOT, "analysis/rev/full")
SO_DIR = os.path.join(FULL, "so")
CARVED = os.path.join(ROOT, "analysis/carved_ud")
os.makedirs(SO_DIR, exist_ok=True)

rows = []

def add_apk(group, app, pkg, ver, apk):
    try:
        z = zipfile.ZipFile(apk)
    except Exception as e:
        print("ERR", apk, e); return
    outbase = os.path.join(SO_DIR, group, app)
    for n in z.namelist():
        if n.startswith('lib/') and n.endswith('.so'):
            parts = n.split('/')
            abi = parts[1] if len(parts) > 2 else 'flat'
            so = parts[-1]
            dst_dir = os.path.join(outbase, abi)
            os.makedirs(dst_dir, exist_ok=True)
            dst = os.path.join(dst_dir, so)
            data = z.read(n)
            with open(dst, 'wb') as w:
                w.write(data)
            rows.append(dict(group=group, app=app, pkg=pkg, ver=ver, abi=abi, so=so,
                             path=os.path.relpath(dst, FULL), size=len(data),
                             sha1=hashlib.sha1(data).hexdigest(), elf=data[:4] == b'\x7fELF'))

# system apps
sys_apks = sorted(glob.glob(os.path.join(ROOT, 'analysis/rev/sys/*/*/*.apk')))
for apk in sys_apks:
    app = apk.split('/')[-3]
    pkg = ver = ''
    bf = os.path.join(ROOT, 'analysis/rev/sys', app, 'badging.txt')
    if os.path.exists(bf):
        t = open(bf, errors='replace').read()
        m = re.search(r"^package: name='([^']*)'.*?versionName='([^']*)'", t, re.M)
        if m:
            pkg, ver = m.group(1), m.group(2)
    add_apk('sys', app, pkg, ver, apk)
# XTCService
xws = os.path.join(ROOT, 'analysis/rev/xws/XTCService/XTCService.apk')
if os.path.exists(xws):
    add_apk('sys', 'XTCService', 'com.xtc.xws', '11.3.17', xws)

# carved APKs: map pkg/ver -> apk from pkgs.txt, naming same as full/apps dirs
seen = {}
rows_pk = []
for l in open(os.path.join(CARVED, 'pkgs.txt')):
    p = [x.strip() for x in l.strip().split('|')]
    if len(p) < 3 or not p[0].endswith('.apk'):
        continue
    rows_pk.append(p)
    seen.setdefault(p[1], []).append(p[0])
done = set()
for fn, pkg, ver in rows_pk:
    if (pkg, ver) in done:
        continue
    done.add((pkg, ver))
    dname = pkg if len(seen[pkg]) == 1 else pkg + '__' + ver
    dname = re.sub(r'[^A-Za-z0-9_.@-]', '_', dname)
    add_apk('apps', dname, pkg, ver, os.path.join(CARVED, fn))

with open(os.path.join(SO_DIR, 'so_index.tsv'), 'w') as w:
    w.write("group\tapp\tpkg\tver\tabi\tso\tpath\tsize\tsha1\telf\n")
    for r in sorted(rows, key=lambda x: (x['group'], x['app'], x['so'], x['abi'])):
        w.write("\t".join(str(r[k]) for k in ('group', 'app', 'pkg', 'ver', 'abi', 'so', 'path', 'size', 'sha1', 'elf')) + "\n")
print("extracted", len(rows), "so files;", len(set(r['so'] for r in rows)), "unique names; non-elf:", sum(1 for r in rows if not r['elf']))
