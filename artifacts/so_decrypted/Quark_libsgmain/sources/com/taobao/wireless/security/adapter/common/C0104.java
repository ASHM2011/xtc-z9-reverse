package com.taobao.wireless.security.adapter.common;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
/* renamed from: com.taobao.wireless.security.adapter.common.г  reason: contains not printable characters */
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class C0104 {

    /* renamed from: ж  reason: contains not printable characters */
    private static String f587 = "SGLib";

    /* renamed from: а  reason: contains not printable characters */
    private FileChannel f588 = null;

    /* renamed from: б  reason: contains not printable characters */
    private FileLock f589 = null;

    /* renamed from: в  reason: contains not printable characters */
    private RandomAccessFile f590 = null;

    /* renamed from: г  reason: contains not printable characters */
    private File f591 = null;

    /* renamed from: д  reason: contains not printable characters */
    private boolean f592;

    /* renamed from: е  reason: contains not printable characters */
    private String f593;

    /* renamed from: ё  reason: contains not printable characters */
    private Context f594;

    public C0104(Context context, String str) {
        this.f592 = true;
        this.f593 = null;
        this.f594 = null;
        this.f594 = context;
        this.f593 = str;
        this.f592 = m325();
    }

    /* renamed from: б  reason: contains not printable characters */
    private boolean m325() {
        try {
            File filesDir = this.f594.getFilesDir();
            if ((filesDir != null && filesDir.exists()) || ((filesDir = this.f594.getFilesDir()) != null && filesDir.exists())) {
                String absolutePath = filesDir.getAbsolutePath();
                File file = new File(absolutePath + "/" + this.f593);
                this.f591 = file;
                if (!file.exists()) {
                    this.f591.createNewFile();
                }
            }
        } catch (Exception unused) {
            File file2 = this.f591;
            if (file2 != null && !file2.exists()) {
                try {
                    this.f591.createNewFile();
                } catch (Exception unused2) {
                }
            }
        }
        File file3 = this.f591;
        return file3 != null && file3.exists();
    }

    /* renamed from: а  reason: contains not printable characters */
    public boolean m326() {
        boolean z = true;
        if (!this.f592) {
            boolean m325 = m325();
            this.f592 = m325;
            if (!m325) {
                return true;
            }
        }
        try {
            if (this.f591 != null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(this.f591, "rw");
                this.f590 = randomAccessFile;
                FileChannel channel = randomAccessFile.getChannel();
                this.f588 = channel;
                this.f589 = channel.lock();
            } else {
                z = false;
            }
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: в  reason: contains not printable characters */
    public boolean m327() {
        boolean z = true;
        if (this.f592) {
            try {
                if (this.f589 != null) {
                    this.f589.release();
                    this.f589 = null;
                }
            } catch (IOException unused) {
                z = false;
            }
            try {
                if (this.f588 != null) {
                    this.f588.close();
                    this.f588 = null;
                }
            } catch (IOException unused2) {
                z = false;
            }
            try {
                if (this.f590 != null) {
                    this.f590.close();
                    this.f590 = null;
                }
                return z;
            } catch (IOException unused3) {
                return false;
            }
        }
        return true;
    }
}
