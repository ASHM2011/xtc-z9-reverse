package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.AuthenticatorHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketImpl;
import java.net.SocketImplFactory;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SocksProxy {
    private static final String TAG = SocksProxy.class.getSimpleName();

    public void install(final Context context, final String socksProxyHost, final int socksProxyPort, final String socksProxyUsername, final String socksProxyPassword) {
        String str = TAG;
        Log.i(str, "install; socksProxyHost: " + socksProxyHost + ", socksProxyPort: " + socksProxyPort + ", socksProxyUsername: " + socksProxyUsername + ", socksProxyPassword: " + socksProxyPassword);
        try {
            Socket.setSocketImplFactory(new SocketImplFactory() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$SocksProxy$N_D6Ev5Fy7V0jSs1kTuEIclYKzA
                @Override // java.net.SocketImplFactory
                public final SocketImpl createSocketImpl() {
                    return SocksProxy.lambda$install$0(socksProxyUsername, context, socksProxyHost, socksProxyPort, socksProxyPassword);
                }
            });
            if (Build.VERSION.SDK_INT == 24 || Build.VERSION.SDK_INT == 25) {
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                Log.i(TAG, "install; hooks installed");
            }
            Log.i(TAG, "install; SocksProxy installed");
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ SocketImpl lambda$install$0(String socksProxyUsername, Context context, String socksProxyHost, int socksProxyPort, String socksProxyPassword) {
        InetSocketAddress address;
        Log.i(TAG, "createSocketImpl; ");
        if (!TextUtils.isEmpty(socksProxyUsername)) {
            AuthenticatorHook.install(context, socksProxyHost, socksProxyPort, socksProxyUsername, socksProxyPassword);
        }
        try {
            if (socksProxyHost.contains(":")) {
                InetAddress ip6addr = Inet6Address.getByName(socksProxyHost);
                address = new InetSocketAddress(ip6addr, socksProxyPort);
            } else {
                address = new InetSocketAddress(socksProxyHost, socksProxyPort);
            }
            Proxy proxy = new Proxy(Proxy.Type.SOCKS, address);
            if (Build.VERSION.SDK_INT < 24) {
                return (SocketImpl) Class.forName("java.net.PlainSocketImpl").getConstructor(Proxy.class).newInstance(proxy);
            }
            Constructor<?> c = Class.forName("java.net.SocksSocketImpl").getDeclaredConstructor(Proxy.class);
            c.setAccessible(true);
            return (SocketImpl) c.newInstance(proxy);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @HookReflectClass("java.net.Socket")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("connect")
        @MethodParams({SocketAddress.class, int.class})
        static Method connectBackup;

        @MethodParams({SocketAddress.class, int.class})
        @HookMethod("connect")
        public static void connectHook(Socket thiz, SocketAddress endpoint, int timeout) throws IOException {
            try {
                Hooking.callInstanceOrigin(connectBackup, thiz, new Object[]{endpoint, Integer.valueOf(timeout)});
            } catch (Throwable t) {
                String str = SocksProxy.TAG;
                Log.i(str, "connect; rethrowing as SocketException; t: " + t);
                throw new SocketException();
            }
        }
    }
}
