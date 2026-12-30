package jp.wasabeef.takt;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public enum Seat {
    TOP_RIGHT(8388661),
    TOP_LEFT(8388659),
    TOP_CENTER(49),
    RIGHT_CENTER(8388629),
    LEFT_CENTER(8388627),
    CENTER(17),
    BOTTOM_RIGHT(8388693),
    BOTTOM_LEFT(8388691),
    BOTTOM_CENTER(81);
    
    private int gravity;

    Seat(int gravity) {
        this.gravity = gravity;
    }

    public int getGravity() {
        return this.gravity;
    }
}
