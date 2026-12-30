package com.taobao.wireless.security.adapter.datacollection;

import java.io.PrintStream;
import java.security.MessageDigest;
/* renamed from: com.taobao.wireless.security.adapter.datacollection.в  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0107 {

    /* renamed from: а  reason: contains not printable characters */
    private static C0107 f621;

    private C0107() {
    }

    /* renamed from: а  reason: contains not printable characters */
    public static C0107 m343() {
        if (f621 == null) {
            f621 = new C0107();
        }
        return f621;
    }

    /* renamed from: в  reason: contains not printable characters */
    public static String m344(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                    messageDigest.update(str.getBytes("UTF-8"));
                    byte[] digest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < digest.length; i++) {
                        sb.append(String.format("%02x", Byte.valueOf(digest[i])));
                    }
                    return sb.toString();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: б  reason: contains not printable characters */
    public byte[] m345(String str, String str2) {
        if ("MD2、MD5、SHA1、SHA256、SHA384、SHA512".contains(str2)) {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            return messageDigest.digest();
        }
        PrintStream printStream = System.out;
        printStream.println("not support " + str2);
        return null;
    }
}
