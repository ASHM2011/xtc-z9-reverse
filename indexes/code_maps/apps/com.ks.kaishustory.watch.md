# CODE_MAP · com.ks.kaishustory.watch

- 包名：`com.ks.kaishustory.watch`
- 版本：`2.2.8` ｜ 应用名：凯叔讲故事
- 源码目录：`apps/com.ks.kaishustory.watch/sources`
- java 文件数：4645

## 入口 / 组件
- **LAUNCHER Activity**：`com.ks.kaishustory.watch.activity.MainFrameActivity`

### activity（31）
- 导出：2，其中无权限保护：2
- `com.bytedance.applog.simulate.SimulateLaunchActivity` [exported] actions=VIEW
- `com.mogujie.mgpermission.base.PermissionActivity`
- `com.mogujie.analytics.TrackEventValidatorAct`
- `com.ks.kaishustory.watch.activity.RecordationNumActvity`
- `com.ks.kaishustory.watch.activity.NeedPayTipActivity`
- `com.ks.kaishustory.watch.activity.RestTipNewActivity`
- `com.ks.kaishustory.watch.activity.AboutPrivacyActivity`
- `com.ks.kaishustory.watch.activity.ReportSuccessActivity`
- `com.ks.kaishustory.watch.activity.MoreSettingActivity`
- `com.ks.kaishustory.watch.activity.StoryReportActivity`
- `com.ks.kaishustory.watch.activity.CSServiceActvity`
- `com.ks.kaishustory.watch.activity.SecondaryPageActivity`
- `com.ks.kaishustory.watch.activity.SortActivity`
- `com.ks.kaishustory.watch.activity.RestTipActivity`
- `com.ks.kaishustory.watch.activity.PrivacyDetailActivity`
- `com.ks.kaishustory.watch.activity.PrivacyTipActivity`
- `com.ks.kaishustory.watch.activity.TipActivity`
- `com.ks.kaishustory.watch.activity.SearchActivity`
- `com.ks.kaishustory.watch.activity.VoiceSearchActivity`
- `com.ks.kaishustory.watch.activity.MobileNetWorkRefuseActivity`
- `com.ks.kaishustory.watch.activity.MobileNetWorkTipsActivity`
- `com.ks.kaishustory.watch.activity.PlayListActivity`
- `com.ks.kaishustory.watch.activity.LoginOutActivity`
- `com.ks.kaishustory.watch.activity.SortSecondaryActivity`
- `com.ks.kaishustory.watch.activity.QrCodeActivity`
- `com.ks.kaishustory.watch.activity.MyHistoryActivity`
- `com.ks.kaishustory.watch.activity.CollectBoughtActivity`
- `com.ks.kaishustory.watch.activity.MainFrameActivity` [exported] actions=MAIN
- `com.ks.kaishustory.watch.activity.SetVolActivity`
- `com.ks.kaishustory.watch.activity.PicActivity`
- `com.ks.kaishustory.watch.activity.PlayActivity`

### service（2）
- 导出：0，其中无权限保护：0
- `com.ks.kaishustory.watch.ks_base.service.BackgroundListenService` [perm=PERMISSION_ACCESS_SERVICE]
- `com.ks.kaishustory.watch.media.player.AudioService` [perm=PERMISSION_ACCESS_SERVICE]

### receiver（2）
- 导出：1，其中无权限保护：1
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.ks.kaishustory.watch.platform.NotificationMusicReceiver` [exported]

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `com.ss.ttvideoengine`：342
- `com.ks.kaishustory`：280
- `com.bumptech.glide`：278
- `org.checkerframework.checker`：201
- `com.google.android`：183
- `com.google.common`：143
- `com.iflytek.cloud`：128
- `io.reactivex.internal`：122
- `com.ss.ttm`：90
- `com.tencent.bugly`：89
- `kotlinx.coroutines`：78
- `androidx.appcompat.widget`：76
- `com.scwang.smartrefresh`：73
- `com.bytedance.vcloud`：72
- `com.google.gson`：68
- `com.ss.texturerender`：68
- `com.alibaba.fastjson`：66
- `org.msgpack.template`：66
- `com.ss.mediakit`：62
- `androidx.annotation`：55
- `androidx.transition`：55
- `com.xtc.shareapi`：48
- `org.checkerframework.common`：45
- `androidx.core.view`：42
- `org.checkerframework.framework`：42

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider`
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater$OnInflateFinishedListener`
- `androidx.core.content.FileProvider`
- `androidx.core.os.CancellationSignal$OnCancelListener`
- `androidx.core.util.Pools$SynchronizedPool`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.legacy.app.ActionBarDrawerToggle$DelegateProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.media.VolumeProviderCompat`
- `androidx.recyclerview.widget.AsyncListDiffer$ListListener`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `androidx.startup.InitializationProvider`
- `com.alibaba.android.arouter.facade.template.IProvider`
- `com.alibaba.android.arouter.facade.template.IProviderGroup`
- `com.alibaba.android.arouter.facade.template.IRouteRoot`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.astonmartin.utils.EncryptUtil`
- `com.bumptech.glide.ListPreloader$PreloadModelProvider`
- `com.bumptech.glide.ListPreloader$PreloadSizeProvider`
- `com.bumptech.glide.load.resource.gif.GifBitmapProvider`
- `com.bumptech.glide.manager.ConnectivityMonitor`
- `com.bumptech.glide.manager.ConnectivityMonitorFactory`
- `com.bumptech.glide.manager.DefaultConnectivityMonitor`
- `com.bumptech.glide.manager.DefaultConnectivityMonitorFactory`
- `com.bumptech.glide.manager.NullConnectivityMonitor`
- `com.bumptech.glide.signature.AndroidResourceSignature`
- `com.bumptech.glide.signature.ApplicationVersionSignature`
- `com.bumptech.glide.signature.EmptySignature`
- `com.bytedance.vcloud.abrmodule.ABRJniLoader`
- `com.bytedance.vcloud.abrmodule.IABRModuleSpeedRecord`
- `com.bytedance.vcloud.cacheModule.CalledByNative`
- `com.bytedance.vcloud.networkpredictor.ISpeedRecordOld`
- `com.bytedance.vcloud.networkpredictor.SpeedPredictorJniLoader`
- `com.bytedance.vcloud.networkpredictor.SpeedPredictorRecord`
- `com.bytedance.vcloud.networkpredictor.SpeedPredictorRecordItem`
- `com.bytedance.vcloud.networkpredictor.SpeedPredictorRecordOld`
- `com.bytedance.vcloud.strategy.StrategyCenterJniLoader`
- `com.chad.library.adapter.base.provider.BaseItemProvider`
- `com.chad.library.adapter.base.util.ProviderDelegate`
- `com.google.android.material.elevation.ElevationOverlayProvider`
- `com.google.android.material.shape.ShapeAppearancePathProvider`
- `com.google.android.material.textfield.PasswordToggleEndIconDelegate`
- `com.google.common.reflect.TypeToken`
- `com.google.common.util.concurrent.AsyncCallable`
- `com.google.common.util.concurrent.AsyncFunction`
- `com.google.errorprone.annotations.NoAllocation`
- `com.google.errorprone.annotations.SuppressPackageLocation`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.iflytek.cloud.DataUploader`
- `com.iflytek.cloud.record.PcmRecorder`
- `com.ks.bplog.IParamsProvider`
- `com.ks.bplog.event.LoginSuccessfully`

