package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CarVerifier {
    private static final java.lang.String DEFAULT_CCD_FILE = "ccd.data";
    private static final java.lang.String TAG = "CarVerifier";
    private android.content.Context context;
    private java.lang.String mCcdFilePath;

    public CarVerifier(android.content.Context context) {
        this.context = context;
        this.mCcdFilePath = DEFAULT_CCD_FILE;
    }

    public CarVerifier(android.content.Context context, java.lang.String ccdFilePath) {
        this.context = context;
        if (isCcdReadable(ccdFilePath)) {
            this.mCcdFilePath = ccdFilePath;
        } else {
            this.mCcdFilePath = DEFAULT_CCD_FILE;
        }
    }

    public java.lang.String readCarData() throws java.io.IOException {
        try {
            java.io.Reader reader = getDataReader();
            try {
                java.lang.String str = new com.share.connect.utils.CarVerificationData.Builder().dataReader(reader).read();
                if (reader != null) {
                    reader.close();
                }
                return str;
            } catch (java.lang.Throwable th) {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (java.io.IOException | java.lang.IllegalArgumentException e) {
            com.easy.logger.EasyLog.e(TAG, "readCarData exception: " + e);
            return null;
        }
    }

    public com.share.connect.utils.CarVerificationData getCarData() throws java.io.IOException {
        try {
            java.io.Reader reader = getDataReader();
            try {
                com.share.connect.utils.CarVerificationData carVerificationDataBuild = new com.share.connect.utils.CarVerificationData.Builder().dataReader(reader).build();
                if (reader != null) {
                    reader.close();
                }
                return carVerificationDataBuild;
            } catch (java.lang.Throwable th) {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (java.lang.Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (java.io.IOException | java.lang.IllegalArgumentException e) {
            com.easy.logger.EasyLog.e(TAG, "getCarData exception: ", e);
            return null;
        }
    }

    public com.share.connect.Device getDevice() throws java.io.IOException {
        com.share.connect.utils.CarVerificationData data = getCarData();
        if (data != null) {
            return data.getCarDevice();
        }
        return null;
    }

    private java.io.Reader getDataReader() {
        com.easy.logger.EasyLog.d(TAG, "getDataReader, file: " + this.mCcdFilePath);
        if (this.context == null) {
            com.easy.logger.EasyLog.e(TAG, "getDataReader null context");
            return null;
        }
        return getCcdReader();
    }

    private java.io.Reader getCcdReader() {
        if (DEFAULT_CCD_FILE.equals(this.mCcdFilePath)) {
            return getDefaultReader();
        }
        return getReaderByFilePath();
    }

    private boolean isCcdReadable(java.lang.String ccdFilePath) {
        if (android.text.TextUtils.isEmpty(ccdFilePath)) {
            com.easy.logger.EasyLog.e(TAG, "ccd file path is empty!");
            return false;
        }
        java.io.File ccdFile = new java.io.File(ccdFilePath);
        if (!ccdFile.exists() || !ccdFile.isFile() || !ccdFile.canRead()) {
            com.easy.logger.EasyLog.e(TAG, "ccd file path is invalid!");
            return false;
        }
        return true;
    }

    private java.io.Reader getReaderByFilePath() {
        com.easy.logger.EasyLog.d(TAG, "getReader, file: " + this.mCcdFilePath);
        try {
            java.io.Reader reader = new java.io.InputStreamReader(new java.io.FileInputStream(this.mCcdFilePath), java.nio.charset.StandardCharsets.UTF_8);
            return reader;
        } catch (java.io.FileNotFoundException e) {
            com.easy.logger.EasyLog.e(TAG, "getReader error: " + e);
            return null;
        }
    }

    private java.io.Reader getDefaultReader() {
        com.easy.logger.EasyLog.d(TAG, "getDefaultReader");
        android.content.res.AssetManager assets = this.context.getResources().getAssets();
        try {
            java.io.Reader reader = new java.io.InputStreamReader(assets.open(DEFAULT_CCD_FILE), java.nio.charset.StandardCharsets.UTF_8);
            return reader;
        } catch (java.io.IOException e) {
            com.easy.logger.EasyLog.e(TAG, "getDefaultReader failed: " + e);
            return null;
        }
    }
}
