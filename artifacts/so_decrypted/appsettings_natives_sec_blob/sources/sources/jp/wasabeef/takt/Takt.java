package jp.wasabeef.takt;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import jp.wasabeef.takt.LifecycleListener;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class Takt {
    private static final Program program = new Program();

    private Takt() {
    }

    public static Program stock(Application application) {
        return program.prepare(application);
    }

    public static void play() {
        program.play();
    }

    public static void finish() {
        program.stop();
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public static class Program implements LifecycleListener.LifecycleCallbackListener {
        private Application app;
        private TextView fpsText;
        private Metronome metronome;
        private WindowManager.LayoutParams params;
        private View stageView;
        private WindowManager wm;
        private boolean show = true;
        private boolean isPlaying = false;
        private boolean showSetting = true;
        private boolean customControl = false;
        private final DecimalFormat decimal = new DecimalFormat("#.0' fps'");

        /* JADX INFO: Access modifiers changed from: private */
        public Program prepare(Application application) {
            this.metronome = new Metronome();
            this.params = new WindowManager.LayoutParams();
            WindowManager.LayoutParams layoutParams = this.params;
            layoutParams.width = -2;
            layoutParams.height = -2;
            application.registerActivityLifecycleCallbacks(new LifecycleListener(this));
            if (isOverlayApiDeprecated()) {
                this.params.type = 2038;
            } else {
                this.params.type = 2005;
            }
            WindowManager.LayoutParams layoutParams2 = this.params;
            layoutParams2.flags = 184;
            layoutParams2.format = -3;
            layoutParams2.gravity = Seat.BOTTOM_RIGHT.getGravity();
            this.params.x = 10;
            this.app = application;
            this.wm = (WindowManager) WindowManager.class.cast(application.getSystemService("window"));
            RelativeLayout stageView = new RelativeLayout(this.app);
            this.stageView = stageView;
            this.fpsText = new TextView(this.app);
            this.fpsText.setTextColor(-1);
            this.fpsText.setShadowLayer(4.0f, 6.0f, 6.0f, 1996488704);
            stageView.addView(this.fpsText, new RelativeLayout.LayoutParams(-2, -2));
            listener(new Audience() { // from class: jp.wasabeef.takt.Takt.Program.1
                @Override // jp.wasabeef.takt.Audience
                public void heartbeat(double fps) {
                    if (Program.this.fpsText != null) {
                        Program.this.fpsText.setText(Program.this.decimal.format(fps));
                    }
                }
            });
            return this;
        }

        @Override // jp.wasabeef.takt.LifecycleListener.LifecycleCallbackListener
        public void onAppForeground() {
            if (!this.customControl) {
                play();
            }
        }

        @Override // jp.wasabeef.takt.LifecycleListener.LifecycleCallbackListener
        public void onAppBackground() {
            if (!this.customControl) {
                stop();
            }
        }

        public void play() {
            if (!hasOverlayPermission()) {
                if (this.showSetting) {
                    startOverlaySettingActivity();
                    return;
                } else {
                    Log.w("takt", "Application has no Overlay permission");
                    return;
                }
            }
            this.metronome.start();
            if (this.show && !this.isPlaying) {
                this.wm.addView(this.stageView, this.params);
                this.isPlaying = true;
            }
        }

        public void stop() {
            View view;
            this.metronome.stop();
            if (this.show && (view = this.stageView) != null) {
                try {
                    this.wm.removeView(view);
                } catch (Exception e) {
                }
                this.isPlaying = false;
            }
        }

        public Program color(int color) {
            this.fpsText.setTextColor(color);
            return this;
        }

        public Program size(float size) {
            this.fpsText.setTextSize(size);
            return this;
        }

        public Program useCustomControl() {
            this.customControl = true;
            return this;
        }

        public Program alpha(float alpha) {
            this.fpsText.setAlpha(alpha);
            return this;
        }

        public Program interval(int ms) {
            this.metronome.setInterval(ms);
            return this;
        }

        public Program listener(Audience audience) {
            this.metronome.addListener(audience);
            return this;
        }

        public Program hide() {
            this.show = false;
            return this;
        }

        public Program seat(Seat seat) {
            this.params.gravity = seat.getGravity();
            return this;
        }

        public Program showOverlaySetting(boolean enable) {
            this.showSetting = enable;
            return this;
        }

        private boolean isOverlayApiDeprecated() {
            return Build.VERSION.SDK_INT >= 26;
        }

        private boolean hasOverlayPermission() {
            return Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this.app);
        }

        private void startOverlaySettingActivity() {
            if (Build.VERSION.SDK_INT >= 23) {
                Application application = this.app;
                application.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + this.app.getPackageName())).addFlags(268435456));
            }
        }
    }
}
