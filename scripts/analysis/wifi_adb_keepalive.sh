#!/bin/bash
# 小天才 Z9 无线 adb 自动重连守护（局域网 192.168.0.16:5555）
TARGET="${1:-192.168.0.16:5555}"
LOG="/home/ashm/xtc-z9-dump-20261227/analysis/wifi_adb_keepalive.log"
while true; do
  if ! adb devices 2>/dev/null | grep -qE "^${TARGET}[[:space:]]+device"; then
    echo "[$(date '+%F %T')] reconnecting $TARGET" >> "$LOG"
    adb connect "$TARGET" >/dev/null 2>&1
  fi
  sleep 5
done
