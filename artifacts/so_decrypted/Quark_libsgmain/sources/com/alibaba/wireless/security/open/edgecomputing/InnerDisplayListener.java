package com.alibaba.wireless.security.open.edgecomputing;

import android.hardware.display.DisplayManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class InnerDisplayListener implements DisplayManager.DisplayListener {
    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
        try {
            C0064.m198().doCommand(13813, new Object[]{Integer.valueOf(i), 1});
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        try {
            C0064.m198().doCommand(13813, new Object[]{Integer.valueOf(i), 3});
        } catch (Exception unused) {
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
        try {
            C0064.m198().doCommand(13813, new Object[]{Integer.valueOf(i), 2});
        } catch (Exception unused) {
        }
    }
}
