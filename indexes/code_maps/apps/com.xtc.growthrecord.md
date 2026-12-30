# CODE_MAP · com.xtc.growthrecord

- 包名：`com.xtc.growthrecord`
- 版本：`1.0.11.Develop_AW_GrowthRecord_J9_G8a13a0d_Da6765e37` ｜ 应用名：成长记录
- 源码目录：`apps/com.xtc.growthrecord/sources`
- java 文件数：2799

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.growthrecord.view.MainActivity`

### activity（6）
- 导出：3，其中无权限保护：3
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.growthrecord.view.MainActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（2）
- 导出：2，其中无权限保护：2
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION

### provider（2）
- 导出：2，其中无权限保护：2
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `com.xtc.ui`：242
- `rx.internal.operators`：163
- `com.j256.ormlite`：159
- `com.google.protobuf`：151
- `com.xtc.web`：135
- `com.google.android`：115
- `com.airbnb.lottie`：108
- `com.xtc.im`：97
- `com.xtc.utils`：96
- `com.xtc.bigdata`：92
- `com.xtc.httplib`：92
- `androidx.appcompat.widget`：71
- `rx.internal.util`：68
- `com.google.gson`：63
- `androidx.transition`：59
- `androidx.annotation`：51
- `androidx.core.view`：48
- `com.xtc.dns`：39
- `androidx.recyclerview.widget`：38
- `okhttp3`：36
- `androidx.appcompat.view`：35
- `androidx.lifecycle`：29
- `okio`：28
- `androidx.constraintlayout.solver`：27
- `com.xtc.system`：27

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
- `androidx.core.content.FileProvider`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.mmkv.NativeBuffer`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.database.ormlite.DatabaseSyncUtils`
- `com.xtc.dns.bean.HttpDnsInfo`
- `com.xtc.dns.bean.HttpDnsPack`
- `com.xtc.dns.client.HttpDnsManager`
- `com.xtc.dns.client.resolver.CourseProviders`
- `com.xtc.dns.dnsp.provider.IDnsProvider`
- `com.xtc.dns.dnsp.provider.LocalDnsProvider`
- `com.xtc.dns.dnsp.provider.TencentHttpDnsProvider`
- `com.xtc.dns.provider.CourseProviders`
- `com.xtc.dns.provider.HttpDnsContentProvider`
- `com.xtc.dns.util.DesEncryptUtil`
- `com.xtc.domain.config.ChainedDomainConfigProvider`
- `com.xtc.domain.config.DomainConfigProvider`
- `com.xtc.domain.config.file.FileDomainConfigProvider`
- `com.xtc.domain.config.http.HttpDomainConfigProvider`
- `com.xtc.domain.config.provider.ProviderDomainConfigProvider`
- `com.xtc.domain.provider.ChainedDomainProvider`
- `com.xtc.domain.provider.DomainProvider`
- `com.xtc.domain.provider.MemoryDomainProvider`
- `com.xtc.growthrecord.base.BaseWebViewActivity`
- `com.xtc.growthrecord.util.asynclayout.AsyncInflaterResource`
- `com.xtc.growthrecord.util.asynclayout.AsyncLayoutFinishListener`
- `com.xtc.growthrecord.util.asynclayout.AsyncLayoutLoader`
- `com.xtc.httplib.annotation.NoNeedToken`
- `com.xtc.httplib.annotation.ShutdownLocationAllow`
- `com.xtc.httplib.auth.HttpTokenExpireManager`

