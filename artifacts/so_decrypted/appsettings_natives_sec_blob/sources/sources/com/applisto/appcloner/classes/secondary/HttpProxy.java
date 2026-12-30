package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.applisto.appcloner.classes.secondary.HttpProxy;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.ReflectFinder;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodAnyParams;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class HttpProxy {
    private static Class sAuthenticatorClass;
    private static Object sAuthenticatorNone;
    private static String sCredential;
    private static String sHttpProxyHost;
    private static int sHttpProxyPort;
    private static Class sOkHttpClientClass;
    private static Proxy sProxy;
    private static Field sProxyAuthenticatorField;
    private static final String TAG = HttpProxy.class.getSimpleName();
    private static final ReflectFinder sReflectFinder = new ReflectFinder();

    public void install(Context context, final String httpProxyHost, final int httpProxyPort, String httpProxyUsername, String httpProxyPassword) {
        String str = TAG;
        Log.i(str, "install; httpProxyHost: " + httpProxyHost + ", httpProxyPort: " + httpProxyPort + ", httpProxyUsername: " + httpProxyUsername + ", httpProxyPassword: " + httpProxyPassword);
        sHttpProxyHost = httpProxyHost;
        sHttpProxyPort = httpProxyPort;
        StringBuilder sb = new StringBuilder();
        sb.append("Basic ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(httpProxyUsername);
        sb2.append(":");
        sb2.append(httpProxyPassword);
        sb.append(Base64.encodeToString(sb2.toString().getBytes(), 2));
        sCredential = sb.toString();
        try {
            System.setProperty("proxyHost", httpProxyHost);
            System.setProperty("proxyPort", Integer.toString(httpProxyPort));
            System.setProperty("http.proxyHost", httpProxyHost);
            System.setProperty("http.proxyPort", Integer.toString(httpProxyPort));
            System.setProperty("https.proxyHost", httpProxyHost);
            System.setProperty("https.proxyPort", Integer.toString(httpProxyPort));
            System.setProperty("java.net.useSystemProxies", "true");
            System.setProperty("jdk.http.auth.tunneling.disabledSchemes", "");
            System.setProperty("jdk.http.auth.proxying.disabledSchemes", "");
            ProxySelector.setDefault(new ProxySelector() { // from class: com.applisto.appcloner.classes.secondary.HttpProxy.1
                private final List<Proxy> NO_PROXIES = Collections.singletonList(Proxy.NO_PROXY);

                @Override // java.net.ProxySelector
                public List<Proxy> select(URI uri) {
                    String str2 = HttpProxy.TAG;
                    Log.i(str2, "select; uri: " + uri);
                    if (uri == null) {
                        return this.NO_PROXIES;
                    }
                    String host = uri.getHost();
                    if (TextUtils.isEmpty(host) || "127.0.0.1".equals(host) || "localhost".equals(host)) {
                        Log.i(HttpProxy.TAG, "select; no proxies");
                        return this.NO_PROXIES;
                    }
                    return Collections.singletonList(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(httpProxyHost, httpProxyPort)));
                }

                @Override // java.net.ProxySelector
                public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
                    String str2 = HttpProxy.TAG;
                    Log.i(str2, "connectFailed; uri: " + uri + ", sa: " + sa + ", ioe: " + ioe);
                }
            });
            Hooking.initHooking(context);
            if (!TextUtils.isEmpty(httpProxyUsername)) {
                Hooking.addHookClass(Hook3.class);
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
        try {
            sOkHttpClientClass = getOkHttpClientClass();
            String str2 = TAG;
            Log.i(str2, "install; sOkHttpClientClass: " + sOkHttpClientClass);
            sAuthenticatorClass = getAuthenticatorClass();
            String str3 = TAG;
            Log.i(str3, "install; sAuthenticatorClass: " + sAuthenticatorClass);
            sAuthenticatorNone = sReflectFinder.findField(sAuthenticatorClass, new ReflectFinder.FieldFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$MJY-ofey_A_wEcLlQYXnocrlcjs
                @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.FieldFilter
                public final boolean accept(Field field) {
                    boolean equals;
                    equals = HttpProxy.sAuthenticatorClass.equals(field.getType());
                    return equals;
                }
            }).get(null);
            String str4 = TAG;
            Log.i(str4, "install; sAuthenticatorNone: " + sAuthenticatorNone);
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook1.class);
            Hooking.addHookClass(Hook2.class);
        } catch (Throwable t2) {
            Log.w(TAG, t2);
        }
        Log.i(TAG, "install; HttpProxy installed");
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook1 {
        @HookMethodBackup("newCall")
        @MethodAnyParams
        static Method newCallBackup;

        public static Class getHookClass() {
            return HttpProxy.sOkHttpClientClass;
        }

        @MethodAnyParams
        @HookMethod("newCall")
        public static void newCallHook(Object thiz, Object request) throws Throwable {
            String str = HttpProxy.TAG;
            Log.i(str, "newCallHook; request: " + request);
            if (HttpProxy.sProxy == null) {
                Proxy unused = HttpProxy.sProxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(HttpProxy.sHttpProxyHost, HttpProxy.sHttpProxyPort));
            }
            try {
                Field proxyField = HttpProxy.sReflectFinder.findField(HttpProxy.sOkHttpClientClass, new ReflectFinder.FieldFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$Hook1$vLNVP8Vc0vn3iPpc3iUnjCjAsPM
                    @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.FieldFilter
                    public final boolean accept(Field field) {
                        boolean equals;
                        equals = Proxy.class.equals(field.getType());
                        return equals;
                    }
                });
                proxyField.set(thiz, HttpProxy.sProxy);
            } catch (Throwable t) {
                Log.w(HttpProxy.TAG, t);
            }
            Hooking.callInstanceOrigin(newCallBackup, thiz, new Object[]{request});
        }
    }

    @HookReflectClass("")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook2 {
        @HookMethodBackup("authenticate")
        @MethodAnyParams
        static Method authenticateBackup;

        public static Class getHookClass() {
            return HttpProxy.sAuthenticatorNone.getClass();
        }

        @MethodAnyParams
        @HookMethod("authenticate")
        public static Object authenticateHook(Object thiz, Object route, Object response) throws Throwable {
            String str = HttpProxy.TAG;
            Log.i(str, "authenticateHook; route: " + route + ", response: " + response);
            try {
                final Class<?> requestClass = authenticateBackup.getReturnType();
                Class<?> responseClass = response.getClass();
                Field codeField = HttpProxy.sReflectFinder.findField(responseClass, new ReflectFinder.FieldFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$Hook2$-MX68csWFbTRJlDG2ItWASH30Qs
                    @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.FieldFilter
                    public final boolean accept(Field field) {
                        boolean equals;
                        equals = Integer.TYPE.equals(field.getType());
                        return equals;
                    }
                });
                int code = ((Integer) codeField.get(response)).intValue();
                if (code == 407) {
                    Method requestMethod = HttpProxy.sReflectFinder.findMethod(responseClass, new ReflectFinder.MethodFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$Hook2$sbi6ZK6e6-WO8n1afV-fgParN80
                        @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.MethodFilter
                        public final boolean accept(Method method) {
                            boolean equals;
                            equals = method.getReturnType().equals(HttpProxy.Hook2.authenticateBackup.getReturnType());
                            return equals;
                        }
                    });
                    Object request = requestMethod.invoke(response, new Object[0]);
                    Method newBuilderMethod = HttpProxy.sReflectFinder.findMethod(requestClass, new ReflectFinder.MethodFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$Hook2$6SlyjO78Jsusgh0q7aE20HaroWw
                        @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.MethodFilter
                        public final boolean accept(Method method) {
                            boolean contains;
                            contains = method.getReturnType().toString().contains("$");
                            return contains;
                        }
                    });
                    Object builder = newBuilderMethod.invoke(request, new Object[0]);
                    Method addHeaderMethod = HttpProxy.sReflectFinder.findMethod(builder.getClass(), new ReflectFinder.MethodFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$Hook2$vGk3uLo6_iCziqXVmGzVccueZEo
                        @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.MethodFilter
                        public final boolean accept(Method method) {
                            return HttpProxy.Hook2.lambda$authenticateHook$3(method);
                        }
                    });
                    addHeaderMethod.invoke(builder, "Proxy-Authorization", HttpProxy.sCredential);
                    Method buildMethod = HttpProxy.sReflectFinder.findMethod(builder.getClass(), new ReflectFinder.MethodFilter() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$HttpProxy$Hook2$E70urM77duIT0Bg0-mbrxC2WOK8
                        @Override // com.applisto.appcloner.classes.secondary.util.ReflectFinder.MethodFilter
                        public final boolean accept(Method method) {
                            return HttpProxy.Hook2.lambda$authenticateHook$4(requestClass, method);
                        }
                    });
                    return buildMethod.invoke(builder, new Object[0]);
                }
            } catch (Throwable t) {
                Log.w(HttpProxy.TAG, t);
            }
            return Hooking.callInstanceOrigin(authenticateBackup, thiz, new Object[]{route, response});
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ boolean lambda$authenticateHook$3(Method m) {
            Class<?>[] parameterTypes = m.getParameterTypes();
            return parameterTypes.length == 2 && String.class.equals(parameterTypes[0]) && String.class.equals(parameterTypes[1]);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ boolean lambda$authenticateHook$4(Class requestClass, Method m) {
            Class<?>[] parameterTypes = m.getParameterTypes();
            return parameterTypes.length == 0 && requestClass.equals(m.getReturnType());
        }
    }

    private static Class getOkHttpClientClass() throws ClassNotFoundException {
        return Class.forName("okhttp3.OkHttpClient");
    }

    private static Class<?> getAuthenticatorClass() throws ClassNotFoundException {
        return Class.forName("okhttp3.Authenticator");
    }

    @HookReflectClass("com.android.okhttp.internal.io.RealConnection")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook3 {
        @HookMethodBackup("createTunnelRequest")
        static Method createTunnelRequestBackup;

        @HookMethod("createTunnelRequest")
        public static Object createTunnelRequestHook(Object thiz) throws Throwable {
            Object request = Hooking.callInstanceOrigin(createTunnelRequestBackup, thiz, new Object[0]);
            String str = HttpProxy.TAG;
            Log.i(str, "createTunnelRequestHook; request: " + request);
            try {
                Field f = request.getClass().getDeclaredField("headers");
                f.setAccessible(true);
                Object headers = f.get(request);
                Field namesAndValuesField = headers.getClass().getDeclaredField("namesAndValues");
                namesAndValuesField.setAccessible(true);
                String[] namesAndValues = (String[]) namesAndValuesField.get(headers);
                List<String> list = new ArrayList<>(Arrays.asList(namesAndValues));
                list.add("Proxy-Authorization");
                list.add(HttpProxy.sCredential);
                String str2 = HttpProxy.TAG;
                Log.i(str2, "createTunnelRequestHook; list: " + list);
                String[] namesAndValues2 = (String[]) list.toArray(new String[0]);
                namesAndValuesField.set(headers, namesAndValues2);
            } catch (Throwable t) {
                Log.w(HttpProxy.TAG, t);
            }
            return request;
        }
    }
}
