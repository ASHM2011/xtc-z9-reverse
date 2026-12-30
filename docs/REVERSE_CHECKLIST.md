# 小天才 Z9（ND01）逆向工程总清单 · 进度看板

> 生成时间：2026-12-28 ｜ 数据根目录：`/home/ashm/xtc-z9-dump-20261227/`
> 用途：**防止上下文丢失**。每次开始/结束逆向任务时更新本文件对应行的「状态」与「备注」。

## 0. 状态图例

| 标记 | 含义 |
|---|---|
| ✅ 已深挖 | 全量反编译 + 已出结论 |
| 🟪 单类深挖 | 仅对若干关键类做单类反编译分析 |
| 🟧 有源码待分析 | jadx 已有 java 输出（在 `/tmp/sysrev/<App>/sources`），但还没有人工结论 |
| 🟨 仅 triage | 已提取 manifest / 权限 / 导出组件 / URL / 域名 / 关键词，未反编译代码 |
| ⬜ 未开始 | 只出现在 bugreport 包清单里 |

## 1. 项目约定与工具链（恢复上下文必读）

- **设备**：小天才电话手表 Z9（ND01），Android 8.1，已 Magisk root，adb 序列号 `2302c57a`。
- **分区 dump**：`partitions/*.img` 共 56 个分区 raw，已与设备 `device_md5s.txt` 校验；`SHA256SUMS` 共 59 条。
- **userdata 部分恢复**：`userdata.partial.img`（稀疏，表观 27,782,520,320B），只含 0–2GiB 与 12–23GiB 两段（来自 `userdata.a.gz` 906,317,932B / `userdata.b.gz` 167,048,116B 流式抓取，未写设备）。
- **system 分区混淆**：ext4 前 8KB（superblock + GDT）用 32 字节循环 key XOR；key = 文件前 32 字节（明文处为 0）。已解密为 `analysis/system_fixed.img`，可直接 `debugfs -R "ls -l /app" analysis/system_fixed.img`。
- **XTC APK 无 classes.dex**：代码在 `oat/arm/*.vdex`（quickened dex）。carve 方法：搜 `dex\n03`，按 dex 头 `file_size` 截取，重算 adler32(offset 8)/sha1(offset 12)，见 `analyze_sysapps.sh`。
- **jadx**：`/home/ashm/tools/jadx/bin/jadx`（1.4.7）。
  - 全量：`JAVA_OPTS="-Xmx768m" /home/ashm/tools/jadx/bin/jadx -j 1 --no-res --show-bad-code <dex> -d <out>`
  - 大 APK 防 OOM：`--single-class <fqcn> --single-class-output <dir/>`，内存降到 `-Xmx480m`。
- **主机内存只有 4.9GB**：jadx 必须**串行只跑 1 个**；先 `free -m`；杀进程用明确 PID，**不要 `pkill -f <关键词>`**（会杀掉自己 shell，grep 同理用 `[x]` 技巧）。
- **红线**：禁止把手表 `/data` 里的内容写回手表（会自污染、体积膨胀，可能被后台云控）。所有产出只落主机。
- **设备连接**：adb 极易掉线；复活方式 `adb kill-server && adb start-server`，必要时 `sudo echo 0/1 > /sys/bus/usb/devices/1-4/authorized`；物理断连需用户重插。
- **toybox 坑**：`dd bs=4M` 不支持（用 `bs=1048576`）；`head -c` >2GiB 溢出；`tail -c +N` 32 位回绕。大偏移读取用设备端 `DumpRange`（app_process Java 64 位 seek）。
- **源码持久化**：原 `/tmp/sysrev`（661MB）与 `/tmp/xws_jadx`（410MB）已迁移到 `analysis/rev/full/sys/<App>/sources`，全量反编译产物统一在 `analysis/rev/full/`（见 §8）；`/tmp` 是 2.4GB tmpfs，大文件一律不要放 `/tmp`。
- **APK 版本说明**：`analysis/rev/sys/*` 里的 APK 取自 `/system` 与 `vendor` 分区镜像（出厂预装版本）；bugreport 里记录的是设备当前安装版本（部分已在 `/data/app` 更新，版本号可能更高）。

## 2. 总体进度

| 阶段 | 内容 | 状态 | 主要产出 |
|---|---|---|---|
| A | 全分区 dump + 校验（56 分区 + userdata 部分） | ✅ 完成 | `partitions/`、`MANIFEST.txt`、`SHA256SUMS`、`device_md5s.txt` |
| B | 镜像解密 / 文件系统解析 / bugreport 与日志分析 | ✅ 完成 | `analysis/system_fixed.img`、`analysis/xtcdata/` |
| C | 应用清点（bugreport 186 包） | ✅ 完成 | 本文件 §3（186 = 58 system + 5 vendor + 123 data/app） |
| D1 | 逆向类别 1：小天才系统级软件（35 + XTCService） | 🟨/🟧/🟪/✅ 混合 | `analysis/rev/sys/`（35 目录 triage 全齐）、`analysis/rev/xws/`、`analysis/rev/deep/` |
| D1-a | └ 深挖完成 2 个 | ✅ | `XTCService`（com.xtc.xws）、`XTCSysAgent`（com.xtc.systemagent） |
| D1-b | └ 单类深挖 1 个 | 🟪 | `XTCLauncher`（10 个关键类） |
| D1-c | └ 已有 java 源码待分析 11 个 | 🟧 | 见 §3.1 表格（`/tmp/sysrev/`） |
| D1-d | └ 仅 triage 22 个 | 🟨 | 见 §3.1 表格 |
| D2 | 逆向类别 2：小天才非预装应用（data/app 23 个） | ⬜ 未开始 | — |
| D3 | 逆向类别 3：第三方应用（81 个） | ⬜ 未开始 | — |
| D4 | 逆向类别 4：AOSP/高通/搜狗等系统组件（47 个） | ⬜ 未开始（可后置） | — |

### 2.1 已出结论的应用（摘要）

#### 2.1.1 XTCService — `com.xtc.xws`（版本 11.3.17.Develop_Qcom_AW_XtcService_J282_G9501dea9e9_D）— ✅

- **位置**：`/system/app/XTCService`；产出：`analysis/rev/xws/XTCService/`（APK、oat、carved `classes1.dex` 8,982,184B、`classes2.dex` 3,539,992B，已修校验；manifest 文本 `/tmp/xws_manifest.txt`；源码 `/tmp/xws_jadx/sources`，6461 java / 3751 类）
- **签名**：`EMAILADDRESS=yangwm@dw.gdbbk.com, CN=ywm, OU=XTC, O=BBKEDU, L=DongGuan`
- **组成**：11 个 service、17 个 receiver、9 个 provider，无 activity；`exported=true` 19 处（多为无权限导出）。
- **关键模块**：
  - `com.xtc.im` / `watch.im`：IM 长连接网关 `ws-gw.okii.com`、`watch-vn.imoo.com`、`watch-us.imoo.com`（分区域）。
  - `com.xtc.bigdata`：`BehaviorCollector` 行为采集；`MachineAttr` 含 `rooted` 字段；`SystemInfoUtils.isRoot()` 检测 `/system/bin/su`、`/system/xbin/su`；`UserAttr` 上报 userId 等。
  - `AntiAddictionImplV27`：实现 `android.app.AntiAddiction.IAntiAddictionManager`（系统级防沉迷）。
  - `com.xtc.nsfw`：内置 TFLite `nsfw_porn.tflite`（224×224）色情图片识别，`NSFWService` 无权限导出，`nsfwUpload` 上传。
  - `com.xtc.sensitiveword`：`SensitiveWordCheckProvider` 无权限导出（敏感词检查）。
  - `com.xtc.autoupdate`：`UpgradeRemoteService` / `UpgradeService` 无权限导出（热更新/升级）。
  - `KeepAliveXTCService`、`com.xtc.model.manager`、`com.xtc.assistantapi`（Directive/Payload）、`com.xtc.ultraframework`、联系人/通话记录 provider 导出。
  - `SharedManager` 含 `/system/bin/su` + `chmod 777` + `\nexit\n` 的 shell 片段。
  - manifest 笔误权限：`android.perminssion.WRITE_MEDIA_STORAGE`。
- **未解**：无权限导出组件（`exported=true` 共 19 处）的逐个调用链与权限缺失影响。

#### 2.1.2 XTCSysAgent — `com.xtc.systemagent`（2.4.27.AW_SysAgent_J99_G97de394）— ✅

- **位置**：`/system/app/XTCSysAgent`；产出：`analysis/rev/sys/XTCSysAgent/`（badging/permissions/manifest/urls/domains/keywords/dex），源码 `/tmp/sysrev/XTCSysAgent/sources`（2500 java）。
- **权限 38 个**：含 INSTALL_PACKAGES、REBOOT、CLEAR_APP_USER_DATA、SET_TIME、LOCATION、BODY_SENSORS、CALL_PHONE、PROCESS_OUTGOING_CALLS、READ_PHONE_STATE、INIT_DATA 等；组件 15（11 导出 / 10 无权限导出）。
- **云端下发通道**：`ImDataReceiver`（action `com.xtc.systemagent.im.data`，另有 `com.xtc.sys.secure.im` + 权限 `com.xtc.sys.secure.IM_FORWARD_PERM`，exported=true 无该权限保护）；`PushDataReceiver`（dealCollectionLog / dealLogStrategyInit）；`SysImService` 分发：
  - `TYPE_SECURE_FORWARD = 33002`（安全转发）
  - `TYPE_SET_RPM_MODE = 34001` → `RpmServeImpl` / `RpmPropUtil`（`com.xtc.rpm.ACTION.RpmValueFeed`）
  - `TYPE_SET_SYS_CONFIG = 34002` → `SysConfigServeImpl`（SysHttpProxy / SysConfigCbParam）
  - `TYPE_DELETE_SYS_FILE = 34003` → `ImDeleteFileServeImpl`
  - bean：`DeleteImContent{int id; String bindnumber; List<String> files}`、`RpmImContent{long id; int rpm_debug_value}`、`SysConfigImContent{int configAction; String configMsg; long id}`
- **SuperLog / 抓包采集服务**：AdspDumpServeImpl、CallFailureLogServeImpl(com.xtc.volte)、CallLogServeImpl、MobileNetLogServelmpl、ModemDumpServeImpl、ModemLogServeImpl、TcpDumpServeImpl、WifiLogServeImpl、LogCollectServiceImpl、LogStateServeImpl（七牛上传）；常量 PACKAGE_NAME_*：com.xtc.adsp_dump、com.xtc.modem_dump、com.xtc.i3launcher.modem.log.condition、com.xtc.i3launcher.cancel.modem.log、com.xtc.i3launcher.tcp.dump、com.xtc.wifi_log、com.xtc.mcudump、com.xtc.telephony.mobile_network、com.xtc.volte；`MIN_REMAIN_STORAGE_SPACE=314572800`；`persist.sys.superlog.disable`；tag `Log_`、`Launcher_system_`。
- **ShellUtil**：`execShellStr` / `exec` / `reboot(Context)` / `getCurrentBattery` / `getShutDownAndRebootProperties` / `systemShutdownOrAppCrashBehavior`；字符串：`LD_LIBRARY_PATH=/vendor/lib:/system/lib pm install `、`pm uninstall `、`/system/bin/ping -c`、`/system/bin/su`、`/system/xbin/su`。
- **监控/调试**：`WatchDrop`（传感器跌落检测）；`MonitorReceiver` 处理 `com.xtc.test.monitor.start/stop/dump`、属性 `sys.monitor.state.running`；`AdbBroadcastReceiver` 含 `com.xtc.i3launcher.ACTION.START_BATTERY_MONITOR`。
- **网络端点**：api-module.okii.com、api.watch.okii.com、pipeline.qiniu.com、uc.qbox.me。
- **无权限导出**：BootBroadcastReceiver、PushDataReceiver、ImDataReceiver、SystemCallFailureReceiver、CheckService、SecretCodeReceiver、HttpDnsContentProvider 等。
- **未解**：`ImDeleteFileServeImpl` 的删除目标路径是否有白名单（目前看是云端给任意路径，仅 bindnumber 绑定）。

#### 2.1.3 XTCLauncher — `com.xtc.i3launcher`（14.6.56.Develop_Qcom_AW_Launcher_J2650_G95a202a2d9）— 🟪

- **位置**：system 镜像 `/app/XTCLauncher`；产出：`analysis/rev/sys/XTCLauncher/`（triage 全套）、`analysis/rev/deep/` 10 个类反编译源码（原在 `/tmp/xl/`）。
- **规模**：78 权限、278 组件（197 导出 / 183 无权限导出）；6 个 dex。全量 jadx OOM，用 `--single-class` 逐类分析。
- **已深挖 10 类**（文件在 `analysis/rev/deep/`）：
  - `AlipayPasswordActivity.java` — exported=true 无权限；常量 `ACTION_START_ALIPAY_INTENT_DATA`、`FROM_CAMERA_MENU`；SharedPreferences `sp_alipay_password_today_error_count` / `total_error_count`；包名常量 `app_name_com_eg_android_AlipayGphone`（支付宝密码页/错误计数）。
  - `SelfStartProvider.java` — authority `com.xtc.launcher.self.start`；方法 METHOD_SELF_START / GET_LIST / GET_PACKAGE / GET_PACKAGE_SELF_START；extras EXTRA_SELF_START_LIST / PACKAGE / ENABLE（自启动白名单读写）。
  - `PasswordContentProvider.java` — authority `com.xtc.lockscreen`，权限 `UNLOCK_PASSWORD`（锁屏密码/解锁）。
  - `TotalAntiAddictionConfigProvider.java` — authority `com.xtc.i3launcher.anti.config`，无权限（防沉迷配置）。
  - `AppReviveService.java` — actions `com.xtc.im.app.revive.pushinfo` / `pushdata`（IM 保活拉起）。
  - `CloudServiceReceiver.java` — actions `com.xtc.migration.action.MIGRATE_DONE`、`com.xtc.initservice.action.FIRST_BIND_WATCH`（迁移/首次绑定）。
  - `InitDataServiceImpl.java` — FUNC_NAME_HTTPDNS_INFO=`httpdns_info`；NetInitData、WatchDataSettingBean、DbWatchAccount（初始化数据：账号/设置/HttpDNS）。
  - `TakeScreenshotService.java` — `com.android.systemui.screenshot.TakeScreenshotService`，要求 `com.android.systemui.PERMISSION_ACCESS_SCREENSHOT_SERVICE`；extras `screenshot_request`、`screenshot_save`（截屏）。
  - `FlipSnapService.java` — `SNAP_SHOT_SHOW`、`persist.sys.hall.snapshot.log`；监听视频通话 callin/start、workplan.ring.start、alarmclock.ALARM_VIEW_SHOWING、POWER_CONNECTED/DISCONNECTED、PHONE_STATE（翻腕/抬腕快照）。
  - `MonitorReceiver.java` — `com.xtc.test.monitor.*`（与 BlockMonitorReceiver 配合）。
- **其它已确认组件**：`ForbidActivity`、`DisabledForbidActivity`、`ModeDialWhiteProvider`（`com.xtc.contact.provider.classmode`）、`OfficialDisabledProvider`、`AbnormalDisabledProvider`、`InstallAppService`（`com.xtc.clockwidget.module.upgrade.service.InstallAppService`，导出）、`DownloadService`、`LaunchAppService`、`TransparentVideoService`（`content://com.xtc.transparent.video`，素材在 `/vendor/res/theme/transparent_video/`）、`TrafficService`、`MonitorReceiver`。
- **导出 provider 面**：AppProvider(com.xtc.i3launcher)、WatchDataProvider(com.xtc.watch.status.data)、DeviceInfoProvider(com.xtc.business.iot)、XtcSensorProvider(com.xtc.xtcsensor)、SportSummaryProvider、HeartRateContentProvider(com.xtc.heartrate)、MotionContentProvider、FunDataProvider、ModuleDataProvider、GdprDataProvider、OauthRelationProvider、PersonalAuthProvider、DomainConfigFileProvider(com.xtc.i3launcher.domain-provider)、HttpBigdataProvider、HttpDnsContentProvider、UserBehaviorProvider、ServerTimeProvider、ThemeServerProvider、PresetIconProvider(com.xtc.launcher.preset.icon)、PresetIconAccountProvider、AppDataProvider(com.xtc.appdata)、WatchAccountProvider(com.xtc.initservice.watchaccount)。
- **关键 action**：com.xtc.initservice.action.ANTI_ADDICTION / ANTI_SINGLE_ADDICTION(_FRONT_/_BG_) / INIT_SUCCESS、com.xtc.initservice.action.START_BACKUP、ACTION_START_CLOUD_RESTORE_CHECK、UNLOCK/PASSWORD_OR_ERROR_SHOW。
- **外联域名**：da.eebbk.net:80/v3/receiveFile、watchcdn.okii.com、xtc.io、api.watch.okii.com、cip.cc、bot.whatismyipaddress.com、google.cn/generate_204、172.28.10.19:8080/codingnow/fileupload（内网 IP）。
- **未解**：① httpdns / DomainConfigFileProvider 里域名配置来源与可改写性；② AdbBroadcastReceiver 行为（反编译不完整）；③ 其余 268 个组件未逐类分析。

## 3. 全部应用清单（186 个）

> bugreport 来源：`analysis/xtcdata/Logs_Collector/Folder_20261227/bugreport_2026-12-27-19-49-08.txt` 的 `Package [...]` 记录，去重后 186 个 = 58 个 `/system` + 5 个 `/vendor` + 123 个 `/data/app`（其中 42 个 `com.xtc.*`）。
>
> 对账：186 = 35（§3.1 中属于 bugreport 的 35 行）+ 23（§3.2）+ 81（§3.3）+ 47（§3.4）。§3.1 共 36 行，多出的 `XTCSystemUpdate`（`com.xtc.systemupdate_i11`）只存在于 system 镜像，不在 bugreport 的已安装包记录里（bugreport 中仅有其广播 action `com.xtc.systemupdate.*`）。

### 3.1 小天才系统级软件（35 个已 triage 目录 + XTCService = 36 行）

> 组件列 = 总组件数 / 导出数 / 导出且无 permission 保护数（按 `manifest.txt` 解析，**含隐式 intent-filter 导出**）。敏感权限列为关键字映射后的摘要。各应用 detail 文件：`analysis/rev/sys/<目录>/{badging,permissions,manifest,urls,domains,keywords}.txt` + `dex/`。

| 状态 | 名称 | 目录 | 包名 | APK 版本 | 权限数 | 组件(总/导/无权限) | 敏感权限 | 破解情况 / 备注 |
|---|---|---|---|---|---|---|---|---|
| ✅ 已深挖 | systemAgent | `XTCSysAgent` | `com.xtc.systemagent` | 2.4.27.AW_SysAgent_J99_G97de394 | 38 | 15/11/10 | 开机,体征,改时间,拨号,机主信息,监听拨号,装包,读存储,写存储,初始化数据,重启,清数据,改WiFi,发短信,读短信,收短信,定位,粗定位,强停,改电话状态,写媒体,DNS读,写设置,读日志 | 见 §2.1.2。云端 IM 指令通道：删系统文件/改 RPM/改系统配置；装/卸包、重启、清数据、superlog 采集；全量反编译 2500 java（/tmp/sysrev/XTCSysAgent） |
| 🟪 单类深挖 | 手表桌面 | `XTCLauncher` | `com.xtc.i3launcher` | 14.6.56.Develop_Qcom_AW_Launcher_J2650_G95a202a2d9 | 78 | 278/197/183 | 强停,蓝牙特权,初始化数据,通讯录,改通讯录,录音,拨号,机主信息,监听拨号,读存储,写存储,改WiFi,发短信,读短信,收短信,定位,粗定位,关机,相机,音频配置,杀后台,挂载,Usage,改配置,流量史,改时间,装包,重启,清数据,改电话状态,连接内部,活动监视,悬浮窗,开机,写设置,写安全设置,特权拨号,通话记录,写通话记录,全包可见,广域读,广域写,DNS读,任务,读日志,写媒体 | 见 §2.1.3。6 dex/278 组件；已单类反编译 10 个关键类（analysis/rev/deep/），全量 jadx 会 OOM，待分批/单类继续 |
| 🟧 有源码待分析 | 天才云 | `XTCCloudService` | `com.xtc.cloudservice` | 1.2.51.Develop_AW_CloudService_J87_Gb001caa_Da152d2fe | 16 | 29/14/13 | 全包可见,读存储,写存储,机主信息,广域读,广域写,改WiFi,写媒体,DNS读 | 天才云（备份/恢复/迁移）；5584 java（日志停在 91%，被手动中止）；QUERY_ALL_PACKAGES+BACKUP_RESTORE；13 个无权限导出组件 |
| 🟧 有源码待分析 | 爱趣拍 | `XTCFunPhoto` | `com.xtc.funphoto` | 7.4.50.Develop_AW_FunPhoto_J252_Gfb3ce4d | 18 | 38/19/18 | 录音,相机,音频配置,写存储,读存储,广域读,广域写,悬浮窗,系统相机,DNS读 | 爱趣拍（AI 相机/视频）；6229 java（曾 OOM，需确认源码完整）；录音+SYSTEM_CAMERA+悬浮窗 |
| 🟧 有源码待分析 | 运动 | `XTCSport` | `com.xtc.sport` | 11.6.33.Develop_AW_Sport_J645_Ga36bcdc_D | 25 | 126/16/15 | 通讯录,粗定位,定位,相机,体征,读存储,写存储,杀后台,广域读,广域写,DNS读,改WiFi,悬浮窗 | 运动（跑步/骑行/心率）；5798 java（曾 OOM）；定位+体征+相机+通讯录+杀后台 |
| 🟧 有源码待分析 | 个人中心 | `XTCPersonalCenter` | `com.xtc.personalcenter` | 1.3.95.Develop_Qcom_AW_PersonalCenter_New_J328_G6bebc2c32_Dcfe06620 | 21 | 57/19/18 | 改WiFi,写存储,重启,悬浮窗,通讯录,写设置,写安全设置,广域读,广域写,DNS读,读存储,写媒体 | 个人中心（账号/勋章）；5316 java（OOM 部分）；REBOOT+WRITE_SECURE_SETTINGS+通讯录 |
| 🟧 有源码待分析 | 拍立查 | `XTCPhotoLearn` | `com.xtc.photolearn` | 12.8.80.Develop_Qcom_AW_PhotoLearn_J305_G7bf954e3 | 12 | 23/10/9 | 相机,广域读,广域写,系统相机,DNS读 | 拍立查（拍照搜题/词典）；4695 java（2 error）；相机+SYSTEM_CAMERA |
| 🟧 有源码待分析 | 加好友 | `XTCBleAddFriends` | `com.xtc.bleaddfriend` | 5.0.61.Develop_Qcom_AW_BleAddFriend_J360_G46898779_D | 16 | 22/10/9 | 机主信息,改WiFi,蓝牙特权,广域读,广域写,DNS读,悬浮窗 | 加好友（蓝牙名册互加）；4360 java；BLUETOOTH_PRIVILEGED、显示 H5 页面组件导出 |
| 🟧 有源码待分析 | SelfTest | `XTCSelfTest` | `com.xtc.selftest` | 2026090906-173423 | 24 | 210/15/15 | 粗定位,定位,改WiFi,机主信息,相机,录音,音频配置,写设置,写安全设置,写存储,体征,重启 | 自检（硬件/传感器）；3238 java（6 error）；210 组件；定位/相机/录音/重启/写安全设置 |
| 🟧 有源码待分析 | 闹钟 | `XTCAlarmClock` | `com.xtc.alarmclock` | 5.4.60.Develop_Qcom_AW_AlarmClock_J368_G0bd64389 | 18 | 27/12/11 | 悬浮窗,录内音,音频配置,开机,机主信息,任务,广域读,广域写,改WiFi,DNS读,写媒体 | 闹钟；2401 java（jadx 日志停在 81%，需复核完整性）；含 CAPTURE_AUDIO_OUTPUT（录内音） |
| 🟧 有源码待分析 | MmiTest | `XTCMmiTest` | `com.xtc.mmitest` | 1.22_a4de926 | 36 | 12/3/3 | 相机,机主信息,开机,改电话状态,拨号,改WiFi,定位,粗定位,写存储,挂载,特权拨号,录内音,录音,悬浮窗,强停,读存储,写设置,写安全设置,关机,重启,NFC | 工厂 MMI 测试；647 java；36 权限（拨号/特权拨号/相机/录音/录内音/重启/关机/写安全设置/挂载/强停/NFC）；优先深挖（工厂指令面） |
| 🟧 有源码待分析 | XTCValidationTest | `XTCValidationTest` | `com.xtc.validationtest` | 1.0.020210120 | 9 | 4/1/1 | 粗定位,改WiFi,机主信息,相机 | 产线校验；72 java（体量小可快速看完）；ValidationService 无权限导出 |
| 🟧 有源码待分析 | AppQualitySupervisor | `AppQualitySupervisor` | `com.xtc.aqs` | 2026033101-102921 | 0 | 1/1/0 |  | 质量/埋点自检；31 java（fix_and_jadx.sh 修好 17 类）；无权限、无无权限导出 |
| 🟨 仅 triage | 相册 | `XTCAlbum` | `com.xtc.album` | 1.2.83.Develop_AW_Album_J304_Gf39631c | 23 | 67/34/32 | 读存储,写存储,改WiFi,开机,改WiFi配置,用户管理,悬浮窗,通讯录,收短信,读短信,广域读,广域写,DNS读,写媒体 | 相册（4 dex）；额外申请 读/收短信、通讯录、MANAGE_USERS、OVERRIDE_WIFI_CONFIG，超出相册职能需查因；34 导出/32 无权限导出组件 |
| 🟨 仅 triage | 应用中心 | `XTCAppUpdate` | `com.xtc.appupdate` | 5.7.81.Develop_Qcom_AW_AppUpdate_J453_Gf51e81c2_D8fd5bc17 | 17 | 47/22/21 | 改WiFi,写存储,读存储,悬浮窗,重启,改电话状态,广域读,广域写,DNS读,写媒体 | 应用中心/应用分发（2 dex）；REBOOT、MODIFY_PHONE_STATE、LOCATION；外联 pipeline.qiniu.com / uc.qbox.me / uplog.qbox.me；优先深挖 APK 安装链路 |
| 🟨 仅 triage | 相机 | `XTCCamera` | `com.xtc.camera.app` | 13.1.43.Develop_AW_Camera_J561_Gead59b9_D_Camera | 28 | 43/27/26 | 录音,机主信息,读存储,写存储,改WiFi,开机,粗定位,改WiFi配置,用户管理,悬浮窗,相机,广域读,广域写,DNS读,写媒体 | 相机；相机+录音+粗定位+MANAGE_USERS；DoH 查询 223.6.6.6 / 8.8.8.8 dns-query；27 导出/26 无权限导出 |
| 🟨 仅 triage | NFC公交地铁卡 | `XTCCardPack` | `com.xtc.cardpack` | 7.7.50.Develop_AW_CardPack_J196_Gf1153e2 | 21 | 36/19/17 | 写安全设置,真实任务,机主信息,NFC,智能卡,读存储,写存储,音频配置,广域读,广域写,DNS读,改WiFi | NFC 公交/门禁卡；WRITE_SECURE_SETTINGS+NFC+SMARTCARD+REAL_GET_TASKS；回传 smartwatch.qiniucdn.com |
| 🟨 仅 triage | 数据中心 | `XTCDatacenter` | `com.xtc.datacenter` | 13.0.50.Develop_Qcom_AW_DataCenter_J663_Gc74f942a80 | 34 | 59/41/38 | 体征,粗定位,定位,相机,改WiFi,机主信息,写存储,写设置,录音,悬浮窗,通讯录,读存储,挂载,广域读,广域写,DNS读 | 数据中心（位置/体征/运动/设备数据汇聚）；高德+百度定位 SDK 域名；相机/录音/通讯录/MOUNT_UNMOUNT_FILESYSTEMS；38 个无权限导出组件；优先深挖 |
| 🟨 仅 triage | 健康监测 | `XTCHealthCheck` | `com.xtc.healthcheck` | 1.9.25.Develop_Qcom_AW_Health_J328_G185741b | 12 | 44/20/19 | 体征,广域读,广域写,DNS读,改WiFi,悬浮窗 | 健康监测（心率/血氧/体温/睡眠/呼吸训练）；BODY_SENSORS；权限面相对小 |
| 🟨 仅 triage | 智能识物 | `XTCIntelligentIdentify` | `com.xtc.intelligentIdentify` | 6.5.51.Develop_Qcom_AW_IntelligentIdentify_J290_G377fb6f | 14 | 12/6/5 | 相机,系统相机,广域读,广域写,DNS读,改WiFi | 智能识物（相机识别）；相机+SYSTEM_CAMERA；5 个无权限导出 |
| 🟨 仅 triage | 短信 | `XTCMessage` | `com.xtc.message` | 5.8.02.Develop_AW_Message_J134_G9ab3018 | 15 | 36/17/12 | 读短信,收短信,发短信,写设置,任务,通讯录,广域读,广域写,DNS读 | 短信；SMS 全套+通讯录；12 个无权限导出 |
| 🟨 仅 triage | 换表助手 | `XTCMigration` | `com.xtc.migration` | 7.8.00.Develop_Qcom_AW_Migration_J384_Gcb82cab6 | 17 | 17/9/8 | 改WiFi,写存储,读存储,定位,粗定位,写设置,机主信息,广域读,广域写,写媒体,DNS读 | 换表助手（数据迁移）；定位+存储；含无权限导出 DebugReceiver，重点看 |
| 🟨 仅 triage | 好友圈 | `XTCMoment` | `com.xtc.moment` | 5.5.70.Develop_AW_Moment_J649_G1fdb7ff_Dc3e4609c | 25 | 65/30/29 | 写存储,读存储,定位,粗定位,通讯录,任务,杀后台,全包可见,广域读,广域写,改WiFi,悬浮窗,DNS读,写媒体 | 好友圈（图片社交）；定位+通讯录+QUERY_ALL_PACKAGES+杀后台；29 个无权限导出 |
| 🟨 仅 triage | 计步 | `XTCMotion` | `com.xtc.motion` | 5.2.50.AW_Motion_J43_Ge0c254d_De5133630 | 13 | 13/5/4 | 通讯录,广域读,广域写,DNS读,写媒体,改WiFi | 计步/步数；通讯录权限需查明；CodeCoverageReceiver 无权限导出 |
| 🟨 仅 triage | 手表设置 | `XTCSetting` | `com.xtc.setting` | 14.6.10.Develop_Qcom_AW_Setting_J1163_G874330e92 | 38 | 196/88/86 | 拨号,改WiFi,改时间,关机,粗定位,定位,开机,挂载,写存储,重启,悬浮窗,机主信息,读短信,写设置,写安全设置,广域读,广域写,读存储,写媒体,DNS读 | 手表设置；196 组件 / 88 导出 / 86 无权限导出；拨号/短信/重启/关机/改时间/写安全设置；高价值 |
| 🟨 仅 triage | SystemUI | `XTCSystemUI` | `com.android.systemui` | 1.8.00.Develop_AW_XtcSystemUI_J168_Gc23339b | 42 | 16/8/5 | 开机,读存储,写存储,写媒体,dump,写设置,状态栏,写安全设置,改WiFi,悬浮窗,录音,广域读,广域写,DNS读 | SystemUI（com.android.systemui 被替换为 XTC 版 1.8.00）；42 权限含 WRITE_SECURE_SETTINGS/DUMP/录音；SystemControlService 无权限导出 |
| 🟨 仅 triage | 系统升级 | `XTCSystemUpdate` | `com.xtc.systemupdate_i11` | 5.8.51.Develop_Qcom_AW_SystemUpdate_J346_G4300435 | 25 | 32/26/24 | 开机,改WiFi,机主信息,重启,写存储,挂载,悬浮窗,写媒体,定位,广域读,广域写,DNS读,读存储 | 系统升级 OTA；REBOOT+MOUNT_UNMOUNT_FILESYSTEMS+定位；26 导出/24 无权限导出；高价值（固件校验/刷机通道） |
| 🟨 仅 triage | 个性主题 | `XTCTheme` | `com.xtc.theme` | 14.6.50.Develop_Qcom_AW_Theme_J879_G56acf56a3 | 18 | 110/59/58 | 写存储,读存储,杀后台,强停,广域读,广域写,写媒体,改WiFi,悬浮窗,DNS读 | 个性主题（主题商店）；110 组件 / 59 导出 / 58 无权限导出；强停/杀后台 |
| 🟨 仅 triage | 时间大师 | `XTCTimeManager` | `com.xtc.timemanager` | 1.3.52.Develop_Qcom_AW_TimeManager_J34_G1727ab7_Da6765e37 | 14 | 53/23/22 | 读存储,开机,通讯录,广域读,广域写,DNS读,写媒体 | 时间大师（待办/计时/课程表）；通讯录权限需查明；22 个无权限导出 |
| 🟨 仅 triage | 时光记忆 | `XTCTimeMemory` | `com.xtc.timememory` | 5.2.90.Develop_Qcom_AW_TimeMemory_J183_G3931934_D24fb1220 | 15 | 56/16/15 | 任务,读存储,广域读,广域写,改WiFi,DNS读,写媒体,悬浮窗 | 时光记忆（回忆/发布）；15 个无权限导出；悬浮窗 |
| 🟨 仅 triage | 天才助手 | `XTCVAssistant` | `com.xtc.vassistant` | 1.9.01.Develop_AW_Vassistant_J378_G2f40ec0 | 14 | 38/19/18 | 录音,重启,写安全设置,读存储,广域读,广域写,DNS读 | 天才助手（语音助手）；录音/重启/写安全设置；KeepAliveService 等 18 个无权限导出 |
| 🟨 仅 triage | 视频通话 | `XTCVideoChat` | `com.xtc.videochat` | 7.1.08.Develop_AW_VideoChat_J696_Gd2e550e | 17 | 18/8/7 | 写设置,强停,相机,录音,机主信息,读存储,通讯录,广域读,广域写,写媒体,系统相机,DNS读,悬浮窗 | 视频通话；相机+录音+通讯录+强停；7 个无权限导出 |
| 🟨 仅 triage | 天气 | `XTCWeather` | `com.xtc.weather` | 5.4.71.Develop_AW_Weather_J149_G7f3cfe0 | 15 | 24/14/12 | 粗定位,定位,广域读,广域写,DNS读 | 天气；定位；12 个无权限导出 |
| 🟨 仅 triage | 微聊 | `XTCWeichat` | `com.xtc.weichat` | 5.8.71.Develop_Qcom_AW_Weichat_J1008_Gb2d7fc36f7 | 34 | 132/56/53 | 写存储,录音,音频配置,任务,通讯录,杀后台,粗定位,定位,改配置,全包可见,读存储,改WiFi,悬浮窗,蓝牙特权,广域读,广域写,机主信息,DNS读,写媒体 | 微聊（IM/语音/视频，6 dex）；34 权限含定位/通讯录/录音/蓝牙特权/QUERY_ALL_PACKAGES；56 导出/53 无权限导出；高价值（与家长端/云端 IM 通信） |
| 🟨 仅 triage | Phone | `XtcInCallUI` | `com.xtc.xtcdialer` | 8.1.0 | 44 | 3/2/0 | 拨号,通讯录,改通讯录,通话记录,写通话记录,账户,定位,粗定位,监听拨号,NFC,机主信息,音频配置,改电话状态,写存储,写设置,开机,发短信,悬浮窗,用户管理,通话体验,相机,跨用户 | 通话/拨号 UI（com.xtc.xtcdialer，版本号沿用 8.1.0）；44 权限含跨用户/用户管理/发短信/通话记录；manifest 仅 3 个组件（极简，待确认是否动态注册） |
| ✅ 已深挖 | XTCService | `analysis/rev/xws/XTCService` | `com.xtc.xws` | 11.3.17.Develop_Qcom_AW_XtcService_J282_G9501dea9e9_D | 26 | 11 服务/17 接收器/9 提供者，导出 19 处 | 见 §2.1.1 | 见 §2.1.1（6461 java，已出结论） |

### 3.2 其余小天才应用（data/app 安装，23 个，未 triage ⬜）

> 与 §3.1 同属 `com.xtc.*`，但在 bugreport 里位于 `/data/app` 且不在已 triage 的 35 个之内。

| 状态 | 包名 | 版本 | 路径 | 说明（按包名/版本推断） |
|---|---|---|---|---|
| ⬜ 未开始 | `com.xtc.calculator` | 1.3.70.Develop_AW_Calculator_J28_Gc22b41c_Da152d2fe | `/data/app/com.xtc.calculator-IRRmc65k4oRMXn__R136ow==` | 计算器 |
| ⬜ 未开始 | `com.xtc.calendar` | 1.4.50.Develop_AW_Calendar_J31_Gcceb332_D24bc90fd | `/data/app/com.xtc.calendar-lsWYxGuNtzw5VOsNMRZ-_A==` | 日历 |
| ⬜ 未开始 | `com.xtc.devicemanager` | 6.3.60.Develop_AW_Devicemanager_J110_G0928915 | `/data/app/com.xtc.devicemanager-81sxCu2ftt1VZfz_yyTZ7A==` | 设备管理（设备信息/管理） |
| ⬜ 未开始 | `com.xtc.equitycard` | 1.7.34.Develop_AW_EquityCard_J196_G2a80354_D | `/data/app/com.xtc.equitycard-qlh_zHK3jkD38neEgDC2sQ==` | 权益卡/权益 |
| ⬜ 未开始 | `com.xtc.fm.qingting` | 2.7.23 | `/data/app/com.xtc.fm.qingting-FEQML50JJjkpsUwBi9e5ZA==` | 蜻蜓 FM 手表版 |
| ⬜ 未开始 | `com.xtc.freematch` | 1.7.50.Develop_AW_FreeMatch_J53_Gd5c1159 | `/data/app/com.xtc.freematch-Q_kyTZIdhLzYY_LzjJI6aw==` | 自由匹配/对战 |
| ⬜ 未开始 | `com.xtc.funride` | 1.2.00.Develop_AW_SportRide_J68_Gc90c76a_D | `/data/app/com.xtc.funride-mjTUsguXL9YJhTSfIGjneQ==` | 趣味骑行 |
| ⬜ 未开始 | `com.xtc.growthrecord` | 1.0.11.Develop_AW_GrowthRecord_J9_G8a13a0d_Da6765e37 | `/data/app/com.xtc.growthrecord-aZBGvBWBaP_CMRyI4ib03g==` | 成长记录 |
| ⬜ 未开始 | `com.xtc.habit` | 1.8.00.Develop_AW_Habit_J44_Gf406cf2 | `/data/app/com.xtc.habit-mAhKK7dyq9GMk7p30vr1fQ==` | 习惯打卡 |
| ⬜ 未开始 | `com.xtc.navi.ordinary` | 11.5.00.Develop_AW_Navigation_J146_G1804f92 | `/data/app/com.xtc.navi.ordinary-gPkrL__5eHlSKYZrpb1Wdg==` | 导航（普通版） |
| ⬜ 未开始 | `com.xtc.periodhelper` | 1.5.0.Develop_AW_PeriodHelper_J49_G534132a | `/data/app/com.xtc.periodhelper-x5MuKapS55dGxB8EwL0JKw==` | 经期助手 |
| ⬜ 未开始 | `com.xtc.planetarydiary` | 1.3.56.Develop_AW_PlanetaryDiary_J95_Gae1aecf_Da152d2fe | `/data/app/com.xtc.planetarydiary-vjyecIYniKgDHSR7PYXdmQ==` | 星球日记 |
| ⬜ 未开始 | `com.xtc.podcast` | 1.2.51.Develop_AW_XtcStory_J88_G1bbb8c0_Da152d2fe | `/data/app/com.xtc.podcast-Y2O7RqI8h6TOIQLNPOevGA==` | 故事/播客（XtcStory） |
| ⬜ 未开始 | `com.xtc.schedule` | 1.0.50.Develop_AW_Schedule_J17_G6c39809_Da152d2fe | `/data/app/com.xtc.schedule-2JZHD5aAW-EwXCIRFnOO2Q==` | 日程/课程表 |
| ⬜ 未开始 | `com.xtc.shakeandshake` | 5.1.21.Develop_AW_Shake_J122_G269937a_Dfdcb86fe | `/data/app/com.xtc.shakeandshake-yKWmhjmY2wfzyHt__Pollw==` | 摇一摇 |
| ⬜ 未开始 | `com.xtc.soundrecorder` | 1.3.92.Develop_AW_SoundRecorder_J44_G7a9a273_Da152d2fe | `/data/app/com.xtc.soundrecorder-XUlL_4j4mF5n2AeQ9bebgQ==` | 录音机 |
| ⬜ 未开始 | `com.xtc.sportpk` | 4.9.60.Develop_AW_SportPk_J97_G1d8658a_D59a99d88 | `/data/app/com.xtc.sportpk-wk8_8vadTHgD15nYcGW8Kw==` | 运动 PK |
| ⬜ 未开始 | `com.xtc.stopclock` | 5.4.00.Develop_AW_StopClock_J122_G7165b55_D | `/data/app/com.xtc.stopclock-NiMLAi9loMgaLvMXcAPyDg==` | 秒表 |
| ⬜ 未开始 | `com.xtc.virtualself` | 5.2.62.Develop_AW_VirtualSelf_J200_Gdd2e4a9_Da7848ed7 | `/data/app/com.xtc.virtualself-LPtiXKnSmVjnItmRlbpUyA==` | 虚拟形象（VirtualSelf） |
| ⬜ 未开始 | `com.xtc.vlog` | 11.6.11.Develop_AW_Vlog_J201_Gcdfc961_Debbc3730 | `/data/app/com.xtc.vlog-UTzXlJ8Ti038XxHCxzT20A==` | Vlog |
| ⬜ 未开始 | `com.xtc.workplan` | 5.2.00.Develop_AW_WorkPlan_J102_Gdf00aa9_D4b0aa539 | `/data/app/com.xtc.workplan-2RVIIFcM79R1NlumV8yxPQ==` | 计划（工作/学习计划） |
| ⬜ 未开始 | `com.xtc.worldclock` | 1.2.00.Develop_AW_WorldClock_J28_G216e673_Da152d2fe | `/data/app/com.xtc.worldclock-MACnTwV9ivQTGt0JS8QhZQ==` | 世界时钟 |
| ⬜ 未开始 | `com.xtc.xtcime` | 1.7.5 | `/data/app/com.xtc.xtcime-4lydab9t6wk4tIKTDZpYZQ==` | 小天才输入法 |

### 3.3 第三方应用（data/app，81 个，未开工 ⬜）

| 状态 | 包名 | 版本 | 说明（按包名/版本推断） |
|---|---|---|---|
| ⬜ 未开始 | `cn.dictcn.android.digitize.oxford_learnerdict_17204` | 1.0.636 | 牛津高阶学习词典 |
| ⬜ 未开始 | `cn.dictcn.android.digitize.oxford_necdict_17001` | 3.0.232 | 牛津现代英汉词典 |
| ⬜ 未开始 | `cn.dictcn.android.digitize.sw_gjcydcd_10011` | 1.1.023 | 古汉语常用字字典（商务） |
| ⬜ 未开始 | `cn.dictcn.android.digitize.swg_xdhycd_21004` | 2.0.230 | 现代汉语词典 |
| ⬜ 未开始 | `cn.dictcn.android.digitize.swg_xhzd_21003` | 3.0.638 | 新华字典 |
| ⬜ 未开始 | `cn.kuwo.wearplayer` | 2.4.7 | 酷我音乐手表版 |
| ⬜ 未开始 | `cn.wearbbs.note` | 3.1 | 手表便签（WearBBS） |
| ⬜ 未开始 | `com.app.android.yingfu.watch` | 1.0.2 |  |
| ⬜ 未开始 | `com.appshare.android.ilisten.watch` | 5.8.1212020 | 听力/听书类（ilisten） |
| ⬜ 未开始 | `com.baicizhan.watch` | 1.0.24 | 百词斩 |
| ⬜ 未开始 | `com.baidu.xtc.pan` | 1.0.86 | 百度网盘手表版 |
| ⬜ 未开始 | `com.changba.watch` | 4.7 | 唱吧 |
| ⬜ 未开始 | `com.clb.watch.seaworld` | 1.1.7 | 海洋世界（长隆） |
| ⬜ 未开始 | `com.coderstory.toolkit` | 2.1 | CorePatch（绕过签名校验/Xposed 玩机工具） |
| ⬜ 未开始 | `com.dxqstudio.watchdict` | 1.2.0 | 手表词典 |
| ⬜ 未开始 | `com.eg.android.AlipayGphone` | 10.6.43.261119 | 支付宝手表版 |
| ⬜ 未开始 | `com.fancyar.watchstars` | 1.50 | 星空/识星（FancyAR） |
| ⬜ 未开始 | `com.fzbosun.watch.music` | 3.6.4 | 音乐播放器 |
| ⬜ 未开始 | `com.gan.genius` | 1.0.38 | genius 学习类 |
| ⬜ 未开始 | `com.grieferpig.papernome` | 1.1.50.Develop_AW_PaperNome_J17_G7e105fb | 纸诺/笔记（PaperNome） |
| ⬜ 未开始 | `com.haoduyoudu.DailyAccounts` | 3.2.01.Develop_AW_DailyNotes_J28_Gb4b1105 | 日常记账 |
| ⬜ 未开始 | `com.hhdd.kada.watch` | 3.3.2 | 打卡 |
| ⬜ 未开始 | `com.hprt.geniuswatch` | 1.0.3 | 汉印（HPRT）错题打印机 |
| ⬜ 未开始 | `com.hprt.heyphoto.watch` | 1.0.0 | 汉印照片打印 |
| ⬜ 未开始 | `com.huanli233.systemplus` | 3.3.2 | SystemPlus（系统增强玩机工具） |
| ⬜ 未开始 | `com.igc.main` | 2.5.1 |  |
| ⬜ 未开始 | `com.ihuman.ff.watch` | 1.1.2 | 洪恩英语/识字 |
| ⬜ 未开始 | `com.ishowedu.peiyin.genius` | 2.2.19 | 少儿配音（爱秀） |
| ⬜ 未开始 | `com.jxw.kdxxj.watch.xwktos` | 1.1.3 | 课堂/学习（xwktos） |
| ⬜ 未开始 | `com.kagami.idioms` | V4.17 | 成语词典 |
| ⬜ 未开始 | `com.ks.kaishustory.watch` | 2.2.8 | 凯叔讲故事 |
| ⬜ 未开始 | `com.kugou.android.watch.lite` | 2.5.21 | 酷狗音乐手表版 |
| ⬜ 未开始 | `com.kugou.xtcwatchkgringtone` | 1.4.5 | 酷狗铃声（小天才定制铃声） |
| ⬜ 未开始 | `com.leoman.poem` | 3.05 | 诗词 |
| ⬜ 未开始 | `com.magic.ball.sport.watch` | 1.2.7 | 魔球运动 |
| ⬜ 未开始 | `com.meike.happypoetry` | 1.0.12 | 快乐古诗 |
| ⬜ 未开始 | `com.melody.audio_player_sd` | 3.1.9 | 本地音乐播放器 |
| ⬜ 未开始 | `com.moji.wear` | 1.4.6 | 墨迹天气手表版 |
| ⬜ 未开始 | `com.mygolbs.mybuswatch` | 2.3.6 | 实时公交 |
| ⬜ 未开始 | `com.netease.xtc.cloudmusic` | 2.9.121 | 网易云音乐手表版 |
| ⬜ 未开始 | `com.qingqikeji.blackhorse.xtc` | 1.1.00.Develop_AW_DiDiBike_J34_Gb864fff_Da3d8cce6 | 滴滴青桔单车手表版（版本名含 DiDiBike） |
| ⬜ 未开始 | `com.qinlin.edoor` | 1.0.5 | 门禁/校园（edoor） |
| ⬜ 未开始 | `com.qiwu.watch` | 2.4.810 | 奇雾/未知（qiwu） |
| ⬜ 未开始 | `com.qjkj.story` | 4.2.2 | 故事 |
| ⬜ 未开始 | `com.quark.clouddrive.watch` | 1.2.0.28 | 夸克网盘手表版 |
| ⬜ 未开始 | `com.qukan.witisports` | 1.1.5 | 微动/运动类（witisports） |
| ⬜ 未开始 | `com.qx.wysappmarket` | 3.6.1-CE | WYS 应用市场（CE 版） |
| ⬜ 未开始 | `com.qyzqtmz.audiobook` | 1.0 | 有声书 |
| ⬜ 未开始 | `com.saker.app.huhuwear` | 1.4.3 | 呼噜/未知（huhu） |
| ⬜ 未开始 | `com.sawa.tidenext` | Epsilon_6 | 潮汐：专注/冥想（Tide） |
| ⬜ 未开始 | `com.shuxuebaodian.formula` | 1.2.10 | 数学宝典（公式） |
| ⬜ 未开始 | `com.sinyee.babybus.story.xtcwatch` | 2.0.1 | 宝宝巴士故事（小天才定制） |
| ⬜ 未开始 | `com.sisensing.wear` | 01.04.03.00 | 思感（传感器/健康） |
| ⬜ 未开始 | `com.sohu.sohuvideo.watch` | 1.0.5 | 搜狐视频手表版 |
| ⬜ 未开始 | `com.solohsu.android.edxp.manager` | 2.2.5 | EdXposed Manager（Xposed 框架管理） |
| ⬜ 未开始 | `com.tencent.qqmusicwatch` | 2.1.4 | QQ 音乐手表版 |
| ⬜ 未开始 | `com.tencent.taxichild` | 1.1.2 | 腾讯出行（儿童打车） |
| ⬜ 未开始 | `com.tencent.upsport` | 2.0.3 | 腾讯运动 |
| ⬜ 未开始 | `com.tencent.wxpay.watch` | 1.2.2 | 微信支付手表版 |
| ⬜ 未开始 | `com.tgelec.zsxq` | 2.2.2.0 | 知识星球 |
| ⬜ 未开始 | `com.tme.karaokewatch` | 2.3.3.0 | 全民 K 歌手表版 |
| ⬜ 未开始 | `com.topjohnwu.magisk` | 25.2 | Magisk（root 管理） |
| ⬜ 未开始 | `com.wcp.next` | 1.2 |  |
| ⬜ 未开始 | `com.wsd.watch.drawai` | 1.0.4 | AI 绘画（drawAI） |
| ⬜ 未开始 | `com.wys.appmarket` | 4.1 | WYS 应用市场 |
| ⬜ 未开始 | `com.ximalayaos.wearkid` | 5.2.08.20_pre | 喜马拉雅儿童 |
| ⬜ 未开始 | `com.xueersi.abczone` | 1.00.04 | 学而思 ABC 英语 |
| ⬜ 未开始 | `com.xyani.museumtool` | V1.11 | 数字博物馆 |
| ⬜ 未开始 | `com.youdao.leduwatch` | 3.3.22 | 有道乐读 |
| ⬜ 未开始 | `com.youyou.starwalkkids2.xxsb` | 2.2.9 | 星步儿童（xxsb） |
| ⬜ 未开始 | `com.ytchildwatch.cnr.okii` | 2.0.1.452 | 央广/云听儿童（小天才定制） |
| ⬜ 未开始 | `com.yuedong.sport` | 4.0.4 | 悦动圈 |
| ⬜ 未开始 | `com.zcg.appmanager` | 1.2 | ZCG 应用管理（玩机工具） |
| ⬜ 未开始 | `com.zcg.xtcpatch` | 1.2 | ZCG 小天才补丁（玩机工具） |
| ⬜ 未开始 | `com.zx.kidwatch.cgm` | 02.01.00.00 | 动态血糖监测 CGM |
| ⬜ 未开始 | `ink.bishen.bishenwatch` | 1.3.73 |  |
| ⬜ 未开始 | `io.moreless.tide.okii` | 1.2.5 | 潮汐（小天才定制） |
| ⬜ 未开始 | `moye.installer.sine` | V2.0 | moye 安装器（玩机工具） |
| ⬜ 未开始 | `rj.huanli233.lingmarket` | 2.1.7 | 灵市场（第三方应用市场，玩机） |
| ⬜ 未开始 | `rnapkapp.xiaobty.btbb.cn` | 1.0.6 |  |
| ⬜ 未开始 | `ru.bluecat.android.xposed.mods.appsettings` | 1.5.1 | Xposed 模块：App Settings（按应用改权限/机型伪装） |

### 3.4 其他系统应用（AOSP / 高通 / 搜狗等，47 个，未开工 ⬜）

| 状态 | 包名 | 版本 | 路径 | 说明 |
|---|---|---|---|---|
| ⬜ 未开始 | `android` | 8.1.0 | `/system/framework/framework-res.apk` | Android 框架资源包（framework-res） |
| ⬜ 未开始 | `android.ext.services` | 1 | `/system/priv-app/ExtServices` | AOSP 扩展服务（ExtServices） |
| ⬜ 未开始 | `android.ext.shared` | 1 | `/system/app/ExtShared` | AOSP 共享库（ExtShared） |
| ⬜ 未开始 | `com.android.apps.tag` | 1.1 | `/system/priv-app/Tag` | NFC 标签读写（Tag） |
| ⬜ 未开始 | `com.android.bluetooth` | 8.1.0 | `/system/app/Bluetooth` | Android 蓝牙 |
| ⬜ 未开始 | `com.android.bluetoothmidiservice` | 8.1.0 | `/system/app/BluetoothMidiService` | 蓝牙 MIDI |
| ⬜ 未开始 | `com.android.carrierconfig` | 1.0.0 | `/system/priv-app/CarrierConfig` | 运营商配置 |
| ⬜ 未开始 | `com.android.carrierdefaultapp` | 8.1.0 | `/system/app/CarrierDefaultApp` | 运营商默认应用 |
| ⬜ 未开始 | `com.android.cellbroadcastreceiver` | 8.1.0 | `/system/priv-app/CellBroadcastReceiver` | 小区广播（紧急警报） |
| ⬜ 未开始 | `com.android.certinstaller` | 8.1.0 | `/system/app/CertInstaller` | 证书安装器 |
| ⬜ 未开始 | `com.android.defcontainer` | 8.1.0 | `/system/priv-app/DefaultContainerService` | 默认容器服务（APK 解压） |
| ⬜ 未开始 | `com.android.dreams.basic` | 8.1.0 | `/system/app/BasicDreams` | 基础屏保服务 |
| ⬜ 未开始 | `com.android.emergency` | 8.1.0 | `/system/priv-app/EmergencyInfo` | 紧急呼叫/信息 |
| ⬜ 未开始 | `com.android.inputdevices` | 8.1.0 | `/system/priv-app/InputDevices` | 输入设备管理 |
| ⬜ 未开始 | `com.android.location.fused` | 8.1.0 | `/system/priv-app/FusedLocation` | 融合定位（Fused Location） |
| ⬜ 未开始 | `com.android.nfc` | 8.1.0 | `/system/app/NfcNci` | NFC 服务（NfcNci） |
| ⬜ 未开始 | `com.android.packageinstaller` | 8.1.0 | `/system/priv-app/PackageInstaller` | 系统安装器 |
| ⬜ 未开始 | `com.android.phone` | 8.1.0 | `/system/priv-app/TeleService` | 电话服务（TeleService） |
| ⬜ 未开始 | `com.android.providers.contacts` | 8.1.0 | `/system/priv-app/ContactsProvider` | 联系人数据库 |
| ⬜ 未开始 | `com.android.providers.downloads` | 8.1.0 | `/system/priv-app/DownloadProvider` | 下载管理 |
| ⬜ 未开始 | `com.android.providers.media` | 8.1.0 | `/system/priv-app/MediaProvider` | 媒体数据库 |
| ⬜ 未开始 | `com.android.providers.settings` | 8.1.0 | `/system/priv-app/SettingsProvider` | 设置数据库 |
| ⬜ 未开始 | `com.android.providers.telephony` | 8.1.0 | `/system/priv-app/TelephonyProvider` | 电话/短信数据库 |
| ⬜ 未开始 | `com.android.proxyhandler` | 8.1.0 | `/system/priv-app/ProxyHandler` | 代理处理器（运营商应用） |
| ⬜ 未开始 | `com.android.server.telecom` | 8.1.0 | `/system/priv-app/Telecom` | 通话服务（Telecom） |
| ⬜ 未开始 | `com.android.settingslite` | 8.1.0 | `/system/priv-app/SettingsLite` | 轻量设置 |
| ⬜ 未开始 | `com.android.shell` | 8.1.0 | `/system/priv-app/Shell` | Shell（adb/root 入口） |
| ⬜ 未开始 | `com.android.statementservice` | 1.0 | `/system/priv-app/StatementService` | App Links 校验 |
| ⬜ 未开始 | `com.android.storagemanager` | 8.1.0 | `/system/priv-app/StorageManager` | 存储管理 |
| ⬜ 未开始 | `com.android.webview` | 61.0.3163.98 | `/system/app/webview` | Android WebView 61.0.3163.98 |
| ⬜ 未开始 | `com.qualcomm.qcrilmsgtunnel` | 8.1.0 | `/system/priv-app/qcrilmsgtunnel` | 高通 RIL 消息隧道 |
| ⬜ 未开始 | `com.qualcomm.qti.autoregistration` | 1.0 | `/system/app/AutoRegistration` | 高通自动注册 |
| ⬜ 未开始 | `com.qualcomm.qti.contextualmode` | 8.1.0 | `/system/priv-app/contextualmodedozeservice` | 高通情境模式/Doze |
| ⬜ 未开始 | `com.qualcomm.qti.ims` | 1.0 | `/system/app/imssettings` | IMS 设置（高通） |
| ⬜ 未开始 | `com.qualcomm.qti.lpa` | 8.1.0 | `/system/app/uimlpaservice` | eSIM LPA |
| ⬜ 未开始 | `com.qualcomm.qti.networksetting` | 8.1.0 | `/system/app/NetworkSetting` | 网络设置（高通） |
| ⬜ 未开始 | `com.qualcomm.qti.settings.ctsintenthandler` | 8.1.0 | `/system/priv-app/ctsintenthandler` | CTS 意图处理 |
| ⬜ 未开始 | `com.qualcomm.qti.simsettings` | 8.1.0 | `/system/app/SimSettings` | SIM 设置（高通） |
| ⬜ 未开始 | `com.qualcomm.qti.telephonyservice` | 8.1.0 | `/system/app/QtiTelephonyService` | 高通电话服务 |
| ⬜ 未开始 | `com.sogou.ime.wear` | 3.3.7.2311151620 | `/system/app/SogouImeWear` | 搜狗输入法手表版 3.3.7 |
| ⬜ 未开始 | `org.codeaurora.bluetooth` | 8.1.0 | `/system/app/BluetoothExt` | CAF 蓝牙扩展 |
| ⬜ 未开始 | `org.codeaurora.ims` | 1.0 | `/system/app/ims` | CAF IMS 协议栈 |
| ⬜ 未开始 | `org.simalliance.openmobileapi.service` | 3.2.1 | `/system/app/SmartcardService` | SIMalliance Open Mobile API（智能卡） |
| ⬜ 未开始 | `com.android.systemui.theme.dark` | 1.0 | `/vendor/overlay/SysuiDarkTheme` | SystemUI 深色主题 overlay |
| ⬜ 未开始 | `com.qualcomm.qti.poweroffalarm` | 8.1.0 | `/vendor/app/PowerOffAlarm` | 关机闹钟 |
| ⬜ 未开始 | `com.qualcomm.qti.qmmi` | 4.0 | `/vendor/app/Qmmi` | 高通 QMMI 工程测试 |
| ⬜ 未开始 | `com.qualcomm.timeservice` | 8.1.0 | `/vendor/app/TimeService` | 高通时间服务 |

## 4. 待办问题池 / 下一步候选

- **P1（系统级、已看到线索，建议优先）**
  - [ ] `XTCSysAgent` / `ImDeleteFileServeImpl`：删文件路径是否存在白名单/前缀校验（`DeleteImContent.files` 直接拼进删除命令？）。
  - [ ] `XTCLauncher` / `InitDataServiceImpl` + `DomainConfigFileProvider`（`com.xtc.i3launcher.domain-provider`）：httpdns_info / 域名配置下发内容与更新逻辑。
  - [ ] `XTCLauncher` / `AdbBroadcastReceiver`：`com.xtc.i3launcher.ACTION.START_BATTERY_MONITOR` 实际行为（单类反编译后再看）。
  - [ ] `XTCMmiTest`（647 java）+ `XTCValidationTest`（72 java）：工厂测试指令面、隐藏拨号码/广播入口。
  - [ ] `XTCSystemUpdate`：OTA 包签名校验是否可绕过、升级 URL 与下载器。
  - [ ] `XTCDatacenter`：数据汇聚/上报字段与位置源（高德/百度 SDK 使用方式）。
  - [ ] `XTCWeichat`：IM 协议与家长端通道、录音/通讯录上传。
- **P2**：`XTCAppUpdate`（应用分发/静默安装）、`XTCSetting`（系统开关/权限）、`XTCAlbum`（读短信/通讯录权限查因）、`XTCCloudService`（备份恢复）、`XTCMigration`（DebugReceiver）、`XTCSystemUI`（SystemControlService 无权限导出）。
- **全量待分析的已有源码（/tmp/sysrev）**：XTCAlarmClock、XTCBleAddFriends、XTCCloudService、XTCFunPhoto、XTCMmiTest、XTCPersonalCenter、XTCPhotoLearn、XTCSelfTest、XTCSport、XTCValidationTest、AppQualitySupervisor（共 11 个 🟧）。
- **类别顺序（用户要求：一次一个类别、逐个逆向、防崩溃/省内存）**：当前处于「系统软件」类别 → 之后依次：小天才非预装（§3.2 23 个）→ 第三方（§3.3 81 个）→ AOSP/高通系统组件（§3.4 47 个）。

## 5. 已产出文件索引

| 路径 | 内容 |
|---|---|
| `partitions/*.img` | 56 分区 raw 镜像 |
| `analysis/system_fixed.img` | 解密后的 system ext4（debugfs 可读） |
| `analysis/xtcdata/` | 从 xtcdata/recovery 提取：bugreport、traces、app_reboot、日志归档 |
| `analysis/rev/sys/<App>/` | 35 个系统应用 triage 产物（badging/permissions/manifest/urls/domains/keywords/dex） |
| `analysis/rev/sys/pipeline.log` / `fix.log` | 批量提取与修复日志 |
| `analysis/rev/xws/XTCService/` | XTCService APK + carved dex（已修校验） |
| `analysis/rev/deep/` | XTCLauncher 10 个关键类 java 源码 |
| `/tmp/sysrev/<App>/sources/`（易失） | 12 个应用 jadx 源码（661MB） |
| `/tmp/xws_jadx/sources/`（易失） | XTCService jadx 源码（410MB） |

## 6. 关键脚本

- `analyze_sysapps.sh`：35 个系统应用批量抓 APK → badging/permissions/manifest → carve vdex dex → strings 关键词/URL/域名。
- `fix_and_jadx.sh`：修 dex checksum 后跑 jadx（只跑过 AppQualitySupervisor，可改成按应用名逐个跑）。
- `pull_all.sh` / `pull_userdata*.sh` / `stream_gz.sh`：分区与 userdata 半分片流式抓取。
- `dump_ondevice.sh` / `dump_all.sh`：设备端 DumpRange 构建与全分区 dump（注意：已禁用写设备 /data）。

---

## 7. 加固水平 / 逆向难度评估（2026-12-28 追加）

> 样本来源：① 35 个系统应用（`analysis/rev/sys`，代码来自 vdex）；② 从 `userdata.partial.img` 有效数据区按 ZIP EOCD 校验雕刻出的 46 个完整 APK（`analysis/carved_ud/`，含 13 个第三方表端 App、2 个支付宝安全插件、7 个玩机工具、24 个 XTC 数据区 App/表盘）。指标文件：`analysis/carved_ud/hardening_metrics2.txt`。
> 覆盖限制：bugreport 的 81 个第三方 App 只恢复了约 13 个完整 APK，其余（酷狗、QQ 音乐、喜马拉雅等）落在 userdata 镜像缺口（2–12GiB、23–25.87GiB），需 adb 补拉。

### 7.1 结论

- 手表端第三方 App **基本没有商业加固**：13 个已恢复第三方 App 里，仅网易云 1 个带商业壳（易盾）；支付宝仅保留自家 SecurityGuard SDK（`libsgmain` + mainplugin 插件，非壳）；其余基本只有 ProGuard/D8 级重命名，**逻辑全部可直接 jadx 反编译**。
- XTC 自身：**35/35 系统应用 0 商业壳**；数据区 App（Launcher/Setting/Weichat 等）也 0 壳。对照：**XTC 手机端** `com.xtc.watch`（477MB）用 Application=`com.secneo.apkwrapper.AW`（梆梆加固）+ `libDexHelper` + `libdexvmp`（VMP）+ 164 个 SO（381MB），`classes.dex` 仅 75 个桩类。
- "没 SO" 说法不准确：SO 很普遍（音频/地图/TTS/ffmpeg/热修等），但**防护型 SO 几乎没有**；`libxtcSecurity.so` 只是 AES 加解密工具，`libxtcResGuard.so` 仅 17KB 无检测逻辑。

### 7.2 难度分档

| 档位 | 应用 | 依据 |
|---|---|---|
| 极易 | XTC 表盘 9 个 | 0.2–1.5MB，0 SO，~750 类，无保护 |
| 极易（保护层面）/ 工程量中等（体量） | XTC 系统 App 35 个 | 0 壳、0 加密、类名/URL 明文；需先从 vdex carve dex；大应用（Launcher 6 dex 34.5MB、Weichat 6 dex 31.9MB、Sport/FunPhoto）全量 jadx 在 4.9GB 主机会 OOM，需单类/分批 |
| 极易-低 | 玩机工具 7 个（EdXposed Manager、CorePatch、App Settings、ZCG AppManager/XTCPatch、moye installer、灵市场） | 无壳，1–2 dex，类名可读 |
| 低 | 潮汐、口袋故事、每日手帐、亲邻开门、鹅伴运动、WCP、微思应用商店等 | 无壳；ProGuard 重命名比例高（60–99% 短名类）但方法体/字符串完好，jadx 直出 |
| 中偏低 | 微信支付手表版 1.2.2 | 2 dex 11MB/16199 类，无壳，Tinker 热修，混淆较重（com.tencent.wxpay 2054 类可辨识） |
| 中 | 支付宝手表版 10.6.43 | 1 dex 7.7MB/9728 类，类名基本可读；带 SecurityGuard（libsgmain）与 root 检测字符串（isDeviceRooted/checkRootPathSU/包列表含 magisk、edxp），实测可用（未拦住） |
| 中→偏难 | 网易云音乐手表版 2.9.121 | 易盾 7.6.0_757：`com.netease.nis.wrapper.MyApplication` 壳入口 + 字符串加密 + `libnesec`/`libnetmobsec-4.4.7`/`libpoison`/`libpatcher`（42 SO 16MB）+ myjni 风控 + NEDialog 15 组风险提示/exitApp；但 `classes2/3.dex` 仍可直接 jadx 出真实业务代码（如 `NeteaseMusicApplication`），静态可读，难在运行时 root/环境校验 —— **大概率就是它打不开的原因** |
| 未覆盖 | 酷狗、QQ 音乐、喜马拉雅等其余 68 个第三方 App | 需连 adb 补拉后按 `hardening_metrics2` 同法评估 |

### 7.3 复现/补充方法

- 雕刻脚本 / 流程：`/tmp/carve_ud2.py`（易失，可按 §1 约定重写）；雕刻结果 `analysis/carved_ud/{apk_*.apk, pkgs.txt, carve.log}`。
- 单 APK 指标：`/tmp/harden2.py`（解析 classes*.dex 的 string_ids + SO + 壳关键字）。
- 注意：`/tmp` 是 tmpfs（2.4GB，配额 1961MB），大文件一律写到 `analysis/` 下。

---

*维护规则：每完成一个应用的逆向，回来改它那一行的状态与备注；新增结论写进 §2。*


---

## 8. 全量代码级反编译完成（2026-12-29 追加）

- 产物根目录：`analysis/rev/full/`
  - `sys/<App>/sources/`：36 个系统应用（35 个 `/system`+`XTCService`）全部 java 源码，共 198,095 个 java。
  - `apps/<包名>/sources/`（版本重复时 `包名__版本`）：46 个恢复 APK 中的 45 个唯一包（含 XTC 数据区 App 24、第三方表端 App/插件 13、玩机工具 7；1 个 `com.baidu.bikenavi` 无 classes.dex），共 189,966 个 java。
  - 合计 388,061 个 java 文件，约 13GB。
- 索引：`analysis/rev/full/INDEX.md`（逐应用：包名/版本/java 数/权限/组件计数/敏感权限/说明）；每个应用目录另有 `CODE_MAP.md`（LAUNCHER、组件清单、包结构、关注类）。
- 反编译实现：`analysis/rev/full/run_all_jadx.py`（逐 classesN.dex 串行 jadx 1.4.7，`-Xmx800m -j1 --no-res --show-bad-code`，可断点续跑）；元数据/索引：`build_index.py`；代码地图：`gen_code_maps.py`。
- 特殊处理：
  - 系统 dex 需先按“先 sha1(12..32) 再 adler32(8..12)”修复校验（顺序错了会 Bad checksum）。
  - 5 个 quickened dex 直接 jadx 加载崩/ OOM（XTCMessage classes2、XTCVAssistant classes3、XTCLauncher classes2/6、XtcInCallUI classes1），已用 `baksmali-2.5.2 → smali 目录 → jadx(smali-input)` 回退补齐（XtcInCallUI 78、XTCVAssistant 8547、XTCLauncher 15250、XTCMessage 4892 java）。
- 重跑/单类查看方式见 `INDEX.md` §6。

---

## 9. 2026-12-29 晚补充：补拉 78 个缺失 `/data/app` App 并全量明文还原

> 起因：`userdata.partial.img` 缺口导致 68 个第三方 App + 部分 XTC 数据区 App 之前未取到 APK；本次手表重新连 adb 后直接补拉，全程不写设备、不做设备端压缩/递归 dump（仅一次 `adb pull`，md5 与设备一致）。

### 9.1 拉取（防“无限 dump”）

- 方法：`analysis/rev/full/pull_missing.py` 读取 `pm list packages -f`，仅针对 `apps/` 未覆盖的 78 个 `/data/app` 包，直接 `adb pull` 到 `analysis/rev/full/device_apks/<pkg>/`，并与设备端 `stat` 大小 + `md5sum` 双校验；78/78 成功，共 **1.1GB**。
- 对比：设备 `/data/app` 共 122 个包；现有 `apps/` 覆盖 96 个系统/历史/补拉包，78 个补拉包中 = 60 第三方 + 16 XTC 数据区 + 2 玩机工具。另有 12 个 XTC 应用（Album/BleAddFriends/Camera/HealthCheck/IntelligentIdentify/Moment/Motion/PersonalCenter/Sport/TimeMemory/VAssistant/VideoChat）当前 `/data/app` 版本仍在系统分区 vdex 厂商版本已反编译过，未重复拉取。
- 无线 adb：`adb tcpip 5555` + `setprop persist.adb.tcp.port 5555`，手表局域网 IP `192.168.0.16`；宿主脚本 `analysis/wifi_adb_keepalive.sh` 每 5 秒检测并 `adb connect 192.168.0.16:5555`，避免 USB 掉线中断。

### 9.2 反编译与加固处理

- 主流程：`run_device_jadx.py` 串行 jadx（`-Xmx800m`，逐 dex，修 Dex checksum 时按“先 sha1 后 adler32”正确顺序）；78 包全部产出源码，共 **414,126 个 `.java`**；全库合计 **158 个应用、802,187 个 `.java`**（旧 388,061 + 新 414,126）。`com.qyzqtmz.audiobook` 的 9.7MB dex 在 800m OOM，已用 1500m + `--no-inline-anonymous --no-inline-methods` 重跑补全（11,639 java）。
- 发现 9 个商业壳 App（全部**运行时脱壳拿到原始 dex**，再 `run_unpacked_jadx.py` 反编译，未停在桩类）：
  - **360加固 VIP（5）**：牛津高阶学习词典、牛津现代英汉词典、唱吧、探秘国学、掌上公交 → 启动 App 后 dump 进程匿名 rwxp 内存区，得 8 个原始 dex（`unpack_runtime.py`，39,576 类）。
  - **腾讯乐固（1）**：悦动圈 → 启动后 `/data/data/com.yuedong.sport/files/prodexdir/firstLoad/00O000ll111l_*.dex`（4 个 dex 038，28,522 类）。
  - **漫犀加固 com.manxi.shell/com.mx.shell（3）**：古汉语常用字字典、现代汉语词典、新华字典 → 启动后从 `/dev/ashmem/dalvik-DEX data`（10.4MB+0.6MB 区域）dump，得 6 个原始 dex（`unpack_manxi.py`，29,936 类）。
  - 合计 18 个脱壳 dex / 98,034 类；对应源码 60,591 java。脱壳后用 root 清理了 App 自身生成的 `.jiagu` / `prodexdir` 临时缓存。
- 其它非明文体：`com.fancyar.watchstars`（探索星空）是 **Unity IL2CPP** 应用，Java 层仅 257 个桥接类，业务逻辑在 `libil2cpp.so` + `global-metadata.dat`（非 Java/Kotlin，未做 C# 反编译）。
- `com.quark.clouddrive.watch` 非壳，带阿里 SecurityGuard：`libsgmain.so` 为 ZIP-as-SO 插件，已解包并反编译出 125 java（`so_decrypted/Quark_libsgmain/`）。

### 9.3 SO 审计（详见 `analysis/rev/full/SO_AUDIT.md` §6）

- 新提取 911 个 `.so`（781.8MB，316 唯一名；904 ELF、7 非 ELF）；全库 1599 条 / 1328.9MB / 482 唯一名。
- 新 App 无整文件加密的普通 SO；唯一 ZIP-as-SO（Quark `libsgmain.so`）已解开；其它 `libjiagu*.so`、`libmanxi.so`/`libmxldd.so`/`libvmd.so`、`libshell*.so`、`libdexvmp.so`、`libzxprotect.so`、`libsgmainso-6.7.250903.so` 均为运行时加载/保护库（非整文件加密，无法静态还原逻辑；但对应 App 的 dex 已通过运行时脱壳拿到明文）。

### 9.4 产物位置

- 原始 APK：`analysis/rev/full/device_apks/<pkg>/base.apk` + `apk_paths.txt`（md5/size 记录）；清单 `device_apks/MANIFEST.tsv`、`logs/pull_missing.log`。
- 脱壳 dex：`analysis/rev/full/unpacked/<pkg>__N.dex`（18 个）；每 App 目录内 `UNPACKED_SOURCE.txt` 记录。
- 明文源码：`analysis/rev/full/apps/<pkg>/sources/`（新 78 个）+ 元数据 `badging.txt`/`manifest.txt`/`permissions.txt`/`META.txt`；日志 `logs/dev_*.log`、`logs/unpacked_*.log`；状态 `device_decompile_status.tsv`；校验 `new_apps_verify.tsv`。
