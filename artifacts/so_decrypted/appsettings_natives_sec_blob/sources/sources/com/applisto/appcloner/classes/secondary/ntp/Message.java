package com.applisto.appcloner.classes.secondary.ntp;

import java.util.Arrays;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
class Message {
    byte leap;
    byte mode;
    NtpTimestamp orgTime;
    byte poll;
    byte precision;
    NtpTimestamp recTime;
    byte[] refId;
    NtpTimestamp refTime;
    byte stratum;
    byte version;
    NtpTimestamp xmtTime;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Message() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Message(byte[] data) {
        this.leap = (byte) (data[0] >> 6);
        this.version = (byte) ((data[0] & 56) >> 3);
        this.mode = (byte) (data[0] & 7);
        this.stratum = data[1];
        this.poll = data[2];
        this.precision = data[3];
        this.refTime = new NtpTimestamp(Arrays.copyOfRange(data, 16, 24));
        this.orgTime = new NtpTimestamp(Arrays.copyOfRange(data, 24, 32));
        this.recTime = new NtpTimestamp(Arrays.copyOfRange(data, 32, 40));
        this.xmtTime = new NtpTimestamp(Arrays.copyOfRange(data, 40, 48));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] toByteArray() {
        byte[] message = new byte[48];
        message[0] = (byte) ((this.leap << 6) | (this.version << 3) | this.mode);
        message[1] = this.stratum;
        message[2] = this.poll;
        message[3] = this.precision;
        NtpTimestamp ntpTimestamp = this.orgTime;
        byte[] bOrigin = ntpTimestamp != null ? ntpTimestamp.toByteArray() : null;
        NtpTimestamp ntpTimestamp2 = this.recTime;
        byte[] bRecv = ntpTimestamp2 != null ? ntpTimestamp2.toByteArray() : null;
        NtpTimestamp ntpTimestamp3 = this.xmtTime;
        byte[] bTrans = ntpTimestamp3 != null ? ntpTimestamp3.toByteArray() : null;
        for (int i = 0; i < 8; i++) {
            message[i + 32] = 0;
            message[i + 32] = 0;
            message[i + 24] = 0;
            if (bOrigin != null) {
                message[i + 24] = bOrigin[i];
            }
            if (bRecv != null) {
                message[i + 32] = bRecv[i];
            }
            if (bTrans != null) {
                message[i + 40] = bTrans[i];
            }
        }
        return message;
    }
}
