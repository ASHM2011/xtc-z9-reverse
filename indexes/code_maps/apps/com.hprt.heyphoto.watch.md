# CODE_MAP · com.hprt.heyphoto.watch

- 包名：`com.hprt.heyphoto.watch`
- 版本：`1.0.0` ｜ 应用名：汉印美照
- 源码目录：`apps/com.hprt.heyphoto.watch/sources`
- java 文件数：6021

## 入口 / 组件
- **LAUNCHER Activity**：`com.hprt.heyphoto.watch.ui.splash.SplashActivity`

### activity（15）
- 导出：1，其中无权限保护：1
- `com.blankj.utilcode.util.UtilsTransActivity`
- `com.blankj.utilcode.util.UtilsTransActivity4MainProcess`
- `com.hprt.heyphoto.watch.ui.print.PrintActivity`
- `com.hprt.heyphoto.watch.ui.print.preview.PrintPreviewActivity`
- `com.hprt.heyphoto.watch.ui.print.edit.EditActivity`
- `com.hprt.heyphoto.watch.ui.manage.SwitchPrinterActivity`
- `com.hprt.heyphoto.watch.ui.connect.bt.PrinterConnectBtActivity`
- `com.hprt.heyphoto.watch.ui.manage.PrinterManageActivity`
- `com.hprt.heyphoto.watch.ui.search.SearchGuideActivity`
- `com.hprt.heyphoto.watch.ui.search.SearchPrinterActivity`
- `com.hprt.heyphoto.watch.ui.privacy.ProtocolQrCodeActivity`
- `com.hprt.heyphoto.watch.ui.privacy.PrivacyProtocolActivity`
- `com.hprt.heyphoto.watch.ui.privacy.ChooseProtocolActivity`
- `com.hprt.heyphoto.watch.ui.main.MainActivity`
- `com.hprt.heyphoto.watch.ui.splash.SplashActivity` [exported] actions=MAIN

### service（3）
- 导出：0，其中无权限保护：0
- `com.efs.sdk.memleaksdk.monitor.UMonitorService`
- `com.blankj.utilcode.util.MessengerUtils$ServerService` actions=messenger
- `androidx.room.MultiInstanceInvalidationService`

### receiver（1）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE

### provider（2）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `com.blankj.utilcode.util.UtilsFileProvider`

## 包结构（Top 25）
- `com.google.android`：496
- `com.efs.sdk`：277
- `com.hprt.heyphoto`：238
- `org.apache.commons`：234
- `androidx.core.view`：223
- `com.umeng.analytics`：149
- `androidx.constraintlayout.core`：146
- `androidx.room`：127
- `com.umeng.commonsdk`：127
- `androidx.appcompat.widget`：123
- `androidx.collection`：118
- `androidx.lifecycle`：112
- `kotlinx.coroutines`：109
- `androidx.core.content`：108
- `f4`：103
- `androidx.core.graphics`：78
- `androidx.fragment.app`：75
- `androidx.transition`：75
- `com.bumptech.glide`：74
- `kotlinx.coroutines.flow`：74
- `com.google.gson`：69
- `androidx.annotation`：68
- `com.chad.library`：68
- `androidx.core.app`：60
- `com.blankj.utilcode`：59

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.constraintlayout.core.parser.CLToken`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.app.OnMultiWindowModeChangedProvider`
- `androidx.core.app.OnNewIntentProvider`
- `androidx.core.app.OnPictureInPictureModeChangedProvider`
- `androidx.core.app.OnUserLeaveHintProvider`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.content.OnConfigurationChangedProvider`
- `androidx.core.content.OnTrimMemoryProvider`
- `androidx.core.location.LocationCompat`
- `androidx.core.location.LocationKt`
- `androidx.core.location.LocationListenerCompat`
- `androidx.core.location.LocationManagerCompat`
- `androidx.core.location.LocationRequestCompat`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.provider.FontProvider`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.MenuProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.fragment.app.BackStackRecordState`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
- `androidx.lifecycle.ViewModelProviders`
- `androidx.lifecycle.viewmodel.ViewModelProviderImpl`
- `androidx.lifecycle.viewmodel.ViewModelProviderImpl_androidKt`
- `androidx.lifecycle.viewmodel.internal.DefaultViewModelProviderFactory`
- `androidx.lifecycle.viewmodel.internal.JvmViewModelProviders`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObject`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObjectKt`
- `androidx.lifecycle.viewmodel.internal.SynchronizedObject_jvmKt`
- `androidx.lifecycle.viewmodel.internal.ViewModelProviders`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstaller`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `androidx.room.EntityDeleteOrUpdateAdapter`
- `androidx.room.EntityDeletionOrUpdateAdapter`
- `androidx.room.InvalidationTracker$refreshVersionsSync$1`
- `androidx.room.InvalidationTracker$syncBlocking$1`
- `androidx.room.TriggerBasedInvalidationTracker$refreshInvalidationAsync$3`
- `androidx.room.TriggerBasedInvalidationTracker$syncTriggers$1`
- `androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1`
- `androidx.room.Update`
- `androidx.room.concurrent.Synchronized_jvmAndroidKt`
- `androidx.room.support.QueryInterceptorStatement$executeUpdateDelete$1`

