# CODE_MAP · com.changba.watch

- 包名：`com.changba.watch`
- 版本：`4.7` ｜ 应用名：唱吧
- 源码目录：`apps/com.changba.watch/sources`
- java 文件数：2779

## 入口 / 组件
- **LAUNCHER Activity**：`com.changba.watch.activity.PrivacyActivity`

### activity（11）
- 导出：6，其中无权限保护：6
- `com.changba.watch.activity.PrivacyActivity` [exported] actions=MAIN
- `com.changba.watch.activity.QrcodePrivacyActivity`
- `com.changba.watch.addiction.ScreenTimeActivity`
- `com.changba.watch.activity.SearchActivity`
- `com.changba.watch.activity.SugActivity` [exported]
- `com.changba.watch.workplay.WorkPlayActivity` [exported]
- `com.changba.watch.activity.BrowserActivity`
- `com.changba.watch.activity.SettingsActivity` [exported]
- `com.changba.watch.activity.HomePageActivity` [exported] actions=VIEW
- `com.changba.watch.publish.view.PublishActivity`
- `com.changba.watch.record.RecordActivity` [exported]

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.google.android`：180
- `com.alibaba.sdk`：148
- `com.tencent.bugly`：88
- `androidx.appcompat.widget`：81
- `kotlinx.coroutines.flow`：71
- `com.xtc.shareapi`：67
- `r6`：67
- `com.google.gson`：57
- `androidx.fragment.app`：55
- `io.reactivex.internal`：55
- `v6`：49
- `com.changba.watch`：48
- `androidx.lifecycle`：42
- `g7`：36
- `androidx.recyclerview.widget`：34
- `kotlin.jvm.internal`：32
- `k7`：29
- `l0`：29
- `com.bumptech.glide`：28
- `c1`：26
- `okhttp3.internal.http2`：26
- `androidx.appcompat.app`：25
- `m1`：25
- `n7`：25
- `p5`：24

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.loader.content.ModernAsyncTask$Status`
- `androidx.startup.InitializationProvider`
- `com.alibaba.sdk.android.oss.common.auth.HmacSHA1Signature`
- `com.alibaba.sdk.android.oss.common.auth.OSSAuthCredentialsProvider`
- `com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider`
- `com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider`
- `com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider`
- `com.alibaba.sdk.android.oss.common.auth.OSSFederationToken`
- `com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider`
- `com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider`
- `com.alibaba.sdk.android.oss.common.utils.HttpdnsMini`
- `com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask`
- `com.alibaba.sdk.android.oss.internal.MultipartUploadTask`
- `com.alibaba.sdk.android.oss.internal.OSSAsyncTask`
- `com.alibaba.sdk.android.oss.internal.ObjectURLPresigner`
- `com.alibaba.sdk.android.oss.internal.ResumableUploadTask`
- `com.alibaba.sdk.android.oss.internal.SequenceUploadTask`
- `com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest`
- `com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult`
- `com.alibaba.sdk.android.oss.model.CompleteMultipartUploadRequest`
- `com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult`
- `com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest`
- `com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest`
- `com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult`
- `com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest`
- `com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult`
- `com.alibaba.sdk.android.oss.model.MultipartUpload`
- `com.alibaba.sdk.android.oss.model.MultipartUploadRequest`
- `com.alibaba.sdk.android.oss.model.ResumableUploadRequest`
- `com.alibaba.sdk.android.oss.model.ResumableUploadResult`
- `com.alibaba.sdk.android.oss.model.UploadPartRequest`
- `com.alibaba.sdk.android.oss.model.UploadPartResult`
- `com.cbaudio.AudioSdkRecordingCallBack`
- `com.cbaudio.cenum.RecordApiType`
- `com.cbaudio.cenum.RecordingCallBackType`
- `com.changba.utils.JNIUtils`
- `com.changba.watch.account.UserLoginResult`
- `com.changba.watch.model.RecordWorkModel`
- `com.changba.watch.model.UploadWorkToken`
- `com.changba.watch.publish.upload.UploadException`
- `com.changba.watch.record.RecordActivity`
- `com.changba.watch.record.views.RecordStateControlButton`
- `com.changba.watch.view.LoginStatusView`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler`
- `com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler`
- `io.reactivex.internal.subscriptions.AsyncSubscription`
- `net.vidageek.mirror.exception.ReflectionProviderException`
- `okhttp3.internal.cache.DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1`
- `okhttp3.internal.connection.RealConnection$newWebSocketStreams$1`
- `okhttp3.internal.http2.Http2Connection$ReaderRunnable$headers$$inlined$synchronized$lambda$1`
- `okhttp3.internal.http2.Http2Connection$writeWindowUpdateLater$$inlined$tryExecute$1`
- `okhttp3.internal.platform.android.AndroidSocketAdapter`
- `okhttp3.internal.platform.android.ConscryptSocketAdapter`
- `okhttp3.internal.platform.android.DeferredSocketAdapter`
- `okhttp3.internal.platform.android.SocketAdapter`
- `okhttp3.internal.platform.android.StandardAndroidSocketAdapter`
- `okhttp3.internal.tls.BasicTrustRootIndex`

