# CODE_MAP · com.solohsu.android.edxp.manager

- 包名：`com.solohsu.android.edxp.manager`
- 版本：`2.2.5` ｜ 应用名：EdXposed Installer
- 源码目录：`apps/com.solohsu.android.edxp.manager/sources`
- java 文件数：1428

## 入口 / 组件
- **LAUNCHER Activity**：`de.robv.android.xposed.installer.WelcomeActivitydvdandroid`, `de.robv.android.xposed.installer.WelcomeActivityhjmodi`, `de.robv.android.xposed.installer.WelcomeActivityrovo`, `de.robv.android.xposed.installer.WelcomeActivityrovoold`, `de.robv.android.xposed.installer.WelcomeActivitystaol`

### activity（7）
- 导出：3，其中无权限保护：3
- `de.robv.android.xposed.installer.installation.InstallationActivity`
- `de.robv.android.xposed.installer.ModulesBookmark`
- `de.robv.android.xposed.installer.AboutActivity`
- `de.robv.android.xposed.installer.SupportActivity`
- `de.robv.android.xposed.installer.SettingsActivity` [exported] actions=APPLICATION_PREFERENCES
- `de.robv.android.xposed.installer.DownloadDetailsActivity` [exported] actions=DOWNLOAD_DETAILS,VIEW,VIEW
- `de.robv.android.xposed.installer.WelcomeActivity` [exported] actions=MAIN

### activity-alias（5）
- 导出：5，其中无权限保护：5
- `de.robv.android.xposed.installer.WelcomeActivitydvdandroid` [exported] actions=MAIN
- `de.robv.android.xposed.installer.WelcomeActivityhjmodi` [exported] actions=MAIN
- `de.robv.android.xposed.installer.WelcomeActivityrovo` [exported] actions=MAIN
- `de.robv.android.xposed.installer.WelcomeActivityrovoold` [exported] actions=MAIN
- `de.robv.android.xposed.installer.WelcomeActivitystaol` [exported] actions=MAIN

### receiver（5）
- 导出：2，其中无权限保护：1
- `de.robv.android.xposed.installer.receivers.BootReceiver` [exported]
- `de.robv.android.xposed.installer.util.NotificationUtil$ApkReceiver`
- `de.robv.android.xposed.installer.util.NotificationUtil$RebootReceiver`
- `de.robv.android.xposed.installer.receivers.DownloadReceiver` [exported, perm=SEND_DOWNLOAD_COMPLETED_INTENTS] actions=DOWNLOAD_COMPLETE
- `de.robv.android.xposed.installer.receivers.PackageChangeReceiver` actions=PACKAGE_ADDED,PACKAGE_CHANGED,PACKAGE_REMOVED

### provider（1）
- 导出：0，其中无权限保护：0
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `com.annimon.stream`：186
- `com.google.android`：115
- `androidx.appcompat.widget`：74
- `com.google.gson`：69
- `androidx.transition`：59
- `de.robv.android`：57
- `androidx.core.view`：53
- `androidx.annotation`：52
- `androidx.recyclerview.widget`：38
- `com.squareup.picasso`：36
- `androidx.preference`：34
- `com.afollestad.materialdialogs`：33
- `androidx.appcompat.view`：32
- `android.support.v4`：30
- `androidx.lifecycle`：30
- `androidx.core.app`：29
- `androidx.constraintlayout.solver`：27
- `de.psdev.licensesdialog`：26
- `androidx.fragment.app`：25
- `androidx.core.graphics`：24
- `androidx.core.content`：21
- `androidx.media`：20
- `javax.annotation`：20
- `me.zhanghai.android`：19
- `androidx.appcompat.app`：18

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.appcompat.widget.ShareActionProvider`
- `androidx.asynclayoutinflater.view.AsyncLayoutInflater`
- `androidx.browser.customtabs.CustomTabsSessionToken`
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
- `androidx.media.VolumeProviderCompat`
- `androidx.media.VolumeProviderCompatApi21`
- `androidx.recyclerview.widget.AdapterListUpdateCallback`
- `androidx.recyclerview.widget.AsyncDifferConfig`
- `androidx.recyclerview.widget.AsyncListDiffer`
- `androidx.recyclerview.widget.AsyncListUtil`
- `androidx.recyclerview.widget.BatchingListUpdateCallback`
- `androidx.recyclerview.widget.ListUpdateCallback`
- `com.afollestad.materialdialogs.DialogInit`
- `com.afollestad.materialdialogs.internal.MDRootLayout`
- `com.google.gson.internal.PreJava9DateFormatProvider`
- `com.google.gson.reflect.TypeToken`
- `com.google.gson.stream.JsonToken`
- `com.topjohnwu.superuser.NoShellException`
- `com.topjohnwu.superuser.Shell`
- `com.topjohnwu.superuser.ShellUtils`
- `com.topjohnwu.superuser.internal.ShellImpl`
- `de.robv.android.xposed.installer.installation.AdvancedInstallerFragment`
- `de.robv.android.xposed.installer.installation.BaseAdvancedInstaller`
- `de.robv.android.xposed.installer.installation.InstallationActivity`
- `de.robv.android.xposed.installer.installation.StatusInstallerFragment`
- `de.robv.android.xposed.installer.util.InstallApkUtil`
- `de.robv.android.xposed.installer.util.InstallZipUtil`
- `de.robv.android.xposed.installer.util.RootUtil`
- `eu.chainfire.libsuperuser.Shell`
- `eu.chainfire.libsuperuser.ShellNotClosedException`
- `eu.chainfire.libsuperuser.ShellOnMainThreadException`
- `javax.annotation.CheckForSigned`
- `javax.annotation.Signed`

