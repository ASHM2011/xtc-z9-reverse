package com.applisto.appcloner.classes.secondary;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ChangeGoogleServiceFrameworkId {
    private static final String TAG = ChangeGoogleServiceFrameworkId.class.getSimpleName();
    private static final Uri URI = Uri.parse("content://com.google.android.gsf.gservices");
    private static String sId;

    public static void install(Context context, String changeMode, String customGoogleServiceFrameworkId, int identitySeed) {
        String str = TAG;
        Log.i(str, "install; changeMode: " + changeMode + ", customGoogleServiceFrameworkId: " + customGoogleServiceFrameworkId + ", identitySeed: " + identitySeed);
        if ("HIDE".equals(changeMode)) {
            sId = "0000000000000000";
        } else if ("RANDOM".equals(changeMode)) {
            Random random = new Random(identitySeed != 0 ? identitySeed : ChangeAndroidId.getBaseHashString(context).hashCode());
            int i1 = random.nextInt();
            int i2 = random.nextInt();
            sId = String.format("%08x", Integer.valueOf(i1)) + String.format("%08x", Integer.valueOf(i2));
        } else if ("CUSTOM".equals(changeMode)) {
            sId = Utils.substituteCloneNumber(context, customGoogleServiceFrameworkId);
        }
        String str2 = TAG;
        Log.i(str2, "install; sId: " + sId);
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(ContentResolver.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("query")
        @MethodParams({Uri.class, String[].class, String.class, String[].class, String.class, CancellationSignal.class})
        static Method queryBackup1;
        @HookMethodBackup("query")
        @MethodParams({Uri.class, String[].class, Bundle.class, CancellationSignal.class})
        static Method queryBackup2;

        @MethodParams({Uri.class, String[].class, String.class, String[].class, String.class, CancellationSignal.class})
        @HookMethod("query")
        public static Cursor queryHook1(ContentResolver thiz, Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) throws Throwable {
            String str = ChangeGoogleServiceFrameworkId.TAG;
            Log.i(str, "queryHook1; uri: " + uri + ", projection: " + Arrays.toString(projection) + ", selection: " + selection + ", selectionArgs: " + Arrays.toString(selectionArgs) + ", sortOrder: " + sortOrder);
            int index = 0;
            if (ChangeGoogleServiceFrameworkId.URI.equals(uri) && selectionArgs != null) {
                int n = 0;
                while (true) {
                    if (n >= selectionArgs.length) {
                        break;
                    } else if (!"android_id".equals(selectionArgs[n])) {
                        n++;
                    } else {
                        index = n + 1;
                        break;
                    }
                }
            }
            Cursor cursor = (Cursor) Hooking.callInstanceOrigin(queryBackup1, thiz, new Object[]{uri, projection, selection, selectionArgs, sortOrder, cancellationSignal});
            if (cursor != null && index != 0) {
                final int finalIndex = index;
                String str2 = ChangeGoogleServiceFrameworkId.TAG;
                Log.i(str2, "queryHook1; wrapping cursor; index: " + index);
                return new CursorWrapper(cursor) { // from class: com.applisto.appcloner.classes.secondary.ChangeGoogleServiceFrameworkId.Hook.1
                    @Override // android.database.CursorWrapper, android.database.Cursor
                    public String getString(int columnIndex) {
                        if (columnIndex == finalIndex) {
                            try {
                                return Long.toString(new BigInteger(ChangeGoogleServiceFrameworkId.sId, 16).longValue());
                            } catch (Exception e) {
                                Log.w(ChangeGoogleServiceFrameworkId.TAG, e);
                            }
                        }
                        return super.getString(columnIndex);
                    }
                };
            }
            return cursor;
        }

        @MethodParams({Uri.class, String[].class, Bundle.class, CancellationSignal.class})
        @HookMethod("query")
        public static Cursor queryHook2(ContentResolver thiz, Uri uri, String[] projection, Bundle queryArgs, CancellationSignal cancellationSignal) throws Throwable {
            String[] selectionArgs;
            int index = 0;
            if (queryArgs != null && ChangeGoogleServiceFrameworkId.URI.equals(uri) && (selectionArgs = queryArgs.getStringArray("android:query-arg-sql-selection-args")) != null) {
                int n = 0;
                while (true) {
                    if (n >= selectionArgs.length) {
                        break;
                    } else if (!"android_id".equals(selectionArgs[n])) {
                        n++;
                    } else {
                        index = n + 1;
                        break;
                    }
                }
            }
            Cursor cursor = (Cursor) Hooking.callInstanceOrigin(queryBackup2, thiz, new Object[]{uri, projection, queryArgs, cancellationSignal});
            if (cursor != null && index != 0) {
                final int finalIndex = index;
                String str = ChangeGoogleServiceFrameworkId.TAG;
                Log.i(str, "queryHook2; wrapping cursor; index: " + index);
                return new CursorWrapper(cursor) { // from class: com.applisto.appcloner.classes.secondary.ChangeGoogleServiceFrameworkId.Hook.2
                    @Override // android.database.CursorWrapper, android.database.Cursor
                    public String getString(int columnIndex) {
                        if (columnIndex == finalIndex) {
                            try {
                                return Long.toString(new BigInteger(ChangeGoogleServiceFrameworkId.sId, 16).longValue());
                            } catch (Exception e) {
                                Log.w(ChangeGoogleServiceFrameworkId.TAG, e);
                            }
                        }
                        return super.getString(columnIndex);
                    }
                };
            }
            return cursor;
        }
    }
}
