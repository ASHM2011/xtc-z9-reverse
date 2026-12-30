# CODE_MAP · com.xtc.planetarydiary

- 包名：`com.xtc.planetarydiary`
- 版本：`1.3.56.Develop_AW_PlanetaryDiary_J95_Gae1aecf_Da152d2fe` ｜ 应用名：行星记
- 源码目录：`apps/com.xtc.planetarydiary/sources`
- java 文件数：5150

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.planetarydiary.bussiness.module.main.view.DiaryMainActivity`

### activity（17）
- 导出：5，其中无权限保护：5
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.planetarydiary.bussiness.module.blackHole.TreeHoleActivity`
- `com.xtc.planetarydiary.bussiness.module.blackHole.RecordingActivity` [exported] actions=directive
- `com.xtc.planetarydiary.bussiness.module.blackHole.EditTextActivity` [exported] actions=directive
- `com.xtc.planetarydiary.bussiness.module.diarymore.view.DrawPlanetActivity`
- `com.xtc.planetarydiary.bussiness.module.diarymore.view.PlanetManageActivity` [exported] actions=directive
- `com.xtc.planetarydiary.bussiness.module.diarylist.view.DiaryDateActivity`
- `com.xtc.planetarydiary.bussiness.module.diarymore.view.AboutActivity`
- `com.xtc.planetarydiary.bussiness.module.diaryadd.view.BigPicturePageActivity`
- `com.xtc.planetarydiary.bussiness.module.diaryadd.view.DatePickActivity`
- `com.xtc.planetarydiary.bussiness.module.diaryadd.view.DateSelectActivity`
- `com.xtc.planetarydiary.bussiness.module.diaryadd.view.WeatherSelectActivity`
- `com.xtc.planetarydiary.bussiness.module.diaryadd.view.DiaryEditActivity`
- `com.xtc.planetarydiary.bussiness.module.planetselect.view.PlanetSelectActivity` [exported] actions=directive
- `com.xtc.planetarydiary.bussiness.module.main.view.DiaryMainActivity` [exported] actions=MAIN,directive

### service（4）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.planetarydiary.bussiness.service.TreeHoleUploadService`
- `com.xtc.planetarydiary.bussiness.module.diaryadd.service.PublishService`
- `com.xtc.planetarydiary.bussiness.service.RecordingService`

### receiver（3）
- 导出：3，其中无权限保护：3
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.planetarydiary.bussiness.receiver.DiaryIMReceiver` [exported] actions=data

### provider（2）
- 导出：2，其中无权限保护：2
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `com.xtc.planetarydiary.ScreenshotProvide` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.bumptech.glide`：290
- `com.xtc.ui`：242
- `com.xtc.planetarydiary`：236
- `com.googlecode.mp4parser`：221
- `android.support.v7`：187
- `com.j256.ormlite`：179
- `rx.internal.operators`：163
- `com.airbnb.lottie`：161
- `com.google.protobuf`：151
- `com.qiniu.android`：151
- `org.conscrypt`：123
- `com.coremedia.iso`：114
- `org.mp4parser.aspectj`：113
- `com.xtc.im`：98
- `kotlin.collections`：98
- `com.xtc.utils`：95
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：92
- `com.xtc.ultraframework`：91
- `kotlin`：90
- `kotlin.jvm.internal`：80
- `com.google.gson`：73
- `rx.internal.util`：68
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
- `com.coremedia.iso.boxes.ItemLocationBox`
- `com.coremedia.iso.boxes.RecordingYearBox`
- `com.coremedia.iso.boxes.SyncSampleBox`
- `com.coremedia.iso.boxes.threegpp26244.LocationInformationBox`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.googlecode.mp4parser.authoring.builder.SyncSampleIntersectFinderImpl`
- `com.googlecode.mp4parser.authoring.tracks.CencDecryptingTrackImpl`
- `com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack`
- `com.googlecode.mp4parser.authoring.tracks.CencEncryptingTrackImpl`
- `com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes.CuePayloadBox`
- `com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox`
- `com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox`
- `com.googlecode.mp4parser.boxes.apple.AppleRecordingYear2Box`
- `com.googlecode.mp4parser.boxes.apple.AppleRecordingYearBox`
- `com.googlecode.mp4parser.boxes.apple.AppleVariableSignedIntegerBox`
- `com.googlecode.mp4parser.boxes.cenc.CencDecryptingSampleList`
- `com.googlecode.mp4parser.boxes.cenc.CencEncryptingSampleList`
- `com.googlecode.mp4parser.boxes.dece.BaseLocationBox`

