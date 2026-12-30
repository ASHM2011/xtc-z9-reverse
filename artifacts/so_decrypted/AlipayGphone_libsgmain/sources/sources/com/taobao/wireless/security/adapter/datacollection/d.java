package com.taobao.wireless.security.adapter.datacollection;

import java.security.MessageDigest;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class d {
    private static d a;

    public static String a(String str) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return null;
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(str.getBytes("UTF-8"));
                byte[] digest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < digest.length; i++) {
                    sb.append(String.format("%02x", Byte.valueOf(digest[i])));
                }
                return sb.toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
