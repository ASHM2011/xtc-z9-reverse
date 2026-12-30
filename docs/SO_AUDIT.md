# SO 解密 / 审计报告

> 生成时间：2026-12-29 10:19:41（2026-12-29 晚补充 78 个 adb 补拉 App，见 §6）｜ 范围：158 个已反编译应用（36 系统 + 44 历史 APK + 78 补拉 APK）

## 目标

确保所有已提取的 `.so` 库已解密 / 为明文可分析状态；如发现加密则解密。

## 1. 提取与总览

- 共从 APK 提取 **688 个 `.so` 文件**（524MB，252 个不同文件名），已按 `so/<sys|apps>/<应用>/<abi>/<lib>.so` 存放，索引见 `so/so_index.tsv`，审计见 `so/so_audit.tsv`。（§6 追加 78 个补拉 App 后：**全库 1599 条 / 1328.9MB / 482 个不同文件名**）
- **665 个是有效 ELF（ARM）**，全部不是整文件加密，可直接反编译/strings；45 个被去掉了 section header（正常 strip/构建所致，仍可分析）；18 个 `.rodata` 熵 >7.3 的是内含压缩模型/字库/加密表的正常 SDK（百度地图、MNN、Agora、微信 qmp 等）。
- **23 个非 ELF**：16 个 0 字节占位 `.so`、6 个模型数据文件（Baidu 语音/VAD 模型，明文数据）、1 个伪装成 `.so` 的 ZIP/APK 容器（已解包解密）。

## 2. 已发现并完成“解密”的项

| 对象 | 原始状态 | 处理 | 产出 |
|---|---|---|---|
| `so/apps/com.eg.android.AlipayGphone/armeabi-v7a/libsgmain.so` | 不是 ELF，是 ZIP（内含 `AndroidManifest.xml`/`classes.dex` 的 APK：`com.alibaba.wireless.security.mainplugin` 6.4.163） | 解压得到 `classes.dex`，jadx 反编译 | `so_decrypted/AlipayGphone_libsgmain/{classes.dex,sources/（54 java）}` |
| `assets/natives_sec_blob.dat`（`ru.bluecat.android.xposed.mods.appsettings` APK，额外发现的加密载荷，非 SO） | 840,144B 高熵密文 | 从反编译代码找到 `SimpleCrypt("veXR89fv5n8vdJRVbc8hNsrpJsNQfGyZ")` → AES-256-ECB 解密 → dex 035 | `so_decrypted/appsettings_natives_sec_blob/{classes.dex(840,128B),sources/（331 java）}` |

## 3. 商业保护型 SO（运行时保护，非整文件加密）

以下 5 个是网易易盾（NetEase Yidun）与支付宝 SecurityGuard 的原生保护库。ELF 头/program header/部分动态导入与 `JNI_OnLoad` 可读、init_array 为有效 ARM 初始化 stub，但字符串表/关键逻辑被混淆加密（多数 `strings` 为不可读噪声），属于运行时保护；静态无法整文件解密出原文，需要设备端内存 dump/Frida 动态脱壳（当前 adb 未连接）。

| 应用 | 库 | 大小 | 熵 | 说明 |
|---|---|---|---|---|
| com.eg.android.AlipayGphone | `libsgmainso-6.4.163.so` | 677,704 B | 7.05 | 支付宝 SecurityGuard 原生保护库 |
| com.netease.xtc.cloudmusic | `libnesec-x86.so` | 1,026,804 B | 7.26 | 网易易盾（Yidun）保护库 |
| com.netease.xtc.cloudmusic | `libnesec.so` | 651,060 B | 7.27 | 网易易盾（Yidun）保护库 |
| com.netease.xtc.cloudmusic | `libnetmobsec-4.4.7.so` | 569,448 B | 7.23 | 网易易盾（Yidun）保护库 |
| com.netease.xtc.cloudmusic | `libpoison.so` | 541,748 B | 7.23 | 网易易盾（Yidun）保护库 |

> 同类名字命中但实际为普通功能库：`libnesdk.so`、`libfpGenerate.so`（网易云网络/指纹 SDK，字符串可读，正常 ELF）。

## 4. 占位 / 模型数据 SO（非代码）

- 0 字节占位 `.so`（16 个，无需解密）：
  - `XTCVideoChat`：`libagora_udrm3_extension.so`
  - `com.netease.xtc.cloudmusic`：`libMMASignature.so`
  - `com.netease.xtc.cloudmusic`：`libagora-rtc-sdk-jni.so`
  - `com.netease.xtc.cloudmusic`：`libndkbitmap.so`
  - `com.netease.xtc.cloudmusic`：`libnecmAACDec.so`
  - `com.netease.xtc.cloudmusic`：`libnecmH264Dec.so`
  - `com.netease.xtc.cloudmusic`：`libnecmMP3Dec.so`
  - `com.netease.xtc.cloudmusic`：`libnecmMediaCodecJDec.so`
  - `com.netease.xtc.cloudmusic`：`libnecmMediaCommon.so`
  - `com.netease.xtc.cloudmusic`：`libnecmMediaGift.so`
  - `com.netease.xtc.cloudmusic`：`libnecmMediaInfo.so`
  - `com.netease.xtc.cloudmusic`：`libnecmMediaPlayer.so`
  - `com.netease.xtc.cloudmusic`：`libns.so`
  - `com.netease.xtc.cloudmusic`：`libpatcher.so`
  - `com.netease.xtc.cloudmusic`：`libtracepath.so`
  - `com.netease.xtc.cloudmusic`：`libxyvodsdk.so`
- 模型/数据文件（6 个，明文数据）：
  - `XTCAlbum`：`libvad.dnn.so`
  - `XTCCamera`：`libvad.dnn.so`
  - `XTCWeichat`：`libbd_easr_s1_merge_normal_20151216.dat.so`
  - `XTCWeichat`：`libvad.dnn.so`
  - `com.xtc.weichat`：`libbd_easr_s1_merge_normal_20151216.dat.so`
  - `com.xtc.weichat`：`libvad.dnn.so`

## 5. 复检命令

```bash
cd /home/ashm/xtc-z9-dump-20261227/analysis/rev/full
wc -l so/so_index.tsv so/so_audit.tsv
awk -F'\t' 'NR>1 && $10=="False"{print $2,$6,$8,$9}' so/so_index.tsv   # 非 ELF 列表
awk -F'\t' 'NR>1 && $9 ~ /HIGH_ENT_RODATA|PROTECT_NAME|ZIP_AS_SO/{print $2,$4,$5,$7,$8,$9}' so/so_audit.tsv
```

---

## 6. 2026-12-29 晚补充：78 个 adb 补拉 App 的 SO 审计与解密

- 来源：`device_apks/` 78 个 APK（直接 `adb pull`，md5 校验，未写设备）；提取范围包含 `lib/**/*.so` 与 `assets/*.so`（360 加固的 `assets/libjiagu*.so` 也纳入），输出 `so/device/<pkg>/<abi|assets>/`。
- 数量：新增 **911 个 `.so` 条目**（781.8MB，316 个不同文件名）；其中 904 个有效 ELF，7 个非 ELF。合并后全库 **1599 个条目、1328.9MB、482 个不同文件名**（索引：`so/so_index.tsv` + `so/so_device_index.tsv`；审计：`so/so_audit.tsv`）。
- 7 个非 ELF：1 个 ZIP-as-SO（Quark `libsgmain.so`，已解密，见下）；1 个文本版本号（Quark `libsgmainso.version.so` = `"6.7.250903"`）；5 个百度语音/VAD 模型数据（`MODEL_DATA`，明文数据，无需解密）。
- 新增高熵 `.rodata` 16 个，全部为正常 SDK/模型（`libhdcklib.so`、`libmsc.so`、`libBaiduMapSDK_base`、`libqmp.so`、`libmnnkitcore.so`、`libaudiobase_v7a.so`、`libeval_core.so`、`libRendererCore.so` 等），非整文件加密。

### 6.1 已完成的解密

| 对象 | 原始状态 | 处理 | 产出 |
|---|---|---|---|
| `so/device/com.quark.clouddrive.watch/armeabi-v7a/libsgmain.so` | 不是 ELF，是 ZIP/APK：`com.alibaba.wireless.security.mainplugin` 6.7.250903（ZIP 内含 `classes.dex` 245,052B） | 解包 + 修 dex 校验 + jadx | `so_decrypted/Quark_libsgmain/{classes.dex,sources/（125 java）}` |
| 360 加固 VIP：`cn.dictcn...oxford_learnerdict_17204`、`oxford_necdict_17001`、`com.changba.watch`、`com.leoman.poem`、`com.mygolbs.mybuswatch` 的 `assets/libjiagu*.so` + 加密 classes.dex 尾部 | `classes.dex` 只有 4 个桩类，尾部为 `qh\0\1` 头+密文；`assets/libjiagu*.so` 为 360 加载器 | 运行 App 后从进程匿名 rwxp 内存区 dump 已解密原始 dex（`unpack_runtime.py`） | `unpacked/<pkg>__*.dex`（8 个 dex，39,576 类），再用 `run_unpacked_jadx.py` 反编译 |
| Tencent 乐固：`com.yuedong.sport` 的 `libshell-super.com.yuedong.sport.so` / `libshella-4.5.4.1.so` + 加密载荷 | `classes.dex` 仅 18 个桩类；`assets/o0oooOO0ooOo.dat` 192B | 运行 App 后 `/data/data/com.yuedong.sport/files/prodexdir/firstLoad/00O000ll111l_0..3.dex` 即解密 dex 038 | `unpacked/com.yuedong.sport__0..3.dex`（4 个 dex，28,522 类），再用 `run_unpacked_jadx.py` 反编译 |
| 漫犀加固（Manxi shell）：`cn.dictcn...sw_gjcydcd_10011`（`libmanxi.so`）、`swg_xdhycd_21004` / `swg_xhzd_21003`（`libmxldd.so` + `libvmd.so`） | `classes.dex` 只有 3 个桩类（`com.manxi.shell.*` / `com.mx.shell.*`），大段密文尾部 | 运行 App 后从 `/dev/ashmem/dalvik-DEX data`（10.4MB + ~0.6MB 两个区域）dump 解密 dex（`unpack_manxi.py`） | `unpacked/<pkg>__0.dex` / `__1.dex`（6 个 dex），再用 `run_unpacked_jadx.py` 反编译 |

### 6.2 运行时保护 / 加载器型 SO（非整文件加密，静态无法还原内部逻辑）

| 应用 | 库 | 大小 | 性质 |
|---|---|---|---|
| com.quark.clouddrive.watch | `libsgmainso-6.7.250903.so` | 2,499,616 B | 阿里 SecurityGuard 原生运行时保护库（无 section、字符串混淆/AVMP） |
| com.jxw.kdxxj.watch.xwktos | `libdexvmp.so` | 323,616 B | 梆梆系 DexVMP 运行库（正常 ELF，非整文件加密；dex 本身明文可反编译） |
| com.qyzqtmz.audiobook | `libzxprotect.so`（arm32/arm64） | 359,564 / 522,312 B | 运行时保护 SDK（`com/zx/a/...`，正常 ELF；dex 明文可反编译） |
| com.yuedong.sport | `libshell-super.com.yuedong.sport.so`、`libshella-4.5.4.1.so` | 226,672 / 6,004 B | 腾讯乐固壳加载器（非加密数据；解密 dex 已从 prodexdir 取得） |
| 5 个 360 加固 App | `assets/libjiagu{,_a64,_x86,_x64}.so`（13 个） | 713KB–1.18MB | 360 加固 VIP 加载器（无 section 的 ELF；解密 dex 已从内存取得） |
| 3 个漫犀加固字典 App | `libmanxi.so`、`libmxldd.so`、`libvmd.so`（共 9 个） | 359KB–992KB | 漫犀壳加载器 / VMD 运行时库（正常 ELF，非整文件加密；解密 dex 已从 ashmem 取得） |
| com.baidu.xtc.pan | `libbaiduprotect_sec_jni_facect.so` | 83,532 B | 百度人脸 SDK 的普通保护库，正常 ELF |

> 结论：新增 78 个 App 中没有发现整文件加密的普通 `.so`；唯一伪装成 SO 的 ZIP 容器（Quark `libsgmain.so`）已解开。加固 App 的 dex 均已通过运行时脱壳拿到明文并反编译，而不是只留下桩类。

