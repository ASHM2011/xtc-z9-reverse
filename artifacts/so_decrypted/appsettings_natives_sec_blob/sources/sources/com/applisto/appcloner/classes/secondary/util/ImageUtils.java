package com.applisto.appcloner.classes.secondary.util;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class ImageUtils {
    private static final String TAG = ImageUtils.class.getSimpleName();

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public enum ScaleType {
        CENTER_CROP,
        CENTER_INSIDE
    }

    public static Bitmap resizeBitmap(Bitmap bitmap, int newWidth, int newHeight) {
        return resizeBitmap(bitmap, newWidth, newHeight, null);
    }

    public static Bitmap resizeBitmap(Bitmap bitmap, int newWidth, int newHeight, ScaleType scaleType) {
        if (bitmap == null) {
            return null;
        }
        Bitmap scaledBitmap = Bitmap.createBitmap(newWidth, newHeight, Bitmap.Config.ARGB_8888);
        float ratioX = newWidth / bitmap.getWidth();
        float ratioY = newHeight / bitmap.getHeight();
        if (scaleType == ScaleType.CENTER_CROP) {
            if (ratioX > ratioY) {
                ratioY = ratioX;
            } else if (ratioY > ratioX) {
                ratioX = ratioY;
            }
        } else if (scaleType == ScaleType.CENTER_INSIDE) {
            if (ratioX < ratioY) {
                ratioY = ratioX;
            } else if (ratioY < ratioX) {
                ratioX = ratioY;
            }
        }
        float middleX = newWidth / 2.0f;
        float middleY = newHeight / 2.0f;
        Matrix scaleMatrix = new Matrix();
        scaleMatrix.setScale(ratioX, ratioY, middleX, middleY);
        Canvas canvas = new Canvas(scaledBitmap);
        canvas.setMatrix(scaleMatrix);
        canvas.drawBitmap(bitmap, middleX - (bitmap.getWidth() / 2.0f), middleY - (bitmap.getHeight() / 2.0f), new Paint(2));
        return scaledBitmap;
    }

    public static Uri addImageToMediaStore(ContentResolver cr, Bitmap source, String title, String description) {
        Uri uri;
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("_display_name", title);
        values.put("description", description);
        values.put("mime_type", "image/jpeg");
        values.put("date_added", Long.valueOf(System.currentTimeMillis() / 1000));
        values.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        try {
            uri = cr.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            try {
                Log.i(TAG, "addImageToMediaStore; uri: " + uri);
                if (source != null) {
                    OutputStream imageOut = cr.openOutputStream(uri);
                    source.compress(Bitmap.CompressFormat.JPEG, 50, imageOut);
                    imageOut.close();
                    long id = ContentUris.parseId(uri);
                    Bitmap miniThumb = MediaStore.Images.Thumbnails.getThumbnail(cr, id, 1, null);
                    storeThumbnail(cr, miniThumb, id, 50.0f, 50.0f, 3);
                } else {
                    cr.delete(uri, null, null);
                    uri = null;
                }
                return uri;
            } catch (Exception e) {
                e = e;
                Log.w(TAG, e);
                if (uri != null) {
                    cr.delete(uri, null, null);
                    return null;
                }
                return uri;
            }
        } catch (Exception e2) {
            e = e2;
            uri = null;
        }
    }

    private static Bitmap storeThumbnail(ContentResolver cr, Bitmap source, long id, float width, float height, int kind) {
        Matrix matrix = new Matrix();
        float scaleX = width / source.getWidth();
        float scaleY = height / source.getHeight();
        matrix.setScale(scaleX, scaleY);
        Bitmap thumb = Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        ContentValues values = new ContentValues(4);
        values.put("kind", Integer.valueOf(kind));
        values.put("image_id", Integer.valueOf((int) id));
        values.put("height", Integer.valueOf(thumb.getHeight()));
        values.put("width", Integer.valueOf(thumb.getWidth()));
        Uri url = cr.insert(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, values);
        try {
            OutputStream thumbOut = cr.openOutputStream(url);
            thumb.compress(Bitmap.CompressFormat.JPEG, 100, thumbOut);
            thumbOut.close();
            return thumb;
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException e2) {
            return null;
        }
    }
}
