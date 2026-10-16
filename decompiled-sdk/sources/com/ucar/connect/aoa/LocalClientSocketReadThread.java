package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class LocalClientSocketReadThread extends com.ucar.connect.aoa.SocketReadThread {
    private static final int CONNECT_SOCKET_TIME_MS = 100;
    private static final int LENGTH_OF_IPV4 = 4;
    private static final int RETRY_CONNECT_SOCKET_TIMES = 20;
    private static final java.lang.String SPLIT_REG_OF_IPV4 = "\\.";
    private static final java.lang.String TAG = "AOALocalClientSocketReadThread";

    public LocalClientSocketReadThread(int port, java.lang.String name, int channelId, int channelMsgType) {
        super(port, name, channelId);
        setSocketType(2);
        if (getChannelId() == -1) {
            com.easy.logger.EasyLog.e(TAG, "invalid channel id");
        }
        setChannelMsgType(channelMsgType);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        com.easy.logger.EasyLog.e(com.ucar.connect.aoa.LocalClientSocketReadThread.TAG, "Connect socket error: " + getSocketName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        return null;
     */
    @Override // com.ucar.connect.aoa.SocketReadThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.net.Socket waitSocketConnect() throws java.io.IOException {
        /*
            r5 = this;
            r0 = 20
        L2:
            int r1 = r0 + (-1)
            java.lang.String r2 = "AOALocalClientSocketReadThread"
            if (r0 <= 0) goto L74
            boolean r0 = r5.isRunning()
            if (r0 == 0) goto L74
            java.net.Socket r0 = new java.net.Socket     // Catch: java.io.IOException -> L2f
            r0.<init>()     // Catch: java.io.IOException -> L2f
            java.lang.String r3 = "127.0.0.1"
            int r4 = r5.getSocketPort()     // Catch: java.io.IOException -> L2f
            java.net.InetSocketAddress r3 = makeInetSocketAddress(r3, r4)     // Catch: java.io.IOException -> L2f
            r4 = 100
            r0.connect(r3, r4)     // Catch: java.io.IOException -> L2f
            r3 = 1
            r0.setTcpNoDelay(r3)     // Catch: java.io.IOException -> L2f
            r3 = 327680(0x50000, float:4.59177E-40)
            r0.setSendBufferSize(r3)     // Catch: java.io.IOException -> L2f
            r0.setReceiveBufferSize(r3)     // Catch: java.io.IOException -> L2f
            return r0
        L2f:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "start Connect socket fail "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r5.getSocketName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.easy.logger.EasyLog.d(r2, r3, r0)
            boolean r0 = r5.isRunning()     // Catch: java.lang.InterruptedException -> L56
            if (r0 == 0) goto L71
            r3 = 100
            sleep(r3)     // Catch: java.lang.InterruptedException -> L56
            goto L71
        L56:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "sleep exception: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r5.getSocketName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.easy.logger.EasyLog.d(r2, r3, r0)
        L71:
            r0 = r1
            goto L2
        L74:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Connect socket error: "
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r3 = r5.getSocketName()
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.easy.logger.EasyLog.e(r2, r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ucar.connect.aoa.LocalClientSocketReadThread.waitSocketConnect():java.net.Socket");
    }

    private static java.net.InetSocketAddress makeInetSocketAddress(java.lang.String address, int port) throws java.net.UnknownHostException {
        java.lang.String[] ipArray = address.split(SPLIT_REG_OF_IPV4);
        if (ipArray.length != 4) {
            throw new java.net.UnknownHostException("ip address is of illegal length");
        }
        byte[] ipBytes = new byte[4];
        for (int i = 0; i < 4; i++) {
            if (!android.text.TextUtils.isDigitsOnly(ipArray[i])) {
                throw new java.net.UnknownHostException("invalid ip address");
            }
            ipBytes[i] = (byte) (java.lang.Integer.parseInt(ipArray[i]) & 255);
        }
        return new java.net.InetSocketAddress(java.net.InetAddress.getByAddress(ipBytes), port);
    }
}
