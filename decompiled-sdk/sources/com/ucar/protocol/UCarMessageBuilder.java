package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarMessageBuilder {
    private com.ucar.protocol.CmdCategory mCategory;
    private int mMethodIndex;
    private com.ucar.protocol.SourceDevice mSourceDevice = com.ucar.protocol.ProtocolConfig.getSourceDevice();
    private com.ucar.protocol.MessageType mMessageType = com.ucar.protocol.MessageType.SEND;
    private com.ucar.protocol.DataFormat mDataFormat = com.ucar.protocol.DataFormat.RAW;

    public com.ucar.protocol.UCarMessageBuilder setSourceDevice(com.ucar.protocol.SourceDevice sourceDevice) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(sourceDevice, "sourceDevice");
        this.mSourceDevice = sourceDevice;
        return this;
    }

    public com.ucar.protocol.UCarMessageBuilder setCmdCategory(com.ucar.protocol.CmdCategory cmdCategory) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(cmdCategory, "cmdCategory");
        this.mCategory = cmdCategory;
        return this;
    }

    public com.ucar.protocol.UCarMessageBuilder setMethodIndex(int methodIndex) {
        this.mMethodIndex = methodIndex;
        return this;
    }

    public com.ucar.protocol.UCarMessageBuilder setDataFormat(com.ucar.protocol.DataFormat dataFormat) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(dataFormat, "dataFormat");
        this.mDataFormat = dataFormat;
        return this;
    }

    public com.ucar.protocol.UCarMessageBuilder setMessageType(com.ucar.protocol.MessageType messageType) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(this.mDataFormat, "dataFormat");
        this.mMessageType = messageType;
        return this;
    }

    public com.ucar.protocol.UCarMessage buildProtobufMessage(com.google.protobuf.GeneratedMessageLite<?, ?> protobufMessage) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(protobufMessage, "protobufMessage");
        setDataFormat(com.ucar.protocol.DataFormat.PB3);
        byte[] body = protobufMessage.toByteArray();
        com.ucar.protocol.MessageHeader messageHeader = new com.ucar.protocol.MessageHeader(body.length + 20, new com.ucar.protocol.CmdDescription(this.mSourceDevice, this.mDataFormat, this.mMessageType, this.mCategory, this.mMethodIndex));
        return new com.ucar.protocol.UCarMessage(messageHeader, body);
    }

    public final com.ucar.protocol.UCarMessage build(byte[] bodyBytes) {
        if (bodyBytes == null) {
            bodyBytes = new byte[0];
        }
        com.ucar.protocol.MessageHeader messageHeader = new com.ucar.protocol.MessageHeader(bodyBytes.length + 20, new com.ucar.protocol.CmdDescription(this.mSourceDevice, this.mDataFormat, this.mMessageType, this.mCategory, this.mMethodIndex));
        return new com.ucar.protocol.UCarMessage(messageHeader, bodyBytes);
    }

    public final com.ucar.protocol.UCarMessage build(java.nio.ByteBuffer bodyBytes) {
        com.ucar.protocol.MessageHeader messageHeader = new com.ucar.protocol.MessageHeader(bodyBytes.remaining() + 20, new com.ucar.protocol.CmdDescription(this.mSourceDevice, this.mDataFormat, this.mMessageType, this.mCategory, this.mMethodIndex));
        return new com.ucar.protocol.UCarMessage(messageHeader, bodyBytes, bodyBytes.remaining());
    }
}
