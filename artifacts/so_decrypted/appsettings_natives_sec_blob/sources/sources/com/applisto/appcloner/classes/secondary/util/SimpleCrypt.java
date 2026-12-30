package com.applisto.appcloner.classes.secondary.util;

import android.util.Base64;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SimpleCrypt {
    private String mKey;

    public SimpleCrypt(String key) {
        this.mKey = key;
    }

    public String encrypt(String plainText) {
        try {
            Cipher cipher = getCipher(1);
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            return Base64.encodeToString(encryptedBytes, 0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] encrypt(byte[] plainBytes) {
        try {
            Cipher cipher = getCipher(1);
            return cipher.doFinal(plainBytes);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public InputStream encrypt(InputStream in) {
        try {
            Cipher cipher = getCipher(1);
            return new CipherInputStream(in, cipher);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public OutputStream encrypt(OutputStream os) {
        try {
            Cipher cipher = getCipher(1);
            return new CipherOutputStream(os, cipher);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String decrypt(String encryptedText) throws IOException {
        try {
            Cipher cipher = getCipher(2);
            byte[] plainBytes = cipher.doFinal(Base64.decode(encryptedText, 0));
            return new String(plainBytes);
        } catch (Exception e) {
            throw new IOException(e.toString());
        }
    }

    public byte[] decrypt(byte[] encryptedBytes) throws IOException {
        try {
            Cipher cipher = getCipher(2);
            return cipher.doFinal(encryptedBytes);
        } catch (Exception e) {
            throw new IOException(e.toString());
        }
    }

    public InputStream decrypt(InputStream in) throws IOException {
        try {
            Cipher cipher = getCipher(2);
            return new CipherInputStream(in, cipher);
        } catch (Exception e) {
            throw new IOException(e.toString());
        }
    }

    public OutputStream decrypt(OutputStream os) throws IOException {
        try {
            Cipher cipher = getCipher(2);
            return new CipherOutputStream(os, cipher);
        } catch (Exception e) {
            throw new IOException(e.toString());
        }
    }

    private Cipher getCipher(int cipherMode) throws Exception {
        SecretKeySpec keySpecification = new SecretKeySpec(this.mKey.getBytes("UTF-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(cipherMode, keySpecification);
        return cipher;
    }
}
