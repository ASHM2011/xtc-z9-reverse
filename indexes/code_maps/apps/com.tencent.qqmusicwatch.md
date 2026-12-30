# CODE_MAP · com.tencent.qqmusicwatch

- 包名：`com.tencent.qqmusicwatch`
- 版本：`2.1.4` ｜ 应用名：QQ音乐
- 源码目录：`apps/com.tencent.qqmusicwatch/sources`
- java 文件数：12829

## 入口 / 组件
- **LAUNCHER Activity**：`com.tencent.qqmusicwatch.SplashActivity`

### activity（17）
- 导出：2，其中无权限保护：2
- `com.tencent.qqmusic.qplayer.logininfo.LoginHandlerActivity` [exported] actions=VIEW
- `com.tencent.qqmusicwatch.repo.pay.XTCPayActivity`
- `com.tencent.qqmusicwatch.rank.RankRoundActivity`
- `com.tencent.qqmusicwatch.longaudio.LongAudioActivity`
- `com.tencent.qqmusicwatch.songlist.SongListActivity`
- `com.tencent.qqmusicwatch.network.MobileDataWarnToolActivity`
- `com.tencent.qqmusicwatch.setting.PrivacyActivity`
- `com.tencent.qqmusicwatch.setting.QRCodeActivity`
- `com.tencent.qqmusicwatch.health.HealthDialogActivity`
- `com.tencent.qqmusicwatch.privacy.PrivacyQRActivity`
- `com.tencent.qqmusicwatch.setting.SettingActivity`
- `com.tencent.qqmusicwatch.search.SearchActivity`
- `com.tencent.qqmusicwatch.homepage.VolumeActivity`
- `com.tencent.qqmusicwatch.pay.PayActivity`
- `com.tencent.qqmusicwatch.login.LoginActivity`
- `com.tencent.qqmusicwatch.SplashActivity` [exported] actions=MAIN
- `com.tencent.qqmusicwatch.homepage.MainActivity`

### service（4）
- 导出：1，其中无权限保护：0
- `com.sony.immersive_audio.sal.SiaServerAccess`
- `androidx.room.MultiInstanceInvalidationService`
- `com.tencent.qqmusic.openapisdk.playerui.view.wallpaper.QQWallPaperService` [exported, perm=BIND_WALLPAPER] actions=WallpaperService
- `com.tencent.qqmusicplayerprocess.service.QQPlayerServiceNew`

### receiver（5）
- 导出：1，其中无权限保护：0
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.tencent.qqmusicsdk.player.listener.MediaButtonReceiver`
- `com.tencent.qqmusicwatch.notification.WatchNotificationMusicReceiver`
- `com.tencent.qqmusicwatch.notification.NotificationMusicReceiver`

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.tencent.qqmusic`：3515
- `com.tencent.qqmusicwatch`：928
- `com.google.common`：640
- `com.tencent.qqmusicsdk`：354
- `com.bumptech.glide`：334
- `com.ola.star`：268
- `com.tme.fireeye`：267
- `androidx.paging`：256
- `kotlinx.coroutines.flow`：253
- `org.checkerframework.checker`：242
- `com.google.zxing`：239
- `com.tencent.qqmusicplayerprocess`：220
- `com.tencent.cos`：176
- `rx.internal.operators`：164
- `kotlinx.coroutines`：140
- `androidx.constraintlayout.core`：138
- `com.tme.cyclone`：132
- `com.tencent.qqmusiccommon`：129
- `androidx.room`：125
- `kotlin.collections`：122
- `androidx.collection`：121
- `androidx.lifecycle`：117
- `com.tencent.qcloud`：104
- `kotlinx.coroutines.channels`：104
- `kotlin`：99

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `TekEngineLib.Engine.TekAndroidEncryptor`
- `TekEngineLib.Engine.TekNativeInterface`
- `TekEngineLib.Record.TekRecordConfig`
- `TekEngineLib.Record.TekTextureRecorder`
- `TekEngineLib.Record.TekUpdateTextureFilter`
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
- `androidx.paging.AsyncPagedListDiffer`
- `androidx.paging.AsyncPagedListDiffer$loadStateListener$1`
- `androidx.paging.AsyncPagedListDiffer$loadStateManager$1`
- `androidx.paging.AsyncPagedListDiffer$pagedListCallback$1`
- `androidx.paging.AsyncPagedListDiffer$removePagedListListener$1`
- `androidx.paging.AsyncPagingDataDiffer`
- `androidx.paging.AsyncPagingDataDiffer$LoadStateListenerHandler$2`
- `androidx.paging.AsyncPagingDataDiffer$LoadStateListenerRunnable$1`
- `androidx.paging.AsyncPagingDataDiffer$internalLoadStateListener$1`
- `androidx.paging.AsyncPagingDataDiffer$loadStateFlow$1$1`
- `androidx.paging.AsyncPagingDataDiffer$presenter$1`
- `androidx.paging.AsyncPagingDataDiffer$presenter$1$presentPagingDataEvent$1`
- `androidx.paging.AsyncPagingDataDiffer$presenter$1$presentPagingDataEvent$2$diffResult$1`
- `androidx.paging.AsyncPagingDataDiffer$special$$inlined$transform$1`
- `androidx.paging.AsyncPagingDataDiffer$submitData$2`
- `androidx.paging.AsyncPagingDataDifferKt`
- `androidx.paging.DiffingChangePayload`
- `androidx.paging.FlattenedPageController$record$1`
- `androidx.paging.PagedList$dispatchStateChangeAsync$1`
- `androidx.paging.RecordingCallback`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstaller`

