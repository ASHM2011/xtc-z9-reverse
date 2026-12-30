package dalvik.system;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class BlockGuard {

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    public interface Policy {
        int getPolicyMask();

        void onNetwork() throws Exception;

        void onReadFromDisk();

        void onWriteToDisk();
    }
}
