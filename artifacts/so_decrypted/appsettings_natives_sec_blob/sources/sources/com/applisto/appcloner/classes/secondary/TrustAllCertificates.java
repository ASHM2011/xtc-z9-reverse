package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import android.security.net.config.ApplicationConfig;
import android.security.net.config.RootTrustManager;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.net.Socket;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TrustAllCertificates {
    private static final String TAG = TrustAllCertificates.class.getSimpleName();
    private static TrustManager[] sTrustManagers;

    public static void install(Context context) {
        Log.i(TAG, "install; ");
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                sTrustManagers = new TrustManager[]{new RootTrustManager(ApplicationConfig.getDefaultInstance()) { // from class: com.applisto.appcloner.classes.secondary.TrustAllCertificates.1
                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509TrustManager
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }

                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509TrustManager
                    public void checkClientTrusted(X509Certificate[] chain, String authType) {
                    }

                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509TrustManager
                    public void checkServerTrusted(X509Certificate[] chain, String authType) {
                    }

                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509ExtendedTrustManager
                    public void checkClientTrusted(X509Certificate[] certs, String authType, Socket socket) {
                    }

                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509ExtendedTrustManager
                    public void checkClientTrusted(X509Certificate[] certs, String authType, SSLEngine engine) {
                    }

                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509ExtendedTrustManager
                    public void checkServerTrusted(X509Certificate[] certs, String authType, Socket socket) {
                    }

                    @Override // android.security.net.config.RootTrustManager, javax.net.ssl.X509ExtendedTrustManager
                    public void checkServerTrusted(X509Certificate[] certs, String authType, SSLEngine engine) {
                    }

                    @Override // android.security.net.config.RootTrustManager
                    public List<X509Certificate> checkServerTrusted(X509Certificate[] certs, String authType, String hostname) {
                        return Arrays.asList(certs);
                    }

                    @Override // android.security.net.config.RootTrustManager
                    public boolean isSameTrustConfiguration(String hostname1, String hostname2) {
                        return true;
                    }
                }};
            } else {
                sTrustManagers = new TrustManager[]{new X509TrustManager() { // from class: com.applisto.appcloner.classes.secondary.TrustAllCertificates.2
                    @Override // javax.net.ssl.X509TrustManager
                    public X509Certificate[] getAcceptedIssuers() {
                        return new X509Certificate[0];
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public void checkClientTrusted(X509Certificate[] chain, String authType) {
                    }

                    @Override // javax.net.ssl.X509TrustManager
                    public void checkServerTrusted(X509Certificate[] chain, String authType) {
                    }
                }};
            }
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, sTrustManagers, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Hooking.addHookClass(Hook2.class);
            Log.i(TAG, "install; hooks installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    public static void checkServerTrustedHook(Object thiz, X509Certificate[] certs, String authType) {
        Log.i(TAG, "checkServerTrustedHook; ");
    }

    @HookReflectClass("javax.net.ssl.TrustManagerFactory")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethod("getTrustManagers")
        public static TrustManager[] getTrustManagersHook(Object thiz) {
            Log.i(TrustAllCertificates.TAG, "getTrustManagersHook; ");
            return TrustAllCertificates.sTrustManagers;
        }
    }

    @HookReflectClass("android.security.net.config.NetworkSecurityTrustManager")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @MethodParams({X509Certificate[].class, String.class})
        @HookMethod("checkServerTrusted")
        public static void checkServerTrustedHook(Object thiz, X509Certificate[] certs, String authType) {
            Log.i(TrustAllCertificates.TAG, "checkServerTrustedHook; ");
        }
    }
}
