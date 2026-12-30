package com.alibaba.wireless.security.middletierplugin.open.fc.strategy;

import com.alibaba.wireless.security.middletierplugin.open.fc.C0032;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0034;
import com.alibaba.wireless.security.middletierplugin.open.fc.C0036;
import com.alibaba.wireless.security.middletierplugin.open.fc.InterfaceC0038;
import com.alibaba.wireless.security.middletierplugin.open.fc.strategy.C0026;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* renamed from: com.alibaba.wireless.security.middletierplugin.open.fc.strategy.б  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0029 {

    /* renamed from: щ  reason: contains not printable characters */
    private static final String f146 = "BXLOG";

    /* renamed from: ъ  reason: contains not printable characters */
    private static Random f147 = new Random();

    /* renamed from: ы  reason: contains not printable characters */
    private static final boolean f148 = false;

    /* renamed from: а  reason: contains not printable characters */
    private int f149;

    /* renamed from: д  reason: contains not printable characters */
    private long f153;

    /* renamed from: и  reason: contains not printable characters */
    private IStrategyCallback f157;

    /* renamed from: м  reason: contains not printable characters */
    private HashMap f161;

    /* renamed from: б  reason: contains not printable characters */
    private long f150 = 0;

    /* renamed from: в  reason: contains not printable characters */
    private boolean f151 = false;

    /* renamed from: г  reason: contains not printable characters */
    private boolean f152 = false;

    /* renamed from: е  reason: contains not printable characters */
    private String f154 = "";

    /* renamed from: ё  reason: contains not printable characters */
    private long f174 = 10000;

    /* renamed from: ж  reason: contains not printable characters */
    private int f155 = 0;

    /* renamed from: з  reason: contains not printable characters */
    private int f156 = 1;

    /* renamed from: й  reason: contains not printable characters */
    private boolean f158 = false;

    /* renamed from: к  reason: contains not printable characters */
    private C0026.EnumC0027 f159 = C0026.EnumC0027.FAIL;

    /* renamed from: л  reason: contains not printable characters */
    private long f160 = 0;

    /* renamed from: н  reason: contains not printable characters */
    private String f162 = null;

    /* renamed from: о  reason: contains not printable characters */
    private AtomicBoolean f163 = new AtomicBoolean(false);

    /* renamed from: п  reason: contains not printable characters */
    private int f164 = 0;

    /* renamed from: р  reason: contains not printable characters */
    private String f165 = "";

    /* renamed from: с  reason: contains not printable characters */
    private boolean f166 = false;

    /* renamed from: т  reason: contains not printable characters */
    private boolean f167 = false;

    /* renamed from: у  reason: contains not printable characters */
    private boolean f168 = false;

    /* renamed from: ф  reason: contains not printable characters */
    private float f169 = 1.0f;

    /* renamed from: х  reason: contains not printable characters */
    private float f170 = 1.0f;

    /* renamed from: ц  reason: contains not printable characters */
    private String f171 = "";

    /* renamed from: ч  reason: contains not printable characters */
    private int f172 = 0;

    /* renamed from: ш  reason: contains not printable characters */
    private String f173 = "";

    public C0029(int i, HashMap hashMap, IStrategyCallback iStrategyCallback, int i2) {
        String str;
        this.f149 = -1;
        this.f153 = 0L;
        this.f157 = null;
        this.f161 = null;
        this.f149 = i;
        this.f161 = new HashMap();
        this.f157 = iStrategyCallback;
        try {
            this.f153 = f147.nextLong();
            r0 = "[StrategyItem][Init] content : " + hashMap.toString();
            m67(hashMap, i2);
        } catch (Exception e) {
            C0032.m110(InterfaceC0038.f236, 2303, 0L, "" + e.getMessage(), "Strategyitem", null, "" + this.f153, C0036.m113(i2, hashMap, this.f154, C0036.f214, C0036.f216), (C0032.m101(i2, hashMap) ? 6 : 0) + 1, false);
            str = "[StrategyItem][Init] SesseionID: " + this.f153 + "   BXUserReport: Strategyitem exception = " + e.getMessage();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01de, code lost:
        if (r0 == 1) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a3  */
    /* renamed from: ц  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m67(HashMap hashMap, int i) {
        String str;
        boolean z;
        long j;
        boolean equalsIgnoreCase;
        Object obj;
        String str2;
        int i2;
        Object obj2;
        List list;
        String str3;
        if (this.f149 == C0034.EnumC0035.NC.m111() || this.f149 == C0034.EnumC0035.FL.m111() || this.f149 == C0034.EnumC0035.SG.m111()) {
            if (hashMap.containsKey(C0036.f203)) {
                Object obj3 = hashMap.get(C0036.f203);
                if (i != 0) {
                    if (i == 1) {
                        obj3 = ((List) obj3).get(0);
                    }
                }
                str = (String) obj3;
                long j2 = 0;
                if (C0036.f223.equals(str)) {
                    if (hashMap.containsKey(C0036.f204)) {
                        Object obj4 = hashMap.get(C0036.f204);
                        if (i == 0) {
                            j = this.f153;
                        } else if (i == 1) {
                            j = this.f153;
                            obj4 = ((List) obj4).get(0);
                        }
                        z = C0036.m118(j, (String) obj4);
                    } else {
                        z = this.f153 % ((long) C0036.f225) == 0;
                    }
                    this.f166 = z;
                } else {
                    this.f166 = true;
                    this.f167 = true;
                }
                if (hashMap.containsKey(C0036.f205)) {
                    Object obj5 = hashMap.get(C0036.f205);
                    if (i != 0) {
                        if (i == 1) {
                            obj5 = ((List) obj5).get(0);
                        }
                    }
                    this.f158 = "true".equals((String) obj5);
                }
                this.f159 = !this.f158 ? C0026.EnumC0027.RETRY : C0026.EnumC0027.FAIL;
                if (this.f149 == C0034.EnumC0035.FL.m111()) {
                    this.f160 |= C0026.EnumC0028.FL.m66();
                }
                if (hashMap.containsKey(C0036.f206)) {
                    Object obj6 = hashMap.get(C0036.f206);
                    if (i != 0) {
                        if (i == 1) {
                            obj6 = ((List) obj6).get(0);
                        }
                        this.f160 |= this.f150;
                    }
                    this.f150 = Long.parseLong((String) obj6);
                    this.f160 |= this.f150;
                }
                equalsIgnoreCase = C0036.f222.equalsIgnoreCase(str);
                this.f151 = equalsIgnoreCase;
                if (equalsIgnoreCase) {
                    this.f160 |= C0026.EnumC0028.LOGIN.m66();
                }
                if (hashMap.containsKey(C0036.f207)) {
                    Object obj7 = hashMap.get(C0036.f207);
                    if (i != 0) {
                        if (i == 1) {
                            obj7 = ((List) obj7).get(0);
                        }
                    }
                    this.f168 = "false".equals((String) obj7);
                }
                if (hashMap.containsKey(C0036.f218)) {
                    Object obj8 = hashMap.get(C0036.f218);
                    if (i != 0) {
                        if (i == 1) {
                            obj8 = ((List) obj8).get(0);
                        }
                    }
                    this.f169 = Float.parseFloat((String) obj8);
                }
                if (hashMap.containsKey(C0036.f219)) {
                    Object obj9 = hashMap.get(C0036.f219);
                    if (i != 0) {
                        if (i == 1) {
                            obj9 = ((List) obj9).get(0);
                        }
                    }
                    this.f170 = Float.parseFloat((String) obj9);
                }
                if (!hashMap.containsKey(C0036.f228) || hashMap.containsKey(C0036.f208)) {
                    obj = hashMap.get(C0036.f228);
                    if (obj == null) {
                        obj = hashMap.get(C0036.f208);
                    }
                    if (obj != null) {
                        if (i != 0) {
                            if (i == 1) {
                                obj = ((List) obj).get(0);
                            }
                        }
                        this.f154 = (String) obj;
                    }
                }
                str2 = this.f154;
                if (str2 != null && !str2.isEmpty()) {
                    this.f152 = true;
                }
                if (hashMap.containsKey(C0036.f210)) {
                    Object obj10 = hashMap.get(C0036.f210);
                    if (i != 0) {
                        if (i == 1) {
                            obj10 = ((List) obj10).get(0);
                        }
                    }
                    this.f155 = Integer.parseInt((String) obj10);
                }
                i2 = this.f155;
                if (i2 != 0) {
                    if (hashMap.containsKey(C0036.f209)) {
                        Object obj11 = hashMap.get(C0036.f209);
                        if (i != 0) {
                            if (i == 1) {
                                obj11 = ((List) obj11).get(0);
                            }
                        }
                        j2 = Integer.parseInt((String) obj11);
                        this.f174 = j2;
                    }
                    this.f161.put(C0036.f209, Long.valueOf(this.f174));
                    if (hashMap.containsKey(C0036.f220)) {
                        Object obj12 = hashMap.get(C0036.f220);
                        if (i != 0) {
                            if (i == 1) {
                                obj12 = ((List) obj12).get(0);
                            }
                        }
                        this.f156 = Integer.parseInt((String) obj12);
                    }
                    if (hashMap.containsKey(C0036.f211)) {
                        Object obj13 = hashMap.get(C0036.f211);
                        if (i != 0) {
                            if (i == 1) {
                                obj13 = ((List) obj13).get(0);
                            }
                        }
                        this.f164 = Integer.parseInt((String) obj13);
                    }
                    if (hashMap.containsKey(C0036.f217)) {
                        Object obj14 = hashMap.get(C0036.f217);
                        if (i != 0) {
                            if (i == 1) {
                                obj14 = ((List) obj14).get(0);
                            }
                        }
                        this.f172 = Integer.parseInt((String) obj14);
                    }
                    if (hashMap.containsKey(C0036.f212)) {
                        String str4 = null;
                        Object obj15 = hashMap.get(C0036.f212);
                        if (i == 0) {
                            str4 = (String) obj15;
                        } else if (i == 1) {
                            str4 = (String) ((List) obj15).get(0);
                        }
                        if (str4 != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(C0036.f212, str4);
                                this.f162 = jSONObject.toString();
                            } catch (Exception e) {
                                String str5 = "[StrategyItem][parseContent] Exception: " + e.getMessage();
                            }
                        }
                    }
                    if (hashMap.containsKey(C0036.f215)) {
                        if (i == 0) {
                            str3 = String.valueOf(hashMap.get(C0036.f215));
                        } else if (i == 1 && (list = (List) hashMap.get(C0036.f215)) != null && list.size() != 0) {
                            str3 = (String) list.get(0);
                        }
                        this.f171 = str3;
                    }
                    String str6 = this.f162;
                    if (str6 != null) {
                        this.f161.put(C0036.f213, str6);
                    }
                    if (hashMap.containsKey(C0036.f221) && (obj2 = hashMap.get(C0036.f221)) != null) {
                        if (i != 0) {
                            if (i == 1) {
                                obj2 = ((List) obj2).get(0);
                            }
                        }
                        this.f173 = (String) obj2;
                    }
                }
            }
            str = "";
            long j22 = 0;
            if (C0036.f223.equals(str)) {
            }
            if (hashMap.containsKey(C0036.f205)) {
            }
            this.f159 = !this.f158 ? C0026.EnumC0027.RETRY : C0026.EnumC0027.FAIL;
            if (this.f149 == C0034.EnumC0035.FL.m111()) {
            }
            if (hashMap.containsKey(C0036.f206)) {
            }
            equalsIgnoreCase = C0036.f222.equalsIgnoreCase(str);
            this.f151 = equalsIgnoreCase;
            if (equalsIgnoreCase) {
            }
            if (hashMap.containsKey(C0036.f207)) {
            }
            if (hashMap.containsKey(C0036.f218)) {
            }
            if (hashMap.containsKey(C0036.f219)) {
            }
            if (!hashMap.containsKey(C0036.f228)) {
            }
            obj = hashMap.get(C0036.f228);
            if (obj == null) {
            }
            if (obj != null) {
            }
            str2 = this.f154;
            if (str2 != null) {
                this.f152 = true;
            }
            if (hashMap.containsKey(C0036.f210)) {
            }
            i2 = this.f155;
            if (i2 != 0) {
            }
        } else {
            this.f159 = C0026.EnumC0027.SUCCESS;
        }
        this.f165 = C0036.m113(i, hashMap, this.f154, C0036.f214, C0036.f216);
    }

    /* renamed from: а  reason: contains not printable characters */
    public boolean m68(boolean z) {
        return this.f163.getAndSet(z);
    }

    /* renamed from: б  reason: contains not printable characters */
    public int m69() {
        return this.f164;
    }

    /* renamed from: в  reason: contains not printable characters */
    public int m70() {
        return this.f149;
    }

    /* renamed from: г  reason: contains not printable characters */
    public long m71() {
        return this.f150;
    }

    /* renamed from: д  reason: contains not printable characters */
    public String m72() {
        return this.f173;
    }

    /* renamed from: е  reason: contains not printable characters */
    public String m73() {
        return this.f165;
    }

    /* renamed from: ж  reason: contains not printable characters */
    public C0026.EnumC0027 m74() {
        return this.f159;
    }

    /* renamed from: з  reason: contains not printable characters */
    public long m75() {
        return this.f160;
    }

    /* renamed from: и  reason: contains not printable characters */
    public HashMap m76() {
        return this.f161;
    }

    /* renamed from: й  reason: contains not printable characters */
    public String m77() {
        return this.f154;
    }

    /* renamed from: к  reason: contains not printable characters */
    public long m78() {
        return this.f153;
    }

    /* renamed from: л  reason: contains not printable characters */
    public IStrategyCallback m79() {
        return this.f157;
    }

    /* renamed from: м  reason: contains not printable characters */
    public float m80() {
        return this.f169;
    }

    /* renamed from: н  reason: contains not printable characters */
    public float m81() {
        return this.f170;
    }

    /* renamed from: о  reason: contains not printable characters */
    public int m82() {
        return this.f156;
    }

    /* renamed from: п  reason: contains not printable characters */
    public String m83() {
        return this.f171;
    }

    /* renamed from: р  reason: contains not printable characters */
    public boolean m84() {
        return this.f168;
    }

    /* renamed from: с  reason: contains not printable characters */
    public boolean m85() {
        return this.f151;
    }

    /* renamed from: т  reason: contains not printable characters */
    public boolean m86() {
        return this.f152;
    }

    /* renamed from: у  reason: contains not printable characters */
    public boolean m87() {
        return this.f167;
    }

    /* renamed from: ф  reason: contains not printable characters */
    public boolean m88() {
        return this.f158;
    }

    /* renamed from: х  reason: contains not printable characters */
    public boolean m89() {
        return this.f166;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ч  reason: contains not printable characters */
    public String m90() {
        StringBuilder sb = new StringBuilder();
        sb.append("mBXLogin = ");
        sb.append(this.f151);
        sb.append(", mBXUI = ");
        sb.append(this.f152);
        sb.append(", mNeedRetry = ");
        sb.append(this.f158);
        sb.append(", mBXMainCode = ");
        sb.append(this.f149);
        sb.append(", mSessionId = ");
        sb.append(this.f153);
        sb.append(", mLocation = ");
        sb.append(this.f154.length() > 1000 ? this.f154.substring(0, 1000) : this.f154);
        sb.append(",  mExtraInfo = ");
        HashMap hashMap = this.f161;
        sb.append(hashMap == null ? "" : hashMap.toString());
        sb.append(", mExpectSubAction = ");
        sb.append(this.f160);
        sb.append(", mExpectMainAction = ");
        sb.append(this.f159);
        sb.append(", mApiTimeout = ");
        sb.append(this.f164);
        sb.append(", mBXUUID = ");
        sb.append(this.f165);
        sb.append(", mHideCloseBtn = ");
        sb.append(this.f168);
        sb.append(", mBXHeightNew = ");
        sb.append(this.f170);
        sb.append(", mCoverClose = ");
        sb.append(this.f156);
        sb.append(", mBXSubtype = ");
        sb.append(this.f173);
        return sb.toString();
    }

    /* renamed from: ё  reason: contains not printable characters */
    public int m91() {
        return this.f172;
    }
}
