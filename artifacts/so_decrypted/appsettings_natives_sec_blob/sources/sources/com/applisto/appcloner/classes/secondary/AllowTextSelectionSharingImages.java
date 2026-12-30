package com.applisto.appcloner.classes.secondary;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.AllowTextSelectionSharingImages;
import com.applisto.appcloner.classes.secondary.util.ImageUtils;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import com.applisto.appcloner.classes.secondary.util.activity.TouchViewActivityLifecycleListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class AllowTextSelectionSharingImages extends TouchViewActivityLifecycleListener {
    private static final String TAG = AllowTextSelectionSharingImages.class.getSimpleName();
    private boolean mAllowSharingImages;
    private boolean mAllowTextSelection;
    private boolean mClickable;
    private boolean mDispatchNextEvent = true;
    private Handler mHandler = new Handler();
    private boolean mLongPressToCopyText;
    private Bitmap mPendingBitmap;
    private Activity mResumedActivity;
    private boolean mSaveImagesToGallery;
    private int mSaveImagesToGalleryMaxHeight;
    private int mSaveImagesToGalleryMaxWidth;
    private String mSaveImagesToGalleryScaleType;
    private TextView mSelectableView;
    private Properties mStringsProperties;

    public void install(boolean allowTextSelection, boolean longPressToCopyText, boolean allowSharingImages, boolean saveImagesToGallery, int saveImagesToGalleryMaxWidth, int saveImagesToGalleryMaxHeight, String saveImagesToGalleryScaleType, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; allowTextSelection: " + allowTextSelection + ", longPressToCopyText: " + longPressToCopyText + ", allowSharingImages: " + allowSharingImages + ", saveImagesToGallery: " + saveImagesToGallery + ", saveImagesToGalleryMaxWidth: " + saveImagesToGalleryMaxWidth + ", saveImagesToGalleryMaxHeight: " + saveImagesToGalleryMaxHeight + ", saveImagesToGalleryScaleType: " + saveImagesToGalleryScaleType);
        this.mAllowTextSelection = allowTextSelection;
        this.mLongPressToCopyText = longPressToCopyText;
        this.mAllowSharingImages = allowSharingImages;
        this.mSaveImagesToGallery = saveImagesToGallery;
        this.mSaveImagesToGalleryMaxWidth = saveImagesToGalleryMaxWidth;
        this.mSaveImagesToGalleryMaxHeight = saveImagesToGalleryMaxHeight;
        this.mSaveImagesToGalleryScaleType = saveImagesToGalleryScaleType;
        this.mStringsProperties = stringsProperties;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applisto.appcloner.classes.secondary.util.activity.TouchViewActivityLifecycleListener, com.applisto.appcloner.classes.secondary.util.activity.ActivityLifecycleListener
    public void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        this.mResumedActivity = activity;
        Bitmap bitmap = this.mPendingBitmap;
        if (bitmap != null) {
            shareOrSaveBitmap(activity, bitmap, true);
            this.mPendingBitmap = null;
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.TouchViewActivityLifecycleListener
    protected void onLongClick(View view, MotionEvent event) {
        ClipboardManager clipboard;
        String str = TAG;
        Log.i(str, "onLongClick; view: " + view);
        Context context = view.getContext();
        if (view instanceof TextView) {
            if (this.mAllowTextSelection) {
                try {
                    TextView textView = (TextView) view;
                    if (textView == this.mSelectableView) {
                        makeUnselectable();
                        Toast.makeText(context, this.mStringsProperties.getProperty("allow_text_selection_disabled_message"), 1).show();
                    } else {
                        try {
                            makeSelectable(textView);
                            Toast.makeText(context, this.mStringsProperties.getProperty("allow_text_selection_enabled_message"), 1).show();
                        } catch (Exception e) {
                            Log.w(TAG, e);
                            Toast.makeText(context, this.mStringsProperties.getProperty("allow_text_selection_enabled_error_message"), 1).show();
                        }
                    }
                    this.mDispatchNextEvent = false;
                } catch (Exception e2) {
                    Log.w(TAG, e2);
                }
            } else if (this.mLongPressToCopyText) {
                try {
                    CharSequence text = ((TextView) view).getText();
                    if (!TextUtils.isEmpty(text) && (clipboard = (ClipboardManager) view.getContext().getSystemService("clipboard")) != null) {
                        ClipData clip = ClipData.newPlainText("", text);
                        clipboard.setPrimaryClip(clip);
                        Toast.makeText(context, this.mStringsProperties.getProperty("text_copied_message"), 1).show();
                    }
                } catch (Exception e3) {
                    Log.w(TAG, e3);
                }
            }
        }
        if (this.mAllowSharingImages && (view instanceof ImageView)) {
            try {
                ImageView imageView = (ImageView) view;
                Drawable drawable = imageView.getDrawable();
                Bitmap bitmap = drawableToBitmap(drawable);
                shareOrSaveBitmap(context, bitmap, false);
                this.mDispatchNextEvent = false;
            } catch (Exception e4) {
                Log.w(TAG, e4);
            }
        }
    }

    @Override // com.applisto.appcloner.classes.secondary.util.activity.TouchViewActivityLifecycleListener
    protected boolean shouldDispatchEvent(MotionEvent event) {
        if (this.mDispatchNextEvent) {
            return true;
        }
        if (event.getAction() == 1) {
            this.mDispatchNextEvent = true;
            return false;
        }
        return false;
    }

    private void makeSelectable(TextView textView) {
        makeUnselectable();
        this.mSelectableView = textView;
        this.mClickable = this.mSelectableView.isClickable();
        this.mSelectableView.setCursorVisible(true);
        TextView textView2 = this.mSelectableView;
        textView2.setText(textView2.getText(), TextView.BufferType.SPANNABLE);
        this.mSelectableView.setTextIsSelectable(true);
        this.mSelectableView.onTextContextMenuItem(16908319);
    }

    private void makeUnselectable() {
        TextView textView = this.mSelectableView;
        if (textView != null) {
            textView.setTextIsSelectable(false);
            this.mSelectableView.setClickable(this.mClickable);
            this.mSelectableView = null;
        }
    }

    private void shareOrSaveBitmap(Context context, Bitmap bitmap, boolean retry) {
        String str = TAG;
        Log.i(str, "shareOrSaveBitmap; bitmap: " + bitmap + ", retry: " + retry);
        new AnonymousClass1(bitmap, retry, context).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.applisto.appcloner.classes.secondary.AllowTextSelectionSharingImages$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public class AnonymousClass1 extends Thread {
        private Bitmap mBitmap;
        final /* synthetic */ Bitmap val$bitmap;
        final /* synthetic */ Context val$context;
        final /* synthetic */ boolean val$retry;

        AnonymousClass1(Bitmap bitmap, boolean z, Context context) {
            this.val$bitmap = bitmap;
            this.val$retry = z;
            this.val$context = context;
            this.mBitmap = this.val$bitmap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (AllowTextSelectionSharingImages.this.mSaveImagesToGallery) {
                try {
                    if (AllowTextSelectionSharingImages.this.mSaveImagesToGalleryMaxWidth != 0 || AllowTextSelectionSharingImages.this.mSaveImagesToGalleryMaxHeight != 0) {
                        Log.i(AllowTextSelectionSharingImages.TAG, "shareOrSaveBitmap (1); mBitmap.getWidth(): " + this.mBitmap.getWidth() + ", mBitmap.getHeight(): " + this.mBitmap.getHeight());
                        this.mBitmap = ImageUtils.resizeBitmap(this.mBitmap, AllowTextSelectionSharingImages.this.mSaveImagesToGalleryMaxWidth == 0 ? this.mBitmap.getWidth() : AllowTextSelectionSharingImages.this.mSaveImagesToGalleryMaxWidth, AllowTextSelectionSharingImages.this.mSaveImagesToGalleryMaxHeight == 0 ? this.mBitmap.getHeight() : AllowTextSelectionSharingImages.this.mSaveImagesToGalleryMaxHeight, ImageUtils.ScaleType.valueOf(AllowTextSelectionSharingImages.this.mSaveImagesToGalleryScaleType));
                        Log.i(AllowTextSelectionSharingImages.TAG, "shareOrSaveBitmap (2); mBitmap.getWidth(): " + this.mBitmap.getWidth() + ", mBitmap.getHeight(): " + this.mBitmap.getHeight());
                    }
                } catch (Exception e) {
                    Log.w(AllowTextSelectionSharingImages.TAG, e);
                }
                if (Build.VERSION.SDK_INT >= 23 && Utils.getTargetSdkVersion(AllowTextSelectionSharingImages.this.mResumedActivity) >= 23 && AllowTextSelectionSharingImages.this.mResumedActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    if (!this.val$retry) {
                        AllowTextSelectionSharingImages.this.mPendingBitmap = this.mBitmap;
                        AllowTextSelectionSharingImages.this.mHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AllowTextSelectionSharingImages$1$p_-E5sRGc7sHFbr_8tFp_NbY98w
                            @Override // java.lang.Runnable
                            public final void run() {
                                AllowTextSelectionSharingImages.AnonymousClass1.this.lambda$run$0$AllowTextSelectionSharingImages$1();
                            }
                        });
                        return;
                    }
                    return;
                }
                String description = "IMG_" + ((Object) DateFormat.format("yyyyMMdd_HHmmss", new Date()));
                Uri uri = ImageUtils.addImageToMediaStore(this.val$context.getContentResolver(), this.mBitmap, description, description);
                Log.i(AllowTextSelectionSharingImages.TAG, "run; uri: " + uri);
                if (uri != null) {
                    Handler handler = AllowTextSelectionSharingImages.this.mHandler;
                    final Context context = this.val$context;
                    handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AllowTextSelectionSharingImages$1$Q4rAq0NJps78BtouckNwTbQpVx4
                        @Override // java.lang.Runnable
                        public final void run() {
                            AllowTextSelectionSharingImages.AnonymousClass1.this.lambda$run$1$AllowTextSelectionSharingImages$1(context);
                        }
                    });
                    return;
                }
                Handler handler2 = AllowTextSelectionSharingImages.this.mHandler;
                final Context context2 = this.val$context;
                handler2.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AllowTextSelectionSharingImages$1$ybfFNea5a4-Fjeikb9W3l93LVro
                    @Override // java.lang.Runnable
                    public final void run() {
                        AllowTextSelectionSharingImages.AnonymousClass1.this.lambda$run$2$AllowTextSelectionSharingImages$1(context2);
                    }
                });
                return;
            }
            try {
                File cacheDir = this.val$context.getCacheDir();
                Log.i(AllowTextSelectionSharingImages.TAG, "run; cacheDir: " + cacheDir);
                File file = new File(cacheDir, "share_image.png");
                file.deleteOnExit();
                Log.i(AllowTextSelectionSharingImages.TAG, "run; file: " + file);
                Uri uri2 = Uri.parse("content://" + this.val$context.getPackageName() + ".com.applisto.appcloner.classes.DefaultProvider/Image.png");
                Log.i(AllowTextSelectionSharingImages.TAG, "run; uri: " + uri2);
                OutputStream os = new FileOutputStream(file);
                this.mBitmap.compress(Bitmap.CompressFormat.PNG, 0, os);
                os.close();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("image/png");
                intent.putExtra("android.intent.extra.STREAM", uri2);
                this.val$context.startActivity(Intent.createChooser(intent, AllowTextSelectionSharingImages.this.mStringsProperties.getProperty("allow_sharing_images_sharing_title")));
                Handler handler3 = AllowTextSelectionSharingImages.this.mHandler;
                final Context context3 = this.val$context;
                handler3.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AllowTextSelectionSharingImages$1$6ZZesZTW-Cpc-oPakdgnona4hS4
                    @Override // java.lang.Runnable
                    public final void run() {
                        AllowTextSelectionSharingImages.AnonymousClass1.this.lambda$run$3$AllowTextSelectionSharingImages$1(context3);
                    }
                });
            } catch (Exception e2) {
                Log.w(AllowTextSelectionSharingImages.TAG, e2);
                Handler handler4 = AllowTextSelectionSharingImages.this.mHandler;
                final Context context4 = this.val$context;
                handler4.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$AllowTextSelectionSharingImages$1$WmLdl7XSfezmALLJ6YHGPhJOcm4
                    @Override // java.lang.Runnable
                    public final void run() {
                        AllowTextSelectionSharingImages.AnonymousClass1.this.lambda$run$4$AllowTextSelectionSharingImages$1(context4);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$run$0$AllowTextSelectionSharingImages$1() {
            AllowTextSelectionSharingImages.this.mResumedActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
        }

        public /* synthetic */ void lambda$run$1$AllowTextSelectionSharingImages$1(Context context) {
            Toast.makeText(context, AllowTextSelectionSharingImages.this.mStringsProperties.getProperty("image_saved_to_gallery_message"), 1).show();
        }

        public /* synthetic */ void lambda$run$2$AllowTextSelectionSharingImages$1(Context context) {
            Toast.makeText(context, AllowTextSelectionSharingImages.this.mStringsProperties.getProperty("image_saved_to_gallery_error_message"), 1).show();
        }

        public /* synthetic */ void lambda$run$3$AllowTextSelectionSharingImages$1(Context context) {
            Toast.makeText(context, AllowTextSelectionSharingImages.this.mStringsProperties.getProperty("allow_sharing_images_sharing_message"), 0).show();
        }

        public /* synthetic */ void lambda$run$4$AllowTextSelectionSharingImages$1(Context context) {
            Toast.makeText(context, AllowTextSelectionSharingImages.this.mStringsProperties.getProperty("allow_sharing_images_sharing_error_message"), 1).show();
        }
    }

    private static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        int w = drawable.getIntrinsicWidth();
        int h = drawable.getIntrinsicHeight();
        if (w <= 0 || h <= 0) {
            Rect bounds = drawable.getBounds();
            w = bounds.width();
            h = bounds.height();
        }
        String str = TAG;
        Log.i(str, "drawableToBitmap; w: " + w + ", h: " + h);
        if (w <= 0 || h <= 0) {
            throw new IllegalStateException();
        }
        Bitmap bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }
}
