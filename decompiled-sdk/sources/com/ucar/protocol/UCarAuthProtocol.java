package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarAuthProtocol extends com.ucar.protocol.UCarProtocol {
    static void init() {
        registerMethodIndexNames(com.ucar.protocol.CmdCategory.AUTH, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarAuthProtocol.1
            {
                put(1, "auth_request");
                put(2, "auth_response");
                put(3, "auth_confirm");
            }
        });
    }

    private static void checkAuthMessage(int methodIndex, com.ucar.protocol.UCarMessage message, com.ucar.protocol.MessageType messageType) {
        checkMessage(com.ucar.protocol.DataFormat.PB3, com.ucar.protocol.CmdCategory.AUTH, methodIndex, message, messageType);
    }

    private static com.ucar.protocol.UCarMessageBuilder newAuthMessageBuilder() {
        return com.ucar.protocol.UCarMessage.newBuilder().setSourceDevice(com.ucar.protocol.ProtocolConfig.getSourceDevice()).setCmdCategory(com.ucar.protocol.CmdCategory.AUTH);
    }

    public static com.ucar.protocol.UCarMessage createAuthRequestMessage(com.ucar.databus.proto.UCarProto.AuthRequest request) {
        return newAuthMessageBuilder().setMessageType(com.ucar.protocol.MessageType.REQ).setMethodIndex(1).buildProtobufMessage(request);
    }

    public static com.ucar.databus.proto.UCarProto.AuthRequest parseAuthRequestMessage(com.ucar.protocol.UCarMessage message) {
        checkAuthMessage(1, message, com.ucar.protocol.MessageType.REQ);
        try {
            return com.ucar.databus.proto.UCarProto.AuthRequest.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAuthRequestMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAuthResponseMessage(com.ucar.databus.proto.UCarProto.AuthResponse response, int requestId) {
        return newAuthMessageBuilder().setMessageType(com.ucar.protocol.MessageType.RES).setMethodIndex(2).buildProtobufMessage(response).updateSeqId(requestId);
    }

    public static com.ucar.databus.proto.UCarProto.AuthResponse parseAuthResponseMessage(com.ucar.protocol.UCarMessage message) {
        checkAuthMessage(2, message, com.ucar.protocol.MessageType.RES);
        try {
            return com.ucar.databus.proto.UCarProto.AuthResponse.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAuthResponseMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAuthConfirmMessage(com.ucar.databus.proto.UCarProto.AuthConfirm confirm) {
        return newAuthMessageBuilder().setMessageType(com.ucar.protocol.MessageType.SEND).setMethodIndex(3).buildProtobufMessage(confirm);
    }

    public static com.ucar.databus.proto.UCarProto.AuthConfirm parseAuthConfirmMessage(com.ucar.protocol.UCarMessage message) {
        checkAuthMessage(3, message, com.ucar.protocol.MessageType.SEND);
        try {
            return com.ucar.databus.proto.UCarProto.AuthConfirm.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAuthConfirmMessage error: " + e.getMessage());
        }
    }

    public static boolean isAuthRequestMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.AUTH && message.isPbMessage() && message.getMethod() == 1;
    }

    public static boolean isAuthResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.AUTH && message.isPbMessage() && message.getMethod() == 2;
    }

    public static boolean isAuthConfirmMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.AUTH && message.isPbMessage() && message.getMethod() == 3;
    }
}
