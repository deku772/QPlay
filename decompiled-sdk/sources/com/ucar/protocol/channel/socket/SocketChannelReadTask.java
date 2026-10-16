package com.ucar.protocol.channel.socket;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.channel.socket.$$Lambda$SocketChannelReadTask$Y8KZHMOvhi1ICGt7v08OXA4q8E.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class SocketChannelReadTask implements java.lang.Runnable, java.io.Closeable {
    private static final java.lang.String TAG = "SocketChannelReadTask";
    private final com.ucar.protocol.security.SecurityManager mSecurityManager;
    private final com.ucar.protocol.channel.socket.SocketChannel mSocketChannel;
    private volatile boolean mWorking = true;
    private java.io.InputStream mInputStream = null;

    public SocketChannelReadTask(com.ucar.protocol.channel.socket.SocketChannel socketChannel) {
        if (socketChannel == null) {
            throw new java.lang.NullPointerException("SocketChannel is null");
        }
        this.mSocketChannel = socketChannel;
        this.mSecurityManager = socketChannel.getSecurityManager();
    }

    @Override // java.lang.Runnable
    public void run() throws java.io.IOException {
        final com.ucar.protocol.UCarMessage message;
        final com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        java.io.InputStream socketInputStream = getSocketInputStream();
        this.mInputStream = socketInputStream;
        if (socketInputStream == null) {
            return;
        }
        java.nio.channels.ReadableByteChannel channel = java.nio.channels.Channels.newChannel(socketInputStream);
        java.nio.ByteBuffer headerBuff = java.nio.ByteBuffer.allocate(20);
        com.ucar.protocol.MessageHeader header = com.ucar.protocol.MessageHeader.newEmptyHeader();
        java.nio.ByteBuffer tmpBodyBuff = java.nio.ByteBuffer.allocate(com.ucar.protocol.ProtocolConfig.MAX_POOLED_DATA_SIZE);
        while (this.mWorking) {
            boolean enableMessagePool = this.mSocketChannel.useMessagePool();
            try {
                headerBuff.clear();
            } catch (com.ucar.protocol.ProtocolException e) {
                logger.e(TAG, "parse message error: " + e.getMessage(), e);
                skipReadBuff();
            } catch (java.io.IOException e2) {
                if (this.mWorking) {
                    logger.e(TAG, "Read data in channel: " + this.mSocketChannel.name() + " Error.", e2);
                }
            }
            if (fillBuffer(channel, headerBuff, 20) == -1) {
                break;
            }
            headerBuff.flip();
            header.assign(headerBuff.array());
            int bodyLen = header.getLength() - 20;
            if (bodyLen < 0) {
                logger.e(TAG, "Read data parse not normal, find body len < 0");
                skipReadBuff();
            } else {
                java.nio.ByteBuffer bodyBuff = allocBodyBuff(bodyLen, tmpBodyBuff);
                if (fillBuffer(channel, bodyBuff, bodyLen) == -1) {
                    break;
                }
                bodyBuff.flip();
                if (enableMessagePool) {
                    message = com.ucar.protocol.UCarMessage.obtain();
                    com.ucar.protocol.MessageHeader messageHeader = message.getHeader().assign(header);
                    if (isEncrypted()) {
                        java.nio.ByteBuffer body = this.mSecurityManager.decrypt(bodyBuff, false);
                        messageHeader.updateBodyLength(body.remaining());
                        message.reuseBody(body, body.remaining());
                    } else {
                        message.reuseBody(bodyBuff, bodyLen);
                    }
                } else {
                    com.ucar.protocol.MessageHeader messageHeader2 = com.ucar.protocol.MessageHeader.newEmptyHeader().assign(header);
                    if (isEncrypted()) {
                        java.nio.ByteBuffer body2 = this.mSecurityManager.decrypt(bodyBuff);
                        com.ucar.protocol.UCarMessage message2 = new com.ucar.protocol.UCarMessage(messageHeader2, body2, body2.remaining());
                        messageHeader2.updateBodyLength(body2.remaining());
                        message = message2;
                    } else {
                        message = new com.ucar.protocol.UCarMessage(messageHeader2, bodyBuff, bodyLen);
                    }
                }
                com.ucar.protocol.ProtocolConfig.getMessageHandleExecutor(this.mSocketChannel.type()).submit(new java.lang.Runnable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$SocketChannelReadTask$Y8KZHMOvhi1IC-Gt7v08OXA4q8E
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$run$0$SocketChannelReadTask(logger, message);
                    }
                });
            }
        }
        if (this.mWorking) {
            try {
                this.mSocketChannel.close();
            } catch (java.io.IOException e3) {
                logger.e(TAG, this.mSocketChannel.name() + "read channel close failed.", e3);
            }
        }
    }

    public /* synthetic */ void lambda$run$0$SocketChannelReadTask(com.ucar.protocol.log.ProtocolLogger logger, com.ucar.protocol.UCarMessage message) {
        if (logger.isDebugEnable()) {
            logger.i(TAG, message.dumpMessage());
        }
        if (message.getMessageType() == com.ucar.protocol.MessageType.RES) {
            com.ucar.protocol.channel.socket.FutureRequestManager.getInstance().complete(message);
        } else {
            this.mSocketChannel.onMessage(message);
            message.release();
        }
    }

    private java.nio.ByteBuffer allocBodyBuff(int len, java.nio.ByteBuffer tempBodyBuff) {
        if (len < tempBodyBuff.capacity() && this.mSocketChannel.useMessagePool()) {
            tempBodyBuff.clear();
            tempBodyBuff.limit(len);
            return tempBodyBuff;
        }
        return java.nio.ByteBuffer.allocate(len);
    }

    private void skipReadBuff() throws java.io.IOException {
        if (this.mInputStream == null) {
            return;
        }
        com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        try {
            int available = this.mInputStream.available();
            if (available > 0) {
                long skipped = this.mInputStream.skip(available);
                logger.w(TAG, "Skip data len: " + skipped);
            }
        } catch (java.io.IOException e) {
            logger.e(TAG, "Skip data len error: " + e.getMessage(), e);
        }
    }

    public boolean isEncrypted() {
        return this.mSecurityManager != null;
    }

    private java.io.InputStream getSocketInputStream() {
        com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        if (!this.mSocketChannel.isConnected()) {
            logger.e(TAG, "Start read thread error: socket channel is not connected");
            return null;
        }
        try {
            java.net.Socket channelSocket = this.mSocketChannel.getChannelSocket();
            if (channelSocket == null) {
                logger.e(TAG, "Start read thread error: socket is null");
                return null;
            }
            return channelSocket.getInputStream();
        } catch (java.io.IOException e) {
            logger.e(TAG, "Start read thread error: " + e.getMessage(), e);
            return null;
        }
    }

    private int fillBuffer(java.nio.channels.ReadableByteChannel channel, java.nio.ByteBuffer buff, int len) throws java.io.IOException {
        if (buff == null || len == 0) {
            return 0;
        }
        com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        buff.limit(len);
        int readBytes = channel.read(buff);
        if (readBytes == -1) {
            logger.i(TAG, this.mSocketChannel.name() + " read channel closed.");
            return -1;
        }
        if (readBytes < 0 || readBytes > len) {
            throw new com.ucar.protocol.ProtocolException("Read bytes too long or too short: " + readBytes + ", expect: " + len);
        }
        while (readBytes < len) {
            int readMore = channel.read(buff);
            if (readMore == -1) {
                logger.i(TAG, this.mSocketChannel.name() + " channel read channel closed.");
                return -1;
            }
            readBytes += readMore;
        }
        if (readBytes != len) {
            throw new com.ucar.protocol.ProtocolException("Read bytes length less than buff length: " + readBytes);
        }
        return readBytes;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        if (this.mWorking) {
            java.io.InputStream inputStream = this.mInputStream;
            if (inputStream != null) {
                inputStream.close();
            }
            this.mWorking = false;
        }
    }
}
