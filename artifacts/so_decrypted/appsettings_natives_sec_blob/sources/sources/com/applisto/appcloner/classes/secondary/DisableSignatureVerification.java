package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.spec.KeySpec;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableSignatureVerification {
    private static final String TAG = DisableSignatureVerification.class.getSimpleName();

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        Hooking.addHookClass(Hook1.class);
        Hooking.addHookClass(Hook2.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookClass(Signature.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("initSign")
        @MethodParams({PrivateKey.class})
        static Method initSign1Backup;
        @HookMethodBackup("initSign")
        @MethodParams({PrivateKey.class, SecureRandom.class})
        static Method initSign2Backup;
        @HookMethodBackup("initVerify")
        @MethodParams({PublicKey.class})
        static Method initVerify1Backup;
        @HookMethodBackup("initVerify")
        @MethodParams({Certificate.class})
        static Method initVerify2Backup;
        @HookMethodBackup("sign")
        static Method sign1Backup;
        @HookMethodBackup("sign")
        @MethodParams({byte[].class, int.class, int.class})
        static Method sign2Backup;
        @HookMethodBackup("update")
        @MethodParams({byte.class})
        static Method update1Backup;
        @HookMethodBackup("update")
        @MethodParams({byte[].class})
        static Method update2Backup;
        @HookMethodBackup("update")
        @MethodParams({byte[].class, int.class, int.class})
        static Method update3Backup;
        @HookMethodBackup("update")
        @MethodParams({ByteBuffer.class})
        static Method update4Backup;

        @MethodParams({PublicKey.class})
        @HookMethod("initVerify")
        public static void initVerify1Hook(Signature thiz, PublicKey publicKey) {
            Log.i(DisableSignatureVerification.TAG, "initVerify1Hook; ");
            try {
                Hooking.callInstanceOrigin(initVerify1Backup, thiz, new Object[]{publicKey});
            } catch (Throwable th) {
            }
        }

        @MethodParams({Certificate.class})
        @HookMethod("initVerify")
        public static void initVerify2Hook(Signature thiz, Certificate certificate) {
            Log.i(DisableSignatureVerification.TAG, "initVerify2Hook; ");
            try {
                Hooking.callInstanceOrigin(initVerify2Backup, thiz, new Object[]{certificate});
            } catch (Throwable th) {
            }
        }

        @MethodParams({PrivateKey.class})
        @HookMethod("initSign")
        public static void initSign1Hook(Signature thiz, PrivateKey privateKey) {
            Log.i(DisableSignatureVerification.TAG, "initSign1Hook; ");
            try {
                Hooking.callInstanceOrigin(initSign1Backup, thiz, new Object[]{privateKey});
            } catch (Throwable th) {
            }
        }

        @MethodParams({PrivateKey.class, SecureRandom.class})
        @HookMethod("initSign")
        public static void initSign2Hook(Signature thiz, PrivateKey privateKey, SecureRandom secureRandom) {
            Log.i(DisableSignatureVerification.TAG, "initSign2Hook; ");
            try {
                Hooking.callInstanceOrigin(initSign2Backup, thiz, new Object[]{privateKey, secureRandom});
            } catch (Throwable th) {
            }
        }

        @HookMethod("sign")
        public static byte[] sign1Hook(Signature thiz) {
            Log.i(DisableSignatureVerification.TAG, "sign1Hook; ");
            try {
                return (byte[]) Hooking.callInstanceOrigin(sign1Backup, thiz, new Object[0]);
            } catch (Throwable th) {
                return new byte[]{0};
            }
        }

        @MethodParams({byte[].class, int.class, int.class})
        @HookMethod("sign")
        public static int sign2Hook(Signature thiz, byte[] outbuf, int offset, int len) {
            Log.i(DisableSignatureVerification.TAG, "sign2Hook; ");
            try {
                return ((Integer) Hooking.callInstanceOrigin(sign2Backup, thiz, new Object[]{outbuf, Integer.valueOf(offset), Integer.valueOf(len)})).intValue();
            } catch (Throwable th) {
                return 1;
            }
        }

        @MethodParams({byte[].class})
        @HookMethod("verify")
        public static boolean verify1Hook(Signature thiz, byte[] signature) {
            Log.i(DisableSignatureVerification.TAG, "verify1Hook; ");
            return true;
        }

        @MethodParams({byte[].class, int.class, int.class})
        @HookMethod("verify")
        public static boolean verify2Hook(Signature thiz, byte[] signature, int offset, int length) {
            Log.i(DisableSignatureVerification.TAG, "verify2Hook; ");
            return true;
        }

        @MethodParams({byte.class})
        @HookMethod("update")
        public static void update1Hook(Signature thiz, byte b) {
            Log.i(DisableSignatureVerification.TAG, "update1Hook; ");
            try {
                Hooking.callInstanceOrigin(update1Backup, thiz, new Object[]{Byte.valueOf(b)});
            } catch (Throwable th) {
            }
        }

        @MethodParams({byte[].class})
        @HookMethod("update")
        public static void update2Hook(Signature thiz, byte[] data) {
            Log.i(DisableSignatureVerification.TAG, "update2Hook; ");
            try {
                Hooking.callInstanceOrigin(update2Backup, thiz, new Object[]{data});
            } catch (Throwable th) {
            }
        }

        @MethodParams({byte[].class, int.class, int.class})
        @HookMethod("update")
        public static void update3Hook(Signature thiz, byte[] data, int off, int len) {
            Log.i(DisableSignatureVerification.TAG, "update3Hook; ");
            try {
                Hooking.callInstanceOrigin(update3Backup, thiz, new Object[]{data, Integer.valueOf(off), Integer.valueOf(len)});
            } catch (Throwable th) {
            }
        }

        @MethodParams({ByteBuffer.class})
        @HookMethod("update")
        public static void update4Hook(Signature thiz, ByteBuffer data) {
            Log.i(DisableSignatureVerification.TAG, "update4Hook; ");
            try {
                Hooking.callInstanceOrigin(update4Backup, thiz, new Object[]{data});
            } catch (Throwable th) {
            }
        }
    }

    @HookClass(KeyFactory.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("generatePublic")
        @MethodParams({KeySpec.class})
        static Method generatePublicBackup;

        @MethodParams({KeySpec.class})
        @HookMethod("generatePublic")
        public static PublicKey generatePublicHook(KeyFactory thiz, KeySpec keySpec) {
            String str = DisableSignatureVerification.TAG;
            Log.i(str, "generatePublicHook; keySpec: " + keySpec);
            try {
                return (PublicKey) Hooking.callInstanceOrigin(generatePublicBackup, thiz, new Object[]{keySpec});
            } catch (Throwable th) {
                return new PublicKey() { // from class: com.applisto.appcloner.classes.secondary.DisableSignatureVerification.Hook2.1
                    @Override // java.security.Key
                    public String getAlgorithm() {
                        return "";
                    }

                    @Override // java.security.Key
                    public String getFormat() {
                        return "RAW";
                    }

                    @Override // java.security.Key
                    public byte[] getEncoded() {
                        return new byte[0];
                    }
                };
            }
        }
    }
}
