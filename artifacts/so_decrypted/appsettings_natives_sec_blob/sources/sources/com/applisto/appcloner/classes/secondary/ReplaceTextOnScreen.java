package com.applisto.appcloner.classes.secondary;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ReplaceTextOnScreen extends ActivityViewVisitorLifecycleListener {
    private static final String TAG = ReplaceTextOnScreen.class.getSimpleName();
    private static final int TAG_KEY = 675894033;
    private Pattern[] mPattern;
    private String[] mReplace;
    private String[] mWith;

    public void install(List<Map<String, Object>> screenTextReplacements) {
        int size = screenTextReplacements.size();
        this.mReplace = new String[size];
        this.mWith = new String[size];
        this.mPattern = new Pattern[size];
        int index = 0;
        for (Map<String, Object> replacement : screenTextReplacements) {
            try {
                String replace = (String) replacement.get("replace");
                String with = (String) replacement.get("with");
                boolean ignoreCase = ((Boolean) replacement.get("ignoreCase")).booleanValue();
                boolean regExp = ((Boolean) replacement.get("regExp")).booleanValue();
                String str = TAG;
                Log.i(str, "install; replace: " + replace + ", with: " + with + ", ignoreCase: " + ignoreCase + ", regExp: " + regExp);
                int i = 2;
                if (regExp) {
                    Pattern[] patternArr = this.mPattern;
                    if (!ignoreCase) {
                        i = 0;
                    }
                    patternArr[index] = Pattern.compile(replace, i);
                    this.mWith[index] = with;
                } else if (ignoreCase) {
                    this.mPattern[index] = Pattern.compile(Pattern.quote(replace), 2);
                    this.mWith[index] = Matcher.quoteReplacement(with);
                } else {
                    this.mReplace[index] = replace;
                    this.mWith[index] = with;
                }
                index++;
            } catch (Exception e) {
                Log.w(TAG, e);
            }
        }
        init();
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.ActivityViewVisitorLifecycleListener
    protected boolean processView(View v) {
        TextView textView;
        CharSequence text;
        if ((v instanceof TextView) && (text = (textView = (TextView) v).getText()) != null) {
            Integer hashCode = Integer.valueOf(text.hashCode());
            Integer storedHashCode = (Integer) textView.getTag(TAG_KEY);
            if (!hashCode.equals(storedHashCode)) {
                String[] from = new String[1];
                CharSequence[] to = new CharSequence[1];
                CharSequence newText = text;
                int n = 0;
                while (true) {
                    String[] strArr = this.mReplace;
                    if (n >= strArr.length) {
                        break;
                    }
                    String replace = strArr[n];
                    String with = this.mWith[n];
                    if (replace != null && replace.length() > 0) {
                        from[0] = replace;
                        to[0] = with;
                        newText = TextUtils.replace(newText, from, to);
                    } else {
                        Pattern pattern = this.mPattern[n];
                        if (pattern != null) {
                            newText = pattern.matcher(newText).replaceAll(with);
                        }
                    }
                    n++;
                }
                if (!newText.toString().equals(text.toString())) {
                    textView.setText(newText);
                    int newHashCode = newText.hashCode();
                    textView.setTag(TAG_KEY, Integer.valueOf(newHashCode));
                } else {
                    textView.setTag(TAG_KEY, hashCode);
                }
            }
        }
        return true;
    }
}
