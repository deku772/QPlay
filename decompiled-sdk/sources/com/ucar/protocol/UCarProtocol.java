package com.ucar.protocol;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.$$Lambda$UCarProtocol$bYyZ3gJ7VUtJvEp9TVuK0uRBIY.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarProtocol {
    public static final int ICCOA_PROTOCOL_VERSION_CODE_1_0 = 1;
    public static final int ICCOA_PROTOCOL_VERSION_CODE_1_5 = 1281;
    public static final java.lang.String ICCOA_PROTOCOL_VERSION_NAME_1_0 = "1.0";
    public static final java.lang.String ICCOA_PROTOCOL_VERSION_NAME_1_5 = "1.5";
    private static final java.util.Map<com.ucar.protocol.CmdCategory, java.util.Map<java.lang.Integer, java.lang.String>> METHOD_INDEX_TO_NAME;
    protected static final int UNCHECK_METHOD_INDEX = -1;
    private static com.ucar.protocol.SourceDevice sSourceDevice;

    static {
        java.util.HashMap map = new java.util.HashMap();
        METHOD_INDEX_TO_NAME = map;
        sSourceDevice = com.ucar.protocol.SourceDevice.PHONE;
        map.put(com.ucar.protocol.CmdCategory.ACK, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarProtocol.1
            {
                put(0, "ack");
            }
        });
    }

    public static com.ucar.protocol.UCarMessage checkSourceDevice(com.ucar.protocol.UCarMessage message) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(message, "message");
        com.ucar.protocol.CmdDescription description = message.getHeader().getCmdDescription();
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(description, "message.header.cmdDescription");
        com.ucar.protocol.SourceDevice device = description.getSourceDevice();
        if (device != sSourceDevice) {
            throw new com.ucar.protocol.ProtocolException("Can not create " + device + " message in " + sSourceDevice + " device");
        }
        return message;
    }

    protected static void checkMessage(com.ucar.protocol.DataFormat dataFormat, com.ucar.protocol.CmdCategory category, int methodIndex, com.ucar.protocol.UCarMessage message, com.ucar.protocol.MessageType messageType) {
        com.ucar.protocol.CmdDescription cmd = message.getHeader().getCmdDescription();
        if (dataFormat != cmd.getDataFormat()) {
            throw new com.ucar.protocol.ProtocolException("Check dataFormat error: " + cmd.getDataFormat() + ", expect: " + dataFormat);
        }
        if (category != cmd.getCategory()) {
            throw new com.ucar.protocol.ProtocolException("Check category error: " + cmd.getCategory() + ", expect: " + category);
        }
        if (methodIndex != -1 && methodIndex != cmd.getMethod()) {
            throw new com.ucar.protocol.ProtocolException("Check method error: " + cmd.getMethod() + ", expect: " + methodIndex);
        }
        if (messageType != null && messageType != message.getMessageType()) {
            throw new com.ucar.protocol.ProtocolException("Check MessageType error: " + message.getMessageType() + ", expect: " + messageType);
        }
    }

    protected static void checkMessage(com.ucar.protocol.DataFormat dataFormat, com.ucar.protocol.CmdCategory category, int methodIndex, com.ucar.protocol.UCarMessage message) {
        checkMessage(dataFormat, category, methodIndex, message, null);
    }

    public static com.ucar.protocol.SourceDevice getSourceDevice() {
        return sSourceDevice;
    }

    public static void setSourceDevice(com.ucar.protocol.SourceDevice sourceDevice) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(sourceDevice, "sourceDevice");
        sSourceDevice = sourceDevice;
    }

    protected static void registerMethodIndexNames(com.ucar.protocol.CmdCategory category, java.util.Map<java.lang.Integer, java.lang.String> methodNames) {
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(category, "category");
        com.ucar.protocol.ParamValidation.checkNotNullExpressionValue(methodNames, "methodNames");
        java.util.Map<java.lang.Integer, java.lang.String> methodNameMap = METHOD_INDEX_TO_NAME.computeIfAbsent(category, new java.util.function.Function() { // from class: com.ucar.protocol.-$$Lambda$UCarProtocol$bYyZ3gJ7VUtJvEp9TVuK0uRBI-Y
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return com.ucar.protocol.UCarProtocol.lambda$registerMethodIndexNames$0((com.ucar.protocol.CmdCategory) obj);
            }
        });
        methodNameMap.putAll(methodNames);
    }

    static /* synthetic */ java.util.Map lambda$registerMethodIndexNames$0(com.ucar.protocol.CmdCategory k) {
        return new java.util.HashMap();
    }

    public static java.lang.String getMethodName(com.ucar.protocol.CmdCategory category, int methodIndex) {
        java.util.Map<java.lang.Integer, java.lang.String> methodNameMap;
        if (category == null || (methodNameMap = METHOD_INDEX_TO_NAME.get(category)) == null || methodNameMap.isEmpty() || !methodNameMap.containsKey(java.lang.Integer.valueOf(methodIndex))) {
            return com.ucar.protocol.CmdDescription.UNKNOWN_METHOD_NAME;
        }
        return methodNameMap.get(java.lang.Integer.valueOf(methodIndex));
    }
}
