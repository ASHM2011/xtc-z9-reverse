# CODE_MAP · com.app.android.yingfu.watch

- 包名：`com.app.android.yingfu.watch`
- 版本：`1.0.2` ｜ 应用名：英孚文化说
- 源码目录：`apps/com.app.android.yingfu.watch/sources`
- java 文件数：3240

## 入口 / 组件
- **LAUNCHER Activity**：`com.app.android.yingfu.watch.LaunchActivity`

### activity（10）
- 导出：2，其中无权限保护：2
- `com.app.android.yingfu.watch.share.PushMessageHandlerActivity`
- `com.app.android.yingfu.watch.share.ShareActivity` [exported]
- `com.app.android.yingfu.watch.auth.AuthActivity`
- `com.app.android.yingfu.watch.play.ui.PlayingChapterListActivity`
- `com.app.android.yingfu.watch.play.ui.VolumeActivity`
- `com.app.android.yingfu.watch.mine.ui.ProfileActivity`
- `com.app.android.yingfu.watch.main.ui.MainActivity`
- `com.app.android.yingfu.watch.account.ui.QRCodeActivity`
- `com.app.android.yingfu.watch.PrivacyAgreementActivity`
- `com.app.android.yingfu.watch.LaunchActivity` [exported] actions=MAIN

### service（5）
- 导出：1，其中无权限保护：0
- `androidx.room.MultiInstanceInvalidationService`
- `androidx.work.impl.foreground.SystemForegroundService`
- `androidx.work.impl.background.systemjob.SystemJobService` [exported, perm=BIND_JOB_SERVICE]
- `androidx.work.impl.background.systemalarm.SystemAlarmService`
- `com.app.android.yingfu.watch.play.service.DefinedNotificationPlayerService` actions=MediaBrowserService

### receiver（11）
- 导出：3，其中无权限保护：1
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `androidx.work.impl.diagnostics.DiagnosticsReceiver` [exported, perm=DUMP] actions=REQUEST_DIAGNOSTICS
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` actions=UpdateProxies
- `androidx.work.impl.background.systemalarm.RescheduleReceiver` actions=BOOT_COMPLETED,TIME_SET,TIMEZONE_CHANGED
- `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` actions=CONNECTIVITY_CHANGE
- `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` actions=DEVICE_STORAGE_LOW,DEVICE_STORAGE_OK
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` actions=BATTERY_OKAY,BATTERY_LOW
- `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` actions=ACTION_POWER_CONNECTED,ACTION_POWER_DISCONNECTED
- `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver`
- `androidx.media.session.MediaButtonReceiver` [exported] actions=MEDIA_BUTTON

### provider（4）
- 导出：1，其中无权限保护：1
- `me.jessyan.autosize.InitProvider`
- `androidx.core.content.FileProvider`
- `androidx.startup.InitializationProvider`
- `com.idaddy.android.player.service.CoverContentProvider` [exported]

## 包结构（Top 25）
- `com.google.android`：175
- `androidx.appcompat.widget`：93
- `t0`：76
- `va`：74
- `com.xtc.shareapi`：67
- `androidx.lifecycle`：63
- `w4`：43
- `android.support.v4`：41
- `com.app.android`：40
- `androidx.fragment.app`：39
- `androidx.recyclerview.widget`：39
- `okhttp3`：37
- `d2`：36
- `ab`：34
- `j7`：34
- `k5`：32
- `com.alibaba.android`：31
- `t2`：31
- `d8`：30
- `h`：29
- `okio`：29
- `y4`：28
- `com.google.gson`：27
- `j6`：27
- `l6`：26

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver`
- `com.alibaba.android.arouter.facade.template.IProvider`
- `com.alibaba.android.arouter.facade.template.IProviderGroup`
- `com.alibaba.android.arouter.facade.template.IRouteRoot`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi`
- `com.app.android.yingfu.watch.db.entity.StoryRecord`
- `com.google.webp.libwebpJNI`
- `com.idaddy.android.network.result.UserNewToken`
- `com.idaddy.android.player.service.CoverContentProvider`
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

