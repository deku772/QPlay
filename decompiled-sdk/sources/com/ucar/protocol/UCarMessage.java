package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarMessage {
    private java.nio.ByteBuffer mBodyBuff;
    private int mBodyLength;
    private final com.ucar.protocol.MessageHeader mHeader;
    private final int mPoolTrackId;
    private final boolean mPooled;

    private UCarMessage(boolean pooled) {
        this.mHeader = com.ucar.protocol.MessageHeader.newEmptyHeader();
        this.mPooled = pooled;
        this.mPoolTrackId = pooled ? getSeqId() : -1;
    }

    public UCarMessage(com.ucar.protocol.MessageHeader header, byte[] body) {
        this(header, body, body.length);
    }

    public UCarMessage(com.ucar.protocol.MessageHeader header, byte[] body, int bodyLen) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(header, "header");
        com.ucar.protocol.ParamValidation.checkNotNullParameter(body, "body");
        this.mHeader = header;
        this.mPooled = false;
        this.mBodyLength = bodyLen;
        this.mBodyBuff = java.nio.ByteBuffer.wrap(body);
        this.mPoolTrackId = -1;
    }

    public UCarMessage(com.ucar.protocol.MessageHeader header, java.nio.ByteBuffer buffer) {
        this(header, buffer, buffer.remaining());
    }

    public UCarMessage(com.ucar.protocol.MessageHeader header, java.nio.ByteBuffer buffer, int bodyLen) {
        if (buffer.remaining() != bodyLen) {
            throw new com.ucar.protocol.ProtocolException("Create message from ByteBuffer error: body len invalid");
        }
        this.mHeader = header;
        this.mPooled = false;
        this.mBodyBuff = buffer;
        this.mBodyLength = bodyLen;
        this.mPoolTrackId = -1;
    }

    public synchronized void release() {
        if (isPooled()) {
            com.ucar.protocol.UCarMessagePool.get().release(this);
        }
    }

    public static com.ucar.protocol.UCarMessage obtain() {
        return com.ucar.protocol.UCarMessagePool.get().obtain();
    }

    public boolean isPooled() {
        return this.mPooled;
    }

    public boolean isPbMessage() {
        com.ucar.protocol.CmdDescription cmdDescription = getHeader().getCmdDescription();
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(cmdDescription, "header.cmdDescription");
        return cmdDescription.getDataFormat() == com.ucar.protocol.DataFormat.PB3;
    }

    public boolean isRawMessage() {
        com.ucar.protocol.CmdDescription cmdDescription = getHeader().getCmdDescription();
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(cmdDescription, "header.cmdDescription");
        return cmdDescription.getDataFormat() == com.ucar.protocol.DataFormat.RAW;
    }

    public int getBodyLength() {
        return this.mBodyLength;
    }

    public com.ucar.protocol.MessageHeader getHeader() {
        return this.mHeader;
    }

    public byte[] getBodyBytes() {
        if (!isPooled() && this.mBodyBuff.hasArray() && this.mBodyBuff.array().length == this.mBodyLength) {
            return this.mBodyBuff.array();
        }
        byte[] body = new byte[this.mBodyLength];
        this.mBodyBuff.mark();
        this.mBodyBuff.get(body, 0, this.mBodyLength);
        this.mBodyBuff.reset();
        return body;
    }

    public java.nio.ByteBuffer getBody() {
        return this.mBodyBuff;
    }

    public byte[] getTempBody() {
        if (this.mBodyBuff.hasArray()) {
            return this.mBodyBuff.array();
        }
        byte[] tempArray = com.ucar.protocol.MemUtil.tempArray(getBodyLength());
        this.mBodyBuff.get(tempArray, 0, getBodyLength());
        this.mBodyBuff.position(0);
        return tempArray;
    }

    public java.nio.ByteBuffer getBodyBuffer() {
        return this.mBodyBuff;
    }

    public int getLength() {
        return this.mHeader.getLength();
    }

    public com.ucar.protocol.CmdCategory getCategory() {
        return this.mHeader.getCmdDescription().getCategory();
    }

    public int getMethod() {
        return this.mHeader.getCmdDescription().getMethod();
    }

    public com.ucar.protocol.MessageType getMessageType() {
        return this.mHeader.getCmdDescription().getMessageType();
    }

    public short getReserved() {
        return this.mHeader.getReserved();
    }

    public com.ucar.protocol.UCarMessage updateSeqId(int seqId) {
        this.mHeader.updateSeqId(seqId);
        return this;
    }

    public com.ucar.protocol.UCarMessage updateMessageType(com.ucar.protocol.MessageType messageType) {
        this.mHeader.updateMessageType(messageType);
        return this;
    }

    public int getSeqId() {
        return this.mHeader.getSeqId();
    }

    public final void updateBodyLength(int bodyLen) {
        getHeader().updateBodyLength(bodyLen);
        this.mBodyLength = bodyLen;
    }

    public <T extends com.google.protobuf.GeneratedMessageLite<T, BuilderType>, BuilderType extends com.google.protobuf.GeneratedMessageLite.Builder<T, BuilderType>> T parseProtobufDataFromBody(java.lang.Class<T> clazz) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        com.ucar.protocol.DataFormat dataFormat = this.mHeader.getCmdDescription().getDataFormat();
        if (dataFormat != com.ucar.protocol.DataFormat.PB3) {
            throw new com.ucar.protocol.ProtocolException("Parse protobuf data error: dataFormat is " + dataFormat);
        }
        try {
            java.lang.reflect.Method parseProtobufType = clazz.getDeclaredMethod("parseFrom", java.nio.ByteBuffer.class);
            return (T) parseProtobufType.invoke(clazz, getBody());
        } catch (java.lang.Exception e) {
            throw new com.ucar.protocol.ProtocolException("Parse message " + getSeqId() + " protobuf data error: " + e.getMessage());
        }
    }

    public java.lang.String dumpMessage() {
        java.lang.String headerStr = this.mHeader.toString();
        java.lang.StringBuilder dumpStr = new java.lang.StringBuilder(headerStr);
        if (this.mHeader.getCmdDescription().getDataFormat() == com.ucar.protocol.DataFormat.PB3) {
            dumpStr.append("Protobuf Data(").append(this.mBodyLength).append(")\n");
        } else if (this.mHeader.getCmdDescription().getDataFormat() == com.ucar.protocol.DataFormat.RAW) {
            dumpStr.append("RAW Data(").append(this.mBodyLength).append(")\n");
        }
        dumpStr.append("--------------------------------\n");
        return dumpStr.toString();
    }

    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return dumpMessage();
    }

    public static com.ucar.protocol.UCarMessage createMessageFromBytes(byte[] rawMessageBytes) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(rawMessageBytes, "rawMessageBytes");
        if (rawMessageBytes.length < 20) {
            throw new com.ucar.protocol.ProtocolException("message too short: " + rawMessageBytes.length);
        }
        com.ucar.protocol.MessageHeader header = com.ucar.protocol.MessageHeader.createMessageHeaderFromBytes(rawMessageBytes);
        if (header.getLength() != rawMessageBytes.length) {
            throw new com.ucar.protocol.ProtocolException("Message invalid header length not correct:" + header.getLength());
        }
        int bodyLen = rawMessageBytes.length - 20;
        java.nio.ByteBuffer bodyBuff = java.nio.ByteBuffer.wrap(rawMessageBytes, 20, bodyLen);
        return new com.ucar.protocol.UCarMessage(header, bodyBuff, bodyLen);
    }

    public static com.ucar.protocol.UCarMessageBuilder newBuilder() {
        return new com.ucar.protocol.UCarMessageBuilder();
    }

    public static com.ucar.protocol.UCarMessage obtainAckMessage(int seqId) {
        com.ucar.protocol.UCarMessage message = obtain();
        message.getHeader().reuse(20, com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.MessageType.RES, com.ucar.protocol.CmdCategory.ACK, 0).updateSeqId(seqId);
        message.setBodyBytes(com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER, 0);
        return message;
    }

    public static boolean isSendSyncMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getMessageType() == com.ucar.protocol.MessageType.SEND_SYNC;
    }

    public int getPoolTrackId() {
        return this.mPoolTrackId;
    }

    public byte[] toBytes() {
        byte[] bytes = new byte[getLength()];
        toBytes(bytes);
        return bytes;
    }

    public void toBytes(byte[] bytes) {
        this.mHeader.writeBytesTo(bytes);
        this.mBodyBuff.mark();
        this.mBodyBuff.get(bytes, 20, getBodyLength());
        this.mBodyBuff.reset();
    }

    public void reuseBody(java.nio.ByteBuffer body) {
        if (body == null) {
            body = com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
        }
        reuseBody(body, body.remaining());
    }

    public void reuseBody(java.nio.ByteBuffer body, int bodyLen) {
        if (body == null && bodyLen != 0) {
            throw new com.ucar.protocol.ProtocolException("null body expect 0 body length, but get: " + bodyLen);
        }
        if (body != null && body.remaining() != bodyLen) {
            throw new com.ucar.protocol.ProtocolException("invalid param, expect body length: " + body.remaining() + ", but get:" + bodyLen);
        }
        this.mBodyLength = bodyLen;
        if (body == null || bodyLen == 0) {
            this.mBodyBuff = com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
            return;
        }
        java.nio.ByteBuffer byteBuffer = this.mBodyBuff;
        if (byteBuffer != null && byteBuffer.capacity() > 131072) {
            this.mBodyBuff = null;
        }
        java.nio.ByteBuffer byteBuffer2 = this.mBodyBuff;
        if (byteBuffer2 != null && byteBuffer2.capacity() >= bodyLen) {
            this.mBodyBuff.clear();
        } else {
            int alignBytes = tableSizeFor(bodyLen);
            if (alignBytes < bodyLen) {
                alignBytes = bodyLen;
            }
            this.mBodyBuff = java.nio.ByteBuffer.allocate(alignBytes);
        }
        this.mBodyBuff.put(body);
        this.mBodyBuff.flip();
    }

    private int tableSizeFor(int cap) {
        int n = cap - 1;
        int n2 = n | (n >>> 1);
        int n3 = n2 | (n2 >>> 2);
        int n4 = n3 | (n3 >>> 4);
        int n5 = n4 | (n4 >>> 8);
        int n6 = n5 | (n5 >>> 16);
        if (n6 < 0) {
            return 1;
        }
        return n6 + 1;
    }

    public void setBodyBytes(java.nio.ByteBuffer body) {
        setBodyBytes(body, body.remaining());
    }

    public void setBodyBytes(java.nio.ByteBuffer body, int bodyLen) {
        this.mBodyBuff = body;
        this.mBodyLength = bodyLen;
    }

    public void readBody(java.nio.ByteBuffer byteBuffer) {
        this.mBodyBuff.mark();
        byteBuffer.put(this.mBodyBuff);
        this.mBodyBuff.reset();
    }

    static com.ucar.protocol.UCarMessage newEmptyMessage(boolean pooled) {
        return new com.ucar.protocol.UCarMessage(pooled);
    }
}
