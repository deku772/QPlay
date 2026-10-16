package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class LocalServerSocketReadThread extends com.ucar.connect.aoa.SocketReadThread {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final java.lang.String TAG = "AOALocalServerSocketReadThread";
    private java.net.ServerSocket mServerSocket;

    public LocalServerSocketReadThread(int port, java.lang.String name, int channelMsgType) {
        super(port, name, -1);
        this.mServerSocket = null;
        try {
            this.mServerSocket = new java.net.ServerSocket(port);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Create " + name + " fail.", e);
        }
        setSocketType(1);
        setChannelMsgType(channelMsgType);
    }

    @Override // com.ucar.connect.aoa.SocketReadThread
    public java.net.Socket waitSocketConnect() throws java.io.IOException {
        try {
            if (this.mServerSocket != null && isRunning()) {
                java.net.Socket socket = this.mServerSocket.accept();
                if (socket == null) {
                    com.easy.logger.EasyLog.d(TAG, "One client connected fail: " + getThreadName());
                }
                com.easy.logger.EasyLog.d(TAG, "One client connected in " + getThreadName());
                if (socket == null) {
                    throw new java.lang.AssertionError();
                }
                socket.setTcpNoDelay(true);
                socket.setSendBufferSize(327680);
                socket.setReceiveBufferSize(327680);
                return socket;
            }
            return null;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Get Exception in accept:" + getThreadName(), e);
            return null;
        }
    }

    @Override // com.ucar.connect.aoa.SocketReadThread
    void peerCreateProxyClientSocket() {
        requestPeerCreateProxyClientSocket();
    }

    @Override // com.ucar.connect.aoa.SocketReadThread
    public void cancel() throws java.io.IOException {
        java.net.ServerSocket serverSocket = this.mServerSocket;
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (java.io.IOException e) {
                com.easy.logger.EasyLog.e(TAG, "Close " + getThreadName() + " server socket fail", e);
            }
        }
        super.cancel();
    }

    private void requestPeerCreateProxyClientSocket() {
        int channelId = autoGenChannelId(getSocketPort());
        setChannelId(channelId);
        com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyPeerCreateProxySocket(getSocketPort(), channelId, 2, getChannelMsgType());
    }
}
