#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
JADX=/home/ashm/tools/jadx/bin/jadx
LOG=analysis/rev/sys/fix.log
: > "$LOG"
for d in analysis/rev/sys/*/; do
  name=$(basename "$d")
  [ -d "$d/dex" ] || continue
  java=$(find "/tmp/sysrev/$name/sources" -name '*.java' 2>/dev/null | wc -l)
  if [ "$java" -gt 0 ]; then continue; fi
  python3 - "$d/dex" <<'PY'
import sys, glob, zlib, hashlib, struct, os
for p in sorted(glob.glob(os.path.join(sys.argv[1], '*.dex'))):
    with open(p, 'r+b') as f:
        d = bytearray(f.read())
        d[8:12] = struct.pack('<I', zlib.adler32(bytes(d[12:])) & 0xffffffff)
        d[12:32] = hashlib.sha1(bytes(d[32:])).digest()
        f.seek(0); f.write(d); f.flush()
PY
  rm -rf "/tmp/sysrev/$name"
  JAVA_OPTS="-Xmx768m" "$JADX" -j 2 --no-res --show-bad-code -d "/tmp/sysrev/$name" "$d"/dex/classes*.dex > "$d/jadx.log" 2>&1
  java=$(find "/tmp/sysrev/$name/sources" -name '*.java' 2>/dev/null | wc -l)
  grep -rlE 'getInstalledPackages|getInstalledApplications|Runtime\.getRuntime|ProcessBuilder|/system/bin/su|screencap|root' "/tmp/sysrev/$name/sources" --include='*.java' 2>/dev/null | sed "s#/tmp/sysrev/$name/sources/##" | head -25 > "$d/interesting_classes.txt" 2>/dev/null
  echo "$(date +%T) FIXED $name java=$java" >> "$LOG"
done
echo "$(date +%T) FIX DONE" >> "$LOG"
