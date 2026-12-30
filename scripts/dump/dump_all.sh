#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
LOG=progress2.log
FIFO=/data/local/tmp/f
CH=268435456
BYNAME=/dev/block/platform/soc/7824900.sdhci/by-name

wait_adb() {
  local tries=0
  while ! adb get-state </dev/null >/dev/null 2>&1; do
    echo "$(date +%T) adb offline, restarting server..." >> "$LOG"
    adb kill-server >/dev/null 2>&1
    sleep 1
    adb start-server >/dev/null 2>&1
    sleep 2
    tries=$((tries+1))
    [ $((tries % 10)) -eq 0 ] && sleep 20
  done
}

ensure_fifo() {
  adb shell "su -c 'rm -f $FIFO; mkfifo $FIFO; chmod 666 $FIFO' 2>/dev/null" </dev/null >/dev/null 2>&1
}

cleanup_procs() {
  adb shell "su -c 'pkill -9 tail; pkill -9 head; pkill -9 gzip' 2>/dev/null" </dev/null >/dev/null 2>&1
}

dump_part() {
  local name=$1 size=$2
  local dev=$BYNAME/$name
  local out=partitions/$name.img
  if [ -f "partitions/$name.md5" ] && [ -f "$out" ] && [ "$(stat -c%s "$out")" = "$size" ]; then
    return 0
  fi
  mkdir -p partitions
  : > "$out"
  local off=0
  while [ "$off" -lt "$size" ]; do
    local len=$CH rem=$((size-off))
    [ "$rem" -lt "$len" ] && len=$rem
    local retry=0
    while true; do
      wait_adb
      ensure_fifo
      rm -f chunk.tmp
      timeout 300 adb exec-out "cat $FIFO" </dev/null 2>/dev/null > chunk.tmp &
      local rp=$!
      sleep 0.3
      timeout 300 adb shell "su -c 'tail -c +$((off+1)) $dev 2>/dev/null | head -c $len > $FIFO'" </dev/null >/dev/null 2>&1 &
      local wp=$!
      wait $rp; wait $wp
      local sz=$(stat -c%s chunk.tmp 2>/dev/null || echo 0)
      if [ "$sz" -ne "$len" ]; then
        echo "$(date +%T) $name SHORT off=$off size=$sz exp=$len" >> "$LOG"
        rm -f chunk.tmp
        cleanup_procs; ensure_fifo; sleep 2
        retry=$((retry+1))
        [ "$retry" -ge 8 ] && { echo "$(date +%T) $name GIVEUP off=$off" >> "$LOG"; return 1; }
        continue
      fi
      local hm=$(md5sum chunk.tmp | cut -d' ' -f1)
      local dm=$(adb shell "su -c 'tail -c +$((off+1)) $dev 2>/dev/null | head -c $len | md5sum'" </dev/null 2>/dev/null | tr -d '\r\n ' | cut -c1-32)
      if [ "$hm" = "$dm" ] && [ -n "$hm" ]; then
        cat chunk.tmp >> "$out"
        off=$((off+len))
        echo "$(date +%T) OK $name off=$off/$size" >> "$LOG"
        rm -f chunk.tmp
        break
      else
        echo "$(date +%T) $name MD5 MISMATCH off=$off host=$hm dev=$dm" >> "$LOG"
        rm -f chunk.tmp
        cleanup_procs; ensure_fifo; sleep 1
        retry=$((retry+1))
        [ "$retry" -ge 8 ] && { echo "$(date +%T) $name GIVEUP off=$off" >> "$LOG"; return 1; }
      fi
    done
  done
  md5sum "$out" | cut -d' ' -f1 > "partitions/$name.md5"
  echo "$(date +%T) PART DONE $name size=$size md5=$(cat partitions/$name.md5)" >> "$LOG"
  return 0
}

dump_userdata() {
  local size=$1
  local dev=$BYNAME/userdata
  local out=userdata.img.gz
  if [ -f "partitions/userdata.done" ] && [ -f "$out" ] && [ -f "partitions/userdata.gz.md5" ]; then
    return 0
  fi
  : > "$out"
  local off=0
  while [ "$off" -lt "$size" ]; do
    local len=$CH rem=$((size-off))
    [ "$rem" -lt "$len" ] && len=$rem
    local retry=0
    while true; do
      wait_adb
      ensure_fifo
      rm -f gzchunk.tmp gzmd5.txt
      timeout 300 adb shell "su -c 'tail -c +$((off+1)) $dev 2>/dev/null | head -c $len | gzip -1 > /data/local/tmp/ud.gz; md5sum /data/local/tmp/ud.gz; cat /data/local/tmp/ud.gz > $FIFO'" </dev/null > gzmd5.txt 2>/dev/null &
      local wp=$!
      sleep 0.2
      timeout 300 adb exec-out "cat $FIFO" </dev/null 2>/dev/null > gzchunk.tmp &
      local rp=$!
      wait $wp; wait $rp
      local dm=$(grep -oE '[0-9a-f]{32}' gzmd5.txt | head -1)
      local hm=$(md5sum gzchunk.tmp 2>/dev/null | cut -d' ' -f1)
      if [ -n "$dm" ] && [ "$hm" = "$dm" ]; then
        cat gzchunk.tmp >> "$out"
        off=$((off+len))
        echo "$(date +%T) OK userdata raw_off=$off/$size gz=$(stat -c%s gzchunk.tmp)" >> "$LOG"
        rm -f gzchunk.tmp gzmd5.txt
        break
      else
        echo "$(date +%T) userdata RETRY off=$off md5_host=$hm md5_dev=$dm" >> "$LOG"
        rm -f gzchunk.tmp gzmd5.txt
        cleanup_procs; ensure_fifo; sleep 2
        retry=$((retry+1))
        [ "$retry" -ge 8 ] && { echo "$(date +%T) userdata GIVEUP off=$off" >> "$LOG"; return 1; }
      fi
    done
  done
  adb shell "su -c 'rm -f /data/local/tmp/ud.gz; rm -f $FIFO'" </dev/null >/dev/null 2>&1
  md5sum "$out" | cut -d' ' -f1 > "partitions/userdata.gz.md5"
  touch partitions/userdata.done
  echo "$(date +%T) USERDATA DONE gz_size=$(stat -c%s "$out") gz_md5=$(cat partitions/userdata.gz.md5)" >> "$LOG"
  return 0
}

ensure_fifo
while read -r name size <&3; do
  [ "$name" = "userdata" ] && continue
  dump_part "$name" "$size" || { echo "$(date +%T) STOP on $name" >> "$LOG"; exit 1; }
done 3< parts.list
USIZE=$(awk '$1=="userdata"{print $2}' parts.list)
dump_userdata "$USIZE" || { echo "$(date +%T) STOP on userdata" >> "$LOG"; exit 1; }
echo "$(date +%T) ALL DONE" >> "$LOG"
