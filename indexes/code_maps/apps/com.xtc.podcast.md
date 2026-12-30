# CODE_MAP · com.xtc.podcast

- 包名：`com.xtc.podcast`
- 版本：`1.2.51.Develop_AW_XtcStory_J88_G1bbb8c0_Da152d2fe` ｜ 应用名：天才听
- 源码目录：`apps/com.xtc.podcast/sources`
- java 文件数：5923

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.podcast.ui.activity.GuideActivity`

### activity（18）
- 导出：2，其中无权限保护：2
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.podcast.ui.activity.InspirationActivity`
- `com.xtc.podcast.ui.activity.SaveAudioActivity`
- `com.xtc.podcast.ui.activity.RecordActivity`
- `com.xtc.podcast.ui.activity.DragActivity`
- `com.xtc.podcast.ui.activity.BookAlbumActivity`
- `com.xtc.podcast.ui.activity.ShareActivity` [exported]
- `com.xtc.podcast.ui.activity.SettingActivity`
- `com.xtc.podcast.ui.activity.PlayActivity`
- `com.xtc.podcast.ui.activity.UseInfoActivity`
- `com.xtc.podcast.ui.activity.CategoryActivity`
- `com.xtc.podcast.ui.activity.MoreActivity`
- `com.xtc.podcast.ui.activity.AboutActivity`
- `com.xtc.podcast.ui.activity.SearchActivity`
- `com.xtc.podcast.ui.activity.MainActivity`
- `com.xtc.podcast.ui.activity.GuideActivity` [exported] actions=MAIN

### service（4）
- 导出：1，其中无权限保护：1
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.podcast.ui.assistant.QueryAssistantStoryService`
- `com.xtc.podcast.ui.assistant.StoryAssistantService` [exported]
- `com.xtc.podcast.ui.service.StoryPlayService`

### receiver（5）
- 导出：4，其中无权限保护：4
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.xtc.podcast.ui.broadcast.StoryNotificationReceiver` [exported] actions=NOTIFICATION_PREVIOUS,NOTIFICATION_NEXT,NOTIFICATION_PLAY_PAUSE
- `com.xtc.podcast.ui.broadcast.StoryIMReceiver` [exported] actions=data

### provider（5）
- 导出：4，其中无权限保护：4
- `com.xtc.xtcoco.EcFileProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `android.support.v4.content.FileProvider`
- `com.xtc.podcast.ui.card.CardEventProvider` [exported]
- `com.xtc.podcast.ui.card.CardWidgetProvider` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.xtc.podcast`：292
- `com.bumptech.glide`：290
- `com.xtc.ui`：262
- `com.googlecode.mp4parser`：221
- `kotlinx.coroutines.flow`：211
- `android.support.v7`：187
- `com.alibaba.fastjson`：172
- `rx.internal.operators`：163
- `com.airbnb.lottie`：161
- `com.j256.ormlite`：159
- `com.google.protobuf`：151
- `com.qiniu.android`：151
- `kotlinx.coroutines`：141
- `org.conscrypt`：123
- `com.coremedia.iso`：114
- `org.mp4parser.aspectj`：113
- `com.xtc.im`：106
- `kotlin.collections`：98
- `com.xtc.utils`：97
- `kotlin`：94
- `kotlinx.coroutines.channels`：94
- `com.xtc.httplib`：93
- `com.xtc.bigdata`：92
- `kotlin.jvm.internal`：80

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
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.arthenica.mobileffmpeg.AsyncFFmpegExecuteTask`
- `com.arthenica.mobileffmpeg.AsyncFFprobeExecuteTask`
- `com.arthenica.mobileffmpeg.AsyncGetMediaInformationTask`
- `com.arthenica.mobileffmpeg.CameraSupport`
- `com.arthenica.mobileffmpeg.Signal`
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
- `com.google.webp.libwebpJNI`
- `com.googlecode.mp4parser.authoring.builder.SyncSampleIntersectFinderImpl`
- `com.googlecode.mp4parser.authoring.tracks.CencDecryptingTrackImpl`
- `com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack`

