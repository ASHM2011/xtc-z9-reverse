# CODE_MAP · com.youdao.leduwatch

- 包名：`com.youdao.leduwatch`
- 版本：`3.3.22` ｜ 应用名：有道乐读
- 源码目录：`apps/com.youdao.leduwatch/sources`
- java 文件数：6786

## 入口 / 组件
- **LAUNCHER Activity**：`com.youdao.leduwatch.splash.SplashActivity`

### activity（22）
- 导出：3，其中无权限保护：3
- `com.youdao.leduwatch.complaint.ComplaintActivity`
- `com.youdao.leduwatch.take_a_rest.TakeARestActivity`
- `com.youdao.leduwatch.app_agreement.AppAgreementViewerActivity`
- `com.youdao.leduwatch.app_agreement.AppAgreementActivity`
- `com.youdao.leduwatch.user_rank_list.UserRankListActivity` [exported]
- `com.youdao.leduwatch.content.search.result.SearchResultActivity`
- `com.youdao.leduwatch.album_rank_list.AlbumRankListActivity`
- `com.youdao.leduwatch.album_group.AlbumGroupActivity`
- `com.youdao.leduwatch.more_ip.MoreIPActivity`
- `com.youdao.leduwatch.more_album.MoreAlbumActivity`
- `com.youdao.leduwatch.gold_pocket.GoldPocketActivity`
- `com.youdao.leduwatch.recent_read.RecentReadActivity`
- `com.youdao.leduwatch.content.search.home.SearchActivity`
- `com.youdao.leduwatch.debug.DebugActivity`
- `com.youdao.leduwatch.playlist.PlaylistActivity` [exported]
- `com.youdao.leduwatch.player.MusicPlayerActivity`
- `com.youdao.leduwatch.login.LoginActivity`
- `com.youdao.leduwatch.main.MainActivity`
- `com.youdao.leduwatch.vip_recharge.VIPRechargeActivity`
- `com.youdao.leduwatch.friend_user_page.FriendUserPageActivity`
- `com.youdao.leduwatch.player.volumeAdjust.VolumeAdjustActivity`
- `com.youdao.leduwatch.splash.SplashActivity` [exported] actions=MAIN

### service（2）
- 导出：0，其中无权限保护：0
- `androidx.room.MultiInstanceInvalidationService`
- `com.youdao.leduwatch.player.MusicService`

### receiver（3）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.youdao.leduwatch.app.core.notification.MusicNotificationReceiver` actions=action_notification_start_app,action_notification_play_pause,action_notification_previous

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.google.android`：552
- `com.youdao.leduwatch`：498
- `com.facebook.stetho`：221
- `androidx.paging`：203
- `kotlin.reflect.jvm`：153
- `androidx.constraintlayout.core`：149
- `androidx.room`：128
- `androidx.collection`：116
- `androidx.lifecycle`：103
- `androidx.core.view`：101
- `com.airbnb.epoxy`：97
- `m0`：83
- `androidx.appcompat.widget`：82
- `fa`：74
- `v7`：74
- `androidx.annotation`：68
- `com.xtc.shareapi`：67
- `kotlinx.coroutines.flow`：63
- `b8`：57
- `androidx.transition`：56
- `com.airbnb.lottie`：55
- `androidx.fragment.app`：53
- `r1`：53
- `r2`：53
- `androidx.core.graphics`：51

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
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
- `androidx.lifecycle.viewmodel.ViewModelProviderImpl`
- `androidx.lifecycle.viewmodel.ViewModelProviderImpl_androidKt`
- `androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory`
- `androidx.lifecycle.viewmodel.internal.JvmViewModelProviders`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObject`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObjectKt`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObject_jvmKt`
- `androidx.lifecycle.viewmodel.internal.ViewModelProviders`
- `androidx.lifecycle.viewmodel.internal.ViewModelProviders_jvmKt`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.paging.AsyncPagedListDiffer`
- `androidx.paging.AsyncPagedListDiffer$loadStateListener$1`
- `androidx.paging.AsyncPagingDataDiffer`
- `androidx.paging.AsyncPagingDataDiffer$LoadStateListenerRunnable$1`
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

