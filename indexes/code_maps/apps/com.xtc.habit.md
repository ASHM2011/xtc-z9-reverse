# CODE_MAP · com.xtc.habit

- 包名：`com.xtc.habit`
- 版本：`1.8.00.Develop_AW_Habit_J44_Gf406cf2` ｜ 应用名：习惯养成
- 源码目录：`apps/com.xtc.habit/sources`
- java 文件数：3098

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.habit.module.splash.view.SplashActivity`

### activity（6）
- 导出：2，其中无权限保护：2
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.habit.module.apply.view.AboutHabitActivity`
- `com.xtc.habit.module.apply.view.ApplyTaskActivity`
- `com.xtc.habit.module.task.view.TaskActivity` [exported]
- `com.xtc.habit.module.splash.view.SplashActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（2）
- 导出：2，其中无权限保护：2
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.habit.module.push.receive.HabitReceiver` [exported] actions=data

### provider（1）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.xtc.ui`：262
- `com.j256.ormlite`：179
- `com.alibaba.fastjson`：172
- `rx.internal.operators`：163
- `com.google.protobuf`：151
- `android.support.v7`：141
- `com.airbnb.lottie`：108
- `com.xtc.database`：97
- `com.xtc.im`：95
- `com.xtc.httplib`：93
- `com.xtc.utils`：93
- `com.xtc.bigdata`：92
- `rx.internal.util`：68
- `com.xtc.shareapi`：66
- `com.google.gson`：63
- `com.xtc.compliance`：56
- `com.xtc.habit`：54
- `android.support.annotation`：51
- `androidx.annotation`：51
- `com.xtc.dns`：39
- `com.xtc.system`：39
- `okhttp3`：36
- `okio`：28
- `rx.functions`：27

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
- `android.support.v7.widget.ShareActionProvider`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.j256.ormlite.sqlcipher.DatabaseEncrypted`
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
- `com.xtc.compliance.permission.ILocalPermissionProvider`
- `com.xtc.compliance.privacy.AgreementsUpdateChecker`
- `com.xtc.compliance.privacy.IAgreementUpdateCheckedCallback`
- `com.xtc.compliance.privacy.IPrivacyStateProvider`
- `com.xtc.compliance.privacy.data.CachedAgreementsProvider`
- `com.xtc.compliance.privacy.data.DefaultAgreementsProvider`
- `com.xtc.compliance.privacy.data.IAgreementsProvider`
- `com.xtc.compliance.privacy.entity.UpdateConfig`
- `com.xtc.compliance.privacy.state.NewPrivacyStateProvider`
- `com.xtc.database.encrypt.EncryptDatabaseHelper`
- `com.xtc.database.encrypt.local.NativeFileOperations`
- `com.xtc.database.encrypt.local.NativeKeyDerivation`
- `com.xtc.database.encrypt.observer.DataUpdateHandler`

