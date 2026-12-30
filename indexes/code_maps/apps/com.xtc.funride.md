# CODE_MAP · com.xtc.funride

- 包名：`com.xtc.funride`
- 版本：`1.2.00.Develop_AW_SportRide_J68_Gc90c76a_D` ｜ 应用名：天才骑
- 源码目录：`apps/com.xtc.funride/sources`
- java 文件数：5556

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.funride.LaunchActivity`

### activity（22）
- 导出：2，其中无权限保护：2
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.funride.common.activity.ShareActivity` [exported]
- `com.xtc.funride.exercise.activity.PlayVideoActivity`
- `com.xtc.funride.exercise.activity.PhotoPreviewActivity`
- `com.xtc.funride.exercise.activity.ProReportActivity`
- `com.xtc.funride.exercise.activity.BleConnectActivity`
- `com.xtc.funride.exercise.activity.RunTrackActivity`
- `com.xtc.funride.exercise.activity.PrepareSportActivity`
- `com.xtc.funride.exercise.activity.RideActivity`
- `com.xtc.funride.home.activity.AboutRideActivity`
- `com.xtc.funride.home.activity.AuthenticationActivity`
- `com.xtc.funride.home.activity.AchievementObtainActivity`
- `com.xtc.funride.home.activity.SettingActivity`
- `com.xtc.funride.home.activity.InviteCerActivity`
- `com.xtc.funride.home.activity.EditScoreCardActivity`
- `com.xtc.funride.home.activity.ScoreCardRecordActivity`
- `com.xtc.funride.home.activity.BicycleSelectActivity`
- `com.xtc.funride.home.activity.RecordListActivity`
- `com.xtc.funride.home.activity.CareerMoreActivity`
- `com.xtc.funride.home.activity.MainActivity`
- `com.xtc.funride.LaunchActivity` [exported] actions=LAUNCH,MAIN,VIEW

### service（6）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `androidx.room.MultiInstanceInvalidationService`
- `com.xtc.funride.exercise.service.ScreenRecordService`
- `com.xtc.funride.exercise.service.UploadService` actions=UPLOAD_SERVICE
- `com.xtc.funride.exercise.service.SensorForegroundService` actions=START_SENSOR_SERVICE
- `com.xtc.funride.PushService`

### receiver（3）
- 导出：3，其中无权限保护：3
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.funride.PushReceiver` [exported] actions=data

### provider（2）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.amap.api`：690
- `d.j.l`：421
- `d.e.a`：273
- `com.xtc.funride`：247
- `com.googlecode.mp4parser`：221
- `d.a.a`：174
- `com.xtc.framework`：141
- `d.b.b`：135
- `com.coremedia.iso`：114
- `d.g.a`：112
- `i.a`：97
- `com.autonavi.base`：89
- `com.xtc.database`：81
- `d.f.c`：79
- `f.a.p`：76
- `c.q`：74
- `d.j.m`：73
- `i.a.v2`：68
- `com.xtc.shareapi`：67
- `d.f.a`：60
- `c.b.p`：59
- `d.f.b`：58
- `com.badlogic.gdx`：53
- `com.xtc.video`：51
- `c.l.d`：49

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.startup.InitializationProvider`
- `com.alibaba.android.arouter.facade.template.IProvider`
- `com.alibaba.android.arouter.facade.template.IProviderGroup`
- `com.alibaba.android.arouter.facade.template.IRouteRoot`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$moduleexercise`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$modulehome`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$moduleexercise`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$modulehome`
- `com.amap.api.maps.CameraUpdate`
- `com.amap.api.maps.CameraUpdateFactory`
- `com.amap.api.maps.LocationSource`
- `com.amap.api.maps.model.AMapCameraInfo`
- `com.amap.api.maps.model.CameraPosition`
- `com.amap.api.maps.model.CameraPositionCreator`
- `com.amap.api.maps.model.HeatmapTileProvider`
- `com.amap.api.maps.model.MyLocationStyle`
- `com.amap.api.maps.model.MyLocationStyleCreator`
- `com.amap.api.maps.model.TileProvider`
- `com.amap.api.maps.model.UrlTileProvider`
- `com.amap.api.services.nearby.UploadInfo`
- `com.amap.api.services.nearby.UploadInfoCallback`
- `com.amap.api.trace.TraceLocation`
- `com.autonavi.amap.mapcore.AbstractCameraUpdateMessage`
- `com.autonavi.amap.mapcore.Inner_3dMap_location`
- `com.autonavi.amap.mapcore.Inner_3dMap_locationListener`
- `com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase`
- `com.autonavi.amap.mapcore.Inner_3dMap_locationOption`
- `com.autonavi.base.ae.gmap.TerrainOverlayProvider`
- `com.autonavi.base.ae.gmap.bean.NativeTextGenerate`
- `com.autonavi.base.ae.gmap.bean.TileProviderInner`
- `com.autonavi.base.ae.gmap.bean.TileSourceProvider`
- `com.autonavi.base.amap.mapcore.AMapNativeGlOverlayLayer`
- `com.autonavi.base.amap.mapcore.NativeBase`
- `com.autonavi.base.amap.mapcore.annotations.AccessedByNativeCode`
- `com.autonavi.base.amap.mapcore.annotations.CalledByNativeCode`
- `com.coremedia.iso.boxes.ItemLocationBox`
- `com.coremedia.iso.boxes.RecordingYearBox`
- `com.coremedia.iso.boxes.SyncSampleBox`
- `com.coremedia.iso.boxes.threegpp26244.LocationInformationBox`
- `com.google.webp.libwebpJNI`
- `com.googlecode.mp4parser.authoring.builder.SyncSampleIntersectFinderImpl`
- `com.googlecode.mp4parser.authoring.tracks.CencDecryptingTrackImpl`
- `com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack`
- `com.googlecode.mp4parser.authoring.tracks.CencEncryptingTrackImpl`
- `com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes.CuePayloadBox`
- `com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox`
- `com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox`
- `com.googlecode.mp4parser.boxes.apple.AppleRecordingYear2Box`
- `com.googlecode.mp4parser.boxes.apple.AppleRecordingYearBox`
- `com.googlecode.mp4parser.boxes.apple.AppleVariableSignedIntegerBox`
- `com.googlecode.mp4parser.boxes.cenc.CencDecryptingSampleList`
- `com.googlecode.mp4parser.boxes.cenc.CencEncryptingSampleList`
- `com.googlecode.mp4parser.boxes.dece.BaseLocationBox`
- `com.googlecode.mp4parser.boxes.dece.SampleEncryptionBox`
- `com.googlecode.mp4parser.boxes.mp4.samplegrouping.CencSampleEncryptionInformationGroupEntry`
- `com.googlecode.mp4parser.boxes.piff.PiffSampleEncryptionBox`
- `com.googlecode.mp4parser.boxes.piff.PiffTrackEncryptionBox`
- `com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord`

