# CODE_MAP · com.xtc.worldclock

- 包名：`com.xtc.worldclock`
- 版本：`1.2.00.Develop_AW_WorldClock_J28_G216e673_Da152d2fe` ｜ 应用名：世界时钟
- 源码目录：`apps/com.xtc.worldclock/sources`
- java 文件数：3619

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.worldclock.ui.activity.SplashActivity`

### activity（6）
- 导出：1，其中无权限保护：1
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.worldclock.ui.activity.AboutActivity`
- `com.xtc.worldclock.ui.activity.WorldActivity`
- `com.xtc.worldclock.ui.activity.MainActivity`
- `com.xtc.worldclock.ui.activity.SplashActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（1）
- 导出：1，其中无权限保护：1
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION

### provider（1）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `kotlinx.coroutines.flow`：239
- `com.j256.ormlite`：179
- `com.alibaba.fastjson`：172
- `kotlinx.coroutines`：145
- `com.xtc.worldclock`：127
- `b.a.a`：117
- `kotlinx.coroutines.channels`：100
- `com.xtc.database`：98
- `com.xtc.httplib`：93
- `com.xtc.bigdata`：92
- `com.google.android`：85
- `b.a.b`：83
- `kotlinx.coroutines.internal`：68
- `com.xtc.shareapi`：67
- `com.google.gson`：63
- `androidx.annotation`：57
- `a.b.e`：56
- `com.xtc.ui`：41
- `a.h.j`：40
- `a.f.b`：38
- `b.c.a`：37
- `a.s`：36
- `okhttp3`：36
- `c.v`：35
- `a.l.a`：30

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.location.LocationRequestCompat$Quality`
- `androidx.lifecycle.ViewModelProvider`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.google.android.material.transition.SlideDistanceProvider$GravityFlag`
- `com.google.android.material.transition.platform.SlideDistanceProvider$GravityFlag`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.j256.ormlite.sqlcipher.DatabaseEncrypted`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.compliance.privacy.entity.UpdateConfig`
- `com.xtc.database.encrypt.EncryptDatabaseHelper`
- `com.xtc.database.encrypt.local.NativeFileOperations`
- `com.xtc.database.encrypt.local.NativeKeyDerivation`
- `com.xtc.database.encrypt.observer.DataUpdateHandler`
- `com.xtc.database.encrypt.observer.DataUpdateManager`
- `com.xtc.database.encrypt.observer.DataUpdateThreadMode`
- `com.xtc.database.encrypt.util.EncryptDatabaseUtil`
- `com.xtc.database.ormlite.DatabaseSyncUtils`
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
- `com.xtc.log.exception.LogSecurityException`
- `com.xtc.log.logger.AsyncLogger`
- `com.xtc.log.util.ProviderUtil`
- `com.xtc.utils.security.XtcSecurity`
- `com.xtc.worldclock.data.db.WorldClockDbManager$insertOrUpdateBasicWorldClock$1`
- `com.xtc.worldclock.data.db.WorldClockDbManager$updateSortWorldClockList$1`
- `kotlin.ExperimentalUnsignedTypes`
- `kotlin.jvm.JvmRecord`
- `kotlin.jvm.Synchronized`
- `kotlinx.coroutines.debug.internal.AgentInstallationType`
- `kotlinx.coroutines.debug.internal.DebugProbesImpl$dumpCoroutinesSynchronized$1$2`
- `kotlinx.coroutines.internal.SynchronizedKt`

