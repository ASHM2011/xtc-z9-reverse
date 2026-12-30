package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.AddPadding;
import com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook;
import com.applisto.appcloner.classes.secondary.util.Log;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AddPadding {
    private static final String TAG = AddPadding.class.getSimpleName();

    public static void install(Context context, int leftPadding, int topPadding, int rightPadding, int bottomPadding, boolean inversePadding) {
        String str = TAG;
        Log.i(str, "install; leftPadding: " + leftPadding + ", topPadding: " + topPadding + ", rightPadding: " + rightPadding + ", bottomPadding: " + bottomPadding + ", inversePadding: " + inversePadding);
        new AnonymousClass1(leftPadding, topPadding, rightPadding, bottomPadding, inversePadding).install(context);
    }

    /* renamed from: com.applisto.appcloner.classes.secondary.AddPadding$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    static class AnonymousClass1 extends DecorViewConstructorHook {
        final /* synthetic */ int val$bottomPadding;
        final /* synthetic */ boolean val$inversePadding;
        final /* synthetic */ int val$leftPadding;
        final /* synthetic */ int val$rightPadding;
        final /* synthetic */ int val$topPadding;

        AnonymousClass1(int i, int i2, int i3, int i4, boolean z) {
            this.val$leftPadding = i;
            this.val$topPadding = i2;
            this.val$rightPadding = i3;
            this.val$bottomPadding = i4;
            this.val$inversePadding = z;
        }

        @Override // com.applisto.appcloner.classes.secondary.util.DecorViewConstructorHook
        protected void onDecorViewConstructed(final View decorView) {
            StackTraceElement[] stackTrace;
            for (StackTraceElement element : new Exception().getStackTrace()) {
                if ("android.app.ActivityThread".equals(element.getClassName()) && "performLaunchActivity".equals(element.getMethodName())) {
                    final int i = this.val$leftPadding;
                    final int i2 = this.val$topPadding;
                    final int i3 = this.val$rightPadding;
                    final int i4 = this.val$bottomPadding;
                    final boolean z = this.val$inversePadding;
                    decorView.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AddPadding$1$CB9lTN4qvJ1SIBDQ1DeXoOuioTI
                        @Override // java.lang.Runnable
                        public final void run() {
                            AddPadding.AnonymousClass1.lambda$onDecorViewConstructed$0(decorView, i, i2, i3, i4, z);
                        }
                    });
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onDecorViewConstructed$0(View decorView, int leftPadding, int topPadding, int rightPadding, int bottomPadding, boolean inversePadding) {
            WindowManager windowManager;
            ViewGroup.LayoutParams layoutParams;
            int w = decorView.getWidth();
            int h = decorView.getHeight();
            if ((w == 0 || h == 0) && (windowManager = (WindowManager) decorView.getContext().getSystemService("window")) != null) {
                Point displaySize = new Point();
                windowManager.getDefaultDisplay().getSize(displaySize);
                String str = AddPadding.TAG;
                Log.i(str, "onDecorViewConstructed; displaySize: " + displaySize);
                w = displaySize.x;
                h = displaySize.y;
            }
            int l = (w * leftPadding) / 100;
            int t = (h * topPadding) / 100;
            int r = (w * rightPadding) / 100;
            int b = (h * bottomPadding) / 100;
            String str2 = AddPadding.TAG;
            Log.i(str2, "onDecorViewConstructed; w: " + w + ", h: " + h + ", l: " + l + ", t: " + t + ", r: " + r + ", b: " + b);
            if (inversePadding) {
                View contentView = decorView.findViewById(16908290);
                if (contentView != null && (layoutParams = contentView.getLayoutParams()) != null) {
                    int x = -l;
                    int y = -t;
                    int width = w + l + r;
                    int height = h + t + b;
                    contentView.setX(x);
                    contentView.setY(y);
                    layoutParams.width = width;
                    layoutParams.height = height;
                    String str3 = AddPadding.TAG;
                    Log.i(str3, "onDecorViewConstructed; x: " + x + ", y: " + y + ", width: " + width + ", height: " + height);
                    return;
                }
                return;
            }
            decorView.setPadding(l, t, r, b);
        }
    }
}
