package com.applisto.appcloner.classes.secondary.util;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class XorOutputStream extends BufferedOutputStream {
    private int index;
    private byte[] key;

    public XorOutputStream(OutputStream os, byte[] key) {
        super(os);
        this.key = key;
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int b) throws IOException {
        if (this.index >= this.key.length) {
            this.index = 0;
        }
        byte[] bArr = this.key;
        int i = this.index;
        this.index = i + 1;
        super.write(bArr[i] ^ b);
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] b, int off, int len) throws IOException {
        for (int i = 0; i < len; i++) {
            if (this.index >= this.key.length) {
                this.index = 0;
            }
            byte b2 = b[i + off];
            byte[] bArr = this.key;
            int i2 = this.index;
            this.index = i2 + 1;
            b[i + off] = (byte) (b2 ^ bArr[i2]);
        }
        super.write(b, off, len);
    }
}
