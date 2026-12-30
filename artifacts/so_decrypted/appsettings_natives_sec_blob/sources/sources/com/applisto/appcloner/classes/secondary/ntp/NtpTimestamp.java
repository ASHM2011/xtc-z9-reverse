package com.applisto.appcloner.classes.secondary.ntp;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class NtpTimestamp {
    private static final double MAX_TIME = 4.294967296E9d;
    private static final long POSIX_TIME_CORRECTION = 2208988800L;
    double value;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public NtpTimestamp(byte[] data) {
        if (data == 0 || data.length != 8) {
            throw new IllegalArgumentException("Invalid input");
        }
        double d = 0.0d;
        for (int i = 0; i < 8; i++) {
            int usigned = data[i] < 0 ? data[i] + 256 : data[i];
            double d2 = usigned;
            Double.isNaN(d2);
            d = (256.0d * d) + d2;
        }
        this.value = d / MAX_TIME;
    }

    private NtpTimestamp(long posixTime) {
        double d = posixTime;
        Double.isNaN(d);
        double posixSec = d / 1000.0d;
        this.value = 2.2089888E9d + posixSec;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NtpTimestamp now() {
        return new NtpTimestamp(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] toByteArray() {
        byte[] data = new byte[8];
        double d = this.value / MAX_TIME;
        for (int i = 0; i < 8; i++) {
            double d2 = 256.0d * d;
            int i2 = (int) d2;
            int k = i2;
            if (i2 >= 256) {
                k = 255;
            }
            data[i] = (byte) k;
            double d3 = k;
            Double.isNaN(d3);
            d = d2 - d3;
        }
        return data;
    }
}
