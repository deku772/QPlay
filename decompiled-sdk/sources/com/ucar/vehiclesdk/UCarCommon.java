package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarCommon {

    public static class BatteryInfo {
    }

    public enum AudioType {
        STREAM_UNDEFINED(0),
        STREAM_IP_CALL(1),
        STREAM_MODEM_CALL(2),
        STREAM_AI_ASSISTANT(3),
        STREAM_RING(4),
        STREAM_NOTIFICATION(5),
        STREAM_TTS(6),
        STREAM_SYSTEM(7),
        STREAM_CAST_MUSIC(16);

        private static com.ucar.vehiclesdk.UCarCommon.AudioType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.AudioType) obj);
        }

        AudioType(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.AudioType fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.AudioType[] audioTypeArr = values;
                if (i < audioTypeArr.length) {
                    if (audioTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return audioTypeArr[i];
                    }
                } else {
                    return STREAM_UNDEFINED;
                }
            }
        }
    }

    public enum VideoType {
        STREAM_UNDEFINED(0),
        STREAM_CAST_VIDEO(1),
        STREAM_COMMUNICATION(2),
        STREAM_CAMERA_PREVIEW(3),
        STREAM_CAMERA_PICTURE(4);

        private static com.ucar.vehiclesdk.UCarCommon.VideoType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.VideoType) obj);
        }

        VideoType(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.VideoType fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.VideoType[] videoTypeArr = values;
                if (i < videoTypeArr.length) {
                    if (videoTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return videoTypeArr[i];
                    }
                } else {
                    return STREAM_UNDEFINED;
                }
            }
        }
    }

    public static class MusicInfo {
        java.lang.String albumName;
        int appId;
        java.lang.String artistName;
        java.lang.String authorName;
        java.lang.String composerName;
        byte[] cover;
        java.lang.String coverArt;
        boolean isDestroyed;
        boolean isFavorite;
        boolean isPlaying;
        java.lang.String lyrics;
        int playingCurrentTimeMs;
        java.lang.String title;
        long totalTimesMs;
        java.lang.String writerName;

        public MusicInfo(java.lang.String artistName, java.lang.String albumName, java.lang.String coverArt, java.lang.String lyrics, long totalTimesMs, java.lang.String title, java.lang.String authorName, java.lang.String writerName, java.lang.String composerName, int playingCurrentTimeMs, boolean isFavorite, boolean isPlaying) {
            this.artistName = artistName;
            this.albumName = albumName;
            this.coverArt = coverArt;
            this.lyrics = lyrics;
            this.totalTimesMs = totalTimesMs;
            this.title = title;
            this.authorName = authorName;
            this.writerName = writerName;
            this.composerName = composerName;
            this.playingCurrentTimeMs = playingCurrentTimeMs;
            this.isFavorite = isFavorite;
            this.isPlaying = isPlaying;
        }

        public java.lang.String getArtistName() {
            return this.artistName;
        }

        public java.lang.String getAlbumName() {
            return this.albumName;
        }

        public java.lang.String getCoverArt() {
            return this.coverArt;
        }

        public java.lang.String getLyrics() {
            return this.lyrics;
        }

        public long getTotalTimesMs() {
            return this.totalTimesMs;
        }

        public java.lang.String getTitle() {
            return this.title;
        }

        public java.lang.String getAuthorName() {
            return this.authorName;
        }

        public java.lang.String getWriterName() {
            return this.writerName;
        }

        public java.lang.String getComposerName() {
            return this.composerName;
        }

        public int getPlayingCurrentTimeMs() {
            return this.playingCurrentTimeMs;
        }

        public boolean setFavorite(boolean isFavorite) {
            this.isFavorite = isFavorite;
            return isFavorite;
        }

        public boolean isFavorite() {
            return this.isFavorite;
        }

        public boolean isPlaying() {
            return this.isPlaying;
        }

        public byte[] getCover() {
            return this.cover;
        }

        public boolean isDestroyed() {
            return this.isDestroyed;
        }

        public int getAppId() {
            return this.appId;
        }

        public void setLyrics(java.lang.String lyrics) {
            this.lyrics = lyrics;
        }

        public void setPlayingCurrentTimeMs(int playingCurrentTimeMs) {
            this.playingCurrentTimeMs = playingCurrentTimeMs;
        }

        public void setPlaying(boolean playing) {
            this.isPlaying = playing;
        }

        public void setCover(byte[] cover) {
            this.cover = cover;
        }

        public void setDestroyed(boolean destroyed) {
            this.isDestroyed = destroyed;
        }

        public void setAppId(int appId) {
            this.appId = appId;
        }

        public java.lang.String toString() {
            return "Artist: " + this.artistName + ", Album: " + this.albumName + ", Cover: " + this.coverArt + ", Lyrics: " + this.lyrics + ", TotalTimeMs: " + this.totalTimesMs + ", Tile: " + this.title + ", Author: " + this.authorName + ", Writer: " + this.writerName + ", Composer: " + this.composerName + ", CurrentTimeMs: " + this.playingCurrentTimeMs + ", isFavorite: " + this.isFavorite + ", isPlaying: " + this.isPlaying + ", isDestroyed: " + this.isDestroyed + ", id: " + this.appId;
        }
    }

    public static class NavigationInfo {
        byte[] directionIcon;
        java.lang.String distance;
        java.lang.String distanceUnit;
        boolean isNavigating;
        java.lang.String operation;
        java.lang.String title1;
        java.lang.String title2;
        java.lang.String where;

        public NavigationInfo(boolean isNavigating, byte[] directionIcon, java.lang.String distance, java.lang.String distanceUnit, java.lang.String operation, java.lang.String where, java.lang.String title1, java.lang.String title2) {
            this.isNavigating = isNavigating;
            this.directionIcon = directionIcon;
            this.distance = distance;
            this.distanceUnit = distanceUnit;
            this.operation = operation;
            this.where = where;
            this.title1 = title1;
            this.title2 = title2;
        }

        public boolean isNavigating() {
            return this.isNavigating;
        }

        public byte[] getDirectionIcon() {
            return this.directionIcon;
        }

        public java.lang.String getDistance() {
            return this.distance;
        }

        public java.lang.String getDistanceUnit() {
            return this.distanceUnit;
        }

        public java.lang.String getOperation() {
            return this.operation;
        }

        public java.lang.String getWhere() {
            return this.where;
        }

        public java.lang.String getTitle1() {
            return this.title1;
        }

        public java.lang.String getTitle2() {
            return this.title2;
        }

        public java.lang.String toString() {
            return "NavigationInfo{isNavigating: " + this.isNavigating + ", directionIcon: " + java.util.Arrays.toString(this.directionIcon) + ", distance: " + this.distance + ", distanceUnit: " + this.distanceUnit + ", operation: " + this.operation + ", where: " + this.where + ", title1: " + this.title1 + ", title2: " + this.title2 + '}';
        }
    }

    public enum CallState {
        UNKNOWN_STATE(0),
        IDLE(1),
        INCOMING(2),
        DIALING(3),
        ALERTING(4),
        ACTIVE(5),
        HOLDING(6);

        private static com.ucar.vehiclesdk.UCarCommon.CallState[] values = null;
        private final int value;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.CallState) obj);
        }

        CallState(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static com.ucar.vehiclesdk.UCarCommon.CallState fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.CallState[] callStateArr = values;
                if (i < callStateArr.length) {
                    if (callStateArr[i].value != value) {
                        i++;
                    } else {
                        return callStateArr[i];
                    }
                } else {
                    return UNKNOWN_STATE;
                }
            }
        }
    }

    public static class PhoneStateInfo {
        com.ucar.vehiclesdk.UCarCommon.CallState callState = com.ucar.vehiclesdk.UCarCommon.CallState.IDLE;
        boolean isLowPower;
        boolean isOverheat;
        boolean isScreenLocked;
        boolean isUseMicrophone;
        boolean isVoiceAssistantActive;
        boolean isVoipCall;

        public com.ucar.vehiclesdk.UCarCommon.CallState getModemCallState() {
            return this.callState;
        }

        public void setModemCallState(com.ucar.vehiclesdk.UCarCommon.CallState callState) {
            this.callState = callState;
        }

        public boolean isScreenLocked() {
            return this.isScreenLocked;
        }

        public void setScreenLocked(boolean screenLocked) {
            this.isScreenLocked = screenLocked;
        }

        public boolean isVoipCall() {
            return this.isVoipCall;
        }

        public void setVoipCall(boolean voipCall) {
            this.isVoipCall = voipCall;
        }

        public boolean isUseMicrophone() {
            return this.isUseMicrophone;
        }

        public void setUseMicrophone(boolean isUse) {
            this.isUseMicrophone = isUse;
        }

        public boolean isVoiceAssistantActive() {
            return this.isVoiceAssistantActive;
        }

        public void setVoiceAssistantActive(boolean isActive) {
            this.isVoiceAssistantActive = isActive;
        }

        public boolean isLowPower() {
            return this.isLowPower;
        }

        public void setLowPower(boolean lowPower) {
            this.isLowPower = lowPower;
        }

        public boolean isOverheat() {
            return this.isOverheat;
        }

        public void setOverheat(boolean overheat) {
            this.isOverheat = overheat;
        }

        public java.lang.String toString() {
            return "call state: " + this.callState + ", isScreenLocked: " + this.isScreenLocked + ", isWechatQq: " + this.isVoipCall + ", isUseMicrophone: " + this.isUseMicrophone + ", isVoiceAssistantActive: " + this.isVoiceAssistantActive + ", isLowPower: " + this.isLowPower + ", isOverheat: " + this.isOverheat;
        }
    }

    public static class GPSInfo {
        double altitude;
        int antennaState;
        int heading;
        double latitude;
        double longitude;
        int pDop;
        int satsUsed;
        int satsVisible;
        int speed;
        long timeStamp;

        public GPSInfo(double altitude, double latitude, double longitude, int antennaState, int pDop, int speed, int heading, int satsUsed, int satsVisible, long timeStamp) {
            this.altitude = altitude;
            this.latitude = latitude;
            this.longitude = longitude;
            this.antennaState = antennaState;
            this.pDop = pDop;
            this.speed = speed;
            this.heading = heading;
            this.satsUsed = satsUsed;
            this.satsVisible = satsVisible;
            this.timeStamp = timeStamp;
        }

        public double getAltitude() {
            return this.altitude;
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public int getAntennaState() {
            return this.antennaState;
        }

        public int getpDop() {
            return this.pDop;
        }

        public int getSpeed() {
            return this.speed;
        }

        public int getHeading() {
            return this.heading;
        }

        public int getSatsUsed() {
            return this.satsUsed;
        }

        public int getSatsVisible() {
            return this.satsVisible;
        }

        public long getTimeStamp() {
            return this.timeStamp;
        }
    }

    public static class LightsInfo {
        boolean backupLampOn;
        boolean clearanceLampOn;
        boolean highBeamOn;
        boolean lowBeamOn;
        boolean stopLampOn;

        public LightsInfo(boolean lowBeamOn, boolean highBeamOn, boolean clearanceLampOn, boolean backupLampOn, boolean stopLampOn) {
            this.lowBeamOn = lowBeamOn;
            this.highBeamOn = highBeamOn;
            this.clearanceLampOn = clearanceLampOn;
            this.backupLampOn = backupLampOn;
            this.stopLampOn = stopLampOn;
        }

        public boolean isLowBeamOn() {
            return this.lowBeamOn;
        }

        public boolean isHighBeamOn() {
            return this.highBeamOn;
        }

        public boolean isClearanceLampOn() {
            return this.clearanceLampOn;
        }

        public boolean isBackupLampOn() {
            return this.backupLampOn;
        }

        public boolean isStopLampOn() {
            return this.stopLampOn;
        }
    }

    public static class GyroscopeInfo {
        int gyroType;
        double legyroX;
        double legyroY;
        double legyroZ;
        long timeStamp;

        public GyroscopeInfo(int gyroType, double legyroX, double legyroY, double legyroZ, long timeStamp) {
            this.gyroType = gyroType;
            this.legyroX = legyroX;
            this.legyroY = legyroY;
            this.legyroZ = legyroZ;
            this.timeStamp = timeStamp;
        }

        public int getGyroType() {
            return this.gyroType;
        }

        public double getLegyroX() {
            return this.legyroX;
        }

        public double getLegyroY() {
            return this.legyroY;
        }

        public double getLegyroZ() {
            return this.legyroZ;
        }

        public long getTimeStamp() {
            return this.timeStamp;
        }
    }

    public static class AccelerationInfo {
        double accX;
        double accY;
        double accZ;
        long timeStamp;

        public AccelerationInfo(double accX, double accY, double accZ, long timeStamp) {
            this.accX = accX;
            this.accY = accY;
            this.accZ = accZ;
            this.timeStamp = timeStamp;
        }

        public double getAccX() {
            return this.accX;
        }

        public double getAccY() {
            return this.accY;
        }

        public double getAccZ() {
            return this.accZ;
        }

        public long getTimeStamp() {
            return this.timeStamp;
        }
    }

    public static class OilInfo {
        int currentFuel;
        int maxFuel;
        int minFuel;

        public OilInfo(int maxFuel, int minFuel, int currentFuel) {
            this.maxFuel = maxFuel;
            this.minFuel = minFuel;
            this.currentFuel = currentFuel;
        }

        public int getMaxFuel() {
            return this.maxFuel;
        }

        public int getMinFuel() {
            return this.minFuel;
        }

        public int getCurrentFuel() {
            return this.currentFuel;
        }
    }

    public enum GearState {
        GEAR_UNKNOWN(0),
        GEAR_PARK(1),
        GEAR_DRIVE(2),
        GEAR_REVERSE(3),
        GEAR_NEUTRAL(4);

        private static com.ucar.vehiclesdk.UCarCommon.GearState[] values = null;
        private final int value;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.GearState) obj);
        }

        GearState(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }

        public static com.ucar.vehiclesdk.UCarCommon.GearState fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.GearState[] gearStateArr = values;
                if (i < gearStateArr.length) {
                    if (gearStateArr[i].value != value) {
                        i++;
                    } else {
                        return gearStateArr[i];
                    }
                } else {
                    return GEAR_UNKNOWN;
                }
            }
        }
    }

    public static class GearStateInfo {
        int currentSpeed;
        com.ucar.vehiclesdk.UCarCommon.GearState gearState;

        public GearStateInfo(com.ucar.vehiclesdk.UCarCommon.GearState gearState, int currentSpeed) {
            this.gearState = gearState;
            this.currentSpeed = currentSpeed;
        }

        public com.ucar.vehiclesdk.UCarCommon.GearState getGearState() {
            com.ucar.vehiclesdk.UCarCommon.GearState gearState = this.gearState;
            if (gearState != null) {
                return gearState;
            }
            return com.ucar.vehiclesdk.UCarCommon.GearState.GEAR_UNKNOWN;
        }

        public int getCurrentSpeed() {
            return this.currentSpeed;
        }
    }

    public static class LightSensorInfo {
        double currentLux;
        double maxLux;
        double minLux;

        public LightSensorInfo(double maxLux, double minLux, double currentLux) {
            this.maxLux = maxLux;
            this.minLux = minLux;
            this.currentLux = currentLux;
        }

        public double getMaxLux() {
            return this.maxLux;
        }

        public double getMinLux() {
            return this.minLux;
        }

        public double getCurrentLux() {
            return this.currentLux;
        }
    }

    public enum KeyCodeType {
        KEY_CODE_UNDEFINED(0),
        KEY_CODE_BACK(4),
        KEY_CODE_CALL(5),
        KEY_CODE_ENDCALL(6),
        KEY_CODE_NUM_0(7),
        KEY_CODE_NUM_1(8),
        KEY_CODE_NUM_2(9),
        KEY_CODE_NUM_3(10),
        KEY_CODE_NUM_4(11),
        KEY_CODE_NUM_5(12),
        KEY_CODE_NUM_6(13),
        KEY_CODE_NUM_7(14),
        KEY_CODE_NUM_8(15),
        KEY_CODE_NUM_9(16),
        KEY_CODE_DPAD_UP(19),
        KEY_CODE_DPAD_DOWN(20),
        KEY_CODE_DPAD_LEFT(21),
        KEY_CODE_DPAD_RIGHT(22),
        KEY_CODE_DPAD_CENTER(23),
        KEY_CODE_ENTER(66),
        KEY_CODE_MEDIA_NEXT(87),
        KEY_CODE_MEDIA_PREVIOUS(88),
        KEY_CODE_MIC_MUTE(91),
        KEY_CODE_PAGE_UP(92),
        KEY_CODE_PAGE_DOWN(93),
        KEY_CODE_MEDIA_PLAY(126),
        KEY_CODE_MEDIA_PAUSE(127),
        KEY_CODE_VOLUME_MUTE(164),
        KEY_CODE_ANDROID_DIVIDE_MARK(7936),
        KEY_CODE_MAIN(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_MAIN_VALUE),
        KEY_CODE_TEL(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_TEL_VALUE),
        KEY_CODE_NAVI(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_NAVI_VALUE),
        KEY_CODE_MEDIA(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_MEDIA_VALUE),
        KEY_CODE_VR_START(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_VR_START_VALUE),
        KEY_CODE_VR_STOP(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_VR_STOP_VALUE),
        KEY_CODE_NAVI_QUIT(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_NAVI_QUIT_VALUE),
        KEY_CODE_NEXT_FOCUS(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_NEXT_FOCUS_VALUE),
        KEY_CODE_PRE_FOCUS(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_PRE_FOCUS_VALUE),
        KEY_CODE_IN_FOCUS(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_IN_FOCUS_VALUE),
        KEY_CODE_OUT_FOCUS(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_OUT_FOCUS_VALUE),
        KEY_CODE_MEDIA_FAVOR(com.ucar.databus.proto.UCarProto.CustomKeyEvent.KeyCode.KEY_CODE_MEDIA_FAVOR_VALUE);

        private static com.ucar.vehiclesdk.UCarCommon.KeyCodeType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.KeyCodeType) obj);
        }

        KeyCodeType(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.KeyCodeType fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.KeyCodeType[] keyCodeTypeArr = values;
                if (i < keyCodeTypeArr.length) {
                    if (keyCodeTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return keyCodeTypeArr[i];
                    }
                } else {
                    return KEY_CODE_UNDEFINED;
                }
            }
        }
    }

    public enum KeyEventActionType {
        KEY_EVENT_ACTION_UNDEFINED(-1),
        KEY_EVENT_ACTION_DOWN(0),
        KEY_EVENT_ACTION_UP(1),
        KEY_EVENT_ACTION_PRESS(2);

        private static com.ucar.vehiclesdk.UCarCommon.KeyEventActionType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.KeyEventActionType) obj);
        }

        KeyEventActionType(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.KeyEventActionType fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.KeyEventActionType[] keyEventActionTypeArr = values;
                if (i < keyEventActionTypeArr.length) {
                    if (keyEventActionTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return keyEventActionTypeArr[i];
                    }
                } else {
                    return KEY_EVENT_ACTION_UNDEFINED;
                }
            }
        }
    }

    public enum VRCmdType {
        VR_CMD_UNDEFINED(0),
        VR_CMD_MUSIC_PRE(1),
        VR_CMD_MUSIC_NEXT(2),
        VR_CMD_MUSIC_PAUSE(3),
        VR_CMD_MUSIC_PLAY(4),
        VR_CMD_CALL(5),
        VR_CMD_ENDCALL(6),
        VR_CMD_TEL(7),
        VR_CMD_MAP(8),
        VR_CMD_MUSIC(9),
        VR_CMD_VR_START(10),
        VR_CMD_VR_STOP(11),
        VR_CMD_NAVI_QUIT(12),
        VR_CMD_NAVI_HOME(13),
        VR_CMD_NAVI_COMPANY(14),
        VR_CMD_BACK_HOMEPAGE(15);

        private static com.ucar.vehiclesdk.UCarCommon.VRCmdType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.VRCmdType) obj);
        }

        VRCmdType(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.VRCmdType fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.VRCmdType[] vRCmdTypeArr = values;
                if (i < vRCmdTypeArr.length) {
                    if (vRCmdTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return vRCmdTypeArr[i];
                    }
                } else {
                    return VR_CMD_UNDEFINED;
                }
            }
        }
    }

    public enum DayNightMode {
        UNKNOWN_MODE(0),
        DAY_MODE(1),
        NIGHT_MODE(2);

        private static com.ucar.vehiclesdk.UCarCommon.DayNightMode[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.DayNightMode) obj);
        }

        DayNightMode(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.DayNightMode fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.DayNightMode[] dayNightModeArr = values;
                if (i < dayNightModeArr.length) {
                    if (dayNightModeArr[i].mValue != value) {
                        i++;
                    } else {
                        return dayNightModeArr[i];
                    }
                } else {
                    return UNKNOWN_MODE;
                }
            }
        }
    }

    public enum LensFacing {
        LENS_FACING_FRONT(0),
        LENS_FACING_BACK(1),
        LENS_FACING_EXTERNAL(2);

        private static com.ucar.vehiclesdk.UCarCommon.LensFacing[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.LensFacing) obj);
        }

        LensFacing(int lensFacing) {
            this.mValue = lensFacing;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.LensFacing fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.LensFacing[] lensFacingArr = values;
                if (i < lensFacingArr.length) {
                    if (lensFacingArr[i].mValue != value) {
                        i++;
                    } else {
                        return lensFacingArr[i];
                    }
                } else {
                    return LENS_FACING_FRONT;
                }
            }
        }
    }

    public enum Orientation {
        ORIENTATION_UNKNOWN(-1),
        ORIENTATION_0(0),
        ORIENTATION_90(90),
        ORIENTATION_180(com.ucar.databus.proto.UCarProto.Orientation.ORIENTATION_180_VALUE),
        ORIENTATION_270(com.ucar.databus.proto.UCarProto.Orientation.ORIENTATION_270_VALUE);

        private static com.ucar.vehiclesdk.UCarCommon.Orientation[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.Orientation) obj);
        }

        Orientation(int orientation) {
            this.mValue = orientation;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.Orientation fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.Orientation[] orientationArr = values;
                if (i < orientationArr.length) {
                    if (orientationArr[i].mValue != value) {
                        i++;
                    } else {
                        return orientationArr[i];
                    }
                } else {
                    return ORIENTATION_UNKNOWN;
                }
            }
        }
    }

    public enum CameraAction {
        CAMERA_OPEN(0),
        CAMERA_CAPTURE(1),
        CAMERA_CLOSE(2),
        CAMERA_UNDEFINE(3);

        private int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.CameraAction) obj);
        }

        CameraAction(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.CameraAction fromInt(int value) {
            if (value == 0) {
                com.ucar.vehiclesdk.UCarCommon.CameraAction action = CAMERA_OPEN;
                return action;
            }
            if (value == 1) {
                com.ucar.vehiclesdk.UCarCommon.CameraAction action2 = CAMERA_CAPTURE;
                return action2;
            }
            if (value == 2) {
                com.ucar.vehiclesdk.UCarCommon.CameraAction action3 = CAMERA_CLOSE;
                return action3;
            }
            com.ucar.vehiclesdk.UCarCommon.CameraAction action4 = CAMERA_UNDEFINE;
            return action4;
        }
    }

    public static class CameraActionArgs {
        java.lang.String cameraId;
        android.util.Range<java.lang.Integer> fpsRange;
        android.util.Size size;

        public CameraActionArgs(java.lang.String id, android.util.Range<java.lang.Integer> fpsRange, android.util.Size size) {
            this.cameraId = id;
            this.fpsRange = fpsRange;
            this.size = size;
        }

        public java.lang.String getCameraId() {
            return this.cameraId;
        }

        public android.util.Range<java.lang.Integer> getFpsRange() {
            return this.fpsRange;
        }

        public android.util.Size getPictureSize() {
            return this.size;
        }
    }

    public static class CameraInfo {
        java.lang.String cameraId;
        android.util.Range<java.lang.Integer>[] fpsRanges;
        com.ucar.vehiclesdk.UCarCommon.LensFacing lensFacing;
        java.lang.String name;
        com.ucar.vehiclesdk.UCarCommon.Orientation orientation;
        android.util.Size[] supportedSizes;

        public CameraInfo(java.lang.String cameraId, java.lang.String name, com.ucar.vehiclesdk.UCarCommon.LensFacing facing) {
            this(cameraId, name, facing, com.ucar.vehiclesdk.UCarCommon.Orientation.ORIENTATION_UNKNOWN, null, null);
        }

        public CameraInfo(java.lang.String cameraId, java.lang.String name, com.ucar.vehiclesdk.UCarCommon.LensFacing facing, com.ucar.vehiclesdk.UCarCommon.Orientation orientation, android.util.Size[] supportedSizes, android.util.Range<java.lang.Integer>[] fpsRanges) {
            this.cameraId = cameraId;
            this.name = name;
            this.lensFacing = facing;
            this.orientation = orientation;
            this.supportedSizes = supportedSizes;
            this.fpsRanges = fpsRanges;
        }

        public java.lang.String getId() {
            return this.cameraId;
        }

        public java.lang.String getName() {
            return this.name;
        }

        public com.ucar.vehiclesdk.UCarCommon.LensFacing getLensFacing() {
            return this.lensFacing;
        }

        public com.ucar.vehiclesdk.UCarCommon.Orientation getOrientation() {
            return this.orientation;
        }

        public android.util.Size[] getSupportedSizes() {
            return this.supportedSizes;
        }

        public android.util.Range<java.lang.Integer>[] getFpsRanges() {
            return this.fpsRanges;
        }
    }

    public enum CameraState {
        CAMERA_STATE_OPENED(0),
        CAMERA_STATE_CLOSED(1),
        CAMERA_STATE_ERROR(2),
        CAMERA_STATE_PREEMPTED(3),
        CAMERA_STATE_NO_PERMISSION(4),
        CAMERA_STATE_BUSY(5),
        CAMERA_STATE_UNDEFINE(6);

        private int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.CameraState) obj);
        }

        CameraState(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.CameraState fromInt(int value) {
            if (value == 0) {
                com.ucar.vehiclesdk.UCarCommon.CameraState state = CAMERA_STATE_OPENED;
                return state;
            }
            if (value == 1) {
                com.ucar.vehiclesdk.UCarCommon.CameraState state2 = CAMERA_STATE_CLOSED;
                return state2;
            }
            if (value == 2) {
                com.ucar.vehiclesdk.UCarCommon.CameraState state3 = CAMERA_STATE_ERROR;
                return state3;
            }
            if (value == 3) {
                com.ucar.vehiclesdk.UCarCommon.CameraState state4 = CAMERA_STATE_PREEMPTED;
                return state4;
            }
            if (value == 4) {
                com.ucar.vehiclesdk.UCarCommon.CameraState state5 = CAMERA_STATE_NO_PERMISSION;
                return state5;
            }
            if (value == 5) {
                com.ucar.vehiclesdk.UCarCommon.CameraState state6 = CAMERA_STATE_BUSY;
                return state6;
            }
            com.ucar.vehiclesdk.UCarCommon.CameraState state7 = CAMERA_STATE_UNDEFINE;
            return state7;
        }
    }

    public static class BluetoothMacInfo {
        java.lang.String bluetoothMac;
        com.ucar.vehiclesdk.UCarCommon.OPType opType;

        public BluetoothMacInfo(com.ucar.vehiclesdk.UCarCommon.OPType opType, java.lang.String bluetoothMac) {
            this.opType = opType;
            this.bluetoothMac = bluetoothMac;
        }

        public com.ucar.vehiclesdk.UCarCommon.OPType getOpType() {
            return this.opType;
        }

        public void setOpType(com.ucar.vehiclesdk.UCarCommon.OPType opType) {
            this.opType = opType;
        }

        public java.lang.String getBluetoothMac() {
            return this.bluetoothMac;
        }

        public void setBluetoothMac(java.lang.String bluetoothMac) {
            this.bluetoothMac = bluetoothMac;
        }
    }

    public enum OPType {
        OP_ADD(0),
        OP_DELETE(1);

        private static com.ucar.vehiclesdk.UCarCommon.OPType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.OPType) obj);
        }

        OPType(int opType) {
            this.mValue = opType;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.OPType fromType(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.OPType[] oPTypeArr = values;
                if (i < oPTypeArr.length) {
                    if (oPTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return oPTypeArr[i];
                    }
                } else {
                    return OP_ADD;
                }
            }
        }
    }

    public static class AudioFormat {
        public static final java.lang.String MIME_TYPE_PCM = "audio/pcm";
        int channelConfig;
        int encodingFormat;
        java.lang.String mimeType;
        int sampleRate;

        public AudioFormat(java.lang.String mimeType, int encodingFormat, int sampleRate, int channelConfig) {
            this.mimeType = mimeType;
            this.sampleRate = sampleRate;
            this.channelConfig = channelConfig;
            this.encodingFormat = encodingFormat;
        }

        public java.lang.String getMimeType() {
            return this.mimeType;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }

        public int getChannelConfig() {
            return this.channelConfig;
        }

        public int getEncodingFormat() {
            return this.encodingFormat;
        }

        public java.lang.String toString() {
            return "AudioFormat{mimeType='" + this.mimeType + "', sampleRate=" + this.sampleRate + ", channelConfig=" + this.channelConfig + ", encodingFormat=" + this.encodingFormat + '}';
        }
    }

    public enum AppCategory {
        MAP,
        MEDIA,
        VIDEO,
        IM,
        NEWS,
        GAME,
        SHOPPING,
        TRAVEL,
        FINANCIAL,
        MEETING,
        TOOL,
        OFFICE,
        EDUCATION,
        HEALTHY,
        SYSTEM,
        LIFE,
        SMART_SERVICE,
        OTHER;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.AppCategory) obj);
        }
    }

    public static class AppGeneralInfo {
        int appId;
        com.ucar.vehiclesdk.UCarCommon.AppCategory category;
        java.lang.String label;

        public AppGeneralInfo(int appId, java.lang.String label, com.ucar.vehiclesdk.UCarCommon.AppCategory category) {
            this.appId = appId;
            this.label = label;
            this.category = category;
        }

        public int getAppId() {
            return this.appId;
        }

        public java.lang.String getLabel() {
            return this.label;
        }

        public com.ucar.vehiclesdk.UCarCommon.AppCategory getCategory() {
            return this.category;
        }

        public java.lang.String toString() {
            return "AppGeneralInfo{appId=" + this.appId + ", label='" + this.label + "', category=" + this.category + '}';
        }
    }

    public static class AppDetailInfo {
        com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo generaIInfo;
        byte[] icon;
        java.lang.String packageName;

        public AppDetailInfo(com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo generaIInfo, java.lang.String packageName, byte[] icon) {
            this.generaIInfo = generaIInfo;
            this.packageName = packageName;
            this.icon = icon;
        }

        public com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo getGeneraIInfo() {
            return this.generaIInfo;
        }

        public java.lang.String getPackageName() {
            return this.packageName;
        }

        public byte[] getIcon() {
            return this.icon;
        }

        public java.lang.String toString() {
            return "AppDetailInfo{generaIInfo=" + this.generaIInfo + ", packageName='" + this.packageName + "', icon length=" + this.icon.length + '}';
        }
    }

    public enum AppListState {
        INSTALLED,
        REMOVED,
        UPDATED,
        REORDERED;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.AppListState) obj);
        }
    }

    public enum AppState {
        STARTED,
        STOPPED,
        PAUSED,
        RESUMED,
        DESTROYED;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.AppState) obj);
        }
    }

    public enum CoordinateType {
        WGS84(0),
        GCJ02(1),
        BD09(2);

        private static com.ucar.vehiclesdk.UCarCommon.CoordinateType[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.UCarCommon.CoordinateType) obj);
        }

        CoordinateType(int opType) {
            this.mValue = opType;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.UCarCommon.CoordinateType fromType(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.UCarCommon.CoordinateType[] coordinateTypeArr = values;
                if (i < coordinateTypeArr.length) {
                    if (coordinateTypeArr[i].mValue != value) {
                        i++;
                    } else {
                        return coordinateTypeArr[i];
                    }
                } else {
                    return null;
                }
            }
        }
    }

    public static class POIDetailInfo {
        double altitude = 0.0d;
        double latitude;
        double longitude;
        com.ucar.vehiclesdk.UCarCommon.CoordinateType type;

        public POIDetailInfo(com.ucar.vehiclesdk.UCarCommon.CoordinateType type, double latitude, double longitude) {
            this.latitude = 0.0d;
            this.longitude = 0.0d;
            this.type = type;
            this.latitude = latitude;
            this.longitude = longitude;
        }

        public void setAltitude(double altitude) {
            this.altitude = altitude;
        }

        public com.ucar.vehiclesdk.UCarCommon.CoordinateType getType() {
            return this.type;
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public double getAltitude() {
            return this.altitude;
        }

        public java.lang.String toString() {
            return "POIDetailInfo{type=" + this.type + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", altitude=" + this.altitude + '}';
        }
    }

    public static class CallInfo {
        com.ucar.vehiclesdk.UCarCommon.CallState callState;
        int connectedTime;
        int inCallAppId;
        boolean isIPCall;
        boolean isNeedShowFloatingWindow;
        java.lang.String name;
        java.lang.String number;

        public CallInfo(com.ucar.vehiclesdk.UCarCommon.CallState callState, java.lang.String number, java.lang.String name, boolean isIPCall, int connectedTime, boolean isNeedShowFloatingWindow, int inCallAppId) {
            this.callState = callState;
            this.number = number;
            this.name = name;
            this.isIPCall = isIPCall;
            this.connectedTime = connectedTime;
            this.isNeedShowFloatingWindow = isNeedShowFloatingWindow;
            this.inCallAppId = inCallAppId;
        }

        public com.ucar.vehiclesdk.UCarCommon.CallState getCallState() {
            return this.callState;
        }

        public void setCallState(com.ucar.vehiclesdk.UCarCommon.CallState callState) {
            this.callState = callState;
        }

        public java.lang.String getNumber() {
            return this.number;
        }

        public void setNumber(java.lang.String number) {
            this.number = number;
        }

        public java.lang.String getName() {
            return this.name;
        }

        public void setName(java.lang.String name) {
            this.name = name;
        }

        public boolean isIPCall() {
            return this.isIPCall;
        }

        public void setIPCall(boolean IPCall) {
            this.isIPCall = IPCall;
        }

        public int getConnectedTime() {
            return this.connectedTime;
        }

        public void setConnectedTime(int connectedTime) {
            this.connectedTime = connectedTime;
        }

        public boolean isNeedShowFloatingWindow() {
            return this.isNeedShowFloatingWindow;
        }

        public void setNeedShowFloatingWindow(boolean needShowFloatingWindow) {
            this.isNeedShowFloatingWindow = needShowFloatingWindow;
        }

        public int getInCallAppId() {
            return this.inCallAppId;
        }

        public void setInCallAppId(int inCallAppId) {
            this.inCallAppId = inCallAppId;
        }

        public java.lang.String toString() {
            return "CallInfo{callState=" + this.callState + ", number='" + this.number + "', name='" + this.name + "', isIPCall=" + this.isIPCall + ", connectedTime=" + this.connectedTime + ", isNeedShowFloatingWindow=" + this.isNeedShowFloatingWindow + ", inCallAppId=" + this.inCallAppId + '}';
        }
    }

    public static class POIAddress {
        java.lang.String address = null;
        com.ucar.vehiclesdk.UCarCommon.POIDetailInfo detailInfo = null;
        java.lang.String name;

        public POIAddress(java.lang.String name) {
            this.name = null;
            this.name = name;
        }

        public java.lang.String getAddress() {
            return this.address;
        }

        public void setAddress(java.lang.String address) {
            this.address = address;
        }

        public java.lang.String getName() {
            return this.name;
        }

        public void setDetailInfo(com.ucar.vehiclesdk.UCarCommon.POIDetailInfo detailInfo) {
            this.detailInfo = detailInfo;
        }

        public com.ucar.vehiclesdk.UCarCommon.POIDetailInfo getDetailInfo() {
            return this.detailInfo;
        }

        public java.lang.String toString() {
            return "POIAddress{address='" + this.address + "', name='" + this.name + "', detailInfo=" + this.detailInfo + '}';
        }
    }

    public static class WorkMode {
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode APP_FULLSCREEN_CAST;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode APP_WINDOW_CAST;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode CARD_CAST;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode DATA_TRANSFER;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode FILE_TRANSFER;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode MULTI_DEVICE_CONNECT;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode MULTI_SCREEN_CAST;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode NONE;
        public static final com.ucar.vehiclesdk.UCarCommon.WorkMode NORMAL_CAST;
        private static final com.ucar.vehiclesdk.UCarCommon.WorkMode[] sSelectWorkModes;
        private final com.ucar.protocol.UCarWorkMode mWorkMode;

        static {
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode = new com.ucar.vehiclesdk.UCarCommon.WorkMode(0);
            NONE = workMode;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode2 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(1);
            NORMAL_CAST = workMode2;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode3 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(2);
            DATA_TRANSFER = workMode3;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode4 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(4);
            APP_FULLSCREEN_CAST = workMode4;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode5 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(8);
            APP_WINDOW_CAST = workMode5;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode6 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(16);
            CARD_CAST = workMode6;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode7 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(32);
            FILE_TRANSFER = workMode7;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode8 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(64);
            MULTI_SCREEN_CAST = workMode8;
            com.ucar.vehiclesdk.UCarCommon.WorkMode workMode9 = new com.ucar.vehiclesdk.UCarCommon.WorkMode(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT);
            MULTI_DEVICE_CONNECT = workMode9;
            sSelectWorkModes = new com.ucar.vehiclesdk.UCarCommon.WorkMode[]{workMode, workMode2, workMode3, workMode4, workMode5, workMode6, workMode7, workMode8, workMode9};
        }

        WorkMode(int workMode) {
            this.mWorkMode = com.ucar.protocol.UCarWorkMode.fromInt(workMode);
        }

        WorkMode(com.ucar.protocol.UCarWorkMode workMode) {
            this.mWorkMode = workMode;
        }

        static com.ucar.vehiclesdk.UCarCommon.WorkMode fromInt(int value) {
            for (com.ucar.vehiclesdk.UCarCommon.WorkMode m : sSelectWorkModes) {
                if (m.toInt() == value) {
                    return m;
                }
            }
            return new com.ucar.vehiclesdk.UCarCommon.WorkMode(value);
        }

        static boolean isValidSelect(com.ucar.vehiclesdk.UCarCommon.WorkMode workMode) {
            for (com.ucar.vehiclesdk.UCarCommon.WorkMode m : sSelectWorkModes) {
                if (m.toInt() == workMode.toInt()) {
                    return true;
                }
            }
            return false;
        }

        public int toInt() {
            return this.mWorkMode.toInt();
        }

        public boolean isSupportNormalCast() {
            return this.mWorkMode.isSupportNormalCast();
        }

        public boolean isSupportDataTransfer() {
            return this.mWorkMode.isSupportDataTransfer();
        }

        public boolean isSupportAppFullScreenCast() {
            return this.mWorkMode.isSupportAppFullScreenCast();
        }

        public boolean isSupportAppWindowCast() {
            return this.mWorkMode.isSupportAppWindowCast();
        }

        public boolean isSupportCardMode() {
            return this.mWorkMode.isSupportCardMode();
        }

        public boolean isSupportFileTransfer() {
            return this.mWorkMode.isSupportFileTransfer();
        }

        public boolean isSupportMultiScreenCast() {
            return this.mWorkMode.isSupportMultiScreenCast();
        }

        public boolean isSupportMultiDeviceConnect() {
            return this.mWorkMode.isSupportMultiDeviceConnect();
        }

        public static class Builder {
            private final com.ucar.protocol.UCarWorkMode mWorkMode = com.ucar.protocol.UCarWorkMode.fromInt(1);

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportNormalCast(boolean support) {
                this.mWorkMode.setSupportNormalCast(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportDataTransfer(boolean support) {
                this.mWorkMode.setSupportDataTransfer(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportAppFullScreenCast(boolean support) {
                this.mWorkMode.setSupportAppFullScreenCast(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportAppWindowCast(boolean support) {
                this.mWorkMode.setSupportAppWindowCast(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportCardMode(boolean support) {
                this.mWorkMode.setSupportCardMode(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportFileTransfer(boolean support) {
                this.mWorkMode.setSupportFileTransfer(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportMultiScreenCast(boolean support) {
                this.mWorkMode.setSupportMultiScreenCast(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode.Builder setSupportMultiDeviceConnect(boolean support) {
                this.mWorkMode.setSupportMultiDeviceConnect(support);
                return this;
            }

            public com.ucar.vehiclesdk.UCarCommon.WorkMode build() {
                return new com.ucar.vehiclesdk.UCarCommon.WorkMode(this.mWorkMode);
            }
        }
    }

    public static class MobileDevice {
        private final int mConnectType;
        private final java.lang.String mId;
        private final java.lang.String mModel;
        private final byte[] mProductIcon;
        private final java.lang.String mProductIconName;
        private final java.lang.String mProductName;

        MobileDevice(java.lang.String id, java.lang.String productName, java.lang.String iconName, byte[] productIcon, java.lang.String model, int connectType) {
            this.mId = id;
            this.mProductName = productName;
            this.mProductIconName = iconName;
            this.mProductIcon = productIcon;
            this.mModel = model;
            this.mConnectType = connectType;
        }

        public java.lang.String getId() {
            return this.mId;
        }

        public java.lang.String getProductIconName() {
            return this.mProductIconName;
        }

        public java.lang.String getProductName() {
            return this.mProductName;
        }

        public byte[] getProductIcon() {
            return this.mProductIcon;
        }

        public java.lang.String getModel() {
            return this.mModel;
        }

        public int getConnectType() {
            return this.mConnectType;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sbAppend = new java.lang.StringBuilder().append("MobileDevice{id='").append(this.mId).append('\'').append(", productName='").append(this.mProductName).append('\'').append(", productIconName='").append(this.mProductIconName).append('\'').append(", productIcon='");
            byte[] bArr = this.mProductIcon;
            return sbAppend.append(bArr == null ? null : java.lang.Integer.valueOf(bArr.length)).append('\'').append(", model='").append(this.mModel).append('\'').append(", connectType=").append(this.mConnectType).append('}').toString();
        }
    }

    public static class AudioAttributes {
        public static final int AUDIOFOCUS_ABANDONED = -5;
        public static final int AUDIOFOCUS_GAIN = 1;
        public static final int AUDIOFOCUS_LOSS = -1;
        public static final int AUDIOFOCUS_LOSS_TRANSIENT = -2;
        public static final int AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK = -3;
        public static final int AUDIOFOCUS_PRE_REQUEST = 0;
        public static final int AUDIOFOCUS_REQUEST_FAILED = -4;
        private final android.media.AudioAttributes audioAttributes;
        private final android.media.AudioAttributes focusAudioAttributes;
        private final int focusGain;
        private final int streamType;

        public AudioAttributes(android.media.AudioAttributes audioAttributes, int focusGain, int streamType) {
            this.audioAttributes = audioAttributes;
            this.focusAudioAttributes = audioAttributes;
            this.focusGain = focusGain;
            this.streamType = streamType;
        }

        public AudioAttributes(android.media.AudioAttributes audioAttributes, android.media.AudioAttributes focusAudioAttributes, int focusGain, int streamType) {
            this.audioAttributes = audioAttributes;
            this.focusAudioAttributes = focusAudioAttributes;
            this.focusGain = focusGain;
            this.streamType = streamType;
        }

        public android.media.AudioAttributes getAudioAttributes() {
            return this.audioAttributes;
        }

        public android.media.AudioAttributes getAudioFocusAudioAttributes() {
            return this.focusAudioAttributes;
        }

        public int getFocusGain() {
            return this.focusGain;
        }

        public int getStreamType() {
            return this.streamType;
        }
    }
}
