package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.applisto.appcloner.classes.secondary.util.Action;
import com.applisto.appcloner.classes.secondary.util.DecorViewDispatchTouchEventHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.OnSwipeListener;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.lang.reflect.Field;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class SwipeToGoBack {
    private static View sDecorView;
    private static final String TAG = SwipeToGoBack.class.getSimpleName();
    private static Handler sHandler = new Handler();

    public static void install(Context context, final String direction, final String border, final boolean doubleBack) {
        String str = TAG;
        Log.i(str, "install; direction: " + direction + ", border: " + border + ", doubleBack: " + doubleBack);
        final WindowManager windowManager = (WindowManager) context.getSystemService("window");
        final GestureDetector detector = new GestureDetector(context, new OnSwipeListener() { // from class: com.applisto.appcloner.classes.secondary.SwipeToGoBack.1
            @Override // com.applisto.appcloner.classes.secondary.util.OnSwipeListener
            protected boolean onSwipe(OnSwipeListener.Direction swipeDirection, MotionEvent e1, MotionEvent e2) {
                Log.i(SwipeToGoBack.TAG, "onSwipe; swipeDirection: " + swipeDirection);
                if (direction.equals(swipeDirection.name())) {
                    try {
                        Field field = SwipeToGoBack.sDecorView.getClass().getDeclaredField("mWindow");
                        field.setAccessible(true);
                        Window window = (Window) field.get(SwipeToGoBack.sDecorView);
                        if (window != null) {
                            Display defaultDisplay = windowManager.getDefaultDisplay();
                            Point realScreenSize = Utils.getRealScreenSize(defaultDisplay);
                            float x = e1.getRawX();
                            float y = e1.getRawY();
                            if ("TOP".equals(border)) {
                                double d = y;
                                double d2 = realScreenSize.y;
                                Double.isNaN(d2);
                                if (d < d2 * 0.1d) {
                                    SwipeToGoBack.fireBack(window, doubleBack);
                                }
                            } else if ("BOTTOM".equals(border)) {
                                double d3 = y;
                                double d4 = realScreenSize.y;
                                double d5 = realScreenSize.y;
                                Double.isNaN(d5);
                                Double.isNaN(d4);
                                if (d3 > d4 - (d5 * 0.1d)) {
                                    SwipeToGoBack.fireBack(window, doubleBack);
                                }
                            } else if ("LEFT".equals(border)) {
                                double d6 = x;
                                double d7 = realScreenSize.x;
                                Double.isNaN(d7);
                                if (d6 < d7 * 0.1d) {
                                    SwipeToGoBack.fireBack(window, doubleBack);
                                }
                            } else if (!"RIGHT".equals(border)) {
                                SwipeToGoBack.fireBack(window, doubleBack);
                            } else {
                                double d8 = x;
                                double d9 = realScreenSize.x;
                                double d10 = realScreenSize.x;
                                Double.isNaN(d10);
                                Double.isNaN(d9);
                                if (d8 > d9 - (d10 * 0.1d)) {
                                    SwipeToGoBack.fireBack(window, doubleBack);
                                }
                            }
                        }
                        return false;
                    } catch (Exception e) {
                        Log.w(SwipeToGoBack.TAG, e);
                        return false;
                    }
                }
                return false;
            }
        });
        new DecorViewDispatchTouchEventHook() { // from class: com.applisto.appcloner.classes.secondary.SwipeToGoBack.2
            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewDispatchTouchEventHook
            protected Boolean dispatchTouchEventHook(View decorView, MotionEvent ev) {
                View unused = SwipeToGoBack.sDecorView = decorView;
                detector.onTouchEvent(ev);
                View unused2 = SwipeToGoBack.sDecorView = null;
                return null;
            }
        }.install(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fireBack(final Window window, boolean doubleBack) {
        Action.fireKey(window.getCallback(), 4);
        if (doubleBack) {
            sHandler.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$SwipeToGoBack$-mNxnhIl4I35X4wdufbqsWYx070
                @Override // java.lang.Runnable
                public final void run() {
                    Action.fireKey(window.getCallback(), 4);
                }
            }, 450L);
        }
    }
}
