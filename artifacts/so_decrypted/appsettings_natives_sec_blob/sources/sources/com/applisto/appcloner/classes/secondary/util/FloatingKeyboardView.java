package com.applisto.appcloner.classes.secondary.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.os.Build;
import android.text.Editable;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.applisto.appcloner.hooking.Hooking;
import com.swift.sandhook.annotation.HookMethod;
import com.swift.sandhook.annotation.HookMethodBackup;
import com.swift.sandhook.annotation.HookReflectClass;
import com.swift.sandhook.annotation.MethodParams;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FloatingKeyboardView extends KeyboardView {
    private static final int KEYBOARD_RES_ID_QWERTY = -1;
    private static final int KEYBOARD_RES_ID_QWERTY_SHIFT = -2;
    private static final int KEYBOARD_RES_ID_SYMBOLS = -3;
    private static final int KEYBOARD_RES_ID_SYMBOLS_SHIFT = -4;
    private static final String KEYBOARD_RES_NAME_QWERTY = "keyboard_qwerty";
    private static final String KEYBOARD_RES_NAME_QWERTY_SHIFT = "keyboard_qwerty_shift";
    private static final String KEYBOARD_RES_NAME_SYMBOLS = "keyboard_symbols";
    private static final String KEYBOARD_RES_NAME_SYMBOLS_SHIFT = "keyboard_symbols_shift";
    private static final int MOVE_THRESHOLD = 0;
    private static final int TOP_PADDING_DP = 28;
    private static Paint mBackPaint;
    private static Paint mHandlePaint;
    private static Path mHandlePath;
    private static int mTopPaddingPx;
    private static int mWidth;
    private static boolean sInited;
    private Activity mActivity;
    private boolean mInitCoordinates;
    private View.OnTouchListener mKeyboardOntTouchListener;
    private KeyboardView.OnKeyboardActionListener mOnKeyboardActionListener;
    private boolean mShift;
    private boolean mSymbols;
    private static final String TAG = FloatingKeyboardView.class.getSimpleName();
    private static final int BACK_COLOR = Color.parseColor("#FFECEFF1");
    private static final int HANDLE_COLOR = Color.parseColor("#77666666");
    private static final int HANDLE_PRESSED_COLOR = Color.parseColor("#AA666666");
    private static final float HANDLE_ROUND_RADIUS = 20.0f;
    private static final CornerPathEffect HANDLE_CORNER_EFFECT = new CornerPathEffect(HANDLE_ROUND_RADIUS);

    public FloatingKeyboardView(Context context) {
        super(context, null);
        this.mInitCoordinates = true;
        this.mKeyboardOntTouchListener = new View.OnTouchListener() { // from class: com.applisto.appcloner.classes.secondary.util.FloatingKeyboardView.1
            int distX;
            int distY;
            float dx;
            float dy;
            boolean handleTouched = false;
            Rect inScreenCoordinates;
            int moveToX;
            int moveToY;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent event) {
                boolean performClick = false;
                int action = event.getAction();
                if (action == 0) {
                    this.handleTouched = event.getY() <= ((float) FloatingKeyboardView.this.getPaddingTop());
                    this.dy = event.getRawY() - view.getY();
                    this.dx = event.getRawX() - view.getX();
                    if (this.handleTouched) {
                        FloatingKeyboardView.mHandlePaint.setColor(FloatingKeyboardView.HANDLE_PRESSED_COLOR);
                        FloatingKeyboardView.mHandlePaint.setStyle(Paint.Style.FILL);
                        FloatingKeyboardView.this.invalidate();
                        performClick = false;
                    } else {
                        performClick = true;
                    }
                } else if (action != 1) {
                    if (action == 2) {
                        if (this.handleTouched) {
                            this.moveToY = (int) (event.getRawY() - this.dy);
                            this.moveToX = (int) (event.getRawX() - this.dx);
                            this.distY = this.moveToY;
                            this.distX = this.moveToX;
                            if (Math.abs(this.distY) > 0 || Math.abs(this.distX) > 0) {
                                this.moveToY -= Integer.signum(this.distY) * Math.min(0, Math.abs(this.distY));
                                this.moveToX -= Integer.signum(this.distX) * Math.min(0, Math.abs(this.distX));
                                this.inScreenCoordinates = FloatingKeyboardView.this.keepOnScreen(this.moveToX, this.moveToY);
                                view.setY(this.inScreenCoordinates.top);
                                view.setX(this.inScreenCoordinates.left);
                            }
                            performClick = false;
                        } else {
                            performClick = true;
                        }
                    }
                } else if (this.handleTouched) {
                    FloatingKeyboardView.mHandlePaint.setColor(FloatingKeyboardView.HANDLE_COLOR);
                    FloatingKeyboardView.mHandlePaint.setStyle(Paint.Style.FILL);
                    FloatingKeyboardView.this.invalidate();
                    performClick = false;
                } else {
                    performClick = true;
                }
                return !performClick;
            }
        };
        this.mOnKeyboardActionListener = new KeyboardView.OnKeyboardActionListener() { // from class: com.applisto.appcloner.classes.secondary.util.FloatingKeyboardView.2
            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void onKey(int primaryCode, int[] keyCodes) {
                try {
                    View focusCurrent = FloatingKeyboardView.this.mActivity.getWindow().getCurrentFocus();
                    if (!(focusCurrent instanceof EditText)) {
                        return;
                    }
                    EditText editText = (EditText) focusCurrent;
                    Editable editable = editText.getText();
                    int start = editText.getSelectionStart();
                    int end = editText.getSelectionEnd();
                    int i = FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY_SHIFT;
                    int i2 = FloatingKeyboardView.KEYBOARD_RES_ID_SYMBOLS;
                    if (primaryCode == FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY) {
                        if (FloatingKeyboardView.this.mShift) {
                            FloatingKeyboardView floatingKeyboardView = FloatingKeyboardView.this;
                            Context context2 = FloatingKeyboardView.this.getContext();
                            if (!FloatingKeyboardView.this.mSymbols) {
                                i2 = FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY;
                            }
                            floatingKeyboardView.setKeyboard(FloatingKeyboardView.createKeyboard(context2, i2));
                            FloatingKeyboardView.this.mShift = false;
                            return;
                        }
                        FloatingKeyboardView floatingKeyboardView2 = FloatingKeyboardView.this;
                        Context context3 = FloatingKeyboardView.this.getContext();
                        if (FloatingKeyboardView.this.mSymbols) {
                            i = FloatingKeyboardView.KEYBOARD_RES_ID_SYMBOLS_SHIFT;
                        }
                        floatingKeyboardView2.setKeyboard(FloatingKeyboardView.createKeyboard(context3, i));
                        FloatingKeyboardView.this.mShift = true;
                    } else if (primaryCode == FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY_SHIFT) {
                        if (FloatingKeyboardView.this.mSymbols) {
                            FloatingKeyboardView.this.setKeyboard(FloatingKeyboardView.createKeyboard(FloatingKeyboardView.this.getContext(), FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY));
                            FloatingKeyboardView.this.mSymbols = false;
                            FloatingKeyboardView.this.mShift = false;
                            return;
                        }
                        FloatingKeyboardView.this.setKeyboard(FloatingKeyboardView.createKeyboard(FloatingKeyboardView.this.getContext(), FloatingKeyboardView.KEYBOARD_RES_ID_SYMBOLS));
                        FloatingKeyboardView.this.mSymbols = true;
                        FloatingKeyboardView.this.mShift = false;
                    } else if (primaryCode == FloatingKeyboardView.KEYBOARD_RES_ID_SYMBOLS) {
                        FloatingKeyboardView.this.hide();
                    } else if (primaryCode == -5) {
                        if (editable != null && start > 0) {
                            editable.delete(start + FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY, start);
                        } else if (editable != null && start != end) {
                            editable.delete(start, end);
                        }
                    } else if (primaryCode == 10 && Build.VERSION.SDK_INT >= 16 && editText.getMaxLines() < 2) {
                        int actions = editText.getImeOptions() & 255;
                        if ((actions & 2) != 0) {
                            Log.i(FloatingKeyboardView.TAG, "onKey; IME_ACTION_GO");
                            editText.onEditorAction(2);
                        } else if ((actions & 3) != 0) {
                            Log.i(FloatingKeyboardView.TAG, "onKey; IME_ACTION_SEARCH");
                            editText.onEditorAction(3);
                        } else if ((actions & 4) != 0) {
                            Log.i(FloatingKeyboardView.TAG, "onKey; IME_ACTION_SEND");
                            editText.onEditorAction(4);
                        } else if ((actions & 5) != 0) {
                            Log.i(FloatingKeyboardView.TAG, "onKey; IME_ACTION_NEXT");
                            editText.onEditorAction(5);
                        } else if ((actions & 6) != 0) {
                            Log.i(FloatingKeyboardView.TAG, "onKey; IME_ACTION_DONE");
                            editText.onEditorAction(6);
                        } else {
                            insertCharacter((char) primaryCode, editable, start, end);
                        }
                    } else {
                        insertCharacter((char) primaryCode, editable, start, end);
                    }
                } catch (Exception e) {
                    Log.w(FloatingKeyboardView.TAG, e);
                }
            }

            private void insertCharacter(char primaryCode, Editable editable, int start, int end) {
                if (start != end) {
                    editable.delete(start, end);
                }
                String s = Character.toString(primaryCode);
                if (FloatingKeyboardView.this.mShift) {
                    s = s.toUpperCase();
                }
                editable.insert(start, s);
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void onPress(int arg0) {
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void onRelease(int primaryCode) {
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void onText(CharSequence text) {
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void swipeDown() {
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void swipeLeft() {
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void swipeRight() {
            }

            @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
            public void swipeUp() {
            }
        };
        if (!sInited) {
            Hooking.initHooking(context);
            Hooking.addHookClass(Hook.class);
            Log.i(TAG, "FloatingKeyboardView; hooks installed");
            sInited = true;
        }
        mTopPaddingPx = Utils.dp2px(context, 28.0f);
        setOnKeyboardActionListener(this.mOnKeyboardActionListener);
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            } else if (context instanceof Activity) {
                this.mActivity = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.getWindow().setSoftInputMode(3);
        }
        setOnTouchListener(this.mKeyboardOntTouchListener);
        setPadding(0, Utils.dp2px(context, 28.0f), 0, 0);
        mBackPaint = new Paint();
        mBackPaint.setColor(BACK_COLOR);
        mBackPaint.setStyle(Paint.Style.FILL);
        mHandlePaint = new Paint();
        mHandlePaint.setColor(HANDLE_COLOR);
        mHandlePaint.setStyle(Paint.Style.FILL);
        mHandlePaint.setPathEffect(HANDLE_CORNER_EFFECT);
        mHandlePath = new Path();
        setBackgroundColor(0);
        if (Build.VERSION.SDK_INT >= 21) {
            setElevation(Utils.dp2px(context, 1.0f));
        }
        setPreviewEnabled(false);
        setKeyboard(createKeyboard(getContext(), KEYBOARD_RES_ID_QWERTY));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setVisibility(8);
        StateListDrawable drawable = new StateListDrawable();
        drawable.addState(new int[]{16842919}, new ColorDrawable(-3025191));
        drawable.addState(new int[]{16842908}, new ColorDrawable(-3025191));
        drawable.addState(StateSet.WILD_CARD, new ColorDrawable(-1249295));
        try {
            Field keyBackgroundField = KeyboardView.class.getDeclaredField("mKeyBackground");
            keyBackgroundField.setAccessible(true);
            keyBackgroundField.set(this, drawable);
            Field keyTextColorField = KeyboardView.class.getDeclaredField("mKeyTextColor");
            keyTextColorField.setAccessible(true);
            keyTextColorField.set(this, -13088688);
            Field shadowRadiusField = KeyboardView.class.getDeclaredField("mShadowRadius");
            shadowRadiusField.setAccessible(true);
            shadowRadiusField.set(this, Float.valueOf(0.0f));
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public void onSizeChanged(int xNew, int yNew, int xOld, int yOld) {
        super.onSizeChanged(xNew, yNew, xOld, yOld);
        mWidth = xNew;
        drawHandle();
    }

    private void drawHandle() {
        mHandlePath.rewind();
        mHandlePath.moveTo(0.0f, mTopPaddingPx);
        mHandlePath.lineTo(0.0f, mTopPaddingPx - 25);
        mHandlePath.lineTo(mWidth / 3.0f, mTopPaddingPx - 25);
        mHandlePath.lineTo(mWidth / 3.0f, 0.0f);
        mHandlePath.lineTo((mWidth * 2) / 3.0f, 0.0f);
        mHandlePath.lineTo((mWidth * 2) / 3.0f, mTopPaddingPx - 25);
        mHandlePath.lineTo(mWidth, mTopPaddingPx - 25);
        mHandlePath.lineTo(mWidth, mTopPaddingPx);
        mHandlePath.lineTo(mWidth, mTopPaddingPx);
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, mTopPaddingPx, mWidth, getBottom(), mBackPaint);
        super.onDraw(canvas);
        Paint paint = mHandlePaint;
        Path path = mHandlePath;
        canvas.drawPath(path, paint);
    }

    public void show(View v) {
        if (v instanceof EditText) {
            hideNativeKeyboard((EditText) v);
        }
        setVisibility(0);
        setEnabled(true);
        if (this.mInitCoordinates) {
            int[] pos = new int[2];
            v.getLocationOnScreen(pos);
            int offset = Utils.dp2px(getContext(), 16.0f);
            int x = pos[0] + offset;
            int y = pos[1] + v.getHeight() + offset;
            Rect inScreenCoordinates = keepOnScreen(x, y);
            setX(inScreenCoordinates.left);
            setY(inScreenCoordinates.top);
            this.mInitCoordinates = false;
        }
    }

    public void hide() {
        setVisibility(8);
        setEnabled(false);
    }

    public void registerEditText(EditText editText) {
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$FloatingKeyboardView$5D2gbPHIf6MI8XZV5TU2M-0eQf4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                FloatingKeyboardView.this.lambda$registerEditText$0$FloatingKeyboardView(view, z);
            }
        });
        editText.setOnClickListener(new View.OnClickListener() { // from class: com.applisto.appcloner.classes.secondary.util.-$$Lambda$9et03MwJWo96w2bjmmZ-V-cX-Gw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FloatingKeyboardView.this.show(view);
            }
        });
        if (Build.VERSION.SDK_INT >= 21) {
            editText.setShowSoftInputOnFocus(false);
        } else {
            try {
                Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
                method.setAccessible(true);
                method.invoke(editText, false);
            } catch (Exception e) {
            }
        }
        if (editText.hasFocus()) {
            show(editText);
        }
    }

    public /* synthetic */ void lambda$registerEditText$0$FloatingKeyboardView(View v, boolean hasFocus) {
        if (hasFocus) {
            show(v);
        } else {
            hide();
        }
    }

    private void hideNativeKeyboard(EditText editText) {
        String str = TAG;
        Log.i(str, "hideNativeKeyboard; editText: " + editText);
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
            inputMethodManager.hideSoftInputFromWindow(editText.getApplicationWindowToken(), 0);
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect keepOnScreen(int left, int top) {
        measure(KEYBOARD_RES_ID_QWERTY_SHIFT, KEYBOARD_RES_ID_QWERTY_SHIFT);
        int height = getMeasuredHeight();
        int width = getMeasuredWidth();
        Rect rootBounds = new Rect();
        ((View) getParent()).getHitRect(rootBounds);
        rootBounds.set(rootBounds.left, rootBounds.top, rootBounds.right, rootBounds.bottom);
        rootBounds.top += mTopPaddingPx;
        if (top <= rootBounds.top) {
            top = rootBounds.top;
        } else if (top + height > rootBounds.bottom) {
            top = rootBounds.bottom - height;
        }
        if (left <= rootBounds.left) {
            left = rootBounds.left;
        } else if (left + width > rootBounds.right) {
            left = rootBounds.right - width;
        }
        return new Rect(left, top, left + width, top + height);
    }

    public static Keyboard createKeyboard(Context context, int resId) {
        try {
            return new Keyboard(context, resId);
        } catch (Exception e) {
            Log.w(TAG, e);
            return null;
        }
    }

    @HookReflectClass("android.content.res.Resources")
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Hook {
        @HookMethodBackup("getXml")
        @MethodParams({int.class})
        static Method getXmlBackup;
        private static final AssetManager sAssetManager = Utils.getApplication().getResources().getAssets();

        @MethodParams({int.class})
        @HookMethod("getXml")
        public static XmlResourceParser getXmlHook(Resources thiz, int id) throws Throwable {
            if (id == FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY) {
                return getXmlResourceParser(FloatingKeyboardView.KEYBOARD_RES_NAME_QWERTY);
            }
            if (id == FloatingKeyboardView.KEYBOARD_RES_ID_QWERTY_SHIFT) {
                return getXmlResourceParser(FloatingKeyboardView.KEYBOARD_RES_NAME_QWERTY_SHIFT);
            }
            if (id == FloatingKeyboardView.KEYBOARD_RES_ID_SYMBOLS) {
                return getXmlResourceParser(FloatingKeyboardView.KEYBOARD_RES_NAME_SYMBOLS);
            }
            return id == FloatingKeyboardView.KEYBOARD_RES_ID_SYMBOLS_SHIFT ? getXmlResourceParser(FloatingKeyboardView.KEYBOARD_RES_NAME_SYMBOLS_SHIFT) : (XmlResourceParser) Hooking.callInstanceOrigin(getXmlBackup, thiz, new Object[]{Integer.valueOf(id)});
        }

        private static XmlResourceParser getXmlResourceParser(String resName) throws IOException {
            String str = FloatingKeyboardView.TAG;
            Log.i(str, "getXmlResourceParser; resName: " + resName);
            AssetManager assetManager = sAssetManager;
            return assetManager.openXmlResourceParser("res/xml/" + resName + ".xml");
        }
    }
}
