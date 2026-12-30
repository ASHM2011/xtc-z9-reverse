package com.applisto.appcloner.classes.secondary.test;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.applisto.appcloner.classes.secondary.Test;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TestProvider extends ContentProvider {
    private static final String TAG = TestProvider.class.getSimpleName();

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        new Test().install(context);
        String buildSerial = Utils.getBuildSerial();
        boolean devDevice = Utils.isDevDevice();
        String str = TAG;
        Log.i(str, "onCreate; buildSerial: " + buildSerial + ", devDevice: " + devDevice);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
