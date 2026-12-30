# CODE_MAP · com.xtc.xtcime

- 包名：`com.xtc.xtcime`
- 版本：`1.7.5` ｜ 应用名：小天才 Smart Keyboard
- 源码目录：`apps/com.xtc.xtcime/sources`
- java 文件数：2935

## 入口 / 组件
- LAUNCHER Activity：无（系统服务型/无界面，或静态注册被剥离）

### activity（9）
- 导出：0，其中无权限保护：0
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.compliance.privacy.view.CompliancePrivacyActivity` actions=ACTION_PRIVACY_ACTIVITY
- `com.xtc.xtcime.activity.VoiceImprovementActivity`
- `com.xtc.xtcime.activity.RequestPermissionActivity`
- `com.xtc.xtcime.activity.SettingsActivity`
- `com.xtc.xtcime.activity.AiTranslateTargetActivity`
- `com.xtc.xtcime.activity.FaceSuggestSettingActivity`
- `com.xtc.xtcime.activity.AiTranslateSettingActivity`

### service（2）
- 导出：1，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.xtcime.XtcIme` [exported, perm=BIND_INPUT_METHOD] actions=InputMethod

### receiver（2）
- 导出：1，其中无权限保护：1
- `com.xtc.xtcime.receiver.SmsReceiver` [exported] actions=SMS_RECEIVED
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` actions=watchdogs,ACTION_CHANGE_REGION

### provider（2）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `com.airbnb.lottie`：175
- `rx.internal.operators`：163
- `org.conscrypt`：123
- `com.vivo.speechsdk`：115
- `com.google.protobuf`：99
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：92
- `com.xtc.xtcime`：83
- `rx.internal.util`：69
- `com.google.gson`：63
- `j`：54
- `com.bumptech.glide`：51
- `i3`：50
- `v1`：39
- `okhttp3`：36
- `v5`：35
- `e3`：34
- `androidx.fragment.app`：33
- `q5`：33
- `androidx.recyclerview.widget`：30
- `okio`：30
- `a1`：29
- `com.xtc.qiniu`：28
- `com.xtc.system`：27
- `h1`：27

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.media.AudioRecordingMonitor`
- `androidx.core.content.FileProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.vivo.speechsdk.core.internal.audio.data.AudioDataProvider`
- `com.vivo.speechsdk.core.internal.audio.data.AudioPcmFileDataProvider`
- `com.vivo.speechsdk.core.internal.audio.data.AudioRecorderDataProvider`
- `com.vivo.speechsdk.core.internal.audio.data.DefaultAudioProvider`
- `com.vivo.speechsdk.core.internal.audio.data.IAudioProviderListener`
- `com.vivo.speechsdk.core.internal.monitor.ErrorMonitor`
- `com.vivo.speechsdk.core.portinglayer.service.IUpdateHotWordListener`
- `com.vivo.speechsdk.core.vivospeech.net.IWebSocketListener`
- `com.vivo.speechsdk.core.vivospeech.net.OkHttpDns`
- `com.vivo.speechsdk.core.vivospeech.net.WebSocketCall`
- `com.vivo.speechsdk.core.vivospeech.net.WebSocketConnection`
- `com.vivo.speechsdk.core.vivospeech.net.WebSocketConnectionPool`
- `com.vivo.speechsdk.core.vivospeech.net.bean.AbsWsMsgResult`
- `com.xtc.asr.monitor.NetworkMonitor`
- `com.xtc.asr.net.bean.VivoAsrAccountBean`
- `com.xtc.asr.net.bean.XtcAsrJwtTokenBean`
- `com.xtc.asr.net.http.IAsrAccountHttp`
- `com.xtc.audiowrapper.nativeimpl.JniUtils`
- `com.xtc.audiowrapper.nativeimpl.NativeOpus`
- `com.xtc.audiowrapper.nativeimpl.NativeVad`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.compliance.privacy.entity.UpdateConfig`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.httplib.annotation.NoNeedToken`
- `com.xtc.httplib.annotation.ShutdownLocationAllow`
- `com.xtc.httplib.auth.HttpTokenExpireManager`
- `com.xtc.httplib.bean.EncryptData`
- `com.xtc.httplib.confupdate.ConfUpdatesInfoManager`
- `com.xtc.httplib.confupdate.HttpConfUpdate`
- `com.xtc.httplib.constant.HttpTokenState`
- `com.xtc.httplib.constant.RsaEncryptType`
- `com.xtc.httplib.okhttp.ConfUpdateInterceptor`
- `com.xtc.httplib.okhttp.LogInterceptor`
- `com.xtc.httplib.okhttp.MonitorInterceptor`
- `com.xtc.httplib.okhttp.OnHttpSuccessMonitorListener`
- `com.xtc.httplib.okhttp.ShutdownLocationInterceptor`
- `com.xtc.httplib.rxadapter.HttpTokenExpireException`
- `com.xtc.httplib.util.DesEncryptUtil`
- `com.xtc.proto.XtcAsr$EncryptNetDataWrapper`
- `com.xtc.qiniu.QiNiuUploadBehavior`
- `com.xtc.qiniu.TokenManager`
- `com.xtc.qiniu.UploadLimitAgent`
- `com.xtc.qiniu.XtcUploadException`
- `com.xtc.qiniu.XtcUploadManager`
- `com.xtc.qiniu.XtcUploadResponse`
- `com.xtc.qiniu.bean.NetDownloadTokenParam`
- `com.xtc.qiniu.bean.TokenResponse`
- `com.xtc.qiniu.bean.UploadBean`
- `com.xtc.qiniu.inter.CommonOnUpLoadListener`

