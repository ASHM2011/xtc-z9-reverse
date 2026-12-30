# CODE_MAP · com.xtc.shakeandshake

- 包名：`com.xtc.shakeandshake`
- 版本：`5.1.21.Develop_AW_Shake_J122_G269937a_Dfdcb86fe` ｜ 应用名：摇一摇
- 源码目录：`apps/com.xtc.shakeandshake/sources`
- java 文件数：3386

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.shakeandshake.module.ShakeActivity`

### activity（10）
- 导出：2，其中无权限保护：2
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.shakeandshake.module.privacy.QRCodeActivity`
- `com.xtc.shakeandshake.module.privacy.AccountPrivacyActivity`
- `com.xtc.shakeandshake.module.present.Present2FriendActivity`
- `com.xtc.shakeandshake.module.otherResult.ResultActivity`
- `com.xtc.shakeandshake.module.base.PermissionListActivity`
- `com.xtc.shakeandshake.module.preview.ImagePreviewActivity`
- `com.xtc.shakeandshake.module.ShakeActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（3）
- 导出：2，其中无权限保护：2
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.shakeandshake.receiver.IMReceiver` actions=data

### provider（1）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `android.support.v4`：440
- `com.bumptech.glide`：290
- `com.xtc.ui`：242
- `com.j256.ormlite`：179
- `android.support.v7`：177
- `rx.internal.operators`：163
- `com.google.protobuf`：151
- `com.xtc.shakeandshake`：114
- `com.airbnb.lottie`：108
- `com.xtc.im`：98
- `com.xtc.utils`：96
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：91
- `rx.internal.util`：68
- `com.google.gson`：63
- `net.lingala.zip4j`：55
- `com.xtc.shareapi`：54
- `android.support.annotation`：51
- `androidx.annotation`：51
- `com.qiniu.android`：44
- `com.xtc.web`：42
- `com.xtc.database`：41
- `com.xtc.dns`：39
- `com.xtc.funlist`：38
- `okhttp3`：36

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
- `com.j256.ormlite.sqlcipher.DatabaseEncrypted`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.qiniu.android.collect.UploadInfoCollector`
- `com.qiniu.android.storage.FormUploader`
- `com.qiniu.android.storage.Recorder`
- `com.qiniu.android.storage.ResumeUploader`
- `com.qiniu.android.storage.UpCancellationSignal`
- `com.qiniu.android.storage.UpToken`
- `com.qiniu.android.storage.UploadManager`
- `com.qiniu.android.storage.UploadOptions`
- `com.qiniu.android.storage.persistent.FileRecorder`
- `com.qiniu.android.utils.AsyncRun`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.mmkv.NativeBuffer`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`

