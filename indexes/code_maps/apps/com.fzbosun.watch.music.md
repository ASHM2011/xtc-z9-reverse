# CODE_MAP · com.fzbosun.watch.music

- 包名：`com.fzbosun.watch.music`
- 版本：`3.6.4` ｜ 应用名：咪咕音乐
- 源码目录：`apps/com.fzbosun.watch.music/sources`
- java 文件数：4389

## 入口 / 组件
- **LAUNCHER Activity**：`com.watch.music.ui.activity.InitActivity`

### activity（25）
- 导出：1，其中无权限保护：1
- `pub.devrel.easypermissions.AppSettingsDialogHolderActivity`
- `com.blankj.utilcode.util.UtilsTransActivity`
- `com.blankj.utilcode.util.UtilsTransActivity4MainProcess`
- `com.watch.music.ui.activity.WxQrCodeActivity`
- `com.watch.music.ui.activity.LoginInfoActivity`
- `com.watch.music.ui.activity.OrderActivity`
- `com.watch.music.ui.activity.VoiceActivity`
- `com.watch.music.ui.activity.LocalActivity`
- `com.watch.music.ui.activity.NoCardActivity`
- `com.watch.music.ui.activity.NoNetActivity`
- `com.watch.music.ui.activity.QrCodeActivity`
- `com.watch.music.ui.activity.RecommendListActivity`
- `com.watch.music.ui.activity.SongListActivity`
- `com.watch.music.ui.activity.BangListActivity`
- `com.watch.music.ui.activity.ChartListActivity`
- `com.watch.music.ui.activity.WatchMainActivity`
- `com.watch.music.ui.activity.ProtocolActivity`
- `com.watch.music.ui.activity.SearchMusicActivity`
- `com.watch.music.ui.activity.ContactCusActivity`
- `com.watch.music.ui.activity.AboutQrcodeActivity`
- `com.watch.music.ui.activity.AboutActivity`
- `com.watch.music.ui.activity.SettingActivity`
- `com.watch.music.ui.activity.MyCollectActivity`
- `com.watch.music.ui.activity.MainActivity`
- `com.watch.music.ui.activity.InitActivity` [exported] actions=MAIN

### service（3）
- 导出：0，其中无权限保护：0
- `com.blankj.utilcode.util.MessengerUtils$ServerService` actions=messenger
- `com.rich.player.playservice.MediaPlayerService`
- `com.watch.music.service.MusicService`

### receiver（3）
- 导出：2，其中无权限保护：2
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.watch.music.service.NotificationMusicReceiver` [exported]
- `com.watch.music.service.ShutdownBroadcast` [exported] actions=ACTION_SHUTDOWN

### provider（4）
- 导出：0，其中无权限保护：0
- `androidx.lifecycle.ProcessLifecycleOwnerInitializer`
- `me.jessyan.autosize.InitProvider`
- `com.blankj.utilcode.util.UtilsFileProvider`
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `cz.msebera.android`：713
- `io.reactivex.internal`：633
- `com.google.android`：600
- `com.bumptech.glide`：249
- `com.rich.homeplatformlibrary`：248
- `com.facebook.stetho`：221
- `com.watch.music`：209
- `androidx.appcompat.widget`：72
- `com.google.gson`：69
- `com.rich.gson`：63
- `com.google.common`：62
- `kotlinx.coroutines`：58
- `com.litesuits.orm`：50
- `io.reactivex`：44
- `androidx.lifecycle`：43
- `com.blankj.utilcode`：38
- `com.chad.library`：37
- `com.loopj.android`：37
- `androidx.fragment.app`：35
- `okhttp3`：35
- `androidx.recyclerview.widget`：32
- `androidx.media`：30
- `b.e.g`：29
- `io.microshow.retrofitgo`：25
- `me.jessyan.autosize`：24

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `com.blankj.utilcode.util.UtilsFileProvider`
- `com.chad.library.adapter.base.diff.BaseQuickAdapterListUpdateCallback`
- `com.chad.library.adapter.base.provider.BaseItemProvider`
- `com.chad.library.adapter.base.util.ItemProviderException`
- `com.chad.library.adapter.base.util.ProviderDelegate`
- `com.facebook.stetho.DumperPluginsProvider`
- `com.facebook.stetho.InspectorModulesProvider`
- `com.facebook.stetho.dumpapp.DumpappHttpSocketLikeHandler`
- `com.facebook.stetho.dumpapp.DumpappSocketLikeHandler`
- `com.facebook.stetho.inspector.DevtoolsSocketHandler`
- `com.facebook.stetho.inspector.database.ContentProviderDatabaseDriver`
- `com.facebook.stetho.inspector.database.ContentProviderSchema`
- `com.facebook.stetho.inspector.database.DatabaseConnectionProvider`
- `com.facebook.stetho.inspector.database.DatabaseFilesProvider`
- `com.facebook.stetho.inspector.database.DefaultDatabaseConnectionProvider`
- `com.facebook.stetho.inspector.database.DefaultDatabaseFilesProvider`
- `com.facebook.stetho.inspector.elements.DescriptorProvider`
- `com.facebook.stetho.inspector.elements.DocumentProvider`
- `com.facebook.stetho.inspector.elements.DocumentProviderFactory`
- `com.facebook.stetho.inspector.elements.DocumentProviderListener`
- `com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider`
- `com.facebook.stetho.inspector.elements.android.AndroidDocumentProviderFactory`
- `com.facebook.stetho.inspector.elements.android.AndroidDocumentRoot`
- `com.facebook.stetho.inspector.elements.android.window.WindowRootViewCompactV16Impl`
- `com.facebook.stetho.inspector.elements.android.window.WindowRootViewCompactV18Impl`
- `com.facebook.stetho.inspector.elements.android.window.WindowRootViewCompactV19Impl`
- `com.facebook.stetho.inspector.elements.android.window.WindowRootViewCompat`
- `com.facebook.stetho.inspector.network.AsyncPrettyPrinter`
- `com.facebook.stetho.inspector.network.AsyncPrettyPrinterExecutorHolder`
- `com.facebook.stetho.inspector.network.AsyncPrettyPrinterFactory`
- `com.facebook.stetho.inspector.network.AsyncPrettyPrinterInitializer`
- `com.facebook.stetho.inspector.network.AsyncPrettyPrinterRegistry`
- `com.facebook.stetho.inspector.network.DownloadingAsyncPrettyPrinterFactory`
- `com.facebook.stetho.inspector.network.SimpleBinaryInspectorWebSocketFrame`
- `com.facebook.stetho.inspector.network.SimpleTextInspectorWebSocketFrame`
- `com.facebook.stetho.server.LazySocketHandler`
- `com.facebook.stetho.server.LocalSocketServer`
- `com.facebook.stetho.server.ProtocolDetectingSocketHandler`
- `com.facebook.stetho.server.SecureSocketHandler`
- `com.facebook.stetho.server.SocketHandler`
- `com.facebook.stetho.server.SocketHandlerFactory`
- `com.facebook.stetho.server.SocketLike`
- `com.facebook.stetho.server.SocketLikeHandler`
- `com.facebook.stetho.websocket.WebSocketHandler`
- `com.facebook.stetho.websocket.WebSocketSession`
- `com.google.android.exoplayer2.extractor.flv.TagPayloadReader`
- `com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand`
- `com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache`
- `com.google.android.exoplayer2.ui.WebViewSubtitleOutput`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.litesuits.orm.db.assit.Encrypt`
- `com.litesuits.orm.db.enums.AssignType`
- `com.loopj.android.http.AsyncHttpClient`
- `com.loopj.android.http.AsyncHttpRequest`
- `com.loopj.android.http.AsyncHttpResponseHandler`
- `com.loopj.android.http.DataAsyncHttpResponseHandler`
- `com.loopj.android.http.FileAsyncHttpResponseHandler`

