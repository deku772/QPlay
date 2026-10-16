package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CarVerificationData {
    private static final java.lang.String CONTENT_KEY_PRODUCT_ID = "product_id";
    private static final java.lang.String CONTENT_KEY_PRODUCT_NAME = "product_name";
    private static final java.lang.String CONTENT_KEY_SHORT_NAME = "short_name";
    private static final java.lang.String CONTENT_KEY_VENDOR_ID = "vendor_id";
    private static final java.lang.String CONTENT_KEY_VENDOR_NAME = "vendor_name";
    private static final java.lang.String DEF_CRYPTO_CFG_INDEX = "public_key";
    static final java.lang.String SIGN_ALGORITHM = "SHA256withRSA";
    private static final java.lang.String TAG = "CarVerificationData";
    private static final int VERSION = 1;

    @com.google.gson.annotations.SerializedName("content")
    private byte[] mContent;

    @com.google.gson.annotations.SerializedName("cryptoConfigIndex")
    private java.lang.String mCryptoConfigIndex;

    @com.google.gson.annotations.SerializedName("salt")
    private java.lang.String mSalt;

    @com.google.gson.annotations.SerializedName("SignAlgorithm")
    private java.lang.String mSignAlgorithm;

    @com.google.gson.annotations.SerializedName("signature")
    private byte[] mSignature;

    @com.google.gson.annotations.SerializedName("version")
    private int mVersion;

    private CarVerificationData() {
    }

    @androidx.annotation.Nullable
    public com.share.connect.Device getCarDevice() {
        try {
            com.google.gson.JsonObject jobj = com.google.gson.JsonParser.parseString(new java.lang.String(this.mContent, java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
            com.share.connect.Device device = new com.share.connect.Device();
            device.setShortName(jobj.get(CONTENT_KEY_SHORT_NAME).getAsString());
            device.setVid(jobj.get(CONTENT_KEY_VENDOR_ID).getAsString());
            device.setVName(jobj.get(CONTENT_KEY_VENDOR_NAME).getAsString());
            device.setPid(jobj.get(CONTENT_KEY_PRODUCT_ID).getAsString());
            device.setPName(jobj.get(CONTENT_KEY_PRODUCT_NAME).getAsString());
            return device;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "getCarDevice exception ", e);
            return null;
        }
    }

    public boolean isValid() {
        byte[] bArr;
        byte[] bArr2 = this.mContent;
        return bArr2 != null && bArr2.length > 0 && (bArr = this.mSignature) != null && bArr.length > 0 && !android.text.TextUtils.isEmpty(this.mCryptoConfigIndex) && this.mVersion > 0;
    }

    public static final class Builder {
        private java.io.Reader reader;

        public com.share.connect.utils.CarVerificationData build() throws java.io.IOException {
            if (this.reader == null) {
                throw new java.lang.IllegalArgumentException("Reader is null");
            }
            java.lang.String ccdBase64 = read();
            if (android.text.TextUtils.isEmpty(ccdBase64)) {
                return null;
            }
            return (com.share.connect.utils.CarVerificationData) new com.google.gson.Gson().fromJson(new java.lang.String(java.util.Base64.getDecoder().decode(ccdBase64), java.nio.charset.StandardCharsets.UTF_8), com.share.connect.utils.CarVerificationData.class);
        }

        public java.lang.String read() throws java.io.IOException {
            if (this.reader == null) {
                com.easy.logger.EasyLog.e(com.share.connect.utils.CarVerificationData.TAG, "CarVerificationData  no reader to build");
                throw new java.lang.IllegalArgumentException("Reader is null");
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            try {
                char[] buf = new char[1024];
                while (true) {
                    int count = this.reader.read(buf);
                    if (count > 0) {
                        sb.append(buf, 0, count);
                    } else {
                        return sb.toString().trim();
                    }
                }
            } catch (java.io.IOException e) {
                com.easy.logger.EasyLog.e(com.share.connect.utils.CarVerificationData.TAG, " read car verification data exception ", e);
                return null;
            }
        }

        public com.share.connect.utils.CarVerificationData.Builder dataReader(java.io.Reader reader) {
            this.reader = reader;
            return this;
        }
    }
}
