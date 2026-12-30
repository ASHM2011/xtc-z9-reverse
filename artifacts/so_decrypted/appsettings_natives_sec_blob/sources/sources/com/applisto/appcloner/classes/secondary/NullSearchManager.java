package com.applisto.appcloner.classes.secondary;

import android.app.SearchManager;
import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.GenericProxy;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class NullSearchManager {
    private static final String TAG = NullSearchManager.class.getSimpleName();

    public void init(Context context) {
        Log.i(TAG, "init; ");
        try {
            SearchManager searchManager = (SearchManager) context.getSystemService("search");
            new GenericProxy() { // from class: com.applisto.appcloner.classes.secondary.NullSearchManager.1
                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy
                protected Class<?>[] getInterfaces() {
                    try {
                        return new Class[]{Class.forName("android.app.ISearchManager")};
                    } catch (ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                }

                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) {
                    String str = NullSearchManager.TAG;
                    Log.i(str, "invoke; method: " + method);
                    return null;
                }
            }.installMemberField(searchManager, "mService");
            Log.i(TAG, "init; NullSearchManager installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
