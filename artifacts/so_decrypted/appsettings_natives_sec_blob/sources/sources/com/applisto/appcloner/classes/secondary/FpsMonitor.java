package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.Utils;
import jp.wasabeef.takt.Seat;
import jp.wasabeef.takt.Takt;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class FpsMonitor {
    private static final String TAG = FpsMonitor.class.getSimpleName();

    public void install(Context context, String horizontalAlignment, String verticalAlignment, String size, int color, float opacity) {
        float s;
        String str = TAG;
        Log.i(str, "install; horizontalAlignment: " + horizontalAlignment + ", verticalAlignment: " + verticalAlignment + ", size: " + size + ", color: " + color + ", opacity: " + opacity);
        Seat seat = null;
        if ("TOP".equals(verticalAlignment)) {
            if ("LEFT".equals(horizontalAlignment)) {
                seat = Seat.TOP_LEFT;
            } else if ("CENTER".equals(horizontalAlignment)) {
                seat = Seat.TOP_CENTER;
            } else if ("RIGHT".equals(horizontalAlignment)) {
                seat = Seat.TOP_RIGHT;
            }
        } else if ("CENTER".equals(verticalAlignment)) {
            if ("LEFT".equals(horizontalAlignment)) {
                seat = Seat.LEFT_CENTER;
            } else if ("CENTER".equals(horizontalAlignment)) {
                seat = Seat.CENTER;
            } else if ("RIGHT".equals(horizontalAlignment)) {
                seat = Seat.RIGHT_CENTER;
            }
        } else if ("BOTTOM".equals(verticalAlignment)) {
            if ("LEFT".equals(horizontalAlignment)) {
                seat = Seat.BOTTOM_LEFT;
            } else if ("CENTER".equals(horizontalAlignment)) {
                seat = Seat.BOTTOM_CENTER;
            } else if ("RIGHT".equals(horizontalAlignment)) {
                seat = Seat.BOTTOM_RIGHT;
            }
        }
        if ("HUGE".equals(size)) {
            s = 45.0f;
        } else if ("LARGE".equals(size)) {
            s = 30.0f;
        } else if ("MEDIUM".equals(size)) {
            s = 22.0f;
        } else {
            s = 15.0f;
        }
        try {
            Takt.stock(Utils.getApplication()).seat(seat).interval(250).color(color).size(s).alpha(opacity);
        } catch (Throwable t) {
            Log.w(TAG, t);
        }
    }
}
