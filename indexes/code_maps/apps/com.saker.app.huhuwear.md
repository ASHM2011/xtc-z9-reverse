# CODE_MAP · com.saker.app.huhuwear

- 包名：`com.saker.app.huhuwear`
- 版本：`1.4.3` ｜ 应用名：呼呼收音机
- 源码目录：`apps/com.saker.app.huhuwear/sources`
- java 文件数：5301

## 入口 / 组件
- **LAUNCHER Activity**：`com.saker.app.huhuwear.modules.welcome.WelcomeActivity`

### activity（17）
- 导出：1，其中无权限保护：1
- `com.saker.app.huhuwear.modules.collar.CollarActivity`
- `com.saker.app.huhuwear.modules.rest.RestActivity`
- `com.saker.app.huhuwear.modules.volume.VolumeActivity`
- `com.saker.app.huhuwear.modules.player.PlayerActivity`
- `com.saker.app.huhuwear.modules.activities.ActivitiesActivity`
- `com.saker.app.huhuwear.modules.vip.VipActivity`
- `com.saker.app.huhuwear.modules.viplist.VipListActivity`
- `com.saker.app.huhuwear.modules.login.LoginActivity`
- `com.saker.app.huhuwear.modules.kefu.KefuActivity`
- `com.saker.app.huhuwear.modules.buytips.BuyTipsActivity`
- `com.saker.app.huhuwear.modules.person.PersonActivity`
- `com.saker.app.huhuwear.modules.bought.BoughtActivity`
- `com.saker.app.huhuwear.modules.history.HistoryActivity`
- `com.saker.app.huhuwear.modules.collection.CollectionActivity`
- `com.saker.app.huhuwear.modules.storylist.StoryListActivity`
- `com.saker.app.huhuwear.modules.home.HomeActivity`
- `com.saker.app.huhuwear.modules.welcome.WelcomeActivity` [exported] actions=MAIN,VIEW

### service（5）
- 导出：1，其中无权限保护：0
- `androidx.room.MultiInstanceInvalidationService`
- `com.google.android.exoplayer2.scheduler.PlatformScheduler$PlatformSchedulerService` [exported, perm=BIND_JOB_SERVICE]
- `com.lzx.starrysky.playback.offline.ExoDownloadService` actions=RESTART
- `com.lzx.starrysky.MusicService` actions=MediaBrowserService
- `com.saker.app.huhuwear.services.PhoneStateService`

### receiver（3）
- 导出：2，其中无权限保护：2
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.lzx.starrysky.MusicNotificationReceiverer` [exported]
- `androidx.media.session.MediaButtonReceiver` [exported] actions=MEDIA_BUTTON

### provider（3）
- 导出：0，其中无权限保护：0
- `com.noober.background.BackgroundContentProvider`
- `com.saker.app.common.utils.CustomFileProvider`
- `com.saker.app.common.CommonLibraryContentProvider`

## 包结构（Top 25）
- `com.google.android`：682
- `io.reactivex.internal`：640
- `com.bumptech.glide`：314
- `com.saker.app`：255
- `com.google.zxing`：231
- `kotlinx.coroutines.flow`：224
- `kotlinx.coroutines.channels`：162
- `kotlinx.coroutines`：152
- `org.conscrypt`：120
- `kotlin.collections`：100
- `kotlin`：83
- `com.tencent.mm`：78
- `okhttp3`：77
- `kotlin.jvm.internal`：76
- `androidx.appcompat.widget`：74
- `com.google.gson`：69
- `androidx.transition`：62
- `com.lzx.starrysky`：59
- `androidx.core.view`：58
- `androidx.room`：57
- `androidx.annotation`：53
- `kotlin.sequences`：50
- `okio`：50
- `androidx.core.graphics`：47
- `kotlin.text`：47

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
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
- `androidx.lifecycle.ViewModelProvider`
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
- `com.bumptech.glide.signature.AndroidResourceSignature`
- `com.bumptech.glide.signature.ApplicationVersionSignature`
- `com.bumptech.glide.signature.EmptySignature`
- `com.bumptech.glide.signature.MediaStoreSignature`
- `com.bumptech.glide.util.FixedPreloadSizeProvider`
- `com.bumptech.glide.util.ViewPreloadSizeProvider`
- `com.chad.library.adapter.base.diff.BaseQuickAdapterListUpdateCallback`
- `com.chad.library.adapter.base.provider.BaseItemProvider`
- `com.chad.library.adapter.base.util.ItemProviderException`
- `com.chad.library.adapter.base.util.ProviderDelegate`
- `com.google.android.exoplayer2.database.DatabaseProvider`
- `com.google.android.exoplayer2.database.DefaultDatabaseProvider`
- `com.google.android.exoplayer2.database.ExoDatabaseProvider`
- `com.google.android.exoplayer2.drm.DecryptionException`
- `com.google.android.exoplayer2.drm.DecryptionResource`
- `com.google.android.exoplayer2.ext.mediasession.RepeatModeActionProvider`
- `com.google.android.exoplayer2.extractor.flv.AudioTagPayloadReader`
- `com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader`
- `com.google.android.exoplayer2.extractor.flv.TagPayloadReader`
- `com.google.android.exoplayer2.extractor.flv.VideoTagPayloadReader`
- `com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox`
- `com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory`
- `com.google.android.exoplayer2.extractor.ts.SectionPayloadReader`
- `com.google.android.exoplayer2.extractor.ts.TsPayloadReader`
- `com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand`
- `com.google.android.exoplayer2.upstream.Allocation`
- `com.google.android.exoplayer2.util.ErrorMessageProvider`
- `com.google.android.exoplayer2.video.spherical.CameraMotionListener`
- `com.google.android.exoplayer2.video.spherical.CameraMotionRenderer`

