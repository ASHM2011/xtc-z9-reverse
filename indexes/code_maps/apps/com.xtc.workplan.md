# CODE_MAP · com.xtc.workplan

- 包名：`com.xtc.workplan`
- 版本：`5.2.00.Develop_AW_WorkPlan_J102_Gdf00aa9_D4b0aa539` ｜ 应用名：作息计划
- 源码目录：`apps/com.xtc.workplan/sources`
- java 文件数：4919

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.workplan.module.list.view.MainActivity`

### activity（12）
- 导出：3，其中无权限保护：3
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.workplan.module.plansetting.view.WeekActivity`
- `com.xtc.workplan.module.plansetting.view.PlanSettingActivity`
- `com.xtc.workplan.module.plansetting.view.RemindMethodActivity`
- `com.xtc.workplan.module.plansetting.view.RepeatSettingActivity`
- `com.xtc.workplan.module.plansetting.view.PlanThemeActivity` [exported] actions=workplan
- `com.xtc.workplan.module.list.view.AboutWorkPlanActivity`
- `com.xtc.workplan.module.list.view.MainActivity` [exported] actions=MAIN,directive,workplan
- `com.xtc.workplan.module.test.TestActivity`

### service（3）
- 导出：2，其中无权限保护：2
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.workplan.service.KeepAliveService` [exported]
- `com.xtc.workplan.assistant.service.WorkPlanAssistantService` [exported] actions=directive

### receiver（5）
- 导出：5，其中无权限保护：5
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.workplan.app_widget.WorkPlanProvider` [exported] actions=APPWIDGET_UPDATE,WidgetProvider,APP_WIDGET_UPDATE
- `com.xtc.workplan.receiver.ImReceiver` [exported] actions=data
- `com.xtc.workplan.receiver.AlarmReceiver` [exported] actions=ring,DATE_CHANGED,BOOT_COMPLETED

### provider（3）
- 导出：3，其中无权限保护：3
- `com.xtc.xtcoco.EcFileProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `com.xtc.workplan.cardwidget.WorkPlanCardWidgetProvider` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.bumptech.glide`：290
- `com.xtc.ui`：264
- `kotlinx.coroutines.flow`：211
- `android.support.v7`：187
- `com.j256.ormlite`：179
- `rx.internal.operators`：163
- `com.google.protobuf`：151
- `kotlinx.coroutines`：141
- `com.airbnb.lottie`：108
- `com.xtc.utils`：107
- `com.xtc.workplan`：105
- `kotlin.collections`：98
- `com.xtc.im`：97
- `com.xtc.database`：96
- `kotlin`：94
- `kotlinx.coroutines.channels`：94
- `com.xtc.httplib`：93
- `com.xtc.bigdata`：92
- `kotlin.jvm.internal`：80
- `rx.internal.util`：68
- `com.google.gson`：63
- `com.xtc.cardwidget`：58
- `com.xtc.compliance`：56
- `com.xtc.assistantapi`：55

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
- `com.bumptech.glide.load.resource.gif.GifBitmapProvider`
- `com.bumptech.glide.manager.ConnectivityMonitor`
- `com.bumptech.glide.manager.ConnectivityMonitorFactory`
- `com.bumptech.glide.manager.DefaultConnectivityMonitor`
- `com.bumptech.glide.manager.DefaultConnectivityMonitorFactory`
- `com.bumptech.glide.manager.NullConnectivityMonitor`
- `com.bumptech.glide.signature.ApplicationVersionSignature`
- `com.bumptech.glide.signature.EmptySignature`
- `com.bumptech.glide.signature.MediaStoreSignature`
- `com.bumptech.glide.util.FixedPreloadSizeProvider`
- `com.bumptech.glide.util.ViewPreloadSizeProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.j256.ormlite.sqlcipher.DatabaseEncrypted`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.qiniu.android.collect.UploadInfoCollector`
- `com.qiniu.android.storage.FormUploader`
- `com.qiniu.android.storage.Recorder`
- `com.qiniu.android.storage.ResumeUploader`
- `com.qiniu.android.storage.UpCancellationSignal`
- `com.qiniu.android.storage.UpToken`
- `com.qiniu.android.storage.UploadManager`
- `com.qiniu.android.storage.UploadOptions`
- `com.qiniu.android.storage.persistent.FileRecorder`
- `com.qiniu.android.utils.AsyncRun`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.mmkv.NativeBuffer`
- `com.xtc.assistantapi.common.DefaultRootDirectiveHandler`

