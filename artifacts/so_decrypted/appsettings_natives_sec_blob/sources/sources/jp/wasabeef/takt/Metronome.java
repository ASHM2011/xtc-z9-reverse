package jp.wasabeef.takt;

import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class Metronome implements Choreographer.FrameCallback {
    private long frameStartTime = 0;
    private int framesRendered = 0;
    private List<Audience> listeners = new ArrayList();
    private int interval = 500;
    private Choreographer choreographer = Choreographer.getInstance();

    public void start() {
        this.choreographer.postFrameCallback(this);
    }

    public void stop() {
        this.frameStartTime = 0L;
        this.framesRendered = 0;
        this.choreographer.removeFrameCallback(this);
    }

    public void addListener(Audience l) {
        this.listeners.add(l);
    }

    public void setInterval(int interval) {
        this.interval = interval;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        long currentTimeMillis = TimeUnit.NANOSECONDS.toMillis(frameTimeNanos);
        long j = this.frameStartTime;
        if (j > 0) {
            long timeSpan = currentTimeMillis - j;
            this.framesRendered++;
            if (timeSpan > this.interval) {
                double d = this.framesRendered * 1000;
                double d2 = timeSpan;
                Double.isNaN(d);
                Double.isNaN(d2);
                double fps = d / d2;
                this.frameStartTime = currentTimeMillis;
                this.framesRendered = 0;
                for (Audience audience : this.listeners) {
                    audience.heartbeat(fps);
                }
            }
        } else {
            this.frameStartTime = currentTimeMillis;
        }
        this.choreographer.postFrameCallback(this);
    }
}
