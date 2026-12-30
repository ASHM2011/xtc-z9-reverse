package com.applisto.appcloner.classes.secondary;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ModifyViews extends ActivityViewVisitorLifecycleListener {
    private static final String TAG = ModifyViews.class.getSimpleName();
    private static final int TAG_BACKGROUND_COLOR_FILTER = 515894032;
    private static final int TAG_DISABLE_ENABLED = 515894064;
    private static final int TAG_ENABLE_ENABLED = 515894035;
    private static final int TAG_HIDE_VISIBILITY = 515894034;
    private static final int TAG_SHOW_VISIBILITY = 515894033;
    private int[] mHighlightColor;
    private String[] mModification;
    private int[] mParent;
    private Pattern[] mPattern;
    private String[] mSearch;
    private String[] mSearchBy;
    private final Set<View> mHighlightedViews = new LinkedHashSet();
    private final Set<View> mOldHighlightedViews = new LinkedHashSet();
    private final Set<View> mShownViews = new LinkedHashSet();
    private final Set<View> mOldShownViews = new LinkedHashSet();
    private final Set<View> mHiddenViews = new LinkedHashSet();
    private final Set<View> mOldHiddenViews = new LinkedHashSet();
    private final Set<View> mEnabledViews = new LinkedHashSet();
    private final Set<View> mOldEnabledViews = new LinkedHashSet();
    private final Set<View> mDisabledViews = new LinkedHashSet();
    private final Set<View> mOldDisabledViews = new LinkedHashSet();

    public void install(List<Map<String, Object>> viewModifications) {
        int size = viewModifications.size();
        this.mSearch = new String[size];
        this.mPattern = new Pattern[size];
        this.mSearchBy = new String[size];
        this.mModification = new String[size];
        this.mHighlightColor = new int[size];
        this.mParent = new int[size];
        int index = 0;
        for (Map<String, Object> viewModification : viewModifications) {
            try {
                String search = (String) viewModification.get("search");
                boolean regExp = ((Boolean) viewModification.get("regExp")).booleanValue();
                String searchBy = (String) viewModification.get("searchBy");
                String modification = (String) viewModification.get("modification");
                int highlightColor = (16777215 & ((Integer) viewModification.get("highlightColor")).intValue()) | (-872415232);
                int parent = ((Integer) viewModification.get("parent")).intValue();
                String str = TAG;
                Log.i(str, "install; search: " + search + ", regExp: " + regExp + ", searchBy: " + searchBy + ", modification: " + modification + ", highlightColor: " + highlightColor + ", parent: " + parent);
                if (regExp) {
                    this.mPattern[index] = Pattern.compile(search, 2);
                } else {
                    this.mSearch[index] = search.toLowerCase(Locale.ENGLISH);
                }
                this.mSearchBy[index] = searchBy;
                this.mModification[index] = modification;
                this.mHighlightColor[index] = highlightColor;
                this.mParent[index] = parent;
                index++;
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected void beforeProcessViews() {
        this.mOldHighlightedViews.addAll(this.mHighlightedViews);
        this.mHighlightedViews.clear();
        this.mOldShownViews.addAll(this.mShownViews);
        this.mShownViews.clear();
        this.mOldHiddenViews.addAll(this.mHiddenViews);
        this.mHiddenViews.clear();
        this.mOldEnabledViews.addAll(this.mEnabledViews);
        this.mEnabledViews.clear();
        this.mOldDisabledViews.addAll(this.mDisabledViews);
        this.mDisabledViews.clear();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        String viewText = null;
        String viewClass = null;
        String viewIdentifier = null;
        for (int n = 0; n < this.mSearch.length; n++) {
            String viewString = null;
            String searchBy = this.mSearchBy[n];
            boolean subString = false;
            if ("VIEW_TEXT".equals(searchBy)) {
                if (viewText == null) {
                    if (v instanceof TextView) {
                        CharSequence text = ((TextView) v).getText();
                        if (text != null) {
                            viewText = text.toString().toLowerCase(Locale.ENGLISH);
                        } else {
                            viewText = "";
                        }
                    } else {
                        viewText = "";
                    }
                }
                viewString = viewText;
                subString = true;
            } else if ("VIEW_CLASS".equals(searchBy)) {
                if (viewClass == null) {
                    viewClass = v.getClass().getSimpleName().toLowerCase(Locale.ENGLISH);
                }
                viewString = viewClass;
            } else if ("VIEW_IDENTIFIER".equals(searchBy)) {
                if (viewIdentifier == null) {
                    int id = v.getId();
                    if (id != -1) {
                        try {
                            viewIdentifier = v.getResources().getResourceEntryName(id).toLowerCase(Locale.ENGLISH);
                        } catch (Exception e) {
                            viewIdentifier = "";
                        }
                    } else {
                        viewIdentifier = "";
                    }
                }
                viewString = viewIdentifier;
            }
            if (!TextUtils.isEmpty(viewString)) {
                String search = this.mSearch[n];
                boolean modifyView = false;
                if (search != null && search.length() > 0) {
                    if ((subString && viewString.contains(search)) || viewString.equals(search)) {
                        modifyView = true;
                    }
                } else {
                    Pattern pattern = this.mPattern[n];
                    if (pattern != null && pattern.matcher(viewString).find()) {
                        modifyView = true;
                    }
                }
                if (modifyView) {
                    v = getParent(v, this.mParent[n]);
                    String modification = this.mModification[n];
                    if ("HIGHLIGHT".equals(modification)) {
                        int highlightColor = this.mHighlightColor[n];
                        highlightView(v, highlightColor);
                        this.mHighlightedViews.add(v);
                        AutoScroller.stopScrollingDelayed();
                    } else if ("SHOW".equals(modification)) {
                        if (v.getVisibility() != 0) {
                            v.setTag(TAG_SHOW_VISIBILITY, Integer.valueOf(v.getVisibility()));
                            v.setVisibility(0);
                        }
                        this.mShownViews.add(v);
                    } else if ("HIDE".equals(modification)) {
                        if (v.getVisibility() != 8) {
                            v.setTag(TAG_HIDE_VISIBILITY, Integer.valueOf(v.getVisibility()));
                            v.setVisibility(8);
                        }
                        this.mHiddenViews.add(v);
                    } else if ("ENABLE".equals(modification)) {
                        if (!v.isEnabled()) {
                            v.setTag(TAG_ENABLE_ENABLED, Boolean.valueOf(v.isEnabled()));
                            v.setEnabled(true);
                        }
                        this.mEnabledViews.add(v);
                    } else if ("DISABLE".equals(modification)) {
                        if (v.isEnabled()) {
                            v.setTag(TAG_DISABLE_ENABLED, Boolean.valueOf(v.isEnabled()));
                            v.setEnabled(false);
                        }
                        this.mDisabledViews.add(v);
                    }
                }
            }
        }
        return true;
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected void afterProcessViews() {
        this.mOldHighlightedViews.removeAll(this.mHighlightedViews);
        for (View v : this.mOldHighlightedViews) {
            unHighlightView(v);
        }
        this.mOldHighlightedViews.clear();
        this.mOldShownViews.removeAll(this.mShownViews);
        for (View v2 : this.mOldShownViews) {
            v2.setVisibility(((Integer) v2.getTag(TAG_SHOW_VISIBILITY)).intValue());
        }
        this.mOldShownViews.clear();
        this.mOldHiddenViews.removeAll(this.mHiddenViews);
        for (View v3 : this.mOldHiddenViews) {
            v3.setVisibility(((Integer) v3.getTag(TAG_HIDE_VISIBILITY)).intValue());
        }
        this.mOldHiddenViews.clear();
        this.mOldEnabledViews.removeAll(this.mEnabledViews);
        for (View v4 : this.mOldEnabledViews) {
            v4.setEnabled(((Boolean) v4.getTag(TAG_ENABLE_ENABLED)).booleanValue());
        }
        this.mOldEnabledViews.clear();
        this.mOldDisabledViews.removeAll(this.mDisabledViews);
        for (View v5 : this.mOldDisabledViews) {
            v5.setEnabled(((Boolean) v5.getTag(TAG_DISABLE_ENABLED)).booleanValue());
        }
        this.mOldDisabledViews.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void highlightView(View v, int highlightColor) {
        Drawable drawable = v.getBackground();
        if (drawable != null && !(drawable instanceof HighlightColorDrawable)) {
            if (Build.VERSION.SDK_INT >= 21) {
                v.setTag(TAG_BACKGROUND_COLOR_FILTER, drawable.getColorFilter());
            }
            drawable.setColorFilter(new PorterDuffColorFilter(highlightColor, PorterDuff.Mode.MULTIPLY));
        } else if (!(drawable instanceof HighlightColorDrawable)) {
            v.setBackgroundDrawable(new HighlightColorDrawable(highlightColor));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void unHighlightView(View v) {
        Drawable drawable = v.getBackground();
        if (drawable != null && !(drawable instanceof HighlightColorDrawable)) {
            drawable.setColorFilter((android.graphics.ColorFilter) v.getTag(TAG_BACKGROUND_COLOR_FILTER));
        } else {
            v.setBackgroundDrawable(null);
        }
    }

    private static View getParent(View v, int count) {
        while (count > 0 && (v.getParent() instanceof View)) {
            v = (View) v.getParent();
            count--;
        }
        return v;
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class HighlightColorDrawable extends ColorDrawable {
        HighlightColorDrawable(int color) {
            super(color);
        }
    }
}
