# CODE_MAP · com.topjohnwu.magisk

- 包名：`com.topjohnwu.magisk`
- 版本：`25.2` ｜ 应用名：Magisk
- 源码目录：`apps/com.topjohnwu.magisk/sources`
- java 文件数：2362

## 入口 / 组件
- **LAUNCHER Activity**：`com.topjohnwu.magisk.ui.MainActivity`

### activity（2）
- 导出：1，其中无权限保护：1
- `com.topjohnwu.magisk.ui.surequest.SuRequestActivity` actions=VIEW
- `com.topjohnwu.magisk.ui.MainActivity` [exported] actions=MAIN,APPLICATION_PREFERENCES

### service（2）
- 导出：0，其中无权限保护：0
- `com.topjohnwu.magisk.core.JobService` [perm=BIND_JOB_SERVICE]
- `com.topjohnwu.magisk.core.download.DownloadService`

### receiver（1）
- 导出：0，其中无权限保护：0
- `com.topjohnwu.magisk.core.Receiver` actions=LOCALE_CHANGED,UID_REMOVED,MY_PACKAGE_REPLACED

### provider（1）
- 导出：0，其中无权限保护：0
- `com.topjohnwu.magisk.core.Provider`

## 包结构（Top 25）
- `a`：2087
- `com.google.android`：71
- `androidx.recyclerview.widget`：34
- `com.topjohnwu.magisk`：29
- `androidx.lifecycle`：24
- `androidx.appcompat.widget`：18
- `androidx.fragment.app`：17
- `androidx.appcompat.view`：15
- `androidx.preference`：15
- `androidx.databinding`：10
- `androidx.constraintlayout.widget`：7
- `androidx.activity`：5
- `androidx.appcompat.app`：4
- `androidx.core.app`：3
- `androidx.viewpager2.adapter`：3
- `androidx.versionedparcelable`：2
- `androidx.core.graphics`：2
- `android.support.v4`：2
- `kotlinx.coroutines.android`：2
- `androidx.biometric`：1
- `androidx.preference.internal`：1
- `androidx.databinding.library`：1
- `androidx.emoji2.text`：1
- `androidx.core.widget`：1
- `androidx.activity.result`：1

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `a.DialogInterface$OnClickListenerC0519eT`
- `com.topjohnwu.magisk.core.Provider`
- `com.topjohnwu.magisk.core.model.UpdateInfo`
- `com.topjohnwu.magisk.core.model.UpdateInfoJsonAdapter`
- `com.topjohnwu.magisk.signing.SignBoot`
- `com.topjohnwu.magisk.ui.install.InstallFragment`

