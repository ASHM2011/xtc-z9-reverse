# CODE_MAP · com.xtc.vlog

- 包名：`com.xtc.vlog`
- 版本：`11.6.11.Develop_AW_Vlog_J201_Gcdfc961_Debbc3730` ｜ 应用名：拍立拍
- 源码目录：`apps/com.xtc.vlog/sources`
- java 文件数：8652

## 入口 / 组件
- **LAUNCHER Activity**：`com.github.moduth.blockcanary.ui.DisplayActivity`, `com.xtc.vlog.module.view.activity.HomeActivity`

### activity（39）
- 导出：10，其中无权限保护：10
- `com.github.moduth.blockcanary.ui.DisplayActivity` [exported] actions=MAIN
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.business.content.module.view.VideoDetailsActivity` [exported]
- `com.xtc.business.content.module.view.WebActivity` [exported] actions=WebActivity
- `com.xtc.business.content.module.view.InvalidProductionActivity`
- `com.xtc.business.content.module.view.ReportResultActivity`
- `com.xtc.business.content.module.view.ReportActivity`
- `com.xtc.business.content.module.view.personalinfo.VLogerNumberActivity`
- `com.xtc.business.content.module.view.personalinfo.NameActivity`
- `com.xtc.business.content.module.view.personalinfo.HeadActivity`
- `com.xtc.business.content.module.view.PersonalInfoActivity`
- `com.xtc.business.content.module.view.MyAttentionActivity`
- `com.xtc.business.content.module.view.MyFansActivity`
- `com.xtc.business.content.module.view.BiuListActivity`
- `com.xtc.business.content.module.view.AuthorActivity`
- `com.xtc.business.content.module.view.VLogNoticeActivity`
- `com.xtc.business.content.module.view.ProductionListActivity`
- `com.xtc.business.content.module.view.AccountInfoActivity`
- `com.xtc.business.content.module.view.NoVideoHintActivity`
- `com.xtc.business.content.module.view.PersonalizedSettingActivity`
- `com.xtc.business.content.module.view.SettingActivity`
- `com.xtc.operation.module.topic.view.TopicDetailActivity` [exported]
- `com.xtc.operation.module.topic.view.TopicExamplePlayActivity`
- `com.xtc.operation.module.topic.view.TopicOperationActivity`
- `com.xtc.production.module.albumedit.view.AlbumPickerActivity`
- `com.xtc.production.module.xtcphotoalbum.view.XtcPhotoAlbumActivity`
- `com.xtc.production.module.xtcmimo.view.XtcMimoActivity`
- `com.xtc.production.module.selfsmartcut.view.SelfSmartCutActivity`
- `com.xtc.production.module.getsame.view.GetSameVideoActivity` [exported]
- `com.xtc.production.module.initial.view.RecordActivity` [exported]
- `com.xtc.production.module.initial.view.ProductionActivity` [exported]
- `com.xtc.production.module.initial.view.EditVideoActivity`
- `com.xtc.production.special.support.edit.OperationEditVideoActivity`
- `com.xtc.production.module.initial.view.SelectCountDownActivity`
- `com.xtc.vlog.module.view.activity.HomeActivity` [exported] actions=MAIN

### service（8）
- 导出：4，其中无权限保护：4
- `com.xtc.model.common.download.ModelDownloadService`
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.downloadlib.service.NetworkMonitorService` [exported]
- `com.efs.sdk.memleaksdk.monitor.UMonitorService`
- `com.xtc.business.content.module.upload.service.SelfKillService` [exported]
- `com.xtc.business.content.service.VLogDeleteCacheService` [exported]
- `com.xtc.business.content.module.upload.service.UploadService` [exported]
- `com.xtc.production.module.manager.resources.service.ResourceDownloadService`

### receiver（4）
- 导出：4，其中无权限保护：4
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.bytedance.raphael.RaphaelReceiver` [exported] actions=ACTION_START,ACTION_STOP,ACTION_PRINT
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.vlog.account.provider.push.VLogIMReceiver` [exported] actions=data,ACTIOON_CHANGE_LANGUAGE,ACTION_CHANGE_REGION

### provider（3）
- 导出：2，其中无权限保护：2
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `com.xtc.vlog.account.provider.provider.AccountInfoProvider`

## 包结构（Top 25）
- `android.support.v4`：440
- `com.bumptech.glide`：294
- `com.efs.sdk`：273
- `com.xtc.ui`：263
- `kotlinx.coroutines.flow`：236
- `com.xtc.common`：223
- `com.googlecode.mp4parser`：221
- `com.xtc.business`：218
- `com.xtc.framework`：210
- `org.checkerframework.checker`：208
- `android.support.v7`：191
- `com.j256.ormlite`：179
- `com.xtc.production`：179
- `com.alibaba.fastjson`：172
- `rx.internal.operators`：163
- `com.google.protobuf`：151
- `com.qiniu.android`：145
- `kotlinx.coroutines`：142
- `com.xtc.web`：135
- `com.umeng.commonsdk`：120
- `org.conscrypt`：120
- `com.coremedia.iso`：114
- `org.mp4parser.aspectj`：113
- `com.airbnb.lottie`：108
- `com.xtc.utils`：105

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
- `com.alibaba.android.mnnkit.monitor.LogInfo`
- `com.alibaba.android.mnnkit.monitor.MNNMonitor`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.aliyun.sls.android.sdk.core.AsyncTask`
- `com.aliyun.sls.android.sdk.core.auth.CredentialProvider`
- `com.aliyun.sls.android.sdk.core.auth.FederationToken`
- `com.aliyun.sls.android.sdk.core.auth.HmacSHA1Signature`
- `com.aliyun.sls.android.sdk.core.auth.PlainTextAKSKCredentialProvider`
- `com.aliyun.sls.android.sdk.core.auth.StsTokenCredentialProvider`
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
- `com.coremedia.iso.boxes.ItemLocationBox`
- `com.coremedia.iso.boxes.RecordingYearBox`
- `com.coremedia.iso.boxes.SyncSampleBox`
- `com.coremedia.iso.boxes.threegpp26244.LocationInformationBox`
- `com.efs.sdk.base.processor.action.ILogEncryptAction`
- `com.efs.sdk.base.protocol.record.AbsRecordLog`
- `com.efs.sdk.memleaksdk.monitor.UMonitor`
- `com.efs.sdk.memleaksdk.monitor.UMonitorConfigJava`

