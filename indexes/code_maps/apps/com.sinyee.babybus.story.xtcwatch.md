# CODE_MAP · com.sinyee.babybus.story.xtcwatch

- 包名：`com.sinyee.babybus.story.xtcwatch`
- 版本：`2.0.1` ｜ 应用名：宝宝巴士故事
- 源码目录：`apps/com.sinyee.babybus.story.xtcwatch/sources`
- java 文件数：5592

## 入口 / 组件
- **LAUNCHER Activity**：`com.sinyee.babybus.story.ui.splash.SplashActivity`

### activity（26）
- 导出：3，其中无权限保护：3
- `com.sinyee.babybus.story.lite.webprotocol.CommonProtocolActivity`
- `com.sinyee.android.story.account.ui.login.LoginActivity`
- `com.sinyee.android.story.account.ui.parent.ParentWarnActivity`
- `com.sinyee.android.story.account.ui.vip.VipQRActivity`
- `com.sinyee.android.story.account.ui.LogoutActivity`
- `com.sinyee.babybus.story.ui.setting.ProtocolPolicyActivity`
- `com.sinyee.babybus.story.ui.setting.LocalProtocolActivity`
- `com.sinyee.android.mvp.lowmemory.ResidueMemoryActivity` [exported] actions=ResidueMemoryActivity
- `com.sinyee.babybus.story.ui.playreport.PlayReportActivity`
- `com.sinyee.babybus.story.ui.developer.DeveloperActivity`
- `com.sinyee.babybus.story.ui.category.CategoryDetailActivity`
- `com.sinyee.babybus.story.ui.category.CategoryActivity`
- `com.sinyee.babybus.story.ui.network.NetworkTipsActivity`
- `com.sinyee.babybus.story.ui.qr.QRActivity`
- `com.sinyee.babybus.story.ui.eventbanner.EventBannerActivity`
- `com.sinyee.babybus.story.ui.customer.CustomerActivity`
- `com.sinyee.babybus.story.ui.setting.SettingActivity`
- `com.sinyee.babybus.story.ui.volume.VolumeControlActivity`
- `com.sinyee.babybus.story.ui.playlist.PlayListActivity`
- `com.sinyee.babybus.story.ui.play.AudioPlayActivity` [exported]
- `com.sinyee.babybus.story.ui.collect.CollectActivity`
- `com.sinyee.babybus.story.ui.recent.RecentPlayActivity`
- `com.sinyee.babybus.story.ui.albumlist.CollectAlbumListActivity`
- `com.sinyee.babybus.story.ui.main.MainActivity`
- `com.sinyee.babybus.story.ui.splash.SplashPrivacyActivity`
- `com.sinyee.babybus.story.ui.splash.SplashActivity` [exported] actions=MAIN,VIEW

### service（1）
- 导出：0，其中无权限保护：0
- `com.sinyee.babybus.story.xtcwatch.audioplayer.core.player.PlayerService`

### receiver（3）
- 导出：0，其中无权限保护：0
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.sinyee.android.account.personalcenter.CheckOnlyDeviceReceiver`
- `com.sinyee.babybus.story.setup.AlarmReceiver` actions=After45MinToTips,After30SecToKill

### provider（3）
- 导出：0，其中无权限保护：0
- `com.babybus.aiolos.data.AiolosContentProvider`
- `androidx.startup.InitializationProvider`
- `com.sinyee.babybus.story.lite.webprotocol.ProductPrivacyFileProvider`

## 包结构（Top 25）
- `com.sinyee.android`：758
- `com.sinyee.babybus`：373
- `com.google.android`：291
- `io.reactivex.internal`：214
- `androidx.datastore.preferences`：173
- `com.efs.sdk`：154
- `com.bumptech.glide`：150
- `com.umeng.analytics`：150
- `com.umeng.commonsdk`：131
- `com.babybus.aiolos`：123
- `androidx.constraintlayout.core`：116
- `com.xtc.shareapi`：103
- `androidx.lifecycle`：102
- `kotlinx.coroutines`：97
- `androidx.appcompat.widget`：79
- `androidx.core.view`：72
- `com.google.gson`：69
- `androidx.annotation`：66
- `androidx.transition`：62
- `androidx.core.graphics`：49
- `androidx.core.content`：43
- `androidx.emoji2.text`：41
- `androidx.core.app`：40
- `androidx.fragment.app`：39
- `kotlin.collections`：39

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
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
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.SavedStateHandlesProvider$viewModel$2`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.media.VolumeProviderCompat`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `androidx.startup.InitializationProvider`
- `com.babybus.aiolos.data.AiolosContentProvider`
- `com.babybus.aiolos.pojo.AccountBean`
- `com.babybus.aiolos.pojo.PushTokenBean`
- `com.babybus.aiolos.pojo.UploadBean`
- `com.efs.sdk.base.processor.action.ILogEncryptAction`
- `com.efs.sdk.base.protocol.record.AbsRecordLog`
- `com.efs.sdk.memoryinfo.UMMemoryMonitor`
- `com.efs.sdk.memoryinfo.UMMemoryMonitorApi`
- `com.google.android.material.elevation.ElevationOverlayProvider`
- `com.google.android.material.progressindicator.AnimatorDurationScaleProvider`
- `com.google.android.material.shape.ShapeAppearancePathProvider`
- `com.google.android.material.textfield.PasswordToggleEndIconDelegate`
- `com.google.android.material.transition.FadeProvider`
- `com.google.android.material.transition.FadeThroughProvider`
- `com.google.android.material.transition.ScaleProvider`
- `com.google.android.material.transition.SlideDistanceProvider`
- `com.google.android.material.transition.VisibilityAnimatorProvider`

