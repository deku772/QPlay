package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarCertProtocol extends com.ucar.protocol.UCarProtocol {
    static void init() {
        registerMethodIndexNames(com.ucar.protocol.CmdCategory.CERT, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarCertProtocol.1
            {
                put(1, "certificate");
            }
        });
    }

    private static com.ucar.protocol.UCarMessageBuilder newCertMessageBuilder() {
        return com.ucar.protocol.UCarMessage.newBuilder().setSourceDevice(com.ucar.protocol.ProtocolConfig.getSourceDevice()).setCmdCategory(com.ucar.protocol.CmdCategory.CERT);
    }

    public static com.ucar.protocol.UCarMessage createCarCertificateMessage(com.ucar.databus.proto.UCarProto.CarCertificate request) {
        return newCertMessageBuilder().setMethodIndex(1).buildProtobufMessage(request);
    }

    public static boolean isCarCertificateMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.CERT && message.isPbMessage();
    }
}
