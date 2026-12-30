# CODE_MAP · com.xtc.periodhelper

- 包名：`com.xtc.periodhelper`
- 版本：`1.5.0.Develop_AW_PeriodHelper_J49_G534132a` ｜ 应用名：小月栗
- 源码目录：`apps/com.xtc.periodhelper/sources`
- java 文件数：2174

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.periodhelper.activity.LaunchActivity`

### activity（13）
- 导出：4，其中无权限保护：4
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.periodhelper.activity.LaunchActivity` [exported] actions=MAIN
- `com.xtc.periodhelper.activity.MainActivity` [exported] actions=deeplink
- `com.xtc.periodhelper.activity.DateActivity`
- `com.xtc.periodhelper.activity.GuideActivity`
- `com.xtc.periodhelper.activity.DayDataActivity`
- `com.xtc.periodhelper.activity.SettingActivity`
- `com.xtc.periodhelper.activity.RemindSettingActivity`
- `com.xtc.periodhelper.activity.PeriodActivity`
- `com.xtc.periodhelper.activity.AboutPeriodActivity`

### service（4）
- 导出：1，其中无权限保护：1
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `androidx.room.MultiInstanceInvalidationService`
- `com.xtc.periodhelper.assistant.service.SetPeriodDataService` [exported] actions=directive
- `com.xtc.periodhelper.activity.UploadService`

### receiver（2）
- 导出：2，其中无权限保护：2
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.periodhelper.notification.PushReceiver` [exported] actions=data

### provider（2）
- 导出：2，其中无权限保护：2
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `d.a.a`：123
- `d.b.a`：123
- `d.d.p`：105
- `f.a`：88
- `d.a.c`：83
- `d.d.h`：67
- `c.b.p`：56
- `com.xtc.periodhelper`：49
- `d.a.b`：42
- `d.d.b`：41
- `c.t`：39
- `c.f.b`：38
- `okhttp3`：36
- `d.d.m`：34
- `c.h.n`：33
- `com.google.android`：33
- `d.d.k`：32
- `f.a.n2`：29
- `c.b.o`：28
- `c.q`：27
- `com.google.protobuf`：27
- `d.d.f`：27
- `retrofit2`：27
- `c.n`：26
- `com.xtc.ui`：26

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `com.xtc.assistantapi.message.Payload`
- `com.xtc.assistantapi.message.PayloadConfig`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.compliance.privacy.entity.UpdateConfig`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.httplib.bean.EncryptData`
- `com.xtc.periodhelper.activity.UploadService`
- `com.xtc.periodhelper.assistant.payload.SetPeriodPayload`
- `com.xtc.periodhelper.assistant.payload.SetRemindPayload`
- `com.xtc.periodhelper.bean.RecordConfig`
- `com.xtc.periodhelper.bean.RecordStateBean`
- `com.xtc.periodhelper.database.RecordDataEntity`
- `com.xtc.periodhelper.database.RecordDatabase`
- `com.xtc.periodhelper.database.RecordDatabase_Impl`
- `com.xtc.utils.security.XtcSecurity`
- `com.xtc.web.client.activity.WebViewActivity`
- `com.xtc.web.core.net.IAccountInfo`
- `com.xtc.web.core.provider.JumpContentProvider`
- `okhttp3.WebSocket`
- `okhttp3.WebSocketListener`
- `okhttp3.internal.tls.BasicTrustRootIndex`
- `okhttp3.internal.tls.TrustRootIndex`
- `okhttp3.internal.ws.RealWebSocket`
- `okhttp3.internal.ws.WebSocketProtocol`
- `okhttp3.internal.ws.WebSocketReader`
- `okhttp3.internal.ws.WebSocketWriter`

