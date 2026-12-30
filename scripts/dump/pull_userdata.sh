#!/bin/bash
cd /home/ashm/xtc-z9-dump-20261227 || exit 1
LOG=pull_userdata.log
REMOTE=/data/local/tmp/dump_out/userdata.img.gz
LOCAL=userdata.img.gz
TOTAL=14056225913
WANT=368ca166d7b175aa8b25756686e9c657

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
  done
}

while true; do
  cur=$(stat -c%s "$LOCAL" 2>/dev/null || echo 0)
  if [ "$cur" -eq "$TOTAL" ]; then
    hm=$(md5sum "$LOCAL" | cut -d' ' -f1)
    if [ "$hm" = "$WANT" ]; then
      echo "$(date +%T) VERIFIED md5=$hm" >> "$LOG"
      break
    fi
    echo "$(date +%T) MD5 MISMATCH host=$hm, restart from 0" >> "$LOG"
    rm -f "$LOCAL"
    continue
  fi
  if [ "$cur" -gt "$TOTAL" ]; then
    echo "$(date +%T) oversize $cur, restart from 0" >> "$LOG"
    rm -f "$LOCAL"
    continue
  fi
  wait_adb
  echo "$(date +%T) pull from $cur/$TOTAL" >> "$LOG"
  timeout -k 5 3600 adb exec-out "tail -c +$((cur+1)) $REMOTE" </dev/null 2>/dev/null >> "$LOCAL"
  echo "$(date +%T) attempt ended at $(stat -c%s "$LOCAL" 2>/dev/null)" >> "$LOG"
  sleep 1
done
