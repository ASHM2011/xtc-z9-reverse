# CODE_MAP · com.tgelec.zsxq

- 包名：`com.tgelec.zsxq`
- 版本：`2.2.2.0` ｜ 应用名：学霸星球
- 源码目录：`apps/com.tgelec.zsxq/sources`
- java 文件数：9661

## 入口 / 组件
- **LAUNCHER Activity**：`com.tgelec.zsxq.ui.activity.SplashActivity`

### activity（27）
- 导出：1，其中无权限保护：1
- `com.blankj.utilcode.util.UtilsTransActivity`
- `com.blankj.utilcode.util.UtilsTransActivity4MainProcess`
- `com.tgelec.zsxq.ui.activity.ReportFeedbackActivity`
- `com.tgelec.zsxq.ui.activity.UserHintActivity`
- `com.tgelec.zsxq.ui.activity.AudioControlMoreActivity`
- `com.tgelec.zsxq.ui.activity.TypeActivity`
- `com.tgelec.zsxq.ui.activity.PrivacyColumnActivity`
- `com.tgelec.zsxq.ui.activity.PowerUpDialog`
- `com.tgelec.zsxq.ui.activity.PrivacyActivity`
- `com.tgelec.zsxq.ui.activity.PrivacyQrActivity`
- `com.tgelec.zsxq.ui.activity.CollectionActivity`
- `com.tgelec.zsxq.ui.activity.SearchActivity`
- `com.tgelec.zsxq.ui.activity.SuggestionActivity`
- `com.tgelec.zsxq.ui.activity.OrderTipsActivity`
- `com.tgelec.zsxq.ui.activity.HistoryActivity`
- `com.tgelec.zsxq.ui.activity.VipActivity`
- `com.tgelec.zsxq.ui.activity.LoginActivity`
- `com.tgelec.zsxq.ui.activity.CollectActivity`
- `com.tgelec.zsxq.ui.activity.MoreActivity`
- `com.tgelec.zsxq.ui.activity.MemberCenterActivity`
- `com.tgelec.zsxq.ui.activity.PlayDetailsActivity`
- `com.tgelec.zsxq.ui.activity.PageActivity`
- `com.tgelec.zsxq.ui.activity.SpecialActivity`
- `com.tgelec.zsxq.ui.activity.AudioActivity`
- `com.tgelec.zsxq.ui.activity.GradeActivity`
- `com.tgelec.zsxq.ui.activity.MainActivity`
- `com.tgelec.zsxq.ui.activity.SplashActivity` [exported] actions=MAIN,RESP

### service（3）
- 导出：0，其中无权限保护：0
- `com.blankj.utilcode.util.MessengerUtils$ServerService` actions=messenger
- `com.yuedao.base.service.AudioPlayerService`
- `com.tgelec.zsxq.service.MusicService`

### receiver（4）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.tgelec.zsxq.receiver.NotificationMusicReceiver`
- `com.tgelec.zsxq.receiver.HintAlarmReceiver` actions=HINT_ALARM

### provider（3）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `com.blankj.utilcode.util.UtilsFileProvider`
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `io.reactivex.rxjava3`：860
- `io.reactivex.internal`：634
- `com.google.common`：597
- `androidx.media3.exoplayer`：427
- `com.google.android`：335
- `com.bumptech.glide`：329
- `com.arialyy.aria`：299
- `com.tgelec.zsxq`：297
- `kotlinx.coroutines.flow`：243
- `org.checkerframework.checker`：242
- `androidx.media3.extractor`：233
- `com.google.zxing`：231
- `com.tencent.smtt`：180
- `org.koin.core`：175
- `com.yuedao.base`：161
- `kotlinx.coroutines`：147
- `androidx.media3.common`：137
- `kotlin.collections`：120
- `androidx.constraintlayout.core`：108
- `org.koin.androidx`：105
- `kotlin`：98
- `kotlinx.coroutines.channels`：98
- `androidx.lifecycle`：95
- `com.blankj.utilcode`：89
- `androidx.core.view`：86

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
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
- `androidx.fragment.app.BackStackRecord`
- `androidx.fragment.app.BackStackRecordState`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.media.VolumeProviderCompat`
- `androidx.media3.common.AdViewProvider`
- `androidx.media3.common.DebugViewProvider`
- `androidx.media3.common.ErrorMessageProvider`
- `androidx.media3.common.GlObjectsProvider`
- `androidx.media3.common.audio.SpeedProvider`
- `androidx.media3.container.Mp4LocationData`
- `androidx.media3.database.DatabaseProvider`
- `androidx.media3.database.DefaultDatabaseProvider`
- `androidx.media3.database.ExoDatabaseProvider`
- `androidx.media3.database.StandaloneDatabaseProvider`
- `androidx.media3.datasource.ByteArrayUploadDataProvider`
- `androidx.media3.exoplayer.audio.DefaultAudioOffloadSupportProvider`
- `androidx.media3.exoplayer.audio.DefaultAudioTrackBufferSizeProvider`
- `androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider`
- `androidx.media3.exoplayer.drm.DrmSessionManagerProvider`
- `androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter`
- `androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer`
- `androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecCallback`
- `androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter`
- `androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecBufferEnqueuer`
- `androidx.media3.exoplayer.source.TimelineWithUpdatedMediaItem`
- `androidx.media3.exoplayer.upstream.Allocation`
- `androidx.media3.exoplayer.video.CompositingVideoSinkProvider`
- `androidx.media3.exoplayer.video.VideoSinkProvider`
- `androidx.media3.exoplayer.video.spherical.CameraMotionListener`
- `androidx.media3.exoplayer.video.spherical.CameraMotionRenderer`
- `androidx.media3.extractor.flv.AudioTagPayloadReader`
- `androidx.media3.extractor.flv.ScriptTagPayloadReader`

