# CODE_MAP · com.qx.wysappmarket

- 包名：`com.qx.wysappmarket`
- 版本：`3.6.1-CE` ｜ 应用名：WysAppMarket
- 源码目录：`apps/com.qx.wysappmarket/sources`
- java 文件数：4715

## 入口 / 组件
- **LAUNCHER Activity**：`com.qx.wysappmarket.presentation.MainActivity`

### activity（3）
- 导出：2，其中无权限保护：2
- `androidx.compose.ui.tooling.PreviewActivity` [exported]
- `com.qx.wysappmarket.presentation.CrashActivity`
- `com.qx.wysappmarket.presentation.MainActivity` [exported] actions=MAIN

### receiver（2）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.qx.wysappmarket.utils.InstallResultReceiver` actions=ACTION_INSTALL_COMMIT

### provider（3）
- 导出：1，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `rikka.shizuku.ShizukuProvider` [exported, perm=INTERACT_ACROSS_USERS_FULL]
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `defpackage`：4116
- `j$.util.stream`：261
- `com.qx.wysappmarket`：93
- `j$.util`：79
- `java.util.function`：36
- `j$.util.concurrent`：25
- `androidx.compose.runtime`：12
- `androidx.wear.ambient`：8
- `androidx.recyclerview.widget`：8
- `j$.util.function`：8
- `androidx.fragment.app`：7
- `android.support.v4`：3
- `androidx.wear.widget`：3
- `androidx.window.area`：3
- `androidx.window.reflection`：3
- `androidx.core.app`：3
- `androidx.compose.foundation`：3
- `rikka.shizuku`：3
- `android.view`：2
- `android.window`：2
- `androidx.graphics.path`：2
- `androidx.core.widget`：2
- `androidx.core.graphics`：2
- `androidx.versionedparcelable`：2
- `androidx.compose.ui`：2

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `androidx.wear.ambient.WearableControllerProvider`
- `com.qx.wysappmarket.utils.ApkInstaller`
- `com.qx.wysappmarket.utils.ApkInstaller$installApk$2`
- `com.qx.wysappmarket.utils.ApkInstallerKt`
- `com.qx.wysappmarket.utils.ApkInstallerKt$installApk$1`
- `com.qx.wysappmarket.utils.InstallMode`
- `com.qx.wysappmarket.utils.InstallResultReceiver`
- `com.qx.wysappmarket.utils.LoginResponse`
- `com.qx.wysappmarket.utils.NativeLib`
- `com.qx.wysappmarket.utils.UpdateInfo`
- `com.qx.wysappmarket.utils.UpdateTokenResponse`
- `com.qx.wysappmarket.utils.WysAPIKt$refreshUserTokens$1`
- `com.qx.wysappmarket.utils.WysApi$getLoginInfo$2`
- `com.qx.wysappmarket.utils.WysApi$updateUserStatus$2`
- `rikka.shizuku.ShizukuProvider`

