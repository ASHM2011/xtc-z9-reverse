# CODE_MAP · com.zx.kidwatch.cgm

- 包名：`com.zx.kidwatch.cgm`
- 版本：`02.01.00.00` ｜ 应用名：硅基动感健康
- 源码目录：`apps/com.zx.kidwatch.cgm/sources`
- java 文件数：15981

## 入口 / 组件
- **LAUNCHER Activity**：`com.zx.kidwatch.cgm.MainActivity`

### activity（1）
- 导出：1，其中无权限保护：1
- `com.zx.kidwatch.cgm.MainActivity` [exported] actions=MAIN

### service（7）
- 导出：2，其中无权限保护：0
- `no.nordicsemi.android.support.v18.scanner.ScannerService`
- `androidx.room.MultiInstanceInvalidationService`
- `androidx.work.impl.foreground.SystemForegroundService`
- `androidx.work.impl.background.systemjob.SystemJobService` [exported, perm=BIND_JOB_SERVICE]
- `androidx.work.impl.background.systemalarm.SystemAlarmService`
- `com.oplus.wearable.healthkit.impl.VersionApiService` [exported, perm=BIND_CLIENT_SERVICE] actions=BIND_CLIENT_SERVICE
- `com.zx.kidwatch.cgm.service.CgmDataLinkForegroundService`

### receiver（10）
- 导出：3，其中无权限保护：1
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `no.nordicsemi.android.support.v18.scanner.PendingIntentReceiver` [exported] actions=ACTION_FOUND
- `androidx.work.impl.diagnostics.DiagnosticsReceiver` [exported, perm=DUMP] actions=REQUEST_DIAGNOSTICS
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` actions=UpdateProxies
- `androidx.work.impl.background.systemalarm.RescheduleReceiver` actions=BOOT_COMPLETED,TIME_SET,TIMEZONE_CHANGED
- `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` actions=CONNECTIVITY_CHANGE
- `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` actions=DEVICE_STORAGE_LOW,DEVICE_STORAGE_OK
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` actions=BATTERY_OKAY,BATTERY_LOW
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` actions=ACTION_POWER_CONNECTED,ACTION_POWER_DISCONNECTED
- `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`

### provider（3）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `com.heytap.wearable.healthkit.HealthKitProvider`
- `com.sisensing.cxmsdk.base.lifecycle.SibSdkInitProvider`

## 包结构（Top 25）
- `androidx.compose.foundation`：1480
- `androidx.compose.ui`：1473
- `com.zx.kidwatch`：1160
- `com.google.crypto`：709
- `io.reactivex.internal`：640
- `com.google.common`：599
- `com.hivemq.client`：584
- `com.sisensing.cxmsdk`：582
- `androidx.compose.material3`：526
- `androidx.compose.runtime`：484
- `com.google.android`：445
- `androidx.compose.material`：316
- `io.netty.handler`：304
- `kotlinx.coroutines.flow`：244
- `com.tencent.imsdk`：243
- `org.checkerframework.checker`：242
- `io.netty.util`：239
- `com.google.zxing`：238
- `com.oplus.wearable`：230
- `androidx.compose.animation`：210
- `io.netty.channel`：194
- `androidx.work.impl`：166
- `kotlinx.coroutines`：146
- `org.jctools.queues`：143
- `androidx.collection`：134

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ActivityChooserModel$PersistHistoryAsyncTask`
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.compose.animation.BoundsProvider`
- `androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1`
- `androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider`
- `androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProviderKt`
- `androidx.compose.foundation.gestures.AnchoredDragFinishedSignal`
- `androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt`
- `androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt`
- `androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt`
- `androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider`
- `androidx.compose.foundation.internal.ClipboardUtils`
- `androidx.compose.foundation.internal.ClipboardUtils_androidKt`
- `androidx.compose.foundation.layout.AlignmentLineProvider`
- `androidx.compose.foundation.lazy.LazyListItemProvider`
- `androidx.compose.foundation.lazy.LazyListItemProviderImpl`
- `androidx.compose.foundation.lazy.LazyListItemProviderKt`
- `androidx.compose.foundation.lazy.LazyListMeasuredItemProvider`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProvider`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt`
- `androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider`
- `androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider`
- `androidx.compose.foundation.lazy.grid.LazyGridSlotsProvider`
- `androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider`
- `androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider`
- `androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt`
- `androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider`
- `androidx.compose.foundation.lazy.layout.LazyLayoutScrollDeltaBetweenPasses$updateScrollDeltaForApproach$2$1`
- `androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2`
- `androidx.compose.foundation.lazy.layout.PrefetchHandleProvider`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider`
- `androidx.compose.foundation.pager.PagerLazyLayoutItemProvider`
- `androidx.compose.foundation.platform.Synchronization_androidKt`
- `androidx.compose.foundation.text.PasswordInputTransformation`
- `androidx.compose.foundation.text.SecureTextFieldController$passwordInputTransformation$1`
- `androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider`
- `androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2`
- `androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt`
- `androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2`
- `androidx.compose.foundation.text.contextmenu.internal.ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt`
- `androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt`
- `androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2$data$2$1`
- `androidx.compose.foundation.text.contextmenu.internal.MaintainWindowPositionPopupPositionProvider`
- `androidx.compose.foundation.text.contextmenu.internal.PlatformDefaultTextContextMenuProviders_androidKt`
- `androidx.compose.foundation.text.contextmenu.internal.PlatformDefaultTextContextMenuProviders_androidKt$ProvideBothDefaultProviders$1`
- `androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider`
- `androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2`
- `androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt`
- `androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt$ProvideBasicTextContextMenu$2`
- `androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider`
- `androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider`
- `androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt`
- `androidx.compose.foundation.text.input.internal.ClipboardKeyCommandsHandler`
- `androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1`

