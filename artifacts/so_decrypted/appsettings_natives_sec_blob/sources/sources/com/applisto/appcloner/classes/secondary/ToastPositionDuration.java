package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ToastPositionDuration {
    private static final String TAG = ToastPositionDuration.class.getSimpleName();
    private static String sDuration;
    private static String sHorizontalAlignment;
    private static String sVerticalAlignment;

    public static void install(Context context, String horizontalAlignment, String verticalAlignment, String duration) {
        String str = TAG;
        Log.i(str, "install; horizontalAlignment: " + horizontalAlignment + ", verticalAlignment: " + verticalAlignment + ", duration: " + duration);
        sHorizontalAlignment = horizontalAlignment;
        sVerticalAlignment = verticalAlignment;
        sDuration = duration;
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
        Log.i(TAG, "install; hooks installed");
    }

    @HookReflectClass("android.widget.Toast")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("show")
        static Method showBackup;

        /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0018, B:5:0x0020, B:7:0x0026, B:14:0x0043, B:31:0x0070, B:53:0x00b0, B:50:0x00a7, B:51:0x00aa, B:52:0x00ad, B:37:0x0085, B:40:0x008d, B:43:0x0097, B:28:0x0067, B:29:0x006a, B:30:0x006d, B:17:0x004b, B:20:0x0055, B:54:0x00cb, B:56:0x00d7, B:60:0x00fc, B:57:0x00e4, B:59:0x00f0), top: B:65:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0097 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0018, B:5:0x0020, B:7:0x0026, B:14:0x0043, B:31:0x0070, B:53:0x00b0, B:50:0x00a7, B:51:0x00aa, B:52:0x00ad, B:37:0x0085, B:40:0x008d, B:43:0x0097, B:28:0x0067, B:29:0x006a, B:30:0x006d, B:17:0x004b, B:20:0x0055, B:54:0x00cb, B:56:0x00d7, B:60:0x00fc, B:57:0x00e4, B:59:0x00f0), top: B:65:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00ad A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0018, B:5:0x0020, B:7:0x0026, B:14:0x0043, B:31:0x0070, B:53:0x00b0, B:50:0x00a7, B:51:0x00aa, B:52:0x00ad, B:37:0x0085, B:40:0x008d, B:43:0x0097, B:28:0x0067, B:29:0x006a, B:30:0x006d, B:17:0x004b, B:20:0x0055, B:54:0x00cb, B:56:0x00d7, B:60:0x00fc, B:57:0x00e4, B:59:0x00f0), top: B:65:0x0018 }] */
        @HookMethod("show")
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void showHook(Toast thiz) {
            char c;
            int hashCode;
            String str = ToastPositionDuration.TAG;
            Log.i(str, "showHook; thiz: " + thiz);
            try {
            } catch (Throwable t) {
                Log.w(ToastPositionDuration.TAG, t);
                return;
            }
            if (ToastPositionDuration.sHorizontalAlignment != null && ToastPositionDuration.sVerticalAlignment != null) {
                int gravity = 0;
                String str2 = ToastPositionDuration.sHorizontalAlignment;
                int hashCode2 = str2.hashCode();
                char c2 = 65535;
                if (hashCode2 == 2332679) {
                    if (str2.equals("LEFT")) {
                        c = 0;
                        if (c != 0) {
                        }
                        String str3 = ToastPositionDuration.sVerticalAlignment;
                        hashCode = str3.hashCode();
                        if (hashCode != 83253) {
                        }
                    }
                    c = 65535;
                    if (c != 0) {
                    }
                    String str32 = ToastPositionDuration.sVerticalAlignment;
                    hashCode = str32.hashCode();
                    if (hashCode != 83253) {
                    }
                } else if (hashCode2 != 77974012) {
                    if (hashCode2 == 1984282709 && str2.equals("CENTER")) {
                        c = 1;
                        if (c != 0) {
                            gravity = 0 | 3;
                        } else if (c == 1) {
                            gravity = 0 | 1;
                        } else if (c == 2) {
                            gravity = 0 | 5;
                        }
                        String str322 = ToastPositionDuration.sVerticalAlignment;
                        hashCode = str322.hashCode();
                        if (hashCode != 83253) {
                            if (str322.equals("TOP")) {
                                c2 = 0;
                                if (c2 != 0) {
                                }
                                String str4 = ToastPositionDuration.TAG;
                                Log.i(str4, "showHook; gravity: " + gravity);
                                thiz.setGravity(gravity, 0, 0);
                            }
                            if (c2 != 0) {
                            }
                            String str42 = ToastPositionDuration.TAG;
                            Log.i(str42, "showHook; gravity: " + gravity);
                            thiz.setGravity(gravity, 0, 0);
                        } else if (hashCode != 1965067819) {
                            if (hashCode == 1984282709 && str322.equals("CENTER")) {
                                c2 = 1;
                                if (c2 != 0) {
                                    gravity |= 48;
                                } else if (c2 == 1) {
                                    gravity |= 16;
                                } else if (c2 == 2) {
                                    gravity |= 80;
                                }
                                String str422 = ToastPositionDuration.TAG;
                                Log.i(str422, "showHook; gravity: " + gravity);
                                thiz.setGravity(gravity, 0, 0);
                            }
                            if (c2 != 0) {
                            }
                            String str4222 = ToastPositionDuration.TAG;
                            Log.i(str4222, "showHook; gravity: " + gravity);
                            thiz.setGravity(gravity, 0, 0);
                        } else {
                            if (str322.equals("BOTTOM")) {
                                c2 = 2;
                                if (c2 != 0) {
                                }
                                String str42222 = ToastPositionDuration.TAG;
                                Log.i(str42222, "showHook; gravity: " + gravity);
                                thiz.setGravity(gravity, 0, 0);
                            }
                            if (c2 != 0) {
                            }
                            String str422222 = ToastPositionDuration.TAG;
                            Log.i(str422222, "showHook; gravity: " + gravity);
                            thiz.setGravity(gravity, 0, 0);
                        }
                    }
                    c = 65535;
                    if (c != 0) {
                    }
                    String str3222 = ToastPositionDuration.sVerticalAlignment;
                    hashCode = str3222.hashCode();
                    if (hashCode != 83253) {
                    }
                } else {
                    if (str2.equals("RIGHT")) {
                        c = 2;
                        if (c != 0) {
                        }
                        String str32222 = ToastPositionDuration.sVerticalAlignment;
                        hashCode = str32222.hashCode();
                        if (hashCode != 83253) {
                        }
                    }
                    c = 65535;
                    if (c != 0) {
                    }
                    String str322222 = ToastPositionDuration.sVerticalAlignment;
                    hashCode = str322222.hashCode();
                    if (hashCode != 83253) {
                    }
                }
                Log.w(ToastPositionDuration.TAG, t);
                return;
            }
            if ("SHORT".equals(ToastPositionDuration.sDuration)) {
                thiz.setDuration(0);
                Log.i(ToastPositionDuration.TAG, "showHook; LENGTH_SHORT");
            } else if ("LONG".equals(ToastPositionDuration.sDuration)) {
                thiz.setDuration(1);
                Log.i(ToastPositionDuration.TAG, "showHook; LENGTH_LONG");
            }
            Hooking.callInstanceOrigin(showBackup, thiz, new Object[0]);
        }
    }
}
