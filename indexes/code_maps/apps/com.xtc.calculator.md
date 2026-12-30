# CODE_MAP · com.xtc.calculator

- 包名：`com.xtc.calculator`
- 版本：`1.3.70.Develop_AW_Calculator_J28_Gc22b41c_Da152d2fe` ｜ 应用名：计算器
- 源码目录：`apps/com.xtc.calculator/sources`
- java 文件数：2754

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.calculator.ui.activity.ControlActivity`

### activity（6）
- 导出：1，其中无权限保护：1
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.calculator.ui.activity.AboutActivity`
- `com.xtc.calculator.ui.activity.ConversionActivity`
- `com.xtc.calculator.ui.activity.ControlActivity` [exported] actions=MAIN,deeplink

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（2）
- 导出：2，其中无权限保护：2
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION

### provider（1）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.xtc.ui`：262
- `android.support.v7`：177
- `rx.internal.operators`：163
- `com.j256.ormlite`：159
- `com.google.protobuf`：151
- `com.xtc.im`：98
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：92
- `com.xtc.utils`：86
- `com.google.gson`：73
- `rx.internal.util`：68
- `com.xtc.calculator`：56
- `com.xtc.compliance`：56
- `com.xtc.assistantapi`：55
- `net.lingala.zip4j`：55
- `android.support.annotation`：51
- `com.xtc.dns`：39
- `android.support.constraint`：36
- `okhttp3`：36
- `okio`：28
- `com.xtc.system`：27
- `rx.functions`：27
- `com.xtc.architecture`：26
- `retrofit2.http`：24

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
- `com.udojava.evalex.TokenizerException`
- `com.xtc.assistantapi.common.DefaultRootDirectiveHandler`
- `com.xtc.assistantapi.core.RootDirectiveHandler`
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
- `com.xtc.compliance.permission.ILocalPermissionProvider`
- `com.xtc.compliance.privacy.AgreementsUpdateChecker`
- `com.xtc.compliance.privacy.IAgreementUpdateCheckedCallback`
- `com.xtc.compliance.privacy.IPrivacyStateProvider`
- `com.xtc.compliance.privacy.data.CachedAgreementsProvider`
- `com.xtc.compliance.privacy.data.DefaultAgreementsProvider`
- `com.xtc.compliance.privacy.data.IAgreementsProvider`
- `com.xtc.compliance.privacy.entity.UpdateConfig`

