# CODE_MAP · com.xtc.soundrecorder

- 包名：`com.xtc.soundrecorder`
- 版本：`1.3.92.Develop_AW_SoundRecorder_J44_G7a9a273_Da152d2fe` ｜ 应用名：语音笔记
- 源码目录：`apps/com.xtc.soundrecorder/sources`
- java 文件数：2742

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.soundrecorder.SplashActivity`

### activity（8）
- 导出：2，其中无权限保护：2
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.soundrecorder.view.AboutSoundRecorderActivity`
- `com.xtc.soundrecorder.view.RecordingActivity`
- `com.xtc.soundrecorder.view.PlayingActivity`
- `com.xtc.soundrecorder.MainActivity` [exported] actions=directive
- `com.xtc.soundrecorder.SplashActivity` [exported] actions=MAIN

### service（2）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`
- `com.xtc.soundrecorder.service.RecordingService`

### receiver（1）
- 导出：1，其中无权限保护：1
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION

### provider（1）
- 导出：1，其中无权限保护：1
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]

## 包结构（Top 25）
- `com.xtc.ui`：260
- `rx.internal.operators`：163
- `com.j256.ormlite`：159
- `com.google.protobuf`：151
- `com.xtc.bigdata`：105
- `com.xtc.utils`：104
- `com.xtc.im`：98
- `com.xtc.httplib`：92
- `androidx.appcompat.widget`：75
- `com.google.gson`：73
- `rx.internal.util`：68
- `androidx.core.view`：61
- `androidx.annotation`：55
- `com.xtc.assistantapi`：55
- `androidx.constraintlayout.solver`：52
- `com.xtc.soundrecorder`：42
- `androidx.fragment.app`：39
- `com.xtc.dns`：39
- `androidx.recyclerview.widget`：38
- `androidx.constraintlayout.motion`：36
- `androidx.lifecycle`：36
- `okhttp3`：36
- `androidx.appcompat.view`：32
- `androidx.core.app`：32
- `androidx.core.graphics`：29

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.location.LocationManagerCompat`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.provider.FontProvider`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.j256.ormlite.stmt.PreparedUpdate`
- `com.j256.ormlite.stmt.UpdateBuilder`
- `com.j256.ormlite.stmt.mapped.MappedUpdate`
- `com.j256.ormlite.stmt.mapped.MappedUpdateId`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.mmkv.NativeBuffer`
- `com.xtc.assistantapi.common.DefaultRootDirectiveHandler`
- `com.xtc.assistantapi.core.RootDirectiveHandler`
- `com.xtc.assistantapi.custom.message.ClickLinkPayload`
- `com.xtc.assistantapi.custom.message.RecoverClickLinkPayload`
- `com.xtc.assistantapi.message.Payload`
- `com.xtc.assistantapi.message.PayloadConfig`
- `com.xtc.bigdata.collector.encapsulation.entity.event.MonitorURLEvent`
- `com.xtc.bigdata.common.utils.AbsAsyncBroadcastReceiver`
- `com.xtc.bigdata.common.utils.ExecutorProvider`
- `com.xtc.bigdata.monitor.anr.ANRMonitor`
- `com.xtc.bigdata.monitor.anr.LooperMonitor`
- `com.xtc.bigdata.monitor.performance.PerfMonitor`
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver`
- `com.xtc.bigdata.monitor.start.ActivityRecord`
- `com.xtc.bigdata.monitor.start.ActivityRecordPendingEvent`
- `com.xtc.bigdata.monitor.start.AppStartMonitor`
- `com.xtc.bigdata.monitor.start.StartMonitorConfig`
- `com.xtc.bigdata.monitor.start.db.StartRecord`
- `com.xtc.bigdata.monitor.start.db.StartRecordDao`
- `com.xtc.database.ormlite.DatabaseSyncUtils`
- `com.xtc.dns.bean.HttpDnsInfo`
- `com.xtc.dns.bean.HttpDnsPack`
- `com.xtc.dns.client.HttpDnsManager`
- `com.xtc.dns.client.resolver.CourseProviders`
- `com.xtc.dns.dnsp.provider.IDnsProvider`
- `com.xtc.dns.dnsp.provider.LocalDnsProvider`
- `com.xtc.dns.dnsp.provider.TencentHttpDnsProvider`

