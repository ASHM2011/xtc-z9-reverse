# CODE_MAP · com.xtc.equitycard

- 包名：`com.xtc.equitycard`
- 版本：`1.7.34.Develop_AW_EquityCard_J196_G2a80354_D` ｜ 应用名：天才PIN
- 源码目录：`apps/com.xtc.equitycard/sources`
- java 文件数：6264

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.equitycard.activity.LaunchActivity`

### activity（28）
- 导出：5，其中无权限保护：5
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.common.web.WebActivity`
- `com.xtc.equity.card.module.exchange.activity.AdornmentTagRightsActivity`
- `com.xtc.equity.card.module.exchange.activity.AdornmentDetailActivity`
- `com.xtc.equity.card.module.exchange.activity.AdornmentExchangeActivity`
- `com.xtc.equity.card.module.activityplaza.activity.PinDetailActivity` [exported]
- `com.xtc.equity.card.module.activityplaza.activity.ActivityDetailActivity`
- `com.xtc.equity.card.module.activityplaza.activity.ActivityPlazaActivity`
- `com.xtc.equity.card.module.growth.activity.GrowthTaskActivity`
- `com.xtc.equity.card.module.gift.FriendListActivity` actions=FriendListActivity
- `com.xtc.equity.business.personal.module.mine.activity.CardPinConverterActivity`
- `com.xtc.equity.business.personal.module.mine.activity.NewCardDetailActivity`
- `com.xtc.equity.business.personal.module.mine.activity.NewCardRecordActivity`
- `com.xtc.equity.business.personal.module.mine.activity.MyPinDetailActivity`
- `com.xtc.equity.business.personal.module.mine.activity.PinRecordActivity`
- `com.xtc.equity.business.personal.module.mine.activity.PinRecordDetailActivity`
- `com.xtc.equity.business.personal.module.mine.activity.AboutEquityCardActivity`
- `com.xtc.equity.business.personal.module.details.view.EquityBagDetailActivity` actions=EquityBagDetailActivity
- `com.xtc.equity.business.personal.module.mine.activity.MineThemeResourceDetailActivity`
- `com.xtc.equity.business.personal.module.mine.activity.MineEquityActivity` actions=MineEquityActivity
- `com.xtc.equity.business.personal.module.mine.activity.MineActivity` actions=MineActivity
- `com.xtc.equity.business.personal.module.details.view.ImagePreviewActivity`
- `com.xtc.equitycard.activity.MainActivity` [exported] actions=MainActivity
- `com.xtc.equitycard.activity.LaunchActivity` [exported] actions=LAUNCH,MAIN

### service（2）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.data.manager.manager.res.InitService`

### receiver（2）
- 导出：2，其中无权限保护：2
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION

### provider（3）
- 导出：3，其中无权限保护：3
- `com.xtc.xtcoco.EcFileProvider` [exported]
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `com.bumptech.glide`：328
- `com.google.android`：285
- `com.xtc.equity`：284
- `com.xtc.ui`：268
- `com.xtc.common`：185
- `com.j256.ormlite`：179
- `com.alibaba.fastjson`：172
- `rx.internal.operators`：164
- `kotlinx.coroutines`：152
- `com.google.protobuf`：151
- `kotlinx.coroutines.flow`：146
- `com.xtc.web`：136
- `kotlin.collections`：120
- `kotlinx.coroutines.channels`：114
- `com.xtc.utils`：109
- `com.airbnb.lottie`：108
- `com.xtc.shareapi`：99
- `com.xtc.httplib`：96
- `kotlin`：96
- `com.xtc.bigdata`：92
- `kotlin.jvm.internal`：84
- `androidx.appcompat.widget`：75
- `com.xtc.data`：74
- `com.google.gson`：73
- `com.xtc.im`：70

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.loader.content.ModernAsyncTask`
- `com.google.android.material.transition.SlideDistanceProvider`
- `com.google.android.material.transition.platform.SlideDistanceProvider`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.j256.ormlite.sqlcipher.DatabaseEncrypted`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.common.bean.event.PinUpdatedEvent`
- `com.xtc.common.web.BaseWebViewActivity`
- `com.xtc.common.widget.like.evaluator.CurveEvaluatorRecord`
- `com.xtc.compliance.privacy.entity.UpdateConfig`
- `com.xtc.data.manager.net.bean.UserPinRecordCardItem`
- `com.xtc.data.manager.net.bean.UserPinRecordRequest`
- `com.xtc.data.manager.net.bean.UserPinRecordResponse`
- `com.xtc.database.encrypt.observer.DataUpdateThreadMode`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.equity.business.personal.module.mine.activity.NewCardRecordActivity`
- `com.xtc.equity.business.personal.module.mine.activity.PinRecordActivity`
- `com.xtc.equity.business.personal.module.mine.activity.PinRecordDetailActivity`
- `com.xtc.equity.business.personal.module.mine.adapter.PinRecordAdapter`
- `com.xtc.equity.card.module.growth.model.MotionRecordResponse`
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
- `com.xtc.im.core.common.request.entity.AccountRequestEntity`
- `com.xtc.im.core.common.request.entity.EncryptSetRequestEntity`
- `com.xtc.im.core.common.request.entity.LoginRequestEntity`
- `com.xtc.im.core.common.request.entity.SyncFinishAckRequestEntity`
- `com.xtc.im.core.common.request.entity.SyncRequestEntity`
- `com.xtc.im.core.common.request.entity.SyncTriggerRequestEntity`
- `com.xtc.im.core.common.request.entity.third.ThirdSyncFinAckRequestEntity`
- `com.xtc.im.core.common.request.entity.third.ThirdSyncRequestEntity`
- `com.xtc.im.core.common.request.entity.third.ThirdSyncTriggerRequestEntity`
- `com.xtc.im.core.common.response.entity.AccountResponseEntity`

