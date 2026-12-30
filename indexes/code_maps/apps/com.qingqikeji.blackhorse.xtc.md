# CODE_MAP · com.qingqikeji.blackhorse.xtc

- 包名：`com.qingqikeji.blackhorse.xtc`
- 版本：`1.1.00.Develop_AW_DiDiBike_J34_Gb864fff_Da3d8cce6` ｜ 应用名：滴滴青桔
- 源码目录：`apps/com.qingqikeji.blackhorse.xtc/sources`
- java 文件数：5655

## 入口 / 组件
- **LAUNCHER Activity**：`com.qingqikeji.blackhorse.xtc.module.main.view.BikeMainActivity`

### activity（13）
- 导出：3，其中无权限保护：3
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.qingqikeji.blackhorse.xtc.module.ride.view.OperateMapActivity`
- `com.qingqikeji.blackhorse.xtc.module.ride.view.RideActivity`
- `com.qingqikeji.blackhorse.xtc.module.personalcenter.view.PersonalCenterActivity`
- `com.qingqikeji.blackhorse.xtc.module.main.view.AboutBikeActivity`
- `com.qingqikeji.blackhorse.xtc.module.main.view.SendApplyActivity`
- `com.qingqikeji.blackhorse.xtc.module.scan.view.ScanCodeActivity`
- `com.qingqikeji.blackhorse.xtc.module.main.view.RuleActivity`
- `com.qingqikeji.blackhorse.xtc.module.main.view.BikeMainActivity` [exported] actions=MAIN

### service（3）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.baidu.location.f`
- `com.qingqikeji.blackhorse.xtc.service.BikeNotificationService`

### receiver（3）
- 导出：3，其中无权限保护：3
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.qingqikeji.blackhorse.xtc.receiver.BikeIMReceiver` [exported] actions=data

### provider（2）
- 导出：2，其中无权限保护：2
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `com.bumptech.glide`：290
- `com.xtc.ui`：244
- `android.support.v4`：234
- `com.google.zxing`：231
- `kotlinx.coroutines.flow`：219
- `android.support.v7`：186
- `com.baidu.mapapi`：178
- `com.baidu.platform`：163
- `rx.internal.operators`：163
- `com.airbnb.lottie`：161
- `com.j256.ormlite`：159
- `com.qingqikeji.blackhorse`：153
- `kotlinx.coroutines`：153
- `com.google.protobuf`：151
- `com.xtc.web`：123
- `kotlin.collections`：123
- `kotlinx.coroutines.channels`：121
- `com.xtc.im`：98
- `kotlin`：95
- `com.xtc.utils`：93
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：92
- `com.xtc.ultraframework`：92
- `com.baidu.mapsdkplatform`：91
- `kotlin.jvm.internal`：81

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.arch.lifecycle.ViewModelProvider`
- `android.support.v4.app.BackStackRecord`
- `android.support.v4.content.AsyncTaskLoader`
- `android.support.v4.content.FileProvider`
- `android.support.v4.content.ModernAsyncTask`
- `android.support.v4.net.DatagramSocketWrapper`
- `android.support.v4.os.CancellationSignal`
- `android.support.v4.view.ActionProvider`
- `android.support.v4.view.AsyncLayoutInflater`
- `android.support.v4.view.ViewPropertyAnimatorUpdateListener`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompat`
- `android.support.v7.recyclerview.extensions.AsyncDifferConfig`
- `android.support.v7.recyclerview.extensions.AsyncListDiffer`
- `android.support.v7.util.AdapterListUpdateCallback`
- `android.support.v7.util.AsyncListUtil`
- `android.support.v7.util.BatchingListUpdateCallback`
- `android.support.v7.util.ListUpdateCallback`
- `android.support.v7.widget.ShareActionProvider`
- `com.baidu.location.BDAbstractLocationListener`
- `com.baidu.location.BDLocation`
- `com.baidu.location.BDLocationListener`
- `com.baidu.location.Jni`
- `com.baidu.location.LocationClient`
- `com.baidu.location.LocationClientOption`
- `com.baidu.mapapi.JNIInitializer`
- `com.baidu.mapapi.http.AsyncHttpClient`
- `com.baidu.mapapi.map.FileTileProvider`
- `com.baidu.mapapi.map.MapStatusUpdate`
- `com.baidu.mapapi.map.MapStatusUpdateFactory`
- `com.baidu.mapapi.map.MyLocationConfiguration`
- `com.baidu.mapapi.map.MyLocationData`
- `com.baidu.mapapi.map.TileProvider`
- `com.baidu.mapapi.map.UrlTileProvider`
- `com.baidu.mapapi.map.offline.MKOLSearchRecord`
- `com.baidu.mapapi.map.offline.MKOLUpdateElement`
- `com.baidu.mapsdkplatform.comapi.NativeLoader`
- `com.baidu.mapsdkplatform.comapi.commonutils.SysUpdateUtil`
- `com.baidu.mapsdkplatform.comapi.favrite.FavSyncPoi`
- `com.baidu.mapsdkplatform.comapi.util.SyncSysInfo`
- `com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable`
- `com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver`
- `com.baidu.mapsdkplatform.comjni.base.location.JNILocation`
- `com.baidu.mapsdkplatform.comjni.tools.JNITools`
- `com.baidu.mapsdkplatform.comjni.util.JNIHandler`
- `com.baidu.mapsdkplatform.comjni.util.JNIMD5`
- `com.baidu.mapsdkplatform.comjni.util.JNISysOSAPI`
- `com.baidu.platform.comapi.map.LocationOverlay`
- `com.baidu.platform.comapi.map.OverlayLocationData`
- `com.baidu.platform.comjni.JNIBaseApi`
- `com.baidu.platform.comjni.NativeComponent`
- `com.baidu.platform.comjni.util.JNIMD5`
- `com.baidu.vi.AudioRecorder`
- `com.bumptech.glide.load.resource.gif.GifBitmapProvider`
- `com.bumptech.glide.manager.ConnectivityMonitor`
- `com.bumptech.glide.manager.ConnectivityMonitorFactory`
- `com.bumptech.glide.manager.DefaultConnectivityMonitor`
- `com.bumptech.glide.manager.DefaultConnectivityMonitorFactory`
- `com.bumptech.glide.manager.NullConnectivityMonitor`
- `com.bumptech.glide.signature.ApplicationVersionSignature`

