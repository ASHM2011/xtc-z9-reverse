# 全量反编译索引（代码级还原）

> 生成时间：2026-12-30 00:01:54 ｜ 根目录：`/home/ashm/xtc-z9-dump-20261227/analysis/rev/full/`

## 目录与用法

- `sys/<App>/sources/`：XTC 系统应用（题大 APK 内没有 classes.dex，代码来自 `/system` 的 oat/vdex，经 carve dex + 修复 adler32/sha1 后用 jadx 反编译）。
- `apps/<包名>__<版本>/sources/`：从 `userdata.partial.img` 恢复的 46 个完整 APK + 2026-12-29 通过 adb 从设备 `/data/app` 补拉的 78 个缺失 APK（XTC 数据区 App、表盘、第三方表端 App、支付宝安全插件、玩机工具），逐 classesN.dex 分次反编译到同一 sources 目录。
- `device_apks/<pkg>/`：本次 adb 直接拉取的原始 APK（78 包，1.1GB，md5 与设备一致，未写设备）。`unpacked/`：360加固VIP / Tencent乐固 / 漫犀加固 9 个加固 App 运行时脱壳得到的原始 dex（18 个 dex，98,034 类）。
- `logs/`：每个应用的 jadx 日志；`decompile_status.tsv`/`device_decompile_status.tsv`：耗时/退出码/java 数；`run_all_jadx.py`、`run_device_jadx.py`、`run_unpacked_jadx.py`：批量脚本（可断点续跑）。
- 注：`sys/` 下 dex 来自 quickened vdex，jadx 会有部分 decode error 但类/方法/字符串基本完整；表盘等极小应用也一并反编译。

**总 java 文件数：802187**（sys 198095 ｜ apps 604092）

## 1. XTC 系统级应用（36）

| 名称 | 包名 | 版本 | java 数 | 权限 | 组件(总/导/无权限) | 敏感权限 | 源码 |
|---|---|---|---|---|---|---|---|
| AppQualitySupervisor  | `com.xtc.aqs` | 2026033101-102921 | 31 | 0 | 1/1/0 |  | `sys/AppQualitySupervisor/sources` |
| XTCAlarmClock - 闹钟 | `com.xtc.alarmclock` | 5.4.60.Develop_Qcom_AW_AlarmClock_J368_G0bd64389 | 2786 | 18 | 27/12/11 | 悬浮窗,录内音,音频配置,开机,机主信息,任务,广域读,广域写,改WiFi,DNS读,写媒体 | `sys/XTCAlarmClock/sources` |
| XTCAlbum - 相册 | `com.xtc.album` | 1.2.83.Develop_AW_Album_J304_Gf39631c | 10084 | 23 | 67/34/32 | 读存储,写存储,改WiFi,开机,改WiFi配置,用户管理,悬浮窗,通讯录,收短信,读短信,广域读,广域写,DNS读,写媒体 | `sys/XTCAlbum/sources` |
| XTCAppUpdate - 应用中心 | `com.xtc.appupdate` | 5.7.81.Develop_Qcom_AW_AppUpdate_J453_Gf51e81c2_D8fd5bc17 | 3761 | 17 | 47/22/21 | 改WiFi,写存储,读存储,悬浮窗,重启,改电话状态,广域读,广域写,DNS读,写媒体 | `sys/XTCAppUpdate/sources` |
| XTCBleAddFriends - 加好友 | `com.xtc.bleaddfriend` | 5.0.61.Develop_Qcom_AW_BleAddFriend_J360_G46898779_D | 4360 | 16 | 22/10/9 | 机主信息,改WiFi,蓝牙特权,广域读,广域写,DNS读,悬浮窗 | `sys/XTCBleAddFriends/sources` |
| XTCCamera - 相机 | `com.xtc.camera.app` | 13.1.43.Develop_AW_Camera_J561_Gead59b9_D_Camera | 6210 | 28 | 43/27/26 | 录音,机主信息,读存储,写存储,改WiFi,开机,粗定位,改WiFi配置,用户管理,悬浮窗,相机,广域读,广域写,DNS读,写媒体 | `sys/XTCCamera/sources` |
| XTCCardPack - NFC公交地铁卡 | `com.xtc.cardpack` | 7.7.50.Develop_AW_CardPack_J196_Gf1153e2 | 5941 | 21 | 36/19/17 | 写安全设置,真实任务,机主信息,NFC,智能卡,读存储,写存储,音频配置,广域读,广域写,DNS读,改WiFi | `sys/XTCCardPack/sources` |
| XTCCloudService - 天才云 | `com.xtc.cloudservice` | 1.2.51.Develop_AW_CloudService_J87_Gb001caa_Da152d2fe | 5906 | 16 | 29/14/13 | 全包可见,读存储,写存储,机主信息,广域读,广域写,改WiFi,写媒体,DNS读 | `sys/XTCCloudService/sources` |
| XTCDatacenter - 数据中心 | `com.xtc.datacenter` | 13.0.50.Develop_Qcom_AW_DataCenter_J663_Gc74f942a80 | 9426 | 34 | 59/41/38 | 体征,粗定位,定位,相机,改WiFi,机主信息,写存储,写设置,录音,悬浮窗,通讯录,读存储,挂载,广域读,广域写,DNS读 | `sys/XTCDatacenter/sources` |
| XTCFunPhoto - 爱趣拍 | `com.xtc.funphoto` | 7.4.50.Develop_AW_FunPhoto_J252_Gfb3ce4d | 10738 | 18 | 38/19/18 | 录音,相机,音频配置,写存储,读存储,广域读,广域写,悬浮窗,系统相机,DNS读 | `sys/XTCFunPhoto/sources` |
| XTCHealthCheck - 健康监测 | `com.xtc.healthcheck` | 1.9.25.Develop_Qcom_AW_Health_J328_G185741b | 5068 | 12 | 44/20/19 | 体征,广域读,广域写,DNS读,改WiFi,悬浮窗 | `sys/XTCHealthCheck/sources` |
| XTCIntelligentIdentify - 智能识物 | `com.xtc.intelligentIdentify` | 6.5.51.Develop_Qcom_AW_IntelligentIdentify_J290_G377fb6f | 5029 | 14 | 12/6/5 | 相机,系统相机,广域读,广域写,DNS读,改WiFi | `sys/XTCIntelligentIdentify/sources` |
| XTCLauncher - 手表桌面 | `com.xtc.i3launcher` | 14.6.56.Develop_Qcom_AW_Launcher_J2650_G95a202a2d9 | 15250 | 78 | 278/197/183 | 强停,蓝牙特权,初始化数据,通讯录,改通讯录,录音,拨号,机主信息,监听拨号,读存储,写存储,改WiFi,发短信,读短信,收短信,定位,粗定位,关机,相机,音频配置,杀后台,挂载,Usage,改配置,流量史,改时间,装包,重启,清数据,改电话状态,连接内部,活动监视,悬浮窗,开机,写设置,写安全设置,特权拨号,通话记录,写通话记录,全包可见,广域读,广域写,DNS读,任务,读日志,写媒体 | `sys/XTCLauncher/sources` |
| XTCMessage - 短信 | `com.xtc.message` | 5.8.02.Develop_AW_Message_J134_G9ab3018 | 4892 | 15 | 36/17/12 | 读短信,收短信,发短信,写设置,任务,通讯录,广域读,广域写,DNS读 | `sys/XTCMessage/sources` |
| XTCMigration - 换表助手 | `com.xtc.migration` | 7.8.00.Develop_Qcom_AW_Migration_J384_Gcb82cab6 | 2858 | 17 | 17/9/8 | 改WiFi,写存储,读存储,定位,粗定位,写设置,机主信息,广域读,广域写,写媒体,DNS读 | `sys/XTCMigration/sources` |
| XTCMmiTest - MmiTest | `com.xtc.mmitest` | 1.22_a4de926 | 647 | 36 | 12/3/3 | 相机,机主信息,开机,改电话状态,拨号,改WiFi,定位,粗定位,写存储,挂载,特权拨号,录内音,录音,悬浮窗,强停,读存储,写设置,写安全设置,关机,重启,NFC | `sys/XTCMmiTest/sources` |
| XTCMoment - 好友圈 | `com.xtc.moment` | 5.5.70.Develop_AW_Moment_J649_G1fdb7ff_Dc3e4609c | 10197 | 25 | 65/30/29 | 写存储,读存储,定位,粗定位,通讯录,任务,杀后台,全包可见,广域读,广域写,改WiFi,悬浮窗,DNS读,写媒体 | `sys/XTCMoment/sources` |
| XTCMotion - 计步 | `com.xtc.motion` | 5.2.50.AW_Motion_J43_Ge0c254d_De5133630 | 4377 | 13 | 13/5/4 | 通讯录,广域读,广域写,DNS读,写媒体,改WiFi | `sys/XTCMotion/sources` |
| XTCPersonalCenter - 个人中心 | `com.xtc.personalcenter` | 1.3.95.Develop_Qcom_AW_PersonalCenter_New_J328_G6bebc2c32_Dcfe06620 | 7409 | 21 | 57/19/18 | 改WiFi,写存储,重启,悬浮窗,通讯录,写设置,写安全设置,广域读,广域写,DNS读,读存储,写媒体 | `sys/XTCPersonalCenter/sources` |
| XTCPhotoLearn - 拍立查 | `com.xtc.photolearn` | 12.8.80.Develop_Qcom_AW_PhotoLearn_J305_G7bf954e3 | 4695 | 12 | 23/10/9 | 相机,广域读,广域写,系统相机,DNS读 | `sys/XTCPhotoLearn/sources` |
| XTCSelfTest - SelfTest | `com.xtc.selftest` | 2026090906-173423 | 3238 | 24 | 210/15/15 | 粗定位,定位,改WiFi,机主信息,相机,录音,音频配置,写设置,写安全设置,写存储,体征,重启 | `sys/XTCSelfTest/sources` |
| XTCSetting - 手表设置 | `com.xtc.setting` | 14.6.10.Develop_Qcom_AW_Setting_J1163_G874330e92 | 6381 | 38 | 196/88/86 | 拨号,改WiFi,改时间,关机,粗定位,定位,开机,挂载,写存储,重启,悬浮窗,机主信息,读短信,写设置,写安全设置,广域读,广域写,读存储,写媒体,DNS读 | `sys/XTCSetting/sources` |
| XTCSport - 运动 | `com.xtc.sport` | 11.6.33.Develop_AW_Sport_J645_Ga36bcdc_D | 5798 | 25 | 126/16/15 | 通讯录,粗定位,定位,相机,体征,读存储,写存储,杀后台,广域读,广域写,DNS读,改WiFi,悬浮窗 | `sys/XTCSport/sources` |
| XTCSysAgent - systemAgent | `com.xtc.systemagent` | 2.4.27.AW_SysAgent_J99_G97de394 | 2500 | 38 | 15/11/10 | 开机,体征,改时间,拨号,机主信息,监听拨号,装包,读存储,写存储,初始化数据,重启,清数据,改WiFi,发短信,读短信,收短信,定位,粗定位,强停,改电话状态,写媒体,DNS读,写设置,读日志 | `sys/XTCSysAgent/sources` |
| XTCSystemUI - SystemUI | `com.android.systemui` | 1.8.00.Develop_AW_XtcSystemUI_J168_Gc23339b | 5079 | 42 | 16/8/5 | 开机,读存储,写存储,写媒体,dump,写设置,写安全设置,改WiFi,悬浮窗,录音,广域读,广域写,DNS读 | `sys/XTCSystemUI/sources` |
| XTCSystemUpdate - 系统升级 | `com.xtc.systemupdate_i11` | 5.8.51.Develop_Qcom_AW_SystemUpdate_J346_G4300435 | 3633 | 25 | 32/26/24 | 开机,改WiFi,机主信息,重启,写存储,挂载,悬浮窗,写媒体,定位,广域读,广域写,DNS读,读存储 | `sys/XTCSystemUpdate/sources` |
| XTCTheme - 个性主题 | `com.xtc.theme` | 14.6.50.Develop_Qcom_AW_Theme_J879_G56acf56a3 | 8267 | 18 | 110/59/58 | 写存储,读存储,杀后台,强停,广域读,广域写,写媒体,改WiFi,悬浮窗,DNS读 | `sys/XTCTheme/sources` |
| XTCTimeManager - 时间大师 | `com.xtc.timemanager` | 1.3.52.Develop_Qcom_AW_TimeManager_J34_G1727ab7_Da6765e37 | 2524 | 14 | 53/23/22 | 读存储,开机,通讯录,广域读,广域写,DNS读,写媒体 | `sys/XTCTimeManager/sources` |
| XTCTimeMemory - 时光记忆 | `com.xtc.timememory` | 5.2.90.Develop_Qcom_AW_TimeMemory_J183_G3931934_D24fb1220 | 6003 | 15 | 56/16/15 | 任务,读存储,广域读,广域写,改WiFi,DNS读,写媒体,悬浮窗 | `sys/XTCTimeMemory/sources` |
| XTCVAssistant - 天才助手 | `com.xtc.vassistant` | 1.9.01.Develop_AW_Vassistant_J378_G2f40ec0 | 8547 | 14 | 38/19/18 | 录音,重启,写安全设置,读存储,广域读,广域写,DNS读 | `sys/XTCVAssistant/sources` |
| XTCValidationTest  | `com.xtc.validationtest` | 1.0.020210120 | 72 | 9 | 4/1/1 | 粗定位,改WiFi,机主信息,相机 | `sys/XTCValidationTest/sources` |
| XTCVideoChat - 视频通话 | `com.xtc.videochat` | 7.1.08.Develop_AW_VideoChat_J696_Gd2e550e | 4528 | 17 | 18/8/7 | 写设置,强停,相机,录音,机主信息,读存储,通讯录,广域读,广域写,写媒体,系统相机,DNS读,悬浮窗 | `sys/XTCVideoChat/sources` |
| XTCWeather - 天气 | `com.xtc.weather` | 5.4.71.Develop_AW_Weather_J149_G7f3cfe0 | 7246 | 15 | 24/14/12 | 粗定位,定位,广域读,广域写,DNS读 | `sys/XTCWeather/sources` |
| XTCWeichat - 微聊 | `com.xtc.weichat` | 5.8.71.Develop_Qcom_AW_Weichat_J1008_Gb2d7fc36f7 | 8075 | 34 | 132/56/53 | 写存储,录音,音频配置,任务,通讯录,杀后台,粗定位,定位,改配置,全包可见,读存储,改WiFi,悬浮窗,蓝牙特权,广域读,广域写,机主信息,DNS读,写媒体 | `sys/XTCWeichat/sources` |
| XtcInCallUI - Phone | `com.xtc.xtcdialer` | 8.1.0 | 78 | 44 | 3/2/0 | 拨号,通讯录,改通讯录,通话记录,写通话记录,账户,定位,粗定位,监听拨号,NFC,机主信息,音频配置,改电话状态,写存储,写设置,开机,发短信,悬浮窗,用户管理,相机,跨用户 | `sys/XtcInCallUI/sources` |
| XTCService  | `com.xtc.xws` | 11.3.17.Develop_J282 | 6461 | 26 | 11服务/17接收器/9提供器 | 见 §2.1.1 | `sys/XTCService/sources` |

## 2. XTC 数据区 App 与表盘（来自恢复/补拉的 APK）

| 目录 | 包名 | 版本 | java 数 | dex数/MB | SO | 权限 | 组件(总/导/无权限) | 敏感权限 | 说明 |
|---|---|---|---|---|---|---|---|---|---|
| com.xtc.i3launcher | `com.xtc.i3launcher` | 14.6.00.Develop_Qcom_AW_Launcher_J2527_G91a2a639a1 | 15091 | 6/35.4 | 20 | 78 | 278/196/182 | 强停,蓝牙特权,初始化数据,通讯录,改通讯录,录音,拨号,机主信息,监听拨号,读存储,写存储,改WiFi,发短信,读短信,收短信,定位,粗定位,关机,相机,音频配置,杀后台,挂载,Usage,改配置,流量史,改时间,装包,重启,清数据,改电话状态,连接内部,活动监视,悬浮窗,开机,写设置,写安全设置,特权拨号,通话记录,写通话记录,全包可见,广域读,广域写,DNS读,任务,读日志,写媒体 | 手表桌面（6 dex，最复杂） |
| com.xtc.weichat | `com.xtc.weichat` | 5.9.05.Develop_AW_Weichat_J1288_G47806c0 | 14013 | 6/32.7 | 44 | 41 | 156/54/50 | 读存储,写存储,录音,音频配置,任务,通讯录,杀后台,粗定位,定位,改配置,全包可见,机主信息,改WiFi,悬浮窗,广域读,广域写,DNS读,蓝牙特权 | 微聊（IM/语音/视频） |
| com.xtc.navi.ordinary | `com.xtc.navi.ordinary` | 11.5.00.Develop_AW_Navigation_J146_G1804f92 | 11665 | 4/28.9 | 16 | 22 | 63/12/11 | 音频配置,写设置,粗定位,定位,写存储,读存储,改WiFi,广域读,广域写,DNS读,悬浮窗 | 导航（普通版） |
| com.xtc.theme | `com.xtc.theme` | 14.7.00.Develop_AW_Theme_J324_Ga2719a4 | 10683 | 4/26.6 | 7 | 20 | 113/56/54 | 写存储,读存储,杀后台,强停,广域读,广域写,DNS读,改WiFi,悬浮窗 | 个性主题 |
| com.xtc.vlog | `com.xtc.vlog` | 11.6.11.Develop_AW_Vlog_J201_Gcdfc961_Debbc3730 | 8652 | 3/19.6 | 30 | 22 | 54/20/19 | 写设置,改配置,写安全设置,读存储,写存储,相机,录音,机主信息,广域读,广域写,改WiFi,悬浮窗,写媒体,DNS读 | 拍立拍 |
| com.xtc.virtualself | `com.xtc.virtualself` | 5.2.62.Develop_AW_VirtualSelf_J200_Gdd2e4a9_Da7848ed7 | 6376 | 2/15.2 | 7 | 15 | 36/16/15 | 读存储,写存储,通讯录,广域读,广域写,DNS读,写媒体,改WiFi,悬浮窗 | 我的形象 |
| com.xtc.equitycard | `com.xtc.equitycard` | 1.7.34.Develop_AW_EquityCard_J196_G2a80354_D | 6264 | 2/14.6 | 6 | 18 | 35/10/9 | 通讯录,写存储,读存储,杀后台,广域读,广域写,DNS读,写媒体,改WiFi,悬浮窗 | 权益卡 |
| com.xtc.weather | `com.xtc.weather` | 5.5.51.Develop_AW_Weather_J165_Gd457144 | 7462 | 2/14.2 | 10 | 15 | 25/14/12 | 粗定位,定位,广域读,广域写,DNS读 | 天气 |
| com.xtc.podcast | `com.xtc.podcast` | 1.2.51.Develop_AW_XtcStory_J88_G1bbb8c0_Da152d2fe | 5923 | 2/13.7 | 13 | 13 | 32/11/10 | 录音,广域读,广域写,改WiFi,悬浮窗,写媒体,DNS读 | 天才听 |
| com.xtc.fm.qingting | `com.xtc.fm.qingting` | 2.7.23 | 5774 | 2/13.6 | 7 | 9 | 41/5/5 | 写存储 | 蜻蜓宝宝 |
| com.xtc.setting | `com.xtc.setting` | 14.6.00.Develop_AW_Setting_J343_G453426a | 6423 | 2/13.6 | 2 | 38 | 197/90/88 | 拨号,改WiFi,改时间,关机,粗定位,定位,开机,挂载,写存储,重启,悬浮窗,机主信息,读短信,写设置,写安全设置,广域读,广域写,读存储,写媒体,DNS读 | 手表设置 |
| com.xtc.datacenter | `com.xtc.datacenter` | 13.1.31.Develop_AW_DataCenter_J420_Gfffc55d | 9586 | 2/12.7 | 16 | 35 | 61/43/39 | 体征,粗定位,定位,相机,改WiFi,机主信息,写存储,写设置,读存储,录音,悬浮窗,通讯录,挂载,广域读,广域写,DNS读 | 数据中心（位置/体征/设备数据） |
| com.android.systemui | `com.android.systemui` | 1.7.50.Develop_AW_XtcSystemUI_J157_Gca37db4 | 5134 | 2/12.7 | 2 | 42 | 16/8/5 | 开机,读存储,写存储,写媒体,dump,写设置,写安全设置,改WiFi,悬浮窗,录音,广域读,广域写,DNS读 | XTC SystemUI |
| com.xtc.planetarydiary | `com.xtc.planetarydiary` | 1.3.56.Develop_AW_PlanetaryDiary_J95_Gae1aecf_Da152d2fe | 5150 | 2/11.9 | 6 | 15 | 26/10/9 | 机主信息,改WiFi,写存储,读存储,录音,广域读,广域写,写媒体,DNS读 | 行星记 |
| com.xtc.workplan | `com.xtc.workplan` | 5.2.00.Develop_AW_WorkPlan_J102_Gdf00aa9_D4b0aa539 | 4919 | 2/11.0 | 5 | 15 | 23/13/12 | 机主信息,开机,悬浮窗,广域读,广域写,DNS读,写媒体,改WiFi | 计划/课程表 |
| com.xtc.devicemanager | `com.xtc.devicemanager` | 6.3.60.Develop_AW_Devicemanager_J110_G0928915 | 5270 | 2/10.8 | 3 | 15 | 19/9/8 | 挂载,广域读,广域写,DNS读,改WiFi,悬浮窗 | 智能设备 |
| com.xtc.sportpk | `com.xtc.sportpk` | 4.9.60.Develop_AW_SportPk_J97_G1d8658a_D59a99d88 | 4332 | 2/10.5 | 2 | 15 | 15/3/2 | 机主信息,监听拨号,改WiFi,广域读,广域写,DNS读,写媒体 | 运动PK |
| com.xtc.stopclock | `com.xtc.stopclock` | 5.4.00.Develop_AW_StopClock_J122_G7165b55_D | 5068 | 2/10.2 | 2 | 13 | 13/5/3 | 悬浮窗,任务,广域读,广域写,DNS读 | 秒表 |
| com.xtc.freematch | `com.xtc.freematch` | 1.7.50.Develop_AW_FreeMatch_J53_Gd5c1159 | 4736 | 2/9.7 | 4 | 13 | 22/11/10 | 相机,广域读,广域写,改WiFi,悬浮窗,DNS读 | 随心配 |
| com.xtc.funride | `com.xtc.funride` | 1.2.00.Develop_AW_SportRide_J68_Gc90c76a_D | 5556 | 1/9.0 | 19 | 26 | 36/6/5 | 定位,粗定位,体征,读存储,写存储,杀后台,广域读,广域写,写媒体,DNS读,改WiFi,悬浮窗 | 天才骑 |
| com.xtc.shakeandshake | `com.xtc.shakeandshake` | 5.1.21.Develop_AW_Shake_J122_G269937a_Dfdcb86fe | 3386 | 1/7.7 | 4 | 23 | 15/5/4 | 悬浮窗,录内音,音频配置,开机,读存储,通讯录,任务,机主信息,广域读,广域写,DNS读,写存储,写媒体,改WiFi | 摇一摇 |
| com.xtc.soundrecorder | `com.xtc.soundrecorder` | 1.3.92.Develop_AW_SoundRecorder_J44_G7a9a273_Da152d2fe | 2742 | 1/7.1 | 7 | 14 | 12/4/3 | 读存储,机主信息,录音,广域读,广域写,写存储,写媒体,DNS读,改WiFi | 录音机 |
| com.xtc.habit | `com.xtc.habit` | 1.8.00.Develop_AW_Habit_J44_Gf406cf2 | 3098 | 1/6.7 | 6 | 11 | 10/5/4 | 广域读,广域写,改WiFi,悬浮窗,写媒体,DNS读 | 习惯养成 |
| com.xtc.worldclock | `com.xtc.worldclock` | 1.2.00.Develop_AW_WorldClock_J28_G216e673_Da152d2fe | 3619 | 1/6.6 | 6 | 11 | 9/3/2 | 广域读,广域写,DNS读,写媒体,改WiFi,悬浮窗 | 世界时钟 |
| com.xtc.calendar | `com.xtc.calendar` | 1.4.50.Develop_AW_Calendar_J31_Gcceb332_D24bc90fd | 3045 | 1/6.5 | 2 | 12 | 10/4/3 | 写存储,读存储,广域读,广域写,改WiFi,写媒体,DNS读 | 日历 |
| com.xtc.calculator | `com.xtc.calculator` | 1.3.70.Develop_AW_Calculator_J28_Gc22b41c_Da152d2fe | 2754 | 1/6.2 | 2 | 9 | 10/4/3 | 广域读,广域写,DNS读,写媒体,改WiFi | 计算器 |
| com.xtc.growthrecord | `com.xtc.growthrecord` | 1.0.11.Develop_AW_GrowthRecord_J9_G8a13a0d_Da6765e37 | 2799 | 1/6.2 | 2 | 12 | 11/7/6 | 广域读,广域写,DNS读,写媒体,改WiFi | 成长记录 |
| com.xtc.schedule | `com.xtc.schedule` | 1.0.50.Develop_AW_Schedule_J17_G6c39809_Da152d2fe | 3205 | 1/5.7 | 3 | 13 | 15/6/5 | 广域读,广域写,DNS读,写存储,读存储,写媒体,改WiFi,悬浮窗 | 课程表 |
| com.xtc.xtcime | `com.xtc.xtcime` | 1.7.5 | 2935 | 1/4.7 | 18 | 15 | 15/3/1 | 悬浮窗,录音,收短信,通讯录,广域读,广域写,DNS读,写媒体 | 小天才 Smart Keyboard |
| com.xtc.timemanager | `com.xtc.timemanager` | 1.4.00.Develop_AW_TimeManager_J154_Gd0beaf3_Da6765e37 | 2641 | 1/4.4 | 5 | 14 | 53/23/22 | 读存储,开机,通讯录,广域读,广域写,DNS读,写媒体 | 时间大师 |
| com.xtc.periodhelper | `com.xtc.periodhelper` | 1.5.0.Develop_AW_PeriodHelper_J49_G534132a | 2174 | 1/4.0 | 7 | 11 | 21/9/8 | 杀后台,广域读,广域写,DNS读,改WiFi | 小月栗 |
| com.xtc.battery_7 | `com.xtc.battery_7` | 1.0.00.Local_J0_Gdcfee87 | 668 | 4/2.2 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.week_6 | `com.xtc.week_6` | 1.0.00.Local_J0_Gd0e5258 | 668 | 4/2.2 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.timer_pointer_6 | `com.xtc.timer_pointer_6` | 1.0.00.Local_J0_G1a3ba37 | 548 | 4/1.3 | 0 | 0 | 2/1/1 |  | 表盘（watchface） |
| com.xtc.time_no_5 | `com.xtc.time_no_5` | 1.0.00.Local_J0_Gdcfee87 | 187 | 4/0.4 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.battery_1 | `com.xtc.battery_1` | 1.0.00.Local_J0_Ga426d66 | 187 | 4/0.4 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.battery_3 | `com.xtc.battery_3` | 1.0.00.Local_J0_Gdcfee87 | 187 | 4/0.4 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.battery_4 | `com.xtc.battery_4` | 1.0.00.Local_J0_Gdcfee87 | 187 | 4/0.4 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.week_2 | `com.xtc.week_2` | 1.0.00.Local_J0_Gcf29d85 | 187 | 4/0.4 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |
| com.xtc.date_4 | `com.xtc.date_4` | 1.0.00.Local_J0_Ga426d66 | 187 | 4/0.4 | 0 | 11 | 2/1/1 | 写设置,机主信息,读日志,写存储,读存储,写媒体,改WiFi | 表盘（watchface） |

## 3. 第三方表端应用与插件

| 目录 | 包名 | 版本 | java 数 | dex数/MB | SO | 权限 | 组件(总/导/无权限) | 敏感权限 | 说明 |
|---|---|---|---|---|---|---|---|---|---|
| com.zx.kidwatch.cgm | `com.zx.kidwatch.cgm` | 02.01.00.00 | 15981 | 5/43.5 | 12 | 27 | 21/6/2 | NFC,定位,粗定位,写存储,读存储,开机 | 硅基动感健康 |
| com.gan.genius | `com.gan.genius` | 1.0.38 | 14261 | 4/34.9 | 42 | 36 | 64/7/6 | 粗定位,定位,读存储,写存储,改WiFi,悬浮窗,改配置,相机,录音,任务 | 魔方星球(CubeStation)手表端 |
| com.yuedong.sport | `com.yuedong.sport` | 4.0.4 | 18208 | 4/33.9 | 12 | 46 | 62/22/20 | 写设置,写存储,读存储,定位,粗定位,音频配置,机主信息,任务,开机,改配置,悬浮窗 | 悦动圈；运行时脱壳（腾讯乐固） |
| com.ihuman.ff.watch | `com.ihuman.ff.watch` | 1.1.2 | 8732 | 3/20.9 | 4 | 11 | 25/6/5 | 改WiFi,悬浮窗 | 俩喵英语 |
| com.wys.appmarket | `com.wys.appmarket` | 4.1 | 10183 | 3/18.2 | 14 | 20 | 145/4/3 | 写存储,读存储,全包可见,粗定位,机主信息,任务,定位,改WiFi | 微思应用市场 |
| com.kagami.idioms | `com.kagami.idioms` | V4.17 | 7125 | 3/17.5 | 1 | 14 | 77/1/1 | 监听拨号,录音,写存储,改WiFi,读存储,机主信息 | 成语闯天宫 |
| com.netease.xtc.cloudmusic | `com.netease.xtc.cloudmusic` | 2.9.121 | 9666 | 3/17.5 | 42 | 40 | 96/17/16 | 读存储,写存储,录音,读日志,机主信息,挂载,写设置,悬浮窗,任务,音频配置,改WiFi | 网易云音乐手表版；网易易盾加固 7.6.0_757（唯一商业壳） |
| com.ishowedu.peiyin.genius | `com.ishowedu.peiyin.genius` | 2.2.19 | 9131 | 3/16.7 | 10 | 19 | 79/9/9 | 悬浮窗,改WiFi,开机,录音,读日志 | 英语趣配音 |
| com.xyani.museumtool | `com.xyani.museumtool` | V1.11 | 6769 | 2/16.5 | 5 | 21 | 61/11/11 | 改WiFi,拨号,粗定位,定位,监听拨号,录音,相机,悬浮窗 | 啊呜游世界 |
| com.jxw.kdxxj.watch.xwktos | `com.jxw.kdxxj.watch.xwktos` | 1.1.3 | 6991 | 2/16.2 | 14 | 24 | 51/18/18 | 改WiFi,机主信息,写存储,读存储,悬浮窗,录音,挂载,定位,Usage | 学王课堂 |
| com.tgelec.zsxq | `com.tgelec.zsxq` | 2.2.2.0 | 9661 | 2/16.1 | 1 | 15 | 37/2/1 | 机主信息,录音,写存储,悬浮窗 | 学霸星球 |
| com.wsd.watch.drawai | `com.wsd.watch.drawai` | 1.0.4 | 5731 | 2/14.7 | 0 | 9 | 53/3/3 | 读存储,写存储,录音,音频配置 | 小画家 |
| com.kugou.android.watch.lite | `com.kugou.android.watch.lite` | 2.5.21 | 6384 | 2/14.4 | 25 | 21 | 34/10/10 | 机主信息,音频配置,改WiFi,录音,写设置,写存储,读存储,悬浮窗 | 酷狗概念版 |
| com.sisensing.wear | `com.sisensing.wear` | 01.04.03.00 | 6299 | 2/14.3 | 62 | 25 | 46/5/2 | 定位,粗定位,读存储,写存储,写设置,开机,相机 | 硅基动感 |
| com.xueersi.abczone | `com.xueersi.abczone` | 1.00.04 | 5598 | 2/14.3 | 14 | 16 | 32/17/13 | 录音,音频配置,改WiFi,悬浮窗,机主信息,写存储 | 英语天天练 |
| io.moreless.tide.okii | `io.moreless.tide.okii` | 1.2.5 | 10670 | 2/13.4 | 6 | 11 | 33/3/2 | 改WiFi,悬浮窗 | 潮汐 |
| com.saker.app.huhuwear | `com.saker.app.huhuwear` | 1.4.3 | 5301 | 2/13.0 | 4 | 12 | 28/4/3 | 改WiFi,悬浮窗,机主信息,写存储,开机,读存储 | 呼呼收音机 |
| com.baidu.xtc.pan | `com.baidu.xtc.pan` | 1.0.86 | 6683 | 2/13.0 | 10 | 29 | 98/31/31 | 写存储,读存储,机主信息,相机,改WiFi,悬浮窗,NFC,定位,粗定位,全包可见,挂载,写设置,任务,改电话状态 | 百度网盘 |
| com.sinyee.babybus.story.xtcwatch | `com.sinyee.babybus.story.xtcwatch` | 2.0.1 | 5592 | 2/12.4 | 11 | 9 | 33/3/3 | 读存储,写存储,改WiFi | 宝宝巴士故事 |
| com.tencent.qqmusicwatch | `com.tencent.qqmusicwatch` | 2.1.4 | 12829 | 2/12.4 | 25 | 13 | 28/4/2 |  | QQ音乐 |
| com.qingqikeji.blackhorse.xtc | `com.qingqikeji.blackhorse.xtc` | 1.1.00.Develop_AW_DiDiBike_J34_Gb864fff_Da3d8cce6 | 5655 | 2/12.3 | 6 | 22 | 21/8/7 | 相机,粗定位,定位,杀后台,广域读,广域写,读存储,写存储,改WiFi,写媒体,DNS读,机主信息 | 滴滴青桔 |
| com.quark.clouddrive.watch | `com.quark.clouddrive.watch` | 1.2.0.28 | 7455 | 3/12.0 | 13 | 16 | 49/3/2 | 写存储,读存储,相机,改WiFi,悬浮窗 | 夸克网盘 |
| com.haoduyoudu.DailyAccounts | `com.haoduyoudu.DailyAccounts` | 3.2.01.Develop_AW_DailyNotes_J28_Gb4b1105 | 5670 | 2/11.7 | 12 | 11 | 27/1/1 | 写存储,读存储,录音,改WiFi,悬浮窗 | 每日手帐/记账 |
| cn.dictcn.android.digitize.oxford_learnerdict_17204 | `cn.dictcn.android.digitize.oxford_learnerdict_17204` | 1.0.636 | 6494 | 2/11.7 | 36 | 8 | 112/6/5 | 录音,写设置,开机 | 牛津英语学习词典；运行时脱壳（360加固VIP） |
| com.youdao.leduwatch | `com.youdao.leduwatch` | 3.3.22 | 6786 | 2/11.6 | 5 | 12 | 28/4/3 | 读存储,机主信息,改WiFi,悬浮窗,写存储 | 有道乐读 |
| com.hprt.heyphoto.watch | `com.hprt.heyphoto.watch` | 1.0.0 | 6021 | 2/11.3 | 34 | 15 | 21/2/1 | 写存储,读存储,粗定位,定位,相机,机主信息 | 汉印美照 |
| com.tencent.wxpay.watch | `com.tencent.wxpay.watch` | 1.2.2 | 7647 | 2/11.3 | 13 | 12 | 84/3/3 | 机主信息,装包,读存储,写存储,相机,悬浮窗,全包可见 | 微信支付手表版；Tinker 热修，无壳 |
| cn.dictcn.android.digitize.swg_xhzd_21003 | `cn.dictcn.android.digitize.swg_xhzd_21003` | 3.0.638 | 6398 | 2/11.1 | 36 | 9 | 104/6/5 | 录音,机主信息,写设置,开机 | 新华字典；运行时脱壳（漫犀加固） |
| cn.dictcn.android.digitize.sw_gjcydcd_10011 | `cn.dictcn.android.digitize.sw_gjcydcd_10011` | 1.1.023 | 6320 | 2/11.1 | 18 | 10 | 102/5/3 | 录音,机主信息,写设置,开机 | 成语大词典；运行时脱壳（漫犀加固） |
| cn.dictcn.android.digitize.oxford_necdict_17001 | `cn.dictcn.android.digitize.oxford_necdict_17001` | 3.0.232 | 6095 | 2/11.0 | 36 | 8 | 106/6/5 | 录音,写设置,开机 | 新牛津英汉双解大词典；运行时脱壳（360加固VIP） |
| com.leoman.poem | `com.leoman.poem` | 3.05 | 4642 | 2/11.0 | 5 | 7 | 74/3/3 | 改WiFi,悬浮窗 | 探秘国学；运行时脱壳（360加固VIP） |
| cn.dictcn.android.digitize.swg_xdhycd_21004 | `cn.dictcn.android.digitize.swg_xdhycd_21004` | 2.0.230 | 6252 | 2/10.9 | 36 | 9 | 104/6/5 | 录音,机主信息,写设置,开机 | 现代汉语词典；运行时脱壳（漫犀加固） |
| com.hprt.geniuswatch | `com.hprt.geniuswatch` | 1.0.3 | 3994 | 2/10.8 | 7 | 14 | 16/1/1 | 读存储,写存储,粗定位,定位,相机,机主信息 | 啵哩 |
| com.qiwu.watch | `com.qiwu.watch` | 2.4.810 | 4462 | 2/10.2 | 14 | 19 | 110/4/3 | 读日志,杀后台,读存储,写存储,录音,录内音,机主信息,改WiFi,悬浮窗 | 小悟故事 |
| com.magic.ball.sport.watch | `com.magic.ball.sport.watch` | 1.2.7 | 5055 | 1/9.8 | 11 | 20 | 21/2/2 | 读存储,开机,任务,改WiFi,悬浮窗,相机,写存储,机主信息,写设置 | 小小运动家手表版 |
| com.qyzqtmz.audiobook | `com.qyzqtmz.audiobook` | 1.0 | 11639 | 1/9.7 | 9 | 22 | 50/12/9 | 音频配置,机主信息,任务,改WiFi,悬浮窗,开机,全包可见,定位,粗定位 | 趣听名著 |
| com.ximalayaos.wearkid | `com.ximalayaos.wearkid` | 5.2.08.20_pre | 7401 | 1/9.5 | 13 | 13 | 176/10/10 | 读存储,写存储,录音,改WiFi,悬浮窗 | 喜马拉雅少儿 |
| com.igc.main | `com.igc.main` | 2.5.1 | 6110 | 2/9.3 | 12 | 7 | 17/1/1 | 机主信息 | 少年得到 |
| com.tme.karaokewatch | `com.tme.karaokewatch` | 2.3.3.0 | 5140 | 2/9.0 | 21 | 16 | 61/15/15 | 机主信息,录音,读日志,相机,改WiFi,悬浮窗 | WeSing |
| com.eg.android.AlipayGphone | `com.eg.android.AlipayGphone` | 10.6.43.261119 | 4708 | 1/7.9 | 15 | 27 | 211/14/14 | 任务,相机,录音,拨号,读存储,读短信,收短信,机主信息,NFC,定位,粗定位,音频配置,写存储,改WiFi,悬浮窗 | 支付宝手表版；带 SecurityGuard(libsgmain)+mainplugin；有 root 检测字符串 |
| cn.wearbbs.note | `cn.wearbbs.note` | 3.1 | 2748 | 1/7.9 | 0 | 1 | 7/1/1 | 写存储 | WearNote |
| com.ks.kaishustory.watch | `com.ks.kaishustory.watch` | 2.2.8 | 4645 | 1/7.8 | 24 | 12 | 36/3/3 | 录音,机主信息,写存储,读存储,悬浮窗,改WiFi | 凯叔讲故事 |
| com.ytchildwatch.cnr.okii | `com.ytchildwatch.cnr.okii` | 2.0.1.452 | 4685 | 1/7.4 | 44 | 7 | 27/3/3 | 写设置 | 云听 |
| com.baicizhan.watch | `com.baicizhan.watch` | 1.0.24 | 2231 | 1/7.1 | 8 | 4 | 21/2/2 |  | 百词斩 |
| com.appshare.android.ilisten.watch | `com.appshare.android.ilisten.watch` | 5.8.1212020 | 5102 | 1/6.9 | 5 | 14 | 120/11/9 | 写设置,开机,改WiFi,悬浮窗 | 口袋故事/听书 |
| com.wcp.next | `com.wcp.next` | 1.2 | 3016 | 1/6.8 | 0 | 8 | 14/3/3 | 杀后台,读存储,写存储,全包可见 | WCP-Next（未知手表应用） |
| com.fzbosun.watch.music | `com.fzbosun.watch.music` | 3.6.4 | 4389 | 1/6.7 | 0 | 12 | 35/3/3 | 写存储,读存储,录音,写设置,音频配置,读日志 | 咪咕音乐 |
| com.mygolbs.mybuswatch | `com.mygolbs.mybuswatch` | 2.3.6 | 3403 | 1/6.7 | 16 | 18 | 17/4/4 | 杀后台,粗定位,定位,改WiFi,机主信息,写存储,录音,读存储,写设置 | 掌上公交；运行时脱壳（360加固VIP） |
| com.moji.wear | `com.moji.wear` | 1.4.6 | 3292 | 1/6.4 | 6 | 14 | 17/2/2 | 粗定位,定位,改WiFi,机主信息,写存储,写设置,读日志 | 墨迹天气 |
| com.tencent.taxichild | `com.tencent.taxichild` | 1.1.2 | 4654 | 1/6.4 | 7 | 10 | 13/4/3 | 定位,粗定位,机主信息,改WiFi,悬浮窗 | 腾讯地图宝贝出行 |
| com.grieferpig.papernome | `com.grieferpig.papernome` | 1.1.50.Develop_AW_PaperNome_J17_G7e105fb | 2275 | 1/6.1 | 5 | 3 | 8/1/1 |  | Metronome |
| com.kugou.xtcwatchkgringtone | `com.kugou.xtcwatchkgringtone` | 1.4.5 | 2909 | 1/5.9 | 4 | 8 | 22/2/2 | 写设置,读存储,写存储,机主信息 | 酷狗铃声 |
| com.qjkj.story | `com.qjkj.story` | 4.2.2 | 2044 | 1/5.8 | 0 | 10 | 6/4/4 | 录音,改WiFi,悬浮窗 | 魔法互动故事 |
| com.meike.happypoetry | `com.meike.happypoetry` | 1.0.12 | 2496 | 1/5.8 | 0 | 5 | 16/1/1 | 机主信息 | 爱读古诗 |
| com.tencent.upsport | `com.tencent.upsport` | 2.0.3 | 4857 | 1/5.7 | 2 | 20 | 9/2/1 | 粗定位,定位,读存储,录音,改WiFi,悬浮窗 | 鹅伴运动 |
| com.hhdd.kada.watch | `com.hhdd.kada.watch` | 3.3.2 | 3594 | 1/5.5 | 9 | 11 | 93/7/7 | 录音,改WiFi,悬浮窗 | KaDa故事 |
| com.shuxuebaodian.formula | `com.shuxuebaodian.formula` | 1.2.10 | 2004 | 1/5.3 | 0 | 5 | 16/1/1 | 机主信息 | 数学宝典 |
| com.app.android.yingfu.watch | `com.app.android.yingfu.watch` | 1.0.2 | 3240 | 1/4.8 | 2 | 13 | 30/7/4 | 写设置,开机,机主信息,改WiFi,悬浮窗 | 英孚文化说 |
| cn.kuwo.wearplayer | `cn.kuwo.wearplayer` | 2.4.7 | 2759 | 1/4.7 | 13 | 12 | 41/8/8 | 写存储,写设置,机主信息,音频配置,录音,改WiFi,悬浮窗 | 酷我音乐 |
| com.qx.wysappmarket | `com.qx.wysappmarket` | 3.6.1-CE | 4715 | 2/4.6 | 8 | 10 | 8/4/2 | 读存储,写存储 | 微思应用市场 CE 版 |
| com.clb.watch.seaworld | `com.clb.watch.seaworld` | 1.1.7 | 1889 | 1/4.5 | 0 | 5 | 56/2/2 | 音频配置 | 海洋世界 |
| ink.bishen.bishenwatch | `ink.bishen.bishenwatch` | 1.3.73 | 2604 | 1/4.4 | 20 | 11 | 28/6/6 | 录音,写设置,改WiFi,悬浮窗 | 笔神作文 |
| com.melody.audio_player_sd | `com.melody.audio_player_sd` | 3.1.9 | 2334 | 1/4.2 | 7 | 16 | 10/5/4 | 音频配置,写存储,读存储,录音,录内音 | 粤童年 |
| com.qukan.witisports | `com.qukan.witisports` | 1.1.5 | 1312 | 1/4.2 | 2 | 16 | 13/1/1 | 定位,粗定位,相机,改WiFi,悬浮窗,写存储,读存储 | WitiSports |
| com.changba.watch | `com.changba.watch` | 4.7 | 2779 | 1/4.1 | 7 | 11 | 12/6/6 | 录音,改WiFi,悬浮窗,写存储,读存储 | 唱吧；运行时脱壳（360加固VIP） |
| com.sawa.tidenext | `com.sawa.tidenext` | Epsilon_6  | 4232 | 1/3.8 | 12 | 14 | 37/3/1 | 全包可见,写存储,读存储 | 潮汐（专注/冥想） |
| com.qinlin.edoor | `com.qinlin.edoor` | 1.0.5 | 2356 | 1/2.7 | 0 | 3 | 6/1/1 |  | 亲邻开门 |
| com.sohu.sohuvideo.watch | `com.sohu.sohuvideo.watch` | 1.0.5 | 1500 | 1/2.5 | 6 | 9 | 17/2/2 | 音频配置,任务 | 搜狐有声 |
| com.youyou.starwalkkids2.xxsb | `com.youyou.starwalkkids2.xxsb` | 2.2.9 | 1517 | 1/2.2 | 0 | 5 | 30/22/22 | 机主信息,悬浮窗 | 星空探索 |
| rnapkapp.xiaobty.btbb.cn | `rnapkapp.xiaobty.btbb.cn` | 1.0.6 | 1757 | 1/2.1 | 0 | 19 | 10/3/2 | 定位,粗定位,体征 | 小奔运动 |
| com.fancyar.watchstars | `com.fancyar.watchstars` | 1.50 | 257 | 1/0.3 | 4 | 7 | 3/1/1 | 相机,改WiFi,悬浮窗 | 探索星空 |
| com.alibaba.wireless.security.mainplugin__6.7.250903 | `com.alibaba.wireless.security.mainplugin` | 6.7.250903 | 125 | 1/0.2 | 0 | 0 | 0/0/0 |  | 支付宝安全插件（SecurityGuard） |
| com.alibaba.wireless.security.mainplugin__6.4.163 | `com.alibaba.wireless.security.mainplugin` | 6.4.163 | 54 | 1/0.1 | 0 | 0 | 0/0/0 |  | 支付宝安全插件（SecurityGuard） |

## 4. 玩机工具

| 目录 | 包名 | 版本 | java 数 | dex数/MB | 说明 |
|---|---|---|---|---|---|
| com.coderstory.toolkit | `com.coderstory.toolkit` | 2.1 | 509 | 1/2.7 | CorePatch（绕过签名校验） |
| com.solohsu.android.edxp.manager | `com.solohsu.android.edxp.manager` | 2.2.5 | 1428 | 1/4.4 | EdXposed Manager |
| ru.bluecat.android.xposed.mods.appsettings | `ru.bluecat.android.xposed.mods.appsettings` | 1.5.1 | 921 | 2/2.7 | Xposed App Settings |
| com.zcg.appmanager | `com.zcg.appmanager` | 1.2 | 959 | 1/1.5 | ZCG 应用管理 |
| moye.installer.sine | `moye.installer.sine` | V2.0 | 874 | 1/1.2 | moye 安装器 |
| rj.huanli233.lingmarket | `rj.huanli233.lingmarket` | 2.1.7 | 11964 | 2/8.7 | 灵市场（第三方市场） |
| com.zcg.xtcpatch__1.2 | `com.zcg.xtcpatch` | 1.2 | 730 | 1/1.0 | ZCG 小天才补丁 |
| com.huanli233.systemplus | `com.huanli233.systemplus` | 3.3.2 | 3351 | 1/5.0 | SystemPlus（玩机增强） |
| com.topjohnwu.magisk | `com.topjohnwu.magisk` | 25.2 | 2362 | 1/2.8 | Magisk Manager |

## 5. 无 dex 的 APK（未能反编译）

- `com.baidu.bikenavi`：百度导航（APK 无 classes.dex）（APK 内无 classes*.dex）

## 6. jadx 日志与重跑

- 重跑/补齐：`python3 analysis/rev/full/run_all_jadx.py`（旧系统/雕刻包）、`run_device_jadx.py`（2026-12-29 补拉 78 包）、`run_unpacked_jadx.py`（360/乐固/漫犀脱壳 dex）；已完成的看 `.done` 标记，自动跳过。
- 单类反编译配方（大应用/局部看）：`JAVA_OPTS="-Xmx480m" /home/ashm/tools/jadx/bin/jadx -j 1 --no-res --show-bad-code --single-class <FQCN> --single-class-output <dir>/ <dex 或 apk>`。
- 注意：`/tmp` 是 2.4GB tmpfs，所有产物都在 `analysis/rev/full/`（磁盘）。
