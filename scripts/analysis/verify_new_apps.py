#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""Verify plaintext decompilation of all 78 newly pulled device packages."""
import os, glob, re, csv

FULL = "/home/ashm/xtc-z9-dump-20261227/analysis/rev/full"
DEV = os.path.join(FULL, 'device_apks')
APPS = os.path.join(FULL, 'apps')
UNP = os.path.join(FULL, 'unpacked')
MARKERS = [b'JADX ERROR', b'Code decompiled incorrectly', b'Method not decompiled', b'Fallback']
rows = []
pkgs = sorted(d for d in os.listdir(DEV) if os.path.isdir(os.path.join(DEV, d)))
for pkg in pkgs:
    base = os.path.join(APPS, pkg)
    src = os.path.join(base, 'sources')
    files = glob.glob(os.path.join(src, '**', '*.java'), recursive=True)
    bad = 0; empty = 0; total_size = 0
    for f in files:
        total_size += os.path.getsize(f)
        try:
            b = open(f, 'rb').read()
        except Exception:
            continue
        if not b.strip():
            empty += 1
        if any(m in b for m in MARKERS):
            bad += 1
    nonjava = []
    for ext in ('*.smali', '*.class', '*.dex'):
        nonjava += glob.glob(os.path.join(src, '**', ext), recursive=True)
    up = sorted(glob.glob(os.path.join(UNP, pkg + '__*.dex')))
    src_kind = 'unpacked-dex' if up else 'apk-dex'
    done = os.path.exists(os.path.join(base, '.done'))
    rows.append(dict(pkg=pkg, source=src_kind, done=int(done), java=len(files), empty=empty,
                     marker_files=bad, nonjava=len(nonjava), size_mb=round(total_size/1048576, 2)))

with open(os.path.join(FULL, 'new_apps_verify.tsv'), 'w') as w:
    w.write('pkg\tsource\tdone\tjava\tempty\tmarker_files\tnonjava\tsize_mb\n')
    for r in rows:
        w.write('\t'.join(str(r[k]) for k in ('pkg','source','done','java','empty','marker_files','nonjava','size_mb')) + '\n')
print('pkgs', len(rows), 'done', sum(r['done'] for r in rows), 'java', sum(r['java'] for r in rows),
      'empty', sum(r['empty'] for r in rows), 'marker_files', sum(r['marker_files'] for r in rows),
      'nonjava', sum(r['nonjava'] for r in rows))
for r in rows:
    if not r['done'] or r['java'] == 0 or r['empty'] or r['nonjava']:
        print('ATTN', r)
print('top marker', sorted(rows, key=lambda x: -x['marker_files'])[:8])
