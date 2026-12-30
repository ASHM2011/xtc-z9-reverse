package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import android.content.res.Resources;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class ResourcesHook {
    private static boolean sInstalled;
    private static final String TAG = ResourcesHook.class.getSimpleName();
    private static List<ResourcesHook> sResourcesHooks = new ArrayList();

    protected abstract CharSequence getText(int i, CharSequence charSequence);

    public void install(Context context) {
        if (!sInstalled) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "install; getTextHook installed");
            sInstalled = true;
        }
        sResourcesHooks.add(this);
    }

    @HookReflectClass("android.content.res.Resources")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getText")
        @MethodParams({int.class})
        static Method getTextBackup;

        @MethodParams({int.class})
        @HookMethod("getText")
        public static CharSequence getTextHook(Resources thiz, int id) throws Throwable {
            CharSequence originalText = (CharSequence) Hooking.callInstanceOrigin(getTextBackup, thiz, new Object[]{Integer.valueOf(id)});
            for (ResourcesHook resourcesHook : ResourcesHook.sResourcesHooks) {
                CharSequence newText = resourcesHook.getText(id, originalText);
                if (newText != null) {
                    String str = ResourcesHook.TAG;
                    Log.i(str, "getTextHook; replaced resource text; id: " + id + ", resourceName: " + thiz.getResourceEntryName(id) + ", originalText: " + ((Object) originalText) + ", newText: " + ((Object) newText));
                    return newText;
                }
            }
            return originalText;
        }
    }
}
