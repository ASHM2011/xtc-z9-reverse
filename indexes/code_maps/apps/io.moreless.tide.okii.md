# CODE_MAP · io.moreless.tide.okii

- 包名：`io.moreless.tide.okii`
- 版本：`1.2.5` ｜ 应用名：潮汐
- 源码目录：`apps/io.moreless.tide.okii/sources`
- java 文件数：10670

## 入口 / 组件
- **LAUNCHER Activity**：`io.moreless.tide.okii.ui.LauncherActivity`

### activity（26）
- 导出：1，其中无权限保护：1
- `com.journeyapps.barcodescanner.CaptureActivity`
- `com.google.android.gms.common.api.GoogleApiActivity`
- `io.moreless.tide.okii.ui.AboutActivity`
- `io.moreless.tide.okii.ui.FontTestActivity`
- `io.moreless.tide.okii.ui.ComplaintActivity`
- `io.moreless.tide.okii.ui.EditProfileActivity`
- `io.moreless.tide.okii.ui.UserInfoActivity`
- `io.moreless.tide.okii.ui.FavoriteActivity`
- `io.moreless.tide.okii.ui.RecentlyPlayedActivity`
- `io.moreless.tide.okii.ui.PayListActivity`
- `io.moreless.tide.okii.ui.QRCodeActivity`
- `io.moreless.tide.okii.ui.MeditationContentDetailsActivity`
- `io.moreless.tide.okii.ui.MeditationContentListDetailsActivity`
- `io.moreless.tide.okii.ui.SoundScenesListDetailsActivity`
- `io.moreless.tide.okii.ui.SleepStoriesListDetailsActivity`
- `io.moreless.tide.okii.ui.CrashActivity`
- `io.moreless.tide.okii.ui.SoundScenesPlayerActivity`
- `io.moreless.tide.okii.ui.PlayerActivity`
- `io.moreless.tide.okii.ui.XtcAuthActivity`
- `io.moreless.tide.okii.ui.TideQRCodeLoginActivity`
- `io.moreless.tide.okii.ui.WechatQRCodeLoginActivity`
- `io.moreless.tide.okii.ui.PhoneLoginActivity`
- `io.moreless.tide.okii.ui.LoginActivity`
- `io.moreless.tide.okii.ui.PrivacyAgreementActivity`
- `io.moreless.tide.okii.MainActivity`
- `io.moreless.tide.okii.ui.LauncherActivity` [exported] actions=MAIN

### service（2）
- 导出：0，其中无权限保护：0
- `androidx.room.MultiInstanceInvalidationService`
- `io.moreless.tide.okii.service.MusicPlayService`

### receiver（3）
- 导出：2，其中无权限保护：1
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `io.moreless.tide.okii.util.player.NotificationMusicReceiver` [exported]

### provider（2）
- 导出：0，其中无权限保护：0
- `me.jessyan.autosize.InitProvider`
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.google.android`：1501
- `kotlin.reflect.jvm`：986
- `io.moreless.tide`：657
- `com.google.common`：606
- `androidx.media3.exoplayer`：460
- `com.bumptech.glide`：329
- `androidx.media3.extractor`：255
- `kotlinx.coroutines.flow`：254
- `com.google.zxing`：252
- `com.alibaba.fastjson`：193
- `androidx.datastore.preferences`：171
- `org.joda.time`：165
- `com.qiniu.android`：151
- `com.umeng.analytics`：149
- `androidx.media3.common`：148
- `kotlinx.coroutines`：140
- `com.umeng.commonsdk`：123
- `org.conscrypt`：123
- `kotlin.collections`：117
- `androidx.room`：113
- `androidx.constraintlayout.core`：108
- `com.tencent.mm`：107
- `kotlinx.coroutines.channels`：103
- `kotlin`：99
- `com.tencent.bugly`：89

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.net.http.UploadDataProvider`
- `android.view.Choreographer$VsyncCallback`
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.constraintlayout.core.parser.CLToken`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.app.OnMultiWindowModeChangedProvider`
- `androidx.core.app.OnNewIntentProvider`
- `androidx.core.app.OnPictureInPictureModeChangedProvider`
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
- `androidx.core.view.ActionProvider`
- `androidx.core.view.MenuProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.datastore.core.SingleProcessDataStore$handleUpdate$1`
- `androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1$updateData$1`
- `androidx.datastore.preferences.core.PreferenceDataStore$updateData$2`
- `androidx.fragment.app.BackStackRecord`
- `androidx.fragment.app.BackStackRecordState`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
- `androidx.lifecycle.ViewModelProviders`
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
- `androidx.media3.database.ExoDatabaseProvider`
- `androidx.media3.database.StandaloneDatabaseProvider`
- `androidx.media3.datasource.ByteArrayUploadDataProvider`
- `androidx.media3.exoplayer.PlaybackLooperProvider`
- `androidx.media3.exoplayer.audio.AudioOutputProvider`
- `androidx.media3.exoplayer.audio.AudioTrackAudioOutputProvider`
- `androidx.media3.exoplayer.audio.DefaultAudioOffloadSupportProvider`
- `androidx.media3.exoplayer.audio.DefaultAudioTrackBufferSizeProvider`
- `androidx.media3.exoplayer.audio.DefaultAudioTrackProvider`
- `androidx.media3.exoplayer.audio.ForwardingAudioOutputProvider`

