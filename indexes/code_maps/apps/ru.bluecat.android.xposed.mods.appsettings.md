# CODE_MAP · ru.bluecat.android.xposed.mods.appsettings

- 包名：`ru.bluecat.android.xposed.mods.appsettings`
- 版本：`1.5.1` ｜ 应用名：App Settings Reborn
- 源码目录：`apps/ru.bluecat.android.xposed.mods.appsettings/sources`
- java 文件数：921

## 入口 / 组件
- **LAUNCHER Activity**：`ru.bluecat.android.xposed.mods.appsettings.ui.MainActivity`

### activity（5）
- 导出：2，其中无权限保护：2
- `com.applisto.appcloner.classes.FakeCamera$FakeCameraActivity`
- `com.applisto.appcloner.classes.DefaultProvider$MyActivity` [exported]
- `ru.bluecat.android.xposed.mods.appsettings.ui.BackupActivity`
- `ru.bluecat.android.xposed.mods.appsettings.ui.ApplicationsActivity`
- `ru.bluecat.android.xposed.mods.appsettings.ui.MainActivity` [exported] actions=MAIN

### service（1）
- 导出：1，其中无权限保护：1
- `com.applisto.appcloner.service.RemoteService` [exported]

### receiver（3）
- 导出：2，其中无权限保护：2
- `com.applisto.appcloner.classes.DisableClipboardAccess$ClearClipboardReceiver`
- `com.applisto.appcloner.classes.FakeCamera$FakeCameraReceiver` [exported] actions=FAKE_CAMERA_SELECT_CAMERA_PICTURE,FAKE_CAMERA_ROTATE_CLOCKWISE,FAKE_CAMERA_ROTATE_ANTI_CLOCKWISE
- `com.applisto.appcloner.classes.DefaultProvider$DefaultReceiver` [exported]

### provider（1）
- 导出：1，其中无权限保护：1
- `com.applisto.appcloner.classes.DefaultProvider` [exported]

## 包结构（Top 25）
- `com.google.android`：164
- `com.applisto.appcloner`：97
- `androidx.appcompat.widget`：72
- `io.reactivex.rxjava3`：58
- `androidx.core.view`：39
- `androidx.transition`：39
- `androidx.constraintlayout.solver`：34
- `androidx.fragment.app`：32
- `androidx.appcompat.view`：31
- `com.swift.sandhook`：28
- `androidx.lifecycle`：27
- `androidx.core.graphics`：22
- `androidx.recyclerview.widget`：20
- `com.topjohnwu.superuser`：19
- `androidx.appcompat.app`：17
- `ru.bluecat.android`：15
- `androidx.core.widget`：14
- `androidx.constraintlayout.widget`：13
- `androidx.appcompat`：10
- `androidx.core.app`：10
- `androidx.core.content`：9
- `androidx.cardview.widget`：8
- `androidx.collection`：8
- `androidx.vectordrawable.graphics`：8
- `androidx.core.provider`：7

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.os.CancellationSignal`
- `androidx.core.provider.FontProvider`
- `androidx.core.view.ActionProvider`
- `androidx.core.view.ViewPropertyAnimatorUpdateListener`
- `androidx.core.view.accessibility.AccessibilityNodeProviderCompat`
- `androidx.core.view.accessibility.AccessibilityRecordCompat`
- `androidx.fragment.app.BackStackRecord`
- `androidx.lifecycle.ViewModelProvider`
- `com.applisto.appcloner.classes.AppClonerNative`
- `com.applisto.appcloner.classes.ClearCacheOnExitProvider`
- `com.applisto.appcloner.classes.DefaultFontProvider`
- `com.applisto.appcloner.classes.DefaultProvider`
- `com.applisto.appcloner.classes.DisableCameras`
- `com.applisto.appcloner.classes.DisableClipboardAccess`
- `com.applisto.appcloner.classes.FacebookLoginBehavior`
- `com.applisto.appcloner.classes.FacebookMessengerProvider`
- `com.applisto.appcloner.classes.FakeCamera`
- `com.applisto.appcloner.classes.FileAccessMonitor`
- `com.applisto.appcloner.classes.MyControlsProviderService`
- `com.applisto.appcloner.classes.PasswordActivity`
- `com.applisto.appcloner.classes.PasswordActivity2`
- `com.applisto.appcloner.classes.PasswordActivity3`
- `com.applisto.appcloner.classes.PasswordActivity4`
- `com.applisto.appcloner.classes.PasswordActivity5`
- `com.applisto.appcloner.classes.PasswordProtectApp`
- `com.applisto.appcloner.classes.Signatures`
- `com.applisto.appcloner.classes.util.activity.AbstractContentProvider`
- `com.google.android.material.elevation.ElevationOverlayProvider`
- `com.google.android.material.shape.ShapeAppearancePathProvider`
- `com.google.android.material.textfield.PasswordToggleEndIconDelegate`
- `com.swift.sandhook.annotation.HookMethodBackup`
- `com.topjohnwu.superuser.NoShellException`
- `com.topjohnwu.superuser.Shell`
- `com.topjohnwu.superuser.ShellUtils`
- `com.topjohnwu.superuser.internal.MainShell`
- `com.topjohnwu.superuser.internal.ShellImpl`
- `com.topjohnwu.superuser.internal.ShellInputSource`
- `com.topjohnwu.superuser.internal.ShellTerminatedException`
- `ru.bluecat.android.xposed.mods.appsettings.ui.BackupActivity`

