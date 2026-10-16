package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarSensorProtocol extends com.ucar.protocol.UCarProtocol {
    static void init() {
        registerMethodIndexNames(com.ucar.protocol.CmdCategory.SENSOR, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarSensorProtocol.1
            {
                put(1, "gps");
                put(2, "lights");
                put(3, "gyro_scope");
                put(4, "acceleration");
                put(5, "oil");
                put(6, "gear_info");
                put(7, "light_sensor_info");
            }
        });
    }

    private static com.ucar.protocol.UCarMessageBuilder newSensorMessageBuilder() {
        return com.ucar.protocol.UCarMessage.newBuilder().setCmdCategory(com.ucar.protocol.CmdCategory.SENSOR);
    }

    private static void checkSensorMessage(int methodIndex, com.ucar.protocol.UCarMessage message) {
        checkMessage(com.ucar.protocol.DataFormat.PB3, com.ucar.protocol.CmdCategory.SENSOR, methodIndex, message);
    }

    public static com.ucar.protocol.UCarMessage createGpsMessage(com.ucar.databus.proto.UCarProto.Gps gpsPb) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(1).buildProtobufMessage(gpsPb));
    }

    public static com.ucar.databus.proto.UCarProto.Gps parseGpsMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(1, message);
        try {
            return com.ucar.databus.proto.UCarProto.Gps.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGpsMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createLightsMessage(com.ucar.databus.proto.UCarProto.Lights lights) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(2).buildProtobufMessage(lights));
    }

    public static com.ucar.databus.proto.UCarProto.Lights parseLightsMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(2, message);
        try {
            return com.ucar.databus.proto.UCarProto.Lights.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseLightsMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGyroScopeMessage(com.ucar.databus.proto.UCarProto.GyroScope gyroScope) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(3).buildProtobufMessage(gyroScope));
    }

    public static com.ucar.databus.proto.UCarProto.GyroScope parseGyroScopeMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(3, message);
        try {
            return com.ucar.databus.proto.UCarProto.GyroScope.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGyroScopeMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAccelerationMessage(com.ucar.databus.proto.UCarProto.Acceleration acceleration) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(4).buildProtobufMessage(acceleration));
    }

    public static com.ucar.databus.proto.UCarProto.Acceleration parseAccelerationMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(4, message);
        try {
            return com.ucar.databus.proto.UCarProto.Acceleration.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAccelerationMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createOilMessage(com.ucar.databus.proto.UCarProto.Oil oil) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(5).buildProtobufMessage(oil));
    }

    public static com.ucar.databus.proto.UCarProto.Oil parseOilMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(5, message);
        try {
            return com.ucar.databus.proto.UCarProto.Oil.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseOilMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGearInfoMessage(com.ucar.databus.proto.UCarProto.GearInfo gearInfo) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(6).buildProtobufMessage(gearInfo));
    }

    public static com.ucar.databus.proto.UCarProto.GearInfo parseGearInfoMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(6, message);
        try {
            return com.ucar.databus.proto.UCarProto.GearInfo.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGearInfoMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createLightSensorInfoMessage(com.ucar.databus.proto.UCarProto.LightSensorInfo lightSensorInfo) {
        return checkSourceDevice(newSensorMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(7).buildProtobufMessage(lightSensorInfo));
    }

    public static com.ucar.databus.proto.UCarProto.LightSensorInfo parseLightSensorInfoMessage(com.ucar.protocol.UCarMessage message) {
        checkSensorMessage(7, message);
        try {
            return com.ucar.databus.proto.UCarProto.LightSensorInfo.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseLightSensorInfoMessage error: " + e.getMessage());
        }
    }

    public static boolean isGpsResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 1;
    }

    public static boolean isLightsResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 2;
    }

    public static boolean isGyroScopeResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 3;
    }

    public static boolean isAccelerationResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 4;
    }

    public static boolean isOilResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 5;
    }

    public static boolean isGearResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 6;
    }

    public static boolean isLightSensorResponseMessage(com.ucar.protocol.UCarMessage message) {
        return message != null && message.getCategory() == com.ucar.protocol.CmdCategory.SENSOR && message.isPbMessage() && message.getMethod() == 7;
    }
}
