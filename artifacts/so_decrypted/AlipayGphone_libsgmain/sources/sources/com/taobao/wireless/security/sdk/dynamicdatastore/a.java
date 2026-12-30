package com.taobao.wireless.security.sdk.dynamicdatastore;

import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class a implements IDynamicDataStoreComponent {
    private IDynamicDataStoreComponent a;

    public a(ISecurityGuardPlugin iSecurityGuardPlugin) {
        this.a = (IDynamicDataStoreComponent) iSecurityGuardPlugin.getInterface(IDynamicDataStoreComponent.class);
    }

    public boolean getBoolean(String str) {
        try {
            return this.a.getBoolean(str);
        } catch (SecException e) {
            e.printStackTrace();
            return false;
        }
    }

    public byte[] getByteArray(String str) {
        try {
            return this.a.getByteArray(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] getByteArrayDDp(String str) {
        try {
            return this.a.getByteArrayDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] getByteArrayDDpEx(String str, int i) {
        try {
            return this.a.getByteArrayDDpEx(str, i);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public float getFloat(String str) {
        try {
            return this.a.getFloat(str);
        } catch (SecException e) {
            e.printStackTrace();
            return -1.0f;
        }
    }

    public int getInt(String str) {
        try {
            return this.a.getInt(str);
        } catch (SecException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public long getLong(String str) {
        try {
            return this.a.getLong(str);
        } catch (SecException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public String getString(String str) {
        try {
            return this.a.getString(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getStringDDp(String str) {
        try {
            return this.a.getStringDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getStringDDpEx(String str, int i) {
        try {
            return this.a.getStringDDpEx(str, i);
        } catch (SecException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int putBoolean(String str, boolean z) {
        try {
            return this.a.putBoolean(str, z);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int putByteArray(String str, byte[] bArr) {
        try {
            return this.a.putByteArray(str, bArr);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int putByteArrayDDp(String str, byte[] bArr) {
        try {
            return this.a.putByteArrayDDp(str, bArr);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean putByteArrayDDpEx(String str, byte[] bArr, int i) {
        try {
            return this.a.putByteArrayDDpEx(str, bArr, i);
        } catch (SecException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int putFloat(String str, float f) {
        try {
            return this.a.putFloat(str, f);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int putInt(String str, int i) {
        try {
            return this.a.putInt(str, i);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int putLong(String str, long j) {
        try {
            return this.a.putLong(str, j);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int putString(String str, String str2) {
        try {
            return this.a.putString(str, str2);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int putStringDDp(String str, String str2) {
        try {
            return this.a.putStringDDp(str, str2);
        } catch (SecException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean putStringDDpEx(String str, String str2, int i) {
        try {
            return this.a.putStringDDpEx(str, str2, i);
        } catch (SecException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void removeBoolean(String str) {
        try {
            this.a.removeBoolean(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeByteArray(String str) {
        try {
            this.a.removeByteArray(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeByteArrayDDp(String str) {
        try {
            this.a.removeByteArrayDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeByteArrayDDpEx(String str, int i) {
        try {
            this.a.removeByteArrayDDpEx(str, i);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeFloat(String str) {
        try {
            this.a.removeFloat(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeInt(String str) {
        try {
            this.a.removeInt(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeLong(String str) {
        try {
            this.a.removeLong(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeString(String str) {
        try {
            this.a.removeString(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeStringDDp(String str) {
        try {
            this.a.removeStringDDp(str);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }

    public void removeStringDDpEx(String str, int i) {
        try {
            this.a.removeStringDDpEx(str, i);
        } catch (SecException e) {
            e.printStackTrace();
        }
    }
}
