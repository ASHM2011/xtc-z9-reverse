# 小天才 Z9（ND01）逆向工程产物 · XTC Z9 (ND01) Reverse Engineering Artifacts

[中文](#中文) | [English](#english)

> 系统应用单独仓库（36 个系统应用 / 198,095 Java）：<https://github.com/ASHM2011/xtc-z9-system-apps>
> System apps dedicated repository (36 system apps / 198,095 Java): <https://github.com/ASHM2011/xtc-z9-system-apps>
> 原始分区与未修改 dump 的姊妹仓库：<https://github.com/ASHM2011/xtc-z9-dump-raw>（private）
> Companion raw-partition repository: <https://github.com/ASHM2011/xtc-z9-dump-raw> (private)
>
> System apps dedicated repository: <https://github.com/ASHM2011/xtc-z9-system-apps>

---

## 中文

### 项目概览

本仓库是对已 root 的小天才电话手表 **Z9（型号 ND01 / `msm8937_32go_nd01`）** 进行完整逆向后的**可读产物**归档：全部可反编译应用的明文 Java 源码、加固 App 的运行时脱壳 DEX、SO 审计/解密结果、全量索引、反编译/脱壳脚本以及原始分析报告。

仓库目标不是堆放不可读的二进制，而是提供**按应用可检索、可核对、可复现**的明文结果。所有数字均来自 `docs/` 中的校验报告与索引，可在本地用文末命令复检。

### 设备与采集信息

| 项目 | 值 |
|---|---|
| 设备 | 小天才电话手表 Z9（ND01），产品名 `msm8937_32go_nd01` |
| SoC | Qualcomm MSM8937 / SDM429W（ARMv7，32 位 userspace） |
| 系统 | Android 8.1.0（API 27），方屏 320×360 @ 60fps，density 320 |
| 提权 | Magisk root（`su -c`，`u:r:magisk:s0`） |
| 采集时间 | 2026-12-27 ～ 2026-12-30 |
| 原始数据 | 56 个分区镜像 + userdata 流式抓取分段，见姊妹仓库 `xtc-z9-dump-raw` |
| 补拉方式 | 2026-12-29 通过局域网 adb 直接 `adb pull` 设备 `/data/app` 的 78 个包（1.1 GB，逐包与设备 `md5sum`/大小双校验，不写设备 `/data`，不在设备端压缩） |

### 关键结果（已核对）

| 指标 | 结果 |
|---|---|
| 有反编译源码的应用 | **158 个** = 36 个系统应用（`sys/`）+ 122 个 APK 推导应用（`apps/` 下共 123 个目录，其中 `com.baidu.bikenavi` 的 APK 无 `classes*.dex`） |
| 明文 Java 文件总数 | **802,187** 个 `.java`（系统 198,095 ｜ APK 应用 604,092） |
| 本次补拉 78 个 App | 78/78 成功；**414,126** 个 `.java`；0 空文件；0 `.smali`/`.class`/`.dex` 残留 |
| 商业壳运行时脱壳 | **9 个 App**：360 加固 VIP 5 个、腾讯乐固 1 个、漫犀加固 3 个；共 18 个原始 DEX、98,034 个类，反编译出 60,591 个 `.java` |
| SO 审计总量 | 合并 **1,599** 条 `.so` 记录 / 1,328.9 MB / 482 个不同文件名（系统 + 历史 APK + 补拉 APK） |
| 新补拉 SO | 911 条 / 781.8 MB / 316 个不同文件名；7 个非 ELF |
| 整文件加密 SO | 未发现普通 `.so` 被整文件加密；唯一伪装成 SO 的 ZIP/APK 容器已解开（见下） |
| Kotlin 处理 | jadx 统一输出为等价 Java；仓库内 `.kt` 数量为 0 |
| jadx 部分解码错误标记 | 旧包 12,051 / 388,061（3.1%）；新包 26,678 / 414,126（约 6.4%）；全库合计 38,729 / 802,187（约 4.8%），文件仍为明文 Java |

> 说明：上表中的“旧包”指此前从 `userdata.partial.img` 恢复的 44 个 APK 及 36 个系统应用；本次新增 78 个包来自设备 `/data/app` 直接补拉。

### 目录结构

```text
.
├── README.md                     # 本文件（中英双语）
├── docs/                         # 原始中文分析报告与总索引
│   ├── INDEX.md                  # 全量 158 应用索引（包名/版本/java 数/权限/组件/敏感权限）
│   ├── SO_AUDIT.md               # SO 提取、解密与运行时保护库审计
│   ├── VERIFY_PLAINTEXT.md       # 明文 Java 校验报告（PASS）
│   ├── SYS_CODE_QUALITY.md       # 小天才系统应用代码质量分析
│   └── REVERSE_CHECKLIST.md      # 全流程进度看板与复现配方
├── scripts/
│   ├── dump/                     # 分区/userdata 抓取与修复脚本（原始采集流程）
│   └── analysis/                 # jadx 批量反编译、运行时脱壳、SO 提取/审计、索引脚本
├── indexes/
│   ├── INDEX.md 对应的机器可读数据：apps_meta.json、*_status.tsv、*_verify.tsv
│   ├── so_audit.tsv / so_index.tsv / so_device_index.tsv
│   ├── device_apks_MANIFEST.tsv  # 78 个补拉 APK 的路径与校验清单
│   ├── source_archives.tsv       # 每个源码归档的路径、大小与 java 数
│   └── code_maps/{sys,apps}/     # 每个应用的 CODE_MAP.md（按应用名命名）
├── sources/
│   ├── README.md                 # 源码归档的目录约定与解包方法
│   ├── sys/<App>.tar.zst         # 36 个系统应用（每个包含 sources/、CODE_MAP.md 等）
│   └── apps/<pkg>.tar.zst        # 123 个 APK 目录（含无 dex 的 bikenavi 元数据）
├── artifacts/
│   ├── unpacked/                 # 18 个运行时脱壳得到的原始 DEX（360/乐固/漫犀）
│   ├── so_decrypted/             # 已解密/解包的 SO 容器与插件反编译源码
│   └── logs.tar.zst              # 反编译/脱壳日志归档
└── SHA256SUMS                    # 归档与关键产物校验和
```

**为什么源码以每个应用一个 `.tar.zst` 归档？** 全量明文源码约 80 万个文件（按应用压缩后约 1.4 GiB），直接塞进 Git 会超过单仓库与网页浏览的实用上限。因此按应用独立归档：目录清晰、单应用可单独下载解压，同时避免把 80 万小文件直接塞进 Git 历史。解包后即恢复原始 `sys/<App>/sources/` 与 `apps/<pkg>/sources/` 结构。

```bash
# 解包示例（需要 zstd 与 tar；GitHub 仓库中未分卷时直接解压）
mkdir -p extracted/sys extracted/apps
tar --zstd -xf sources/sys/XTCLauncher.tar.zst -C extracted/sys
tar --zstd -xf sources/apps/com.xtc.calendar.tar.zst -C extracted/apps
# 若某个归档超过 20 MiB 被分卷（.part-00, .part-01 ...）：
# cat sources/apps/<pkg>.tar.zst.part-* | zstd -d | tar -xf - -C extracted/apps
```

### 加固 App 的运行时脱壳（9 个）

这些商业壳 App 的 APK 内 `classes.dex` 只有 3～18 个桩类，直接反编译会丢失业务代码。已通过 root 启动 App 后在运行时取得解密后的原始 DEX，再用 `run_unpacked_jadx.py` 反编译（覆盖桩类输出）：

| 壳 | App | 脱壳 DEX | 类数 | 反编译 java |
|---|---|---|---|---|
| 360 加固 VIP | `cn.dictcn.android.digitize.oxford_learnerdict_17204` | 2 | 10,247 | 6,494 |
| 360 加固 VIP | `cn.dictcn.android.digitize.oxford_necdict_17001` | 2 | 9,582 | 6,095 |
| 360 加固 VIP | `com.changba.watch` | 1 | 4,770 | 2,779 |
| 360 加固 VIP | `com.leoman.poem` | 2 | 8,909 | 4,642 |
| 360 加固 VIP | `com.mygolbs.mybuswatch` | 1 | 6,068 | 3,403 |
| 腾讯乐固 | `com.yuedong.sport` | 4 | 28,522 | 18,208 |
| 漫犀加固 | `cn.dictcn.android.digitize.sw_gjcydcd_10011` | 2 | 9,987 | 6,320 |
| 漫犀加固 | `cn.dictcn.android.digitize.swg_xdhycd_21004` | 2 | 9,849 | 6,252 |
| 漫犀加固 | `cn.dictcn.android.digitize.swg_xhzd_21003` | 2 | 10,100 | 6,398 |

- 360 加固：启动后从进程匿名 `rwxp` 内存区读取 `dex\n0xx\0` 并切割（脚本 `unpack_runtime.py`）。
- 腾讯乐固：解密后的 dex 038 位于 `/data/data/com.yuedong.sport/files/prodexdir/firstLoad/`（脚本 `unpack_runtime.py`/`run_unpacked_jadx.py` 流程）。
- 漫犀加固：从 `/dev/ashmem/dalvik-DEX data` 映射读取约 10.4 MB + 0.6 MB 区块（脚本 `unpack_manxi.py`）。
- 脱壳原始 DEX 保存于 `artifacts/unpacked/`，可用于复核。

### SO 审计与解密

详见 [`docs/SO_AUDIT.md`](docs/SO_AUDIT.md) 与 `indexes/so_audit.tsv`。要点：

- **整文件加密**：未发现普通 `.so` 整文件加密；1,599 条记录中绝大多数为有效 ARM ELF，可直接 `strings`/反编译。
- **伪装成 SO 的 ZIP/APK 容器（已解密）**：
  - `com.quark.clouddrive.watch` 的 `libsgmain.so` 实为 APK 插件 `com.alibaba.wireless.security.mainplugin` 6.7.250903，已解包、修 DEX 校验并反编译（125 个 java），产物在 `artifacts/so_decrypted/Quark_libsgmain/`。
  - `com.eg.android.AlipayGphone` 的旧 `libsgmain.so` 为同系列插件 6.4.163（54 个 java），产物在 `artifacts/so_decrypted/AlipayGphone_libsgmain/`。
- **额外加密载荷（非 SO）**：`ru.bluecat.android.xposed.mods.appsettings` 的 `assets/natives_sec_blob.dat` 为高熵密文，已逆出 AES-256-ECB 密钥并解密为 dex（331 个 java），产物在 `artifacts/so_decrypted/appsettings_natives_sec_blob/`。
- **运行时保护/加载器型 SO**：网易易盾、阿里 SecurityGuard、360 `libjiagu*`、腾讯乐固 `libshell*`、漫犀 `libmanxi/libmxldd/libvmd`、梆梆系 `libdexvmp`、`libzxprotect` 等属于运行时保护库，静态不可整文件还原，已在 `SO_AUDIT.md` §3 与 §6.2 如实列出；对应的加固 App dex 均已通过运行时脱壳取得明文。
- 非 ELF 项还包括 16 个 0 字节占位 SO、模型/数据文件（百度语音/VAD 模型等）和 1 个文本版本号文件；均不需要解密。

### 例外与已知限制

1. **`com.fancyar.watchstars`（探索星空）**：Unity IL2CPP 应用，Java 层只有 257 个引擎桥接类，业务逻辑位于 `libil2cpp.so` + `global-metadata.dat`，不是 Java/Kotlin 代码，未做 IL2CPP C# 还原。
2. **`com.baidu.bikenavi`**：APK 内没有 `classes*.dex`，无可反编译代码，仅保留元数据。
3. **12 个 XTC 应用**（`com.xtc.album`、`bleaddfriend`、`camera.app`、`healthcheck`、`intelligentIdentify`、`moment`、`motion`、`personalcenter`、`sport`、`timememory`、`vassistant`、`videochat`）：`apps/` 中为较早版本（来自系统分区 vdex 反编译）；补拉时未重新拉取它们在当前 `/data/app` 的版本，系统分区版本见 `sys/` 或 `apps/` 中的说明。
4. **`sys/` 系统应用**：代码来自 `/system` 的 `oat/arm/*.vdex` quickened dex carve + 修复校验后反编译，部分指令损坏，jadx 错误注释比例高于普通 APK；类和字符串基本完整。
5. **jadx 质量**：含 `Code decompiled incorrectly` 等标记的文件仍是明文 Java；需要精确方法体时可用单类模式重跑（见 `docs/REVERSE_CHECKLIST.md`）。
6. **原始输入二进制不纳入 Git 历史**：78 个补拉 APK（`device_apks/`，1.1 GB）与从 APK 提取的原始 `.so`（`so/`，1.3 GB）属于输入/中间二进制；其索引与审计表已在本仓库（`indexes/`），原始 APK 可由设备或姊妹仓库的原始分区重新获得。仓库仅收录逆向结果（源码归档、脱壳 DEX、解密产物、报告与脚本）。

### 校验与复现

- 校验和：仓库根目录 `SHA256SUMS`（且 `indexes/source_archives.tsv` 记录每个归档的大小与 java 数）。
- 明文校验报告：`docs/VERIFY_PLAINTEXT.md`（全库 158 应用 / 802,187 `.java` / 0 空文件 / 0 `.smali`/`.kt`）。
- 关键脚本：`scripts/analysis/pull_missing.py`（针对性补拉，不写设备、不做全盘 dump）、`run_device_jadx.py`、`run_unpacked_jadx.py`、`unpack_runtime.py`、`unpack_manxi.py`、`extract_so_device.py`、`audit_so.py`、`verify_new_apps.py`、`build_index.py`。
- 复检示例（解包全部源码后）：

```bash
find sys apps -name '*.java' | wc -l          # 应等于 802187
find sys apps -name '*.java' -size 0 | wc -l  # 应为 0
cut -f1,4 indexes/new_apps_verify.tsv | tail -n +2 | awk '{s+=$2} END{print s}' # 414126
awk -F'\t' 'NR>1 && $9 ~ /HIGH_ENT_RODATA|PROTECT_NAME|ZIP_AS_SO/{print $2,$6,$8}' indexes/so_audit.tsv | wc -l
```

### 使用声明

本仓库仅为个人设备研究、互操作性与安全分析归档。原始应用、商标与代码的版权归小天才及各第三方开发者所有；请勿用于侵权、未授权分发或商业用途，并遵守所在地法律。当前仓库已在 GitHub 公开，可直接浏览与下载。

---

## English

### Overview

This repository archives the **readable reverse-engineering outputs** from a rooted **XTC (小天才) Z9 watch (model ND01 / `msm8937_32go_nd01`)**: plaintext Java sources for every decompilable app, runtime-unpacked DEX for commercial packers, SO audit/decryption results, indexes, scripts, and the original analysis reports.

The goal is a **searchable, verifiable, reproducible** plaintext corpus rather than opaque binaries. Every number below comes from the verification reports and indexes under `docs/` and can be re-checked locally.

### Device & acquisition

| Item | Value |
|---|---|
| Device | XTC Z9 phone watch (ND01), product `msm8937_32go_nd01` |
| SoC | Qualcomm MSM8937 / SDM429W (ARMv7, 32-bit userspace) |
| OS | Android 8.1.0 (API 27), square 320×360 @ 60 fps display, density 320 |
| Root | Magisk root (`su -c`, `u:r:magisk:s0`) |
| Acquisition window | 2026-12-27 to 2026-12-30 |
| Raw data | 56 partition images + streamed userdata segments in companion repo `xtc-z9-dump-raw` |
| Recovery of missing apps | On 2026-12-29, 78 packages were directly `adb pull`ed from `/data/app` (1.1 GB; size + `md5sum` verified per package; no writes to device `/data`, no on-device compression) |

### Key verified results

| Metric | Result |
|---|---|
| Apps with decompiled sources | **158** = 36 system apps (`sys/`) + 122 APK-derived apps (123 directories under `apps/`, including `com.baidu.bikenavi` whose APK has no `classes*.dex`) |
| Total plaintext Java files | **802,187** `.java` files (system 198,095｜APK apps 604,092) |
| Newly pulled 78 apps | 78/78 succeeded; **414,126** `.java`; 0 empty files; 0 `.smali`/`.class`/`.dex` leftovers |
| Runtime unpacking of commercial packers | **9 apps** — 360 Jiagu VIP ×5, Tencent Legu ×1, Manxi ×3; 18 original DEX files, 98,034 classes, 60,591 decompiled `.java` |
| SO audit total | **1,599** `.so` entries / 1,328.9 MB / 482 distinct filenames (system + legacy APKs + newly pulled APKs) |
| New SO entries | 911 entries / 781.8 MB / 316 distinct names; 7 non-ELF |
| Whole-file encrypted SO | No ordinary `.so` found whole-file encrypted; the only SO disguised as a ZIP/APK container was unpacked (see below) |
| Kotlin handling | jadx emits equivalent Java; 0 `.kt` files in repo |
| jadx partial-decode markers | Old packages 12,051 / 388,061 (3.1%); new packages 26,678 / 414,126 (~6.4%); total 38,729 / 802,187 (~4.8%); all are still plaintext Java |

### Repository layout

```text
.
├── README.md                     # bilingual (Chinese + English)
├── docs/                         # original Chinese reports and master index
│   ├── INDEX.md                  # all-app index (package/version/java counts/permissions/components)
│   ├── SO_AUDIT.md               # SO extraction, decryption and runtime-protector audit
│   ├── VERIFY_PLAINTEXT.md       # plaintext-Java verification report (PASS)
│   ├── SYS_CODE_QUALITY.md       # code-quality analysis of XTC system apps
│   └── REVERSE_CHECKLIST.md      # workflow checklist and reproduction recipes
├── scripts/
│   ├── dump/                     # partition/userdata dump and repair scripts
│   └── analysis/                 # batch jadx, runtime unpackers, SO audit, index builders
├── indexes/
│   ├── machine-readable data: apps_meta.json, *_status.tsv, *_verify.tsv
│   ├── so_audit.tsv / so_index.tsv / so_device_index.tsv
│   ├── device_apks_MANIFEST.tsv  # paths/checksums of the 78 pulled APKs
│   ├── source_archives.tsv       # archive paths, sizes, java counts
│   └── code_maps/{sys,apps}/     # per-app CODE_MAP.md named by app
├── sources/
│   ├── README.md                 # archive convention and extraction guide
│   ├── sys/<App>.tar.zst         # 36 system apps (sources/, CODE_MAP.md, ...)
│   └── apps/<pkg>.tar.zst        # 123 APK directories (bikenavi metadata only)
├── artifacts/
│   ├── unpacked/                 # 18 runtime-unpacked original DEX files
│   ├── so_decrypted/             # decrypted/unpacked SO containers + decompiled plugins
│   └── logs.tar.zst              # decompilation/unpacking logs archive
└── SHA256SUMS                    # checksums for archives and key artifacts
```

**Why are sources archived per app?** The full plaintext tree spans ~800k files (~1.4 GiB compressed per app), beyond practical GitHub repository and browsing limits. Per-app archives keep the layout explicit, allow single-app downloads, and avoid stuffing 800k tiny files into Git history. Extracting restores the original `sys/<App>/sources/` and `apps/<pkg>/sources/` layout.

```bash
mkdir -p extracted/sys extracted/apps
tar --zstd -xf sources/sys/XTCLauncher.tar.zst -C extracted/sys
tar --zstd -xf sources/apps/com.xtc.calendar.tar.zst -C extracted/apps
# If an archive was split at 20 MiB (.part-00, .part-01, ...):
# cat sources/apps/<pkg>.tar.zst.part-* | zstd -d | tar -xf - -C extracted/apps
```

### Runtime unpacking (9 apps)

| Packer | App | DEX files | Classes | Java files |
|---|---|---|---|---|
| 360 Jiagu VIP | `cn.dictcn.android.digitize.oxford_learnerdict_17204` | 2 | 10,247 | 6,494 |
| 360 Jiagu VIP | `cn.dictcn.android.digitize.oxford_necdict_17001` | 2 | 9,582 | 6,095 |
| 360 Jiagu VIP | `com.changba.watch` | 1 | 4,770 | 2,779 |
| 360 Jiagu VIP | `com.leoman.poem` | 2 | 8,909 | 4,642 |
| 360 Jiagu VIP | `com.mygolbs.mybuswatch` | 1 | 6,068 | 3,403 |
| Tencent Legu | `com.yuedong.sport` | 4 | 28,522 | 18,208 |
| Manxi | `cn.dictcn.android.digitize.sw_gjcydcd_10011` | 2 | 9,987 | 6,320 |
| Manxi | `cn.dictcn.android.digitize.swg_xdhycd_21004` | 2 | 9,849 | 6,252 |
| Manxi | `cn.dictcn.android.digitize.swg_xhzd_21003` | 2 | 10,100 | 6,398 |

- 360 Jiagu VIP: scan anonymous `rwxp` memory for `dex\n0xx\0` headers (`unpack_runtime.py`).
- Tencent Legu: decrypted dex 038 appears under `/data/data/com.yuedong.sport/files/prodexdir/firstLoad/`.
- Manxi: read `/dev/ashmem/dalvik-DEX data` mappings (~10.4 MB + ~0.6 MB) (`unpack_manxi.py`).
- Raw unpacked DEX files are preserved in `artifacts/unpacked/`.

### SO audit & decryption

See [`docs/SO_AUDIT.md`](docs/SO_AUDIT.md) and `indexes/so_audit.tsv`.

- **Whole-file encryption**: none found for ordinary `.so` files; most of the 1,599 entries are valid ARM ELFs.
- **SO-as-ZIP/APK containers (decrypted and unpacked)**:
  - `com.quark.clouddrive.watch` `libsgmain.so` is an APK plugin `com.alibaba.wireless.security.mainplugin` 6.7.250903 → unpacked, DEX checksum fixed, decompiled (125 Java) into `artifacts/so_decrypted/Quark_libsgmain/`.
  - `com.eg.android.AlipayGphone` old `libsgmain.so` is version 6.4.163 (54 Java) in `artifacts/so_decrypted/AlipayGphone_libsgmain/`.
- **Extra encrypted payload (not an SO)**: `ru.bluecat.android.xposed.mods.appsettings` `assets/natives_sec_blob.dat` (high-entropy ciphertext) → AES-256-ECB decrypted with recovered key to a DEX (331 Java) in `artifacts/so_decrypted/appsettings_natives_sec_blob/`.
- **Runtime protector/loader SOs**: NetEase Yidun, Alibaba SecurityGuard, 360 `libjiagu*`, Tencent Legu `libshell*`, Manxi `libmanxi/libmxldd/libvmd`, `libdexvmp`, `libzxprotect`, etc. are runtime-protected libraries that cannot be statically restored as a whole; they are listed honestly in `SO_AUDIT.md` §3 and §6.2, and their apps' DEX were obtained at runtime.
- Non-ELF entries also include 16 zero-byte placeholder SOs, model/data files (Baidu speech/VAD models), and one text version file; none require decryption.

### Exceptions & known limitations

1. **`com.fancyar.watchstars`**: Unity IL2CPP app; only 257 Java bridge classes, business logic in `libil2cpp.so` + `global-metadata.dat` (not Java/Kotlin; no IL2CPP C# restoration done).
2. **`com.baidu.bikenavi`**: APK contains no `classes*.dex`; metadata only.
3. **12 XTC apps** (`com.xtc.album`, `bleaddfriend`, `camera.app`, `healthcheck`, `intelligentIdentify`, `moment`, `motion`, `personalcenter`, `sport`, `timememory`, `vassistant`, `videochat`): `apps/` holds earlier versions (decompiled from system-partition vdex); their current `/data/app` versions were not re-pulled during the 2026-12-29 recovery.
4. **`sys/` system apps**: code was carved from `oat/arm/*.vdex` quickened dex on `/system` with checksum repair, so jadx error-comment rate is higher than normal APKs; classes and strings are essentially complete.
5. **jadx quality**: files with `Code decompiled incorrectly` markers remain plaintext Java; use single-class mode when exact method bodies are needed (recipe in `docs/REVERSE_CHECKLIST.md`).
6. **Raw input binaries are not committed**: the 78 pulled APKs (`device_apks/`, 1.1 GB) and extracted raw `.so` files (`so/`, 1.3 GB) are inputs/intermediate binaries; their indexes and audit tables are included under `indexes/`, while raw partitions/APKs live on the device or in the companion raw-dump repo. This repository focuses on reverse-engineering outputs.

### Verification & reproduction

- Checksums: root `SHA256SUMS`; per-archive size/java counts in `indexes/source_archives.tsv`.
- Plaintext verification: `docs/VERIFY_PLAINTEXT.md` (158 apps / 802,187 `.java` / 0 empty / 0 `.smali`/`.kt`).
- Main scripts: `scripts/analysis/pull_missing.py` (targeted pulls only — no device writes, no full-disk dump), `run_device_jadx.py`, `run_unpacked_jadx.py`, `unpack_runtime.py`, `unpack_manxi.py`, `extract_so_device.py`, `audit_so.py`, `verify_new_apps.py`, `build_index.py`.
- Re-check commands after extracting all sources:

```bash
find sys apps -name '*.java' | wc -l          # expect 802187
find sys apps -name '*.java' -size 0 | wc -l  # expect 0
cut -f1,4 indexes/new_apps_verify.tsv | tail -n +2 | awk '{s+=$2} END{print s}' # 414126
awk -F'\t' 'NR>1 && $9 ~ /HIGH_ENT_RODATA|PROTECT_NAME|ZIP_AS_SO/{print $2,$6,$8}' indexes/so_audit.tsv | wc -l
```

### Legal notice

This archive is for personal device research, interoperability, and security analysis only. All original applications, trademarks, and code belong to XTC and their respective developers. Do not use it for infringement, unauthorized redistribution, or commercial purposes; comply with your local laws. The repository is now public on GitHub for browsing and downloading.
