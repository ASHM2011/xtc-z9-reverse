# CODE_MAP · com.magic.ball.sport.watch

- 包名：`com.magic.ball.sport.watch`
- 版本：`1.2.7` ｜ 应用名：小小运动家手表版
- 源码目录：`apps/com.magic.ball.sport.watch/sources`
- java 文件数：5055

## 入口 / 组件
- **LAUNCHER Activity**：`com.magic.ball.sport.watch.activity.SplashActivity`

### activity（16）
- 导出：2，其中无权限保护：2
- `com.magic.ball.sport.watch.activity.ComplaintsSuggestActivity`
- `com.magic.ball.sport.watch.activity.GetMedalActivity`
- `com.magic.ball.sport.watch.activity.GamePayWayActivity`
- `com.magic.ball.sport.watch.activity.GamePriceActivity`
- `com.magic.ball.sport.watch.activity.MedalListActivity`
- `com.magic.ball.sport.watch.activity.GameBoardActivity`
- `com.magic.ball.sport.watch.activity.StartGameActivity` [exported]
- `com.magic.ball.sport.watch.activity.GameRuleActivity`
- `com.magic.ball.sport.watch.activity.GameDetailActivity`
- `com.magic.ball.sport.watch.activity.ExitActivity`
- `com.magic.ball.sport.watch.activity.PrivacyWebActivity`
- `com.magic.ball.sport.watch.activity.PrivacyActivity`
- `com.magic.ball.sport.watch.activity.LoginActivity`
- `com.magic.ball.sport.watch.activity.WXLoginActivity`
- `com.magic.ball.sport.watch.activity.MainActivity`
- `com.magic.ball.sport.watch.activity.SplashActivity` [exported] actions=MAIN

### service（2）
- 导出：0，其中无权限保护：0
- `androidx.room.MultiInstanceInvalidationService`
- `com.magic.common.manager.mediaprojection.service.MediaProjectionService`

### provider（3）
- 导出：0，其中无权限保护：0
- `com.noober.background.BackgroundContentProvider`
- `androidx.lifecycle.ProcessLifecycleOwnerInitializer`
- `com.rousetime.android_startup.provider.StartupProvider`

## 包结构（Top 25）
- `kotlin.reflect.jvm`：796
- `com.alibaba.fastjson`：169
- `com.google.android`：169
- `com.umeng.analytics`：148
- `com.magic.ball`：125
- `com.umeng.commonsdk`：123
- `com.qmuiteam.qmui`：110
- `kotlin.collections`：97
- `kotlin`：96
- `com.tencent.bugly`：88
- `kotlin.jvm.internal`：83
- `androidx.appcompat.widget`：80
- `com.bumptech.glide`：69
- `com.xtc.shareapi`：67
- `u6`：61
- `com.alibaba.android`：55
- `kotlin.sequences`：53
- `com.airbnb.lottie`：52
- `com.magic.common`：48
- `androidx.fragment.app`：46
- `androidx.lifecycle`：46
- `android.support.v4`：41
- `com.noober.background`：41
- `kotlin.text`：41
- `h1`：33

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `android.net.ssl.SSLSockets`
- `android.security.NetworkSecurityPolicy`
- `androidx.core.content.FileProvider`
- `com.alibaba.android.arouter.facade.template.IProvider`
- `com.alibaba.android.arouter.facade.template.IProviderGroup`
- `com.alibaba.android.arouter.facade.template.IRouteRoot`
- `com.alibaba.android.arouter.routes.ARouter$$Group$$login`
- `com.alibaba.android.arouter.routes.ARouter$$Group$$pay`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$app`
- `com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$app`
- `com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi`
- `com.alibaba.fastjson.parser.JSONToken`
- `com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider`
- `com.alibaba.fastjson.serializer.ASMSerializerFactory`
- `com.alibaba.fastjson.support.jaxrs.FastJsonProvider`
- `com.google.gson.stream.JsonToken`
- `com.google.webp.libwebpJNI`
- `com.magic.ball.sport.watch.activity.GamePayWayActivity`
- `com.magic.ball.sport.watch.activity.GamePayWayActivity$createOrder$1`
- `com.magic.ball.sport.watch.activity.GamePayWayActivity$paySuccess$1`
- `com.magic.ball.sport.watch.activity.LoginActivity`
- `com.magic.ball.sport.watch.activity.LoginActivity$getTouristAccount$1`
- `com.magic.ball.sport.watch.activity.WXLoginActivity`
- `com.magic.ball.sport.watch.activity.WXLoginActivity$requestUserData$1`
- `com.magic.ball.sport.watch.databinding.ActivityGamePayWayBinding`
- `com.magic.ball.sport.watch.databinding.ActivityLoginBinding`
- `com.magic.ball.sport.watch.databinding.ActivityWxLoginBinding`
- `com.magic.ball.sport.watch.databinding.DialogPayAlertBinding`
- `com.magic.ball.sport.watch.dialog.PayAlertDialog`
- `com.magic.ball.sport.watch.http.request.GetTouristAccountRequest`
- `com.magic.ball.sport.watch.http.request.TouristLoginRequest`
- `com.magic.ball.sport.watch.http.request.UploadLogRequest`
- `com.magic.ball.sport.watch.instance.UserInstance$autoTouristLogin$2`
- `com.magic.ball.sport.watch.startup.base.BaseAsyncStartup`
- `com.magic.ball.sport.watch.startup.base.BaseSyncStartup`
- `com.magic.common.http.base.TokenBean`
- `com.magic.common.startup.AppStartupProviderConfig`
- `com.noober.background.BackgroundContentProvider`
- `com.qmuiteam.qmui.nestedScroll.QMUIContinuousNestedTopWebView`
- `com.qmuiteam.qmui.widget.dialog.QMUIBottomSheetRootLayout`
- `com.qmuiteam.qmui.widget.dialog.QMUIDialogRootLayout`
- `com.qmuiteam.qmui.widget.webview.QMUIWebView`
- `com.qmuiteam.qmui.widget.webview.QMUIWebViewContainer`
- `com.rousetime.android_startup.provider.StartupProvider`
- `com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler`
- `com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler`
- `com.tencent.mmkv.MMKVContentProvider`
- `com.tencent.vasdolly.common.apk.SignatureNotFoundException`
- `com.umeng.analytics.vshelper.PageNameMonitor`
- `com.umeng.ccg.ConfigUpdateListener`
- `com.xtc.payapi.constants.PayConstant`
- `com.xtc.payapi.contact.IPayResponseCallback`
- `com.xtc.payapi.contact.SendPayMesToXTC`
- `com.xtc.payapi.paymanager.PayApiManager`
- `kotlin.ExperimentalUnsignedTypes`
- `kotlin.StandardKt__SynchronizedKt`
- `kotlin.SynchronizedLazyImpl`
- `kotlin.UnsignedKt`
- `kotlin.jvm.JvmRecord`

