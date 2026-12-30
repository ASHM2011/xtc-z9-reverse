package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.telecom.PhoneAccountHandle;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.SystemServiceHook;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ChangeImeiImsiHideSimOperatorInfo {
    private static final String TAG = ChangeImeiImsiHideSimOperatorInfo.class.getSimpleName();

    public void install(Context context, String changeImei, boolean changeImeiRandomizeClone, String customImei, String changeImsi, boolean changeImsiRandomizeClone, String customImsi, boolean hideSimOperatorInfo, int seed) {
        String str = TAG;
        Log.i(str, "install; changeImei: " + changeImei + ", changeImeiRandomizeClone: " + changeImeiRandomizeClone + ", , customImei: " + customImei + ", changeImsi: " + changeImsi + ", changeImsiRandomizeClone: " + changeImsiRandomizeClone + ", , customImsi: " + customImsi + ", hideSimOperatorInfo: " + hideSimOperatorInfo + ", seed: " + seed);
        try {
            String baseHashString = seed == 0 ? ChangeAndroidId.getBaseHashString(context) : Integer.toString(seed);
            String str2 = TAG;
            Log.i(str2, "install; baseHashString: " + baseHashString);
            StringBuilder sb = new StringBuilder();
            sb.append(baseHashString);
            sb.append(changeImeiRandomizeClone ? getRandomizeCloneString(context) : "");
            int imeiHash = sb.toString().hashCode();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(baseHashString);
            sb2.append(changeImsiRandomizeClone ? getRandomizeCloneString(context) : "");
            int imsiHash = sb2.toString().hashCode();
            TelephonyManager oldTelephonyManager = (TelephonyManager) context.getSystemService("phone");
            Object telephonyManager = new TelephonyManagerWrapper(context, changeImei, changeImeiRandomizeClone, customImei, changeImsi, changeImsiRandomizeClone, customImsi, hideSimOperatorInfo, imeiHash, imsiHash, oldTelephonyManager);
            SystemServiceHook.install(context, "phone", TelephonyManager.class, telephonyManager);
            Log.i(TAG, "install; TelephonyManager hook installed");
            if (hideSimOperatorInfo) {
                HideSubscriptionInfo.install(context);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    public static String getRandomizeCloneString(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle metaData = applicationInfo.metaData;
            String cloneTimestamp = metaData.getString("com.applisto.appcloner.cloneTimestamp");
            if (cloneTimestamp != null) {
                return cloneTimestamp;
            }
            return "";
        } catch (Exception e) {
            Log.w(TAG, e);
            return "";
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private class TelephonyManagerWrapper extends TelephonyManager {
        private final String mChangeImei;
        private final boolean mChangeImeiRandomizeClone;
        private final String mChangeImsi;
        private final boolean mChangeImsiRandomizeClone;
        private final Context mContext;
        private final String mCustomImei;
        private final String mCustomImsi;
        private final boolean mHideSimOperatorInfo;
        private final int mImeiHash;
        private final int mImsiHash;
        private final TelephonyManager mOldTelephonyManager;

        private TelephonyManagerWrapper(Context context, String changeImei, boolean changeImeiRandomizeClone, String customImei, String changeImsi, boolean changeImsiRandomizeClone, String customImsi, boolean hideSimOperatorInfo, int imeiHash, int imsiHash, TelephonyManager oldTelephonyManager) {
            super(context);
            this.mContext = context;
            this.mChangeImei = changeImei;
            this.mChangeImeiRandomizeClone = changeImeiRandomizeClone;
            this.mCustomImei = customImei;
            this.mChangeImsi = changeImsi;
            this.mChangeImsiRandomizeClone = changeImsiRandomizeClone;
            this.mCustomImsi = customImsi;
            this.mHideSimOperatorInfo = hideSimOperatorInfo;
            this.mImeiHash = imeiHash;
            this.mImsiHash = imsiHash;
            this.mOldTelephonyManager = oldTelephonyManager;
        }

        @Override // android.telephony.TelephonyManager
        public TelephonyManager createForSubscriptionId(int subId) {
            TelephonyManager oldTelephonyManager = super.createForSubscriptionId(subId);
            return new TelephonyManagerWrapper(this.mContext, this.mChangeImei, this.mChangeImeiRandomizeClone, this.mCustomImei, this.mChangeImsi, this.mChangeImsiRandomizeClone, this.mCustomImsi, this.mHideSimOperatorInfo, this.mImeiHash, this.mImsiHash, oldTelephonyManager);
        }

        @Override // android.telephony.TelephonyManager
        public TelephonyManager createForPhoneAccountHandle(PhoneAccountHandle phoneAccountHandle) {
            TelephonyManager oldTelephonyManager = super.createForPhoneAccountHandle(phoneAccountHandle);
            return new TelephonyManagerWrapper(this.mContext, this.mChangeImei, this.mChangeImeiRandomizeClone, this.mCustomImei, this.mChangeImsi, this.mChangeImsiRandomizeClone, this.mCustomImsi, this.mHideSimOperatorInfo, this.mImeiHash, this.mImsiHash, oldTelephonyManager);
        }

        @Override // android.telephony.TelephonyManager
        public String getDeviceId() {
            Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; ");
            if ("HIDE".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; HIDE IMEI");
                return null;
            } else if ("RANDOM".equals(this.mChangeImei) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; RANDOM IMEI");
                return fixImei(change(this.mOldTelephonyManager.getDeviceId(), this.mImeiHash));
            } else if ("CUSTOM".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; CUSTOM IMEI");
                return this.mCustomImei;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; NO_CHANGE IMEI");
                return this.mOldTelephonyManager.getDeviceId();
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getDeviceId(int slotIndex) {
            String str = ChangeImeiImsiHideSimOperatorInfo.TAG;
            Log.i(str, "getDeviceId; slotIndex: " + slotIndex);
            if ("HIDE".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; HIDE IMEI");
                return null;
            } else if ("RANDOM".equals(this.mChangeImei) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; RANDOM IMEI");
                return fixImei(change(this.mOldTelephonyManager.getDeviceId(slotIndex), this.mImeiHash + (slotIndex * 1000)));
            } else if ("CUSTOM".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; CUSTOM IMEI");
                return this.mCustomImei;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getDeviceId; NO_CHANGE IMEI");
                return this.mOldTelephonyManager.getDeviceId(slotIndex);
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getImei() {
            Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; ");
            if ("HIDE".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; HIDE IMEI");
                return null;
            } else if ("RANDOM".equals(this.mChangeImei) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; RANDOM IMEI");
                return fixImei(change(this.mOldTelephonyManager.getImei(), this.mImeiHash));
            } else if ("CUSTOM".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; CUSTOM IMEI");
                return this.mCustomImei;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; NO_CHANGE IMEI");
                return this.mOldTelephonyManager.getImei();
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getImei(int slotIndex) {
            String str = ChangeImeiImsiHideSimOperatorInfo.TAG;
            Log.i(str, "getImei; slotIndex: " + slotIndex);
            if ("HIDE".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; HIDE IMEI");
                return null;
            } else if ("RANDOM".equals(this.mChangeImei) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; RANDOM IMEI");
                return fixImei(change(this.mOldTelephonyManager.getImei(slotIndex), this.mImeiHash + (slotIndex * 1000)));
            } else if ("CUSTOM".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; CUSTOM IMEI");
                return this.mCustomImei;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getImei; NO_CHANGE IMEI");
                return this.mOldTelephonyManager.getImei(slotIndex);
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getMeid() {
            Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; ");
            if ("HIDE".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; HIDE IMEI");
                return null;
            } else if ("RANDOM".equals(this.mChangeImei) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; RANDOM IMEI");
                return fixImei(change(this.mOldTelephonyManager.getMeid(), this.mImeiHash));
            } else if ("CUSTOM".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; CUSTOM IMEI");
                return this.mCustomImei;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; NO_CHANGE IMEI");
                return this.mOldTelephonyManager.getMeid();
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getMeid(int slotIndex) {
            String str = ChangeImeiImsiHideSimOperatorInfo.TAG;
            Log.i(str, "getMeid; slotIndex: " + slotIndex);
            if ("HIDE".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; HIDE IMEI");
                return null;
            } else if ("RANDOM".equals(this.mChangeImei) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; RANDOM IMEI");
                return fixImei(change(this.mOldTelephonyManager.getMeid(slotIndex), this.mImeiHash + (slotIndex * 1000)));
            } else if ("CUSTOM".equals(this.mChangeImei)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; CUSTOM IMEI");
                return this.mCustomImei;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getMeid; NO_CHANGE IMEI");
                return this.mOldTelephonyManager.getMeid(slotIndex);
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getSubscriberId(int subId) {
            String str = ChangeImeiImsiHideSimOperatorInfo.TAG;
            Log.i(str, "getSubscriberId; subId: " + subId);
            if ("HIDE".equals(this.mChangeImsi)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSubscriberId; hide IMSI...");
                return null;
            } else if ("RANDOM".equals(this.mChangeImsi) && this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSubscriberId; random IMSI...");
                return change(this.mOldTelephonyManager.getSubscriberId(subId), this.mImsiHash + (subId * 1000));
            } else if ("CUSTOM".equals(this.mChangeImsi)) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSubscriberId; custom IMSI...");
                return this.mCustomImsi;
            } else if (this.mOldTelephonyManager != null) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSubscriberId; not hiding IMSI");
                return this.mOldTelephonyManager.getSubscriberId(subId);
            } else {
                return null;
            }
        }

        @Override // android.telephony.TelephonyManager
        public String getLine1Number() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getLine1Number; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getLine1Number() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getVoiceMailNumber() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getVoiceMailNumber; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getVoiceMailNumber() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getNai() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNai; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getNai() : "";
        }

        @Override // android.telephony.TelephonyManager
        public List<NeighboringCellInfo> getNeighboringCellInfo() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNeighboringCellInfo; hiding...");
                return new ArrayList();
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            if (telephonyManager != null) {
                return telephonyManager.getNeighboringCellInfo();
            }
            return new ArrayList();
        }

        @Override // android.telephony.TelephonyManager
        public List<CellInfo> getAllCellInfo() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getAllCellInfo; hiding...");
                return new ArrayList();
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            if (telephonyManager != null) {
                return telephonyManager.getAllCellInfo();
            }
            return new ArrayList();
        }

        @Override // android.telephony.TelephonyManager
        public CellLocation getCellLocation() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getCellLocation; hiding...");
                return null;
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            if (telephonyManager != null) {
                return telephonyManager.getCellLocation();
            }
            return null;
        }

        @Override // android.telephony.TelephonyManager
        public String getNetworkOperator() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNetworkOperator; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getNetworkOperator() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getNetworkOperator(int subId) {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNetworkOperator; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getNetworkOperator(subId) : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getNetworkCountryIso() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNetworkCountryIso; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getNetworkCountryIso() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getNetworkOperatorName() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNetworkOperatorName; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getNetworkSpecifier() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getNetworkSpecifier; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getNetworkSpecifier() : "";
        }

        @Override // android.telephony.TelephonyManager
        public int getSimCarrierId() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimCarrierId; hiding...");
                return -1;
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            if (telephonyManager != null) {
                return telephonyManager.getSimCarrierId();
            }
            return -1;
        }

        @Override // android.telephony.TelephonyManager
        public CharSequence getSimCarrierIdName() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimCarrierIdName; hiding...");
                return null;
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            if (telephonyManager != null) {
                return telephonyManager.getSimCarrierIdName();
            }
            return null;
        }

        @Override // android.telephony.TelephonyManager
        public String getSimCountryIso() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimCountryIso; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getSimCountryIso() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getSimOperator() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimOperator; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getSimOperator() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getSimOperatorName() {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimOperatorName; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getSimOperatorName() : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getSimOperatorName(int subId) {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimOperatorName; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getSimOperatorName(subId) : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getSimOperatorNameForPhone(int phoneId) {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimOperatorNameForPhone; hiding...");
                return "";
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            return telephonyManager != null ? telephonyManager.getSimOperatorNameForPhone(phoneId) : "";
        }

        @Override // android.telephony.TelephonyManager
        public String getSimSerialNumber(int subId) {
            if (this.mHideSimOperatorInfo) {
                Log.i(ChangeImeiImsiHideSimOperatorInfo.TAG, "getSimSerialNumber; hiding...");
                return null;
            }
            TelephonyManager telephonyManager = this.mOldTelephonyManager;
            if (telephonyManager != null) {
                return telephonyManager.getSimSerialNumber(subId);
            }
            return null;
        }

        private String change(String old, int hash) {
            if (TextUtils.isEmpty(old)) {
                return old;
            }
            StringBuilder b = new StringBuilder(old);
            String s = Integer.toString(Math.abs(hash));
            int l = s.length();
            for (int n = 0; n < l; n++) {
                try {
                    b.setCharAt((b.length() - l) + n, s.charAt(n));
                } catch (Exception e) {
                }
            }
            String str = ChangeImeiImsiHideSimOperatorInfo.TAG;
            Log.i(str, "change; old: " + old + ", hash: " + hash + ", b: " + ((Object) b));
            return b.toString();
        }

        private String fixImei(String imei) {
            try {
                PackageInfo packageInfo = this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0);
                long firstInstallTime = packageInfo.firstInstallTime;
                if (firstInstallTime > 1580252400000L) {
                    int imeiCheckDigit = getImeiCheckDigit(imei);
                    return imei.substring(0, imei.length() - 1) + imeiCheckDigit;
                }
                return imei;
            } catch (Exception e) {
                Log.w(ChangeImeiImsiHideSimOperatorInfo.TAG, e);
                return imei;
            }
        }

        private int getImeiCheckDigit(String imeiPrefix) {
            int sum = 0;
            for (int i = 13; i >= 0; i--) {
                String sDigit = imeiPrefix.substring(i, i + 1);
                int digit = Integer.valueOf(sDigit).intValue();
                if (i % 2 == 0) {
                    sum += digit;
                } else {
                    sum += sumOfDigits(digit * 2);
                }
            }
            return (sum * 9) % 10;
        }

        private int sumOfDigits(int number) {
            int sum = 0;
            while (number > 0) {
                sum += number % 10;
                number /= 10;
            }
            return sum;
        }
    }
}
