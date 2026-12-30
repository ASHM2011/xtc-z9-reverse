# CODE_MAP · com.xueersi.abczone

- 包名：`com.xueersi.abczone`
- 版本：`1.00.04` ｜ 应用名：英语天天练
- 源码目录：`apps/com.xueersi.abczone/sources`
- java 文件数：5598

## 入口 / 组件
- **LAUNCHER Activity**：`com.xueersi.abczone.xtc.lacunch.LaunchActivity`

### activity（13）
- 导出：9，其中无权限保护：9
- `com.xiaomi.mipush.sdk.NotificationClickedActivity` [exported]
- `com.tal100.pushsdk.vender.oppo.NoDisplayActivity` [exported] actions=OPPO_NOTIFY_CLICKED
- `com.tal100.pushsdk.vender.vivo.NoDisplayActivity` [exported] actions=VIEW
- `com.vivo.push.sdk.LinkProxyClientActivity`
- `com.tal100.pushsdk.vender.emui.NoDisplayActivity` [exported] actions=VIEW
- `com.xueersi.abczone.xtc.about.ComplaintActivity`
- `com.xueersi.abczone.xtc.about.AboutActivity`
- `com.xueersi.abczone.xtc.login.LoginActivity`
- `com.xueersi.abczone.xtc.home.HomeActivity` [exported]
- `com.xueersi.abczone.xtc.lacunch.LaunchActivity` [exported] actions=MAIN
- `com.xueersi.abczone.xtc.login.ChooseTextbookActivity` [exported]
- `com.xueersi.abczone.xtc.login.ChooseGradeActivity` [exported]
- `com.xueersi.abczone.xtc.login.QRCodeProtocolActivity` [exported]

### service（10）
- 导出：4，其中无权限保护：0
- `com.xiaomi.mipush.sdk.MessageHandleService`
- `com.xiaomi.mipush.sdk.PushMessageHandler` [exported, perm=MIPUSH_RECEIVE]
- `com.xiaomi.push.service.XMJobService` [perm=BIND_JOB_SERVICE]
- `com.xiaomi.push.service.XMPushService`
- `com.heytap.mcssdk.AppPushService` [exported, perm=SEND_MCS_MESSAGE] actions=RECEIVE_MCS_MESSAGE
- `com.tal100.pushsdk.vender.oppo.OppoPushSevice` [exported, perm=SEND_MCS_MESSAGE] actions=RECEIVE_MCS_MESSAGE
- `com.vivo.push.sdk.service.CommandClientService` [exported, perm=UPSTAGESERVICE]
- `com.tal100.pushsdk.vender.emui.HuaweiPushService` actions=MESSAGING_EVENT
- `com.tal.speechonline.service.SpeechService`
- `com.tal.speech.service.SpeechService`

### receiver（6）
- 导出：4，其中无权限保护：4
- `com.xiaomi.push.service.receivers.PingReceiver` actions=PING_TIMER
- `com.tal100.pushsdk.vender.talpush.TalPushReceiver` [exported] actions=RECV_REGISTER_ID,RECV_TAL_CUSTOM_MSG,RECV_TAL_NOTIFY_MSG
- `com.tal100.pushsdk.vender.vivo.PushMessageReceiverImpl` actions=RECEIVE
- `com.tal100.pushsdk.vender.miui.MiuiReceiver` [exported] actions=RECEIVE_MESSAGE,MESSAGE_ARRIVED,ERROR
- `com.xueersi.abczone.xtc.push.PushMessageReceiver` [exported] actions=NOTIFY_CLICKED
- `com.xueersi.abczone.xtc.push.TALPushMessageReceiver` [exported] actions=RECV_REGISTER_ID,RECV_TAL_CUSTOM_MSG,RECV_TAL_NOTIFY_MSG

### provider（3）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `net.grandcentrix.tray.provider.TrayContentProvider`
- `com.xueersi.lib.unifylog.UnifyLogProvider`

## 包结构（Top 25）
- `com.xiaomi.push`：410
- `com.xueersi.lib`：380
- `com.bumptech.glide`：319
- `com.google.android`：303
- `kotlinx.coroutines.flow`：236
- `org.apache.log4j`：221
- `com.airbnb.lottie`：190
- `com.vivo.push`：153
- `kotlinx.coroutines`：142
- `androidx.constraintlayout.core`：108
- `com.tal.speech`：100
- `com.xueersi.abczone`：97
- `kotlin`：96
- `kotlin.collections`：95
- `kotlinx.coroutines.channels`：94
- `com.tal.speechonline`：88
- `kotlin.jvm.internal`：84
- `androidx.appcompat.widget`：79
- `androidx.lifecycle`：75
- `com.xiaomi.mipush`：74
- `androidx.core.view`：72
- `com.tal100.pushsdk`：70
- `com.xtc.shareapi`：67
- `com.google.gson`：63
- `androidx.annotation`：62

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
- `androidx.core.location.LocationManagerCompat$$ExternalSyntheticLambda0`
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
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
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
- `androidx.startup.InitializationProvider`
- `com.airbnb.lottie.network.LottieNetworkCacheProvider`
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

