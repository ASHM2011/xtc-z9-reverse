package com.applisto.appcloner.classes.secondary.ntp;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class Client {
    private String mHost;
    private int mPort;
    private int mTimeout;

    public Client(int port, String host, int timeout) {
        this.mPort = port;
        this.mHost = host;
        this.mTimeout = timeout;
    }

    public long getServerTimestamp() throws IOException {
        if (this.mPort <= 0 || this.mHost == null || this.mTimeout < 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }
        DatagramSocket socket = new DatagramSocket();
        socket.setSoTimeout(this.mTimeout);
        InetAddress hostAddr = InetAddress.getByName(this.mHost);
        Message req = new Message();
        req.version = (byte) 4;
        req.mode = (byte) 3;
        req.stratum = (byte) 3;
        req.refId = "LOCL".getBytes();
        req.xmtTime = NtpTimestamp.now();
        byte[] buffer = req.toByteArray();
        socket.send(new DatagramPacket(buffer, buffer.length, hostAddr, this.mPort));
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        NtpTimestamp destTime = NtpTimestamp.now();
        long client = System.currentTimeMillis();
        Message resp = new Message(packet.getData());
        socket.close();
        double t = ((resp.recTime.value - resp.orgTime.value) + (resp.xmtTime.value - destTime.value)) / 2.0d;
        long offset = (long) (1000.0d * t);
        return client + offset;
    }
}
