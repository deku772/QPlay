package com.share.connect.security;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ServerKeyNegotiator extends com.share.connect.security.KeyNegotiator {
    private static final int NONCE_SIZE = 32;
    private static final java.lang.String sAuthKeyAlias = "server_auth_key_for_client_";
    private static com.ucar.databus.proto.UCarProto.AuthResponse sInternalError = null;
    private static final java.lang.String sTAG = "ServerKeyNegotiator";

    static {
        sInternalError = null;
        try {
            sInternalError = com.ucar.databus.proto.UCarProto.AuthResponse.newBuilder().setVersion(getProtocolVersion()).setAuthPk(com.google.protobuf.ByteString.EMPTY).setAuthPkHmac(com.google.protobuf.ByteString.EMPTY).setAgreementPk(com.google.protobuf.ByteString.EMPTY).setAgreementPkSig(com.google.protobuf.ByteString.EMPTY).setRandom(com.google.protobuf.ByteString.EMPTY).setResult(3).build();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(sTAG, "build AuthResponse Exception", e);
        }
    }

    private static class ClientInfo {
        byte[] agreementPk;
        byte[] agreementPkSig;
        byte[] authPk;
        byte[] authPkMac;
        byte[] id;
        byte[] nonce;
        boolean userConfirmed;
        int version;

        private ClientInfo() {
        }
    }

    private com.share.connect.security.ServerKeyNegotiator.ClientInfo parseClientInfo(com.ucar.databus.proto.UCarProto.AuthRequest request) {
        com.share.connect.security.ServerKeyNegotiator.ClientInfo ret = new com.share.connect.security.ServerKeyNegotiator.ClientInfo();
        ret.id = request.getId().toByteArray();
        ret.version = request.getVersion();
        ret.authPk = request.getAuthPk().toByteArray();
        ret.authPkMac = request.getAuthPkHmac().toByteArray();
        ret.agreementPk = request.getAgreementPk().toByteArray();
        ret.agreementPkSig = request.getAgreementPkSig().toByteArray();
        ret.nonce = request.getRandom().toByteArray();
        ret.userConfirmed = request.getUserConfirmed();
        return ret;
    }

    private static java.lang.String getSignKeyAlias(byte[] clientId) {
        return sAuthKeyAlias + new java.lang.String(clientId, java.nio.charset.StandardCharsets.UTF_8);
    }

    public ServerKeyNegotiator(android.content.Context context) {
        super(context);
    }

    public com.ucar.databus.proto.UCarProto.AuthResponse generateKeyNegotiationInfo(com.ucar.databus.proto.UCarProto.AuthRequest request, int selectWorkMode, int dayOrNightMode, java.lang.String screenInfo, boolean isAllowDirectConnect) {
        if (getPinCode() == null || getPinCode().length < 6 || selectWorkMode == 0) {
            return sInternalError;
        }
        com.share.connect.security.ServerKeyNegotiator.ClientInfo clientInfo = null;
        try {
            com.share.connect.security.ServerKeyNegotiator.ClientInfo clientInfo2 = parseClientInfo(request);
            if (clientInfo2.agreementPk.length != 0 && clientInfo2.nonce.length != 0 && clientInfo2.id.length != 0) {
                byte[] agreementPk = encodePublicKey(generateAgreementPublicKey());
                byte[] nonce = generateNonce(32);
                if (clientInfo2.authPk.length != 0 && clientInfo2.authPkMac.length != 0) {
                    com.easy.logger.EasyLog.i(sTAG, "normal connection initiated by the phone");
                    java.security.interfaces.ECPublicKey peerAuthenticationPublicKey = getPeerAuthenticationPublicKey(clientInfo2.authPk, new byte[0], clientInfo2.nonce, clientInfo2.authPkMac);
                    java.security.interfaces.ECPublicKey peerAgreementPublicKey = getPeerAgreementPublicKey(clientInfo2.agreementPk, clientInfo2.nonce, clientInfo2.agreementPkSig, peerAuthenticationPublicKey);
                    if (agreeOnSessionKey(peerAgreementPublicKey, com.share.connect.utils.Bytes.concat(clientInfo2.nonce, getNonce())) && savePeer(clientInfo2.id, clientInfo2.authPk)) {
                        byte[] authPk = encodePublicKey(generateAuthenticationPublicKey(getSignKeyAlias(clientInfo2.id)));
                        com.easy.logger.EasyLog.i(sTAG, "normal connection succeeded");
                        return com.ucar.databus.proto.UCarProto.AuthResponse.newBuilder().setVersion(getProtocolVersion()).setAuthPk(com.google.protobuf.ByteString.copyFrom(authPk)).setAuthPkHmac(com.google.protobuf.ByteString.copyFrom(generateHmac(com.share.connect.utils.Bytes.concat(authPk, clientInfo2.authPk), com.share.connect.utils.Bytes.concat(nonce, clientInfo2.nonce)))).setAgreementPk(com.google.protobuf.ByteString.copyFrom(agreementPk)).setAgreementPkSig(com.google.protobuf.ByteString.copyFrom(generateSign(getSignKeyAlias(clientInfo2.id), agreementPk, com.share.connect.utils.Bytes.concat(clientInfo2.agreementPk, nonce, clientInfo2.nonce)))).setRandom(com.google.protobuf.ByteString.copyFrom(nonce)).setResult(0).setWorkModes(selectWorkMode).setDayOrNightMode(dayOrNightMode).setScreenInfo(screenInfo).build();
                    }
                    com.easy.logger.EasyLog.e(sTAG, "normal connection failed");
                    removePeer(clientInfo2.id, getSignKeyAlias(clientInfo2.id));
                    return sInternalError;
                }
                com.share.connect.security.Peer savedPhone = getPeer(clientInfo2.id);
                if (savedPhone == null) {
                    com.easy.logger.EasyLog.i(sTAG, "quick connection rejected, need normal connection");
                    return com.ucar.databus.proto.UCarProto.AuthResponse.newBuilder().setVersion(getProtocolVersion()).setAuthPk(com.google.protobuf.ByteString.EMPTY).setAuthPkHmac(com.google.protobuf.ByteString.EMPTY).setAgreementPk(com.google.protobuf.ByteString.EMPTY).setAgreementPkSig(com.google.protobuf.ByteString.EMPTY).setRandom(com.google.protobuf.ByteString.EMPTY).setResult(1).setWorkModes(selectWorkMode).setDayOrNightMode(dayOrNightMode).setScreenInfo(screenInfo).build();
                }
                com.share.connect.security.Peer lastPhone = getLastPeer();
                if (lastPhone == null || lastPhone.id.equals(savedPhone.id) || clientInfo2.userConfirmed || isAllowDirectConnect) {
                    java.security.interfaces.ECPublicKey peerAuthenticationPublicKey2 = getPeerAuthenticationPublicKey(decodeBase64(savedPhone.authKey));
                    java.security.interfaces.ECPublicKey peerAgreementPublicKey2 = getPeerAgreementPublicKey(clientInfo2.agreementPk, clientInfo2.nonce, clientInfo2.agreementPkSig, peerAuthenticationPublicKey2);
                    if (!agreeOnSessionKey(peerAgreementPublicKey2, com.share.connect.utils.Bytes.concat(clientInfo2.nonce, getNonce()))) {
                        com.easy.logger.EasyLog.e(sTAG, "quick connection failed");
                        removePeer(clientInfo2.id, getSignKeyAlias(clientInfo2.id));
                        return sInternalError;
                    }
                    com.easy.logger.EasyLog.i(sTAG, "quick connection succeeded");
                    updateLastPeer(clientInfo2.id);
                    return com.ucar.databus.proto.UCarProto.AuthResponse.newBuilder().setVersion(getProtocolVersion()).setAuthPk(com.google.protobuf.ByteString.EMPTY).setAuthPkHmac(com.google.protobuf.ByteString.EMPTY).setAgreementPk(com.google.protobuf.ByteString.copyFrom(agreementPk)).setAgreementPkSig(com.google.protobuf.ByteString.copyFrom(generateSign(getSignKeyAlias(clientInfo2.id), agreementPk, com.share.connect.utils.Bytes.concat(clientInfo2.agreementPk, nonce, clientInfo2.nonce)))).setRandom(com.google.protobuf.ByteString.copyFrom(nonce)).setResult(0).setWorkModes(selectWorkMode).setDayOrNightMode(dayOrNightMode).setScreenInfo(screenInfo).build();
                }
                com.easy.logger.EasyLog.i(sTAG, "the incoming phone wants quick connection but is not the last connected one, the phone needs to disconnect and ask for user confirmation");
                return com.ucar.databus.proto.UCarProto.AuthResponse.newBuilder().setVersion(getProtocolVersion()).setAuthPk(com.google.protobuf.ByteString.EMPTY).setAuthPkHmac(com.google.protobuf.ByteString.EMPTY).setAgreementPk(com.google.protobuf.ByteString.EMPTY).setAgreementPkSig(com.google.protobuf.ByteString.EMPTY).setRandom(com.google.protobuf.ByteString.EMPTY).setResult(2).setWorkModes(selectWorkMode).setDayOrNightMode(dayOrNightMode).setScreenInfo(screenInfo).build();
            }
            return null;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(sTAG, "generateKeyNegotiationInfo Exception", e);
            if (0 != 0) {
                removePeer(clientInfo.id, getSignKeyAlias(clientInfo.id));
            }
            return sInternalError;
        }
    }

    public static void deletePhoneById(android.content.Context context, java.lang.String deviceId) {
        if (android.text.TextUtils.isEmpty(deviceId)) {
            com.easy.logger.EasyLog.w(sTAG, "deletePhoneById received empty deviceId");
            return;
        }
        try {
            byte[] deviceIdBytes = deviceId.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            initDb(context);
            removePeer(deviceIdBytes, getSignKeyAlias(deviceIdBytes));
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(sTAG, "removePeer Exception", e);
        }
    }
}
