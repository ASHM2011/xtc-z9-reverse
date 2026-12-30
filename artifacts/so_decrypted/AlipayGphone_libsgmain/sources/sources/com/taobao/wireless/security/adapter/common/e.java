package com.taobao.wireless.security.adapter.common;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/AlipayGphone_libsgmain/classes.dex */
public class e {
    private static String h = "SGLib";
    private FileChannel a = null;
    private FileLock b = null;
    private RandomAccessFile c = null;
    private File d = null;
    private boolean e;
    private String f;
    private Context g;

    public e(Context context, String str) {
        this.e = true;
        this.f = null;
        this.g = null;
        this.g = context;
        this.f = str;
        this.e = c();
    }

    private boolean c() {
        try {
            File filesDir = this.g.getFilesDir();
            if ((filesDir != null && filesDir.exists()) || ((filesDir = this.g.getFilesDir()) != null && filesDir.exists())) {
                String absolutePath = filesDir.getAbsolutePath();
                this.d = new File(absolutePath + "/" + this.f);
                if (!this.d.exists()) {
                    this.d.createNewFile();
                }
            }
        } catch (Exception unused) {
            if (this.d != null && !this.d.exists()) {
                try {
                    this.d.createNewFile();
                } catch (Exception unused2) {
                }
            }
        }
        return this.d != null && this.d.exists();
    }

    public boolean a() {
        if (!this.e) {
            this.e = c();
            if (!this.e) {
                return true;
            }
        }
        try {
            if (this.d != null) {
                this.c = new RandomAccessFile(this.d, "rw");
                this.a = this.c.getChannel();
                this.b = this.a.lock();
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean b() {
        boolean z = true;
        if (this.e) {
            try {
                if (this.b != null) {
                    this.b.release();
                    this.b = null;
                }
            } catch (IOException unused) {
                z = false;
            }
            try {
                if (this.a != null) {
                    this.a.close();
                    this.a = null;
                }
            } catch (IOException unused2) {
                z = false;
            }
            try {
                if (this.c != null) {
                    this.c.close();
                    this.c = null;
                }
                return z;
            } catch (IOException unused3) {
                return false;
            }
        }
        return true;
    }
}
