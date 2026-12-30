package com.alibaba.minilibc.android;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/Quark_libsgmain/classes.dex */
public class HttpClientResult {
    public String mExceptionString;
    public int mResponseCode;
    public String mString;

    public HttpClientResult(String str, int i) {
        this.mString = str;
        this.mResponseCode = i;
    }

    public HttpClientResult(String str, int i, Throwable th) {
        this.mString = str;
        this.mResponseCode = i;
        if (th != null) {
            this.mExceptionString = th.toString();
        }
    }
}
