package com.ucar.vehiclesdk.control;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UibcManager {
    private static final java.lang.String JSON_KEY_ACTION_TYPE = "action";
    private static final java.lang.String JSON_KEY_DISPLAY_HEIGHT = "height";
    private static final java.lang.String JSON_KEY_DISPLAY_WIDTH = "width";
    private static final java.lang.String JSON_KEY_EVENT_TYPE = "type";
    private static final java.lang.String JSON_KEY_KEY_CODE = "keycode";
    private static final java.lang.String JSON_KEY_META_STATE = "metaState";
    private static final java.lang.String JSON_KEY_MOTION_EVENT_COUNT = "count";
    private static final java.lang.String TAG = "UibcManager";
    private static final int TYPE_KEY_EVENT = 2;
    private static final int TYPE_TOUCH_EVENT = 1;
    private static final java.lang.String UIBC_SESSION_KEY_ALIAS = "uibc_session_key";
    private int mDisplayHeight;
    private int mDisplayWidth;
    private volatile boolean mIsEncryptionSettled = false;
    private com.ucar.protocol.security.SecurityManager mSecurityManager;
    private java.lang.String mSessionID;
    private int mSourceHeight;
    private int mSourceWidth;

    public void setSessionID(java.lang.String sessionID) {
        this.mSessionID = sessionID;
    }

    public java.lang.String getSessionID() {
        return this.mSessionID;
    }

    public void setSourceWidth(int width) {
        this.mSourceWidth = width;
    }

    public void setSourceHeight(int height) {
        this.mSourceHeight = height;
    }

    public void setDisplayWidth(int width) {
        this.mDisplayWidth = width;
    }

    public void setDisplayHeight(int height) {
        this.mDisplayHeight = height;
    }

    private boolean isEncrypted() {
        return this.mSecurityManager != null;
    }

    private int getTouchCoordinateX(int x) {
        return (int) (((x * 1.0f) / this.mDisplayWidth) * this.mSourceWidth);
    }

    private int getTouchCoordinateY(int y) {
        return (int) (((y * 1.0f) / this.mDisplayHeight) * this.mSourceHeight);
    }

    public boolean sendTouchEvent(int action, int count, int[] trackID, int[] x, int[] y) throws org.json.JSONException {
        if (trackID.length != count || x.length != count || y.length != count) {
            com.easy.logger.EasyLog.e(TAG, "sendTouchEvent failed: count error!");
            return false;
        }
        if (!this.mIsEncryptionSettled) {
            com.easy.logger.EasyLog.e(TAG, "sendTouchEvent failed: encryption is not settled");
            return false;
        }
        if (this.mSourceWidth <= 0 || this.mSourceHeight <= 0) {
            com.easy.logger.EasyLog.e(TAG, "sendTouchEvent failed: source size haven't been initialized!");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "sendTouchEvent, action: " + action);
        org.json.JSONObject json = new org.json.JSONObject();
        try {
            json.put(JSON_KEY_EVENT_TYPE, 1);
            json.put(JSON_KEY_ACTION_TYPE, action);
            json.put(JSON_KEY_DISPLAY_WIDTH, this.mDisplayWidth);
            json.put(JSON_KEY_DISPLAY_HEIGHT, this.mDisplayHeight);
            json.put(JSON_KEY_MOTION_EVENT_COUNT, count);
            for (int i = 0; i < count; i++) {
                int trackId = trackID[i];
                json.put("trackID" + i, trackId);
                int mapx = getTouchCoordinateX(x[i]);
                int mapy = getTouchCoordinateY(y[i]);
                json.put("x" + i, mapx);
                json.put("y" + i, mapy);
                com.easy.logger.EasyLog.d(TAG, "origin point: (" + x[i] + ", " + y[i] + "), display size: (" + this.mDisplayWidth + ", " + this.mDisplayHeight + "), source size: (" + this.mSourceWidth + ", " + this.mSourceHeight + "), mapped point: (" + mapx + ", " + mapy + ")");
            }
            byte[] data = json.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
            if (isEncrypted()) {
                data = this.mSecurityManager.encrypt(data);
            }
            return com.ucarsink.sink.natives.SinkNative.onUibcEvent(this.mSessionID, data);
        } catch (org.json.JSONException e) {
            com.easy.logger.EasyLog.e(TAG, "sendTouchEvent JSONException", e);
            return false;
        }
    }

    public boolean sendKeyEvent(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType action, com.ucar.vehiclesdk.UCarCommon.KeyCodeType keycode, int metaState) throws org.json.JSONException {
        if (action == null || keycode == null || action == com.ucar.vehiclesdk.UCarCommon.KeyEventActionType.KEY_EVENT_ACTION_UNDEFINED || keycode == com.ucar.vehiclesdk.UCarCommon.KeyCodeType.KEY_CODE_UNDEFINED) {
            com.easy.logger.EasyLog.e(TAG, " sendKeyEvent() args error");
            return false;
        }
        if (!this.mIsEncryptionSettled) {
            com.easy.logger.EasyLog.e(TAG, "sendTouchEvent failed: encryption is not settled");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "sendKeyEvent");
        org.json.JSONObject json = new org.json.JSONObject();
        try {
            json.put(JSON_KEY_EVENT_TYPE, 2);
            json.put(JSON_KEY_ACTION_TYPE, action.getValue());
            json.put(JSON_KEY_KEY_CODE, keycode.getValue());
            json.put(JSON_KEY_META_STATE, metaState);
            com.easy.logger.EasyLog.d(TAG, "on key event: " + json);
            byte[] data = json.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
            if (isEncrypted()) {
                data = this.mSecurityManager.encrypt(data);
            }
            return com.ucarsink.sink.natives.SinkNative.onUibcEvent(this.mSessionID, data);
        } catch (org.json.JSONException e) {
            com.easy.logger.EasyLog.e(TAG, "sendKeyEvent JSONException", e);
            return false;
        }
    }

    public void setEncryption(boolean enabled) {
        if (enabled) {
            com.easy.logger.EasyLog.i(TAG, "uibc encryption enabled");
            this.mSecurityManager = new com.ucar.protocol.security.SecurityManager(UIBC_SESSION_KEY_ALIAS);
        } else {
            com.easy.logger.EasyLog.i(TAG, "uibc encryption disabled");
            this.mSecurityManager = null;
        }
        this.mIsEncryptionSettled = true;
    }
}
