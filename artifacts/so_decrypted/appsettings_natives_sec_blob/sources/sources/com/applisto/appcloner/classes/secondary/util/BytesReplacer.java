package com.applisto.appcloner.classes.secondary.util;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BytesReplacer {
    private Map<byte[], byte[]> mReplacements;

    public BytesReplacer() {
        this.mReplacements = new HashMap();
    }

    public BytesReplacer(String from, String to, Charset... charsets) {
        this.mReplacements = new HashMap();
        addReplacement(from, to, charsets);
    }

    public BytesReplacer(byte[] from, byte[] to) {
        this.mReplacements = new HashMap();
        addReplacement(from, to);
    }

    public BytesReplacer(Map<byte[], byte[]> replacements) {
        this.mReplacements = new HashMap();
        for (byte[] from : replacements.keySet()) {
            byte[] to = replacements.get(from);
            if (from.length != to.length) {
                throw new IllegalArgumentException("Different from/to lengths");
            }
        }
        this.mReplacements = replacements;
    }

    public void addReplacement(String from, String to, Charset... charsets) {
        for (Charset charset : charsets) {
            addReplacement(from.getBytes(charset), to.getBytes(charset));
        }
    }

    public void addReplacement(byte[] from, byte[] to) {
        if (from.length != to.length) {
            throw new IllegalArgumentException("Different from/to lengths");
        }
        this.mReplacements.put(from, to);
    }

    public boolean replace(byte[] bytes) {
        return replace(bytes, Integer.MAX_VALUE);
    }

    public boolean replace(byte[] bytes, int maxReplacements) {
        boolean replaced = false;
        for (byte[] from : this.mReplacements.keySet()) {
            byte[] to = this.mReplacements.get(from);
            int offset = 0;
            int replacements = 0;
            while (replacements < maxReplacements) {
                int pos = indexOf(bytes, from, offset);
                if (pos != -1) {
                    System.arraycopy(to, 0, bytes, pos, to.length);
                    offset = pos + to.length;
                    replacements++;
                    replaced = true;
                }
            }
        }
        return replaced;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001a, code lost:
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int indexOf(byte[] bytes, byte[] search, int offset) {
        if (search.length == 0) {
            return 0;
        }
        int i = offset;
        while (i < (bytes.length - search.length) + 1) {
            for (int j = 0; j < search.length; j++) {
                if (bytes[i + j] != search[j]) {
                    break;
                }
            }
            return i;
        }
        return -1;
    }
}
