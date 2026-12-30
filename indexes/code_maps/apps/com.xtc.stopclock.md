# CODE_MAP · com.xtc.stopclock

- 包名：`com.xtc.stopclock`
- 版本：`5.4.00.Develop_AW_StopClock_J122_G7165b55_D` ｜ 应用名：秒表
- 源码目录：`apps/com.xtc.stopclock/sources`
- java 文件数：5068

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.stopclock.module.view.ControlActivity`

### activity（5）
- 导出：1，其中无权限保护：1
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.stopclock.module.view.SplashActivity`
- `com.xtc.stopclock.module.view.ControlActivity` [exported] actions=MAIN,directive

### service（3）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.stopclock.module.service.TimerService`
- `com.xtc.stopclock.module.service.StopWatchService`

### receiver（3）
- 导出：3，其中无权限保护：2
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.stopclock.module.app_widget.StopWatchProvider` [exported] actions=APPWIDGET_UPDATE,WidgetProvider

### provider（2）
- 导出：1，其中无权限保护：1
- `androidx.startup.InitializationProvider`
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `com.xtc.ui`：263
- `com.j256.ormlite`：159
- `x8`：159
- `com.google.protobuf`：151
- `k1`：151
- `k7`：117
- `n6`：116
- `d8`：113
- `com.xtc.bigdata`：105
- `p`：96
- `com.xtc.httplib`：95
- `com.xtc.im`：89
- `androidx.appcompat.widget`：85
- `androidx.lifecycle`：81
- `kotlinx.coroutines.flow`：74
- `com.google.gson`：73
- `q0`：70
- `v5`：69
- `androidx.annotation`：68
- `u5`：63
- `s7`：57
- `r6`：48
- `rx.internal.util`：48
- `a1`：44
- `androidx.recyclerview.widget`：43

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.core.location.LocationRequestCompat`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstaller`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.xtc.assistantapi.custom.message.ClickLinkPayload`
- `com.xtc.assistantapi.custom.message.RecoverClickLinkPayload`
- `com.xtc.assistantapi.message.Payload`
- `com.xtc.assistantapi.message.PayloadConfig`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.bigdata.monitor.start.ActivityRecord`
- `com.xtc.bigdata.monitor.start.ActivityRecordPendingEvent`
- `com.xtc.bigdata.monitor.start.AppStartMonitor`
- `com.xtc.bigdata.monitor.start.StartMonitorConfig`
- `com.xtc.bigdata.monitor.start.db.StartRecord`
- `com.xtc.bigdata.monitor.start.db.StartRecordDao`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.httplib.annotation.NoNeedToken`
- `com.xtc.httplib.annotation.ShutdownLocationAllow`
- `com.xtc.httplib.auth.HttpTokenExpireManager`
- `com.xtc.httplib.bean.EncryptData`
- `com.xtc.httplib.confupdate.ConfUpdatesInfoManager`
- `com.xtc.httplib.confupdate.HttpConfUpdate`
- `com.xtc.httplib.constant.HttpTokenState`
- `com.xtc.httplib.constant.RsaEncryptType`
- `com.xtc.httplib.okhttp.ConfUpdateInterceptor`
- `com.xtc.httplib.okhttp.LogInterceptor`
- `com.xtc.httplib.okhttp.MonitorInterceptor`
- `com.xtc.httplib.okhttp.OnHttpSuccessMonitorListener`
- `com.xtc.httplib.okhttp.ShutdownLocationInterceptor`
- `com.xtc.httplib.okhttp.StreamDecryptResponseBody`
- `com.xtc.httplib.rxadapter.HttpTokenExpireException`
- `com.xtc.httplib.util.DesEncryptUtil`
- `com.xtc.im.core.common.request.EncryptWapper`
- `com.xtc.im.core.common.request.entity.AccountRequestEntity`
- `com.xtc.im.core.common.request.entity.EncryptSetRequestEntity`
- `com.xtc.im.core.common.request.entity.LoginRequestEntity`
- `com.xtc.im.core.common.request.entity.SyncFinishAckRequestEntity`
- `com.xtc.im.core.common.request.entity.SyncRequestEntity`
- `com.xtc.im.core.common.request.entity.SyncTriggerRequestEntity`
- `com.xtc.im.core.common.request.entity.third.ThirdSyncFinAckRequestEntity`
- `com.xtc.im.core.common.request.entity.third.ThirdSyncRequestEntity`
- `com.xtc.im.core.common.request.entity.third.ThirdSyncTriggerRequestEntity`
- `com.xtc.im.core.common.response.entity.AccountResponseEntity`

