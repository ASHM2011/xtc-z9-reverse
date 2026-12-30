#!/system/bin/sh
OUT=/data/local/tmp/dump_out
BY=/dev/block/platform/soc/7824900.sdhci/by-name
LOG=$OUT/dump.log

mkdir -p "$OUT/partitions"
echo "$(date) ondevice dump start" > "$LOG"
pkill -9 tail 2>/dev/null
pkill -9 head 2>/dev/null
pkill -9 gzip 2>/dev/null
rm -f /data/local/tmp/ud.gz /data/local/tmp/f

for link in "$BY"/*; do
  name=${link##*/}
  [ "$name" = "userdata" ] && continue
  target=$(readlink "$link")
  blk=${target##*/}
  sectors=$(cat "/sys/class/block/$blk/size" 2>/dev/null)
  [ -z "$sectors" ] && { echo "SKIP $name no-size" >> "$LOG"; continue; }
  bytes=$((sectors * 512))
  out="$OUT/partitions/$name.img"
  if [ -f "$OUT/partitions/$name.done" ] && [ -f "$out" ]; then
    cur=$(stat -c %s "$out" 2>/dev/null)
    [ "$cur" = "$bytes" ] && continue
  fi
  tail -c +1 "$link" 2>/dev/null | head -c "$bytes" > "$out"
  sz=$(stat -c %s "$out" 2>/dev/null)
  if [ "$sz" != "$bytes" ]; then
    echo "FAIL $name got=$sz exp=$bytes" >> "$LOG"
    continue
  fi
  md5sum "$out" | cut -d' ' -f1 > "$OUT/partitions/$name.md5"
  echo "DONE $name $bytes $(cat "$OUT/partitions/$name.md5")" >> "$LOG"
  touch "$OUT/partitions/$name.done"
done

echo "$(date) PARTITIONS DONE" >> "$LOG"

if [ ! -f "$OUT/userdata.done" ]; then
  echo "$(date) USERDATA gz start" >> "$LOG"
  tail -c +1 "$BY/userdata" 2>/dev/null | gzip -1 > "$OUT/userdata.img.gz"
  md5sum "$OUT/userdata.img.gz" | cut -d' ' -f1 > "$OUT/userdata.gz.md5"
  echo "$(date) USERDATA gz done size=$(stat -c %s "$OUT/userdata.img.gz") md5=$(cat "$OUT/userdata.gz.md5")" >> "$LOG"
  echo "$(date) USERDATA raw md5 start" >> "$LOG"
  tail -c +1 "$BY/userdata" 2>/dev/null | md5sum | cut -d' ' -f1 > "$OUT/userdata.raw.md5"
  echo "$(date) USERDATA raw md5 done $(cat "$OUT/userdata.raw.md5")" >> "$LOG"
  touch "$OUT/userdata.done"
fi
echo "$(date) ALL DONE" >> "$LOG"
