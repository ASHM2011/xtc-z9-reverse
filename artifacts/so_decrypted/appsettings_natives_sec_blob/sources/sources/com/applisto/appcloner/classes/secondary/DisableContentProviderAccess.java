package com.applisto.appcloner.classes.secondary;

import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import com.applisto.appcloner.classes.secondary.util.GenericProxy;
import com.applisto.appcloner.classes.secondary.util.IActivityManagerHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class DisableContentProviderAccess {
    private static final String TAG = DisableContentProviderAccess.class.getSimpleName();

    protected abstract boolean accept(List<String> list);

    public void init() {
        try {
            new IActivityManagerHook() { // from class: com.applisto.appcloner.classes.secondary.DisableContentProviderAccess.1
                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                    if ("getContentProvider".equals(method.getName())) {
                        String name = (String) args[1];
                        if (DisableContentProviderAccess.this.accept(Collections.singletonList(name))) {
                            Object contentProviderHolder = method.invoke(this.mOriginalInstance, args);
                            new GenericProxy() { // from class: com.applisto.appcloner.classes.secondary.DisableContentProviderAccess.1.1
                                @Override // com.applisto.appcloner.classes.secondary.util.GenericProxy, java.lang.reflect.InvocationHandler
                                public Object invoke(Object proxy2, Method method2, Object[] args2) throws Throwable {
                                    String name2 = method2.getName();
                                    if ("getType".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting getType...");
                                        return null;
                                    } else if ("query".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting query...");
                                        return new Cursor() { // from class: com.applisto.appcloner.classes.secondary.DisableContentProviderAccess.1.1.1
                                            @Override // android.database.Cursor
                                            public int getCount() {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public int getPosition() {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean move(int offset) {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean moveToPosition(int position) {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean moveToFirst() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean moveToLast() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean moveToNext() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean moveToPrevious() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean isFirst() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean isLast() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean isBeforeFirst() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean isAfterLast() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public int getColumnIndex(String columnName) {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public int getColumnIndexOrThrow(String columnName) throws IllegalArgumentException {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public String getColumnName(int columnIndex) {
                                                return null;
                                            }

                                            @Override // android.database.Cursor
                                            public String[] getColumnNames() {
                                                return new String[0];
                                            }

                                            @Override // android.database.Cursor
                                            public int getColumnCount() {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public byte[] getBlob(int columnIndex) {
                                                return new byte[0];
                                            }

                                            @Override // android.database.Cursor
                                            public String getString(int columnIndex) {
                                                return null;
                                            }

                                            @Override // android.database.Cursor
                                            public void copyStringToBuffer(int columnIndex, CharArrayBuffer buffer) {
                                            }

                                            @Override // android.database.Cursor
                                            public short getShort(int columnIndex) {
                                                return (short) 0;
                                            }

                                            @Override // android.database.Cursor
                                            public int getInt(int columnIndex) {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public long getLong(int columnIndex) {
                                                return 0L;
                                            }

                                            @Override // android.database.Cursor
                                            public float getFloat(int columnIndex) {
                                                return 0.0f;
                                            }

                                            @Override // android.database.Cursor
                                            public double getDouble(int columnIndex) {
                                                return 0.0d;
                                            }

                                            @Override // android.database.Cursor
                                            public int getType(int columnIndex) {
                                                return 0;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean isNull(int columnIndex) {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public void deactivate() {
                                            }

                                            @Override // android.database.Cursor
                                            public boolean requery() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
                                            public void close() {
                                            }

                                            @Override // android.database.Cursor
                                            public boolean isClosed() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public void registerContentObserver(ContentObserver observer) {
                                            }

                                            @Override // android.database.Cursor
                                            public void unregisterContentObserver(ContentObserver observer) {
                                            }

                                            @Override // android.database.Cursor
                                            public void registerDataSetObserver(DataSetObserver observer) {
                                            }

                                            @Override // android.database.Cursor
                                            public void unregisterDataSetObserver(DataSetObserver observer) {
                                            }

                                            @Override // android.database.Cursor
                                            public void setNotificationUri(ContentResolver cr, Uri uri) {
                                            }

                                            @Override // android.database.Cursor
                                            public Uri getNotificationUri() {
                                                return null;
                                            }

                                            @Override // android.database.Cursor
                                            public boolean getWantsAllOnMoveCalls() {
                                                return false;
                                            }

                                            @Override // android.database.Cursor
                                            public void setExtras(Bundle extras) {
                                            }

                                            @Override // android.database.Cursor
                                            public Bundle getExtras() {
                                                return null;
                                            }

                                            @Override // android.database.Cursor
                                            public Bundle respond(Bundle extras) {
                                                return null;
                                            }
                                        };
                                    } else if ("insert".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting insert...");
                                        return null;
                                    } else if ("bulkInsert".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting bulkInsert...");
                                        return 0;
                                    } else if ("delete".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting delete...");
                                        return 0;
                                    } else if ("openFile".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting openFile...");
                                        return null;
                                    } else if ("openAssetFile".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting openAssetFile...");
                                        return null;
                                    } else if ("applyBatch".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting applyBatch...");
                                        return new ContentProviderResult[0];
                                    } else if ("call".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting call...");
                                        return null;
                                    } else if ("openTypedAssetFile".equals(name2)) {
                                        Log.i(DisableContentProviderAccess.TAG, "invoke; intercepting openTypedAssetFile...");
                                        return null;
                                    } else {
                                        return method2.invoke(this.mOriginalInstance, args2);
                                    }
                                }
                            }.installMemberField(contentProviderHolder, "provider");
                            String str = DisableContentProviderAccess.TAG;
                            Log.i(str, "invoke; installed provider proxy; contentProviderHolder: " + contentProviderHolder);
                            return contentProviderHolder;
                        }
                    }
                    return method.invoke(this.mOriginalInstance, args);
                }
            }.install();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }
}
