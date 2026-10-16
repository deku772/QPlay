package com.ucar.vehiclesdk.datacenter;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SensorManager {
    private static final int EAST_LONGITUDE_MAX = 180;
    private static final int NORTH_LATITUDE_MAX = 90;
    private static final int SOUTH_LATITUDE_MIN = -90;
    private static final int SPEED_MIN = 0;
    private static final java.lang.String TAG = "SensorManager";
    private static final int WEST_LONGITUDE_MIN = -180;
    private com.share.connect.channel.ConnectChannel mChannel = new com.share.connect.channel.ConnectChannel(com.ucar.protocol.channel.ChannelType.SENSOR, false, true);
    private android.content.Context mContext;

    public SensorManager(android.content.Context context) {
        this.mContext = context;
    }

    public void start(java.lang.String address) {
        com.easy.logger.EasyLog.d(TAG, "SensorChannel start address:" + address);
        com.share.connect.channel.ConnectChannel connectChannel = this.mChannel;
        if (connectChannel == null) {
            com.easy.logger.EasyLog.e(TAG, "sensor channel is null");
            return;
        }
        if (connectChannel.isConnected()) {
            com.easy.logger.EasyLog.d(TAG, "sensor channel server has opened");
            return;
        }
        try {
            this.mChannel.start(0, address);
        } catch (java.io.IOException e) {
            com.easy.logger.EasyLog.d(TAG, "Start sensor channel error.", e);
        }
    }

    public void stop() {
        if (this.mChannel != null) {
            com.easy.logger.EasyLog.d(TAG, "close sensor channel");
            this.mChannel.closeQuietly();
        }
    }

    private boolean isControlSocketChannelAvailable() {
        com.share.connect.channel.ConnectChannel connectChannel = this.mChannel;
        return connectChannel != null && connectChannel.isConnected();
    }

    public boolean sendGpsData(com.ucar.vehiclesdk.UCarCommon.GPSInfo info) {
        if (info == null || info.getLatitude() < -90.0d || info.getLatitude() > 90.0d || info.getLongitude() < -180.0d || info.getLongitude() > 180.0d || info.getSpeed() < 0) {
            com.easy.logger.EasyLog.e(TAG, " sendGpsData() args error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendGpsData() channel not ready, please check!");
            return false;
        }
        com.ucar.databus.proto.UCarProto.Gps gpsInfo = com.ucar.databus.proto.UCarProto.Gps.newBuilder().setAltitude(info.getAltitude()).setLatitude(info.getLatitude()).setLongitude(info.getLongitude()).setAntennaState(info.getAntennaState()).setPdop(info.getpDop()).setSpeed(info.getSpeed()).setHeading(info.getHeading()).setSatsUsed(info.getSatsUsed()).setSatsVisible(info.getSatsVisible()).setTimestamp(info.getTimeStamp()).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createGpsMessage(gpsInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.1
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendGpsData failed: ", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendGpsDatao succeeded");
            }
        });
        return true;
    }

    public boolean sendLightsData(com.ucar.vehiclesdk.UCarCommon.LightsInfo info) {
        if (info == null) {
            com.easy.logger.EasyLog.e(TAG, " sendLightsData() args error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendLightsData() channel not ready, please check!");
            return false;
        }
        com.ucar.databus.proto.UCarProto.Lights lightsInfo = com.ucar.databus.proto.UCarProto.Lights.newBuilder().setBackupLampOn(info.isBackupLampOn()).setClearanceLampOn(info.isClearanceLampOn()).setHighBeamOn(info.isHighBeamOn()).setLowBeamOn(info.isLowBeamOn()).setStopLampOn(info.isStopLampOn()).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createLightsMessage(lightsInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.2
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendLightsData failed.", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendLightsData succeeded");
            }
        });
        return true;
    }

    public boolean sendGyroScopeData(com.ucar.vehiclesdk.UCarCommon.GyroscopeInfo info) {
        if (info == null || info.getLegyroX() < -180.0d || info.getLegyroX() > 180.0d || info.getLegyroY() < -90.0d || info.getLegyroY() > 90.0d || info.getLegyroZ() < 0.0d || info.getLegyroZ() > 360.0d) {
            com.easy.logger.EasyLog.e(TAG, "sendGyroScopeData args error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendGyroScopeData() channel not ready, please check!");
            return false;
        }
        com.ucar.databus.proto.UCarProto.GyroScope gyroScopeInfo = com.ucar.databus.proto.UCarProto.GyroScope.newBuilder().setGyroType(info.getGyroType()).setLegyroX(info.getLegyroX()).setLegyroY(info.getLegyroY()).setLegyroZ(info.getLegyroZ()).setTimestamp(info.getTimeStamp()).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createGyroScopeMessage(gyroScopeInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.3
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendGyroScopeData failed", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendGyroScopeData succeeded");
            }
        });
        return true;
    }

    public boolean sendAccelerationData(com.ucar.vehiclesdk.UCarCommon.AccelerationInfo info) {
        if (info == null) {
            com.easy.logger.EasyLog.e(TAG, " sendAccelerationData() error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendAccelerationData() channel not ready, please check!");
            return false;
        }
        com.ucar.databus.proto.UCarProto.Acceleration accelerationInfo = com.ucar.databus.proto.UCarProto.Acceleration.newBuilder().setAccX(info.getAccX()).setAccY(info.getAccY()).setAccZ(info.getAccZ()).setTimestamp(info.getTimeStamp()).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createAccelerationMessage(accelerationInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.4
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendAccelerationData failed.", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendAccelerationData succeeded");
            }
        });
        return true;
    }

    public boolean sendOilData(com.ucar.vehiclesdk.UCarCommon.OilInfo info) {
        if (info == null || info.getCurrentFuel() < 0 || info.getMaxFuel() < 0 || info.getMinFuel() < 0 || info.getCurrentFuel() > info.getMaxFuel() || info.getCurrentFuel() < info.getMinFuel()) {
            com.easy.logger.EasyLog.e(TAG, "sendOilData() args error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendOilData() channel not ready, please check!");
            return true;
        }
        com.ucar.databus.proto.UCarProto.Oil oilInfo = com.ucar.databus.proto.UCarProto.Oil.newBuilder().setMaxFuel(info.getMaxFuel()).setCurrentFuel(info.getCurrentFuel()).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createOilMessage(oilInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.5
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendOilData failed.", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendOilData succeeded");
            }
        });
        return true;
    }

    public boolean sendGearData(com.ucar.vehiclesdk.UCarCommon.GearStateInfo info) {
        if (info == null || info.getGearState() == null) {
            com.easy.logger.EasyLog.e(TAG, "sendGearData() args error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendGearData() channel not ready, please check!");
            return false;
        }
        com.ucar.databus.proto.UCarProto.GearInfo gearInfo = com.ucar.databus.proto.UCarProto.GearInfo.newBuilder().setSpeed(info.getCurrentSpeed()).setGear(com.ucar.databus.proto.UCarProto.GearInfo.GearState.forNumber(info.getGearState().getValue())).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createGearInfoMessage(gearInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.6
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendGearData failed.", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendGearData succeeded");
            }
        });
        return true;
    }

    public boolean sendLightSensorInfoData(com.ucar.vehiclesdk.UCarCommon.LightSensorInfo info) {
        if (info == null || info.getMinLux() < 0.0d || info.getMaxLux() < 0.0d || info.getCurrentLux() < 0.0d || info.getCurrentLux() < info.getMinLux() || info.getCurrentLux() > info.getMaxLux()) {
            com.easy.logger.EasyLog.e(TAG, "sendLightSensorInfoData() args error");
            return false;
        }
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " sendLightSensorInfoData() channel not ready, please check!");
            return false;
        }
        com.ucar.databus.proto.UCarProto.LightSensorInfo lightSensorInfo = com.ucar.databus.proto.UCarProto.LightSensorInfo.newBuilder().setMaxLux(info.getMaxLux()).setMinLux(info.getMinLux()).setCurrentLux(info.getCurrentLux()).build();
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarSensorProtocol.createLightSensorInfoMessage(lightSensorInfo);
        this.mChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.SensorManager.7
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendLightSensorInfoData failed.", cause);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.SensorManager.TAG, "sendLightSensorInfoData succeeded");
            }
        });
        return true;
    }
}
