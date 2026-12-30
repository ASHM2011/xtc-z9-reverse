#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
DEV=/dev/block/mmcblk0p57
TOTAL=27782520320
CHUNK=1073741824
CPX=/data/local/tmp/dump_range.dex
SPLIT=12884901888

wait_adb() {
  while ! adb get-state </dev/null >/dev/null 2>&1; do
    echo "$(date +%T) adb offline, reviving..." >> "$1"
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

worker() {
  local tag=$1 off=$2 end=$3
  local fifo=/data/local/tmp/f_$tag out=userdata.$tag.gz tmp=chunk_$tag.gz.tmp log=stream_$tag.log
  rm -f "$out" "$tmp"
  echo "$(date +%T) worker $tag start $off..$end" > "$log"
  while [ "$off" -lt "$end" ]; do
    local len=$((end - off))
    [ "$len" -gt "$CHUNK" ] && len=$CHUNK
    local ok=0 try dm
    for try in 1 2 3 4 5 6 7 8; do
      wait_adb "$log"
      adb shell "su -c 'rm -f $fifo; mkfifo $fifo; chmod 666 $fifo'" </dev/null >/dev/null 2>&1
      timeout 400 adb exec-out "cat $fifo" </dev/null 2>/dev/null > "$tmp" &
      local rp=$!
      sleep 0.5
      timeout 400 adb shell "su -c 'CLASSPATH=$CPX app_process /system/bin DumpRange $DEV $off $len 2>/dev/null | gzip -1 > $fifo'" </dev/null >/dev/null 2>&1 &
      local wp=$!
      wait $rp 2>/dev/null
      wait $wp 2>/dev/null
      if [ -s "$tmp" ] && gzip -t "$tmp" 2>/dev/null; then
        dm=$(gzip -dc "$tmp" | wc -c)
        if [ "$dm" -eq "$len" ]; then
          cat "$tmp" >> "$out"
          echo "$(date +%T) OK $tag off=$off len=$len gz=$(stat -c%s "$tmp")" >> "$log"
          ok=1
          break
        fi
        echo "$(date +%T) DLEN $tag off=$off got=$dm want=$len" >> "$log"
      else
        echo "$(date +%T) RETRY $tag off=$off gz=$(stat -c%s "$tmp" 2>/dev/null || echo 0)" >> "$log"
      fi
      sleep 2
    done
    if [ "$ok" -ne 1 ]; then
      echo "$(date +%T) FAILED $tag at off=$off" >> "$log"
      return 1
    fi
    off=$((off + len))
  done
  echo "$(date +%T) worker $tag DONE size=$(stat -c%s "$out")" >> "$log"
}

rm -f userdata.img userdata.img.gz chunk.tmp
worker a 0 "$SPLIT" &
wa=$!
worker b "$SPLIT" "$TOTAL" &
wb=$!
wait "$wa"
ra=$?
wait "$wb"
rb=$?
if [ "$ra" -eq 0 ] && [ "$rb" -eq 0 ]; then
  cat userdata.a.gz userdata.b.gz > userdata.img.gz
  echo "$(date +%T) ALL DONE gz=$(stat -c%s userdata.img.gz)" > stream.log
else
  echo "$(date +%T) FAILED ra=$ra rb=$rb" > stream.log
fi
