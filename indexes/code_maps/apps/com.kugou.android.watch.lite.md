# CODE_MAP · com.kugou.android.watch.lite

- 包名：`com.kugou.android.watch.lite`
- 版本：`2.5.21` ｜ 应用名：酷狗概念版
- 源码目录：`apps/com.kugou.android.watch.lite/sources`
- java 文件数：6384

## 入口 / 组件
- **LAUNCHER Activity**：`com.kugou.android.watch.lite.component.SplashActivity`

### activity（19）
- 导出：4，其中无权限保护：4
- `com.kugou.android.watch.lite.about.config.SvFragmentContainerActivity`
- `com.kugou.android.watch.lite.about.TestInputActivity`
- `com.kugou.android.watch.lite.about.DebugActivity`
- `com.kugou.android.watch.lite.common.image.CropImage`
- `com.kugou.common.permission.PermissionActivity`
- `com.kugou.android.watch.lite.qrscan.risk.RiskActivity`
- `com.kugou.android.watch.lite.component.vip.CommonPayActivity`
- `com.kugou.android.watch.lite.component.vip.XTCPayActivity`
- `com.kugou.android.watch.lite.user.info.AvatarSelectActivity`
- `com.kugou.android.watch.lite.user.info.EditUserPicActivity` [exported]
- `com.kugou.android.watch.lite.component.LimitUseActivity`
- `com.kugou.android.watch.lite.user.login.LoginRiskActivity`
- `com.kugou.android.watch.lite.component.family.FamilyControlInfoActivity`
- `com.kugou.android.watch.lite.component.family.FamilyControlCodeActivity`
- `com.kugou.android.watch.lite.component.privacy.PrivacyActivity`
- `com.kugou.android.watch.lite.component.privacy.PrivacyAgreementActivity`
- `com.kugou.android.watch.lite.component.feedback.FeedbackActivity` [exported]
- `com.kugou.android.watch.lite.component.MainActivity` [exported]
- `com.kugou.android.watch.lite.component.SplashActivity` [exported] actions=MAIN,action

### service（6）
- 导出：3，其中无权限保护：3
- `androidx.room.MultiInstanceInvalidationService`
- `com.kwai.koom.javaoom.monitor.analysis.HeapAnalysisService`
- `com.kugou.android.watch.lite.service.JXWWidgetMediaService` [exported]
- `com.kugou.android.watch.lite.service.JXWVoiceMediaService` [exported]
- `com.kugou.android.watch.lite.service.MediaService` [exported]
- `com.kugou.android.watch.lite.base.ipc.peripheral.connect.ForeService`

### receiver（2）
- 导出：1，其中无权限保护：1
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.kugou.android.watch.lite.base.player.headset.MediaButtonIntentReceiver` [exported] actions=MEDIA_BUTTON

### provider（7）
- 导出：2，其中无权限保护：2
- `com.tme.fireeye.memory.lifecycle.MemoryLifecycleProvider`
- `androidx.core.content.FileProvider`
- `com.kugou.android.watch.lite.provider.XtcDesktopDataProvider` [exported]
- `com.kugou.android.watch.lite.provider.XtcDesktopCardWidgetProvider` [exported]
- `com.kugou.common.permission.FileProvider`
- `com.kugou.datacollect.base.cache.WatchDataCollectProvider`
- `com.kugou.android.watch.lite.base.ipc.peripheral.connect.ForeProvider`

## 包结构（Top 25）
- `c.b.a`：833
- `com.kugou.common`：542
- `org.apache.http`：370
- `com.kugou.android`：340
- `com.bumptech.glide`：321
- `com.google.android`：291
- `c.g.a`：288
- `com.kugou.framework`：209
- `com.kugou.uilib`：169
- `rx.internal.operators`：161
- `com.google.protobuf`：140
- `com.xtc.shareapi`：100
- `e.a`：89
- `com.tencent.tmachine`：87
- `c.b.d`：82
- `androidx.appcompat.widget`：75
- `com.google.gson`：71
- `rx.internal.util`：68
- `androidx.core.view`：66
- `androidx.transition`：62
- `androidx.annotation`：60
- `androidx.room`：57
- `androidx.constraintlayout.solver`：52
- `c.b.g`：50
- `androidx.core.graphics`：47

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.location.LocationKt`
- `androidx.core.location.LocationManagerCompat`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.provider.FontProvider`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.media.VolumeProviderCompat`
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
- `com.google.android.material.elevation.ElevationOverlayProvider`
- `com.google.android.material.progressindicator.AnimatorDurationScaleProvider`
- `com.google.android.material.shape.ShapeAppearancePathProvider`
- `com.google.android.material.textfield.PasswordToggleEndIconDelegate`
- `com.google.android.material.transition.FadeProvider`
- `com.google.android.material.transition.FadeThroughProvider`
- `com.google.android.material.transition.ScaleProvider`
- `com.google.android.material.transition.SlideDistanceProvider`
- `com.google.android.material.transition.VisibilityAnimatorProvider`
- `com.google.android.material.transition.platform.FadeProvider`
- `com.google.android.material.transition.platform.FadeThroughProvider`
- `com.google.android.material.transition.platform.ScaleProvider`
- `com.google.android.material.transition.platform.SlideDistanceProvider`
- `com.google.android.material.transition.platform.VisibilityAnimatorProvider`
- `com.google.gson.callback.ISyncDeserializeCallback`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.protobuf.TextFormatParseLocation`
- `com.google.webp.libwebpJNI`
- `com.kugou.android.watch.lite.base.ipc.peripheral.connect.ForeProvider`
- `com.kugou.android.watch.lite.childlongsong.event.UpdateAlbumListDataEvent`

