package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarWorkMode {
    public static final int WORK_MODE_APP_FULLSCREEN_CAST = 4;
    public static final int WORK_MODE_APP_WINDOW_CAST = 8;
    public static final int WORK_MODE_CARD_CAST = 16;
    public static final int WORK_MODE_DATA_TRANSFER = 2;
    public static final int WORK_MODE_FILE_TRANSFER = 32;
    public static final int WORK_MODE_MULTI_DEVICE_CONNECT = 128;
    public static final int WORK_MODE_MULTI_SCREEN_CAST = 64;
    public static final int WORK_MODE_NONE = 0;
    public static final int WORK_MODE_NORMAL_CAST = 1;
    private int mWorkMode;

    private UCarWorkMode(int workMode) {
        this.mWorkMode = workMode;
    }

    public static com.ucar.protocol.UCarWorkMode fromInt(int workMode) {
        return new com.ucar.protocol.UCarWorkMode(workMode);
    }

    public int toInt() {
        return this.mWorkMode;
    }

    public int negotiate(int mode) {
        return this.mWorkMode & mode;
    }

    public com.ucar.protocol.UCarWorkMode setSupportNormalCast(boolean support) {
        if (support) {
            this.mWorkMode |= 1;
        } else {
            this.mWorkMode &= -2;
        }
        return this;
    }

    public boolean isSupportNormalCast() {
        return (this.mWorkMode & 1) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportDataTransfer(boolean support) {
        if (support) {
            this.mWorkMode |= 2;
        } else {
            this.mWorkMode &= -3;
        }
        return this;
    }

    public boolean isSupportDataTransfer() {
        return (this.mWorkMode & 2) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportAppFullScreenCast(boolean support) {
        if (support) {
            this.mWorkMode |= 4;
        } else {
            this.mWorkMode &= -5;
        }
        return this;
    }

    public boolean isSupportAppFullScreenCast() {
        return (this.mWorkMode & 4) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportAppWindowCast(boolean support) {
        if (support) {
            this.mWorkMode |= 8;
        } else {
            this.mWorkMode &= -9;
        }
        return this;
    }

    public boolean isSupportAppWindowCast() {
        return (this.mWorkMode & 8) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportCardMode(boolean support) {
        if (support) {
            this.mWorkMode |= 16;
        } else {
            this.mWorkMode &= -17;
        }
        return this;
    }

    public boolean isSupportCardMode() {
        return (this.mWorkMode & 16) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportFileTransfer(boolean support) {
        if (support) {
            this.mWorkMode |= 32;
        } else {
            this.mWorkMode &= -33;
        }
        return this;
    }

    public boolean isSupportFileTransfer() {
        return (this.mWorkMode & 32) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportMultiScreenCast(boolean support) {
        if (support) {
            this.mWorkMode |= 64;
        } else {
            this.mWorkMode &= -65;
        }
        return this;
    }

    public boolean isSupportMultiScreenCast() {
        return (this.mWorkMode & 64) > 0;
    }

    public com.ucar.protocol.UCarWorkMode setSupportMultiDeviceConnect(boolean support) {
        if (support) {
            this.mWorkMode |= WORK_MODE_MULTI_DEVICE_CONNECT;
        } else {
            this.mWorkMode &= -129;
        }
        return this;
    }

    public boolean isSupportMultiDeviceConnect() {
        return (this.mWorkMode & WORK_MODE_MULTI_DEVICE_CONNECT) > 0;
    }
}
