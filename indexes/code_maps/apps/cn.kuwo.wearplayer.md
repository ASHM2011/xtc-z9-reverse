# CODE_MAP · cn.kuwo.wearplayer

- 包名：`cn.kuwo.wearplayer`
- 版本：`2.4.7` ｜ 应用名：酷我音乐
- 源码目录：`apps/cn.kuwo.wearplayer/sources`
- java 文件数：2759

## 入口 / 组件
- **LAUNCHER Activity**：`cn.kuwo.wearplayer.ui.main.MainActivity`

### activity（34）
- 导出：3，其中无权限保护：3
- `cn.kuwo.wearplayer.ui.activity.LockShowActivity` [exported] actions=STARTAPP
- `cn.kuwo.wearplayer.ui.play.ReportActivity`
- `cn.kuwo.wearplayer.ui.activity.DialogActivity`
- `cn.kuwo.wearplayer.ui.activity.web.KwWebViewActivity`
- `cn.kuwo.wearplayer.voicesearch.SearchResultActivity`
- `cn.kuwo.wearplayer.ui.activity.ring.RingSetTipActivity`
- `cn.kuwo.wearplayer.ui.activity.ring.RingEditActivity`
- `cn.kuwo.wearplayer.ui.main.privacy.PrivacyAssortActivity`
- `cn.kuwo.wearplayer.ui.main.feedback.FeedbackActivity`
- `cn.kuwo.wearplayer.ui.activity.CustomPageActivity`
- `cn.kuwo.wearplayer.ui.play.AnchorRadioPlayListActivity`
- `cn.kuwo.wearplayer.ui.Album.AlbumListActivity`
- `cn.kuwo.wearplayer.ui.login.LoginActivity`
- `cn.kuwo.wearplayer.ui.activity.ConfirmActivity`
- `cn.kuwo.wearplayer.voicesearch.SearchActivity`
- `cn.kuwo.wearplayer.ui.activity.MusicListActivity`
- `cn.kuwo.wearplayer.ui.activity.QRPaymentActivity`
- `cn.kuwo.wearplayer.ui.member.MemberPriceActivity`
- `cn.kuwo.wearplayer.ui.activity.PersonalCenterActivity`
- `cn.kuwo.wearplayer.ui.activity.StatementActivity`
- `cn.kuwo.wearplayer.ui.activity.PayQrCodeActivity`
- `cn.kuwo.wearplayer.ui.activity.QRActivity`
- `cn.kuwo.wearplayer.ui.activity.PersonalDialogActivity`
- `cn.kuwo.wearplayer.ui.activity.AboutActivity`
- `cn.kuwo.wearplayer.ui.activity.SongListActivity`
- `cn.kuwo.wearplayer.ui.base.BaseActivity`
- `cn.kuwo.wearplayer.ui.activity.LocalMusicActivity`
- `cn.kuwo.wearplayer.ListenMusic.RecognizeMusicActivity`
- `cn.kuwo.wearplayer.ui.activity.TimeClockActivity`
- `cn.kuwo.wearplayer.ui.play.PlaySettingActivity` [exported]
- `cn.kuwo.wearplayer.ui.activity.AgreementQrActivity`
- `cn.kuwo.wearplayer.ui.activity.Agreement`
- `cn.kuwo.wearplayer.ui.play.PlayActivity`
- `cn.kuwo.wearplayer.ui.main.MainActivity` [exported] actions=MAIN,VIEW,VIEW

### service（1）
- 导出：1，其中无权限保护：1
- `cn.kuwo.service.MainService` [exported] actions=MainService

### receiver（4）
- 导出：3，其中无权限保护：3
- `com.xtc.system.music.notification.MusicNotificationReceiver`
- `cn.kuwo.unkeep.service.kwplayer.MediaButtonReceiver` [exported] actions=MEDIA_BUTTON
- `cn.kuwo.base.util.NetworkStateUtil` [exported] actions=CONNECTIVITY_CHANGE
- `cn.kuwo.mod.notification.NotificationReceiver` [exported] actions=pre,next,playing

### provider（2）
- 导出：1，其中无权限保护：1
- `cn.kuwo.wearplayer.fit.FitDimenInitProvider`
- `cn.kuwo.base.db.KuwoContentProvider` [exported]

## 包结构（Top 25）
- `com.bumptech.glide`：271
- `cn.kuwo.wearplayer`：191
- `com.airbnb.lottie`：169
- `com.tme.fireeye`：162
- `cn.kuwo.base`：136
- `com.google.android`：96
- `cn.kuwo.unkeep`：81
- `androidx.appcompat.widget`：70
- `kotlin.collections`：68
- `com.xtc.shareapi`：67
- `h.b.a`：65
- `com.google.gson`：63
- `kotlin.jvm.internal`：63
- `android.support.wearable`：54
- `cn.kuwo.mod`：54
- `com.ola.star`：46
- `kotlin.sequences`：46
- `kotlin.text`：44
- `com.ola.qmsp`：42
- `f.n`：39
- `f.f.k`：38
- `g.a.h`：38
- `g.a.f`：37
- `kotlin`：37
- `com.tencent.tmachine`：36

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.support.wearable.complications.ComplicationProviderInfo`
- `androidx.loader.content.ModernAsyncTask$Status`
- `cn.kuwo.base.bean.MusicPayInfo`
- `cn.kuwo.base.bean.online.OnlineRootInfo`
- `cn.kuwo.base.db.KuwoContentProvider`
- `cn.kuwo.base.log.sevicelevel.bean.LoginLog`
- `cn.kuwo.base.natives.NativeLibLoadHelper`
- `cn.kuwo.base.natives.NativeScannerFilter`
- `cn.kuwo.base.natives.NativeScannerInterface`
- `cn.kuwo.base.scanner.NativeScanner`
- `cn.kuwo.p2p.FileServerJNI`
- `cn.kuwo.player.KwToolJNI`
- `cn.kuwo.service.remote.kwplayer.PlayLogInfo`
- `cn.kuwo.unkeep.vip.charge.MusicChargeConstant$MusicChargePayLogType`
- `cn.kuwo.wearplayer.bean.PayCountInfo`
- `cn.kuwo.wearplayer.bean.PayIdInfo`
- `cn.kuwo.wearplayer.bean.PayInfo`
- `cn.kuwo.wearplayer.fit.FitDimenInitProvider`
- `cn.kuwo.wearplayer.ui.activity.PayQrCodeActivity`
- `cn.kuwo.wearplayer.ui.activity.web.KwWebViewActivity`
- `cn.kuwo.wearplayer.ui.login.LoginActivity`
- `com.chad.library.adapter.base.util.ItemProviderException`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.qq.wx.voice.recognizer.VoiceRecordState`
- `com.tencent.tmachine.trace.core.IProviderListener`
- `com.tencent.tmachine.trace.provider.IProvider`
- `com.tencent.tmachine.trace.provider.Provider`
- `com.tencent.tmachine.trace.provider.stacktrace.StackTraceMonitor`
- `com.tme.fireeye.crash.comm.crashrecord.CrashRecordBean`
- `com.tme.fireeye.crash.crashmodule.anr.SignalAnrTracer`
- `com.tme.fireeye.crash.crashmodule.jni.NativeCrashHandler`
- `com.tme.fireeye.crash.crashmodule.jni.NativeExceptionHandler`
- `com.tme.fireeye.crash.crashmodule.jni.NativeExceptionHandlerImp`
- `com.tme.fireeye.crash.export.eup.jni.NativeExceptionUpload`
- `com.tme.fireeye.crash.protocol.fireeye.ExceptionUpload`
- `com.tme.fireeye.crash.protocol.fireeye.ExceptionUploadPackage`
- `com.tme.fireeye.crash.protocol.fireeye.RqdSecurity`
- `com.tme.fireeye.lib.base.protocol.fireeye.PerformanceUpload`
- `com.tme.fireeye.lib.base.protocol.fireeye.PerformanceUploadPackage`
- `com.tme.fireeye.lib.base.protocol.fireeye.RqdSecurity`
- `com.tme.fireeye.lib.base.report.batch.CollectRecordDataRunnable`
- `com.tme.fireeye.lib.base.report.batch.StoreRecordDataRunnable`
- `com.tme.karaoke.lib_tme3a.RecordInfo`
- `com.xtc.payapi.constants.PayConstant`
- `com.xtc.payapi.contact.IPayResponseCallback`
- `com.xtc.payapi.contact.SendPayMesToXTC`
- `com.xtc.payapi.paymanager.PayApiManager`
- `kotlin.SynchronizedLazyImpl`
- `org.ijkplayer.annotations.AccessedByNative`
- `org.ijkplayer.annotations.CalledByNative`

