# CODE_MAP · com.xtc.devicemanager

- 包名：`com.xtc.devicemanager`
- 版本：`6.3.60.Develop_AW_Devicemanager_J110_G0928915` ｜ 应用名：智能设备
- 源码目录：`apps/com.xtc.devicemanager/sources`
- java 文件数：5270

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.devicemanager.view.activity.GuideActivity`

### activity（12）
- 导出：3，其中无权限保护：3
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.devicemanager.view.activity.AboutThemeActivity`
- `com.xtc.devicemanager.view.activity.MainActivity`
- `com.xtc.devicemanager.view.activity.GuideActivity` [exported] actions=MAIN,DEVICE_APP
- `com.xtc.devicemanager.view.activity.DeviceWebActivity` [exported]
- `com.xtc.devicemanager.view.activity.FindDeviceActivity` [exported]
- `com.xtc.devicemanager.view.activity.ConnectDeviceActivity`
- `com.xtc.devicemanager.view.activity.CommonWebActivity`
- `com.xtc.devicemanager.view.activity.DeviceSettingActivity`
- `com.xtc.devicemanager.view.activity.DebugActivity`

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（3）
- 导出：3，其中无权限保护：3
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.devicemanager.push.DeviceManagerIMReceiver` [exported] actions=data

### provider（3）
- 导出：3，其中无权限保护：3
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `com.xtc.devicemanager.provider.AppCommandProvider` [exported]
- `com.xtc.devicemanager.provider.BindDeviceProvider` [exported]

## 包结构（Top 25）
- `e.b.a`：292
- `com.xtc.ui`：262
- `kotlinx.coroutines.flow`：194
- `com.j256.ormlite`：159
- `e.a.a`：155
- `e.d.a`：136
- `k.q.b`：129
- `h.a`：124
- `org.conscrypt`：123
- `e.c.a`：108
- `com.xtc.httplib`：93
- `com.xtc.bigdata`：92
- `com.xtc.jsapi`：84
- `kotlinx.coroutines.channels`：76
- `e.f.q`：75
- `com.google.gson`：73
- `e.f.f`：70
- `e.f.m`：67
- `g.g1`：67
- `com.xtc.shareapi`：66
- `com.xtc.ultraframework`：64
- `k.q.e`：59
- `g`：58
- `com.xtc.im`：57
- `g.p1.c`：56

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.loader.content.ModernAsyncTask`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.qiniu.android.storage.UploadData`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.client.listener.XtcBleDataUploadListener`
- `com.xtc.compliance.privacy.entity.UpdateConfig`
- `com.xtc.devicemanager.bean.req.RequestUpdateFv`
- `com.xtc.devicemanager.provider.AppCommandProvider`
- `com.xtc.devicemanager.provider.BindDeviceProvider`
- `com.xtc.dns.bean.HttpDnsInfo`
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
- `com.xtc.httplib.rxadapter.HttpTokenExpireException`
- `com.xtc.httplib.util.DesEncryptUtil`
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
- `com.xtc.im.core.common.response.entity.EncryptSetResponseEntity`
- `com.xtc.im.core.common.response.entity.LoginResponseEntity`
- `com.xtc.im.core.common.response.entity.SyncFinishResponseEntity`
- `com.xtc.im.core.common.response.entity.SyncInformResponseEntity`
- `com.xtc.im.core.common.response.entity.SyncResponseEntity`
- `com.xtc.im.core.common.response.entity.SyncTriggerResponseEntity`
- `com.xtc.im.core.common.response.entity.third.ThirdSyncFinResponseEntity`
- `com.xtc.im.core.common.response.entity.third.ThirdSyncInformResponseEntity`
- `com.xtc.im.core.common.response.entity.third.ThirdSyncResponseEntity`

