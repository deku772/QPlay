package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AOAConnectManager {
    private static final java.lang.String AOA_CONNECT_THREAD_NAME = "AOAConnectThread";
    private static final int AOA_MAX_BYTES = 67108864;
    private static final java.lang.String AOA_READ_THREAD_NAME = "AOAReadThread";
    private static final long CONNECT_TIME_OUT_MS = 2000;

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    private static final com.ucar.connect.aoa.AOAConnectManager INSTANCE = new com.ucar.connect.aoa.AOAConnectManager();
    private static final int MSG_CREATE_PROXY_SOCKET_CHANNEL_ID_LEN = 4;
    private static final int MSG_CREATE_PROXY_SOCKET_CHANNEL_ID_OFFSET = 4;
    private static final int MSG_CREATE_PROXY_SOCKET_CHANNEL_TYPE_LEN = 1;
    private static final int MSG_CREATE_PROXY_SOCKET_CHANNEL_TYPE_OFFSET = 9;
    private static final int MSG_CREATE_PROXY_SOCKET_PORT_LEN = 4;
    private static final int MSG_CREATE_PROXY_SOCKET_PORT_OFFSET = 0;
    private static final int MSG_CREATE_PROXY_SOCKET_TYPE_LEN = 1;
    private static final int MSG_CREATE_PROXY_SOCKET_TYPE_OFFSET = 8;
    private static final int SLEEP_TO_CONNECT_AOA_TIME_MS = 500;
    private static final java.lang.String TAG = "AOAConnectManager";
    private com.ucar.connect.aoa.AOAAccessoryReceiver mAOAAccessoryReceiver;
    private java.util.Timer mReattachTimer;
    private java.util.TimerTask mReattachTimerTask;
    private final android.util.SparseArray<com.ucar.connect.aoa.SocketReadThread> mSocketsMap = new android.util.SparseArray<>();
    private volatile boolean mIsNetworkReady = false;
    private volatile boolean mIsConnectRight = false;
    private volatile boolean mIsDeviceDetached = true;
    private final java.util.concurrent.atomic.AtomicBoolean mIsNotifyDisconnected = new java.util.concurrent.atomic.AtomicBoolean(true);
    private android.content.Context mContext = null;
    private com.ucar.connect.aoa.AOAConnectManager.AOAConnectThread mAOAConnectThread = null;
    private com.ucar.connect.aoa.AOAConnectManager.AOAReadThread mAOAReadThread = null;
    private com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener mAOAConnectListener = null;

    public interface AOAConnectListener {
        void disconnected();

        void networkReady();

        void usbConnected();

        void usbPlugged(java.lang.String str, java.lang.String str2);
    }

    public static com.ucar.connect.aoa.AOAConnectManager getInstance() {
        return INSTANCE;
    }

    private AOAConnectManager() {
    }

    public void init(android.content.Context context, java.lang.String modeId, java.lang.String carId, java.lang.String carShortName, java.lang.String pinCode, java.lang.String protocolVersion, java.lang.String vendorData) {
        com.easy.logger.EasyLog.d(TAG, "init");
        if (this.mContext == null) {
            this.mContext = context;
            com.ucar.connect.aoa.AOAHostSetup.getInstance().init(this.mContext, modeId, carId, carShortName, pinCode, protocolVersion, vendorData);
            this.mAOAAccessoryReceiver = new com.ucar.connect.aoa.AOAAccessoryReceiver(context);
        }
    }

    public void deInit() {
        com.easy.logger.EasyLog.d(TAG, "deInit");
        stopAOAConnectThread();
        stopAOAReadThread();
        stopSocketReadThread();
        com.ucar.connect.aoa.AOAHostSetup.getInstance().deInitUsbDevice();
    }

    public void setListener(com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener listener) {
        this.mAOAConnectListener = listener;
    }

    public void notifyUsbPlugged(java.lang.String modelName, java.lang.String manufacturers) {
        com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener aOAConnectListener = this.mAOAConnectListener;
        if (aOAConnectListener != null) {
            aOAConnectListener.usbPlugged(modelName, manufacturers);
        }
    }

    public void notifyUsbConnected() {
        this.mIsDeviceDetached = false;
        this.mIsNotifyDisconnected.set(false);
        startAOAReadThread();
        com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener aOAConnectListener = this.mAOAConnectListener;
        if (aOAConnectListener != null) {
            aOAConnectListener.usbConnected();
        }
        stopAOAConnectThread();
    }

    public void notifyNetworkReady() {
        this.mIsConnectRight = true;
        com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener aOAConnectListener = this.mAOAConnectListener;
        if (aOAConnectListener != null) {
            aOAConnectListener.networkReady();
        }
    }

    public void notifyConnectError() {
        com.easy.logger.EasyLog.d(TAG, "notify connect error");
        this.mIsConnectRight = false;
        if (this.mIsDeviceDetached) {
            notifyDisconnected();
        }
    }

    public void notifyUsbDeviceDetached() {
        this.mIsDeviceDetached = true;
        notifyDisconnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDisconnected() {
        com.easy.logger.EasyLog.d(TAG, "notify disconnected, is connect right: " + this.mIsConnectRight);
        if (!this.mIsConnectRight && this.mIsNotifyDisconnected.compareAndSet(false, true)) {
            deInit();
            com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener aOAConnectListener = this.mAOAConnectListener;
            if (aOAConnectListener != null) {
                aOAConnectListener.disconnected();
            }
        }
    }

    public void startUsbDeviceScanning() {
        com.ucar.connect.aoa.AOAAccessoryReceiver aOAAccessoryReceiver = this.mAOAAccessoryReceiver;
        if (aOAAccessoryReceiver != null) {
            aOAAccessoryReceiver.registerReceiver();
        }
        startAOAConnectThread();
    }

    public void stopUsbDeviceScanning() {
        com.ucar.connect.aoa.AOAAccessoryReceiver aOAAccessoryReceiver = this.mAOAAccessoryReceiver;
        if (aOAAccessoryReceiver != null) {
            aOAAccessoryReceiver.unregisterReceiver();
        }
        stopAOAConnectThread();
    }

    public void startAOAConnectThread() {
        com.easy.logger.EasyLog.d(TAG, "startAOAConnectThread, mAOAConnectThread:" + this.mAOAConnectThread);
        try {
            com.ucar.connect.aoa.AOAConnectManager.AOAConnectThread aOAConnectThread = this.mAOAConnectThread;
            if (aOAConnectThread == null || !aOAConnectThread.isAlive()) {
                com.ucar.connect.aoa.AOAConnectManager.AOAConnectThread aOAConnectThread2 = new com.ucar.connect.aoa.AOAConnectManager.AOAConnectThread();
                this.mAOAConnectThread = aOAConnectThread2;
                aOAConnectThread2.start();
            } else {
                com.easy.logger.EasyLog.d(TAG, "mAOAConnectThread is alive, not need recreate. ");
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Start AOAConnectThread Fail", e);
        }
    }

    public void stopAOAConnectThread() {
        com.easy.logger.EasyLog.d(TAG, "stopAOAConnectThread");
        try {
            com.ucar.connect.aoa.AOAConnectManager.AOAConnectThread aOAConnectThread = this.mAOAConnectThread;
            if (aOAConnectThread != null) {
                aOAConnectThread.cancel();
                this.mAOAConnectThread = null;
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Stop AOAConnectThread Fail", e);
        }
    }

    public void startAOAReadThread() {
        try {
            preClearAllStartedSocket();
            com.ucar.connect.aoa.AOAConnectManager.AOAReadThread aOAReadThread = new com.ucar.connect.aoa.AOAConnectManager.AOAReadThread();
            this.mAOAReadThread = aOAReadThread;
            aOAReadThread.start();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Start AOAReadThread Fail", e);
        }
    }

    public void stopAOAReadThread() {
        try {
            com.ucar.connect.aoa.AOAConnectManager.AOAReadThread aOAReadThread = this.mAOAReadThread;
            if (aOAReadThread != null) {
                aOAReadThread.cancel();
                this.mAOAReadThread = null;
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Stop AOAReadThread Fail", e);
        }
    }

    public void registerServerSocket(int port, boolean isUseUCarMessage) {
        int channelMsgType = isUseUCarMessage ? 1 : 2;
        notifyPeerCreateProxySocket(port, -1, 1, channelMsgType);
    }

    public void startAllDefaultRawServerSocketReadThread() {
        notifyPeerCreateProxySocket(com.ucar.protocol.channel.ChannelType.RTP.getPort(), -1, 1, 2);
    }

    public synchronized void stopSocketReadThread() {
        try {
            this.mIsNetworkReady = false;
            for (int i = 0; i < this.mSocketsMap.size(); i++) {
                com.ucar.connect.aoa.SocketReadThread readThread = this.mSocketsMap.valueAt(i);
                if (readThread != null) {
                    readThread.cancel();
                }
            }
            this.mSocketsMap.clear();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Stop SocketRead Thread Fail", e);
        }
    }

    public void scheduleDeviceReattachTimer() {
        initReattachTimer();
        if (this.mReattachTimer != null) {
            com.easy.logger.EasyLog.d(TAG, "schedule cancel connect timer");
            this.mReattachTimer.schedule(this.mReattachTimerTask, CONNECT_TIME_OUT_MS);
        }
    }

    public void cancelDeviceReattachTimer() {
        if (this.mReattachTimer != null) {
            com.easy.logger.EasyLog.d(TAG, "cancel connect timer");
            this.mReattachTimer.cancel();
            this.mReattachTimerTask = null;
            this.mReattachTimer = null;
        }
    }

    public void notifyPeerCreateProxySocket(int port, int channelId, int socketType, int channelMsgType) {
        com.easy.logger.EasyLog.d(TAG, "send create socket msg, port " + port + " channelId " + channelId + " socketType " + socketType + " channelMsgType " + channelMsgType);
        byte[] head = new byte[8];
        byte[] rawMsg = new byte[10];
        java.lang.System.arraycopy(com.ucar.util.ByteConvert.intToBytes(1), 0, head, 0, 4);
        java.lang.System.arraycopy(com.ucar.util.ByteConvert.intToBytes(10), 0, head, 4, 4);
        java.lang.System.arraycopy(com.ucar.util.ByteConvert.intToBytes(port), 0, rawMsg, 0, 4);
        java.lang.System.arraycopy(com.ucar.util.ByteConvert.intToBytes(channelId), 0, rawMsg, 4, 4);
        java.lang.System.arraycopy(com.ucar.util.ByteConvert.ubyteToBytes(socketType), 0, rawMsg, 8, 1);
        java.lang.System.arraycopy(com.ucar.util.ByteConvert.ubyteToBytes(channelMsgType), 0, rawMsg, 9, 1);
        if (com.ucar.connect.aoa.AOAHostSetup.getInstance().bulkTransferOut(head, 8, rawMsg, 10) < 0) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferOut create socket msg failed");
        }
    }

    private void preClearAllStartedSocket() {
        stopSocketReadThread();
        synchronized (this) {
            this.mSocketsMap.put(com.ucar.protocol.channel.ChannelType.RTSP.getPort(), null);
            this.mSocketsMap.put(com.ucar.protocol.channel.ChannelType.UIBC.getPort(), null);
        }
    }

    private void initReattachTimer() {
        this.mReattachTimerTask = new java.util.TimerTask() { // from class: com.ucar.connect.aoa.AOAConnectManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.easy.logger.EasyLog.d(com.ucar.connect.aoa.AOAConnectManager.TAG, "connect time out, no device attached");
                com.ucar.connect.aoa.AOAConnectManager.this.notifyDisconnected();
            }
        };
        this.mReattachTimer = new java.util.Timer();
    }

    private void startServerSocketThread(int port, java.lang.String name, int channelMsgType) {
        try {
            com.ucar.connect.aoa.SocketReadThread readThread = new com.ucar.connect.aoa.LocalServerSocketReadThread(port, name, channelMsgType);
            readThread.start();
            readThread.waitReadThreadRunning();
            this.mSocketsMap.append(port, readThread);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Start ServerSocketRead Thread Fail", e);
        }
    }

    private void startClientSocketThread(int port, java.lang.String name, int channelId, int channelMsgType) {
        try {
            com.ucar.connect.aoa.SocketReadThread readThread = new com.ucar.connect.aoa.LocalClientSocketReadThread(port, name, channelId, channelMsgType);
            readThread.start();
            readThread.waitReadThreadRunning();
            this.mSocketsMap.append(port, readThread);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Start ClientSocketRead Thread Fail", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized com.ucar.connect.aoa.SocketReadThread getReadThreadByChannelId(int channelId) {
        for (int i = 0; i < this.mSocketsMap.size(); i++) {
            com.ucar.connect.aoa.SocketReadThread readThread = this.mSocketsMap.valueAt(i);
            if (readThread != null && readThread.getChannelId() == channelId) {
                return readThread;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleCreateSocket(byte[] buffer, int len) {
        if (len == 10) {
            int socketPort = com.ucar.util.ByteConvert.bytesToInt(buffer, 0);
            int channelId = com.ucar.util.ByteConvert.bytesToInt(buffer, 4);
            int socketType = com.ucar.util.ByteConvert.bytesToUbyte(buffer, 8);
            int channelMsgType = com.ucar.util.ByteConvert.bytesToUbyte(buffer, 9);
            com.easy.logger.EasyLog.d(TAG, "received create socket msg, port " + socketPort + " channelId" + channelId + " socketType" + socketType + " channelMsgType" + channelMsgType);
            if (socketType == 1) {
                if (channelId != -1) {
                    com.easy.logger.EasyLog.w(TAG, "Expect received sever socket channel id is -1, but received " + channelId);
                }
                if (this.mSocketsMap.get(socketPort) == null) {
                    startServerSocketThread(socketPort, getDefaultSocketName(socketPort), channelMsgType);
                }
                checkNetworkReady();
            } else if (socketType == 2) {
                startClientSocketThread(socketPort, getDefaultSocketName(socketPort), channelId, channelMsgType);
            }
        }
    }

    private void checkNetworkReady() {
        if (!this.mIsNetworkReady) {
            for (int i = 0; i < this.mSocketsMap.size(); i++) {
                com.ucar.connect.aoa.SocketReadThread readThread = this.mSocketsMap.valueAt(i);
                if (readThread == null) {
                    com.easy.logger.EasyLog.d(TAG, "null read thread port at " + this.mSocketsMap.keyAt(i));
                    return;
                }
            }
            com.easy.logger.EasyLog.d(TAG, "all needed default socket ready ");
            startAllDefaultRawServerSocketReadThread();
            getInstance().notifyNetworkReady();
            this.mIsNetworkReady = true;
        }
    }

    private java.lang.String getDefaultSocketName(int port) {
        return com.ucar.protocol.channel.ChannelType.fromPort(port).name();
    }

    private static class AOAConnectThread extends java.lang.Thread {
        private boolean mIsRunning = true;

        public AOAConnectThread() {
            com.easy.logger.EasyLog.d(com.ucar.connect.aoa.AOAConnectManager.TAG, "AOAConnectThread Created");
            setName(com.ucar.connect.aoa.AOAConnectManager.AOA_CONNECT_THREAD_NAME);
        }

        public void cancel() {
            this.mIsRunning = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            com.easy.logger.EasyLog.d(com.ucar.connect.aoa.AOAConnectManager.TAG, "Begin to connect UCar by AOA");
            com.ucar.connect.aoa.AOAHostSetup.getInstance().initParams();
            while (this.mIsRunning) {
                try {
                    if (com.ucar.connect.aoa.AOAHostSetup.getInstance().scanUsbDevices()) {
                        com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "UCar connect exit");
                        return;
                    }
                    sleep(500L);
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "Exception when connect UCar by AOA", e);
                    return;
                }
            }
            com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "UCar Connect Cancelled");
        }
    }

    private class AOAReadThread extends java.lang.Thread {
        private boolean mIsRunning = true;
        private byte[] mMsg = new byte[8];
        private final byte[] mMsgHead = new byte[8];

        public AOAReadThread() {
            com.easy.logger.EasyLog.d(com.ucar.connect.aoa.AOAConnectManager.TAG, "AOAReadThread Created");
            setName(com.ucar.connect.aoa.AOAConnectManager.AOA_READ_THREAD_NAME);
        }

        public void cancel() {
            this.mIsRunning = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            com.easy.logger.EasyLog.d(com.ucar.connect.aoa.AOAConnectManager.TAG, "Begin to read data by AOA");
            while (this.mIsRunning) {
                try {
                    int ret = com.ucar.connect.aoa.AOAHostSetup.getInstance().bulkTransferIn(this.mMsgHead, 8);
                    if (ret < 0) {
                        com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "head bulkTransferIn fail");
                        return;
                    }
                    if (ret != 0) {
                        int channelId = com.ucar.util.ByteConvert.bytesToInt(this.mMsgHead, 0);
                        int lenMsg = com.ucar.util.ByteConvert.bytesToInt(this.mMsgHead, 4);
                        if (channelId >= 1 && channelId <= 240 && lenMsg >= 0 && lenMsg <= com.ucar.connect.aoa.AOAConnectManager.AOA_MAX_BYTES) {
                            int minReadBytes = java.lang.Math.max(lenMsg, 8);
                            if (this.mMsg.length < minReadBytes) {
                                this.mMsg = new byte[minReadBytes];
                            }
                            if (com.ucar.connect.aoa.AOAHostSetup.getInstance().bulkTransferIn(this.mMsg, minReadBytes) < 0) {
                                com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "body bulkTransferIn fail");
                                return;
                            } else if (channelId == 1) {
                                com.ucar.connect.aoa.AOAConnectManager.this.handleCreateSocket(this.mMsg, lenMsg);
                            } else {
                                com.ucar.connect.aoa.SocketReadThread readThread = com.ucar.connect.aoa.AOAConnectManager.this.getReadThreadByChannelId(channelId);
                                if (readThread == null) {
                                    com.easy.logger.EasyLog.w(com.ucar.connect.aoa.AOAConnectManager.TAG, "AOAReadThread channelId " + channelId + " not found read thread");
                                } else {
                                    readThread.writeData(this.mMsg, 0, lenMsg);
                                }
                            }
                        }
                        com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "channelId or lenMsg is error");
                        return;
                    }
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(com.ucar.connect.aoa.AOAConnectManager.TAG, "Exception when read data by AOA", e);
                    return;
                }
            }
        }
    }
}
