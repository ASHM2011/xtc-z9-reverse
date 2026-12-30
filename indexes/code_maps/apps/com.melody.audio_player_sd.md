# CODE_MAP · com.melody.audio_player_sd

- 包名：`com.melody.audio_player_sd`
- 版本：`3.1.9` ｜ 应用名：粤童年
- 源码目录：`apps/com.melody.audio_player_sd/sources`
- java 文件数：2334

## 入口 / 组件
- **LAUNCHER Activity**：`com.ryanheise.audioservice.AudioServiceActivity`

### activity（3）
- 导出：1，其中无权限保护：1
- `io.flutter.plugins.urllauncher.WebViewActivity`
- `com.yalantis.ucrop.UCropActivity`
- `com.ryanheise.audioservice.AudioServiceActivity` [exported] actions=MAIN

### service（1）
- 导出：1，其中无权限保护：1
- `com.ryanheise.audioservice.AudioService` [exported] actions=MediaBrowserService

### receiver（4）
- 导出：3，其中无权限保护：2
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `com.ryanheise.musicnotification.NotificationMusicReceiver` [exported]
- `com.ryanheise.audioservice.MediaButtonReceiver` [exported] actions=MEDIA_BUTTON

### provider（2）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `io.flutter.plugins.imagepicker.ImagePickerFileProvider`

## 包结构（Top 25）
- `g7`：86
- `k1`：58
- `k`：52
- `b4`：46
- `androidx.lifecycle`：43
- `m2`：38
- `g3`：37
- `h3`：37
- `l7`：36
- `androidx.media2.session`：35
- `b1`：35
- `e0`：34
- `k6`：33
- `androidx.fragment.app`：32
- `z1`：32
- `p1`：31
- `androidx.window.layout`：30
- `com.google.android`：30
- `m1`：29
- `o6`：29
- `o7`：29
- `org.chromium.support_lib_boundary`：27
- `o1`：26
- `x6`：23
- `y7`：21

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.media2.session.SessionToken`
- `androidx.media2.session.SessionTokenImplBase`
- `androidx.media2.session.SessionTokenImplBaseParcelizer`
- `androidx.media2.session.SessionTokenImplLegacy`
- `androidx.media2.session.SessionTokenImplLegacyParcelizer`
- `androidx.media2.session.SessionTokenParcelizer`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `androidx.webkit.WebViewClientCompat`
- `com.xtc.payapi.constants.PayConstant`
- `com.xtc.payapi.contact.IPayResponseCallback`
- `com.xtc.payapi.contact.SendPayMesToXTC`
- `com.xtc.payapi.paymanager.PayApiManager`
- `io.flutter.embedding.engine.FlutterJNI`
- `io.flutter.plugin.editing.ImeSyncDeferringInsetsCallback`
- `io.flutter.plugins.imagepicker.ImagePickerFileProvider`
- `io.flutter.plugins.urllauncher.WebViewActivity`
- `org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface`
- `org.chromium.support_lib_boundary.WebViewClientBoundaryInterface`
- `org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface`
- `org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface`
- `org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface`
- `org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface`

