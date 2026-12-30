package com.applisto.appcloner.classes.secondary.util;

import android.view.GestureDetector;
import android.view.MotionEvent;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class OnSwipeListener extends GestureDetector.SimpleOnGestureListener {
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        float x1 = e1.getX();
        float y1 = e1.getY();
        float x2 = e2.getX();
        float y2 = e2.getY();
        Direction direction = getDirection(x1, y1, x2, y2);
        return onSwipe(direction, e1, e2);
    }

    protected boolean onSwipe(Direction swipeDirection, MotionEvent e1, MotionEvent e2) {
        return false;
    }

    private Direction getDirection(float x1, float y1, float x2, float y2) {
        double angle = getAngle(x1, y1, x2, y2);
        return Direction.fromAngle(angle);
    }

    private double getAngle(float x1, float y1, float x2, float y2) {
        double rad = Math.atan2(y1 - y2, x2 - x1) + 3.141592653589793d;
        return (((rad * 180.0d) / 3.141592653589793d) + 180.0d) % 360.0d;
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        public static Direction fromAngle(double angle) {
            if (!inRange(angle, 45.0f, 135.0f)) {
                if (inRange(angle, 0.0f, 45.0f) || inRange(angle, 315.0f, 360.0f)) {
                    return RIGHT;
                }
                if (inRange(angle, 225.0f, 315.0f)) {
                    return DOWN;
                }
                return LEFT;
            }
            return UP;
        }

        private static boolean inRange(double angle, float init, float end) {
            return angle >= ((double) init) && angle < ((double) end);
        }
    }
}
