package com.ucar.protocol.channel.socket;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$38s0SXMgcYF1dQBlFEwoiVMvroI.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$HIjGQzK_7x4utJkqs09IfuAgYA.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$J6VNFZ_DhzctPeXTfcLyB3UNVMI.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$KYLorSlStTl2Gy885f9NCHwoO3s.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$RHmpOD2396MJlnR44crbAn9UGLI.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$_2L5vfFu9EUk2tMbyN3PpPspLY.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$ffUacjlToAU2DDBqP3_G0D5DZyM.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$oAT5QWIoCDIxfP6X3zVZXxqnTSo.class, com.ucar.protocol.channel.socket.$$Lambda$SocketChannel$tEd25MUAt6qe9pnjiZmssMH04rw.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SocketChannel extends com.ucar.protocol.channel.socket.NetChannel {
    private static final int LENGTH_OF_IPV4 = 4;
    public static final int QOS_CS6 = 192;
    private static final long RETRY_CONNECT_TIME_INTERVAL = 100;
    private static final int SOCKET_CONNECT_TIMEOUT = 100;
    public static final java.lang.String SO_LINGER = "Linger";
    public static final java.lang.String SO_LINGER_MODE = "SoLingerMode";
    public static final java.lang.String SO_REUSE_ADDRESS = "ReuseAddress";
    public static final java.lang.String SO_TCP_NO_DELAY = "TcpNoDelay";
    public static final java.lang.String SO_TRAFFIC_CLASS = "TrafficClass";
    private static final java.lang.String SPLIT_REG_OF_IPV4 = "\\.";
    private static final java.lang.String TAG = "SocketChannel";
    private java.net.Socket mChannelSocket;
    private volatile boolean mIsClosed;
    private volatile boolean mIsConnected;
    private final java.lang.Object mLockObject;
    private com.ucar.protocol.channel.UCarChannel.MessageHandler mMessageHandler;
    private java.util.concurrent.ExecutorService mReadExecutor;
    private com.ucar.protocol.channel.socket.SocketChannelReadTask mReadTask;
    private com.ucar.protocol.security.SecurityManager mSecurityManager;
    private java.net.ServerSocket mServerSocket;
    private int mTryConnectTimes;
    private boolean mUseMessagePool;
    private java.util.concurrent.ExecutorService mWriteExecutor;

    public SocketChannel(com.ucar.protocol.channel.ChannelType channelType) {
        this(channelType, false);
    }

    public SocketChannel(com.ucar.protocol.channel.ChannelType channelType, boolean isServerChannel) {
        this(channelType, isServerChannel, true);
    }

    public SocketChannel(com.ucar.protocol.channel.ChannelType channelType, boolean isServerChannel, boolean isEncrypted) {
        super(channelType, isServerChannel);
        this.mIsConnected = false;
        this.mTryConnectTimes = 100;
        this.mIsClosed = false;
        this.mUseMessagePool = false;
        this.mLockObject = new java.lang.Object();
        if (isEncrypted) {
            this.mSecurityManager = new com.ucar.protocol.security.SecurityManager();
        }
    }

    public void setMessageHandler(com.ucar.protocol.channel.UCarChannel.MessageHandler messageHandler) {
        if (isConnected()) {
            com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "Set message handler after channel connected may loss message!");
        }
        this.mMessageHandler = messageHandler;
    }

    public void setTryConnectTimes(int tryConnectTimes) {
        this.mTryConnectTimes = tryConnectTimes;
    }

    public java.net.Socket getChannelSocket() {
        return this.mChannelSocket;
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public final boolean isConnected() {
        java.net.Socket socket;
        return this.mIsConnected && (socket = this.mChannelSocket) != null && socket.isConnected();
    }

    private void setConnected(boolean connected) {
        this.mIsConnected = connected;
    }

    public boolean useMessagePool() {
        return this.mUseMessagePool;
    }

    public void useMessagePool(boolean useMessagePool) {
        this.mUseMessagePool = useMessagePool;
    }

    @Override // com.ucar.protocol.channel.socket.NetChannel, com.ucar.protocol.channel.UCarChannel
    public int getServerPort() {
        java.net.ServerSocket serverSocket;
        if (this.mServerPort != 0) {
            return this.mServerPort;
        }
        if (type() == com.ucar.protocol.channel.ChannelType.CUSTOM) {
            if (isServerChannel() && (serverSocket = this.mServerSocket) != null && !serverSocket.isClosed()) {
                this.mServerPort = this.mServerSocket.getLocalPort();
            } else {
                java.net.Socket socket = this.mChannelSocket;
                if (socket != null && socket.isConnected()) {
                    java.net.InetSocketAddress address = (java.net.InetSocketAddress) this.mChannelSocket.getRemoteSocketAddress();
                    if (address != null) {
                        this.mServerPort = address.getPort();
                    } else {
                        com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "InetSocketAddress is invalid");
                        return -1;
                    }
                }
            }
        } else {
            this.mServerPort = type().getPort();
        }
        return this.mServerPort;
    }

    @Override // com.ucar.protocol.channel.socket.NetChannel
    public void onServerBound() {
    }

    @Override // com.ucar.protocol.channel.socket.NetChannel
    public void onServerUnbound() {
    }

    public java.util.concurrent.Future<java.lang.Boolean> start(int port, java.lang.String address, java.util.Map<java.lang.String, java.lang.Integer> options) throws java.io.IOException {
        if (type() == com.ucar.protocol.channel.ChannelType.CUSTOM) {
            setServerPort(port);
        }
        setServerAddress(address);
        if (isServerChannel()) {
            com.ucar.protocol.ProtocolConfig.getLogger().i(TAG, name() + " server channel starting: " + addressAndPort());
            return startServerChannel(getServerPort(), getServerAddress(), options);
        }
        com.ucar.protocol.ProtocolConfig.getLogger().i(TAG, name() + " client channel starting: " + addressAndPort());
        return startClientChannel(getServerPort(), getServerAddress(), options);
    }

    public java.util.concurrent.Future<java.lang.Boolean> start(int port, java.lang.String address) throws java.io.IOException {
        if (type() == com.ucar.protocol.channel.ChannelType.CUSTOM) {
            setServerPort(port);
        }
        setServerAddress(address);
        return start();
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public java.util.concurrent.Future<java.lang.Boolean> start() throws java.io.IOException {
        if (isServerChannel()) {
            com.ucar.protocol.ProtocolConfig.getLogger().i(TAG, name() + " server channel starting: " + addressAndPort());
            return startServerChannel(getServerPort(), getServerAddress(), null);
        }
        com.ucar.protocol.ProtocolConfig.getLogger().i(TAG, name() + " client channel starting: " + addressAndPort());
        return startClientChannel(getServerPort(), getServerAddress(), null);
    }

    public boolean isEncrypted() {
        return getSecurityManager() != null;
    }

    protected com.ucar.protocol.security.SecurityManager getSecurityManager() {
        return this.mSecurityManager;
    }

    private java.util.concurrent.Future<java.lang.Boolean> startServerChannel(final int port, final java.lang.String address, final java.util.Map<java.lang.String, java.lang.Integer> extraOptions) {
        synchronized (this.mLockObject) {
            closeQuietly();
            this.mIsClosed = false;
        }
        java.util.concurrent.FutureTask<java.lang.Boolean> future = new java.util.concurrent.FutureTask<>(new java.util.concurrent.Callable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$J6VNFZ_DhzctPeXTfcLyB3UNVMI
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.f$0.lambda$startServerChannel$0$SocketChannel(address, port, extraOptions);
            }
        });
        java.lang.Thread serverAcceptThread = new java.lang.Thread(future, getThreadName("A"));
        serverAcceptThread.setDaemon(true);
        serverAcceptThread.start();
        return future;
    }

    public /* synthetic */ java.lang.Boolean lambda$startServerChannel$0$SocketChannel(java.lang.String address, int port, java.util.Map extraOptions) throws java.lang.Exception {
        com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        try {
            java.net.ServerSocket serverSocket = new java.net.ServerSocket();
            this.mServerSocket = serverSocket;
            serverSocket.setReuseAddress(true);
            this.mServerSocket.bind(makeInetSocketAddress(address, port));
            onServerBound();
            logger.i(TAG, name() + " server channel bind at " + addressAndPort());
            try {
                java.net.Socket socketAccept = this.mServerSocket.accept();
                this.mChannelSocket = socketAccept;
                socketAccept.setKeepAlive(true);
                setSocketExtraOptions(extraOptions);
                logger.i(TAG, name() + " accept an client channel: " + this.mChannelSocket.getRemoteSocketAddress());
                synchronized (this.mLockObject) {
                    if (!this.mIsClosed) {
                        startReadWriteThread();
                        setConnected(true);
                        startReadData();
                        logger.i(TAG, name() + " server channel connect success!");
                        onConnect();
                        acceptMore();
                        return true;
                    }
                    return false;
                }
            } catch (java.io.IOException e) {
                onServerUnbound();
                throw new com.ucar.protocol.channel.ChannelException(name() + " server channel accept error.", e);
            }
        } catch (java.lang.Exception e2) {
            java.lang.String errorMsg = name() + " server channel start fail: " + e2.getMessage();
            logger.e(TAG, errorMsg, e2);
            close();
            throw new com.ucar.protocol.channel.ChannelException(errorMsg, e2);
        }
    }

    private void acceptMore() {
        com.ucar.protocol.ProtocolConfig.getLogger().i(TAG, "Wait more client connection.");
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$HIjGQzK_7x4utJkqs09If-uAgYA
            @Override // java.lang.Runnable
            public final void run() throws java.io.IOException {
                this.f$0.lambda$acceptMore$1$SocketChannel();
            }
        });
        thread.setDaemon(true);
        thread.setName(getThreadName("M"));
        thread.start();
    }

    public /* synthetic */ void lambda$acceptMore$1$SocketChannel() throws java.io.IOException {
        com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        while (!this.mServerSocket.isClosed()) {
            try {
                java.net.Socket clientSocket = this.mServerSocket.accept();
                if (isConnected()) {
                    logger.e(TAG, "ATTENTION: Found unknown connection from:" + clientSocket.getRemoteSocketAddress());
                    clientSocket.close();
                } else {
                    try {
                        logger.i(TAG, name() + " channel accept another client: " + this.mChannelSocket.getRemoteSocketAddress());
                        closeQuietly(this.mChannelSocket);
                        this.mChannelSocket = clientSocket;
                        clientSocket.setKeepAlive(true);
                        this.mChannelSocket.setTcpNoDelay(true);
                        synchronized (this.mLockObject) {
                            if (!this.mIsClosed) {
                                setConnected(true);
                                startReadData();
                                logger.i(TAG, name() + " server channel reconnect success!");
                                onConnect();
                            }
                        }
                    } catch (java.io.IOException e) {
                        logger.e(TAG, "connect more connect error: " + e.getMessage(), e);
                        closeQuietly(this.mChannelSocket);
                        setConnected(false);
                    }
                }
            } catch (java.lang.Exception e2) {
                logger.e(TAG, "accept more connection error: " + e2.getMessage(), e2);
                return;
            }
        }
    }

    private void startReadWriteThread() {
        this.mReadExecutor = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$38s0SXMgcYF1dQBlFEwoiVMvroI
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return this.f$0.lambda$startReadWriteThread$2$SocketChannel(runnable);
            }
        });
        this.mWriteExecutor = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$tEd25MUAt6qe9pnjiZmssMH04rw
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return this.f$0.lambda$startReadWriteThread$3$SocketChannel(runnable);
            }
        });
    }

    public /* synthetic */ java.lang.Thread lambda$startReadWriteThread$2$SocketChannel(java.lang.Runnable r) {
        java.lang.Thread thread = new java.lang.Thread(r, getThreadName("R"));
        thread.setDaemon(true);
        return thread;
    }

    public /* synthetic */ java.lang.Thread lambda$startReadWriteThread$3$SocketChannel(java.lang.Runnable r) {
        java.lang.Thread thread = new java.lang.Thread(r, getThreadName("W"));
        thread.setDaemon(true);
        return thread;
    }

    private void startReadData() throws java.io.IOException {
        closeQuietly(this.mReadTask);
        this.mReadTask = new com.ucar.protocol.channel.socket.SocketChannelReadTask(this);
        this.mReadExecutor.submit(new java.lang.Runnable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$KYLorSlStTl2Gy885f9NCHwoO3s
            @Override // java.lang.Runnable
            public final void run() throws java.io.IOException {
                this.f$0.lambda$startReadData$4$SocketChannel();
            }
        });
    }

    public /* synthetic */ void lambda$startReadData$4$SocketChannel() throws java.io.IOException {
        this.mReadTask.run();
        setConnected(false);
    }

    private java.util.concurrent.Future<java.lang.Boolean> startClientChannel(final int port, final java.lang.String address, final java.util.Map<java.lang.String, java.lang.Integer> extraOptions) {
        synchronized (this.mLockObject) {
            closeQuietly();
            this.mIsClosed = false;
        }
        java.util.concurrent.FutureTask<java.lang.Boolean> futureTask = new java.util.concurrent.FutureTask<>(new java.util.concurrent.Callable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$_-2L5vfFu9EUk2tMbyN3PpPspLY
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.f$0.lambda$startClientChannel$5$SocketChannel(extraOptions, address, port);
            }
        });
        java.lang.Thread connectThread = new java.lang.Thread(futureTask, getThreadName("C"));
        connectThread.setDaemon(true);
        connectThread.start();
        return futureTask;
    }

    public /* synthetic */ java.lang.Boolean lambda$startClientChannel$5$SocketChannel(java.util.Map extraOptions, java.lang.String address, int port) throws java.lang.Exception {
        com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        for (int i = 1; i <= this.mTryConnectTimes; i++) {
            try {
                java.net.Socket socket = new java.net.Socket();
                this.mChannelSocket = socket;
                socket.setKeepAlive(true);
                setSocketExtraOptions(extraOptions);
                this.mChannelSocket.connect(makeInetSocketAddress(address, port), 100);
                synchronized (this.mLockObject) {
                    if (!this.mIsClosed) {
                        startReadWriteThread();
                        setConnected(true);
                        startReadData();
                        logger.i(TAG, name() + " client channel connect success!");
                        onConnect();
                        return true;
                    }
                    return false;
                }
            } catch (java.io.IOException e) {
                java.lang.String msg = name() + " channel connect error " + addressAndPort() + ": " + e.getMessage() + ", try times: " + i;
                synchronized (this.mLockObject) {
                    if (this.mIsClosed) {
                        logger.e(TAG, msg + ", socket closed", e);
                        return false;
                    }
                    closeQuietly(this.mChannelSocket);
                    if (i < this.mTryConnectTimes) {
                        if (i % 10 == 0) {
                            logger.w(TAG, msg + ", will try again.");
                        }
                        java.lang.Thread.sleep(RETRY_CONNECT_TIME_INTERVAL);
                    } else {
                        logger.e(TAG, msg, e);
                        onConnectError(e);
                    }
                }
            }
        }
        throw new com.ucar.protocol.channel.ChannelException(name() + " channel connect fail after " + this.mTryConnectTimes + " times");
    }

    private java.lang.String addressAndPort() {
        return getServerAddress() + ":" + getServerPort();
    }

    private void setSocketExtraOptions(java.util.Map<java.lang.String, java.lang.Integer> extraOptions) throws java.io.IOException {
        if (this.mChannelSocket != null && extraOptions != null) {
            com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
            logger.i(TAG, " set Socket Extra Options!");
            if (extraOptions.containsKey(SO_TCP_NO_DELAY)) {
                this.mChannelSocket.setTcpNoDelay(extraOptions.get(SO_TCP_NO_DELAY).intValue() != 0);
            }
            if (extraOptions.containsKey(SO_REUSE_ADDRESS)) {
                this.mChannelSocket.setReuseAddress(extraOptions.get(SO_REUSE_ADDRESS).intValue() != 0);
            }
            if (extraOptions.containsKey(SO_LINGER_MODE) && extraOptions.containsKey(SO_LINGER)) {
                this.mChannelSocket.setSoLinger(extraOptions.get(SO_LINGER_MODE).intValue() != 0, extraOptions.get(SO_LINGER).intValue());
            }
            if (extraOptions.containsKey(SO_TRAFFIC_CLASS)) {
                this.mChannelSocket.setTrafficClass(extraOptions.get(SO_TRAFFIC_CLASS).intValue());
            }
        }
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public void onMessage(final com.ucar.protocol.UCarMessage request) {
        final com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        boolean handleSuccess = true;
        com.ucar.protocol.channel.UCarChannel.MessageHandler messageHandler = this.mMessageHandler;
        if (messageHandler != null) {
            try {
                messageHandler.onMessage(request);
            } catch (java.lang.Exception e) {
                handleSuccess = false;
                logger.e(TAG, name() + ": handle message " + request.getSeqId() + " error.", e);
            }
        }
        if (com.ucar.protocol.UCarMessage.isSendSyncMessage(request) && handleSuccess) {
            com.ucar.protocol.UCarMessage ackMessage = com.ucar.protocol.UCarMessage.obtainAckMessage(request.getSeqId());
            send(ackMessage, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$oAT5QWIoCDIxfP6X3zVZXxqnTSo
                @Override // com.ucar.protocol.channel.FutureCallback
                public final void failed(java.lang.Exception exc) {
                    logger.e(com.ucar.protocol.channel.socket.SocketChannel.TAG, "send ack fail:" + request.dumpMessage(), exc);
                }
            });
        }
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public void onConnect() {
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public void onConnectError(java.lang.Throwable e) {
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public void onDisconnect(boolean client) {
    }

    private java.util.concurrent.Future<java.lang.Boolean> sendWithAck(com.ucar.protocol.UCarMessage message, long timeout, final com.ucar.protocol.channel.SendFutureCallback callback) {
        return request(message.updateMessageType(com.ucar.protocol.MessageType.SEND_SYNC), timeout, new com.ucar.protocol.channel.FutureCallback<java.lang.Boolean>() { // from class: com.ucar.protocol.channel.socket.SocketChannel.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.FutureCallback
            public java.lang.Boolean convertMessage(com.ucar.protocol.UCarMessage message2) {
                return java.lang.Boolean.valueOf(message2 != null);
            }

            @Override // com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean message2) {
                com.ucar.protocol.channel.SendFutureCallback sendFutureCallback = callback;
                if (sendFutureCallback != null) {
                    sendFutureCallback.completed(java.lang.Boolean.valueOf(message2 != null));
                }
            }

            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.ucar.protocol.channel.SendFutureCallback sendFutureCallback = callback;
                if (sendFutureCallback != null) {
                    sendFutureCallback.failed(cause);
                }
            }
        });
    }

    public final java.util.concurrent.Future<com.ucar.protocol.UCarMessage> request(com.ucar.protocol.UCarMessage request) {
        return request(request, com.ucar.protocol.channel.socket.DefaultFutureCallback.get());
    }

    public final <T> java.util.concurrent.Future<T> request(com.ucar.protocol.UCarMessage request, com.ucar.protocol.channel.FutureCallback<T> callback) {
        return request(request, 3000L, callback);
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public final <T> java.util.concurrent.Future<T> request(final com.ucar.protocol.UCarMessage request, long timeout, com.ucar.protocol.channel.FutureCallback<T> callback) {
        if (timeout <= 0) {
            timeout = Long.MAX_VALUE;
        }
        if (request == null) {
            com.ucar.protocol.channel.socket.RequestFuture<T> errorFuture = new com.ucar.protocol.channel.socket.RequestFuture<>(callback, 0);
            errorFuture.fail(new com.ucar.protocol.ProtocolException("Can not send a null message"));
            return errorFuture;
        }
        final long reqTimeout = timeout;
        final com.ucar.protocol.channel.socket.RequestFuture<T> requestFuture = new com.ucar.protocol.channel.socket.RequestFuture<>(callback, reqTimeout, request.getSeqId());
        com.ucar.protocol.ProtocolConfig.getRequestExecutor().submit(new java.lang.Runnable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$RHmpOD2396MJlnR44crbAn9UGLI
            @Override // java.lang.Runnable
            public final void run() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
                this.f$0.lambda$request$7$SocketChannel(request, requestFuture, reqTimeout);
            }
        });
        return requestFuture;
    }

    public /* synthetic */ void lambda$request$7$SocketChannel(com.ucar.protocol.UCarMessage request, com.ucar.protocol.channel.socket.RequestFuture requestFuture, long reqTimeout) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        int reqId = request.getSeqId();
        try {
            com.ucar.protocol.channel.socket.FutureRequestManager.getInstance().addRequest(requestFuture);
            java.util.concurrent.Future<java.lang.Boolean> send = send(request, null);
            java.lang.Boolean sendSuccess = send.get(reqTimeout, java.util.concurrent.TimeUnit.MILLISECONDS);
            if (!sendSuccess.booleanValue()) {
                com.ucar.protocol.channel.socket.FutureRequestManager.getInstance().removeRequest(reqId);
                requestFuture.fail(new com.ucar.protocol.channel.ChannelException("Send request fail: " + reqId));
            }
        } catch (java.lang.Exception e) {
            com.ucar.protocol.channel.socket.FutureRequestManager.getInstance().removeRequest(reqId);
            requestFuture.fail(e);
        }
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public java.util.concurrent.Future<java.lang.Boolean> send(com.ucar.protocol.UCarMessage message, com.ucar.protocol.channel.SendFutureCallback callback) {
        return send(message, callback, false, -1L);
    }

    public java.util.concurrent.Future<java.lang.Boolean> send(final com.ucar.protocol.UCarMessage message, final com.ucar.protocol.channel.SendFutureCallback callback, boolean needAck, long timeout) {
        if (needAck) {
            return sendWithAck(message, timeout, callback);
        }
        java.util.concurrent.CompletableFuture<java.lang.Boolean> future = java.util.concurrent.CompletableFuture.completedFuture(false);
        if (message == null) {
            future.completeExceptionally(new com.ucar.protocol.ProtocolException("Can not send a null message"));
            return future;
        }
        synchronized (this.mLockObject) {
            java.util.concurrent.ExecutorService executorService = this.mWriteExecutor;
            if (executorService != null && !executorService.isShutdown()) {
                return this.mWriteExecutor.submit(new java.util.concurrent.Callable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannel$ffUacjlToAU2DDBqP3_G0D5DZyM
                    @Override // java.util.concurrent.Callable
                    public final java.lang.Object call() {
                        return this.f$0.lambda$send$8$SocketChannel(message, callback);
                    }
                });
            }
            java.lang.String errorMsg = name() + " channel not ready";
            com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, errorMsg);
            if (callback != null) {
                callback.failed(new com.ucar.protocol.channel.ChannelException(errorMsg));
            }
            future.complete(false);
            return future;
        }
    }

    public /* synthetic */ java.lang.Boolean lambda$send$8$SocketChannel(com.ucar.protocol.UCarMessage message, com.ucar.protocol.channel.SendFutureCallback callback) throws java.lang.Exception {
        try {
            try {
                java.io.OutputStream outputStream = this.mChannelSocket.getOutputStream();
                if (isEncrypted()) {
                    com.ucar.protocol.UCarMessage tmpMsg = com.ucar.protocol.UCarMessage.obtain();
                    com.ucar.protocol.MessageHeader header = tmpMsg.getHeader().assign(message.getHeader());
                    java.nio.ByteBuffer encryptBuffer = this.mSecurityManager.encrypt(message.getBodyBuffer());
                    int messageLen = encryptBuffer.remaining() + 20;
                    header.updateLength(messageLen);
                    byte[] bytes = header.toTmpBytes();
                    tmpMsg.release();
                    outputStream.write(bytes);
                    outputStream.write(encryptBuffer.array(), 0, encryptBuffer.remaining());
                } else {
                    outputStream.write(message.getHeader().toTmpBytes());
                    outputStream.write(message.getTempBody(), message.getBodyBuffer().arrayOffset(), message.getBodyLength());
                }
                outputStream.flush();
                if (callback != null) {
                    callback.completed((java.lang.Boolean) true);
                }
                return true;
            } catch (java.lang.Exception e) {
                com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "Send message error: \n" + message.dumpMessage(), e);
                if (callback != null) {
                    callback.failed(e);
                }
                message.release();
                return false;
            }
        } finally {
            message.release();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws java.io.IOException {
        closeInternal();
        com.ucar.protocol.ProtocolConfig.getLogger().i(TAG, name() + (isServerChannel() ? " server" : " client") + " disconnect.");
        onDisconnect(isServerChannel());
    }

    private void closeInternal() throws java.io.IOException {
        synchronized (this.mLockObject) {
            this.mIsClosed = true;
            java.util.concurrent.ExecutorService executorService = this.mReadExecutor;
            if (executorService != null) {
                executorService.shutdown();
                this.mReadExecutor = null;
            }
            java.util.concurrent.ExecutorService executorService2 = this.mWriteExecutor;
            if (executorService2 != null) {
                executorService2.shutdown();
                this.mWriteExecutor = null;
            }
        }
        closeQuietly(this.mReadTask);
        closeQuietly(this.mChannelSocket);
        closeQuietly(this.mServerSocket);
        setConnected(false);
    }

    private void closeQuietly(java.io.Closeable closeable) throws java.io.IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (java.lang.Exception e) {
            com.ucar.protocol.ProtocolConfig.getLogger().d(TAG, "close quietly:" + e.getMessage());
        }
    }

    @Override // com.ucar.protocol.channel.socket.NetChannel, com.ucar.protocol.channel.UCarChannel
    public void closeQuietly() {
        try {
            closeInternal();
        } catch (java.io.IOException e) {
            com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "Close error: " + e.getMessage(), e);
        }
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
