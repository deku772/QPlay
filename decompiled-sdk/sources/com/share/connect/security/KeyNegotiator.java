package com.share.connect.security;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class KeyNegotiator {
    private static final int PIN_CODE_SIZE = 6;
    private static final java.lang.String TAG = "KeyNegotiator";
    protected static volatile com.share.connect.security.PeerDatabase sDb = null;
    private static final java.lang.String sSessionKeyAlias = "session_key";
    private static final int sSessionKeySize = 16;
    private static final java.lang.String sUibcSessionKeyAlias = "uibc_session_key";
    private java.security.KeyPair mAgreementKeyPair;
    private byte[] mNonce;
    private byte[] mPin;

    public static class ProtoResult {
        public static final int INTERNAL_ERROR = 3;
        public static final int NEED_NORMAL_PROCEDURE = 1;
        public static final int NEED_USER_CONFIRMATION = 2;
        public static final int OK = 0;
    }

    protected byte[] getPinCode() {
        return this.mPin;
    }

    protected byte[] getNonce() {
        return this.mNonce;
    }

    protected java.security.interfaces.ECPublicKey getAgreementPk() {
        return (java.security.interfaces.ECPublicKey) this.mAgreementKeyPair.getPublic();
    }

    protected byte[] decodeBase64(java.lang.String value) {
        return java.util.Base64.getDecoder().decode(value);
    }

    protected java.lang.String encodeBase64(byte[] value) {
        return java.util.Base64.getEncoder().encodeToString(value);
    }

    protected byte[] makeByteArray(java.lang.String string) {
        if (string == null) {
            return null;
        }
        return string.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    protected java.security.interfaces.ECPublicKey getAuthPk(java.lang.String keyAlias) throws java.lang.Exception {
        java.security.KeyStore ks = java.security.KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        java.security.KeyStore.Entry entry = ks.getEntry(keyAlias, null);
        if (!(entry instanceof java.security.KeyStore.PrivateKeyEntry)) {
            throw new java.lang.RuntimeException("sign key not exist or invalid : " + keyAlias);
        }
        return (java.security.interfaces.ECPublicKey) ((java.security.KeyStore.PrivateKeyEntry) entry).getCertificate().getPublicKey();
    }

    protected byte[] encodePublicKey(java.security.interfaces.ECPublicKey key) {
        int keyLen = key.getParams().getOrder().bitLength() / 8;
        byte[] ret = new byte[keyLen * 2];
        byte[] x = key.getW().getAffineX().toByteArray();
        if (x.length <= keyLen) {
            java.lang.System.arraycopy(x, 0, ret, keyLen - x.length, x.length);
        } else if (x.length == keyLen + 1 && x[0] == 0) {
            java.lang.System.arraycopy(x, 1, ret, 0, keyLen);
        } else {
            throw new java.lang.RuntimeException("x coordinate with wrong size: len=" + x.length);
        }
        byte[] y = key.getW().getAffineY().toByteArray();
        if (y.length <= keyLen) {
            java.lang.System.arraycopy(y, 0, ret, (keyLen + keyLen) - y.length, y.length);
        } else if (y.length == keyLen + 1 && y[0] == 0) {
            java.lang.System.arraycopy(y, 1, ret, keyLen, keyLen);
        } else {
            throw new java.lang.RuntimeException("y coordinate with wrong size: len=" + y.length);
        }
        return ret;
    }

    private java.security.interfaces.ECPublicKey decodePublicKey(java.lang.String curve, byte[] key) throws java.lang.Exception {
        java.security.AlgorithmParameters para = java.security.AlgorithmParameters.getInstance("EC");
        para.init(new java.security.spec.ECGenParameterSpec(curve));
        java.security.spec.ECParameterSpec spec = (java.security.spec.ECParameterSpec) para.getParameterSpec(java.security.spec.ECParameterSpec.class);
        int keyLen = spec.getOrder().bitLength() / 8;
        if (key.length != keyLen * 2) {
            throw new java.lang.RuntimeException("encoded key with wrong size");
        }
        java.math.BigInteger x = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(key, 0, keyLen));
        java.math.BigInteger y = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(key, keyLen, keyLen + keyLen));
        java.security.spec.ECPoint w = new java.security.spec.ECPoint(x, y);
        java.security.KeyFactory kf = java.security.KeyFactory.getInstance("EC");
        return (java.security.interfaces.ECPublicKey) kf.generatePublic(new java.security.spec.ECPublicKeySpec(w, spec));
    }

    protected byte[] generateHmac(byte[] message, byte[] salt) throws java.lang.Exception {
        byte[] bArr = this.mPin;
        if (bArr == null || bArr.length < 6) {
            throw new java.lang.Exception("pin is empty or too short when requested");
        }
        javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
        mac.init(new javax.crypto.spec.SecretKeySpec(java.security.MessageDigest.getInstance("SHA-256").digest(com.google.crypto.tink.subtle.Bytes.concat(salt, this.mPin)), "HmacSHA256"));
        return mac.doFinal(message);
    }

    protected byte[] generateSign(java.lang.String keyAlias, byte[] message, byte[] suffix) throws java.lang.Exception {
        java.security.PrivateKey key;
        java.security.KeyStore ks = java.security.KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        if (android.os.Build.VERSION.SDK_INT <= 28) {
            key = (java.security.PrivateKey) ks.getKey(keyAlias, null);
        } else {
            java.security.KeyStore.Entry entry = ks.getEntry(keyAlias, null);
            if (!(entry instanceof java.security.KeyStore.PrivateKeyEntry)) {
                throw new java.lang.RuntimeException("sign key not exist or invalid : " + keyAlias);
            }
            java.security.PrivateKey key2 = ((java.security.KeyStore.PrivateKeyEntry) entry).getPrivateKey();
            key = key2;
        }
        java.security.Signature s = java.security.Signature.getInstance("SHA256withECDSA");
        s.initSign(key);
        s.update(com.google.crypto.tink.subtle.Bytes.concat(message, suffix));
        return s.sign();
    }

    protected java.security.interfaces.ECPublicKey generateAuthenticationPublicKey(java.lang.String keyAlias) throws java.lang.Exception {
        java.security.KeyPairGenerator kpg = java.security.KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        kpg.initialize(new android.security.keystore.KeyGenParameterSpec.Builder(keyAlias, 12).setAlgorithmParameterSpec(new java.security.spec.ECGenParameterSpec("secp256r1")).setDigests("SHA-256").build());
        return (java.security.interfaces.ECPublicKey) kpg.generateKeyPair().getPublic();
    }

    protected java.security.interfaces.ECPublicKey generateAgreementPublicKey() throws java.lang.Exception {
        java.security.KeyPairGenerator kpg = java.security.KeyPairGenerator.getInstance("EC");
        kpg.initialize(new java.security.spec.ECGenParameterSpec("secp256r1"));
        java.security.KeyPair keyPairGenerateKeyPair = kpg.generateKeyPair();
        this.mAgreementKeyPair = keyPairGenerateKeyPair;
        return (java.security.interfaces.ECPublicKey) keyPairGenerateKeyPair.getPublic();
    }

    protected byte[] generateNonce(int length) throws java.lang.Exception {
        java.security.SecureRandom random = new java.security.SecureRandom();
        byte[] bArr = new byte[length];
        this.mNonce = bArr;
        random.nextBytes(bArr);
        return this.mNonce;
    }

    protected static int getProtocolVersion() {
        return com.ucar.protocol.UCarProtocol.ICCOA_PROTOCOL_VERSION_CODE_1_5;
    }

    protected static org.json.JSONObject generateKeyNegotiationInfo() throws java.lang.Exception {
        return new org.json.JSONObject().put("ver", com.ucar.protocol.UCarProtocol.ICCOA_PROTOCOL_VERSION_CODE_1_5);
    }

    protected java.security.interfaces.ECPublicKey getPeerAuthenticationPublicKey(byte[] pk, byte[] suffix, byte[] salt, byte[] hmac) throws java.lang.Exception {
        if (java.util.Arrays.equals(hmac, generateHmac(com.google.crypto.tink.subtle.Bytes.concat(pk, suffix), salt))) {
            return decodePublicKey("secp256r1", pk);
        }
        return null;
    }

    protected java.security.interfaces.ECPublicKey getPeerAuthenticationPublicKey(byte[] pk) throws java.lang.Exception {
        return decodePublicKey("secp256r1", pk);
    }

    protected java.security.interfaces.ECPublicKey getPeerAgreementPublicKey(byte[] pk, byte[] suffix, byte[] sig, java.security.PublicKey authKey) throws java.lang.Exception {
        if (authKey == null) {
            return null;
        }
        java.security.Signature signature = java.security.Signature.getInstance("SHA256withECDSA");
        signature.initVerify(authKey);
        signature.update(com.google.crypto.tink.subtle.Bytes.concat(pk, suffix));
        if (!signature.verify(sig)) {
            return null;
        }
        return decodePublicKey("secp256r1", pk);
    }

    protected boolean agreeOnSessionKey(java.security.Key peerAgreementPublicKey, byte[] nonce) throws java.lang.Exception {
        if (this.mAgreementKeyPair == null || peerAgreementPublicKey == null) {
            return false;
        }
        javax.crypto.KeyAgreement ka = javax.crypto.KeyAgreement.getInstance("ECDH");
        ka.init(this.mAgreementKeyPair.getPrivate());
        ka.doPhase(peerAgreementPublicKey, true);
        byte[] secret = ka.generateSecret();
        byte[] derived = com.google.crypto.tink.subtle.Hkdf.computeHkdf("HMACSHA256", secret, java.security.MessageDigest.getInstance("SHA-256").digest(nonce), makeByteArray(sSessionKeyAlias), 16);
        com.ucar.protocol.security.SecurityManager.setSessionKey(derived, sSessionKeyAlias);
        com.ucar.protocol.security.SecurityManager.setSessionKey(derived, sUibcSessionKeyAlias);
        return true;
    }

    protected static void removePeer(byte[] id, java.lang.String authKeyAlias) {
        try {
            deleteAuthKeyAlias(authKeyAlias);
            sDb.peerDao().delete(new java.lang.String(id, java.nio.charset.StandardCharsets.UTF_8));
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "removePeer Exception", e);
        }
    }

    protected static void deleteAuthKeyAlias(java.lang.String authKeyAlias) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyStoreException, java.security.cert.CertificateException {
        java.security.KeyStore ks = java.security.KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        ks.deleteEntry(authKeyAlias);
    }

    protected boolean savePeer(byte[] id, byte[] authPk) {
        com.share.connect.security.Peer peer = new com.share.connect.security.Peer();
        peer.id = new java.lang.String(id, java.nio.charset.StandardCharsets.UTF_8);
        peer.authKey = encodeBase64(authPk);
        peer.connectionTime = java.lang.System.currentTimeMillis() / 1000;
        sDb.peerDao().insert(peer);
        return true;
    }

    protected com.share.connect.security.Peer getPeer(byte[] id) {
        return sDb.peerDao().get(new java.lang.String(id, java.nio.charset.StandardCharsets.UTF_8));
    }

    protected com.share.connect.security.Peer getLastPeer() {
        return sDb.peerDao().getLast();
    }

    protected boolean updateLastPeer(byte[] id) {
        return sDb.peerDao().updateLast(new java.lang.String(id, java.nio.charset.StandardCharsets.UTF_8)) > 0;
    }

    protected void deletePeer(byte[] id) {
        sDb.peerDao().delete(new java.lang.String(id, java.nio.charset.StandardCharsets.UTF_8));
    }

    public KeyNegotiator(android.content.Context context) {
        initDb(context);
    }

    protected static void initDb(android.content.Context context) {
        if (sDb == null) {
            synchronized (com.share.connect.security.KeyNegotiator.class) {
                if (sDb == null) {
                    sDb = (com.share.connect.security.PeerDatabase) androidx.room.Room.databaseBuilder(context, com.share.connect.security.PeerDatabase.class, "peer.db").allowMainThreadQueries().build();
                }
            }
        }
    }

    public void setPinCode(byte[] pin) {
        this.mPin = pin;
    }
}
