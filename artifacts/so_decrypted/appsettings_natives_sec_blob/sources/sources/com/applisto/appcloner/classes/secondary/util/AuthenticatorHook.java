package com.applisto.appcloner.classes.secondary.util;

import android.content.Context;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.PasswordAuthentication;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AuthenticatorHook {
    private static final String TAG = AuthenticatorHook.class.getSimpleName();
    private static Method getPasswordAuthenticationMethod;
    private static Field requestingHostField;
    private static Field requestingPortField;
    private static Field requestingPromptField;
    private static Field requestingProtocolField;
    private static Field requestingSchemeField;
    private static Field requestingSiteField;
    private static Method resetMethod;
    private static String sHost;
    private static boolean sInstalled;
    private static Authenticator sOriginalAuthenticator;
    private static String sPassword;
    private static int sPort;
    private static String sUsername;
    private static Field theAuthenticatorField;

    static /* synthetic */ String access$200() {
        return TAG;
    }

    static {
        try {
            theAuthenticatorField = Authenticator.class.getDeclaredField("theAuthenticator");
            theAuthenticatorField.setAccessible(true);
            resetMethod = Authenticator.class.getDeclaredMethod("reset", new Class[0]);
            resetMethod.setAccessible(true);
            requestingHostField = Authenticator.class.getDeclaredField("requestingHost");
            requestingHostField.setAccessible(true);
            requestingSiteField = Authenticator.class.getDeclaredField("requestingSite");
            requestingSiteField.setAccessible(true);
            requestingPortField = Authenticator.class.getDeclaredField("requestingPort");
            requestingPortField.setAccessible(true);
            requestingProtocolField = Authenticator.class.getDeclaredField("requestingProtocol");
            requestingProtocolField.setAccessible(true);
            requestingPromptField = Authenticator.class.getDeclaredField("requestingPrompt");
            requestingPromptField.setAccessible(true);
            requestingSchemeField = Authenticator.class.getDeclaredField("requestingScheme");
            requestingSchemeField.setAccessible(true);
            getPasswordAuthenticationMethod = Authenticator.class.getDeclaredMethod("getPasswordAuthentication", new Class[0]);
            getPasswordAuthenticationMethod.setAccessible(true);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private static class MyAuthenticator extends Authenticator {
        private MyAuthenticator() {
        }

        @Override // java.net.Authenticator
        protected PasswordAuthentication getPasswordAuthentication() {
            String requestingHost = getRequestingHost();
            int requestingPort = getRequestingPort();
            if (AuthenticatorHook.sHost.equals(requestingHost) && AuthenticatorHook.sPort == requestingPort) {
                String str = AuthenticatorHook.TAG;
                Log.i(str, "getPasswordAuthentication; returning authentication; requestingHost: " + requestingHost + ", requestingPort: " + requestingPort);
                String str2 = AuthenticatorHook.TAG;
                Log.i(str2, "getPasswordAuthentication; ********** sUsername: " + AuthenticatorHook.sUsername + ", sPassword: " + AuthenticatorHook.sPassword);
                return new PasswordAuthentication(AuthenticatorHook.sUsername, AuthenticatorHook.sPassword.toCharArray());
            }
            return delegateRequestPasswordAuthentication(AuthenticatorHook.sOriginalAuthenticator, getRequestingHost(), getRequestingSite(), getRequestingPort(), getRequestingProtocol(), getRequestingPrompt(), getRequestingScheme());
        }

        private PasswordAuthentication delegateRequestPasswordAuthentication(Authenticator authenticator, String requestingHost, InetAddress requestingSite, int requestingPort, String requestingProtocol, String requestingPrompt, String requestingScheme) {
            PasswordAuthentication passwordAuthentication;
            if (authenticator != null) {
                synchronized (authenticator) {
                    AuthenticatorHook.resetMethod.invoke(authenticator, new Object[0]);
                    AuthenticatorHook.requestingHostField.set(authenticator, requestingHost);
                    AuthenticatorHook.requestingSiteField.set(authenticator, requestingSite);
                    AuthenticatorHook.requestingPortField.set(authenticator, Integer.valueOf(requestingPort));
                    AuthenticatorHook.requestingProtocolField.set(authenticator, requestingProtocol);
                    AuthenticatorHook.requestingPromptField.set(authenticator, requestingPrompt);
                    AuthenticatorHook.requestingSchemeField.set(authenticator, requestingScheme);
                    passwordAuthentication = (PasswordAuthentication) AuthenticatorHook.getPasswordAuthenticationMethod.invoke(authenticator, new Object[0]);
                }
                return passwordAuthentication;
            }
            return null;
        }
    }

    public static void install(Context context, String host, int port, String username, String password) {
        String str = TAG;
        Log.i(str, "install; host: " + host + ", port: " + port + ", username: " + username + ", password: " + password);
        try {
            if (!sInstalled) {
                sOriginalAuthenticator = (Authenticator) theAuthenticatorField.get(null);
                sHost = host;
                sPort = port;
                sUsername = username;
                sPassword = password;
                Authenticator.setDefault(new MyAuthenticator());
                Hooking.initHooking(context);
                Hooking.addHookClass(Hook.class);
                sInstalled = true;
            }
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }

    @HookClass(Authenticator.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @MethodParams({Authenticator.class})
        @HookMethod("setDefault")
        public static void setDefaultHook(Authenticator authenticator) {
            String str = AuthenticatorHook.TAG;
            Log.i(str, "setDefaultHook; authenticator: " + authenticator);
            Authenticator unused = AuthenticatorHook.sOriginalAuthenticator = authenticator;
        }

        public static void setDefaultHook(Class clazz, Authenticator authenticator) {
            setDefaultHook(authenticator);
        }
    }
}
