package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarControlProtocol extends com.ucar.protocol.UCarProtocol {
    static void init() {
        registerMethodIndexNames(com.ucar.protocol.CmdCategory.CONTROL, new java.util.HashMap<java.lang.Integer, java.lang.String>() { // from class: com.ucar.protocol.UCarControlProtocol.1
            {
                put(1, "heartbeat");
                put(2, "get_port_request");
                put(3, "get_port_response");
                put(4, "notify_car_to_foreground");
                put(5, "notify_car_to_background");
                put(6, "notify_microphone_state");
                put(7, "notify_mirror_state");
                put(8, "notify_audio_player_state");
                put(9, "notify_phone_state");
                put(10, "notify_music_info");
                put(11, "notify_navigation_info");
                put(12, "custom_key_event");
                put(13, "vr_cmd_to_phone");
                put(14, "notify_call_hung_up");
                put(15, "notify_switch_day_or_night");
                put(16, "awaken_voice_assistant");
                put(17, "audio_player_control");
                put(18, "notify_add_camera");
                put(19, "notify_remove_camera");
                put(20, "set_camera_state");
                put(21, "camera_state");
                put(22, "bluetooth_mac_info");
                put(23, "disconnect");
                put(24, "get_ucar_config_request");
                put(25, "get_ucar_config_response");
                put(26, "get_app_list_request");
                put(27, "get_app_list_response");
                put(28, "get_app_detail_info_request");
                put(29, "get_app_detail_info_response");
                put(30, "invoke_app");
                put(31, "app_state_changed");
                put(32, "app_list_changed");
                put(33, "poi_address");
                put(34, "call_info");
                put(35, "pick_up_call");
            }
        });
    }

    private static void checkControlMessage(int methodIndex, com.ucar.protocol.UCarMessage message) {
        checkMessage(com.ucar.protocol.DataFormat.PB3, com.ucar.protocol.CmdCategory.CONTROL, methodIndex, message);
    }

    private static void checkControlMessage(int methodIndex, com.ucar.protocol.UCarMessage message, com.ucar.protocol.MessageType messageType) {
        checkMessage(com.ucar.protocol.DataFormat.PB3, com.ucar.protocol.CmdCategory.CONTROL, methodIndex, message, messageType);
    }

    private static com.ucar.protocol.UCarMessageBuilder newControlMessageBuilder() {
        return com.ucar.protocol.UCarMessage.newBuilder().setCmdCategory(com.ucar.protocol.CmdCategory.CONTROL);
    }

    public static com.ucar.protocol.UCarMessage createHeartbeatMessage(com.ucar.databus.proto.UCarProto.Heartbeat heartbeat) {
        return newControlMessageBuilder().setSourceDevice(getSourceDevice()).setMethodIndex(1).buildProtobufMessage(heartbeat);
    }

    public static com.ucar.protocol.UCarMessage createHeartbeatMessage() {
        com.ucar.databus.proto.UCarProto.Heartbeat heartbeat = com.ucar.databus.proto.UCarProto.Heartbeat.newBuilder().setTimestamp(java.lang.System.currentTimeMillis()).build();
        return newControlMessageBuilder().setSourceDevice(getSourceDevice()).setMethodIndex(1).buildProtobufMessage(heartbeat);
    }

    public static com.ucar.databus.proto.UCarProto.Heartbeat parseHeartbeatMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(1, message);
        try {
            return com.ucar.databus.proto.UCarProto.Heartbeat.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseHeartbeatMessage error: " + e.getMessage());
        }
    }

    public static boolean isHeartbeatMessage(com.ucar.protocol.UCarMessage message) {
        return message.isPbMessage() && message.getCategory() == com.ucar.protocol.CmdCategory.CONTROL && message.getMethod() == 1;
    }

    public static com.ucar.protocol.UCarMessage createGetPortRequestMessage(com.ucar.databus.proto.UCarProto.GetPortRequest getPortRequest) {
        return newControlMessageBuilder().setSourceDevice(getSourceDevice()).setMethodIndex(2).buildProtobufMessage(getPortRequest);
    }

    public static com.ucar.databus.proto.UCarProto.GetPortRequest parseGetPortRequestMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(2, message);
        try {
            return com.ucar.databus.proto.UCarProto.GetPortRequest.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetPortRequestMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetPortResponseMessage(com.ucar.databus.proto.UCarProto.GetPortResponse getPortRequest) {
        return newControlMessageBuilder().setSourceDevice(getSourceDevice()).setMethodIndex(3).buildProtobufMessage(getPortRequest);
    }

    public static com.ucar.databus.proto.UCarProto.GetPortResponse parseGetPortResponseMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(3, message);
        try {
            return com.ucar.databus.proto.UCarProto.GetPortResponse.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetPortResponseMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyCarToForegroundMessage() {
        com.ucar.databus.proto.UCarProto.NotifyCarToForeground startMirrorPb = com.ucar.databus.proto.UCarProto.NotifyCarToForeground.newBuilder().setTimestamp(java.lang.System.currentTimeMillis()).build();
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(4).buildProtobufMessage(startMirrorPb));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyCarToForeground parseNotifyCarToForegroundMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(4, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyCarToForeground.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyHomeToForegroundMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyCarToBackgroundMessage() {
        com.ucar.databus.proto.UCarProto.NotifyCarToBackground startMirrorPb = com.ucar.databus.proto.UCarProto.NotifyCarToBackground.newBuilder().setTimestamp(java.lang.System.currentTimeMillis()).build();
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(5).buildProtobufMessage(startMirrorPb));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyCarToBackground parseNotifyCarToBackgroundMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(5, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyCarToBackground.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyHomeToBackgroundMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyMicrophoneStateMessage(com.ucar.databus.proto.UCarProto.NotifyMicrophoneState microphoneState) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(6).buildProtobufMessage(microphoneState));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyMicrophoneState parseNotifyMicrophoneStateMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(6, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyMicrophoneState.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyMicrophoneStateMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyMirrorStateMessage(com.ucar.databus.proto.UCarProto.NotifyMirrorState microphoneState) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(7).buildProtobufMessage(microphoneState));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyMirrorState parseNotifyMirrorStateMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(7, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyMirrorState.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyMirrorStateMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyAudioPlayerStateMessage(com.ucar.databus.proto.UCarProto.NotifyAudioPlayerState audioPlayerState) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(8).buildProtobufMessage(audioPlayerState));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyAudioPlayerState parseNotifyAudioPlayerStateMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(8, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyAudioPlayerState.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyAudioPlayerStateMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyPhoneStateMessage(com.ucar.databus.proto.UCarProto.NotifyPhoneState phoneState) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(9).buildProtobufMessage(phoneState));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyPhoneState parseNotifyPhoneStateMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(9, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyPhoneState.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyPhoneStateMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyMusicInfoMessage(com.ucar.databus.proto.UCarProto.NotifyMusicInfo musicInfo) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(10).buildProtobufMessage(musicInfo));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyMusicInfo parseNotifyMusicInfoMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(10, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyMusicInfo.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyMusicInfoMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyNavigationInfoMessage(com.ucar.databus.proto.UCarProto.NotifyNavigationInfo navigationInfo) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(11).buildProtobufMessage(navigationInfo));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyNavigationInfo parseNotifyNavigationInfoMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(11, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyNavigationInfo.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyNavigationInfoMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createCustomKeyEventMessage(com.ucar.databus.proto.UCarProto.CustomKeyEvent customKeyEvent) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(12).buildProtobufMessage(customKeyEvent));
    }

    public static com.ucar.databus.proto.UCarProto.CustomKeyEvent parseCustomKeyEventMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(12, message);
        try {
            return com.ucar.databus.proto.UCarProto.CustomKeyEvent.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseCustomKeyEventMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createVRCmdToPhoneMsgMessage(com.ucar.databus.proto.UCarProto.VRCmdToPhone vrCmd) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(13).buildProtobufMessage(vrCmd));
    }

    public static com.ucar.databus.proto.UCarProto.VRCmdToPhone parseVRCmdToPhoneMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(13, message);
        try {
            return com.ucar.databus.proto.UCarProto.VRCmdToPhone.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseVRCmdToPhoneMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyCallHungUpMessage(com.ucar.databus.proto.UCarProto.NotifyCallHungUp callHungUp) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(14).buildProtobufMessage(callHungUp));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyCallHungUp parseNotifyCallHungUpMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(14, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyCallHungUp.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyCallHungUpMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifySwitchDayOrNightMessage(com.ucar.databus.proto.UCarProto.NotifySwitchDayOrNight switchDayOrNight) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(15).buildProtobufMessage(switchDayOrNight));
    }

    public static com.ucar.databus.proto.UCarProto.NotifySwitchDayOrNight parseNotifySwitchDayOrNightMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(15, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifySwitchDayOrNight.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifySwitchDayOrNightMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAwakenVoiceAssistantMessage(com.ucar.databus.proto.UCarProto.AwakenVoiceAssistant assistant) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(16).buildProtobufMessage(assistant));
    }

    public static com.ucar.databus.proto.UCarProto.AwakenVoiceAssistant parseAwakenVoiceAssistantMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(16, message);
        try {
            return com.ucar.databus.proto.UCarProto.AwakenVoiceAssistant.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAwakenVoiceAssistantMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAudioPlayerControlMessage(com.ucar.databus.proto.UCarProto.AudioPlayerControl audioPlayerControl) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(17).buildProtobufMessage(audioPlayerControl));
    }

    public static com.ucar.databus.proto.UCarProto.AudioPlayerControl parseAudioPlayerControl(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(17, message);
        try {
            return com.ucar.databus.proto.UCarProto.AudioPlayerControl.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAudioPlayerControl error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyAddCameraMessage(com.ucar.databus.proto.UCarProto.NotifyAddCamera camera) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(18).buildProtobufMessage(camera));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyAddCamera parseNotifyAddCameraMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(18, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyAddCamera.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyAddCameraMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createNotifyRemoveCameraMessage(com.ucar.databus.proto.UCarProto.NotifyRemoveCamera camera) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(19).buildProtobufMessage(camera));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyRemoveCamera parseNotifyRemoveCameraMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(19, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyRemoveCamera.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyRemoveCameraMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createCameraStateMessage(com.ucar.databus.proto.UCarProto.SetCameraState state) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(20).buildProtobufMessage(state));
    }

    public static com.ucar.databus.proto.UCarProto.SetCameraState parseSetCameraStateMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(20, message);
        try {
            return com.ucar.databus.proto.UCarProto.SetCameraState.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseSetCameraStateMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createCameraStateChangedMessage(com.ucar.databus.proto.UCarProto.NotifyCameraStateChanged state) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(21).buildProtobufMessage(state));
    }

    public static com.ucar.databus.proto.UCarProto.NotifyCameraStateChanged parseNotifyCameraStateChangedMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(21, message);
        try {
            return com.ucar.databus.proto.UCarProto.NotifyCameraStateChanged.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseNotifyMicrophoneStateMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createBluetoothMacMessage(com.ucar.databus.proto.UCarProto.BluetoothMacInfo bluetoothMacInfo) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(22).buildProtobufMessage(bluetoothMacInfo));
    }

    public static com.ucar.databus.proto.UCarProto.BluetoothMacInfo parseBluetoothMacInfo(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(22, message);
        try {
            return com.ucar.databus.proto.UCarProto.BluetoothMacInfo.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseBluetoothMacInfo error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createDisconnectMessage(com.ucar.databus.proto.UCarProto.Disconnect disconnect) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(23).buildProtobufMessage(disconnect));
    }

    public static com.ucar.databus.proto.UCarProto.Disconnect parseDisconnect(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(23, message);
        try {
            return com.ucar.databus.proto.UCarProto.Disconnect.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseDisconnect error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetUCarConfigResponseMessage(com.ucar.databus.proto.UCarProto.GetUCarConfigResponse response, int seqId) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMessageType(com.ucar.protocol.MessageType.RES).setMethodIndex(25).buildProtobufMessage(response).updateSeqId(seqId));
    }

    public static com.ucar.databus.proto.UCarProto.GetUCarConfigResponse parseGetUCarConfigResponseMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(25, message, com.ucar.protocol.MessageType.RES);
        try {
            return com.ucar.databus.proto.UCarProto.GetUCarConfigResponse.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetUCarConfigResponseMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetUCarConfigRequestMessage(com.ucar.databus.proto.UCarProto.GetUCarConfigRequest request) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMessageType(com.ucar.protocol.MessageType.REQ).setMethodIndex(24).buildProtobufMessage(request));
    }

    public static com.ucar.databus.proto.UCarProto.GetUCarConfigRequest parseGetUCarConfigRequestMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(24, message, com.ucar.protocol.MessageType.REQ);
        try {
            return com.ucar.databus.proto.UCarProto.GetUCarConfigRequest.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetUCarConfigRequestMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetAppListResponseMessage(com.ucar.databus.proto.UCarProto.GetAppListResponse response, int seqId) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMessageType(com.ucar.protocol.MessageType.RES).setMethodIndex(27).buildProtobufMessage(response).updateSeqId(seqId));
    }

    public static com.ucar.databus.proto.UCarProto.GetAppListResponse parseGetAppListResponseMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(27, message, com.ucar.protocol.MessageType.RES);
        try {
            return com.ucar.databus.proto.UCarProto.GetAppListResponse.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetAppListResponseMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetAppListRequestMessage(com.ucar.databus.proto.UCarProto.GetAppListRequest request) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMessageType(com.ucar.protocol.MessageType.REQ).setMethodIndex(26).buildProtobufMessage(request));
    }

    public static com.ucar.databus.proto.UCarProto.GetAppListRequest parseGetAppListRequestMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(26, message, com.ucar.protocol.MessageType.REQ);
        try {
            return com.ucar.databus.proto.UCarProto.GetAppListRequest.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetAppListRequestMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetAppDetailInfoResponseMessage(com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse response, int seqId) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMessageType(com.ucar.protocol.MessageType.RES).setMethodIndex(29).buildProtobufMessage(response).updateSeqId(seqId));
    }

    public static com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse parseGetAppDetailInfoResponseMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(29, message, com.ucar.protocol.MessageType.RES);
        try {
            return com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetAppDetailInfoResponseMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createGetAppDetailInfoRequestMessage(com.ucar.databus.proto.UCarProto.GetAppDetailInfoRequest request) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMessageType(com.ucar.protocol.MessageType.REQ).setMethodIndex(28).buildProtobufMessage(request));
    }

    public static com.ucar.databus.proto.UCarProto.GetAppDetailInfoRequest parseGetAppDetailInfoRequestMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(28, message, com.ucar.protocol.MessageType.REQ);
        try {
            return com.ucar.databus.proto.UCarProto.GetAppDetailInfoRequest.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseGetAppDetailInfoRequestMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createInvokeAppMessage(com.ucar.databus.proto.UCarProto.InvokeApp invokeApp) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(30).buildProtobufMessage(invokeApp));
    }

    public static com.ucar.databus.proto.UCarProto.InvokeApp parseInvokeAppMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(30, message, com.ucar.protocol.MessageType.SEND_SYNC);
        try {
            return com.ucar.databus.proto.UCarProto.InvokeApp.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseInvokeAppMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAppStateChangedMessage(com.ucar.databus.proto.UCarProto.AppStateChanged state) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(31).buildProtobufMessage(state));
    }

    public static com.ucar.databus.proto.UCarProto.AppStateChanged parseAppStateChangedMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(31, message, com.ucar.protocol.MessageType.SEND_SYNC);
        try {
            return com.ucar.databus.proto.UCarProto.AppStateChanged.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAppStateChangedMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createAppListChangedMessage(com.ucar.databus.proto.UCarProto.AppListChanged listState) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(32).buildProtobufMessage(listState));
    }

    public static com.ucar.databus.proto.UCarProto.AppListChanged parseAppListChangedMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(32, message, com.ucar.protocol.MessageType.SEND_SYNC);
        try {
            return com.ucar.databus.proto.UCarProto.AppListChanged.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseAppListChangedMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createPOIAddressMessage(com.ucar.databus.proto.UCarProto.POIAddress address) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(33).buildProtobufMessage(address));
    }

    public static com.ucar.databus.proto.UCarProto.POIAddress parsePOIAddressMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(33, message, com.ucar.protocol.MessageType.SEND);
        try {
            return com.ucar.databus.proto.UCarProto.POIAddress.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parsePOIAddressMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createCallInfoMessage(com.ucar.databus.proto.UCarProto.CallInfo callInfo) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.PHONE).setMethodIndex(34).buildProtobufMessage(callInfo));
    }

    public static com.ucar.databus.proto.UCarProto.CallInfo parseCallInfoMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(34, message, com.ucar.protocol.MessageType.SEND);
        try {
            return com.ucar.databus.proto.UCarProto.CallInfo.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parseCallInfoMessage error: " + e.getMessage());
        }
    }

    public static com.ucar.protocol.UCarMessage createPickUpCallMessage(com.ucar.databus.proto.UCarProto.PickUpCall pickUp) {
        return checkSourceDevice(newControlMessageBuilder().setSourceDevice(com.ucar.protocol.SourceDevice.CAR).setMethodIndex(35).buildProtobufMessage(pickUp));
    }

    public static com.ucar.databus.proto.UCarProto.PickUpCall parsePickUpCallMessage(com.ucar.protocol.UCarMessage message) {
        checkControlMessage(35, message, com.ucar.protocol.MessageType.SEND_SYNC);
        try {
            return com.ucar.databus.proto.UCarProto.PickUpCall.parseFrom(message.getBody());
        } catch (com.google.protobuf.InvalidProtocolBufferException e) {
            throw new com.ucar.protocol.ProtocolException("parsePickUpCallMessage error: " + e.getMessage());
        }
    }
}
