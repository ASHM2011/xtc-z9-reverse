package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ScrollView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.DecorViewAttachedDetachedHook;
import com.applisto.appcloner.classes.secondary.util.DecorViewDispatchKeyEventHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AutoScroller {
    private static final int DELAY_MILLIS = 50;
    private static final int SCROLL_BY = 1;
    private static final int SCROLL_SPEED_INCREMENT = 1;
    private static final String TAG = AutoScroller.class.getSimpleName();
    private static Context sContext;
    private static int[] sLocation;
    private static Class<? extends View> sRecyclerViewClass;
    private static final Runnable sRunnable;
    private static int sScrollBy;
    private static int sScrollSpeed;
    private static View sScrollView;
    private static Properties sStringsProperties;
    private static Class<? extends View> sSupportRecyclerViewClass;

    static /* synthetic */ int access$308() {
        int i = sScrollSpeed;
        sScrollSpeed = i + 1;
        return i;
    }

    static {
        try {
            sRecyclerViewClass = Class.forName("androidx.recyclerview.widget.RecyclerView");
            Log.i(TAG, "sRecyclerViewClass: " + sRecyclerViewClass);
        } catch (Throwable th) {
        }
        try {
            sSupportRecyclerViewClass = Class.forName("android.support.v7.widget.RecyclerView");
            Log.i(TAG, "sSupportRecyclerViewClass: " + sSupportRecyclerViewClass);
        } catch (Throwable th2) {
        }
        sLocation = new int[2];
        sRunnable = new Runnable() { // from class: com.applisto.appcloner.classes.secondary.AutoScroller.1
            @Override // java.lang.Runnable
            public void run() {
                if (AutoScroller.sScrollView != null && AutoScroller.sScrollBy != 0) {
                    if (AutoScroller.isViewValid(AutoScroller.sScrollView)) {
                        float scrollBy = AutoScroller.sScrollBy;
                        int delay = 50 - (AutoScroller.sScrollSpeed * 20);
                        while (delay < 0) {
                            delay += 20;
                            scrollBy *= 1.5f;
                        }
                        int y = Math.round(scrollBy);
                        if (canScrollVertically(y)) {
                            AutoScroller.sScrollView.scrollBy(0, y);
                            AutoScroller.sScrollView.postDelayed(this, delay);
                            return;
                        }
                        Log.i(AutoScroller.TAG, "run; reached end");
                        AutoScroller.stopScrolling();
                        Toast.makeText(AutoScroller.sContext, AutoScroller.sStringsProperties.getProperty("auto_scroller_scrolling_stopped_message"), 0).show();
                        return;
                    }
                    Log.i(AutoScroller.TAG, "run; scroll view not valid");
                    AutoScroller.stopScrolling();
                }
            }

            private boolean canScrollVertically(int direction) {
                return AutoScroller.sScrollView.canScrollVertically(direction);
            }
        };
    }

    public static void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        sContext = context;
        sStringsProperties = stringsProperties;
        new DecorViewAttachedDetachedHook() { // from class: com.applisto.appcloner.classes.secondary.AutoScroller.2
            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewAttachedDetachedHook
            protected void onDecorViewAttached(View decorView) {
                String str = AutoScroller.TAG;
                Log.i(str, "onDecorViewAttached; decorView: " + decorView);
            }

            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewAttachedDetachedHook
            protected void onDecorViewDetached(View decorView) {
                String str = AutoScroller.TAG;
                Log.i(str, "onDecorViewDetached; decorView: " + decorView);
            }
        }.install(context);
        new DecorViewDispatchKeyEventHook() { // from class: com.applisto.appcloner.classes.secondary.AutoScroller.3
            @Override // com.applisto.appcloner.classes.secondary.util.DecorViewDispatchKeyEventHook
            protected Boolean dispatchKeyEventHook(View decorView, KeyEvent event) {
                int keyCode;
                if (event.getAction() == 0 && ((keyCode = event.getKeyCode()) == 25 || keyCode == 24)) {
                    View scrollView = AutoScroller.findScrollView(decorView);
                    if (scrollView != null) {
                        if (AutoScroller.sScrollView != null && AutoScroller.sScrollView != scrollView) {
                            AutoScroller.stopScrolling();
                        }
                        if (keyCode == 25) {
                            if (AutoScroller.sScrollBy >= 0) {
                                if (AutoScroller.sScrollBy == 0) {
                                    AutoScroller.startScrolling(scrollView, 1);
                                } else {
                                    AutoScroller.access$308();
                                }
                            } else {
                                AutoScroller.stopScrolling();
                            }
                            return true;
                        } else if (keyCode == 24) {
                            if (AutoScroller.sScrollBy <= 0) {
                                if (AutoScroller.sScrollBy == 0) {
                                    AutoScroller.startScrolling(scrollView, -1);
                                } else {
                                    AutoScroller.access$308();
                                }
                            } else {
                                AutoScroller.stopScrolling();
                            }
                            return true;
                        }
                    } else {
                        AutoScroller.stopScrolling();
                        return null;
                    }
                }
                return null;
            }
        }.install(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void startScrolling(View scrollView, int direction) {
        synchronized (AutoScroller.class) {
            sScrollView = scrollView;
            sScrollBy = direction * 1;
            sScrollSpeed = 0;
            sScrollView.post(sRunnable);
        }
    }

    public static synchronized void stopScrolling() {
        synchronized (AutoScroller.class) {
            sScrollView = null;
            sScrollBy = 0;
        }
    }

    public static synchronized void stopScrollingDelayed() {
        synchronized (AutoScroller.class) {
            if (sScrollView != null) {
                sScrollView.postDelayed(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AutoScroller$iLJWUdXMYAQsJR-jhu1ZsKpht0g
                    @Override // java.lang.Runnable
                    public final void run() {
                        AutoScroller.lambda$stopScrollingDelayed$0();
                    }
                }, 250L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$stopScrollingDelayed$0() {
        stopScrolling();
        Toast.makeText(sContext, sStringsProperties.getProperty("auto_scroller_scrolling_stopped_message"), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static View findScrollView(View decorView) {
        Rect decorRect = new Rect();
        decorView.getGlobalVisibleRect(decorRect);
        String str = TAG;
        Log.i(str, "findScrollView; decorRect: " + decorRect);
        List<View> views = new ArrayList<>();
        findScrollableViews(decorView, null, views, decorRect);
        if (views.isEmpty()) {
            findScrollableViews(decorView, null, views, null);
        }
        String str2 = TAG;
        Log.i(str2, "findScrollView; views.size(): " + views.size());
        Iterator<View> it = views.iterator();
        while (it.hasNext()) {
            View view = it.next();
            if (view.getHeight() > decorRect.height()) {
                it.remove();
                String str3 = TAG;
                Log.i(str3, "findScrollView; view height to large; view: " + view);
            }
        }
        if (views.isEmpty()) {
            return null;
        }
        Collections.sort(views, new Comparator() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AutoScroller$-cVJMGWqiV94zptSPLgBZWsh6mU
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AutoScroller.lambda$findScrollView$1((View) obj, (View) obj2);
            }
        });
        for (View view2 : views) {
            int size = view2.getWidth() * view2.getHeight();
            String str4 = TAG;
            Log.i(str4, "findScrollView; view: " + view2 + " => " + size);
        }
        return views.get(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ int lambda$findScrollView$1(View o1, View o2) {
        int size1 = o1.getWidth() * o1.getHeight();
        int size2 = o2.getWidth() * o2.getHeight();
        int size = Integer.compare(size2, size1);
        if (size != 0) {
            return size;
        }
        int focus = Boolean.compare(o2.isFocused(), o1.isFocused());
        if (focus != 0) {
            return focus;
        }
        return 0;
    }

    private static void findScrollableViews(View view, View parentView, List<View> views, Rect decorRect) {
        if (isViewValid(view)) {
            if (isProperScrollView(view.getClass())) {
                views.add(view);
            } else if (parentView != null) {
                int height = view.getHeight();
                int parentHeight = parentView.getHeight();
                if (height > parentHeight) {
                    views.add(parentView);
                }
            }
            Rect parentViewRect = getViewRect(parentView);
            if (parentViewRect == null || decorRect == null || decorRect.contains(parentViewRect)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int n = 0; n < childCount; n++) {
                        findScrollableViews(viewGroup.getChildAt(n), view, views, decorRect);
                    }
                    return;
                }
                return;
            }
            String str = TAG;
            Log.i(str, "findScrollableViews; parentView too large: " + parentView + ", parentViewRect: " + parentViewRect + ", decorRect: " + decorRect);
        }
    }

    private static Rect getViewRect(View view) {
        if (view == null) {
            return null;
        }
        view.getLocationOnScreen(sLocation);
        int[] iArr = sLocation;
        return new Rect(iArr[0], iArr[1], iArr[0] + view.getWidth(), sLocation[1] + view.getHeight());
    }

    private static boolean isProperScrollView(Class<? extends View> clazz) {
        Class<? extends View> cls;
        Class<? extends View> cls2;
        return ScrollView.class.isAssignableFrom(clazz) || WebView.class.isAssignableFrom(clazz) || ((cls = sRecyclerViewClass) != null && cls.isAssignableFrom(clazz)) || ((cls2 = sSupportRecyclerViewClass) != null && cls2.isAssignableFrom(clazz));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isViewValid(View view) {
        return view != null && view.getVisibility() == 0;
    }
}
