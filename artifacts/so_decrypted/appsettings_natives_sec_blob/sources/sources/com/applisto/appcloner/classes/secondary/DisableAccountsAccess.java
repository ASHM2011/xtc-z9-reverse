package com.applisto.appcloner.classes.secondary;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.Base64;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookClass;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.MethodParams;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableAccountsAccess {
    private static final String PREF_KEY_APP_CLONER_PRIVATE_ACCOUNTS = "app_cloner_private_accounts";
    private static final String TAG = DisableAccountsAccess.class.getSimpleName();
    private static HashMap<AccountKey, AccountValue> sAccounts = new HashMap<>();
    private static SharedPreferences sPreferences;

    public void install(Context context) {
        Log.i(TAG, "install; ");
        sPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        loadAccounts();
        Hooking.initHooking(context);
        Hooking.addHookClass(Hook.class);
    }

    @HookClass(AccountManager.class)
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethod("getAccounts")
        public static Account[] getAccountsHook(AccountManager thiz) {
            Log.i(DisableAccountsAccess.TAG, "getAccountsHook; ");
            List<Account> accounts = new ArrayList<>();
            for (AccountKey accountKey : DisableAccountsAccess.sAccounts.keySet()) {
                accounts.add(accountKey.toAccount());
            }
            return (Account[]) accounts.toArray(new Account[0]);
        }

        @MethodParams({String.class})
        @HookMethod("getAccountsByType")
        public static Account[] getAccountsByTypeHook(AccountManager thiz, String type) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "getAccountsByTypeHook; type: " + type);
            List<Account> accounts = new ArrayList<>();
            for (AccountKey accountKey : DisableAccountsAccess.sAccounts.keySet()) {
                if (type == null || type.equals(accountKey.type)) {
                    accounts.add(accountKey.toAccount());
                }
            }
            return (Account[]) accounts.toArray(new Account[0]);
        }

        @MethodParams({String.class, String.class, String[].class, Bundle.class, Activity.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("addAccount")
        public static AccountManagerFuture<Bundle> addAccountHook(AccountManager thiz, String accountType, String authTokenType, String[] requiredFeatures, Bundle addAccountOptions, Activity activity, AccountManagerCallback<Bundle> callback, Handler handler) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "addAccountHook; accountType: " + accountType + ", authTokenType: " + authTokenType + ", requiredFeatures: " + Arrays.toString(requiredFeatures) + ", addAccountOptions: " + addAccountOptions + ", activity: " + activity + ", callback: " + callback + ", handler: " + handler);
            String accountName = null;
            if (accountType != null) {
                accountName = UUID.randomUUID().toString();
                AccountValue accountValue = new AccountValue();
                accountValue.password = UUID.randomUUID().toString();
                accountValue.authToken = UUID.randomUUID().toString();
                DisableAccountsAccess.sAccounts.put(new AccountKey(new Account(accountName, accountType)), accountValue);
                DisableAccountsAccess.saveAccounts();
            }
            Bundle bundle = new Bundle();
            bundle.putString("authAccount", accountName);
            bundle.putString("accountType", accountType);
            AccountManagerFuture<Bundle> future = new MyAccountManagerFuture<>(bundle);
            DisableAccountsAccess.callCallbackBundle(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, String.class, Bundle.class})
        @HookMethod("addAccountExplicitly")
        public static boolean addAccountExplicitlyHook(AccountManager thiz, Account account, String password, Bundle userdata) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "addAccountExplicitlyHook; account: " + account + ", password: " + password + ", userdata: " + userdata);
            if (account == null) {
                return false;
            }
            AccountValue accountValue = new AccountValue();
            accountValue.password = password;
            if (userdata != null) {
                for (String key : userdata.keySet()) {
                    try {
                        accountValue.userData.put(key, userdata.getString(key));
                    } catch (Exception e) {
                        Log.w(DisableAccountsAccess.TAG, e);
                    }
                }
            }
            DisableAccountsAccess.sAccounts.put(new AccountKey(account), accountValue);
            DisableAccountsAccess.saveAccounts();
            return true;
        }

        @MethodParams({Account.class})
        @HookMethod("removeAccountExplicitly")
        public static boolean removeAccountExplicitlyHook(AccountManager thiz, Account account) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "removeAccountExplicitlyHook; account: " + account);
            if (account != null && DisableAccountsAccess.sAccounts.remove(new AccountKey(account)) != null) {
                DisableAccountsAccess.saveAccounts();
                return true;
            }
            return false;
        }

        @MethodParams({Account.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("removeAccount")
        public static AccountManagerFuture<Boolean> removeAccountHook1(AccountManager thiz, Account account, AccountManagerCallback<Boolean> callback, Handler handler) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "removeAccountHook1; account: " + account + ", callback: " + callback + ", handler: " + handler);
            boolean res = false;
            if (account != null && DisableAccountsAccess.sAccounts.remove(new AccountKey(account)) != null) {
                DisableAccountsAccess.saveAccounts();
                res = true;
            }
            AccountManagerFuture<Boolean> future = new MyAccountManagerFuture<>(Boolean.valueOf(res));
            DisableAccountsAccess.callCallbackBoolean(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, Activity.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("removeAccount")
        public static AccountManagerFuture<Bundle> removeAccountHook3(AccountManager thiz, Account account, Activity activity, AccountManagerCallback<Bundle> callback, Handler handler) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "removeAccountHook3; account: " + account + ", activity: " + activity + ", callback: " + callback + ", handler: " + handler);
            boolean res = false;
            if (account != null && DisableAccountsAccess.sAccounts.remove(new AccountKey(account)) != null) {
                DisableAccountsAccess.saveAccounts();
                res = true;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", res);
            AccountManagerFuture<Bundle> future = new MyAccountManagerFuture<>(bundle);
            DisableAccountsAccess.callCallbackBundle(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, String.class, String.class})
        @HookMethod("setUserData")
        public static void setUserDataHook(AccountManager thiz, Account account, String key, String value) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "setUserDataHook; account: " + account + ", key: " + key + ", value: " + value);
            AccountValue accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account));
            if (accountValue != null) {
                accountValue.userData.put(key, value);
            }
            DisableAccountsAccess.saveAccounts();
        }

        @MethodParams({Account.class, String.class})
        @HookMethod("getUserData")
        public static String getUserDataHook(AccountManager thiz, Account account, String key) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "getUserDataHook; account: " + account + ", key: " + key);
            AccountValue accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account));
            if (accountValue != null) {
                return accountValue.userData.get(key);
            }
            return null;
        }

        @MethodParams({Account.class})
        @HookMethod("getPassword")
        public static String getPasswordHook(AccountManager thiz, Account account) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "getPasswordHook; account: " + account);
            AccountValue accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account));
            if (accountValue != null) {
                return accountValue.password;
            }
            return null;
        }

        @MethodParams({Account.class, String.class})
        @HookMethod("setPassword")
        public static void setPasswordHook(AccountManager thiz, Account account, String password) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "setPasswordHook; account: " + account + ", password: " + password);
            AccountValue accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account));
            if (accountValue != null) {
                accountValue.password = password;
            }
        }

        @MethodParams({Account.class})
        @HookMethod("clearPassword")
        public static void clearPasswordHook(AccountManager thiz, Account account) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "clearPasswordHook; account: " + account);
            AccountValue accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account));
            if (accountValue != null) {
                accountValue.password = null;
            }
        }

        @MethodParams({Account.class, String.class, Bundle.class, Activity.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("updateCredentials")
        public static AccountManagerFuture<Bundle> updateCredentialsHook(AccountManager thiz, Account account, String authTokenType, Bundle options, Activity activity, AccountManagerCallback<Bundle> callback, Handler handler) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "updateCredentialsHook; account: " + account + ", authTokenType: " + authTokenType + ", options: " + options + ", activity: " + activity + ", callback: " + callback + ", handler: " + handler);
            boolean res = false;
            if (account != null && DisableAccountsAccess.sAccounts.containsKey(new AccountKey(account))) {
                DisableAccountsAccess.saveAccounts();
                res = true;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", res);
            AccountManagerFuture<Bundle> future = new MyAccountManagerFuture<>(bundle);
            DisableAccountsAccess.callCallbackBundle(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, String.class, String.class})
        @HookMethod("setAuthToken")
        public static void setAuthTokenHook(AccountManager thiz, Account account, String authTokenType, String authToken) {
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "setAuthTokenHook; account: " + account + ", authTokenType: " + authTokenType + ", authToken: " + authToken);
            AccountValue accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account));
            if (accountValue != null) {
                accountValue.authToken = authToken;
            }
            DisableAccountsAccess.saveAccounts();
        }

        @MethodParams({Account.class, String.class})
        @HookMethod("peekAuthToken")
        public static String peekAuthTokenHook(AccountManager thiz, Account account, String authTokenType) {
            AccountValue accountValue;
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "peekAuthTokenHook; account: " + account + ", authTokenType: " + authTokenType);
            if (account == null || (accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account))) == null) {
                return null;
            }
            String authToken = accountValue.authToken;
            return authToken;
        }

        @MethodParams({String.class, String.class})
        @HookMethod("invalidateAuthToken")
        public static void invalidateAuthTokenHook(AccountManager thiz, String accountType, String authToken) {
            AccountValue accountValue;
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "invalidateAuthTokenHook; accountType: " + accountType + ", authToken: " + authToken);
            if (accountType != null && authToken != null) {
                for (AccountKey accountKey : DisableAccountsAccess.sAccounts.keySet()) {
                    if (accountType.equals(accountKey.type) && (accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(accountKey)) != null) {
                        accountValue.authToken = null;
                    }
                }
                DisableAccountsAccess.saveAccounts();
            }
        }

        @MethodParams({Account.class, String.class, Bundle.class, Activity.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("getAuthToken")
        public static AccountManagerFuture<Bundle> getAuthTokenHook1(AccountManager thiz, Account account, String authTokenType, Bundle options, Activity activity, AccountManagerCallback<Bundle> callback, Handler handler) {
            AccountValue accountValue;
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "getAuthTokenHook1; account: " + account + ", authTokenType: " + authTokenType + ", options: " + options + ", activity: " + activity + ", callback: " + callback + ", handler: " + handler);
            String authToken = null;
            if (account != null && (accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account))) != null) {
                authToken = accountValue.authToken;
            }
            Bundle bundle = new Bundle();
            if (authToken != null) {
                bundle.putString("authAccount", account.name);
                bundle.putString("accountType", account.type);
                bundle.putString("authtoken", authToken);
            }
            AccountManagerFuture<Bundle> future = new MyAccountManagerFuture<>(bundle);
            DisableAccountsAccess.callCallbackBundle(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, String.class, boolean.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("getAuthToken")
        public static AccountManagerFuture<Bundle> getAuthTokenHook2(AccountManager thiz, Account account, String authTokenType, boolean notifyAuthFailure, AccountManagerCallback<Bundle> callback, Handler handler) {
            AccountValue accountValue;
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "getAuthTokenHook2; account: " + account + ", authTokenType: " + authTokenType + ", notifyAuthFailure: " + notifyAuthFailure + ", callback: " + callback + ", handler: " + handler);
            String authToken = null;
            if (account != null && (accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account))) != null) {
                authToken = accountValue.authToken;
            }
            Bundle bundle = new Bundle();
            if (authToken != null) {
                bundle.putString("authAccount", account.name);
                bundle.putString("accountType", account.type);
                bundle.putString("authtoken", authToken);
            }
            AccountManagerFuture<Bundle> future = new MyAccountManagerFuture<>(bundle);
            DisableAccountsAccess.callCallbackBundle(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, String.class, Bundle.class, boolean.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("getAuthToken")
        public static AccountManagerFuture<Bundle> getAuthTokenHook3(AccountManager thiz, Account account, String authTokenType, Bundle options, boolean notifyAuthFailure, AccountManagerCallback<Bundle> callback, Handler handler) {
            AccountValue accountValue;
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "getAuthTokenHook3; account: " + account + ", authTokenType: " + authTokenType + ", options: " + options + ", notifyAuthFailure: " + notifyAuthFailure + ", callback: " + callback + ", handler: " + handler);
            String authToken = null;
            if (account != null && (accountValue = (AccountValue) DisableAccountsAccess.sAccounts.get(new AccountKey(account))) != null) {
                authToken = accountValue.authToken;
            }
            Bundle bundle = new Bundle();
            if (authToken != null) {
                bundle.putString("authAccount", account.name);
                bundle.putString("accountType", account.type);
                bundle.putString("authtoken", authToken);
            }
            AccountManagerFuture<Bundle> future = new MyAccountManagerFuture<>(bundle);
            DisableAccountsAccess.callCallbackBundle(callback, future, handler);
            return future;
        }

        @MethodParams({Account.class, String.class, AccountManagerCallback.class, Handler.class})
        @HookMethod("renameAccount")
        public static AccountManagerFuture<Account> renameAccountHook(AccountManager thiz, Account account, String newName, AccountManagerCallback<Account> callback, Handler handler) {
            AccountValue accountValue;
            String str = DisableAccountsAccess.TAG;
            Log.i(str, "renameAccountHook; account: " + account + ", newName: " + newName + ", callback: " + callback + ", handler: " + handler);
            Account newAccount = null;
            if (account != null && (accountValue = (AccountValue) DisableAccountsAccess.sAccounts.remove(new AccountKey(account))) != null) {
                newAccount = new Account(newName, account.type);
                if (!DisableAccountsAccess.sAccounts.containsKey(new AccountKey(newAccount))) {
                    DisableAccountsAccess.sAccounts.put(new AccountKey(newAccount), accountValue);
                    DisableAccountsAccess.saveAccounts();
                } else {
                    newAccount = null;
                }
            }
            AccountManagerFuture<Account> future = new MyAccountManagerFuture<>(newAccount);
            DisableAccountsAccess.callCallbackAccount(callback, future, handler);
            return future;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class AccountKey implements Serializable {
        private static final long serialVersionUID = 1;
        final String name;
        final String type;

        AccountKey(Account account) {
            this.name = account.name;
            this.type = account.type;
        }

        Account toAccount() {
            return new Account(this.name, this.type);
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AccountKey that = (AccountKey) o;
            if (!this.name.equals(that.name)) {
                return false;
            }
            return this.type.equals(that.type);
        }

        public int hashCode() {
            int result = this.name.hashCode();
            return (result * 31) + this.type.hashCode();
        }

        public String toString() {
            return "AccountKey{name='" + this.name + "', type='" + this.type + "'}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class AccountValue implements Serializable {
        private static final long serialVersionUID = 1;
        String authToken;
        String password;
        Map<String, String> userData;

        private AccountValue() {
            this.userData = new HashMap();
        }

        public String toString() {
            return "AccountValue{password='" + this.password + "'authToken='" + this.authToken + "', userData=" + this.userData + '}';
        }
    }

    private static void loadAccounts() {
        try {
            String string = sPreferences.getString(PREF_KEY_APP_CLONER_PRIVATE_ACCOUNTS, "");
            String str = TAG;
            Log.i(str, "loadAccounts; string: " + string);
            sAccounts = (HashMap) fromString(string);
            String str2 = TAG;
            Log.i(str2, "loadAccounts; sAccounts: " + sAccounts);
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveAccounts() {
        try {
            String str = TAG;
            Log.i(str, "saveAccounts; sAccounts: " + sAccounts);
            String string = toString(sAccounts);
            String str2 = TAG;
            Log.i(str2, "saveAccounts; string: " + string);
            sPreferences.edit().putString(PREF_KEY_APP_CLONER_PRIVATE_ACCOUNTS, string).apply();
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private static String toString(Serializable o) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(o);
        oos.close();
        return Base64.encodeToString(baos.toByteArray(), 2);
    }

    private static Object fromString(String s) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(s, 2)));
        Object o = ois.readObject();
        ois.close();
        return o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callCallbackBoolean(final AccountManagerCallback<Boolean> callback, final AccountManagerFuture<Boolean> future, Handler handler) {
        if (callback != null) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableAccountsAccess$Ev8O4GkjjkO7rgD5NATRXqVyqM4
                @Override // java.lang.Runnable
                public final void run() {
                    callback.run(future);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callCallbackAccount(final AccountManagerCallback<Account> callback, final AccountManagerFuture<Account> future, Handler handler) {
        if (callback != null) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableAccountsAccess$wWnnMK37WUJaAaqn1nccnE9uBLY
                @Override // java.lang.Runnable
                public final void run() {
                    callback.run(future);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void callCallbackBundle(final AccountManagerCallback<Bundle> callback, final AccountManagerFuture<Bundle> future, Handler handler) {
        if (callback != null) {
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableAccountsAccess$wKMbJjuhb3Usdg-lsqZamueO-lE
                @Override // java.lang.Runnable
                public final void run() {
                    callback.run(future);
                }
            });
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private static class MyAccountManagerFuture<T> implements AccountManagerFuture<T> {
        private final T mResult;

        public MyAccountManagerFuture(T result) {
            this.mResult = result;
        }

        @Override // android.accounts.AccountManagerFuture
        public boolean cancel(boolean mayInterruptIfRunning) {
            return false;
        }

        @Override // android.accounts.AccountManagerFuture
        public boolean isCancelled() {
            return false;
        }

        @Override // android.accounts.AccountManagerFuture
        public boolean isDone() {
            return true;
        }

        @Override // android.accounts.AccountManagerFuture
        public T getResult() {
            return getResult(0L, null);
        }

        @Override // android.accounts.AccountManagerFuture
        public T getResult(long timeout, TimeUnit unit) {
            return this.mResult;
        }
    }
}
