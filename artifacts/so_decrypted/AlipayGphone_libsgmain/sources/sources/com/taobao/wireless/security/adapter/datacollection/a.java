package com.taobao.wireless.security.adapter.datacollection;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a {
    private static TelephonyManager a = null;
    private static Context b = null;
    private static boolean c = false;

    @SuppressLint({"NewApi"})
    public static String a() {
        List<CellInfo> d;
        try {
            d = d();
        } catch (Throwable th) {
            if (c) {
                Log.i("LifeCycle", "getCellLocationNeighbourInfox error occured ... ");
                th.printStackTrace();
            }
        }
        if (d == null) {
            return null;
        }
        int size = d.size();
        if (c) {
            Log.i("LifeCycle", "getCellLocationNeighbourInfox begin ... " + size);
        }
        if (d != null && size != 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(size);
            for (int i = 0; i < size; i++) {
                CellInfo cellInfo = d.get(i);
                if (cellInfo != null) {
                    if (c) {
                        Log.i("LifeCycle", "getCellLocationNeighbourInfo middle " + cellInfo.toString());
                    }
                    byte[] c2 = c(cellInfo, true);
                    if (c2 != null) {
                        dataOutputStream.writeInt((int) (cellInfo.getTimeStamp() / 1000000000));
                        dataOutputStream.write(c2);
                    }
                }
            }
            dataOutputStream.close();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        }
        return null;
    }

    private static String a(CellLocation cellLocation) {
        if (cellLocation instanceof GsmCellLocation) {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            int cid = gsmCellLocation.getCid();
            return String.format(Locale.US, "{\"cellType\":\"GSM\", \"param\":{\"lac\":%d, \"cid\":%d}}", Integer.valueOf(gsmCellLocation.getLac()), Integer.valueOf(cid));
        } else if (cellLocation instanceof CdmaCellLocation) {
            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
            int baseStationLatitude = cdmaCellLocation.getBaseStationLatitude();
            int baseStationLongitude = cdmaCellLocation.getBaseStationLongitude();
            int networkId = cdmaCellLocation.getNetworkId();
            int systemId = cdmaCellLocation.getSystemId();
            return String.format(Locale.US, "{\"cellType\":\"CDMA\", \"param\":{\"lat\":%d, \"lon\":%d, \"bid\":%d, \"nid\":%d, \"sid\":%d}}", Integer.valueOf(baseStationLatitude), Integer.valueOf(baseStationLongitude), Integer.valueOf(cdmaCellLocation.getBaseStationId()), Integer.valueOf(networkId), Integer.valueOf(systemId));
        } else {
            return null;
        }
    }

    private static String a(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            trim = null;
        }
        if (trim.charAt(0) == '\"' || trim.charAt(0) == '[' || trim.charAt(0) == '{') {
            return trim;
        }
        return "\"" + trim + "\"";
    }

    public static void a(Context context) {
        if (context == null || a != null) {
            return;
        }
        b = context;
        try {
            a = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
        }
    }

    @TargetApi(18)
    private static byte[] a(CellInfo cellInfo, boolean z) {
        if (cellInfo instanceof CellInfoWcdma) {
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
            int dbm = cellSignalStrength != null ? cellSignalStrength.getDbm() : 0;
            CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
            if (cellIdentity != null) {
                int cid = cellIdentity.getCid();
                int lac = cellIdentity.getLac();
                int mnc = cellIdentity.getMnc();
                int mcc = cellIdentity.getMcc();
                if (c) {
                    Log.i("LifeCycle", "wcdma type " + cid + " " + lac + " " + mnc + " " + mcc + " " + dbm);
                }
                return z ? a("WCDMA", cellInfoWcdma.isRegistered(), dbm, lac, cid, mnc, mcc) : String.format(Locale.US, "{\"cellType\":\"%s\", \"param\":{\"lac\":%d, \"cid\":%d, \"mnc\":%d, \"mcc\":%d, \"strength\", %d}}", "WCDMA", Integer.valueOf(lac), Integer.valueOf(cid), Integer.valueOf(mnc), Integer.valueOf(mcc), Integer.valueOf(dbm)).getBytes();
            }
            return null;
        }
        return null;
    }

    private static byte[] a(String str, boolean z, int i, int i2, int i3, int i4) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeInt(i2);
            dataOutputStream.writeInt(i3);
            dataOutputStream.writeInt(i4);
            dataOutputStream.writeShort(i);
            dataOutputStream.writeByte(z ? 1 : 0);
            dataOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable unused) {
                return byteArray;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static byte[] a(String str, boolean z, int i, int i2, int i3, int i4, int i5) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeBytes(str);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeInt(i2);
            dataOutputStream.writeInt(i3);
            dataOutputStream.writeShort(i4);
            dataOutputStream.writeShort(i5);
            dataOutputStream.writeShort(i);
            dataOutputStream.writeByte(z ? 1 : 0);
            dataOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable unused) {
                return byteArray;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    public static String b() {
        String str;
        try {
            List<CellInfo> d = d();
            if (d != null && d.size() != 0) {
                for (int i = 0; i < d.size(); i++) {
                    CellInfo cellInfo = d.get(i);
                    if (cellInfo.isRegistered()) {
                        str = a(new String(c(cellInfo, false)));
                        break;
                    }
                }
            }
            str = null;
            if (str != null) {
                return str;
            }
        } catch (Throwable unused) {
        }
        try {
            CellLocation cellLocation = a.getCellLocation();
            if (cellLocation != null) {
                return a(a(cellLocation));
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    @TargetApi(17)
    private static byte[] b(CellInfo cellInfo, boolean z) {
        int dbm;
        String str;
        int ci;
        int tac;
        int mnc;
        int mcc;
        Locale locale;
        String str2;
        Object[] objArr;
        boolean isRegistered;
        String format;
        if (cellInfo instanceof CellInfoCdma) {
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            CellSignalStrengthCdma cellSignalStrength = cellInfoCdma.getCellSignalStrength();
            int cdmaDbm = cellSignalStrength != null ? cellSignalStrength.getCdmaDbm() : 0;
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity == null) {
                return null;
            }
            int basestationId = cellIdentity.getBasestationId();
            int latitude = cellIdentity.getLatitude();
            int longitude = cellIdentity.getLongitude();
            int networkId = cellIdentity.getNetworkId();
            int systemId = cellIdentity.getSystemId();
            if (c) {
                Log.i("LifeCycle", "cdma type " + basestationId + " " + latitude + " " + longitude + " " + networkId + " " + systemId + " " + cdmaDbm);
            }
            if (z) {
                return a("CDMA", cellInfoCdma.isRegistered(), cdmaDbm, basestationId, networkId, systemId);
            }
            format = String.format(Locale.US, "{\"cellType\":\"%s\", \"param\":{\"lat\":%d, \"lon\":%d, \"bid\":%d, \"nid\":%d, \"sid\":%d, \"strength\": %d}}", "CDMA", Integer.valueOf(latitude), Integer.valueOf(longitude), Integer.valueOf(basestationId), Integer.valueOf(networkId), Integer.valueOf(systemId), Integer.valueOf(cdmaDbm));
        } else if (cellInfo instanceof CellInfoGsm) {
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
            dbm = cellSignalStrength2 != null ? cellSignalStrength2.getDbm() : 0;
            str = "GSM";
            CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
            if (cellIdentity2 == null) {
                return null;
            }
            ci = cellIdentity2.getCid();
            tac = cellIdentity2.getLac();
            mnc = cellIdentity2.getMnc();
            mcc = cellIdentity2.getMcc();
            if (z) {
                isRegistered = cellInfoGsm.isRegistered();
                return a(str, isRegistered, dbm, tac, ci, mnc, mcc);
            }
            locale = Locale.US;
            str2 = "{\"cellType\":\"%s\", \"param\":{\"lac\":%d, \"cid\":%d, \"mnc\":%d, \"mcc\":%d, \"strength\", %d}}";
            objArr = new Object[]{"GSM", Integer.valueOf(tac), Integer.valueOf(ci), Integer.valueOf(mnc), Integer.valueOf(mcc), Integer.valueOf(dbm)};
            format = String.format(locale, str2, objArr);
        } else if (!(cellInfo instanceof CellInfoLte)) {
            return null;
        } else {
            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
            CellSignalStrengthLte cellSignalStrength3 = cellInfoLte.getCellSignalStrength();
            dbm = cellSignalStrength3 != null ? cellSignalStrength3.getDbm() : 0;
            str = "LTE";
            CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
            if (cellIdentity3 == null) {
                return null;
            }
            ci = cellIdentity3.getCi();
            tac = cellIdentity3.getTac();
            mnc = cellIdentity3.getMnc();
            mcc = cellIdentity3.getMcc();
            if (z) {
                isRegistered = cellInfoLte.isRegistered();
                return a(str, isRegistered, dbm, tac, ci, mnc, mcc);
            }
            locale = Locale.US;
            str2 = "{\"cellType\":\"%s\", \"param\":{\"tac\":%d, \"cid\":%d, \"mnc\":%d, \"mcc\":%d, \"strength\": %d}}";
            objArr = new Object[]{"LTE", Integer.valueOf(tac), Integer.valueOf(ci), Integer.valueOf(mnc), Integer.valueOf(mcc), Integer.valueOf(dbm)};
            format = String.format(locale, str2, objArr);
        }
        return format.getBytes();
    }

    private static boolean c() {
        Method method;
        if (Build.VERSION.SDK_INT < 23 || b.getApplicationInfo().targetSdkVersion < 23) {
            return false;
        }
        try {
            if (b == null || (method = Context.class.getMethod("checkSelfPermission", String.class)) == null) {
                return false;
            }
            return ((Integer) method.invoke(b, "android.permission.ACCESS_COARSE_LOCATION")).intValue() == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static byte[] c(CellInfo cellInfo, boolean z) {
        byte[] a2 = Build.VERSION.SDK_INT >= 18 ? a(cellInfo, z) : null;
        return a2 == null ? b(cellInfo, z) : a2;
    }

    private static List<CellInfo> d() {
        TelephonyManager telephonyManager;
        try {
            if (c() && (telephonyManager = a) != null && Build.VERSION.SDK_INT >= 17) {
                return telephonyManager.getAllCellInfo();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
