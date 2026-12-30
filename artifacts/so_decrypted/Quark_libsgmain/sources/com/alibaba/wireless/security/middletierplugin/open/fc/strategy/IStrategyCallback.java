package com.alibaba.wireless.security.middletierplugin.open.fc.strategy;

import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.C0026;
import java.util.HashMap;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public interface IStrategyCallback {
    void onPreStrategy(long j, boolean z);

    void onStrategy(long j, C0026.EnumC0027 enumC0027, long j2, HashMap hashMap);
}
