# CODE_MAP · com.moji.wear

- 包名：`com.moji.wear`
- 版本：`1.4.6` ｜ 应用名：墨迹天气
- 源码目录：`apps/com.moji.wear/sources`
- java 文件数：3292

## 入口 / 组件
- **LAUNCHER Activity**：`com.moji.wear.activity.WelcomeActivity`

### activity（11）
- 导出：2，其中无权限保护：2
- `com.google.android.gms.common.api.GoogleApiActivity`
- `com.tencent.bugly.beta.ui.BetaActivity`
- `android.support.wearable.complications.ComplicationHelperActivity`
- `com.moji.wear.activity.AqiActivity`
- `com.moji.wear.activity.AgreementNativeActivity`
- `com.moji.wear.activity.PrivacyNativeActivity`
- `com.moji.wear.activity.PrivacyQrActivity`
- `com.moji.wear.activity.WeatherAlertActivity`
- `com.moji.wear.activity.AreaManagementActivity`
- `com.moji.wear.activity.WeatherMainActivity` [exported] actions=MAIN,VIEW
- `com.moji.wear.activity.WelcomeActivity` [exported] actions=MAIN

### service（2）
- 导出：0，其中无权限保护：0
- `com.amap.api.location.APSService`
- `com.moji.weatherprovider.Service.WeatherUpdateService`

### receiver（1）
- 导出：0，其中无权限保护：0
- `com.moji.wear.receiver.PackageDataClearedReceiver` actions=PACKAGE_DATA_CLEARED

### provider（3）
- 导出：0，其中无权限保护：0
- `com.moji.location.provider.HistoryLocationProvider`
- `com.moji.weatherprovider.provider.WeatherDataProvider`
- `com.moji.areamanagement.provider.AreaProvider`

## 包结构（Top 25）
- `com.google.android`：729
- `com.amap.api`：265
- `com.loc`：189
- `com.efs.sdk`：145
- `com.umeng.commonsdk`：121
- `com.umeng.analytics`：110
- `com.moji.wear`：77
- `com.google.gson`：74
- `androidx.appcompat.widget`：71
- `androidx.constraintlayout.core`：71
- `android.support.wearable`：67
- `com.moji.tool`：66
- `kotlin.collections`：65
- `com.moji.http`：60
- `kotlin.jvm.internal`：56
- `com.commonsware.cwac`：46
- `com.moji.requestcore`：46
- `com.moji.location`：43
- `kotlin.sequences`：43
- `kotlin.text`：41
- `kotlin`：35
- `androidx.core.f`：34
- `com.moji.weatherprovider`：34
- `okhttp3`：32
- `androidx.lifecycle`：31

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.support.wearable.complications.ComplicationProviderInfo`
- `androidx.constraintlayout.core.parser.CLToken$Type`
- `androidx.loader.content.ModernAsyncTask$Status`
- `com.amap.api.location.AMapLocation`
- `com.amap.api.location.AMapLocationClient`
- `com.amap.api.location.AMapLocationClientOption`
- `com.amap.api.location.AMapLocationListener`
- `com.amap.api.location.AMapLocationQualityReport`
- `com.amap.api.location.UmidtokenInfo`
- `com.amap.api.services.nearby.UploadInfo`
- `com.amap.api.services.nearby.UploadInfoCallback`
- `com.commonsware.cwac.netsecurity.config.NetworkSecurityConfig`
- `com.commonsware.cwac.netsecurity.config.NetworkSecurityTrustManager`
- `com.commonsware.cwac.netsecurity.config.RootTrustManager`
- `com.efs.sdk.base.processor.action.ILogEncryptAction`
- `com.efs.sdk.base.protocol.record.AbsRecordLog`
- `com.efs.sdk.memoryinfo.UMMemoryMonitor`
- `com.efs.sdk.memoryinfo.UMMemoryMonitorApi`
- `com.google.android.gms.auth.api.signin.GoogleSignInAccount`
- `com.google.android.gms.auth.api.signin.GoogleSignInOptions`
- `com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable`
- `com.google.android.gms.common.internal.RootTelemetryConfiguration`
- `com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse`
- `com.google.android.gms.common.moduleinstall.ModuleInstallResponse`
- `com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate`
- `com.google.android.gms.location.CurrentLocationRequest`
- `com.google.android.gms.location.LastLocationRequest`
- `com.google.android.gms.location.LocationAvailability`
- `com.google.android.gms.location.LocationRequest`
- `com.google.android.gms.location.LocationResult`
- `com.google.android.gms.location.LocationSettingsRequest`
- `com.google.android.gms.location.LocationSettingsResult`
- `com.google.android.gms.location.LocationSettingsStates`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.moji.areamanagement.provider.AreaProvider`
- `com.moji.http.EncryptInfo`
- `com.moji.http.lbs.ServerLocationResp`
- `com.moji.http.updateapp.UpdateBaseInfo`
- `com.moji.http.updateapp.UpdateInfoResp`
- `com.moji.http.upload.UploadBase`
- `com.moji.http.upload.UploadXlogResp`
- `com.moji.http.upt.bean.UpdateBaseResp`
- `com.moji.http.upt.bean.UpdateInfoResp`
- `com.moji.httpdns.model.HttpDnsPack`
- `com.moji.location.MJLocationSource`
- `com.moji.location.entity.MJLocation`
- `com.moji.location.options.MJLocationOptions`
- `com.moji.location.provider.HistoryLocationProvider`
- `com.moji.location.provider.LocationPreference`
- `com.moji.requestcore.entity.EncryptInfo`
- `com.moji.tool.preferences.AccountPrefer$KeyConstant`
- `com.moji.tool.thread.task.MJAsyncTask$Status`
- `com.moji.wear.activity.AgreementNativeActivity`
- `com.moji.wear.activity.PrivacyNativeActivity`
- `com.moji.wear.fragment.LocationStatus`
- `com.moji.weatherprovider.Service.WeatherUpdateService`
- `com.moji.weatherprovider.provider.WeatherDataProvider`
- `com.moji.weatherprovider.shorttime.ReportTokenPrefer`

