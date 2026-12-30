# CODE_MAP · com.xtc.virtualself

- 包名：`com.xtc.virtualself`
- 版本：`5.2.62.Develop_AW_VirtualSelf_J200_Gdd2e4a9_Da7848ed7` ｜ 应用名：我的形象
- 源码目录：`apps/com.xtc.virtualself/sources`
- java 文件数：6376

## 入口 / 组件
- **LAUNCHER Activity**：`com.xtc.virtualself.module.home.HomeActivity`

### activity（27）
- 导出：10，其中无权限保护：10
- `com.xtc.ui.widget.selfstart.SelfStartActivity`
- `com.xtc.ui.widget.privacy.PrivacyUriActivity`
- `com.xtc.architecture.mvp.PermissionListActivity`
- `com.xtc.collectcard.module.themecard.ThemeCardListActivity` [exported]
- `com.xtc.collectcard.module.friends.FriendsActivity` [exported]
- `com.xtc.collectcard.module.carddetail.CardDetailActivity`
- `com.xtc.collectcard.module.skillcard.SkillCardListActivity` [exported]
- `com.xtc.collectcard.module.herocard.HeroCardActivity` [exported]
- `com.xtc.character.dynamics.module.changevisual.view.activity.ChangeVisualActivity`
- `com.xtc.web.core.jump.JumpManager` [exported]
- `com.xtc.web.client.activity.WebViewActivity` [exported] actions=browser
- `com.xtc.virtualself.wight.WebViewActivity` [exported]
- `com.xtc.virtualself.module.cardwidget.SelectedBadgeActivity`
- `com.xtc.virtualself.module.preview.PreViewActivity`
- `com.xtc.virtualself.module.home.likerule.LikeRuleShowActivity`
- `com.xtc.virtualself.module.home.AboutVirtualSelfActivity`
- `com.xtc.virtualself.module.history.HistoryActivity`
- `com.xtc.virtualself.module.asset.AssetActivity`
- `com.xtc.virtualself.module.friend.FriendInfoActivity`
- `com.xtc.virtualself.module.share.ShareActivity` [exported]
- `com.xtc.virtualself.module.shake.host.HostActivity`
- `com.xtc.virtualself.module.shake.help.HelpActivity`
- `com.xtc.virtualself.module.gender.GenderActivity`
- `com.xtc.virtualself.module.friend.FriendListActivity`
- `com.xtc.virtualself.module.box.BoxActivity` [exported]
- `com.xtc.virtualself.module.costume.CostumeActivity`
- `com.xtc.virtualself.module.home.HomeActivity` [exported] actions=MAIN

### service（1）
- 导出：0，其中无权限保护：0
- `com.xtc.bigdata.collector.exception.CrashIntentService`

### receiver（4）
- 导出：3，其中无权限保护：3
- `com.xtc.bigdata.monitor.receiver.MonitorStartReceiver` [exported] actions=watchdogs,ACTION_CHANGE_REGION
- `com.xtc.xtcoco.CodeCoverageReceiver` [exported] actions=ec
- `com.xtc.virtualself.receiver.PersonalInfoChangeReceiver` [exported] actions=infochange
- `com.xtc.virtualself.receiver.ImReceiver` actions=data

### provider（4）
- 导出：3，其中无权限保护：3
- `com.xtc.dns.provider.HttpDnsContentProvider` [exported]
- `com.xtc.web.core.provider.JumpContentProvider` [exported]
- `android.support.v4.content.FileProvider`
- `com.xtc.virtualself.provider.VirtualCardWidgetProvider` [exported]

## 包结构（Top 25）
- `com.badlogic.gdx`：615
- `android.support.v4`：440
- `com.bumptech.glide`：290
- `com.xtc.ui`：262
- `com.xtc.virtualself`：251
- `kotlinx.coroutines.flow`：211
- `com.j256.ormlite`：179
- `android.support.v7`：177
- `com.alibaba.fastjson`：172
- `rx.internal.operators`：163
- `com.google.protobuf`：151
- `com.qiniu.android`：151
- `kotlinx.coroutines`：141
- `com.xtc.web`：135
- `org.conscrypt`：123
- `com.xtc.collectcard`：120
- `com.airbnb.lottie`：108
- `com.xtc.utils`：102
- `com.xtc.im`：100
- `kotlin.collections`：98
- `com.xtc.cardwidget`：97
- `kotlin`：94
- `kotlinx.coroutines.channels`：94
- `com.xtc.httplib`：93
- `com.xtc.bigdata`：92

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.support.v4.animation.AnimatorProvider`
- `android.support.v4.animation.AnimatorUpdateListenerCompat`
- `android.support.v4.animation.GingerbreadAnimatorCompatProvider`
- `android.support.v4.animation.HoneycombMr1AnimatorCompatProvider`
- `android.support.v4.app.BackStackRecord`
- `android.support.v4.content.AsyncTaskLoader`
- `android.support.v4.content.FileProvider`
- `android.support.v4.content.ModernAsyncTask`
- `android.support.v4.media.VolumeProviderCompat`
- `android.support.v4.media.VolumeProviderCompatApi21`
- `android.support.v4.net.DatagramSocketWrapper`
- `android.support.v4.os.AsyncTaskCompat`
- `android.support.v4.os.AsyncTaskCompatHoneycomb`
- `android.support.v4.os.CancellationSignal`
- `android.support.v4.os.CancellationSignalCompatJellybean`
- `android.support.v4.view.ActionProvider`
- `android.support.v4.view.AsyncLayoutInflater`
- `android.support.v4.view.ViewPropertyAnimatorUpdateListener`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompat`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatJellyBean`
- `android.support.v4.view.accessibility.AccessibilityNodeProviderCompatKitKat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompat`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatIcs`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatIcsMr1`
- `android.support.v4.view.accessibility.AccessibilityRecordCompatJellyBean`
- `android.support.v7.util.AsyncListUtil`
- `android.support.v7.util.BatchingListUpdateCallback`
- `android.support.v7.util.ListUpdateCallback`
- `android.support.v7.widget.ShareActionProvider`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader`
- `com.badlogic.gdx.assets.loaders.SynchronousAssetLoader`
- `com.badlogic.gdx.audio.AudioRecorder`
- `com.badlogic.gdx.backends.android.AndroidAudioRecorder`
- `com.badlogic.gdx.backends.android.AndroidClipboard`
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

