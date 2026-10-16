package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AOAAccessoryReceiver extends android.content.BroadcastReceiver {
    private static final java.lang.String TAG = "AOAAccessoryReceiver";
    private android.content.Context mContext;
    private boolean mRegistered;

    public AOAAccessoryReceiver() {
        this.mContext = null;
        this.mRegistered = false;
    }

    public AOAAccessoryReceiver(android.content.Context context) {
        this.mContext = null;
        this.mRegistered = false;
        this.mContext = context;
    }

    public synchronized void registerReceiver() {
        if (!this.mRegistered) {
            com.easy.logger.EasyLog.d(TAG, "registerReceiver");
            android.content.IntentFilter filter = new android.content.IntentFilter();
            filter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            filter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            this.mContext.registerReceiver(this, filter);
            this.mRegistered = true;
        }
    }

    public synchronized void unregisterReceiver() {
        if (this.mRegistered) {
            try {
                com.easy.logger.EasyLog.d(TAG, "unregisterReceiver");
                this.mContext.unregisterReceiver(this);
            } catch (java.lang.IllegalArgumentException e) {
                com.easy.logger.EasyLog.e(TAG, "Failed to unregister receiver: " + e);
            }
            this.mRegistered = false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        java.lang.String action = intent.getAction();
        com.easy.logger.EasyLog.d(TAG, action);
        try {
            if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) {
                com.easy.logger.EasyLog.i(TAG, "USB Device Attached, current state:" + com.share.connect.ConnectState.getInstance().getCurrentState());
                com.ucar.connect.aoa.AOAConnectManager.getInstance().cancelDeviceReattachTimer();
                if (com.share.connect.ConnectState.getInstance().isUsbConnecting() || com.share.connect.ConnectState.getInstance().isIdle()) {
                    com.ucar.connect.aoa.AOAConnectManager.getInstance().startAOAConnectThread();
                }
            } else if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                com.easy.logger.EasyLog.i(TAG, "USB Device Detached, current state:" + com.share.connect.ConnectState.getInstance().getCurrentState());
                if (com.share.connect.ConnectState.getInstance().isUsbConnecting()) {
                    com.ucar.connect.aoa.AOAConnectManager.getInstance().scheduleDeviceReattachTimer();
                } else {
                    android.hardware.usb.UsbDevice device = (android.hardware.usb.UsbDevice) intent.getParcelableExtra("device");
                    if (com.ucar.connect.aoa.AOAHostSetup.getInstance().isSameDeviceUnsafe(device)) {
                        com.ucar.connect.aoa.AOAConnectManager.getInstance().stopAOAConnectThread();
                        com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyUsbDeviceDetached();
                    }
                }
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.d(TAG, "get unknown exception", e);
        }
    }
}
