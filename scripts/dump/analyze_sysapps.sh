#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
IMG_SYS=analysis/system_fixed.img
IMG_VENDOR=partitions/vendor.img
BASE=analysis/rev/sys
AAPT=/home/ashm/Android/Sdk/build-tools/36.0.0/aapt2
JADX=/home/ashm/tools/jadx/bin/jadx
mkdir -p "$BASE" /tmp/sysrev
LOG=$BASE/pipeline.log
: > "$LOG"

# name:img:image-path
APPS="
XTCSysAgent:sys:/app/XTCSysAgent
AppQualitySupervisor:sys:/app/AppQualitySupervisor
XTCSystemUI:sys:/priv-app/XTCSystemUI
XtcInCallUI:sys:/priv-app/XtcInCallUI
XTCMessage:sys:/app/XTCMessage
XTCAlbum:sys:/app/XTCAlbum
XTCCamera:sys:/app/XTCCamera
XTCDatacenter:sys:/app/XTCDatacenter
XTCLauncher:sys:/app/XTCLauncher
XTCSetting:sys:/app/XTCSetting
XTCSystemUpdate:sys:/app/XTCSystemUpdate
XTCVideoChat:sys:/app/XTCVideoChat
XTCAppUpdate:sys:/app/XTCAppUpdate
XTCMmiTest:sys:/app/XTCMmiTest
XTCSelfTest:sys:/app/XTCSelfTest
XTCValidationTest:sys:/app/XTCValidationTest
XTCAlarmClock:sys:/vital-app/XTCAlarmClock
XTCBleAddFriends:sys:/vital-app/XTCBleAddFriends
XTCCardPack:sys:/vital-app/XTCCardPack
XTCFunPhoto:sys:/vital-app/XTCFunPhoto
XTCHealthCheck:sys:/vital-app/XTCHealthCheck
XTCIntelligentIdentify:sys:/vital-app/XTCIntelligentIdentify
XTCMigration:sys:/vital-app/XTCMigration
XTCMoment:sys:/vital-app/XTCMoment
XTCMotion:sys:/vital-app/XTCMotion
XTCPersonalCenter:sys:/vital-app/XTCPersonalCenter
XTCPhotoLearn:sys:/vital-app/XTCPhotoLearn
XTCSport:sys:/vital-app/XTCSport
XTCTheme:sys:/vital-app/XTCTheme
XTCTimeManager:sys:/vital-app/XTCTimeManager
XTCTimeMemory:sys:/vital-app/XTCTimeMemory
XTCVAssistant:sys:/vital-app/XTCVAssistant
XTCWeather:sys:/vital-app/XTCWeather
XTCWeichat:sys:/vital-app/XTCWeichat
XTCCloudService:vendor:/app/XTCCloudService
"

for line in $APPS; do
  name=$(echo "$line" | cut -d: -f1)
  tag=$(echo "$line" | cut -d: -f2)
  path=$(echo "$line" | cut -d: -f3-)
  if [ "$tag" = "vendor" ]; then img="$IMG_VENDOR"; else img="$IMG_SYS"; fi
  dir="$BASE/$name"
  echo "$(date +%T) === $name ===" >> "$LOG"
  rm -rf "$dir"
  mkdir -p "$dir"
  debugfs -R "rdump $path $dir" "$img" >/dev/null 2>&1
  apk=$(find "$dir" -name '*.apk' | head -1)
  if [ -z "$apk" ]; then echo "NO_APK $name" >> "$LOG"; continue; fi
  "$AAPT" dump badging "$apk" > "$dir/badging.txt" 2>/dev/null
  "$AAPT" dump permissions "$apk" > "$dir/permissions.txt" 2>/dev/null
  "$AAPT" dump xmltree "$apk" --file AndroidManifest.xml > "$dir/manifest.txt" 2>/dev/null
  dexdir="$dir/dex"
  mkdir -p "$dexdir"
  if unzip -Z1 "$apk" 2>/dev/null | grep -qE '^classes[0-9]*\.dex$'; then
    unzip -o -q "$apk" 'classes*.dex' -d "$dexdir" >/dev/null 2>&1
    echo "DEX_FROM_APK $name" >> "$LOG"
  else
    vdex=$(find "$dir" -name '*.vdex' | head -1)
    if [ -z "$vdex" ]; then echo "NO_DEX $name" >> "$LOG"; continue; fi
    python3 - "$vdex" "$dexdir" <<'PY'
import sys, struct, zlib, hashlib, os
d=open(sys.argv[1],'rb').read(); outdir=sys.argv[2]
offs=[]; i=0
while True:
    i=d.find(b'dex\n03', i)
    if i<0: break
    offs.append(i); i+=4
for k,o in enumerate(offs,1):
    size=struct.unpack('<I', d[o+32:o+36])[0]
    if size<=0 or o+size>len(d): continue
    b=bytearray(d[o:o+size])
    b[8:12]=struct.pack('<I', zlib.adler32(bytes(b[12:])) & 0xffffffff)
    b[12:32]=hashlib.sha1(bytes(b[32:])).digest()
    open(os.path.join(outdir, f'classes{k}.dex'),'wb').write(b)
PY
    echo "DEX_FROM_VDEX $name" >> "$LOG"
  fi
  cat "$dexdir"/classes*.dex > /tmp/sysrev/_all.bin 2>/dev/null
  strings -n 8 /tmp/sysrev/_all.bin | grep -aoE 'https?://[a-zA-Z0-9./_?=&%~:+@#-]+' | sort -u > "$dir/urls.txt"
  strings -n 8 /tmp/sysrev/_all.bin | grep -aoE '[a-z0-9.-]+\.(com|cn|net|org|im|io)/?' | sort | uniq -c | sort -rn | head -25 > "$dir/domains.txt"
  strings -n 8 /tmp/sysrev/_all.bin | grep -aiE 'root|/system/bin/su|Runtime|exec\(|screencap|screenshot|keylog|accessibility|force.?stop|pm clear|shell|cloud|policy|forbid|command|directive|upload|imei|imsi|getDeviceId|getSubscriberId|contacts|calllog|sms|location|record|camera|adb' | sort -u | head -120 > "$dir/keywords.txt"
  rm -f /tmp/sysrev/_all.bin
  JAVA_OPTS="-Xmx768m" "$JADX" -j 2 --no-res --show-bad-code -d "/tmp/sysrev/$name" "$dexdir"/classes*.dex > "$dir/jadx.log" 2>&1
  if [ -d "/tmp/sysrev/$name/sources" ]; then
    grep -rlE 'getInstalledPackages|getInstalledApplications|Runtime\.getRuntime|ProcessBuilder|/system/bin/su|screencap|root' "/tmp/sysrev/$name/sources" --include='*.java' 2>/dev/null | sed "s#/tmp/sysrev/$name/sources/##" | head -25 > "$dir/interesting_classes.txt"
  fi
  echo "$(date +%T) DONE $name apk=$(stat -c%s "$apk") dex=$(ls "$dexdir" | wc -l) java=$(find "/tmp/sysrev/$name/sources" -name '*.java' 2>/dev/null | wc -l)" >> "$LOG"
done
echo "$(date +%T) PIPELINE DONE" >> "$LOG"
