# CODE_MAP · com.huanli233.systemplus

- 包名：`com.huanli233.systemplus`
- 版本：`3.3.2` ｜ 应用名：SystemPlus
- 源码目录：`apps/com.huanli233.systemplus/sources`
- java 文件数：3351

## 入口 / 组件
- **LAUNCHER Activity**：`com.huanli233.systemplus.SettingsActivity`

### activity（11）
- 导出：3，其中无权限保护：3
- `com.journeyapps.barcodescanner.CaptureActivity`
- `com.huanli233.systemplus.SettingsActivity` [exported] actions=MAIN
- `com.huanli233.systemplus.AppListActivity`
- `com.huanli233.systemplus.NoticeActivity`
- `com.huanli233.systemplus.UpdateActivity` [exported]
- `com.huanli233.systemplus.QrCodeScannerActivity`
- `com.huanli233.systemplus.NoticeInfoActivity`
- `com.huanli233.systemplus.UnlockActivity`
- `com.xtc.i3launcher.module.home.view.activity.HomeActivity` [exported]
- `com.huanli233.systemplus.ActiveSelfActivity`
- `com.huanli233.systemplus.ActiveModuleActivity`

### receiver（1）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE

### provider（3）
- 导出：0，其中无权限保护：0
- `me.jessyan.autosize.InitProvider`
- `androidx.startup.InitializationProvider`
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `com.google.android`：444
- `com.google.zxing`：245
- `androidx.appcompat.widget`：170
- `kotlinx.coroutines.flow`：148
- `androidx.recyclerview.widget`：109
- `androidx.core.view`：99
- `androidx.fragment.app`：99
- `androidx.lifecycle`：61
- `ci`：57
- `androidx.appcompat.app`：56
- `androidx.preference`：56
- `androidx.transition`：56
- `com.huanli233.systemplus`：47
- `kotlin.jvm.internal`：42
- `androidx.activity`：41
- `androidx.media`：41
- `p`：37
- `androidx.appcompat.view`：36
- `androidx.databinding`：36
- `androidx.constraintlayout.widget`：35
- `android.support.v4`：32
- `androidx.constraintlayout.core`：32
- `cv`：28
- `androidx.window.layout`：27
- `com.google.errorprone`：26

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.core.content.FileProvider`
- `androidx.fragment.app.BackStackRecordState`
- `androidx.loader.content.ModernAsyncTask$Status`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `com.google.android.material.color.utilities.PointProvider`
- `com.google.android.material.color.utilities.PointProviderLab`
- `com.google.android.material.elevation.ElevationOverlayProvider`
- `com.google.android.material.internal.FadeThroughUpdateListener`
- `com.google.android.material.internal.MultiViewUpdateListener`
- `com.google.android.material.progressindicator.AnimatorDurationScaleProvider`
- `com.google.android.material.shape.ShapeAppearancePathProvider`
- `com.google.android.material.textfield.PasswordToggleEndIconDelegate`
- `com.google.android.material.transition.FadeProvider`
- `com.google.android.material.transition.FadeThroughProvider`
- `com.google.android.material.transition.ScaleProvider`
- `com.google.android.material.transition.SlideDistanceProvider`
- `com.google.android.material.transition.VisibilityAnimatorProvider`
- `com.google.android.material.transition.platform.FadeProvider`
- `com.google.android.material.transition.platform.FadeThroughProvider`
- `com.google.android.material.transition.platform.ScaleProvider`
- `com.google.android.material.transition.platform.SlideDistanceProvider`
- `com.google.android.material.transition.platform.VisibilityAnimatorProvider`
- `com.google.errorprone.annotations.NoAllocation`
- `com.google.errorprone.annotations.SuppressPackageLocation`
- `com.google.zxing.aztec.encoder.BinaryShiftToken`
- `com.google.zxing.aztec.encoder.SimpleToken`
- `com.google.zxing.aztec.encoder.Token`
- `com.google.zxing.client.android.camera.open.OpenCameraInterface`
- `com.google.zxing.client.result.SMSMMSResultParser`
- `com.google.zxing.client.result.SMSParsedResult`
- `com.google.zxing.client.result.SMSTOMMSTOResultParser`
- `com.huanli233.systemplus.UpdateActivity`
- `com.journeyapps.barcodescanner.CameraPreview`
- `com.journeyapps.barcodescanner.camera.CameraSettings$FocusMode`
- `me.jessyan.autosize.InitProvider`

