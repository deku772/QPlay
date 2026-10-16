package com.ucar.vehiclesdk.camera;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CameraManager {
    private static final java.lang.String TAG = "Vehicle_CameraManager";
    private static com.ucar.vehiclesdk.camera.CameraProvider mCameraProvider;
    private com.ucar.vehiclesdk.ICameraInfoListener mCameraInfoListener = null;
    private com.share.connect.channel.ConnectChannel mCameraChannel = null;
    private java.util.concurrent.Future<java.lang.Boolean> mStartFuture = null;
    private java.util.concurrent.atomic.AtomicBoolean mCarConnected = new java.util.concurrent.atomic.AtomicBoolean(false);
    private java.util.concurrent.atomic.AtomicBoolean mChannelReady = new java.util.concurrent.atomic.AtomicBoolean(false);

    public CameraManager(android.content.Context applicationContext) {
        mCameraProvider = com.ucar.vehiclesdk.camera.CameraProvider.getInstance(applicationContext);
    }

    public void onConnectStateChanged(int state) {
        com.ucar.vehiclesdk.ICameraInfoListener iCameraInfoListener;
        com.easy.logger.EasyLog.d(TAG, "onConnectStateChanged state= " + state);
        if (state == 2) {
            com.ucar.vehiclesdk.camera.CameraProvider cameraProvider = mCameraProvider;
            if (cameraProvider != null && (iCameraInfoListener = this.mCameraInfoListener) != null) {
                cameraProvider.registerCarCameras(iCameraInfoListener.getAndroidCameraInfo());
                mCameraProvider.registerExternalCarCameras(this.mCameraInfoListener.getNativeCamera());
            }
            this.mCarConnected.set(true);
            return;
        }
        if (state == 1) {
            this.mCarConnected.set(false);
            stop();
            com.ucar.vehiclesdk.camera.CameraProvider cameraProvider2 = mCameraProvider;
            if (cameraProvider2 != null) {
                cameraProvider2.unregisterCameras();
            }
        }
    }

    public synchronized void start(java.lang.String address) {
        boolean z = false;
        if (this.mCameraChannel == null) {
            this.mCameraChannel = new com.share.connect.channel.ConnectChannel(com.ucar.protocol.channel.ChannelType.VIDEO, z, z) { // from class: com.ucar.vehiclesdk.camera.CameraManager.1
                @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
                public void onConnect() {
                    com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraManager.TAG, "camera channel ready.");
                    com.ucar.vehiclesdk.camera.CameraManager.this.mChannelReady.set(true);
                }

                @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
                public void onDisconnect(boolean client) {
                    com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraManager.TAG, "camera channel closed.");
                    com.ucar.vehiclesdk.camera.CameraManager.this.mChannelReady.set(false);
                    com.ucar.vehiclesdk.camera.CameraManager.this.stop();
                }
            };
        }
        if (this.mStartFuture == null) {
            com.easy.logger.EasyLog.d(TAG, "startCameraChannel start address:" + address);
            try {
                this.mCameraChannel.setTryConnectTimes(5);
                this.mStartFuture = this.mCameraChannel.start(0, address);
            } catch (java.io.IOException e) {
                com.easy.logger.EasyLog.e(TAG, "start camera channel error.", e);
            }
        }
    }

    public void stop() {
        com.easy.logger.EasyLog.d(TAG, "stopCameraChannel");
        com.share.connect.channel.ConnectChannel connectChannel = this.mCameraChannel;
        if (connectChannel != null) {
            connectChannel.closeQuietly();
            this.mCameraChannel = null;
        }
        this.mStartFuture = null;
    }

    public void onCameraRequest(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.CameraAction action, com.ucar.vehiclesdk.UCarCommon.CameraActionArgs args) {
        com.ucar.vehiclesdk.camera.CameraProvider cameraProvider = mCameraProvider;
        if (cameraProvider != null) {
            cameraProvider.onCarCameraRequest(args.getCameraId(), action, args.getPictureSize(), args.getFpsRange());
        }
    }

    public boolean sendCameraData(com.ucar.vehiclesdk.UCarCommon.VideoType type, java.nio.ByteBuffer buffer, short frameNumber) {
        if (!waitChannelReady()) {
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "sendCameraData len = " + buffer.remaining() + ", frameNumber=" + ((int) frameNumber));
        sendCameraMessage(buffer, com.ucar.databus.proto.UCarProto.VideoType.forNumber(type.getValue()), frameNumber);
        return true;
    }

    public static com.ucar.databus.proto.UCarProto.NotifyAddCamera createNotifyAddMessage(com.ucar.vehiclesdk.UCarCommon.CameraInfo cameraInfo) {
        try {
            android.util.Size[] supportSizes = cameraInfo.getSupportedSizes();
            android.util.Range<java.lang.Integer>[] fpsRanges = cameraInfo.getFpsRanges();
            com.ucar.databus.proto.UCarProto.NotifyAddCamera.Builder notifyAddCamera = com.ucar.databus.proto.UCarProto.NotifyAddCamera.newBuilder().setCameraId(cameraInfo.getId()).setName(cameraInfo.getName()).setLensFacingValue(cameraInfo.getLensFacing().getValue()).setOrientationValue(com.ucar.vehiclesdk.UCarCommon.Orientation.ORIENTATION_0.getValue()).setMaxSize(com.ucar.databus.proto.UCarProto.PictureSize.newBuilder().setWidth(supportSizes[0].getWidth()).setHeight(supportSizes[0].getHeight()).build());
            for (android.util.Size s : supportSizes) {
                notifyAddCamera.addSupportedSizes(com.ucar.databus.proto.UCarProto.PictureSize.newBuilder().setWidth(s.getWidth()).setHeight(s.getHeight()).build());
            }
            for (android.util.Range<java.lang.Integer> range : fpsRanges) {
                notifyAddCamera.addFpsRanges(com.ucar.databus.proto.UCarProto.FpsRange.newBuilder().setMax(((java.lang.Integer) range.getUpper()).intValue()).setMin(((java.lang.Integer) range.getLower()).intValue()).build());
            }
            return notifyAddCamera.build();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "createNotifyAddMessage" + e.getMessage());
            return null;
        }
    }

    public static com.ucar.databus.proto.UCarProto.NotifyRemoveCamera createNotifyRemoveMessage(java.lang.String[] ids) {
        try {
            return com.ucar.databus.proto.UCarProto.NotifyRemoveCamera.newBuilder().addAllIds(java.util.Arrays.asList(ids)).build();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "createNotifyRemoveMessage" + e.getMessage());
            return null;
        }
    }

    public boolean isChannelReady() {
        com.share.connect.channel.ConnectChannel connectChannel;
        return this.mChannelReady.get() && (connectChannel = this.mCameraChannel) != null && connectChannel.isConnected();
    }

    private boolean waitChannelReady() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        if (this.mStartFuture != null && !isChannelReady()) {
            try {
                this.mStartFuture.get();
                this.mStartFuture = null;
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Wait start camera channel error.", e);
            }
        }
        return isChannelReady();
    }

    private void sendCameraMessage(java.nio.ByteBuffer buffer, com.ucar.databus.proto.UCarProto.VideoType type, short frameNumber) {
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarMessage.obtain();
        message.getHeader().reuse(buffer.remaining() + 20, frameNumber, com.ucar.protocol.ProtocolConfig.getSourceDevice(), com.ucar.protocol.DataFormat.RAW, com.ucar.protocol.MessageType.SEND, com.ucar.protocol.CmdCategory.VIDEO, type.getNumber());
        message.reuseBody(buffer, buffer.remaining());
        com.share.connect.channel.ConnectChannel connectChannel = this.mCameraChannel;
        if (connectChannel != null) {
            connectChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.camera.CameraManager.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    if (!res.booleanValue()) {
                        com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraManager.TAG, "send camera data failed");
                    }
                }

                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.camera.CameraManager.TAG, "send camera data error", cause);
                    com.ucar.vehiclesdk.camera.CameraManager.this.mChannelReady.set(false);
                    com.ucar.vehiclesdk.camera.CameraManager.this.stop();
                }
            });
        }
    }

    public void registerInfoListener(com.ucar.vehiclesdk.ICameraInfoListener listener) {
        com.easy.logger.EasyLog.d(TAG, "registerInfoListener");
        this.mCameraInfoListener = listener;
        if (this.mCarConnected.get() && this.mCameraInfoListener != null && mCameraProvider != null) {
            com.easy.logger.EasyLog.d(TAG, "registerInfoListener: register cameras");
            mCameraProvider.registerCarCameras(this.mCameraInfoListener.getAndroidCameraInfo());
            mCameraProvider.registerExternalCarCameras(this.mCameraInfoListener.getNativeCamera());
        }
    }

    public void unRegisterInfoListener(com.ucar.vehiclesdk.ICameraInfoListener listener) {
        com.ucar.vehiclesdk.camera.CameraProvider cameraProvider;
        com.easy.logger.EasyLog.d(TAG, "unRegisterInfoListener");
        if (this.mCarConnected.get() && (cameraProvider = mCameraProvider) != null) {
            cameraProvider.unregisterCameras();
        }
        this.mCameraInfoListener = null;
    }
}
