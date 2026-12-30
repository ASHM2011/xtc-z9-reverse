# Artifacts / 产物说明

## 中文

- `unpacked/`：9 个商业壳 App 运行时脱壳得到的 18 个原始 DEX 文件，命名为 `<包名>__<序号>.dex`。
  - 360 加固 VIP：`cn.dictcn...oxford_learnerdict_17204`、`oxford_necdict_17001`、`com.changba.watch`、`com.leoman.poem`、`com.mygolbs.mybuswatch`
  - 腾讯乐固：`com.yuedong.sport`
  - 漫犀加固：`cn.dictcn...sw_gjcydcd_10011`、`swg_xdhycd_21004`、`swg_xhzd_21003`
  - 对应的明文 Java 已并入 `sources/` 的同一应用归档；脱壳脚本见 `../scripts/analysis/unpack_runtime.py`、`unpack_manxi.py`、`run_unpacked_jadx.py`。
- `so_decrypted/`：已解密/解包的 SO 容器与插件反编译结果：
  - `Quark_libsgmain/`：`com.quark.clouddrive.watch` 的 `libsgmain.so`（伪装为 SO 的 APK，插件 `com.alibaba.wireless.security.mainplugin` 6.7.250903，125 java）。
  - `AlipayGphone_libsgmain/`：`com.eg.android.AlipayGphone` 旧 `libsgmain.so`（同系列插件 6.4.163，54 java）。
  - `appsettings_natives_sec_blob/`：`ru.bluecat.android.xposed.mods.appsettings` 的 `assets/natives_sec_blob.dat`（AES-256-ECB 解密得到 DEX，331 java）。
- `logs.tar.zst`：184 个反编译/脱壳日志的压缩归档（解压：`tar --zstd -xf artifacts/logs.tar.zst`）。

SO 全量审计与运行时保护库清单见 `../docs/SO_AUDIT.md` 和 `../indexes/so_audit.tsv`。

## English

- `unpacked/`: 18 original DEX files runtime-unpacked from 9 commercial-packer apps (`<pkg>__<n>.dex`): 360 Jiagu VIP ×5, Tencent Legu ×1, Manxi ×3. Their decompiled Java is merged into the corresponding archives under `sources/`. Scripts: `../scripts/analysis/unpack_runtime.py`, `unpack_manxi.py`, `run_unpacked_jadx.py`.
- `so_decrypted/`: decrypted/unpacked SO containers and plugin decompilation:
  - `Quark_libsgmain/`: `com.quark.clouddrive.watch` `libsgmain.so` = APK plugin `com.alibaba.wireless.security.mainplugin` 6.7.250903 (125 Java).
  - `AlipayGphone_libsgmain/`: old `libsgmain.so` of `com.eg.android.AlipayGphone` (plugin 6.4.163, 54 Java).
  - `appsettings_natives_sec_blob/`: AES-256-ECB-decrypted DEX from `assets/natives_sec_blob.dat` of `ru.bluecat.android.xposed.mods.appsettings` (331 Java).
- `logs.tar.zst`: compressed archive of 184 decompilation/unpacking logs (`tar --zstd -xf artifacts/logs.tar.zst`).
