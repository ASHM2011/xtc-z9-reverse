#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
LOG=stream.log
DEV=/dev/block/mmcblk0p57
TOTAL=27782520320
CHUNK=536870912
OUT=userdata.img
FIFO=/data/local/tmp/f
CPX=/data/local/tmp/dump_range.dex

wait_adb() {
  while ! adb get-state </dev/null >/dev/null 2>&1; do
    echo "$(date +%T) adb offline, reviving..." >> "$LOG"
    adb kill-server >/dev/null 2>&1
    sleep 1
    adb start-server >/dev/null 2>&1
    sleep 2
    if ! adb get-state </dev/null >/dev/null 2>&1; then
      echo 030911 | sudo -S -p '' sh -c 'echo 0 > /sys/bus/usb/devices/1-4/authorized 2>/dev/null; sleep 1; echo 1 > /sys/bus/usb/devices/1-4/authorized 2>/dev/null' >/dev/null 2>&1
      sleep 2
    fi
    sleep 1
  done
}

rm -f "$OUT" chunk.tmp
echo "$(date +%T) stream start" > "$LOG"
off=0
while [ "$off" -lt "$TOTAL" ]; do
  len=$((TOTAL - off))
  [ "$len" -gt "$CHUNK" ] && len=$CHUNK
  ok=0
  for try in 1 2 3 4 5 6 7 8 9 10 11 12; do
    wait_adb
    adb shell "su -c 'rm -f $FIFO; mkfifo $FIFO; chmod 666 $FIFO'" </dev/null >/dev/null 2>&1
    timeout 200 adb exec-out "cat $FIFO" </dev/null 2>/dev/null > chunk.tmp &
    rp=$!
    sleep 0.5
    timeout 200 adb shell "su -c 'CLASSPATH=$CPX app_process /system/bin DumpRange $DEV $off $len > $FIFO 2>/dev/null'" </dev/null >/dev/null 2>&1 &
    wp=$!
    wait $rp 2>/dev/null
    wait $wp 2>/dev/null
    sz=$(stat -c%s chunk.tmp 2>/dev/null || echo 0)
    if [ "$sz" -eq "$len" ]; then
      dm=$(adb shell "su -c 'CLASSPATH=$CPX app_process /system/bin DumpRange $DEV $off $len 2>/dev/null | md5sum'" </dev/null 2>/dev/null | tr -d '\r\n ' | cut -c1-32)
      hm=$(md5sum chunk.tmp | cut -d' ' -f1)
      cat chunk.tmp >> "$OUT"
      if [ "$hm" = "$dm" ]; then
        echo "$(date +%T) OK off=$off len=$len md5=$hm" >> "$LOG"
      else
        echo "$(date +%T) OK-LIVE off=$off len=$len host=$hm dev=$dm" >> "$LOG"
      fi
      ok=1
      break
    else
      echo "$(date +%T) RETRY off=$off got=$sz want=$len" >> "$LOG"
    fi
    sleep 2
  done
  if [ "$ok" -ne 1 ]; then
    echo "$(date +%T) FAILED at off=$off" >> "$LOG"
    exit 1
  fi
  off=$((off + len))
done
echo "$(date +%T) ALL DONE size=$(stat -c%s "$OUT")" >> "$LOG"
