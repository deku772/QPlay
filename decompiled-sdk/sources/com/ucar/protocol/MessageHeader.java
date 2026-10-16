package com.ucar.protocol;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.$$Lambda$MessageHeader$s1wcoOxkYxvuzJS1OJsmMlA3M8g.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class MessageHeader {
    private static final byte DATA_FORMAT_MASK = 6;
    private static final java.lang.ThreadLocal<byte[]> HEADER_ARRAY = java.lang.ThreadLocal.withInitial(new java.util.function.Supplier() { // from class: com.ucar.protocol.-$$Lambda$MessageHeader$s1wcoOxkYxvuzJS1OJsmMlA3M8g
        @Override // java.util.function.Supplier
        public final java.lang.Object get() {
            return com.ucar.protocol.MessageHeader.lambda$static$0();
        }
    });
    private static final int HEADER_CRC_UPDATE_SIZE = 18;
    public static final int HEADER_SIZE = 20;
    private static final byte MESSAGE_TYPE_MASK = 24;
    private static final int OFFSET_CMD_CATEGORY = 13;
    private static final int OFFSET_CMD_DESCRIPTION = 12;
    private static final int OFFSET_CMD_METHOD_INDEX = 14;
    private static final int OFFSET_CRC_DATA = 18;
    private static final int OFFSET_LENGTH_DATA = 0;
    private static final int OFFSET_RESERVED_INDEX = 16;
    private static final int OFFSET_SEQ_ID_DATA = 4;
    private static final int OFFSET_TIMESTAMP_DATA = 8;
    private final com.ucar.protocol.CmdDescription cmdDescription;
    private short mChecksum;
    private int mLength;
    private short mReserved;
    private int mSeqId;
    private int mTimestamp;

    static /* synthetic */ byte[] lambda$static$0() {
        return new byte[20];
    }

    private MessageHeader(int length, int seqId, int timestamp, com.ucar.protocol.CmdDescription cmdDescription, short reserved, short checksum) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(cmdDescription, "cmdDescription");
        this.mLength = length;
        this.mSeqId = seqId;
        this.mTimestamp = timestamp;
        this.cmdDescription = cmdDescription;
        this.mReserved = reserved;
        this.mChecksum = checksum;
    }

    public MessageHeader(int length, com.ucar.protocol.CmdDescription cmdDescription) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(cmdDescription, "cmdDescription");
        this.mLength = length;
        if (length < 20) {
            throw new com.ucar.protocol.ProtocolException("Illegal message size: " + length);
        }
        this.mSeqId = com.ucar.protocol.SequenceGenerator.getId();
        this.mTimestamp = (int) (java.lang.System.currentTimeMillis() / 1000);
        this.cmdDescription = cmdDescription;
        this.mReserved = (short) 0;
        updateChecksum();
    }

    public static com.ucar.protocol.MessageHeader createMessageHeaderFromBytes(byte[] rawBytes) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(rawBytes, "rawBytes");
        if (rawBytes.length < 20) {
            throw new com.ucar.protocol.ProtocolException("Protocol header bytes size[" + rawBytes.length + "] < 20");
        }
        int len = com.ucar.protocol.ByteUtil.readIntFromBytes(rawBytes, 0);
        int seqId = com.ucar.protocol.ByteUtil.readIntFromBytes(rawBytes, 4);
        int timestamp = com.ucar.protocol.ByteUtil.readIntFromBytes(rawBytes, 8);
        com.ucar.protocol.CmdDescription cmdDescription = reuseCmdDescription(rawBytes, new com.ucar.protocol.CmdDescription());
        short reserved = com.ucar.protocol.ByteUtil.readShortFromBytes(rawBytes, 16);
        short checksum = com.ucar.protocol.ByteUtil.readShortFromBytes(rawBytes, 18);
        short checksumExpect = com.ucar.protocol.Crc16.checksum(rawBytes, 0, 18);
        if (checksum != checksumExpect) {
            throw new com.ucar.protocol.ProtocolException("Invalid header, checksum expect: " + java.lang.Integer.toHexString(checksumExpect) + ", actual: " + java.lang.Integer.toHexString(checksum));
        }
        return new com.ucar.protocol.MessageHeader(len, seqId, timestamp, cmdDescription, reserved, checksum);
    }

    private static com.ucar.protocol.CmdDescription reuseCmdDescription(byte[] headerBytes, com.ucar.protocol.CmdDescription description) {
        com.ucar.protocol.SourceDevice fromDevice = (headerBytes[12] & 1) == com.ucar.protocol.SourceDevice.PHONE.getValue() ? com.ucar.protocol.SourceDevice.PHONE : com.ucar.protocol.SourceDevice.CAR;
        com.ucar.protocol.DataFormat dataFormat = ((headerBytes[12] & 6) >>> 1) == com.ucar.protocol.DataFormat.PB3.getValue() ? com.ucar.protocol.DataFormat.PB3 : com.ucar.protocol.DataFormat.RAW;
        com.ucar.protocol.MessageType messageType = toMessageType(headerBytes[12]);
        com.ucar.protocol.CmdCategory cmdCategory = toCmdCategory(headerBytes[13]);
        int method = (headerBytes[14] << 8) + headerBytes[15];
        description.reuse(fromDevice, dataFormat, messageType, cmdCategory, method);
        return description;
    }

    private static com.ucar.protocol.MessageType toMessageType(byte val) {
        int value = (val & 24) >>> 3;
        if (value == com.ucar.protocol.MessageType.REQ.getValue()) {
            return com.ucar.protocol.MessageType.REQ;
        }
        if (value == com.ucar.protocol.MessageType.RES.getValue()) {
            return com.ucar.protocol.MessageType.RES;
        }
        if (value == com.ucar.protocol.MessageType.SEND_SYNC.getValue()) {
            return com.ucar.protocol.MessageType.SEND_SYNC;
        }
        return com.ucar.protocol.MessageType.SEND;
    }

    private static com.ucar.protocol.CmdCategory toCmdCategory(int categoryVal) {
        com.ucar.protocol.CmdCategory category = com.ucar.protocol.CmdCategory.NONE;
        com.ucar.protocol.CmdCategory[] cmdCategoryArrValues = com.ucar.protocol.CmdCategory.values();
        int length = cmdCategoryArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            com.ucar.protocol.CmdCategory c = cmdCategoryArrValues[i];
            if (categoryVal != c.getValue()) {
                i++;
            } else {
                category = c;
                break;
            }
        }
        if (category == com.ucar.protocol.CmdCategory.NONE) {
            throw new com.ucar.protocol.ProtocolException("Unknown CmdCategory: " + categoryVal);
        }
        return category;
    }

    public static com.ucar.protocol.MessageHeader newEmptyHeader() {
        return new com.ucar.protocol.MessageHeader(20, new com.ucar.protocol.CmdDescription(com.ucar.protocol.UCarProtocol.getSourceDevice(), com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.MessageType.SEND, com.ucar.protocol.CmdCategory.CONTROL, 0));
    }

    public static byte[] threadLocalTempHeaderBytes() {
        return HEADER_ARRAY.get();
    }

    public final int getLength() {
        return this.mLength;
    }

    public final void setLength(int len) {
        if (len < 20) {
            throw new com.ucar.protocol.ProtocolException("Update message length error: " + len);
        }
        this.mLength = len;
    }

    public final int getSeqId() {
        return this.mSeqId;
    }

    public final int getTimestamp() {
        return this.mTimestamp;
    }

    public final com.ucar.protocol.CmdDescription getCmdDescription() {
        return this.cmdDescription;
    }

    public short getReserved() {
        return this.mReserved;
    }

    private void updateChecksum() {
        writeBytesTo(threadLocalTempHeaderBytes());
    }

    public final void updateLength(int len) {
        if (len < 20) {
            throw new com.ucar.protocol.ProtocolException("Update message length error: " + len);
        }
        this.mLength = len;
        updateChecksum();
    }

    public final void updateBodyLength(int bodyLen) {
        if (bodyLen < 0) {
            throw new com.ucar.protocol.ProtocolException("Message body length must not less than 0");
        }
        this.mLength = bodyLen + 20;
        updateChecksum();
    }

    public final void updateTimestamp() {
        this.mTimestamp = (int) (java.lang.System.currentTimeMillis() / 1000);
        updateChecksum();
    }

    public final void updateSeqId(int seqId) {
        if (seqId < 0) {
            throw new com.ucar.protocol.ProtocolException("seq id must greater than 0");
        }
        if (this.cmdDescription.getMessageType() != com.ucar.protocol.MessageType.RES) {
            throw new com.ucar.protocol.ProtocolException(this.cmdDescription.getMessageType() + " can not update seq id");
        }
        this.mSeqId = seqId;
        updateChecksum();
    }

    public void updateMessageType(com.ucar.protocol.MessageType messageType) {
        getCmdDescription().updateMessageType(messageType);
        updateChecksum();
    }

    public final void updateReserved(short reserved) {
        this.mReserved = reserved;
        updateChecksum();
    }

    public final void writeBytesTo(byte[] headerBytes) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(headerBytes, "headerBytes");
        if (headerBytes.length < 20) {
            throw new com.ucar.protocol.ProtocolException("Can not write bytes to headerBytes");
        }
        com.ucar.protocol.ByteUtil.writeIntToBytes(headerBytes, 0, this.mLength);
        com.ucar.protocol.ByteUtil.writeIntToBytes(headerBytes, 4, this.mSeqId);
        com.ucar.protocol.ByteUtil.writeIntToBytes(headerBytes, 8, this.mTimestamp);
        writeCmdDescription(headerBytes);
        com.ucar.protocol.ByteUtil.writeShortToBytes(headerBytes, 16, this.mReserved);
        short sChecksum = com.ucar.protocol.Crc16.checksum(headerBytes, 0, 18);
        this.mChecksum = sChecksum;
        com.ucar.protocol.ByteUtil.writeShortToBytes(headerBytes, 18, sChecksum);
    }

    public final byte[] toTmpBytes() {
        byte[] bytes = HEADER_ARRAY.get();
        writeBytesTo(bytes);
        return bytes;
    }

    public final void writeBytesTo(java.nio.ByteBuffer byteBuf) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(byteBuf, "byteBuf");
        if (byteBuf.remaining() < 20) {
            throw new com.ucar.protocol.ProtocolException("Can not write header to ByteBuffer");
        }
        byteBuf.putInt(this.mLength);
        byteBuf.putInt(this.mSeqId);
        byteBuf.putInt(this.mTimestamp);
        writeCmdDescription(byteBuf);
        byteBuf.putShort(this.mReserved);
        short sChecksum = com.ucar.protocol.Crc16.checksum(byteBuf, 0, 18);
        this.mChecksum = sChecksum;
        byteBuf.putShort(sChecksum);
    }

    private void writeCmdDescription(byte[] headerBytes) {
        com.ucar.protocol.SourceDevice device = this.cmdDescription.getSourceDevice();
        com.ucar.protocol.DataFormat dataFormat = this.cmdDescription.getDataFormat();
        com.ucar.protocol.CmdCategory category = this.cmdDescription.getCategory();
        com.ucar.protocol.MessageType messageType = this.cmdDescription.getMessageType();
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(device, "sourceDevice");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(dataFormat, "dataFormat");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(dataFormat, "dataFormat");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(category, "messageType");
        headerBytes[12] = (byte) device.getValue();
        headerBytes[12] = (byte) (headerBytes[12] + ((byte) (dataFormat.getValue() << 1)));
        headerBytes[12] = (byte) (headerBytes[12] + ((byte) (messageType.getValue() << 3)));
        headerBytes[13] = (byte) category.getValue();
        headerBytes[14] = (byte) ((this.cmdDescription.getMethod() >>> 8) & 255);
        headerBytes[15] = (byte) (this.cmdDescription.getMethod() & 255);
    }

    private void writeCmdDescription(java.nio.ByteBuffer buff) {
        com.ucar.protocol.SourceDevice device = this.cmdDescription.getSourceDevice();
        com.ucar.protocol.DataFormat dataFormat = this.cmdDescription.getDataFormat();
        com.ucar.protocol.CmdCategory category = this.cmdDescription.getCategory();
        com.ucar.protocol.MessageType messageType = this.cmdDescription.getMessageType();
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(device, "sourceDevice");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(dataFormat, "dataFormat");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(dataFormat, "dataFormat");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(category, "messageType");
        byte desc = (byte) (device.getValue() + (dataFormat.getValue() << 1) + (messageType.getValue() << 3));
        buff.put(desc);
        buff.put((byte) category.getValue());
        buff.put((byte) this.cmdDescription.getMethod());
    }

    public final java.lang.String dumpHeader() {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(this.mTimestamp * 1000);
        return "--------------------------------\nlength: " + this.mLength + ", seqId: " + this.mSeqId + ", checksum: " + java.lang.Integer.toHexString(this.mChecksum & 65535) + "\ntimestamp(s): " + this.mTimestamp + " (" + calendar.getTime() + ")\ncmd: " + this.cmdDescription + "\n--------------------------------\n";
    }

    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return dumpHeader();
    }

    public com.ucar.protocol.MessageHeader copy() {
        return new com.ucar.protocol.MessageHeader(getLength(), getSeqId(), getTimestamp(), getCmdDescription(), getReserved(), this.mChecksum);
    }

    public com.ucar.protocol.MessageHeader reuse(int length, short reserved, com.ucar.protocol.SourceDevice sourceDevice, com.ucar.protocol.DataFormat dataFormat, com.ucar.protocol.MessageType messageType, com.ucar.protocol.CmdCategory category, int method) {
        this.mLength = length;
        this.mSeqId = com.ucar.protocol.SequenceGenerator.getId();
        this.mTimestamp = (int) (java.lang.System.currentTimeMillis() / 1000);
        this.cmdDescription.reuse(sourceDevice, dataFormat, messageType, category, method);
        this.mReserved = reserved;
        updateChecksum();
        return this;
    }

    public com.ucar.protocol.MessageHeader reuse(int length, com.ucar.protocol.DataFormat dataFormat, com.ucar.protocol.MessageType messageType, com.ucar.protocol.CmdCategory category, int method) {
        return reuse(length, (short) 0, com.ucar.protocol.ProtocolConfig.getSourceDevice(), dataFormat, messageType, category, method);
    }

    public com.ucar.protocol.MessageHeader assign(com.ucar.protocol.MessageHeader src) {
        this.mLength = src.mLength;
        this.mSeqId = src.mSeqId;
        this.mTimestamp = src.mTimestamp;
        com.ucar.protocol.CmdDescription desc = src.getCmdDescription();
        this.cmdDescription.reuse(desc.getSourceDevice(), desc.getDataFormat(), desc.getMessageType(), desc.getCategory(), desc.getMethod());
        this.mReserved = src.mReserved;
        return this;
    }

    public com.ucar.protocol.MessageHeader reuseAsResponse(int bodyLen, com.ucar.protocol.MessageHeader header, int methodIndex) {
        this.mLength = bodyLen + 20;
        this.mSeqId = header.mSeqId;
        this.mTimestamp = (int) (java.lang.System.currentTimeMillis() / 1000);
        com.ucar.protocol.CmdDescription desc = header.getCmdDescription();
        this.cmdDescription.reuse(com.ucar.protocol.ProtocolConfig.getSourceDevice(), desc.getDataFormat(), com.ucar.protocol.MessageType.RES, desc.getCategory(), methodIndex);
        this.mReserved = header.mReserved;
        updateChecksum();
        return this;
    }

    public void assign(byte[] rawBytes) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(rawBytes, "rawBytes");
        if (rawBytes.length < 20) {
            throw new com.ucar.protocol.ProtocolException("Protocol header bytes size[" + rawBytes.length + "] < 20");
        }
        int len = com.ucar.protocol.ByteUtil.readIntFromBytes(rawBytes, 0);
        int seqId = com.ucar.protocol.ByteUtil.readIntFromBytes(rawBytes, 4);
        int timestamp = com.ucar.protocol.ByteUtil.readIntFromBytes(rawBytes, 8);
        short reserved = com.ucar.protocol.ByteUtil.readShortFromBytes(rawBytes, 16);
        short checksum = com.ucar.protocol.ByteUtil.readShortFromBytes(rawBytes, 18);
        short checksumExpect = com.ucar.protocol.Crc16.checksum(rawBytes, 0, 18);
        if (checksum != checksumExpect) {
            throw new com.ucar.protocol.ProtocolException("Invalid header, checksum expect: " + java.lang.Integer.toHexString(checksumExpect) + ", actual: " + java.lang.Integer.toHexString(checksum));
        }
        reuseCmdDescription(rawBytes, getCmdDescription());
        this.mLength = len;
        this.mSeqId = seqId;
        this.mTimestamp = timestamp;
        this.mReserved = reserved;
    }
}
