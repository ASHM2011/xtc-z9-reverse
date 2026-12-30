package com.applisto.appcloner.classes.secondary;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.DisableShareActions;
import com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook;
import com.applisto.appcloner.classes.secondary.util.Log;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class DisableShareActions {
    private static final String TAG = DisableShareActions.class.getSimpleName();
    private Handler mHandler = new Handler();

    public void install(Context context, Properties stringsProperties) {
        Log.i(TAG, "install; ");
        new AnonymousClass1(context, stringsProperties).install(context);
    }

    /* renamed from: com.applisto.appcloner.classes.secondary.DisableShareActions$1  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    class AnonymousClass1 extends ExecStartActivityHook {
        final /* synthetic */ Context val$context;
        final /* synthetic */ Properties val$stringsProperties;

        AnonymousClass1(Context context, Properties properties) {
            this.val$context = context;
            this.val$stringsProperties = properties;
        }

        @Override // com.applisto.appcloner.classes.secondary.util.ExecStartActivityHook
        protected boolean onExecStartActivity(ExecStartActivityHook.ExecStartActivityArgs args) {
            if (args.intent != null) {
                if ("android.intent.action.CHOOSER".equals(args.intent.getAction()) || "android.intent.action.SEND".equals(args.intent.getAction()) || "android.intent.action.SEND_MULTIPLE".equals(args.intent.getAction())) {
                    Log.i(DisableShareActions.TAG, "onExecStartActivity; ignoring ACTION_CHOOSER, ACTION_SEND, ACTION_SEND_MULTIPLE");
                    Handler handler = DisableShareActions.this.mHandler;
                    final Context context = this.val$context;
                    final Properties properties = this.val$stringsProperties;
                    handler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$DisableShareActions$1$jVFXhwIHqK924G3IHm3IMYvfjNA
                        @Override // java.lang.Runnable
                        public final void run() {
                            DisableShareActions.AnonymousClass1.lambda$onExecStartActivity$0(context, properties);
                        }
                    });
                    return false;
                }
                return true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onExecStartActivity$0(Context context, Properties stringsProperties) {
            try {
                Toast.makeText(context, stringsProperties.getProperty("disable_share_actions_disabled_message"), 0).show();
            } catch (Exception e) {
                Log.w(DisableShareActions.TAG, e);
            }
        }
    }
}
