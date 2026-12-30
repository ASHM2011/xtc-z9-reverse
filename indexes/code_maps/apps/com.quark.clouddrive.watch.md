# CODE_MAP · com.quark.clouddrive.watch

- 包名：`com.quark.clouddrive.watch`
- 版本：`1.2.0.28` ｜ 应用名：夸克网盘
- 源码目录：`apps/com.quark.clouddrive.watch/sources`
- java 文件数：7455

## 入口 / 组件
- **LAUNCHER Activity**：`com.quark.clouddrive.watch.MainActivity`

### activity（43）
- 导出：2，其中无权限保护：2
- `com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity` actions=BXIntentResult4323,BXIntentCreate4323,BXIntentLog4323
- `com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity` actions=BXIntentResult4323,BXIntentCreate4323,BXIntentLog4323
- `com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity` actions=BXIntentResult4323,BXIntentCreate4323,BXIntentLog4323
- `com.quark.clouddrive.watch.base.cms.test.CMSDataDetailActivity`
- `com.quark.clouddrive.watch.openid.xtc.XtcAuthProxyActivity` [exported]
- `com.quark.clouddrive.watch.member.ui.MemberPaymentQrActivity`
- `com.quark.clouddrive.watch.member.ui.MemberCenterActivity`
- `com.quark.clouddrive.watch.message.ui.MessageCenterActivity`
- `com.quark.clouddrive.watch.skin.ui.SkinDetailActivity`
- `com.quark.clouddrive.watch.skin.ui.SkinCenterActivity`
- `com.quark.clouddrive.watch.album.commonpreview.AlbumPreviewActivity`
- `com.quark.clouddrive.watch.album.AlbumActivity`
- `com.quark.clouddrive.watch.imageeditor.EditorResultActivity`
- `com.quark.clouddrive.watch.imageeditor.ImageEditorActivity`
- `com.quark.clouddrive.watch.imageeditor.EditorSourceActivity`
- `com.quark.clouddrive.watch.imagecreation.ui.result.ImageCreationResultActivity`
- `com.quark.clouddrive.watch.imagecreation.ui.loading.ImageCreationLoadingActivity`
- `com.quark.clouddrive.watch.imagecreation.ui.description.ImageCreationDescriptionActivity`
- `com.quark.clouddrive.watch.imagecreation.ui.style.ImageCreationStyleActivity`
- `com.quark.clouddrive.watch.imagecreation.ui.home.ImageCreationHomeActivity`
- `com.quark.clouddrive.watch.aieffect.production.view.AIImageResultActivity`
- `com.quark.clouddrive.watch.aieffect.production.view.AIProductionActivity`
- `com.quark.clouddrive.watch.aieffect.home.view.AICampaignActivity`
- `com.quark.clouddrive.watch.aieffect.home.view.AIEffectHomeActivity`
- `com.quark.clouddrive.watch.watchface.ui.WatchFaceListActivity`
- `com.quark.clouddrive.watch.watchface.ui.WatchFaceGuideActivity`
- `com.quark.clouddrive.watch.watchface.ui.WatchFaceMaterialPreviewActivity`
- `com.quark.clouddrive.watch.video.view.VideoPlayerActivity`
- `com.quark.clouddrive.watch.home.moments.ui.detail.MomentDetailActivity`
- `com.quark.clouddrive.watch.home.moments.ui.friend.FriendListActivity`
- `com.quark.clouddrive.watch.home.moments.ui.profile.MomentProfileActivity`
- `com.quark.clouddrive.watch.home.ui.HomeActivity`
- `com.quark.clouddrive.watch.profile.ui.QtzUseIntroActivity`
- `com.quark.clouddrive.watch.profile.ui.QtzAboutActivity`
- `com.quark.clouddrive.watch.profile.ui.QtzProfileActivity`
- `com.quark.clouddrive.watch.profile.ui.PushRemindActivity`
- `com.quark.clouddrive.watch.profile.ui.AboutActivity`
- `com.quark.clouddrive.watch.profile.ui.UseIntroActivity`
- `com.quark.clouddrive.watch.profile.ui.ProfileActivity`
- `com.quark.clouddrive.watch.account.login.ui.QtzLoginActivity`
- `com.quark.clouddrive.watch.account.login.ui.LoginActivity`
- `com.quark.clouddrive.watch.route.debug.RouteDebugActivity`
- `com.quark.clouddrive.watch.MainActivity` [exported] actions=MAIN,VIEW,VIEW

### service（1）
- 导出：0，其中无权限保护：0
- `com.alibaba.analytics.AnalyticsService`

### receiver（1）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE

### provider（2）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `com.quark.clouddrive.watch.utils.option.LifeRouterPotion`

## 包结构（Top 25）
- `com.quark.clouddrive`：1735
- `com.google.android`：291
- `kotlinx.coroutines.flow`：259
- `unet.org.chromium`：241
- `com.google.common`：188
- `com.uc.base`：175
- `com.bumptech.glide`：166
- `androidx.core.view`：154
- `com.UCMobile.Apollo`：120
- `kotlinx.serialization.internal`：106
- `kotlinx.coroutines`：101
- `androidx.appcompat.widget`：98
- `kotlinx.coroutines.channels`：94
- `com.alibaba.wireless`：92
- `androidx.lifecycle`：72
- `com.alibaba.fastjson`：71
- `kotlinx.serialization.json`：71
- `com.xtc.shareapi`：67
- `kotlin.collections`：66
- `androidx.transition`：63
- `com.ut.mini`：58
- `com.uc.platform`：57
- `kotlin.jvm.internal`：57
- `kotlin.sequences`：51
- `com.uc.sdk`：48

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.lifecycle.SavedStateHandlesProvider`
- `androidx.loader.content.ModernAsyncTask$Status`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `com.UCMobile.Apollo.NativeTaskRunner`
- `com.UCMobile.Apollo.download.NativeDownloaderImpl`
- `com.UCMobile.Apollo.text.PlayerPositionProvider`
- `com.UCMobile.Apollo.util.JavaForNative`
- `com.alibaba.analytics.core.selfmonitor.exception.AppMonitorException`
- `com.alibaba.analytics.core.sync.UploadLog`
- `com.alibaba.analytics.core.sync.UploadMode`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.mbg.unet.internal.ResolveProxyRequestJni`
- `com.alibaba.mbg.unet.internal.RmbManagerJni`
- `com.alibaba.mbg.unet.internal.RmbMessageJni`
- `com.alibaba.mbg.unet.internal.UNetCryptJni`
- `com.alibaba.mbg.unet.internal.UNetDiagnosticHandlerJni`
- `com.alibaba.mbg.unet.internal.UNetDiagnosticJni`
- `com.alibaba.mbg.unet.internal.UNetDiagnosticTaskJni`
- `com.alibaba.mbg.unet.internal.UNetJni`
- `com.alibaba.mbg.unet.internal.UNetNativeLibrary`
- `com.alibaba.mbg.unet.internal.UNetOssUploadTaskJni`
- `com.alibaba.mbg.unet.internal.UNetProxyResolverJni`
- `com.alibaba.mbg.unet.internal.UNetRequestJni`
- `com.alibaba.mbg.unet.internal.UNetRequestStatJni`
- `com.alibaba.mbg.unet.internal.UNetSettingsJni`
- `com.alibaba.mbg.unet.internal.UNetWebSocketJni`
- `com.alibaba.mbg.unet.internal.UpaasMessageJni`
- `com.alibaba.mbg.unet.internal.UploadDataSink`
- `com.alibaba.mbg.unet.internal.UploadDataStreamJni`
- `com.alibaba.wireless.security.framework.ApmMonitorAdapter`
- `com.alibaba.wireless.security.framework.SGApmMonitorManager`
- `com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge`
- `com.alibaba.wireless.security.open.SecurityGuardManager`
- `com.alibaba.wireless.security.open.SecurityGuardParamContext`
- `com.alibaba.wireless.security.open.atlasencrypt.IAtlasEncryptComponent`
- `com.alibaba.wireless.security.open.avmp.IAVMPSafeTokenComponent`
- `com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent`
- `com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptFastComponent`
- `com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin`
- `com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent`
- `com.alibaba.wireless.security.open.middletier.fc.ui.BXWVWebview`
- `com.alibaba.wireless.security.open.middletier.fc.ui.BXWebview`
- `com.alibaba.wireless.security.open.middletier.fc.ui.IBXWebview`
- `com.alibaba.wireless.security.open.safetoken.ISafeTokenComponent`
- `com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent`
- `com.alibaba.wireless.security.open.securesignature.SecureSignatureDefine`
- `com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent`
- `com.alibaba.wireless.security.open.securitybody.SecurityBodyDefine`
- `com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent`
- `com.alibaba.wireless.security.open.statickeyencrypt.IStaticKeyEncryptComponent`
- `com.efs.tracing.AndroidTracerProviderSetup`
- `com.efs.tracing.TracerProvider`
- `com.google.common.collect.Synchronized`
- `com.google.common.primitives.UnsignedLongs`
- `com.google.webp.libwebpJNI`
- `com.quark.clouddrive.watch.account.login.trace.LoginTraceReporter`

