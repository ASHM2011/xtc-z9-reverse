package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Parcel;
import com.applisto.appcloner.classes.secondary.util.BinderProxyHook;
import com.applisto.appcloner.classes.secondary.util.BytesReplacer;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.Arrays;
import java.util.Random;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ChangeGoogleAdvertisingId {
    private static final String TAG = ChangeGoogleAdvertisingId.class.getSimpleName();
    private static String sAdId;

    public static void install(Context context, String changeMode, String customGoogleAdvertisingId, int identitySeed) {
        String str = TAG;
        Log.i(str, "install; changeMode: " + changeMode + ", customGoogleAdvertisingId: " + customGoogleAdvertisingId + ", identitySeed: " + identitySeed);
        if (!"HIDE".equals(changeMode)) {
            if (!"RANDOM".equals(changeMode)) {
                if ("CUSTOM".equals(changeMode)) {
                    sAdId = customGoogleAdvertisingId;
                }
            } else {
                Random random = new Random(identitySeed != 0 ? identitySeed : ChangeAndroidId.getBaseHashString(context).hashCode());
                int i1 = random.nextInt();
                int i2 = random.nextInt(65536);
                int i3 = random.nextInt(65536);
                int i4 = random.nextInt(65536);
                int i5 = random.nextInt();
                int i6 = random.nextInt(65536);
                sAdId = String.format("%08x", Integer.valueOf(i1)) + '-' + String.format("%04x", Integer.valueOf(i2)) + '-' + String.format("%04x", Integer.valueOf(i3)) + '-' + String.format("%04x", Integer.valueOf(i4)) + '-' + String.format("%08x", Integer.valueOf(i5)) + String.format("%04x", Integer.valueOf(i6));
            }
        } else {
            sAdId = "00000000-0000-0000-0000-000000000000";
        }
        String str2 = TAG;
        Log.i(str2, "install; sAdId: " + sAdId);
        new BinderProxyHook() { // from class: com.applisto.appcloner.classes.secondary.ChangeGoogleAdvertisingId.1
            @Override // com.applisto.appcloner.classes.secondary.util.BinderProxyHook
            protected void onAfterTransact(String descriptor, boolean result, Parcel reply) {
                if ("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService".equals(descriptor)) {
                    String str3 = ChangeGoogleAdvertisingId.TAG;
                    Log.i(str3, "onBeforeTransact; descriptor: " + descriptor + ", result: " + result + ", reply: " + reply);
                    if (result) {
                        byte[] bytes = reply.marshall();
                        reply.setDataPosition(0);
                        if (bytes.length == 84) {
                            String str4 = ChangeGoogleAdvertisingId.TAG;
                            Log.i(str4, "onAfterTransact; bytes: " + Utils.bytesToHex(bytes));
                            try {
                                reply.readException();
                            } finally {
                                String adId = reply.readString();
                                String str5 = ChangeGoogleAdvertisingId.TAG;
                                Log.i(str5, "onAfterTransact; adId: " + adId);
                                if (adId != null) {
                                    try {
                                        byte[] from = adId.getBytes("UTF-16");
                                        byte[] from2 = Arrays.copyOfRange(from, 2, from.length);
                                        String str6 = ChangeGoogleAdvertisingId.TAG;
                                        Log.i(str6, "onAfterTransact; from: " + Utils.bytesToHex(from2));
                                        byte[] to = ChangeGoogleAdvertisingId.sAdId.getBytes("UTF-16");
                                        byte[] to2 = Arrays.copyOfRange(to, 2, to.length);
                                        String str7 = ChangeGoogleAdvertisingId.TAG;
                                        Log.i(str7, "onAfterTransact; to: " + Utils.bytesToHex(to2));
                                        BytesReplacer bytesReplacer = new BytesReplacer(from2, to2);
                                        bytesReplacer.replace(bytes);
                                        reply.unmarshall(bytes, 0, bytes.length);
                                    } catch (Exception e) {
                                        Log.w(ChangeGoogleAdvertisingId.TAG, e);
                                    }
                                }
                                reply.setDataPosition(0);
                            }
                        }
                    }
                }
            }
        }.install(context);
    }
}
