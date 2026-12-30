# CODE_MAP · com.haoduyoudu.DailyAccounts

- 包名：`com.haoduyoudu.DailyAccounts`
- 版本：`3.2.01.Develop_AW_DailyNotes_J28_Gb4b1105` ｜ 应用名：每日手帐
- 源码目录：`apps/com.haoduyoudu.DailyAccounts/sources`
- java 文件数：5670

## 入口 / 组件
- **LAUNCHER Activity**：`com.haoduyoudu.DailyAccounts.view.activities.MainActivity`

### activity（25）
- 导出：1，其中无权限保护：1
- `rx_activity_result2.HolderActivity`
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.haoduyoudu.DailyAccounts.view.activities.MainActivity` [exported] actions=MAIN
- `com.haoduyoudu.DailyAccounts.view.activities.NoteViewer`
- `com.haoduyoudu.DailyAccounts.view.activities.AboutActivity`
- `com.haoduyoudu.DailyAccounts.view.activities.ViewImage`
- `com.haoduyoudu.DailyAccounts.view.activities.PlayRecord`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteAddMedia`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteRecording`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteEditBody`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteChangeMood`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteChangeTemplate`
- `com.haoduyoudu.DailyAccounts.view.activities.DeleteSafeCheck`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteAddSticker`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteStickerChooser`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteOption`
- `com.haoduyoudu.DailyAccounts.view.activities.MoodCalendar`
- `com.haoduyoudu.DailyAccounts.view.activities.BackgroundChooser`
- `com.haoduyoudu.DailyAccounts.view.activities.SearchNote`
- `com.haoduyoudu.DailyAccounts.view.activities.ShowFindResult`
- `com.haoduyoudu.DailyAccounts.view.activities.AboutSoftware`
- `com.haoduyoudu.DailyAccounts.view.activities.FreeMakeNote`
- `com.haoduyoudu.DailyAccounts.view.activities.CongratulationsActivity`
- `com.haoduyoudu.DailyAccounts.view.activities.GuideActivity`

### service（1）
- 导出：0，其中无权限保护：0
- `androidx.room.MultiInstanceInvalidationService`

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`

## 包结构（Top 25）
- `io.reactivex.internal`：628
- `com.bumptech.glide`：307
- `androidx.core.view`：249
- `com.xtc.ui`：239
- `kotlinx.coroutines.flow`：231
- `androidx.core.app`：170
- `rx.internal.operators`：146
- `com.haoduyoudu.DailyAccounts`：144
- `kotlinx.coroutines`：142
- `androidx.core.graphics`：141
- `androidx.core.content`：118
- `androidx.constraintlayout.core`：108
- `androidx.appcompat.widget`：98
- `kotlin.collections`：97
- `kotlin`：96
- `kotlinx.coroutines.channels`：94
- `com.xtc.ultraframework`：93
- `com.tencent.bugly`：89
- `androidx.room`：84
- `kotlin.jvm.internal`：83
- `kotlin.io.path`：80
- `androidx.lifecycle`：74
- `com.google.gson`：73
- `rx.internal.util`：71
- `com.xtc.shareapi`：67

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.constraintlayout.core.parser.CLToken`
- `androidx.constraintlayout.motion.widget.DesignTool`
- `androidx.core.app.OnMultiWindowModeChangedProvider`
- `androidx.core.app.OnNewIntentProvider`
- `androidx.core.app.OnPictureInPictureModeChangedProvider`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.content.OnConfigurationChangedProvider`
- `androidx.core.content.OnTrimMemoryProvider`
- `androidx.core.location.LocationCompat`
- `androidx.core.location.LocationKt`
- `androidx.core.location.LocationListenerCompat`
- `androidx.core.location.LocationManagerCompat`
- `androidx.core.location.LocationRequestCompat`
- `androidx.core.net.DatagramSocketWrapper`
- `androidx.core.os.CancellationSignal`
- `androidx.core.provider.FontProvider`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.MenuProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.HasDefaultViewModelProviderFactory`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.lifecycle.ViewModelProvider`
- `androidx.lifecycle.ViewModelProviderGetKt`
- `androidx.loader.content.AsyncTaskLoader`
- `androidx.loader.content.ModernAsyncTask`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `androidx.room.EntityDeletionOrUpdateAdapter`
- `androidx.room.Update`
- `androidx.startup.InitializationProvider`
- `com.bumptech.glide.load.resource.gif.GifBitmapProvider`
- `com.bumptech.glide.manager.ConnectivityMonitor`
- `com.bumptech.glide.manager.ConnectivityMonitorFactory`
- `com.bumptech.glide.manager.DefaultConnectivityMonitor`
- `com.bumptech.glide.manager.DefaultConnectivityMonitorFactory`
- `com.bumptech.glide.manager.NullConnectivityMonitor`
- `com.bumptech.glide.signature.ApplicationVersionSignature`
- `com.bumptech.glide.signature.EmptySignature`
- `com.bumptech.glide.signature.MediaStoreSignature`
- `com.bumptech.glide.util.FixedPreloadSizeProvider`
- `com.bumptech.glide.util.ViewPreloadSizeProvider`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.haoduyoudu.DailyAccounts.databinding.ActivityNoteRecordingBinding`
- `com.haoduyoudu.DailyAccounts.databinding.ActivityPlayRecordBinding`
- `com.haoduyoudu.DailyAccounts.databinding.NoteRecordItemBinding`
- `com.haoduyoudu.DailyAccounts.utils.AudioRecordManager`
- `com.haoduyoudu.DailyAccounts.view.activities.NoteRecording`
- `com.haoduyoudu.DailyAccounts.view.activities.PlayRecord`

