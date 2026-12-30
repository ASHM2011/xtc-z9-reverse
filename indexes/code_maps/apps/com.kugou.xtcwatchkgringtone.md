# CODE_MAP · com.kugou.xtcwatchkgringtone

- 包名：`com.kugou.xtcwatchkgringtone`
- 版本：`1.4.5` ｜ 应用名：酷狗铃声
- 源码目录：`apps/com.kugou.xtcwatchkgringtone/sources`
- java 文件数：2909

## 入口 / 组件
- **LAUNCHER Activity**：`com.kugou.xtcwatchkgringtone.activity.WelcomeActivity`

### activity（16）
- 导出：1，其中无权限保护：1
- `com.kugou.xtcwatchkgringtone.activity.SongReportActivity`
- `com.kugou.common.permission.PermissionActivity`
- `com.kugou.xtcwatchkgringtone.activity.LimitUseActivity`
- `com.kugou.xtcwatchkgringtone.activity.songsheet.SongSheetListActivity`
- `com.kugou.xtcwatchkgringtone.activity.history.HistoryRingListActivity`
- `com.kugou.xtcwatchkgringtone.activity.FeedbackReplyActivity`
- `com.kugou.xtcwatchkgringtone.activity.FeedbackListActivity`
- `com.kugou.xtcwatchkgringtone.activity.AgeEditActivity`
- `com.kugou.xtcwatchkgringtone.activity.FeedbackActivity`
- `com.kugou.xtcwatchkgringtone.activity.SettingDetailActivity`
- `com.kugou.xtcwatchkgringtone.activity.PictureActivity`
- `com.kugou.xtcwatchkgringtone.activity.RingListTabsActivity`
- `com.kugou.xtcwatchkgringtone.activity.MineActivity`
- `com.kugou.xtcwatchkgringtone.activity.WelcomeActivity` [exported] actions=MAIN
- `com.kugou.xtcwatchkgringtone.activity.MainActivity`
- `com.kugou.xtcwatchkgringtone.activity.SearchActivity`

### service（3）
- 导出：0，其中无权限保护：0
- `xiaofei.library.hermeseventbus.HermesEventBus$Service`
- `com.kugou.xtcwatchkgringtone.download.DownloadServiceImpl`
- `com.kugou.xtcwatchkgringtone.playback.PlaybackService`

### receiver（1）
- 导出：1，其中无权限保护：1
- `com.kugou.xtcwatchkgringtone.playback.MediaKeyReceiver` [exported] actions=MEDIA_BUTTON

### provider（2）
- 导出：0，其中无权限保护：0
- `com.kugou.xtcwatchkgringtone.db.RingtoneProviders`
- `com.kugou.datacollect.base.cache.CommonProvider`

## 包结构（Top 25）
- `android.support.v4`：295
- `com.bumptech.glide`：259
- `com.kugou.xtcwatchkgringtone`：212
- `com.kugou.common`：204
- `android.support.v7`：160
- `com.google.protobuf`：140
- `com.kugou.uilib`：133
- `com.kugou.datacollect`：84
- `android.support.transition`：82
- `android.support.design`：67
- `com.google.gson`：63
- `rx.internal.operators`：61
- `kotlin.collections`：60
- `kotlin.jvm.internal`：55
- `xiaofei.library.hermes`：46
- `com.kugou.apmlib`：43
- `kotlin.sequences`：43
- `kotlin.text`：42
- `org.chromium.net`：41
- `android.support.constraint`：37
- `kotlin`：35
- `okhttp3`：34
- `android.support.graphics`：31
- `org.libpag`：28
- `rx.internal.util`：28

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.support.v4.app.BackStackRecord`
- `android.support.v4.content.AsyncTaskLoader`
- `android.support.v4.content.FileProvider`
- `android.support.v4.content.ModernAsyncTask`
- `android.support.v4.media.VolumeProviderCompat`
- `android.support.v4.media.VolumeProviderCompatApi21`
- `android.support.v4.net.DatagramSocketWrapper`
- `android.support.v4.os.AsyncTaskCompat`
- `android.support.v4.os.CancellationSignal`
- `android.support.v4.view.ActionProvider`
- `android.support.v4.view.AsyncLayoutInflater`
- `android.support.v4.view.ViewPropertyAnimatorUpdateListener`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompat`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatJellyBean`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatKitKat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompat`
- `android.support.v7.widget.ShareActionProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.protobuf.TextFormatParseLocation`
- `com.kugou.common.network.ACKTraceRecord`
- `com.kugou.common.network.ackutils.SoftEncrypt`
- `com.kugou.common.network.netgate.AckUpdateStatEntity`
- `com.kugou.common.network.networkutils.SecureSignUtil`
- `com.kugou.common.network.networkutils.json.JsonToken`
- `com.kugou.common.network.protocol.SecretSignKey`
- `com.kugou.common.network.quic.HttpEntityUploadProvider`
- `com.kugou.common.network.retry.IWebViewACKRetryStrategy`
- `com.kugou.common.network.retry.WebViewACKRetryStrategy`
- `com.kugou.common.permission.FileProvider`
- `com.kugou.common.player.kugouplayer.JniGlobal`
- `com.kugou.common.player.kugouplayer.JniGlobalEventListen`
- `com.kugou.datacollect.base.cache.CommonProvider`
- `com.kugou.xtcwatchkgringtone.db.RingtoneProviders`
- `com.meituan.android.walle.SignatureNotFoundException`
- `kotlin.SynchronizedLazyImpl`
- `me.jessyan.autosize.InitProvider`
- `org.chromium.base.UnguessableToken`
- `org.chromium.net.impl.CronetUploadDataStream`
- `org.libpag.SynchronizeHandler`
- `rx.internal.util.ScalarSynchronousObservable`
- `rx.observables.SyncOnSubscribe`

