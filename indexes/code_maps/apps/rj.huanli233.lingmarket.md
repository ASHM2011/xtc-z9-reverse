# CODE_MAP · rj.huanli233.lingmarket

- 包名：`rj.huanli233.lingmarket`
- 版本：`2.1.7` ｜ 应用名：Ling Market
- 源码目录：`apps/rj.huanli233.lingmarket/sources`
- java 文件数：11964

## 入口 / 组件
- **LAUNCHER Activity**：`com.huanli233.lingmarket.MainActivity`

### activity（2）
- 导出：1，其中无权限保护：1
- `com.huanli233.lingmarket.ui.screens.PairingCodeInputActivity`
- `com.huanli233.lingmarket.MainActivity` [exported] actions=MAIN,VIEW

### service（7）
- 导出：0，其中无权限保护：0
- `org.acra.sender.JobSenderService` [perm=BIND_JOB_SERVICE]
- `org.acra.sender.LegacySenderService`
- `com.huanli233.lingmarket.data.install.ShizukuInstallService`
- `com.huanli233.lingmarket.data.adb.PairingOverlayService`
- `com.huanli233.lingmarket.data.adb.AdbConnectionService`
- `com.huanli233.lingmarket.data.upload.UploadService`
- `com.huanli233.lingmarket.data.download.BackgroundDownloadService`

### receiver（2）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE
- `com.huanli233.lingmarket.data.install.PackageInstallResultReceiver`

### provider（4）
- 导出：1，其中无权限保护：0
- `org.acra.attachment.AcraContentProvider`
- `androidx.startup.InitializationProvider`
- `rikka.shizuku.ShizukuProvider` [exported, perm=INTERACT_ACROSS_USERS_FULL]
- `androidx.core.content.FileProvider`

## 包结构（Top 25）
- `defpackage`：10172
- `com.huanli233.lingmarket`：626
- `j$.util.stream`：438
- `j$.util`：77
- `androidx.compose.foundation`：74
- `com.topjohnwu.superuser`：51
- `com.google.android`：45
- `j$.time`：43
- `j$.time.chrono`：42
- `androidx.compose.ui`：38
- `j$.time.format`：36
- `java.util.function`：36
- `j$.time.temporal`：32
- `j$.util.concurrent`：31
- `org.acra.collector`：22
- `org.acra.config`：16
- `androidx.appcompat.widget`：14
- `androidx.wear.compose`：14
- `org.acra.util`：12
- `org.acra.sender`：9
- `j$.time.zone`：9
- `j$.util.function`：9
- `org.acra.security`：8
- `org.acra`：6
- `org.acra.plugins`：6

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.compose.ui.layout.RulerProviderModifierElement`
- `androidx.core.content.FileProvider`
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `com.huanli233.lingmarket.data.install.PackageInstallResultReceiver`
- `com.huanli233.lingmarket.data.install.ShizukuInstallService`
- `com.huanli233.lingmarket.data.upload.UploadService`
- `com.huanli233.lingmarket.data.v3api.dto.V3AdminResetPasswordRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3AdminResetPasswordRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3AppScreenshotsResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3AppUpdateDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3AppUpdateDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3AppUploaderDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3AppUploaderDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3ChangePasswordRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3ChangePasswordRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3CommitUploadSessionRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3CommitUploadSessionRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3CommitUploadSessionResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3CreateUploadSessionResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3CreateUploadSessionResponseDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3ForgotPasswordRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3ForgotPasswordRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3ForgotPasswordResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3ForgotPasswordResponseDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3LoginRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3LoginRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3ResetPasswordRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3ResetPasswordRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3ResetPasswordResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3ResetPasswordResponseDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3ScreenshotDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3ScreenshotDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3SubmissionRecordDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3SubmissionRecordDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3SubmissionUploaderDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3SubmissionUploaderDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3UpdateCollectionRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UpdateProfileRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UpdateSessionVariantResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UpdateSessionVariantResponseDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3UpdateUserStatusRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UpdateUserStatusRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadAvatarResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadAvatarResponseDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadConflictDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadConflictDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadLeaderboardEntryDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadLeaderboardEntryDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadLeaderboardResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadSessionDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3UploadSessionDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3VerifyPasswordResetTokenRequestDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3VerifyPasswordResetTokenRequestDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.dto.V3VerifyPasswordResetTokenResponseDto`
- `com.huanli233.lingmarket.data.v3api.dto.V3VerifyPasswordResetTokenResponseDto$$serializer`
- `com.huanli233.lingmarket.data.v3api.feedback.V3AssignFeedbackRequest`
- `com.huanli233.lingmarket.data.v3api.feedback.V3AssignFeedbackRequest$$serializer`
- `com.huanli233.lingmarket.data.v3api.feedback.V3AssignedAdmin`

