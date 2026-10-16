package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class SocketReadThread extends java.lang.Thread {
    private static final java.util.concurrent.atomic.AtomicInteger CHANNEL_ID = new java.util.concurrent.atomic.AtomicInteger(16);
    public static final int MIN_TRANS_OUT_BYTES = 8;
    public static final int RECEIVE_BUFFER_SIZE = 327680;
    public static final int SEND_BUFFER_SIZE = 327680;
    private static final java.lang.String SOCKET_READ_THREAD_NAME = "SocketReadThread";
    private static final java.lang.String TAG = "AOASocketReadThread";
    private static final int WAIT_SOCKET_READY_TIMEOUT = 500;
    private boolean mIsRunning;
    private final java.lang.String mSocketName;
    private final int mSocketPort;
    private final java.lang.String mThreadName;
    private final java.util.concurrent.CountDownLatch mReadyRunning = new java.util.concurrent.CountDownLatch(1);
    private final byte[] mAoaMsgHead = new byte[8];
    private java.net.Socket mSocket = null;
    private java.io.BufferedInputStream mInputStream = null;
    private java.io.BufferedOutputStream mOutputStream = null;
    private volatile int mChannelId = -1;
    private int mSocketType = -1;
    private int mChannelMsgType = 2;

    abstract java.net.Socket waitSocketConnect();

    void peerCreateProxyClientSocket() {
    }

    public SocketReadThread(int port, java.lang.String name, int channelId) {
        this.mSocketPort = port;
        java.lang.String str = name + SOCKET_READ_THREAD_NAME;
        this.mThreadName = str;
        setName(str);
        com.easy.logger.EasyLog.d(TAG, "Create " + str + ",ChannelId " + channelId);
        this.mSocketName = name;
        if (channelId != -1) {
            setChannelId(channelId);
        }
        this.mIsRunning = true;
    }

    public boolean isRunning() {
        return this.mIsRunning;
    }

    public java.lang.String getThreadName() {
        return this.mThreadName;
    }

    public java.lang.String getSocketName() {
        return this.mSocketName;
    }

    public int getSocketPort() {
        return this.mSocketPort;
    }

    public void setSocketType(int type) {
        this.mSocketType = type;
    }

    public int getSocketType() {
        return this.mSocketType;
    }

    public boolean isSeverSocket() {
        return getSocketType() == 1;
    }

    public int getChannelMsgType() {
        return this.mChannelMsgType;
    }

    public void setChannelMsgType(int channelMsgType) {
        if (channelMsgType != 1 && channelMsgType != 2) {
            com.easy.logger.EasyLog.e(TAG, "invalid msg type");
        } else {
            this.mChannelMsgType = channelMsgType;
        }
    }

    public boolean isUseUCarMsg() {
        return getChannelMsgType() == 1;
    }

    public void setChannelId(int channelId) {
        if (channelId == -1) {
            com.easy.logger.EasyLog.e(TAG, "set " + this.mSocketName + " channel id failed, use invalid channel id");
        } else if (this.mChannelId != -1) {
            com.easy.logger.EasyLog.w(TAG, "set " + this.mSocketName + " channel id failed, channel id already set");
        } else {
            this.mChannelId = channelId;
            java.lang.System.arraycopy(com.ucar.util.ByteConvert.intToBytes(this.mChannelId), 0, this.mAoaMsgHead, 0, 4);
        }
    }

    /* renamed from: com.ucar.connect.aoa.SocketReadThread$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ucar$protocol$channel$ChannelType;

        static {
            int[] iArr = new int[com.ucar.protocol.channel.ChannelType.values().length];
            $SwitchMap$com$ucar$protocol$channel$ChannelType = iArr;
            try {
                iArr[com.ucar.protocol.channel.ChannelType.RTP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.RTSP.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.UIBC.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.AUTH.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.CONTROL.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.MEDIA.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.SENSOR.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$ucar$protocol$channel$ChannelType[com.ucar.protocol.channel.ChannelType.CERT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
        }
    }

    public int autoGenChannelId(int port) {
        com.ucar.protocol.channel.ChannelType type = com.ucar.protocol.channel.ChannelType.fromPort(port);
        switch (com.ucar.connect.aoa.SocketReadThread.AnonymousClass1.$SwitchMap$com$ucar$protocol$channel$ChannelType[type.ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 7;
            case 5:
                return 2;
            case 6:
                return 6;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                int channelId = CHANNEL_ID.getAndIncrement();
                return channelId;
        }
    }

    public int getChannelId() {
        return this.mChannelId;
    }

    public void cancel() throws java.io.IOException {
        try {
            java.net.Socket socket = this.mSocket;
            if (socket != null) {
                socket.close();
                this.mSocket = null;
            }
            java.io.BufferedInputStream bufferedInputStream = this.mInputStream;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
                this.mInputStream = null;
            }
            java.io.BufferedOutputStream bufferedOutputStream = this.mOutputStream;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
                this.mOutputStream = null;
            }
            this.mIsRunning = false;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Close " + this.mThreadName + " fail. ", e);
        }
    }

    public void waitReadThreadRunning() throws java.lang.InterruptedException {
        try {
            com.easy.logger.EasyLog.i(TAG, "Waiting for socket running");
            boolean result = this.mReadyRunning.await(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
            if (!result) {
                com.easy.logger.EasyLog.i(TAG, "Waiting for socket ready timeout");
            }
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(TAG, "Socket READY.await() failed.", e);
        }
    }

    public void notifyReadThreadReady() {
        this.mReadyRunning.countDown();
    }

    public int tryReadData(byte[] buffer, int offset, int len) throws java.io.IOException {
        try {
            java.io.BufferedInputStream bufferedInputStream = this.mInputStream;
            if (bufferedInputStream != null) {
                return bufferedInputStream.read(buffer, offset, len);
            }
            throw new java.io.IOException("mInputStream is null");
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, this.mSocketName + " tryReadData exception:" + e.getMessage(), e);
            return -1;
        }
    }

    public int readData(byte[] buffer, int offset, int len) throws java.io.IOException {
        try {
            if (this.mInputStream != null) {
                int cnt = len;
                int dataLen = 0;
                while (cnt > 0) {
                    int r = this.mInputStream.read(buffer, offset + dataLen, cnt);
                    if (r > 0) {
                        cnt -= r;
                        dataLen += r;
                    } else {
                        throw new java.io.IOException("Receive Data Error: ret = " + r);
                    }
                }
                if (dataLen != len) {
                    throw new java.io.IOException("Expect receive " + len + " bytes, but received " + dataLen + " bytes");
                }
                return dataLen;
            }
            throw new java.io.IOException("mInputStream is null");
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, this.mSocketName + " readData exception:" + e.getMessage(), e);
            return -1;
        }
    }

    public int writeData(byte[] buffer, int offset, int len) throws java.io.IOException {
        try {
            java.io.BufferedOutputStream bufferedOutputStream = this.mOutputStream;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.write(buffer, offset, len);
                this.mOutputStream.flush();
                return len;
            }
            throw new java.io.IOException("mOutputStream is null");
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, this.mSocketName + " writeData exception:" + e.getMessage(), e);
            return -1;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        com.easy.logger.EasyLog.d(TAG, "Begin to run in " + this.mThreadName);
        if (getSocketType() != 2) {
            notifyReadThreadReady();
        }
        java.net.Socket socketWaitSocketConnect = waitSocketConnect();
        this.mSocket = socketWaitSocketConnect;
        if (socketWaitSocketConnect != null) {
            try {
                this.mInputStream = new java.io.BufferedInputStream(this.mSocket.getInputStream());
                this.mOutputStream = new java.io.BufferedOutputStream(this.mSocket.getOutputStream());
                peerCreateProxyClientSocket();
            } catch (java.io.IOException e) {
                com.easy.logger.EasyLog.e(TAG, "Get Exception in " + this.mThreadName, e);
            }
        }
        if (getSocketType() == 2) {
            notifyReadThreadReady();
        }
        try {
            byte[] msg = new byte[20];
            byte[] rawMsg = new byte[com.ucar.connect.aoa.CommonParams.MSG_RAW_SOCKET_SIZE_BYTE];
            while (true) {
                java.net.Socket socket = this.mSocket;
                if (socket != null && this.mIsRunning) {
                    if (!socket.isConnected()) {
                        com.easy.logger.EasyLog.e(TAG, "socket is disconnected when read data");
                        return;
                    }
                    if (this.mChannelMsgType == 1) {
                        if (readData(msg, 0, 20) >= 0) {
                            int lenMsg = com.ucar.util.ByteConvert.bytesToInt(msg, 0);
                            int lenMsgData = lenMsg - 20;
                            com.ucar.util.ByteConvert.intToBytes(lenMsg, this.mAoaMsgHead, 4);
                            if (msg.length < lenMsg) {
                                byte[] tmpMsg = msg;
                                msg = new byte[lenMsg];
                                java.lang.System.arraycopy(tmpMsg, 0, msg, 0, 20);
                            }
                            if (readData(msg, 20, lenMsgData) >= 0) {
                                if (com.ucar.connect.aoa.AOAHostSetup.getInstance().bulkTransferOut(this.mAoaMsgHead, 8, msg, lenMsg) < 0) {
                                    com.easy.logger.EasyLog.e(TAG, "ucar data bulkTransferOut fail");
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        int lenMsgData2 = tryReadData(rawMsg, 0, com.ucar.connect.aoa.CommonParams.MSG_RAW_SOCKET_SIZE_BYTE);
                        if (lenMsgData2 >= 0) {
                            com.ucar.util.ByteConvert.intToBytes(lenMsgData2, this.mAoaMsgHead, 4);
                            if (com.ucar.connect.aoa.AOAHostSetup.getInstance().bulkTransferOut(this.mAoaMsgHead, 8, rawMsg, java.lang.Math.max(lenMsgData2, 8)) < 0) {
                                com.easy.logger.EasyLog.e(TAG, "raw data bulkTransferOut fail");
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        } catch (java.lang.Exception ex) {
            com.easy.logger.EasyLog.e(TAG, "get Exception in ReadThread", ex);
        }
    }

    public java.lang.String dumpMessage() {
        return "--------------------------------\nSocket name(" + getSocketName() + ")\nSocket port(" + getSocketPort() + ")\nChannel ID(" + getChannelId() + ")\nSocket type(" + (isSeverSocket() ? "server" : "client") + ")\nMsg type(" + (isUseUCarMsg() ? "ucar" : "raw") + ")\n";
    }

    @Override // java.lang.Thread
    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return dumpMessage();
    }
}
