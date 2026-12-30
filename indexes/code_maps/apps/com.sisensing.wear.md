# CODE_MAP · com.sisensing.wear

- 包名：`com.sisensing.wear`
- 版本：`01.04.03.00` ｜ 应用名：硅基动感
- 源码目录：`apps/com.sisensing.wear/sources`
- java 文件数：6299

## 入口 / 组件
- **LAUNCHER Activity**：`com.sisensing.wear.activity.LauncherActivity`

### activity（19）
- 导出：1，其中无权限保护：1
- `com.google.android.gms.common.api.GoogleApiActivity`
- `com.huawei.hms.hmsscankit.ScanKitActivity`
- `com.lxj.xpopup.util.XPermission$PermissionActivity`
- `com.blankj.utilcode.util.UtilsTransActivity`
- `com.blankj.utilcode.util.UtilsTransActivity4MainProcess`
- `com.sisensing.wear.activity.PolicyAndAgreementActivity`
- `com.sisensing.wear.activity.BsRemindActivity`
- `com.sisensing.wear.activity.AuthorizationActivity`
- `com.sisensing.wear.activity.AddFriendActivity`
- `com.sisensing.wear.activity.BloodSugarSharingActivity`
- `com.sisensing.wear.activity.MineQrCodeActivity`
- `com.sisensing.wear.activity.QRCodeImageActivity`
- `com.sisensing.wear.activity.AboutUsActivity`
- `com.sisensing.wear.activity.MyDeviceActivity`
- `com.sisensing.wear.activity.LinkInputActivity`
- `com.sisensing.wear.activity.UpdateActivity`
- `com.sisensing.wear.activity.MainActivity`
- `com.sisensing.wear.activity.LoginActivity`
- `com.sisensing.wear.activity.LauncherActivity` [exported] actions=MAIN

### service（11）
- 导出：2，其中无权限保护：0
- `com.huawei.agconnect.core.ServiceDiscovery`
- `androidx.room.MultiInstanceInvalidationService`
- `androidx.work.impl.foreground.SystemForegroundService`
- `androidx.work.impl.background.systemjob.SystemJobService` [exported, perm=BIND_JOB_SERVICE]
- `androidx.work.impl.background.systemalarm.SystemAlarmService`
- `androidx.work.impl.background.gcm.WorkManagerGcmService` [exported, perm=BIND_NETWORK_TASK_SERVICE] actions=ACTION_TASK_READY
- `com.blankj.utilcode.util.MessengerUtils$ServerService` actions=messenger
- `androidx.work.multiprocess.RemoteWorkManagerService`
- `no.sisense.android.service.ProximityService`
- `com.sisensing.wear.service.AppUpdateService`
- `com.sisensing.wear.ble.LocalBleService`

### receiver（9）
- 导出：2，其中无权限保护：1
- `androidx.work.impl.diagnostics.DiagnosticsReceiver` [exported, perm=DUMP] actions=REQUEST_DIAGNOSTICS
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` actions=UpdateProxies
- `androidx.work.impl.background.systemalarm.RescheduleReceiver` actions=BOOT_COMPLETED,TIME_SET,TIMEZONE_CHANGED
- `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` actions=CONNECTIVITY_CHANGE
- `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` actions=DEVICE_STORAGE_LOW,DEVICE_STORAGE_OK
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` actions=BATTERY_OKAY,BATTERY_LOW
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` actions=ACTION_POWER_CONNECTED,ACTION_POWER_DISCONNECTED
- `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`
- `com.sisensing.wear.BootReceiver` [exported] actions=BOOT_COMPLETED,TIMEZONE_CHANGED,TIME_SET

### provider（7）
- 导出：0，其中无权限保护：0
- `com.huawei.agconnect.core.provider.AGConnectInitializeProvider`
- `com.huawei.hms.mlsdk.common.provider.MLInitializerProvider`
- `me.jessyan.autosize.InitProvider`
- `androidx.startup.InitializationProvider`
- `com.blankj.utilcode.util.UtilsFileProvider`
- `com.heytap.wearable.healthkit.HealthKitProvider`
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `defpackage`：4655
- `com.huawei.hms`：478
- `com.google.android`：241
- `com.sisensing.wear`：87
- `com.google.gson`：69
- `no.sisense.android`：55
- `androidx.appcompat.widget`：38
- `no.chuangan.android`：36
- `androidx.recyclerview.widget`：35
- `com.heytap.wearable`：35
- `android.support.v4`：31
- `com.lxj.xpopup`：31
- `androidx.work.multiprocess`：26
- `me.jessyan.autosize`：24
- `retrofit2.http`：24
- `com.blankj.utilcode`：22
- `androidx.work.impl`：21
- `androidx.fragment.app`：21
- `androidx.wear.widget`：20
- `androidx.lifecycle`：20
- `com.github.mikephil`：19
- `androidx.appcompat.view`：16
- `retrofit2`：16
- `androidx.media`：15
- `com.no.sisense`：15

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.startup.InitializationProvider`
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver`
- `androidx.work.multiprocess.parcelable.ParcelableUpdateRequest`
- `com.algorithm.v1_1_1.NativeAlgorithmLibraryV1_1_1`
- `com.algorithm.v1_1_2.NativeAlgorithmLibraryV1_1_2`
- `com.algorithm.v1_1_2_f.NativeAlgorithmLibraryV1_1_2F`
- `com.algorithm.v1_1_3_b.NativeAlgorithmLibraryV1_1_3B`
- `com.algorithm.v1_1_5_g.NativeAlgorithmLibraryV1_1_5G`
- `com.blankj.utilcode.util.UtilsFileProvider`
- `com.google.android.gms.auth.api.signin.GoogleSignInAccount`
- `com.google.android.gms.auth.api.signin.GoogleSignInOptions`
- `com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable`
- `com.google.android.gms.common.SignInButton`
- `com.google.android.gms.common.internal.AuthAccountRequest`
- `com.google.android.gms.common.internal.ResolveAccountRequest`
- `com.google.android.gms.common.internal.ResolveAccountResponse`
- `com.google.android.gms.common.internal.SignInButtonConfig`
- `com.google.android.gms.common.internal.SignInButtonImpl`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.heytap.wearable.healthkit.HealthKitProvider`
- `com.heytap.wearable.healthkit.api.annotation.HealthKitRecordName`
- `com.heytap.wearable.healthkit.api.record.BloodGlucoseAlertRecord`
- `com.heytap.wearable.healthkit.api.record.BloodGlucoseConfigRecord`
- `com.heytap.wearable.healthkit.api.record.BloodGlucoseDeviceAlertRecord`
- `com.heytap.wearable.healthkit.api.record.BloodGlucoseDeviceStatusRecord`
- `com.heytap.wearable.healthkit.api.record.BloodGlucoseRecord`
- `com.heytap.wearable.healthkit.api.record.DailyActivityRecord`
- `com.heytap.wearable.healthkit.api.record.ExerciseSessionRecord`
- `com.heytap.wearable.healthkit.api.record.Record`
- `com.heytap.wearable.healthkit.api.record.SleepSessionRecord`
- `com.heytap.wearable.healthkit.api.request.ReadRecordsRequest`
- `com.heytap.wearable.healthkit.impl.convert.ProtoToRecordsKt`
- `com.heytap.wearable.healthkit.impl.convert.RecordTypeNameMapKt`
- `com.heytap.wearable.healthkit.impl.convert.RecordsToProtoKt`
- `com.huawei.agconnect.core.provider.AGConnectInitializeProvider`
- `com.huawei.hms.common.util.ExtractNativeUtils`
- `com.huawei.hms.feature.dynamic.IDynamicInstall`
- `com.huawei.hms.framework.common.SecurityBase64Utils`
- `com.huawei.hms.framework.common.check.ProviderCheckUtil`
- `com.huawei.hms.mlsdk.common.AnalyzerMonitor`
- `com.huawei.hms.mlsdk.common.internal.client.event.MonitorEvent`
- `com.huawei.hms.mlsdk.common.internal.client.event.MonitorResult`
- `com.huawei.hms.mlsdk.common.provider.MLInitializerProvider`
- `com.huawei.hms.scankit.ProviderRemoteView`
- `com.huawei.hms.scankit.util.LoadOpencvJNIUtil`
- `com.huawei.hms.scankit.util.OpencvJNI`
- `com.huawei.secure.android.common.webview.SafeWebView`
- `com.sisensing.wear.activity.LoginActivity`
- `com.sisensing.wear.activity.UpdateActivity`
- `com.sisensing.wear.ble.BleDataUploadWorker`
- `com.sisensing.wear.ble.LogUploadWorker`
- `com.sisensing.wear.entity.AppUpdateEntity`
- `com.sisensing.wear.entity.LocationEntity`
- `com.sisensing.wear.entity.LoginBean`
- `com.sisensing.wear.entity.UpdateFollowRequestEntity`
- `com.sisensing.wear.service.AppUpdateService`
- `com.tencent.mmkv.MMKVContentProvider`

