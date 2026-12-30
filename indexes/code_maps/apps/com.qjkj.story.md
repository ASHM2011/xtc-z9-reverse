# CODE_MAP · com.qjkj.story

- 包名：`com.qjkj.story`
- 版本：`4.2.2` ｜ 应用名：魔法互动故事
- 源码目录：`apps/com.qjkj.story/sources`
- java 文件数：2044

## 入口 / 组件
- **LAUNCHER Activity**：`com.qjkj.story.XTCAppActivity`

### activity（3）
- 导出：3，其中无权限保护：3
- `com.qjkj.story.LayerActivity` [exported]
- `com.qjkj.story.StoryBodyActivity` [exported]
- `com.qjkj.story.XTCAppActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.qjkj.story.StoryService`

### receiver（2）
- 导出：1，其中无权限保护：1
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.qjkj.story.StoryReceiver` [exported] actions=ACTION_SHUTDOWN,ACL_DISCONNECTED

## 包结构（Top 25）
- `com.badlogic.gdx`：594
- `com.bumptech.glide`：327
- `com.qjkj.story`：201
- `androidx.appcompat.widget`：74
- `com.google.gson`：69
- `androidx.core.view`：54
- `androidx.annotation`：53
- `com.esotericsoftware.spine`：52
- `androidx.recyclerview.widget`：43
- `okhttp3`：36
- `com.xtc.shareapi`：35
- `androidx.appcompat.view`：32
- `androidx.core.app`：31
- `androidx.lifecycle`：30
- `androidx.core.graphics`：29
- `okio`：28
- `androidx.fragment.app`：25
- `androidx.core.content`：22
- `androidx.appcompat.app`：18
- `androidx.core.os`：17
- `androidx.core.widget`：17
- `com.xtc.opendataapi`：15
- `okhttp3.internal.http2`：15
- `androidx.core.util`：12
- `com.xtc.payapi`：12

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.core.content.ContentProviderCompat`
- `androidx.core.content.FileProvider`
- `androidx.core.location.LocationManagerCompat`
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
- `com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader`
- `com.badlogic.gdx.assets.loaders.SynchronousAssetLoader`
- `com.badlogic.gdx.audio.AudioRecorder`
- `com.badlogic.gdx.graphics.Camera`
- `com.badlogic.gdx.graphics.OrthographicCamera`
- `com.badlogic.gdx.graphics.PerspectiveCamera`
- `com.badlogic.gdx.graphics.g3d.RenderableProvider`
- `com.badlogic.gdx.graphics.g3d.decals.CameraGroupStrategy`
- `com.badlogic.gdx.graphics.g3d.utils.BaseShaderProvider`
- `com.badlogic.gdx.graphics.g3d.utils.CameraInputController`
- `com.badlogic.gdx.graphics.g3d.utils.DefaultShaderProvider`
- `com.badlogic.gdx.graphics.g3d.utils.DepthShaderProvider`
- `com.badlogic.gdx.graphics.g3d.utils.FirstPersonCameraController`
- `com.badlogic.gdx.graphics.g3d.utils.ShaderProvider`
- `com.badlogic.gdx.graphics.g3d.utils.TextureProvider`
- `com.badlogic.gdx.input.NativeInputConfiguration`
- `com.badlogic.gdx.net.NetJavaServerSocketImpl`
- `com.badlogic.gdx.net.NetJavaSocketImpl`
- `com.badlogic.gdx.net.ServerSocket`
- `com.badlogic.gdx.net.ServerSocketHints`
- `com.badlogic.gdx.net.Socket`
- `com.badlogic.gdx.net.SocketHints`
- `com.badlogic.gdx.utils.Clipboard`
- `com.badlogic.gdx.utils.GdxNativesLoader`
- `com.badlogic.gdx.utils.async.AsyncExecutor`
- `com.badlogic.gdx.utils.async.AsyncResult`
- `com.badlogic.gdx.utils.async.AsyncTask`
- `com.bumptech.glide.load.resource.gif.GifBitmapProvider`
- `com.bumptech.glide.manager.ConnectivityMonitor`
- `com.bumptech.glide.manager.ConnectivityMonitorFactory`
- `com.bumptech.glide.manager.DefaultConnectivityMonitor`
- `com.bumptech.glide.manager.DefaultConnectivityMonitorFactory`
- `com.bumptech.glide.manager.NullConnectivityMonitor`
- `com.bumptech.glide.signature.AndroidResourceSignature`
- `com.bumptech.glide.signature.ApplicationVersionSignature`
- `com.bumptech.glide.signature.EmptySignature`
- `com.bumptech.glide.signature.MediaStoreSignature`
- `com.bumptech.glide.util.FixedPreloadSizeProvider`
- `com.bumptech.glide.util.ViewPreloadSizeProvider`
- `com.google.gson.internal.PreJava9DateFormatProvider`

