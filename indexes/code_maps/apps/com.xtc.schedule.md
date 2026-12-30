# CODE_MAP · com.xtc.schedule

- 包名：`com.xtc.schedule`
- 版本：`1.0.50.Develop_AW_Schedule_J17_G6c39809_Da152d2fe` ｜ 应用名：课程表
- 源码目录：`apps/com.xtc.schedule/sources`
- java 文件数：3205

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.schedule.ui.activity.SplashActivity`

### activity（10）
- 导出：2，其中无权限保护：2
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.schedule.ui.activity.ShareActivity` [exported]
- `com.xtc.schedule.ui.activity.GridWeekActivity`
- `com.xtc.schedule.ui.activity.ModifyActivity`
- `com.xtc.schedule.ui.activity.SubjectInfoActivity`
- `com.xtc.schedule.ui.activity.AboutActivity`
- `com.xtc.schedule.ui.activity.MenuActivity`
- `com.xtc.schedule.ui.activity.MainActivity`
- `com.xtc.schedule.ui.activity.SplashActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（1）
- 导出：1，其中无权限保护：1
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION

### provider（3）
- 导出：3，其中无权限保护：3
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `com.xtc.schedule.ui.card.CardEventProvider` [exported]
- `com.xtc.schedule.ui.card.CardWidgetProvider` [exported]

## 包结构（Top 25）
- `kotlinx.coroutines.flow`：221
- `com.xtc.schedule`：189
- `com.alibaba.fastjson`：172
- `com.j256.ormlite`：159
- `kotlinx.coroutines`：141
- `kotlinx.coroutines.channels`：100
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：91
- `c.a.a`：83
- `com.xtc.cardwidget`：76
- `com.xtc.shareapi`：67
- `com.google.gson`：63
- `kotlinx.coroutines.internal`：62
- `androidx.annotation`：57
- `b.b.e`：56
- `b.e.b`：38
- `b.f.j`：37
- `com.xtc.ui`：37
- `a.a.a`：36
- `okhttp3`：36
- `d.v`：34
- `b.j.a`：29
- `com.google.protobuf`：28
- `b.b.d`：27
- `c.c.c`：27

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.location.LocationRequestCompat$Quality`
- `androidx.lifecycle.ViewModelProvider`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.cardwidget.external.card.domain.command.data.CardUpdateCommand`
- `com.xtc.cardwidget.external.card.domain.command.data.UpdateLayoutCommand`
- `com.xtc.cardwidget.external.card.serviceLayer.AppCardWidgetProvider`
- `com.xtc.cardwidget.external.card.serviceLayer.AppCardWidgetProvider$initCardWidget$2`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseCardStrategyProvider`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$cardDataTask$2`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$eventAggregate$2`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$initialCardSubscriber$1$1`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$mainCardTask$2`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$observes$1`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$request$1`
- `com.xtc.cardwidget.external.card.serviceLayer.BaseInterfaceLayerProvider$runOnCardThread$1$1`
- `com.xtc.cardwidget.external.channel.client.provider.ChannelClientProvider`
- `com.xtc.cardwidget.helper.entity.ContentProviderClickEntity`
- `com.xtc.cardwidget.helper.entity.ContentProviderListenerEntity`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.httplib.annotation.NoNeedToken`
- `com.xtc.httplib.annotation.ShutdownLocationAllow`
- `com.xtc.httplib.auth.HttpTokenExpireManager`
- `com.xtc.httplib.bean.EncryptData`
- `com.xtc.httplib.confupdate.ConfUpdatesInfoManager`
- `com.xtc.httplib.confupdate.HttpConfUpdate`
- `com.xtc.httplib.constant.HttpTokenState`
- `com.xtc.httplib.constant.RsaEncryptType`
- `com.xtc.httplib.okhttp.ConfUpdateInterceptor`
- `com.xtc.httplib.okhttp.LogInterceptor`
- `com.xtc.httplib.okhttp.MonitorInterceptor`
- `com.xtc.httplib.okhttp.OnHttpSuccessMonitorListener`
- `com.xtc.httplib.okhttp.ShutdownLocationInterceptor`
- `com.xtc.httplib.rxadapter.HttpTokenExpireException`
- `com.xtc.httplib.util.DesEncryptUtil`
- `com.xtc.log.exception.LogSecurityException`
- `com.xtc.log.logger.AsyncLogger`
- `com.xtc.log.util.ProviderUtil`
- `com.xtc.schedule.data.bean.DeleteRecord`
- `com.xtc.schedule.ui.card.CardEventProvider`
- `com.xtc.schedule.ui.card.CardWidgetProvider`
- `com.xtc.schedule.ui.card.CardWidgetProvider$spManager$2`
- `com.xtc.schedule.ui.card.CardWidgetProvider$today$2`

