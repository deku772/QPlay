package com.ucar.vehiclesdk.datacenter;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CarCertManager {
    private static final java.lang.String TAG = "CarCertManager";
    private final com.share.connect.channel.ConnectChannel mChannel;
    private final android.content.Context mContext;

    public CarCertManager(android.content.Context context, final java.lang.String ccdFilePath) {
        this.mContext = context;
        this.mChannel = new com.share.connect.channel.ConnectChannel(com.ucar.protocol.channel.ChannelType.CERT, false, true) { // from class: com.ucar.vehiclesdk.datacenter.CarCertManager.1
            @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
            public void onConnect() throws java.io.IOException {
                java.lang.String rawData = new com.share.connect.utils.CarVerifier(com.ucar.vehiclesdk.datacenter.CarCertManager.this.mContext, ccdFilePath).readCarData();
                if (android.text.TextUtils.isEmpty(rawData)) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.CarCertManager.TAG, "failed to get car cert data");
                    return;
                }
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.datacenter.CarCertManager.TAG, "sending car certificate to phone");
                com.ucar.databus.proto.UCarProto.CarCertificate request = com.ucar.databus.proto.UCarProto.CarCertificate.newBuilder().setContent(com.google.protobuf.ByteString.copyFrom(rawData.getBytes(java.nio.charset.StandardCharsets.UTF_8))).build();
                com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarCertProtocol.createCarCertificateMessage(request);
                send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.datacenter.CarCertManager.1.1
                    @Override // com.ucar.protocol.channel.FutureCallback
                    public void failed(java.lang.Exception cause) {
                        com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.datacenter.CarCertManager.TAG, "sending car certificate error: " + cause.getMessage(), cause);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                    public void completed(java.lang.Boolean ret) {
                        com.ucar.vehiclesdk.datacenter.CarCertManager.this.mChannel.closeQuietly();
                    }
                });
            }
        };
    }

    public void start(java.lang.String address) {
        try {
            this.mChannel.start(0, address);
        } catch (java.io.IOException e) {
            com.easy.logger.EasyLog.e(TAG, "Start car certificate error: ", e);
        }
    }

    public void stop() {
        com.easy.logger.EasyLog.d(TAG, "stopCertChannel");
        this.mChannel.closeQuietly();
    }
}
