package android.telephony;

import android.content.Context;
import android.telecom.PhoneAccountHandle;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class TelephonyManager {
    public static final int NETWORK_TYPE_LTE = 13;
    public static final int NETWORK_TYPE_UNKNOWN = 0;

    public TelephonyManager(Context context) {
    }

    public TelephonyManager createForSubscriptionId(int subId) {
        return null;
    }

    public TelephonyManager createForPhoneAccountHandle(PhoneAccountHandle phoneAccountHandle) {
        return null;
    }

    public String getDeviceId() {
        return null;
    }

    public String getDeviceId(int slotIndex) {
        return null;
    }

    public String getImei() {
        return null;
    }

    public String getImei(int slotIndex) {
        return null;
    }

    public String getMeid() {
        return null;
    }

    public String getMeid(int slotIndex) {
        return null;
    }

    public String getSubscriberId() {
        return null;
    }

    public String getSubscriberId(int subId) {
        return null;
    }

    public String getLine1Number() {
        return null;
    }

    public String getVoiceMailNumber() {
        return null;
    }

    public String getNai() {
        return null;
    }

    public List<NeighboringCellInfo> getNeighboringCellInfo() {
        return null;
    }

    public List<CellInfo> getAllCellInfo() {
        return null;
    }

    public CellLocation getCellLocation() {
        return null;
    }

    public String getNetworkOperator() {
        return null;
    }

    public String getNetworkOperator(int subId) {
        return null;
    }

    public String getNetworkCountryIso() {
        return null;
    }

    public String getNetworkOperatorName() {
        return null;
    }

    public String getNetworkSpecifier() {
        return null;
    }

    public int getSimCarrierId() {
        return 0;
    }

    public CharSequence getSimCarrierIdName() {
        return null;
    }

    public String getSimCountryIso() {
        return null;
    }

    public String getSimOperator() {
        return null;
    }

    public String getSimOperatorName() {
        return null;
    }

    public String getSimOperatorName(int subId) {
        return null;
    }

    public String getSimOperatorNameForPhone(int phoneId) {
        return null;
    }

    public String getSimSerialNumber() {
        return null;
    }

    public String getSimSerialNumber(int subId) {
        return null;
    }
}
