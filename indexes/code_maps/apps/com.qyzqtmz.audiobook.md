# CODE_MAP · com.qyzqtmz.audiobook

- 包名：`com.qyzqtmz.audiobook`
- 版本：`1.0` ｜ 应用名：趣听名著
- 源码目录：`apps/com.qyzqtmz.audiobook/sources`
- java 文件数：11639

## 入口 / 组件
- **LAUNCHER Activity**：`com.qyzqtmz.audiobook.MainActivity`

### activity（25）
- 导出：6，其中无权限保护：6
- `com.igexin.sdk.PopupActivity`
- `com.igexin.sdk.GetuiActivity` [exported] actions=action
- `com.qyzqtmz.audiobook.ui.member.MemberPayQrCodeActivity`
- `com.qyzqtmz.audiobook.ui.member.MemberPackagesActivity`
- `com.qyzqtmz.audiobook.ui.buy.BuyActivity`
- `com.qyzqtmz.audiobook.ui.report.ReportActivity`
- `com.qyzqtmz.audiobook.ui.share.ShareActivity` [exported]
- `com.qyzqtmz.audiobook.ui.settings.SettingsActivity`
- `com.qyzqtmz.audiobook.ui.search.SearchActivity`
- `com.qyzqtmz.audiobook.ui.ranking.RankingActivity`
- `com.qyzqtmz.audiobook.ui.settings.ChildProtectionPolicyActivity` [exported]
- `com.qyzqtmz.audiobook.ui.settings.UserAgreementActivity` [exported]
- `com.qyzqtmz.audiobook.ui.settings.PrivacyPolicyActivity` [exported]
- `com.qyzqtmz.audiobook.ui.player.PlayerActivity`
- `com.qyzqtmz.audiobook.ui.player.PlayTimerActivity`
- `com.qyzqtmz.audiobook.ui.player.PlayVolumeControlActivity`
- `com.qyzqtmz.audiobook.ui.player.PlayListActivity`
- `com.qyzqtmz.audiobook.ui.my.MyActivity`
- `com.qyzqtmz.audiobook.ui.history.HistoryActivity`
- `com.qyzqtmz.audiobook.ui.settings.FeedbackActivity`
- `com.qyzqtmz.audiobook.ui.settings.DeregisterAccountActivity`
- `com.qyzqtmz.audiobook.ui.settings.ContactUsActivity`
- `com.qyzqtmz.audiobook.ui.categories.CategoryDetailActivity`
- `com.qyzqtmz.audiobook.ui.categories.CategoriesActivity`
- `com.qyzqtmz.audiobook.MainActivity` [exported] actions=MAIN

### service（12）
- 导出：3，其中无权限保护：2
- `com.getui.gtc.GtcService` actions=action
- `com.igexin.sdk.GService` [exported] actions=action
- `com.igexin.sdk.GTIntentService` [exported]
- `com.igexin.sdk.PushService`
- `androidx.room.MultiInstanceInvalidationService`
- `androidx.work.impl.foreground.SystemForegroundService`
- `androidx.work.impl.background.systemjob.SystemJobService` [exported, perm=BIND_JOB_SERVICE]
- `androidx.work.impl.background.systemalarm.SystemAlarmService`
- `com.qyzqtmz.audiobook.service.PushIntentService`
- `com.qyzqtmz.audiobook.service.GetuiPushService`
- `com.qyzqtmz.audiobook.service.NetworkMonitorService`
- `com.qyzqtmz.audiobook.service.MediaPlayerService`

### receiver（11）
- 导出：3，其中无权限保护：1
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `androidx.work.impl.diagnostics.DiagnosticsReceiver` [exported, perm=DUMP] actions=REQUEST_DIAGNOSTICS
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` actions=UpdateProxies
- `androidx.work.impl.background.systemalarm.RescheduleReceiver` actions=BOOT_COMPLETED,TIME_SET,TIMEZONE_CHANGED
- `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` actions=CONNECTIVITY_CHANGE
- `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` actions=DEVICE_STORAGE_LOW,DEVICE_STORAGE_OK
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` actions=BATTERY_OKAY,BATTERY_LOW
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` actions=ACTION_POWER_CONNECTED,ACTION_POWER_DISCONNECTED
- `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.qyzqtmz.audiobook.common.utils.AudioBookNotificationReceiver` [exported]

### provider（2）
- 导出：0，其中无权限保护：0
- `com.getui.gtc.base.GtcProvider`
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `androidx.compose.foundation`：1788
- `androidx.compose.material3`：1265
- `androidx.compose.ui`：1259
- `io.ktor.client`：413
- `com.qyzqtmz.audiobook`：394
- `androidx.compose.runtime`：346
- `androidx.compose.animation`：342
- `kotlinx.coroutines.flow`：286
- `io.ktor.utils`：244
- `com.igexin.push`：222
- `com.google.android`：184
- `com.getui.gtc`：175
- `androidx.appcompat.widget`：151
- `com.umeng.analytics`：149
- `io.ktor.http`：139
- `com.zx.a`：132
- `com.tencent.bugly`：128
- `com.umeng.commonsdk`：123
- `androidx.fragment.app`：111
- `androidx.lifecycle`：110
- `kotlinx.coroutines`：107
- `androidx.navigation`：100
- `kotlinx.serialization.internal`：97
- `kotlinx.coroutines.channels`：96
- `androidx.core.view`：89

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.app.DialogInterfaceC0146g`
- `androidx.compose.animation.SharedElement$updateMatch$1`
- `androidx.compose.animation.SharedTransitionScopeImpl$updateTransitionActiveness$1`
- `androidx.compose.animation.core.DeferredTargetAnimation$updateTarget$1`
- `androidx.compose.animation.core.TransitionKt$updateTransition$1$1`
- `androidx.compose.foundation.MagnifierNode$anchorPositionInRoot$1`
- `androidx.compose.foundation.gestures.AnchoredDragFinishedSignal`
- `androidx.compose.foundation.gestures.ScrollableNode$updateDefaultFlingBehavior$1`
- `androidx.compose.foundation.gestures.TransformableNode$updatedCanPan$1`
- `androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1`
- `androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$2`
- `androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1`
- `androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1`
- `androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1`
- `androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$1`
- `androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$2`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl$Item$1`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl$Item$2`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$intervalContentState$1`
- `androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$itemProviderState$1`
- `androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1`
- `androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1`
- `androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$1`
- `androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$2`
- `androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3`
- `androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$2$1`
- `androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$3`
- `androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$1`
- `androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$2`
- `androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$LazySaveableStateHolderProvider$holder$1$1`
- `androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$resolveNestedPrefetchStates$1`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl$Item$1`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl$Item$2`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$1`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$intervalContentState$1`
- `androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$itemProviderState$1`
- `androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$pagerItemProvider$1$1`
- `androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1`
- `androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1`
- `androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$itemProviderState$1`
- `androidx.compose.foundation.pager.PagerDefaults$flingBehavior$2$snapLayoutInfoProvider$1`
- `androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$1`
- `androidx.compose.foundation.pager.PagerLazyLayoutItemProvider$Item$2`
- `androidx.compose.foundation.text.CoreTextFieldKt$CoreTextFieldRootBox$2`
- `androidx.compose.foundation.text.SecureTextFieldController$passwordInputTransformation$1`
- `androidx.compose.foundation.text.TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1`
- `androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1`
- `androidx.compose.foundation.text.input.internal.RecordingInputConnection$performHandwritingGesture$1`
- `androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1`
- `androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$receiveContentConfigurationProvider$1`
- `androidx.compose.foundation.text.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1`
- `androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2`
- `androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2`
- `androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$1`
- `androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$positionProvider$1$2`
- `androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1`
- `androidx.compose.foundation.text.selection.SelectionManager$updateSelectionToolbar$1`
- `androidx.compose.foundation.text.selection.SelectionManager$updateSelectionToolbar$2`
- `androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1`

