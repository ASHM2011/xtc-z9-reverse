# CODE_MAP · com.ytchildwatch.cnr.okii

- 包名：`com.ytchildwatch.cnr.okii`
- 版本：`2.0.1.452` ｜ 应用名：云听
- 源码目录：`apps/com.ytchildwatch.cnr.okii/sources`
- java 文件数：4685

## 入口 / 组件
- **LAUNCHER Activity**：`com.ytwatch.cnr.SplashActivity`

### activity（19）
- 导出：1，其中无权限保护：1
- `com.ytwatch.cnr.ReportActivity`
- `com.ytwatch.cnr.SplashActivity` [exported] actions=MAIN,searchable,SEARCH
- `com.ytwatch.cnr.home.MainActivity`
- `com.ytwatch.cnr.contentList.PlayListActivity`
- `com.ytwatch.cnr.contentList.CountryLiveListActivity`
- `com.ytwatch.cnr.contentList.ProvinceLiveListActivity`
- `com.ytwatch.cnr.contentList.ProvinceListActivity`
- `com.ytwatch.cnr.contentList.CollectionAlbumListActivity`
- `com.ytwatch.cnr.contentList.PlateMoreActivity`
- `com.ytwatch.cnr.contentList.NewsChannelContentActivity`
- `com.ytwatch.cnr.contentList.ColumnContentActivity`
- `com.ytwatch.cnr.contentList.AlbumContentActivity`
- `com.ytwatch.cnr.follow.MyFollowActivity`
- `com.ytwatch.cnr.favourite.MyFavouriteActivity`
- `com.ytwatch.cnr.AgreementActivity`
- `com.ytwatch.cnr.login.QRLoginPhoneActivity`
- `com.ytwatch.cnr.AboutActivity`
- `com.ytwatch.cnr.history.PlayHistoryActivity`
- `com.ytwatch.cnr.albumlist.AlbumListActivity`

### service（1）
- 导出：0，其中无权限保护：0
- `com.cnr.yuntplayer.YTPlayerService` actions=MEDIA_PLAYBACK

### receiver（5）
- 导出：1，其中无权限保护：1
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.cnr.channel.NotificationMusicReceiver` [exported]
- `androidx.media.session.MediaButtonReceiver` actions=MEDIA_BUTTON
- `com.ytwatch.cnr.play.NoticePlayBroadcastReceiver` actions=sdk
- `com.ytwatch.cnr.play.NetWorkReceiver`

### provider（2）
- 导出：1，其中无权限保护：1
- `androidx.lifecycle.ProcessLifecycleOwnerInitializer`
- `com.ytwatch.cnr.provider.NTTSearchProvider` [exported]

## 包结构（Top 25）
- `io.reactivex.internal`：473
- `com.google.android`：400
- `kotlinx.coroutines.flow`：321
- `com.bumptech.glide`：316
- `rx.internal.operators`：163
- `com.alibaba.sdk`：141
- `com.ytwatch.cnr`：130
- `kotlinx.coroutines.channels`：127
- `com.efs.sdk`：123
- `com.umeng.commonsdk`：121
- `com.umeng.analytics`：110
- `kotlinx.coroutines`：100
- `rx.internal.util`：68
- `com.google.gson`：63
- `kotlin.collections`：56
- `kotlin.jvm.internal`：54
- `androidx.appcompat.widget`：36
- `g`：36
- `okhttp3`：36
- `androidx.lifecycle`：35
- `kotlin.text`：35
- `kotlin.sequences`：34
- `com.youth.banner`：32
- `kotlin`：32
- `b2`：31

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.loader.content.ModernAsyncTask$Status`
- `com.alibaba.sdk.android.httpdns.HTTPDNSResult`
- `com.alibaba.sdk.android.httpdns.HttpDns`
- `com.alibaba.sdk.android.httpdns.HttpDnsService`
- `com.alibaba.sdk.android.httpdns.HttpDnsSettings`
- `com.alibaba.sdk.android.httpdns.SyncService`
- `com.alibaba.sdk.android.httpdns.log.HttpDnsLog`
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
- `com.cnr.channel.SearchProviderInter`
- `com.efs.sdk.base.processor.action.ILogEncryptAction`
- `com.efs.sdk.base.protocol.record.AbsRecordLog`
- `com.efs.sdk.memoryinfo.UMMemoryMonitor`
- `com.efs.sdk.memoryinfo.UMMemoryMonitorApi`
- `com.google.android.gms.auth.AccountChangeEvent`
- `com.google.android.gms.auth.AccountChangeEventsRequest`
- `com.google.android.gms.auth.AccountChangeEventsResponse`
- `com.google.android.gms.auth.api.credentials.IdToken`
- `com.google.android.gms.auth.api.credentials.IdentityProviders`
- `com.google.android.gms.common.AccountPicker`
- `com.google.android.gms.common.SignInButton`
- `com.google.android.gms.common.api.BatchResultToken`
- `com.google.android.gms.common.internal.AuthAccountRequest`
- `com.google.android.gms.common.internal.IAccountAccessor`
- `com.google.android.gms.common.internal.ICancelToken`
- `com.google.android.gms.common.internal.ResolveAccountRequest`
- `com.google.android.gms.common.internal.ResolveAccountResponse`
- `com.google.android.gms.common.internal.ValidateAccountRequest`
- `com.google.android.gms.security.ProviderInstaller`
- `com.google.android.gms.signin.internal.AuthAccountResult`
- `com.google.android.gms.wearable.internal.GetCloudSyncOptInOutDoneResponse`
- `com.google.android.gms.wearable.internal.GetCloudSyncSettingResponse`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.uc.crashsdk.JNIBridge`
- `com.uc.crashsdk.export.CustomLogInfo`
- `com.umeng.analytics.vshelper.PageNameMonitor`
- `com.umeng.umcrash.UMCustomLogInfoBuilder`
- `com.ytwatch.cnr.history.HistoryRecordDataBean`
- `com.ytwatch.cnr.history.PlayRecordBean`
- `com.ytwatch.cnr.login.ChildModeLoginResult`
- `com.ytwatch.cnr.login.QRLoginPhoneActivity`
- `com.ytwatch.cnr.provider.NTTSearchProvider`
- `com.ytwatch.cnr.user.bean.LoginTokenBean`
- `io.reactivex.internal.operators.flowable.FlowableCreate$BufferAsyncEmitter`
- `io.reactivex.internal.operators.flowable.FlowableCreate$DropAsyncEmitter`
- `io.reactivex.internal.operators.flowable.FlowableCreate$ErrorAsyncEmitter`
- `io.reactivex.internal.operators.flowable.FlowableCreate$LatestAsyncEmitter`

