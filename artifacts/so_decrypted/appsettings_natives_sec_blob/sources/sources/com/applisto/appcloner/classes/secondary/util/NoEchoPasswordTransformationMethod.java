package com.applisto.appcloner.classes.secondary.util;

import android.graphics.Rect;
import android.text.GetChars;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class NoEchoPasswordTransformationMethod extends PasswordTransformationMethod {
    private static final char DOT = 8226;

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence source, View view) {
        return new PasswordCharSequence(source);
    }

    @Override // android.text.method.PasswordTransformationMethod, android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence sourceText, boolean focused, int direction, Rect previouslyFocusedRect) {
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private static class PasswordCharSequence implements CharSequence, GetChars {
        private CharSequence mSource;

        private PasswordCharSequence(CharSequence source) {
            this.mSource = source;
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.mSource.length();
        }

        @Override // java.lang.CharSequence
        public char charAt(int i) {
            return NoEchoPasswordTransformationMethod.DOT;
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int start, int end) {
            char[] buf = new char[end - start];
            getChars(start, end, buf, 0);
            return new String(buf);
        }

        @Override // java.lang.CharSequence
        public String toString() {
            return subSequence(0, length()).toString();
        }

        @Override // android.text.GetChars
        public void getChars(int start, int end, char[] dest, int off) {
            TextUtils.getChars(this.mSource, start, end, dest, off);
            for (int i = start; i < end; i++) {
                dest[(i - start) + off] = NoEchoPasswordTransformationMethod.DOT;
            }
        }
    }
}
