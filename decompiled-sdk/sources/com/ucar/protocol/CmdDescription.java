package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class CmdDescription {
    public static final java.lang.String UNKNOWN_METHOD_NAME = "unknown";
    private com.ucar.protocol.CmdCategory mCategory;
    private com.ucar.protocol.DataFormat mDataFormat;
    private com.ucar.protocol.MessageType mMessageType;
    private int mMethod;
    private short mOptional;
    private com.ucar.protocol.SourceDevice mSourceDevice;

    static {
        com.ucar.protocol.UCarRawProtocol.init();
        com.ucar.protocol.UCarAuthProtocol.init();
        com.ucar.protocol.UCarControlProtocol.init();
        com.ucar.protocol.UCarSensorProtocol.init();
        com.ucar.protocol.UCarCertProtocol.init();
    }

    public java.lang.String toString() {
        return "from=" + this.mSourceDevice + "|format=" + this.mDataFormat + "|type=" + this.mMessageType + "|category=" + this.mCategory + "|method=" + com.ucar.protocol.UCarProtocol.getMethodName(this.mCategory, this.mMethod) + "(" + this.mMethod + ")";
    }

    public final com.ucar.protocol.SourceDevice getSourceDevice() {
        return this.mSourceDevice;
    }

    public final com.ucar.protocol.DataFormat getDataFormat() {
        return this.mDataFormat;
    }

    public final com.ucar.protocol.CmdCategory getCategory() {
        return this.mCategory;
    }

    public final int getMethod() {
        return this.mMethod;
    }

    public com.ucar.protocol.MessageType getMessageType() {
        return this.mMessageType;
    }

    public CmdDescription(com.ucar.protocol.SourceDevice sourceDevice, com.ucar.protocol.DataFormat dataFormat, com.ucar.protocol.MessageType messageType, com.ucar.protocol.CmdCategory category, int method) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(sourceDevice, "sourceDevice");
        com.ucar.protocol.ParamValidation.checkNotNullParameter(dataFormat, "dataFormat");
        com.ucar.protocol.ParamValidation.checkNotNullParameter(category, "category");
        com.ucar.protocol.ParamValidation.checkNotNullParameter(messageType, "messageType");
        this.mSourceDevice = sourceDevice;
        this.mDataFormat = dataFormat;
        this.mMessageType = messageType;
        this.mCategory = category;
        this.mMethod = method;
        this.mOptional = (short) 0;
    }

    CmdDescription() {
    }

    public int hashCode() {
        com.ucar.protocol.SourceDevice device = this.mSourceDevice;
        int code = (device != null ? device.hashCode() : 0) * 31;
        com.ucar.protocol.DataFormat dataFormat = this.mDataFormat;
        int code2 = ((dataFormat != null ? dataFormat.hashCode() : 0) + code) * 31;
        com.ucar.protocol.CmdCategory category = this.mCategory;
        return (((category != null ? category.hashCode() : 0) + code2) * 31) + java.lang.Integer.hashCode(this.mMethod);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.ucar.protocol.CmdDescription)) {
            return false;
        }
        com.ucar.protocol.CmdDescription description = (com.ucar.protocol.CmdDescription) obj;
        return com.ucar.protocol.ParamValidation.areEqual(this.mSourceDevice, description.mSourceDevice) && com.ucar.protocol.ParamValidation.areEqual(this.mDataFormat, description.mDataFormat) && com.ucar.protocol.ParamValidation.areEqual(this.mCategory, description.mCategory) && com.ucar.protocol.ParamValidation.areEqual(this.mMessageType, description.mMessageType) && this.mMethod == description.mMethod;
    }

    public void updateMessageType(com.ucar.protocol.MessageType messageType) {
        if (messageType == null) {
            throw new com.ucar.protocol.ProtocolException("messageType can not be null");
        }
        if (getMessageType() != com.ucar.protocol.MessageType.SEND || messageType != com.ucar.protocol.MessageType.SEND_SYNC) {
            throw new com.ucar.protocol.ProtocolException("Only SEND MessageType can be changed");
        }
        this.mMessageType = messageType;
    }

    void reuse(com.ucar.protocol.SourceDevice sourceDevice, com.ucar.protocol.DataFormat dataFormat, com.ucar.protocol.MessageType messageType, com.ucar.protocol.CmdCategory category, int method) {
        this.mSourceDevice = sourceDevice;
        this.mDataFormat = dataFormat;
        this.mMessageType = messageType;
        this.mCategory = category;
        this.mMethod = method;
    }
}
