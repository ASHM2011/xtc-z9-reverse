package com.applisto.appcloner.classes.secondary;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Checkable;
import android.widget.TextView;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class LayoutInspector {
    private static final String TAG = LayoutInspector.class.getSimpleName();
    private static final Handler sHandler = new Handler(Looper.getMainLooper());

    public static List<Map<String, Object>> inspectLayout() {
        Log.i(TAG, "inspectLayout; ");
        List<Map<String, Object>> list = new ArrayList<>();
        for (ViewParent viewRoot : getViewRoots()) {
            try {
                if ("android.view.ViewRootImpl".equals(viewRoot.getClass().getName())) {
                    Method m = viewRoot.getClass().getMethod("getView", new Class[0]);
                    View view = (View) m.invoke(viewRoot, new Object[0]);
                    list.add(inspectLayoutHandleView(view));
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        return list;
    }

    public static boolean performViewAction(int hash, String action, String value) {
        String str = TAG;
        Log.i(str, "performViewAction; hash: " + hash + ", action: " + action + ", value: " + value);
        for (ViewParent viewRoot : getViewRoots()) {
            try {
                if ("android.view.ViewRootImpl".equals(viewRoot.getClass().getName())) {
                    Method m = viewRoot.getClass().getMethod("getView", new Class[0]);
                    View view = (View) m.invoke(viewRoot, new Object[0]);
                    if (performViewActionHandleView(view, hash, action, value)) {
                        return true;
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        return false;
    }

    private static Map<String, Object> inspectLayoutHandleView(View view) {
        ViewGroup viewGroup;
        int childCount;
        CharSequence text;
        Map<String, Object> map = new HashMap<>();
        String name = view.getClass().getSimpleName();
        map.put("class", name);
        if ("DecorView".equals(name)) {
            String s = view.toString();
            int pos = s.indexOf(91);
            if (pos != -1) {
                map.put("class", name + ' ' + s.substring(pos));
            }
        } else {
            map.put("hash", Integer.valueOf(System.identityHashCode(view)));
            map.put("visible", Boolean.valueOf(view.getVisibility() == 0));
            map.put(TaskerIntent.PROVIDER_COL_NAME_ENABLED, Boolean.valueOf(view.isEnabled()));
        }
        if (view instanceof Checkable) {
            map.put("checked", Boolean.valueOf(((Checkable) view).isChecked()));
        }
        int id = view.getId();
        if (id != -1) {
            try {
                map.put(TaskerIntent.TASK_ID_SCHEME, view.getResources().getResourceEntryName(id));
            } catch (Exception e) {
            }
        }
        if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null) {
            map.put("text", text.toString());
        }
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) > 0) {
            List<Map<String, Object>> list = new ArrayList<>();
            for (int n = 0; n < childCount; n++) {
                try {
                    list.add(inspectLayoutHandleView(viewGroup.getChildAt(n)));
                } catch (Exception e2) {
                    Log.w(TAG, e2);
                }
            }
            map.put("children", list);
        }
        return map;
    }

    private static boolean performViewActionHandleView(final View view, int hash, final String action, final String value) {
        ViewGroup viewGroup;
        int childCount;
        boolean res = false;
        if (hash == -1 || hash == System.identityHashCode(view)) {
            String str = TAG;
            Log.i(str, "performViewActionHandleView; view: " + view + ", action: " + action + ", value: " + value);
            sHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$LayoutInspector$5kZS2kZX3d0VjBLrkVtXLLVR41A
                @Override // java.lang.Runnable
                public final void run() {
                    LayoutInspector.lambda$performViewActionHandleView$0(action, view, value);
                }
            });
            if (hash != -1) {
                return true;
            }
            res = true;
        }
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) > 0) {
            new ArrayList();
            for (int n = 0; n < childCount; n++) {
                try {
                    if (performViewActionHandleView(viewGroup.getChildAt(n), hash, action, value) && hash != -1) {
                        return true;
                    }
                } catch (Exception e) {
                    Log.w(TAG, e);
                }
            }
        }
        return res;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$performViewActionHandleView$0(String action, View view, String value) {
        try {
            if ("HIGHLIGHT".equals(action)) {
                ModifyViews.highlightView(view, -855638272);
            } else if ("UN_HIGHLIGHT".equals(action)) {
                ModifyViews.unHighlightView(view);
            } else if ("SHOW".equals(action)) {
                view.setVisibility(0);
            } else if ("HIDE".equals(action)) {
                view.setVisibility(8);
            } else if ("ENABLE".equals(action)) {
                view.setEnabled(true);
            } else if ("DISABLE".equals(action)) {
                view.setEnabled(false);
            } else if ("CHECK".equals(action)) {
                if (view instanceof Checkable) {
                    ((Checkable) view).setChecked(true);
                }
            } else if ("UNCHECK".equals(action)) {
                if (view instanceof Checkable) {
                    ((Checkable) view).setChecked(false);
                }
            } else if ("CLICK".equals(action)) {
                view.performClick();
            } else if ("FOCUS".equals(action)) {
                view.requestFocus();
            } else if ("SET_TEXT".equals(action) && (view instanceof TextView)) {
                ((TextView) view).setText(value);
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    private static List<ViewParent> getViewRoots() {
        Object windowManager;
        List<ViewParent> viewParents;
        List<ViewParent> viewRoots = new ArrayList<>();
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                windowManager = Class.forName("android.view.WindowManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            } else {
                Field f = Class.forName("android.view.WindowManagerImpl").getDeclaredField("sWindowManager");
                f.setAccessible(true);
                windowManager = f.get(null);
            }
            Field rootsField = windowManager.getClass().getDeclaredField("mRoots");
            rootsField.setAccessible(true);
            if (Build.VERSION.SDK_INT >= 17) {
                Object roots = rootsField.get(windowManager);
                if (roots != null) {
                    if (roots.getClass().isArray()) {
                        viewParents = Arrays.asList((ViewParent[]) roots);
                    } else {
                        viewParents = (List) roots;
                    }
                    viewRoots.addAll(viewParents);
                }
            } else {
                ViewParent[] viewParents2 = (ViewParent[]) rootsField.get(windowManager);
                viewRoots.addAll(Arrays.asList(viewParents2));
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
        return viewRoots;
    }
}
