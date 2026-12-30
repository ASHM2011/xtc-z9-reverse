# CODE_MAP · com.tencent.taxichild

- 包名：`com.tencent.taxichild`
- 版本：`1.1.2` ｜ 应用名：腾讯地图宝贝出行
- 源码目录：`apps/com.tencent.taxichild/sources`
- java 文件数：4654

## 入口 / 组件
- **LAUNCHER Activity**：`com.tencent.taxichild.MainActivity`

### activity（11）
- 导出：3，其中无权限保护：3
- `com.tencent.taxichild.pages.ShareTarget.ShareTargetActivity` [exported]
- `com.tencent.taxichild.pages.Complaint.ComplaintActivity`
- `com.tencent.taxichild.pages.AgreementQrCode.AgreementQrCodeActivity`
- `com.tencent.taxichild.pages.Settings.SettingsActivity`
- `com.tencent.taxichild.pages.About.AboutActivity`
- `com.tencent.taxichild.pages.OrderList.OrderListActivity`
- `com.tencent.taxichild.pages.Chat.QuickReplyActivity`
- `com.tencent.taxichild.pages.Chat.ChatActivity`
- `com.tencent.taxichild.pages.OrderDetail.OrderDetailActivity`
- `com.tencent.taxichild.pages.CallConfirm.CallConfirmActivity` [exported]
- `com.tencent.taxichild.MainActivity` [exported] actions=MAIN

### receiver（1）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.tencent.mapsdk`：633
- `com.tencent.taxichild`：518
- `com.tencent.gaya`：297
- `n1`：216
- `com.tencent.tencentmap`：167
- `com.tencent.tmsbeacon`：142
- `j`：140
- `com.tencent.map`：104
- `i0`：94
- `androidx.recyclerview.widget`：92
- `androidx.datastore.preferences`：89
- `b5`：75
- `com.google.android`：75
- `com.google.gson`：75
- `androidx.fragment.app`：71
- `com.xtc.shareapi`：67
- `androidx.lifecycle`：60
- `com.tencent.lbssearch`：54
- `com.tencent.tmsqmsp`：52
- `e`：50
- `okhttp3`：42
- `q0`：41
- `w1`：39
- `i1`：36
- `s1`：36

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.tencent.gaya.foundation.api.comps.monitor.RecordData`
- `com.tencent.gaya.foundation.api.comps.monitor.SDKCrashMonitor`
- `com.tencent.gaya.foundation.internal.CompRefer_monitor_beacon`
- `com.tencent.gaya.foundation.internal.CompRefer_monitor_bugly`
- `com.tencent.gaya.foundation.monitor.bugly.BuglyQQMonitor`
- `com.tencent.lbssearch.HttpProvider`
- `com.tencent.map.geolocation.TencentLocation`
- `com.tencent.map.geolocation.TencentLocationBridge`
- `com.tencent.map.geolocation.TencentLocationListener`
- `com.tencent.map.geolocation.TencentLocationLogListener`
- `com.tencent.map.geolocation.TencentLocationManager`
- `com.tencent.map.geolocation.TencentLocationManagerOptions`
- `com.tencent.map.geolocation.TencentLocationRequest`
- `com.tencent.map.geolocation.TencentLocationUtils`
- `com.tencent.map.geolocation.walkBikeDr.dr.TencentDrJni`
- `com.tencent.map.lib.AshmemJni`
- `com.tencent.map.lib.JNIInterface`
- `com.tencent.map.lib.JNIInterfaceCallback`
- `com.tencent.map.lib.JniEngine`
- `com.tencent.map.lib.JniEngineCallback`
- `com.tencent.map.sdk.comps.mylocation.IMyLocation`
- `com.tencent.map.sdk.comps.offlinemap.OfflineMapSyncedListener`
- `com.tencent.map.sdk.utilities.heatmap.HeatMapTileProvider`
- `com.tencent.map.sdk.utilities.visualization.BaseOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.aggregation.AggregationOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.aggregation.HoneyCombVectorOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.aggregation.SquareVectorOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.glmodel.GLModelOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.heatmap.GradientVectorOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.od.ArcLineOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.scatterplot.BitmapScatterPlotOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.scatterplot.DotScatterPlotOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.scatterplot.ScatterPlotOverlayProvider`
- `com.tencent.map.sdk.utilities.visualization.trails.TrailOverlayProvider`
- `com.tencent.map.tools.EncryptAesUtils`
- `com.tencent.mapsdk.core.components.protocol.jce.conf.CSFileUpdateReq`
- `com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateReq`
- `com.tencent.mapsdk.core.components.protocol.jce.conf.FileUpdateRsp`
- `com.tencent.mapsdk.core.components.protocol.jce.conf.SCFileUpdateRsp`
- `com.tencent.mapsdk.core.components.protocol.jce.user.user_login_t`
- `com.tencent.mapsdk.engine.jni.JNI`
- `com.tencent.mapsdk.engine.jni.JNIEvent`
- `com.tencent.opensdk.filefinder.FileFinderProviderJNI`
- `com.tencent.opensdk.network.NetworkJNI`
- `com.tencent.taxichild.MainActivity$step1_privacyAndLogin$1`
- `com.tencent.taxichild.MainActivity$submitPrivacyAuthAfterLogin$1`
- `com.tencent.taxichild.actions.map.IndexKt$reverseGeocodeLocation$1`
- `com.tencent.taxichild.actions.order.DeregisterKt$deregisterAccount$$inlined$post$1`
- `com.tencent.taxichild.actions.order.DeregisterKt$deregisterAccount$$inlined$post$2`
- `com.tencent.taxichild.actions.order.DeregisterKt$deregisterAccount$$inlined$post$3`
- `com.tencent.taxichild.actions.order.DeregisterKt$deregisterAccount$1`
- `com.tencent.taxichild.actions.order.basic.ReassignScene`
- `com.tencent.taxichild.actions.order.share.IndexKt$generateShareToken$$inlined$post$1`

