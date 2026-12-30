# CODE_MAP · com.appshare.android.ilisten.watch

- 包名：`com.appshare.android.ilisten.watch`
- 版本：`5.8.1212020` ｜ 应用名：口袋故事
- 源码目录：`apps/com.appshare.android.ilisten.watch/sources`
- java 文件数：5102

## 入口 / 组件
- **LAUNCHER Activity**：`com.appshare.android.ilisten.watch.story.ui.MainActivity`

### activity（95）
- 导出：6，其中无权限保护：6
- `com.xtc.controlapi.module.view.ContactManagerActivity` [exported] actions=ContactManagerActivity
- `com.appshare.android.ilisten.watch.play.ui.PreloadPlayActivity`
- `com.appshare.android.ilisten.watch.play.ui.AIDescActivity`
- `com.appshare.android.ilisten.watch.play.ui.ReportSubmitActivity`
- `com.appshare.android.ilisten.watch.launchvoice.ui.LaunchAudioSelActivity`
- `com.appshare.android.ilisten.watch.launchvoice.ui.LaunchAudioListActivity`
- `com.appshare.android.ilisten.watch.play.ui.PlaySpeedTimerSetActivity`
- `com.appshare.android.ilisten.watch.play.ui.PlaySettingActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeSearchResultActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeAddActionActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeActionedActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimSearchCapitalInputActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeObjExperienceListActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeDetailsActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeSearchStartActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeAllExperienceListActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeMyExperienceListActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeAddActivity`
- `com.appshare.android.ilisten.watch.time.ui.TimeMachineHomeActivity`
- `com.appshare.android.ilisten.watch.play.ui.CheckPlayControlActivity`
- `com.appshare.android.ilisten.watch.comment.ui.CommentAllUserListActivity`
- `com.appshare.android.ilisten.watch.comment.ui.CommentSubmitActivity`
- `com.appshare.android.ilisten.watch.comment.ui.CommentInfoActivity`
- `com.appshare.android.ilisten.watch.story.ui.HotAudioRankingListActivity`
- `com.appshare.android.ilisten.watch.story.ui.HotRankingListActivity`
- `com.appshare.android.ilisten.watch.adventure.ui.GameChallengeResultActivity`
- `com.appshare.android.ilisten.watch.play.ui.WorksShareOrFreeUnlockActivity`
- `com.appshare.android.ilisten.watch.pay.PayFragmentActivity`
- `com.appshare.android.ilisten.watch.pay.PatriarchConsentActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.DailyTaskPrizeListActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.DailyTaskListActivity`
- `com.appshare.android.ilisten.watch.daddy.DaddyGiftActivity`
- `com.appshare.android.ilisten.watch.daddy.PetClothingSelectActivity`
- `com.appshare.android.ilisten.watch.daddy.PetClothingListActivity`
- `com.appshare.android.ilisten.watch.mine.ui.HeadOrHeadwearSelectActivity`
- `com.appshare.android.ilisten.watch.mine.ui.EditAvatarOrHeadwearListActivity`
- `com.appshare.android.ilisten.watch.mine.ui.ShellLittleMenuActivity`
- `com.appshare.android.ilisten.watch.mine.ui.EditStateListActivity`
- `com.appshare.android.ilisten.watch.daddy.DaddyPetInfoActivity`
- `com.appshare.android.ilisten.watch.mine.ui.EditNicknameActivity`
- `com.appshare.android.ilisten.watch.mine.ui.EditUserInfoActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.FootprintSelectActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.FootprintListActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.NewsSubpageActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.NewsStartActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.OtherHomepageActivity`
- `com.appshare.android.ilisten.watch.plaza.ui.MyHomepageActivity`
- `com.appshare.android.ilisten.watch.danmaku.DanmakuDetailAnswerActivity`
- `com.appshare.android.ilisten.watch.danmaku.DanmakuEditorActivity`
- `com.appshare.android.ilisten.watch.danmaku.DanmakuSwitchHeadColorListActivity`
- `com.appshare.android.ilisten.watch.danmaku.DanmakuDetailActivity`
- `com.appshare.android.ilisten.watch.danmaku.DanmakuListActivity`
- `com.appshare.android.ilisten.watch.mine.ui.PocketActivity`
- `com.appshare.android.ilisten.watch.story.ui.TreatActivity`
- `com.appshare.android.ilisten.watch.account.ui.QRCodeActivity`
- `com.appshare.android.ilisten.watch.daddy.DaddyActivity`
- `com.appshare.android.ilisten.watch.account.ui.AppInfoActivity`
- `com.appshare.android.ilisten.watch.story.ui.ImageTextInfoActivity`
- `com.appshare.android.ilisten.watch.search.SearchStartActivity`
- `com.appshare.android.ilisten.watch.search.SearchActivity`
- … 其余 35 个见 manifest.txt

### activity-alias（2）
- 导出：0，其中无权限保护：0
- `com.appshare.android.ilisten.watch.LaunchActivity`
- `com.appshare.android.ilisten.watch.ui.LaunchActivity`

### service（7）
- 导出：2，其中无权限保护：1
- `androidx.room.MultiInstanceInvalidationService`
- `androidx.work.impl.foreground.SystemForegroundService`
- `androidx.work.impl.background.systemjob.SystemJobService` [exported, perm=BIND_JOB_SERVICE]
- `androidx.work.impl.background.systemalarm.SystemAlarmService`
- `com.appshare.android.ilisten.watch.daddy.service.DaddyPetTacticsJobService` [perm=BIND_JOB_SERVICE]
- `com.appshare.android.ilisten.watch.play.broadcast.ExitAppBroadCastReceiver$ExitJobService` [perm=BIND_JOB_SERVICE]
- `com.appshare.android.ilisten.watch.xtc.play.XtcPlayerService` [exported] actions=MediaBrowserService

### receiver（11）
- 导出：2，其中无权限保护：1
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `androidx.work.impl.diagnostics.DiagnosticsReceiver` [exported, perm=DUMP] actions=REQUEST_DIAGNOSTICS
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` actions=UpdateProxies
- `androidx.work.impl.background.systemalarm.RescheduleReceiver` actions=BOOT_COMPLETED,TIME_SET,TIMEZONE_CHANGED
- `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` actions=CONNECTIVITY_CHANGE
- `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` actions=DEVICE_STORAGE_LOW,DEVICE_STORAGE_OK
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` actions=BATTERY_OKAY,BATTERY_LOW
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` actions=ACTION_POWER_CONNECTED,ACTION_POWER_DISCONNECTED
- `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`
- `androidx.media.session.MediaButtonReceiver` [exported] actions=MEDIA_BUTTON
- `com.appshare.android.ilisten.watch.utils.TimerCountDownManager$AlarmReceiver` actions=down

### provider（5）
- 导出：1，其中无权限保护：1
- `androidx.lifecycle.ProcessLifecycleOwnerInitializer`
- `me.jessyan.autosize.InitProvider`
- `androidx.startup.InitializationProvider`
- `androidx.core.content.FileProvider`
- `com.idaddy.android.player.service.CoverContentProvider` [exported]

## 包结构（Top 25）
- `com.appshare.android`：239
- `com.efs.sdk`：154
- `com.umeng.analytics`：149
- `com.google.android`：124
- `com.umeng.commonsdk`：123
- `f8`：83
- `androidx.appcompat.widget`：77
- `Y1`：72
- `com.google.gson`：71
- `com.xtc.shareapi`：67
- `androidx.lifecycle`：61
- `androidx.fragment.app`：50
- `K4`：43
- `W6`：43
- `M`：42
- `q3`：38
- `androidx.recyclerview.widget`：36
- `okhttp3`：36
- `com.alibaba.android`：34
- `w5`：32
- `D0`：31
- `Y4`：31
- `g6`：30
- `k8`：30
- `p4`：29

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.fragment.app.DialogInterface$OnCancelListenerC0515n`
- `androidx.startup.InitializationProvider`
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver`
- `com.alibaba.android.arouter.facade.template.IProvider`
- `com.alibaba.android.arouter.facade.template.IProviderGroup`
- `com.alibaba.android.arouter.facade.template.IRouteRoot`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$app`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$app`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi`
- `com.appshare.android.ilisten.watch.contact.ContactRelationUpdateActivity`
- `com.appshare.android.ilisten.watch.mine.ui.ShellLittleMenuActivity`
- `com.appshare.android.ilisten.watch.pay.PayFragmentActivity`
- `com.appshare.android.ilisten.watch.xtc.pay.PayActivity`
- `com.efs.sdk.base.processor.action.ILogEncryptAction`
- `com.efs.sdk.base.protocol.record.AbsRecordLog`
- `com.efs.sdk.memoryinfo.UMMemoryMonitor`
- `com.efs.sdk.memoryinfo.UMMemoryMonitorApi`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.idaddy.android.network.result.UserNewToken`
- `com.idaddy.android.player.service.CoverContentProvider`
- `com.uc.crashsdk.JNIBridge`
- `com.uc.crashsdk.export.CustomLogInfo`
- `com.umeng.analytics.vshelper.PageNameMonitor`
- `com.umeng.ccg.ConfigUpdateListener`
- `com.umeng.logsdk.UploadFileFilterCodeLog`
- `com.umeng.umcrash.UMCustomLogInfoBuilder`
- `com.xtc.controlapi.util.SignUtil`
- `com.xtc.payapi.constants.PayConstant`
- `com.xtc.payapi.contact.IPayResponseCallback`
- `com.xtc.payapi.contact.SendPayMesToXTC`
- `com.xtc.payapi.paymanager.PayApiManager`
- `me.jessyan.autosize.InitProvider`
- `okhttp3.WebSocket`
- `okhttp3.WebSocketListener`
- `okhttp3.internal.connection.StreamAllocation`
- `okhttp3.internal.tls.BasicTrustRootIndex`
- `okhttp3.internal.tls.TrustRootIndex`
- `okhttp3.internal.ws.RealWebSocket`
- `okhttp3.internal.ws.WebSocketProtocol`
- `okhttp3.internal.ws.WebSocketReader`
- `okhttp3.internal.ws.WebSocketWriter`
- `okio.AsyncTimeout`
- `tv.cjump.jni.NativeBitmapFactory`

