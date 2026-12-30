package com.applisto.appcloner.classes.secondary.util.activity;

import android.app.Activity;
import android.content.Context;
import android.gesture.GestureOverlayView;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public abstract class TouchViewActivityLifecycleListener extends ActivityLifecycleListener {
    private static final String TAG = TouchViewActivityLifecycleListener.class.getSimpleName();

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private static class MyGestureOverlayView extends GestureOverlayView {
        public MyGestureOverlayView(Context context) {
            super(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        final View rootView = getRootView(activity);
        String str = TAG;
        Log.i(str, "onActivityResumed; rootView: " + rootView);
        if (rootView instanceof ViewGroup) {
            List<View> views = new ArrayList<>();
            ViewGroup viewGroup = (ViewGroup) rootView;
            for (int n = 0; n < viewGroup.getChildCount(); n++) {
                View view = viewGroup.getChildAt(n);
                if (view instanceof MyGestureOverlayView) {
                    Log.i(TAG, "onActivityResumed; MyGestureOverlayView already added");
                    return;
                }
                views.add(view);
            }
            viewGroup.removeAllViews();
            final GestureDetector detector = new GestureDetector(activity, new GestureDetector.OnGestureListener() { // from class: com.applisto.appcloner.classes.secondary.util.activity.TouchViewActivityLifecycleListener.1
                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onDown(MotionEvent e) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public void onShowPress(MotionEvent e) {
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onSingleTapUp(MotionEvent e) {
                    View view2 = findView(e);
                    if (view2 != null) {
                        TouchViewActivityLifecycleListener.this.onClick(view2, e);
                        return true;
                    }
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent e) {
                    View view2 = findView(e);
                    if (view2 != null) {
                        TouchViewActivityLifecycleListener.this.onLongClick(view2, e);
                    }
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                    return true;
                }

                private View findView(MotionEvent e) {
                    float x = e.getX();
                    float y = e.getY();
                    List<View> views2 = TouchViewActivityLifecycleListener.this.getAllChildren(rootView);
                    for (int i = views2.size() - 1; i >= 0; i--) {
                        View view2 = views2.get(i);
                        if (TouchViewActivityLifecycleListener.this.isPointInsideView(x, y, view2)) {
                            return view2;
                        }
                    }
                    return null;
                }
            });
            GestureOverlayView gestureOverlayView = new MyGestureOverlayView(activity) { // from class: com.applisto.appcloner.classes.secondary.util.activity.TouchViewActivityLifecycleListener.2
                @Override // android.gesture.GestureOverlayView, android.view.ViewGroup, android.view.View
                public boolean dispatchTouchEvent(MotionEvent event) {
                    detector.onTouchEvent(event);
                    if (TouchViewActivityLifecycleListener.this.shouldDispatchEvent(event)) {
                        return super.dispatchTouchEvent(event);
                    }
                    return true;
                }
            };
            gestureOverlayView.setGestureVisible(false);
            ((ViewGroup) rootView).addView(gestureOverlayView);
            for (View view2 : views) {
                gestureOverlayView.addView(view2);
            }
        }
    }

    protected boolean shouldDispatchEvent(MotionEvent event) {
        return true;
    }

    protected void onClick(View view, MotionEvent event) {
    }

    protected void onLongClick(View view, MotionEvent event) {
    }

    protected List<View> getAllChildren(View v) {
        List<View> visited = new ArrayList<>();
        List<View> unvisited = new ArrayList<>();
        unvisited.add(v);
        while (!unvisited.isEmpty()) {
            View child = unvisited.remove(0);
            visited.add(child);
            if (child instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) child;
                int childCount = group.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    unvisited.add(group.getChildAt(i));
                }
            }
        }
        return visited;
    }

    protected boolean isPointInsideView(float x, float y, View view) {
        int[] location = new int[2];
        view.getLocationOnScreen(location);
        int viewX = location[0];
        int viewY = location[1];
        if (x <= viewX || x >= view.getWidth() + viewX || y <= viewY || y >= view.getHeight() + viewY) {
            return false;
        }
        return true;
    }
}
