# CODE_MAP · com.xtc.freematch

- 包名：`com.xtc.freematch`
- 版本：`1.7.50.Develop_AW_FreeMatch_J53_Gd5c1159` ｜ 应用名：随心配
- 源码目录：`apps/com.xtc.freematch/sources`
- java 文件数：4736

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.business.home.module.main.view.HomeActivity`

### activity（17）
- 导出：7，其中无权限保护：7
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.business.home.module.compliance.view.ComplianceActivity` [exported]
- `com.xtc.business.home.module.findscan.view.GetGiftBagActivity` [exported]
- `com.xtc.business.home.module.wishlist.view.WishListActivity` [exported]
- `com.xtc.business.home.module.findscan.view.FindScanActivity`
- `com.xtc.business.home.module.partsshop.view.WebActivity` [exported]
- `com.xtc.business.home.module.exclusivegift.view.ThemePreviewActivity`
- `com.xtc.business.home.module.exclusivegift.view.ThemePhotoPreviewActivity`
- `com.xtc.business.home.module.exclusivegift.view.ExclusiveGiftDetailActivity`
- `com.xtc.business.home.module.exclusivegift.view.ExclusiveGiftMainActivity`
- `com.xtc.business.home.module.coupon.view.WelfareActivity`
- `com.xtc.business.home.module.giftrecord.view.GiftRecordActivity`
- `com.xtc.business.home.module.main.view.HomeActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（2）
- 导出：2，其中无权限保护：2
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.business.home.receiver.FreeMatchIMReceiver` [exported] actions=data

### provider（2）
- 导出：2，其中无权限保护：2
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.bumptech.glide`：289
- `com.xtc.ui`：262
- `com.google.zxing`：231
- `android.support.v7`：187
- `com.alibaba.fastjson`：172
- `rx.internal.operators`：163
- `com.j256.ormlite`：159
- `com.google.protobuf`：151
- `com.xtc.web`：135
- `com.airbnb.lottie`：108
- `com.xtc.im`：98
- `kotlin.collections`：98
- `com.xtc.httplib`：93
- `com.xtc.bigdata`：92
- `com.xtc.business`：84
- `kotlin`：80
- `kotlin.jvm.internal`：76
- `com.xtc.utils`：75
- `rx.internal.util`：68
- `com.xtc.ultraframework`：67
- `com.xtc.shareapi`：66
- `com.google.gson`：63
- `com.xtc.compliance`：56
- `androidx.annotation`：53

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.support.v4.animation.AnimatorProvider`
- `android.support.v4.animation.AnimatorUpdateListenerCompat`
- `android.support.v4.animation.GingerbreadAnimatorCompatProvider`
- `android.support.v4.animation.HoneycombMr1AnimatorCompatProvider`
- `android.support.v4.app.BackStackRecord`
- `android.support.v4.content.AsyncTaskLoader`
- `android.support.v4.content.FileProvider`
- `android.support.v4.content.ModernAsyncTask`
- `android.support.v4.media.VolumeProviderCompat`
- `android.support.v4.media.VolumeProviderCompatApi21`
- `android.support.v4.net.DatagramSocketWrapper`
- `android.support.v4.os.AsyncTaskCompat`
- `android.support.v4.os.AsyncTaskCompatHoneycomb`
- `android.support.v4.os.CancellationSignal`
- `android.support.v4.os.CancellationSignalCompatJellybean`
- `android.support.v4.view.ActionProvider`
- `android.support.v4.view.AsyncLayoutInflater`
- `android.support.v4.view.ViewPropertyAnimatorUpdateListener`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompat`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatJellyBean`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatKitKat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatIcs`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatIcsMr1`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatJellyBean`
- `android.support.v7.util.AsyncListUtil`
- `android.support.v7.util.BatchingListUpdateCallback`
- `android.support.v7.util.ListUpdateCallback`
- `android.support.v7.widget.ShareActionProvider`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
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
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.google.zxing.aztec.encoder.BinaryShiftToken`
- `com.google.zxing.aztec.encoder.SimpleToken`
- `com.google.zxing.aztec.encoder.Token`
- `com.google.zxing.client.result.SMSMMSResultParser`
- `com.google.zxing.client.result.SMSParsedResult`
- `com.google.zxing.client.result.SMSTOMMSTOResultParser`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.mmkv.NativeBuffer`
- `com.xtc.anim.alphaplayer.IMonitor`

