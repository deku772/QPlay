package com.share.connect.security;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.security.$$Lambda$UCarAuthService$s0VBW2UKcBm_PpT9RDwBSKclC8.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarAuthService {
    private static final java.lang.String TAG = "UCarAuthService";
    private final com.share.connect.channel.ConnectChannel mAuthChannelServer;
    private final com.share.connect.security.UCarAuthService.UCarAuthObserver mCallback;
    private final com.share.connect.security.ServerKeyNegotiator mKeyNegotiator;
    private int mSelectWorkMode;
    private boolean mServerBound = false;
    private final com.ucar.protocol.security.SecurityManager mSecurityManager = new com.ucar.protocol.security.SecurityManager();

    public interface UCarAuthObserver {
        void onClientConnectionInfoReceived(java.lang.String str, int i);

        void onClientKeyNegotiationReceived(java.lang.String str, java.lang.String str2, java.lang.String str3, int i);

        int onSelectWorkMode(int i);

        void onServerKeyNegotiationSent();

        void onUserInterventionNeeded();
    }

    public void start(java.lang.String address) {
        try {
            com.easy.logger.EasyLog.d(TAG, "start auth service, binding=" + this.mServerBound);
            if (!this.mServerBound) {
                this.mAuthChannelServer.start(0, address);
            }
        } catch (java.io.IOException e) {
            android.util.Log.e(TAG, "Start auth channel error.", e);
        }
    }

    public void setPinCode(java.lang.String pin) {
        this.mKeyNegotiator.setPinCode(pin.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public void stop() {
        com.easy.logger.EasyLog.d(TAG, "stop auth service");
        this.mAuthChannelServer.closeQuietly();
        this.mServerBound = false;
    }

    public UCarAuthService(android.content.Context context, com.share.connect.security.UCarAuthService.UCarAuthObserver callback, final int supportWorkMode, final int dayOrNightMode, final java.lang.String screenInfo, final boolean isAllowDirectConnect) {
        this.mKeyNegotiator = new com.share.connect.security.ServerKeyNegotiator(context);
        this.mCallback = callback;
        com.share.connect.channel.ConnectChannel connectChannel = new com.share.connect.channel.ConnectChannel(com.ucar.protocol.channel.ChannelType.AUTH, true, false) { // from class: com.share.connect.security.UCarAuthService.1
            @Override // com.share.connect.channel.ConnectChannel, com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.socket.NetChannel
            public void onServerBound() {
                super.onServerBound();
                com.share.connect.security.UCarAuthService.this.mServerBound = true;
            }

            @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.socket.NetChannel
            public void onServerUnbound() {
                com.share.connect.security.UCarAuthService.this.mServerBound = false;
            }
        };
        this.mAuthChannelServer = connectChannel;
        connectChannel.setMessageHandler(new com.ucar.protocol.channel.UCarChannel.MessageHandler() { // from class: com.share.connect.security.-$$Lambda$UCarAuthService$s0VBW2UKcBm_PpT9RDwBSKcl-C8
            @Override // com.ucar.protocol.channel.UCarChannel.MessageHandler
            public final void onMessage(com.ucar.protocol.UCarMessage uCarMessage) throws java.lang.InterruptedException {
                this.f$0.lambda$new$0$UCarAuthService(supportWorkMode, dayOrNightMode, screenInfo, isAllowDirectConnect, uCarMessage);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void lambda$new$0$UCarAuthService(int r10, int r11, java.lang.String r12, boolean r13, com.ucar.protocol.UCarMessage r14) throws java.lang.InterruptedException {
        /*
            r9 = this;
            boolean r0 = com.ucar.protocol.UCarAuthProtocol.isAuthRequestMessage(r14)
            if (r0 == 0) goto L92
            com.ucar.databus.proto.UCarProto$AuthRequest r0 = com.ucar.protocol.UCarAuthProtocol.parseAuthRequestMessage(r14)
            java.lang.String r1 = new java.lang.String
            com.google.protobuf.ByteString r2 = r0.getId()
            byte[] r2 = r2.toByteArray()
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r2, r3)
            r7 = r1
            boolean r1 = r0.hasWorkModes()
            if (r1 == 0) goto L35
            com.share.connect.security.UCarAuthService$UCarAuthObserver r1 = r9.mCallback
            int r2 = r0.getWorkModes()
            com.ucar.protocol.UCarWorkMode r2 = com.ucar.protocol.UCarWorkMode.fromInt(r2)
            int r2 = r2.negotiate(r10)
            int r1 = r1.onSelectWorkMode(r2)
            r9.mSelectWorkMode = r1
            goto L46
        L35:
            com.share.connect.security.UCarAuthService$UCarAuthObserver r1 = r9.mCallback
            r2 = 1
            com.ucar.protocol.UCarWorkMode r2 = com.ucar.protocol.UCarWorkMode.fromInt(r2)
            int r2 = r2.negotiate(r10)
            int r1 = r1.onSelectWorkMode(r2)
            r9.mSelectWorkMode = r1
        L46:
            r1 = 0
            boolean r2 = r0.hasProductName()
            if (r2 == 0) goto L65
            int r2 = r9.mSelectWorkMode
            com.ucar.protocol.UCarWorkMode r2 = com.ucar.protocol.UCarWorkMode.fromInt(r2)
            boolean r3 = r2.isSupportAppFullScreenCast()
            if (r3 != 0) goto L5f
            boolean r3 = r2.isSupportAppWindowCast()
            if (r3 == 0) goto L65
        L5f:
            java.lang.String r1 = r0.getProductName()
            r8 = r1
            goto L66
        L65:
            r8 = r1
        L66:
            com.share.connect.security.UCarAuthService$UCarAuthObserver r1 = r9.mCallback
            java.lang.String r2 = r0.getModel()
            int r3 = r0.getVersion()
            r1.onClientKeyNegotiationReceived(r7, r2, r8, r3)
            com.share.connect.security.ServerKeyNegotiator r1 = r9.mKeyNegotiator
            int r3 = r9.mSelectWorkMode
            r2 = r0
            r4 = r11
            r5 = r12
            r6 = r13
            com.ucar.databus.proto.UCarProto$AuthResponse r1 = r1.generateKeyNegotiationInfo(r2, r3, r4, r5, r6)
            com.share.connect.channel.ConnectChannel r2 = r9.mAuthChannelServer
            int r3 = r14.getSeqId()
            com.ucar.protocol.UCarMessage r3 = com.ucar.protocol.UCarAuthProtocol.createAuthResponseMessage(r1, r3)
            com.share.connect.security.UCarAuthService$2 r4 = new com.share.connect.security.UCarAuthService$2
            r4.<init>()
            r2.send(r3, r4)
            goto Lde
        L92:
            boolean r0 = com.ucar.protocol.UCarAuthProtocol.isAuthConfirmMessage(r14)
            if (r0 == 0) goto Lde
            com.ucar.databus.proto.UCarProto$AuthConfirm r0 = com.ucar.protocol.UCarAuthProtocol.parseAuthConfirmMessage(r14)
            java.lang.String r1 = new java.lang.String
            com.ucar.protocol.security.SecurityManager r2 = r9.mSecurityManager
            com.google.protobuf.ByteString r3 = r0.getCipher()
            byte[] r3 = r3.toByteArray()
            byte[] r2 = r2.decrypt(r3)
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r1.<init>(r2, r3)
            java.lang.String r2 = ":"
            java.lang.String[] r2 = r1.split(r2)
            int r3 = r2.length
            if (r3 <= 0) goto Lc5
            com.share.connect.security.UCarAuthService$UCarAuthObserver r3 = r9.mCallback
            r4 = 0
            r4 = r2[r4]
            int r5 = r9.mSelectWorkMode
            r3.onClientConnectionInfoReceived(r4, r5)
            goto Ldf
        Lc5:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "phone's authentication confirmation message is ill-formatted, msg="
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "UCarAuthService"
            android.util.Log.e(r4, r3)
            goto Ldf
        Lde:
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.share.connect.security.UCarAuthService.lambda$new$0$UCarAuthService(int, int, java.lang.String, boolean, com.ucar.protocol.UCarMessage):void");
    }
}
