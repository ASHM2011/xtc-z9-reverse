# 明文 Java/Kotlin 还原校验报告

> 生成时间：2026-12-29 10:04:51（晚补充 78 个补拉 App 校验，见文末；全库 158 App / 802,187 java）｜ 校验范围：`analysis/rev/full/` 下所有已反编译应用

## 目标

确保已逆向的软件全部为明文 Java/Kotlin 源码（而非 smali/二进制/空文件），可供直接阅读与搜索。

## 校验结果（PASS）

| 检查项 | 结果 |
|---|---|
| 有源码的应用目录 | 36 个系统应用（35 系统 + XTCService）+ 44 个 APK 应用 = 80 个 |
| 源码文件总数 | 388061 个 `.java`（系统 198095 ｜ APK 189966） |
| `.kt` / `.smali` 残留 | 0 个 `.kt`（Kotlin 已由 jadx 输出为等价 Java）；0 个 `.smali`（回退转换后临时目录已清空） |
| 空文件（0 字节） | 0 个 |
| 缺少 sources 的目录 | 仅 `apps/com.baidu.bikenavi`（APK 内只有 manifest/res，无 classes*.dex，无可还原代码） |
| 临时目录 `_tmp` | 空 |

## 反编译质量说明（jadx 部分解码错误）

- 约 12051 / 388061 个 java 文件（3.1%）含 `Code decompiled incorrectly` 标记（方法体保留注释/可读签名），主要来自系统应用 quickened vdex 的损坏指令；文件仍是明文 Java。
  - 系统：656 个；APK：11395 个。
- 5 个无法被 jadx 直接加载的 quickened dex 已用 `baksmali → smali → jadx` 回退补齐（`XtcInCallUI`、`XTCMessage classes2`、`XTCVAssistant classes3`、`XTCLauncher classes2/6`）。
- 单类需求可用：`JAVA_OPTS="-Xmx480m" /home/ashm/tools/jadx/bin/jadx -j 1 --no-res --show-bad-code --single-class <FQCN> --single-class-output <dir>/ <dex|apk>`。

## 含解码错误文件 Top 15（仍为明文 Java）

| 应用 | 该应用含错误标记文件数 | java 总数 |
|---|---|---|
| `apps/rj.huanli233.lingmarket` | 836 | 11964 |
| `apps/com.xtc.theme` | 709 | 10683 |
| `apps/com.xtc.datacenter` | 697 | 9586 |
| `apps/com.xtc.weichat` | 682 | 14013 |
| `apps/com.xtc.navi.ordinary` | 594 | 11665 |
| `apps/com.xtc.i3launcher` | 593 | 15091 |
| `apps/com.appshare.android.ilisten.watch` | 540 | 5102 |
| `apps/com.netease.xtc.cloudmusic` | 540 | 9666 |
| `apps/com.wys.appmarket` | 530 | 10183 |
| `apps/com.tencent.wxpay.watch` | 481 | 7647 |
| `apps/com.xtc.weather` | 434 | 7462 |
| `apps/com.qx.wysappmarket` | 388 | 4715 |
| `apps/com.haoduyoudu.DailyAccounts` | 382 | 5670 |
| `apps/com.xtc.equitycard` | 377 | 6264 |
| `apps/com.sawa.tidenext` | 356 | 4232 |

## 目录约定

- 系统应用：`sys/<App>/sources/`；APK 应用：`apps/<包名>/sources/`；每个应用附带 `CODE_MAP.md`。
- 总索引：`INDEX.md`；反编译记录：`decompile_status.tsv` 与 `logs/`。

## 复检命令

```bash
cd /home/ashm/xtc-z9-dump-20261227/analysis/rev/full
find sys apps -name '*.java' | wc -l       # 应等于 388061
find sys apps -name '*.smali' -o -name '*.kt' | wc -l   # 应为 0
find sys apps -name '*.java' -size 0 | wc -l # 应为 0
```

---

## 2026-12-29 晚补充：78 个 adb 补拉 App 的明文校验（PASS）

- 校验范围：从设备 `/data/app` 补拉的 78 个包（`device_apks/`），已全部产出 `apps/<pkg>/sources/`；其中 9 个商业壳 App 使用运行时脱壳后的原始 dex 反编译（360加固VIP 5、腾讯乐固 1、漫犀加固 3），非桩类。
- 统计：**78/78 有源码；414,126 个 `.java`；0 个空文件；0 个 `.smali`/`.class`/`.dex` 残留**（明细见 `new_apps_verify.tsv`）。
- 合计（全库 158 个应用）：**802,187 个 `.java`**（旧 388,061 + 新 414,126）。
- 含 jadx 解码错误标记（仍为明文 Java）文件：新包 26,678 个（约 6.4%）；Top：`com.zx.kidwatch.cgm` 1314、`com.tencent.qqmusicwatch` 875、`com.qyzqtmz.audiobook` 871、`com.gan.genius` 798、`io.moreless.tide.okii` 701。
- 特殊项：
  - `com.qyzqtmz.audiobook` 的 9.7MB dex 用 `-Xmx800m` 曾 OOM（9125 java），已用 `-Xmx1500m --no-inline-anonymous --no-inline-methods` 重跑，产出 11,639 java。
  - `com.fancyar.watchstars`（探索星空）为 Unity IL2CPP，Java 层仅 257 个桥接类，业务代码在 `libil2cpp.so`/`global-metadata.dat`（非 Java/Kotlin，属于引擎原生代码）。
  - 脱壳 dex 保存在 `unpacked/`（18 个，98,034 类），来源/脚本见 `REVERSE_CHECKLIST.md` §9、`SO_AUDIT.md` §6。

### 晚补充复检命令

```bash
cd /home/ashm/xtc-z9-dump-20261227/analysis/rev/full
cut -f1,4 new_apps_verify.tsv | tail -n +2 | awk '{s+=$2} END{print s}'  # 414126
python3 verify_new_apps.py   # 78/78 done, empty=0, nonjava=0（全量读文件较慢，可改用 rg）
```
