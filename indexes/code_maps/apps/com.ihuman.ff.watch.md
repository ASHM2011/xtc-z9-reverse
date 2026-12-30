# CODE_MAP · com.ihuman.ff.watch

- 包名：`com.ihuman.ff.watch`
- 版本：`1.1.2` ｜ 应用名：俩喵英语
- 源码目录：`apps/com.ihuman.ff.watch/sources`
- java 文件数：8732

## 入口 / 组件
- **LAUNCHER Activity**：`com.ihuman.ff.watch.ui.launch.LaunchActivity`

### activity（19）
- 导出：3，其中无权限保护：3
- `com.ihuman.sdk.lib.wearable.brand.xtc.XtcPayActivity`
- `com.ihuman.ff.watch.ui.eyecare.EyeCareActivity`
- `com.ihuman.ff.watch.ui.share.ShareActivity` [exported]
- `com.ihuman.ff.watch.ui.grammar.play.audio.CacheSettingsActivity`
- `com.ihuman.ff.watch.ui.grammar.play.audio.GrammarPlayerActivity` [exported]
- `com.ihuman.ff.watch.ui.vip.ShopActivity`
- `com.ihuman.ff.watch.ui.vip.VipPayActivity`
- `com.ihuman.ff.watch.ui.word.slide.WordSlideActivity`
- `com.ihuman.ff.watch.ui.word.list.WordListActivity`
- `com.ihuman.ff.watch.ui.grammar.play.video.PlayGrammarActivity`
- `com.ihuman.ff.watch.ui.grammar.list.GrammarListActivity`
- `com.ihuman.ff.watch.ui.qrcode.QrCodeActivity`
- `com.ihuman.ff.watch.ui.login.LoginActivity`
- `com.ihuman.ff.watch.ui.avatar.dialog.ChangeAvatarSureActivity`
- `com.ihuman.ff.watch.ui.avatar.list.ChangeAvatarActivity`
- `com.ihuman.ff.watch.ui.home.HomeActivity`
- `com.ihuman.ff.watch.ui.privacy.PrivacyCenterActivity`
- `com.ihuman.ff.watch.ui.privacy.PrivacyActivity`
- `com.ihuman.ff.watch.ui.launch.LaunchActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.ihuman.ff.watch.audio.AudioPlayerService` actions=MediaSessionService

### receiver（4）
- 导出：3，其中无权限保护：2
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.ihuman.ff.watch.audio.AudioNotificationReceiver` [exported]
- `androidx.media3.session.MediaButtonReceiver` [exported] actions=MEDIA_BUTTON

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.tencent.cos`：1457
- `defpackage`：696
- `com.google.common`：622
- `com.google.android`：450
- `com.ihuman.ff`：393
- `androidx.media3.exoplayer`：364
- `androidx.media3.extractor`：248
- `com.google.zxing`：231
- `com.airbnb.lottie`：210
- `androidx.media3.session`：152
- `androidx.constraintlayout.core`：139
- `androidx.media3.common`：139
- `androidx.collection`：116
- `kotlinx.serialization.internal`：116
- `kotlinx.serialization.json`：107
- `kotlin`：104
- `androidx.lifecycle`：101
- `com.tencent.qcloud`：101
- `kotlin.collections`：98
- `com.ihuman.sdk`：96
- `com.tencent.bugly`：90
- `androidx.core.view`：89
- `kotlin.jvm.internal`：85
- `androidx.appcompat.widget`：79
- `com.google.gson`：79

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener`
- `android.net.http.UploadDataProvider`
- `android.support.v4.media.session.MediaSessionCompat$Token`
- `android.view.Choreographer$VsyncCallback`
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.constraintlayout.core.parser.CLToken`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.app.OnMultiWindowModeChangedProvider`
- `androidx.core.app.OnNewIntentProvider`
- `androidx.core.app.OnPictureInPictureModeChangedProvider`
- `androidx.core.app.OnUserLeaveHintProvider`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.content.OnConfigurationChangedProvider`
- `androidx.core.content.OnTrimMemoryProvider`
- `androidx.core.location.LocationCompat`
- `androidx.core.location.LocationKt`
- `androidx.core.location.LocationListenerCompat`
- `androidx.core.location.LocationManagerCompat`
- `androidx.core.location.LocationRequestCompat`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.provider.FontProvider`
- `androidx.core.splashscreen.SplashScreenViewProvider`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.MenuProvider`
- `androidx.core.view.ScrollFeedbackProviderCompat`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.core.view.insets.SystemBarStateMonitor`
- `androidx.fragment.app.BackStackRecord`
- `androidx.fragment.app.BackStackRecordState`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
- `androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory`
- `androidx.lifecycle.viewmodel.internal.JvmViewModelProviders`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObject`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObjectKt`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObject_jvmKt`
- `androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl`
- `androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl_androidKt`
- `androidx.lifecycle.viewmodel.internal.ViewModelProviders`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.media.VolumeProviderCompat`
- `androidx.media3.common.AdViewProvider`
- `androidx.media3.common.DebugViewProvider`
- `androidx.media3.common.ErrorMessageProvider`
- `androidx.media3.common.GlObjectsProvider`
- `androidx.media3.common.ViewProvider`
- `androidx.media3.common.audio.DefaultGainProvider`
- `androidx.media3.common.audio.SpeedProvider`
- `androidx.media3.common.audio.SynchronizedSonicAudioProcessor`
- `androidx.media3.common.util.SpeedProviderUtil`
- `androidx.media3.container.Mp4LocationData`
- `androidx.media3.database.DatabaseProvider`
- `androidx.media3.database.DefaultDatabaseProvider`

