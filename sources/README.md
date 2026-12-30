# Sources / 源码归档

## 中文

本目录按应用保存全量反编译源码归档，避免将约 80 万个文本文件直接写入 Git：

- `sys/<App>.tar.zst`：36 个系统应用归档；解压得到 `<App>/sources/...`、`<App>/CODE_MAP.md`。
- `apps/<pkg>.tar.zst`：123 个 APK 目录归档（含无 `classes*.dex` 的 `com.baidu.bikenavi` 元数据目录）；解压得到 `<pkg>/sources/...`、`manifest.txt`、`permissions.txt`、`badging.txt`、`META.txt`、`CODE_MAP.md`。
- 全部归档均为 zstd 压缩的 tar；若单个归档超过 20 MiB，会分成 `<name>.tar.zst.part-00`、`.part-01`……
- 归档总表（大小、java 数）见 `../indexes/source_archives.tsv`；校验和见 `../SHA256SUMS`。

```bash
# 解包单个应用
mkdir -p extracted/sys extracted/apps
tar --zstd -xf sources/sys/XTCLauncher.tar.zst -C extracted/sys
tar --zstd -xf sources/apps/com.xtc.calendar.tar.zst -C extracted/apps

# 分卷归档
cat sources/apps/<pkg>.tar.zst.part-* | zstd -d | tar -xf - -C extracted/apps
```

路径约定：`sys/<App>/sources/<包路径>/...java` 与 `apps/<pkg>/sources/<包路径>/...java`。
`CODE_MAP.md` 说明该应用的入口、组件与关键类；也可直接浏览 `../indexes/code_maps/` 中按应用名保存的副本。

## English

Per-application archives of all decompiled sources (avoids committing ~800k tiny text files):

- `sys/<App>.tar.zst`: 36 system apps; extracts to `<App>/sources/...` and `<App>/CODE_MAP.md`.
- `apps/<pkg>.tar.zst`: 123 APK directories (including `com.baidu.bikenavi`, which has no `classes*.dex`); extracts to `<pkg>/sources/...` plus `manifest.txt`, `permissions.txt`, `badging.txt`, `META.txt`, `CODE_MAP.md`.
- Archives are zstd-compressed tar. Any archive over 20 MiB is split into `<name>.tar.zst.part-00`, `.part-01`, ...
- See `../indexes/source_archives.tsv` for sizes/java counts and `../SHA256SUMS` for checksums.

```bash
mkdir -p extracted/sys extracted/apps
tar --zstd -xf sources/sys/XTCLauncher.tar.zst -C extracted/sys
tar --zstd -xf sources/apps/com.xtc.calendar.tar.zst -C extracted/apps

cat sources/apps/<pkg>.tar.zst.part-* | zstd -d | tar -xf - -C extracted/apps
```
