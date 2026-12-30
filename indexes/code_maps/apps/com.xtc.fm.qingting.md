# CODE_MAP · com.xtc.fm.qingting

- 包名：`com.xtc.fm.qingting`
- 版本：`2.7.23` ｜ 应用名：蜻蜓宝宝
- 源码目录：`apps/com.xtc.fm.qingting/sources`
- java 文件数：5774

## 入口 / 组件
- **LAUNCHER Activity**：`fm.qingting.wear.WearSplashActivity`

### activity（33）
- 导出：1，其中无权限保护：1
- `fm.qingting.wear.pay.XTCPayActivity`
- `fm.qingting.wear.pay.VipStoreActivity`
- `fm.qingting.wear.privacy.PrivacyProtocolActivity`
- `fm.qingting.wear.privacy.PrivacyQrcodeActivity`
- `fm.qingting.wear.privacy.PrivacyDetailActivity`
- `fm.qingting.wear.user.AboutPrivacyActivity`
- `fm.qingting.wear.user.ServiceActivity`
- `fm.qingting.wear.pay.BuyAlbumActivity`
- `fm.qingting.wear.user.PurchasedActivity`
- `fm.qingting.wear.pet.LeaderBoardActivity`
- `fm.qingting.wear.popup.PopupActivity`
- `fm.qingting.wear.booklist.BookListActivity`
- `fm.qingting.wear.search.SearchActivity`
- `fm.qingting.wear.WearSplashActivity` [exported] actions=MAIN
- `fm.qingting.wear.play.PlayActivity`
- `fm.qingting.wear.user.LoginActivity`
- `fm.qingting.wear.pay.OpenVipActivity`
- `fm.qingting.wear.pay.RightsDetailActivity`
- `fm.qingting.wear.user.UserOptionActivity`
- `fm.qingting.wear.user.LogoutActivity`
- `fm.qingting.wear.user.UserActivity`
- `fm.qingting.wear.user.FavorActivity`
- `fm.qingting.wear.user.HistoryActivity`
- `fm.qingting.wear.play.PlayListActivity`
- `fm.qingting.wear.setting.NetworkConfirmActivity`
- `fm.qingting.wear.kidprotect.OvertimeProtectorActivity`
- `fm.qingting.wear.setting.NetworkAlertActivity`
- `fm.qingting.wear.main.HomeActivity`
- `fm.qingting.wear.pet.SignInActivity`
- `fm.qingting.wear.pet.PetActivity`
- `fm.qingting.wear.pet.IntroPointActivity`
- `fm.qingting.wear.pet.IntroLevelActivity`
- `fm.qingting.wear.pet.VipAlertActivity`

### service（2）
- 导出：1，其中无权限保护：1
- `androidx.room.MultiInstanceInvalidationService`
- `fm.qingting.wear.player.PlayService` [exported] actions=PLAY_SERVICE

### receiver（3）
- 导出：3，其中无权限保护：3
- `fm.qingting.wear.hw.HWKillerReceiver` [exported] actions=KillHWChannelProcess
- `fm.qingting.wear.player.TestReceiver` [exported] actions=ACTION_PLAY
- `fm.qingting.wear.player.BluetoothReceiver` [exported] actions=STATE_CHANGED,CONNECTION_STATE_CHANGED,ACL_CONNECTED

### provider（3）
- 导出：0，其中无权限保护：0
- `me.jessyan.autosize.InitProvider`
- `androidx.lifecycle.ProcessLifecycleOwnerInitializer`
- `fm.qingting.log.LogProvider`

## 包结构（Top 25）
- `com.google.android`：647
- `io.reactivex.internal`：640
- `fm.qingting.wear`：398
- `com.bumptech.glide`：312
- `kotlinx.coroutines.flow`：224
- `com.airbnb.lottie`：175
- `kotlinx.coroutines.channels`：162
- `kotlinx.coroutines`：152
- `kotlin.collections`：121
- `qingting.fm.wear`：105
- `kotlin`：94
- `kotlin.jvm.internal`：81
- `kotlin.sequences`：81
- `io.reactivex.rxkotlin`：72
- `androidx.appcompat.widget`：71
- `com.google.gson`：69
- `androidx.lifecycle`：61
- `androidx.core.view`：59
- `androidx.transition`：59
- `androidx.room`：57
- `kotlin.text`：56
- `fm.qingting.architect`：54
- `androidx.annotation`：53
- `androidx.constraintlayout.solver`：52
- `com.scwang.smartrefresh`：52

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.location.LocationKt`
- `androidx.core.location.LocationManagerCompat`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderKt`
- `androidx.lifecycle.ViewModelProviders`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.media.VolumeProviderCompat`
- `androidx.media.VolumeProviderCompatApi21`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `androidx.room.EntityDeletionOrUpdateAdapter`
- `androidx.room.Update`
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
- `com.chad.library.adapter.base.diff.BaseQuickAdapterListUpdateCallback`
- `com.chad.library.adapter.base.provider.BaseItemProvider`
- `com.chad.library.adapter.base.util.ItemProviderException`
- `com.chad.library.adapter.base.util.ProviderDelegate`
- `com.google.android.exoplayer2.drm.DecryptionException`
- `com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader`
- `com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader`
- `com.google.android.exoplayer2.extractor.flv.TagPayloadReader`
- `com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader`
- `com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox`
- `com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory`
- `com.google.android.exoplayer2.extractor.ts.SectionPayloadReader`
- `com.google.android.exoplayer2.extractor.ts.TsPayloadReader`
- `com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand`
- `com.google.android.exoplayer2.source.hls.TimestampAdjusterProvider`
- `com.google.android.exoplayer2.upstream.Allocation`
- `com.google.android.exoplayer2.util.ErrorMessageProvider`
- `com.google.android.exoplayer2.video.spherical.CameraMotionListener`
- `com.google.android.exoplayer2.video.spherical.CameraMotionRenderer`

