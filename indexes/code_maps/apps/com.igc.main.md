# CODE_MAP · com.igc.main

- 包名：`com.igc.main`
- 版本：`2.5.1` ｜ 应用名：少年得到
- 源码目录：`apps/com.igc.main/sources`
- java 文件数：6110

## 入口 / 组件
- **LAUNCHER Activity**：`com.igc.main.SplashActivity`

### activity（10）
- 导出：1，其中无权限保护：1
- `com.blankj.utilcode.util.PermissionUtils$PermissionActivity`
- `com.igc.base.web.H5Activity`
- `com.igc.base.wrapperfragment.FragmentWrappedLaunchModeActivity`
- `com.igc.payment.KnowledgePaySuccessActivity`
- `com.igc.payment.KnowledgeVipPurchaseActivity`
- `com.igc.health.HealthSystemActivity` actions=ENTER
- `com.igc.base.wrapperfragment.FragmentWrappedActivity`
- `com.igc.main.SplashActivity` [exported] actions=VIEW,MAIN
- `com.igc.common.DevActivity`
- `com.igc.main.MainActivity`

### service（1）
- 导出：0，其中无权限保护：0
- `com.igc.player.model.manager.PlayerManagerService`

### receiver（2）
- 导出：0，其中无权限保护：0
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.igc.player.notification.NotificationReceiver` actions=action_play,action_previous,action_next

### provider（4）
- 导出：0，其中无权限保护：0
- `androidx.lifecycle.ProcessLifecycleOwnerInitializer`
- `androidx.core.content.FileProvider4Util`
- `me.jessyan.autosize.InitProvider`
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `kotlin.reflect.jvm`：1160
- `io.reactivex.internal`：406
- `com.google.common`：306
- `d.c.a`：229
- `d.h.b`：173
- `com.umeng.analytics`：148
- `org.jetbrains.anko`：146
- `com.igc.base`：136
- `kotlinx.coroutines.flow`：132
- `com.umeng.commonsdk`：123
- `d.i.a`：108
- `kotlinx.coroutines.channels`：102
- `com.tencent.bugly`：88
- `e.a.z`：77
- `g.a`：76
- `g.a.a2`：76
- `androidx.appcompat.widget`：71
- `com.google.gson`：69
- `androidx.annotation`：60
- `androidx.transition`：59
- `d.h.a`：59
- `androidx.core.view`：53
- `com.igc.common`：43
- `androidx.core.graphics`：40
- `androidx.recyclerview.widget`：38

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
- `androidx.core.content.FileProvider`
- `androidx.core.content.FileProvider4Util`
- `androidx.core.location.LocationKt`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviders`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `com.google.common.collect.Synchronized$SynchronizedAsMap`
- `com.google.common.collect.Synchronized$SynchronizedAsMapEntries`
- `com.google.common.collect.Synchronized$SynchronizedAsMapValues`
- `com.google.common.collect.Synchronized$SynchronizedBiMap`
- `com.google.common.collect.Synchronized$SynchronizedCollection`
- `com.google.common.collect.Synchronized$SynchronizedDeque`
- `com.google.common.collect.Synchronized$SynchronizedEntry`
- `com.google.common.collect.Synchronized$SynchronizedList`
- `com.google.common.collect.Synchronized$SynchronizedListMultimap`
- `com.google.common.collect.Synchronized$SynchronizedMap`
- `com.google.common.collect.Synchronized$SynchronizedMultimap`
- `com.google.common.collect.Synchronized$SynchronizedMultiset`
- `com.google.common.collect.Synchronized$SynchronizedNavigableMap`
- `com.google.common.collect.Synchronized$SynchronizedNavigableSet`
- `com.google.common.collect.Synchronized$SynchronizedObject`
- `com.google.common.collect.Synchronized$SynchronizedQueue`
- `com.google.common.collect.Synchronized$SynchronizedRandomAccessList`
- `com.google.common.collect.Synchronized$SynchronizedSet`
- `com.google.common.collect.Synchronized$SynchronizedSetMultimap`
- `com.google.common.collect.Synchronized$SynchronizedSortedMap`
- `com.google.common.collect.Synchronized$SynchronizedSortedSet`
- `com.google.common.collect.Synchronized$SynchronizedSortedSetMultimap`
- `com.google.common.collect.Synchronized$SynchronizedTable`
- `com.google.common.primitives.SignedBytes$LexicographicalComparator`
- `com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator`
- `com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator`
- `com.google.common.primitives.UnsignedInteger`
- `com.google.common.primitives.UnsignedInts$LexicographicalComparator`
- `com.google.common.primitives.UnsignedLong`
- `com.google.common.primitives.UnsignedLongs$LexicographicalComparator`
- `com.google.common.reflect.TypeToken`
- `com.google.errorprone.annotations.NoAllocation`
- `com.google.errorprone.annotations.SuppressPackageLocation`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.igc.base.network.websocket.SocketBean`
- `com.igc.base.network.websocket.SocketBeanKt`

