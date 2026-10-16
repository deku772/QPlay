package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarRawProtocol extends com.ucar.protocol.UCarProtocol {
    static void init() {
        registerMethodIndexNames(com.ucar.protocol.CmdCategory.AUDIO, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarRawProtocol.1
            {
                put(1, "ip_call");
                put(2, "modem_call");
                put(3, "ai_assistant");
                put(4, "ring");
                put(5, "notification");
                put(6, "tts");
                put(7, "system");
                put(10, "num");
                put(9, "microphone");
                put(0, "undefined");
            }
        });
        registerMethodIndexNames(com.ucar.protocol.CmdCategory.VIDEO, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarRawProtocol.2
            {
                put(3, "camera_preview");
                put(4, "camera_picture");
            }
        });
    }

    public static com.ucar.protocol.UCarMessage createAudioMessage(byte[] audioBytes, com.ucar.databus.proto.UCarProto.AudioType audioType) {
        return com.ucar.protocol.UCarMessage.newBuilder().setDataFormat(com.ucar.protocol.DataFormat.RAW).setCmdCategory(com.ucar.protocol.CmdCategory.AUDIO).setMethodIndex(audioType.getNumber()).setSourceDevice(getSourceDevice()).build(audioBytes);
    }

    public static com.ucar.protocol.UCarMessage obtainAudioMessage(java.nio.ByteBuffer data, com.ucar.databus.proto.UCarProto.AudioType audioType) {
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarMessage.obtain();
        message.getHeader().reuse(data.remaining() + 20, com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.MessageType.SEND, com.ucar.protocol.CmdCategory.AUDIO, audioType.getNumber());
        message.reuseBody(data);
        return message;
    }

    public static byte[] parseAudioMessage(com.ucar.protocol.UCarMessage message) {
        checkMessage(com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.CmdCategory.AUDIO, -1, message);
        return message.getBodyBytes();
    }

    public static com.ucar.databus.proto.UCarProto.AudioType parseAudioType(com.ucar.protocol.UCarMessage message) {
        checkMessage(com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.CmdCategory.AUDIO, -1, message);
        return com.ucar.databus.proto.UCarProto.AudioType.forNumber(message.getMethod());
    }

    public static boolean isAudioMessage(com.ucar.protocol.UCarMessage message) {
        return message.isRawMessage() && message.getCategory() == com.ucar.protocol.CmdCategory.AUDIO;
    }

    public static com.ucar.protocol.UCarMessage createVideoMessage(java.nio.ByteBuffer videoBytes, com.ucar.databus.proto.UCarProto.VideoType videoType, short frameNumber) {
        com.ucar.protocol.UCarMessage msg = com.ucar.protocol.UCarMessage.newBuilder().setDataFormat(com.ucar.protocol.DataFormat.RAW).setCmdCategory(com.ucar.protocol.CmdCategory.VIDEO).setMethodIndex(videoType.getNumber()).setSourceDevice(getSourceDevice()).build(videoBytes);
        msg.getHeader().updateReserved(frameNumber);
        return msg;
    }

    public static com.ucar.protocol.UCarMessage obtainVideoMessage(java.nio.ByteBuffer data, com.ucar.databus.proto.UCarProto.VideoType videoType) {
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarMessage.obtain();
        message.getHeader().reuse(data.remaining() + 20, com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.MessageType.SEND, com.ucar.protocol.CmdCategory.VIDEO, videoType.getNumber());
        message.reuseBody(data);
        return message;
    }

    public static com.ucar.databus.proto.UCarProto.VideoType parseVideoType(com.ucar.protocol.UCarMessage message) {
        checkMessage(com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.CmdCategory.VIDEO, -1, message);
        return com.ucar.databus.proto.UCarProto.VideoType.forNumber(message.getMethod());
    }

    public static byte[] parseVideoMessage(com.ucar.protocol.UCarMessage message) {
        checkMessage(com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.CmdCategory.VIDEO, -1, message);
        return message.getBodyBytes();
    }

    public static boolean isVideoMessage(com.ucar.protocol.UCarMessage message) {
        return message.isRawMessage() && message.getCategory() == com.ucar.protocol.CmdCategory.VIDEO;
    }

    public static short parseHeaderReserved(com.ucar.protocol.UCarMessage message) {
        return message.getReserved();
    }
}
