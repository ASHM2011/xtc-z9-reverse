#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
LOG=pull.log
DUMP=/data/local/tmp/dump_out

wait_adb() {
  local n=0
  while ! adb get-state </dev/null >/dev/null 2>&1; do
    echo "$(date +%T) adb offline, trying revive..." >> "$LOG"
    adb kill-server >/dev/null 2>&1
    sleep 1
    adb start-server >/dev/null 2>&1
    sleep 2
    if ! adb get-state </dev/null >/dev/null 2>&1; then
      echo 030911 | sudo -S -p '' sh -c 'echo 0 > /sys/bus/usb/devices/1-4/authorized 2>/dev/null; sleep 1; echo 1 > /sys/bus/usb/devices/1-4/authorized 2>/dev/null' >/dev/null 2>&1
      sleep 2
    fi
    n=$((n+1))
    [ $((n % 6)) -eq 0 ] && { echo "$(date +%T) still offline, need replug?" >> "$LOG"; sleep 10; }
  done
}

# pull single file with resume, verify against device md5
pull_file() {
  local remote=$1 localf=$2 want=$3
  while true; do
    local cur=$(stat -c%s "$localf" 2>/dev/null || echo 0)
    if [ "$cur" -gt 0 ]; then
      local hm=$(md5sum "$localf" | cut -d' ' -f1)
      if [ "$hm" = "$want" ]; then return 0; fi
    fi
    wait_adb
    local total=$(adb shell "stat -c %s $remote" </dev/null 2>/dev/null | tr -d '\r\n ')
    if [ -z "$total" ]; then sleep 2; continue; fi
    if [ "$cur" -gt "$total" ] || [ "$cur" -eq "$total" ]; then
      rm -f "$localf"; cur=0
    fi
    if [ "$cur" -lt "$total" ]; then
      echo "$(date +%T) pulling $remote from $cur/$total" >> "$LOG"
      timeout 300 adb exec-out "tail -c +$((cur+1)) $remote" </dev/null 2>/dev/null >> "$localf"
    fi
  done
}

wait_adb
adb shell 'for f in /data/local/tmp/dump_out/partitions/*.md5; do echo ${f##*/} $(cat $f); done' </dev/null 2>/dev/null | tr -d '\r' > device_md5s.txt

count=0
while read -r name size <&3; do
  [ "$name" = "userdata" ] && continue
  want=$(awk -v n="$name.md5" '$1==n{print $2}' device_md5s.txt)
  if [ -z "$want" ]; then echo "$(date +%T) MISSING md5 for $name" >> "$LOG"; continue; fi
  pull_file "$DUMP/partitions/$name.img" "partitions/$name.img" "$want"
  echo "$(cat partitions/$name.img | md5sum | cut -d' ' -f1)" > "partitions/$name.md5"
  echo "$(date +%T) PULLED $name md5=$want" >> "$LOG"
  count=$((count+1))
done 3< parts.list
echo "$(date +%T) PARTITIONS PULLED count=$count" >> "$LOG"

# wait for userdata gzip done on device
while true; do
  wait_adb
  doneflag=$(adb shell '[ -f /data/local/tmp/dump_out/userdata.gz.md5 ] && echo YES || echo NO' </dev/null 2>/dev/null | tr -d '\r\n ')
  [ "$doneflag" = "YES" ] && break
  echo "$(date +%T) waiting userdata gzip on device..." >> "$LOG"
  sleep 30
done
adb shell 'cat /data/local/tmp/dump_out/dump.log | tail -4' </dev/null 2>/dev/null | tr -d '\r' >> "$LOG"
UGZ_MD5=$(adb shell 'cat /data/local/tmp/dump_out/userdata.gz.md5' </dev/null 2>/dev/null | tr -d '\r\n ')
echo "$UGZ_MD5" > partitions/userdata.gz.md5
pull_file "$DUMP/userdata.img.gz" "userdata.img.gz" "$UGZ_MD5"
echo "$(date +%T) PULLED userdata.img.gz md5=$UGZ_MD5" >> "$LOG"
# wait for raw md5 pass on device (optional verification)
while true; do
  wait_adb
  doneflag=$(adb shell '[ -f /data/local/tmp/dump_out/userdata.raw.md5 ] && echo YES || echo NO' </dev/null 2>/dev/null | tr -d '\r\n ')
  [ "$doneflag" = "YES" ] && break
  echo "$(date +%T) waiting userdata raw md5 on device..." >> "$LOG"
  sleep 30
done
RAW_MD5=$(adb shell 'cat /data/local/tmp/dump_out/userdata.raw.md5' </dev/null 2>/dev/null | tr -d '\r\n ')
echo "$RAW_MD5" > userdata.raw.md5
echo "$(date +%T) ALL PULLED raw_md5=$RAW_MD5" >> "$LOG"
