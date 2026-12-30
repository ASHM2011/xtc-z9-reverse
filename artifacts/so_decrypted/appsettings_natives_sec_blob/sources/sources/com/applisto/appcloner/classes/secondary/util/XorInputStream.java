package com.applisto.appcloner.classes.secondary.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class XorInputStream extends BufferedInputStream {
    private int index;
    private byte[] key;

    public XorInputStream(InputStream in, byte[] key) {
        super(in);
        this.key = key;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = super.read();
        if (i >= 0) {
            if (this.index >= this.key.length) {
                this.index = 0;
            }
            byte[] bArr = this.key;
            int i2 = this.index;
            this.index = i2 + 1;
            return bArr[i2] ^ i;
        }
        return i;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] buf, int off, int len) throws IOException {
        int r = super.read(buf, off, len);
        if (r > 0) {
            for (int i = 0; i < r; i++) {
                if (this.index >= this.key.length) {
                    this.index = 0;
                }
                byte b = buf[i + off];
                byte[] bArr = this.key;
                int i2 = this.index;
                this.index = i2 + 1;
                buf[i + off] = (byte) (b ^ bArr[i2]);
            }
        }
        return r;
    }
}
