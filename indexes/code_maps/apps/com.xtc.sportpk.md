# CODE_MAP · com.xtc.sportpk

- 包名：`com.xtc.sportpk`
- 版本：`4.9.60.Develop_AW_SportPk_J97_G1d8658a_D59a99d88` ｜ 应用名：运动PK
- 源码目录：`apps/com.xtc.sportpk/sources`
- java 文件数：4332

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.sportpk.activity.MainActivity`

### activity（9）
- 导出：1，其中无权限保护：1
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.sportpk.activity.PKResultActivity`
- `com.xtc.sportpk.activity.PKActivity`
- `com.xtc.sportpk.activity.AboutSportPkActivity`
- `com.xtc.sportpk.activity.SmartRabbitActivity`
- `com.xtc.sportpk.activity.Face2FaceActivity`
- `com.xtc.sportpk.activity.MainActivity` [exported] actions=MAIN,deeplink

### service（3）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.sportpk.bluetooth.service.BleManagerService`
- `com.xtc.sportpk.bluetooth.service.AddFriendsService`

### receiver（2）
- 导出：1，其中无权限保护：1
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.sportpk.receiver.SportPKIMReceiver` actions=data

### provider（1）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `kotlin.reflect.jvm`：809
- `android.support.v4`：440
- `com.xtc.ui`：242
- `android.support.v7`：177
- `rx.internal.operators`：163
- `com.j256.ormlite`：159
- `com.google.protobuf`：151
- `com.airbnb.lottie`：108
- `com.xtc.im`：102
- `com.xtc.utils`：101
- `kotlin.collections`：98
- `kotlin`：94
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：92
- `com.xtc.sportpk`：84
- `kotlin.jvm.internal`：80
- `com.google.gson`：69
- `rx.internal.util`：68
- `net.lingala.zip4j`：55
- `kotlin.sequences`：54
- `android.support.annotation`：51
- `androidx.annotation`：51
- `kotlin.text`：41
- `com.xtc.dns`：39
- `android.support.constraint`：36

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.support.v4.animation.AnimatorProvider`
- `android.support.v4.animation.AnimatorUpdateListenerCompat`
- `android.support.v4.animation.GingerbreadAnimatorCompatProvider`
- `android.support.v4.animation.HoneycombMr1AnimatorCompatProvider`
- `android.support.v4.app.BackStackRecord`
- `android.support.v4.content.AsyncTaskLoader`
- `android.support.v4.content.FileProvider`
- `android.support.v4.content.ModernAsyncTask`
- `android.support.v4.media.VolumeProviderCompat`
- `android.support.v4.media.VolumeProviderCompatApi21`
- `android.support.v4.net.DatagramSocketWrapper`
- `android.support.v4.os.AsyncTaskCompat`
- `android.support.v4.os.AsyncTaskCompatHoneycomb`
- `android.support.v4.os.CancellationSignal`
- `android.support.v4.os.CancellationSignalCompatJellybean`
- `android.support.v4.view.ActionProvider`
- `android.support.v4.view.AsyncLayoutInflater`
- `android.support.v4.view.ViewPropertyAnimatorUpdateListener`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompat`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatJellyBean`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatKitKat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatIcs`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatIcsMr1`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatJellyBean`
- `android.support.v7.util.AsyncListUtil`
- `android.support.v7.util.BatchingListUpdateCallback`
- `android.support.v7.util.ListUpdateCallback`
- `android.support.v7.widget.ShareActionProvider`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.mmkv.NativeBuffer`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.dns.bean.HttpDnsInfo`
- `com.xtc.dns.bean.HttpDnsPack`
- `com.xtc.dns.client.HttpDnsManager`
- `com.xtc.dns.client.resolver.CourseProviders`
- `com.xtc.dns.dnsp.provider.IDnsProvider`
- `com.xtc.dns.dnsp.provider.LocalDnsProvider`
- `com.xtc.dns.dnsp.provider.TencentHttpDnsProvider`
- `com.xtc.dns.provider.CourseProviders`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.dns.util.DesEncryptUtil`
- `com.xtc.domain.config.ChainedDomainConfigProvider`
- `com.xtc.domain.config.DomainConfigProvider`
- `com.xtc.domain.config.file.FileDomainConfigProvider`
- `com.xtc.domain.config.http.HttpDomainConfigProvider`
- `com.xtc.domain.config.provider.ProviderDomainConfigProvider`

