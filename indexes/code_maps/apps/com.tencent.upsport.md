# CODE_MAP · com.tencent.upsport

- 包名：`com.tencent.upsport`
- 版本：`2.0.3` ｜ 应用名：鹅伴运动
- 源码目录：`apps/com.tencent.upsport/sources`
- java 文件数：4857

## 入口 / 组件
- **LAUNCHER Activity**：`com.tencent.upsport.MainActivity`

### activity（6）
- 导出：1，其中无权限保护：1
- `com.tencent.upsport.gui.DialogContainerActivity`
- `com.tencent.upsport.gui.NoExitAnimActivity`
- `com.tencent.upsport.gui.NoSwipeToDismissActivity`
- `com.tencent.upsport.gui.ContainerActivity`
- `com.tencent.upsport.AuthorizeActivity`
- `com.tencent.upsport.MainActivity` [exported] actions=MAIN

### receiver（1）
- 导出：1，其中无权限保护：0
- `androidx.profileinstaller.ProfileInstallReceiver` [exported, perm=DUMP] actions=INSTALL_PROFILE,SKIP_FILE,SAVE_PROFILE

### provider（2）
- 导出：0，其中无权限保护：0
- `androidx.startup.InitializationProvider`
- `com.tencent.upsport.InitProvider`

## 包结构（Top 25）
- `com.tencent.cos`：1459
- `com.tencent.upsport`：404
- `com.tencent.beacon`：188
- `com.tencent.qimei`：183
- `androidx.appcompat.widget`：163
- `com.tencent.qcloud`：101
- `i0`：88
- `a1`：80
- `com.google.android`：76
- `com.google.gson`：75
- `com.xtc.shareapi`：67
- `androidx.fragment.app`：64
- `g4`：60
- `com.bumptech.glide`：57
- `f6`：54
- `androidx.lifecycle`：53
- `d`：50
- `v6`：50
- `v1`：37
- `r1`：36
- `g1`：35
- `i`：35
- `y1`：33
- `m6`：32
- `androidx.emoji2.text`：30

## 关注类（按名字命中支付/安全/上传/安装/连接等关键词，前 60）
- `androidx.profileinstaller.ProfileInstallReceiver`
- `androidx.profileinstaller.ProfileInstallerInitializer`
- `androidx.startup.InitializationProvider`
- `com.google.webp.libwebpJNI`
- `com.tencent.beacon.pack.EventRecordV2`
- `com.tencent.beacon.pack.SocketRequestPackage`
- `com.tencent.beacon.pack.SocketResponsePackage`
- `com.tencent.beacon.upload.UploadHandleListener`
- `com.tencent.cos.xml.common.ServerEncryptType`
- `com.tencent.cos.xml.crypto.EncryptionMaterials`
- `com.tencent.cos.xml.crypto.EncryptionMaterialsAccessor`
- `com.tencent.cos.xml.crypto.EncryptionMaterialsFactory`
- `com.tencent.cos.xml.crypto.EncryptionMaterialsProvider`
- `com.tencent.cos.xml.crypto.JceEncryptionConstants`
- `com.tencent.cos.xml.crypto.KMSEncryptionMaterials`
- `com.tencent.cos.xml.crypto.KMSEncryptionMaterialsProvider`
- `com.tencent.cos.xml.crypto.MaterialsDescriptionProvider`
- `com.tencent.cos.xml.crypto.MultipartUploadCryptoContext`
- `com.tencent.cos.xml.crypto.StaticEncryptionMaterialsProvider`
- `com.tencent.cos.xml.model.PresignedUrlRequest`
- `com.tencent.cos.xml.model.bucket.GetBucketLocationRequest`
- `com.tencent.cos.xml.model.bucket.GetBucketLocationResult`
- `com.tencent.cos.xml.model.bucket.ListMultiUploadsRequest`
- `com.tencent.cos.xml.model.bucket.ListMultiUploadsResult`
- `com.tencent.cos.xml.model.ci.ImageUploadRequest`
- `com.tencent.cos.xml.model.ci.ImageUploadResult`
- `com.tencent.cos.xml.model.ci.PicOperationProvider`
- `com.tencent.cos.xml.model.ci.QRCodeUploadRequest`
- `com.tencent.cos.xml.model.ci.QRCodeUploadResult`
- `com.tencent.cos.xml.model.ci.QRCodeUploadResult$PicUploadResult$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.QRCodeUploadResult$QrPicObject$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.AIBodyRecognitionResponse$AIBodyRecognitionLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.AIDetectCarResponse$AIDetectCarResponseCarLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.AIDetectCarResponse$AIDetectCarResponsePlateLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.AIDetectPetResponse$AIDetectPetResponseLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.AILicenseRecResponse$AILicenseRecResponseLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.PostVideoTargetRecResponse$PostVideoTargetRecResponseLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.RecognitionQRcodeResponse$RecognitionQRcodeResponseCodeLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.RecognizeLogoResponse$RecognizeLogoResponseLocation$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueue`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueue$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueueRequest`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueueResponse`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueueResponse$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueueResponse$UpdateAIQueueResponseQueue$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAIQueueResult`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueue`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueue$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueueRequest`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueueResponse`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueueResponse$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueueResponse$UpdateAsrQueueResponseQueue$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateAsrQueueResult`
- `com.tencent.cos.xml.model.ci.ai.UpdateNoiseReductionTemplete`
- `com.tencent.cos.xml.model.ci.ai.UpdateNoiseReductionTemplete$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateNoiseReductionTempleteRequest`
- `com.tencent.cos.xml.model.ci.ai.UpdateNoiseReductionTempleteResponse`
- `com.tencent.cos.xml.model.ci.ai.UpdateNoiseReductionTempleteResponse$$XmlAdapter`
- `com.tencent.cos.xml.model.ci.ai.UpdateNoiseReductionTempleteResult`
- `com.tencent.cos.xml.model.ci.ai.UpdateSpeechRecognitionTemplete`

