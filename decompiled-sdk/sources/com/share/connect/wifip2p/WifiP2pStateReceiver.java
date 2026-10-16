package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class WifiP2pStateReceiver extends android.content.BroadcastReceiver {
    private static final java.lang.String TAG = "WifiP2pStateReceiver";
    private boolean mIsRegistered = false;
    private com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener mOnConnectionChangedListener;
    private com.share.connect.wifip2p.WifiP2pStateReceiver.OnPeersChangedListener mOnPeersChangedListener;
    private com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener mOnThisDeviceChangedListener;

    interface OnConnectionChangedListener {
        void onConnectionChanged(android.net.wifi.p2p.WifiP2pInfo wifiP2pInfo, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup, android.net.NetworkInfo networkInfo);
    }

    interface OnPeersChangedListener {
        void onPeersChanged(android.net.wifi.p2p.WifiP2pDeviceList wifiP2pDeviceList);
    }

    interface OnThisDeviceChangedListener {
        void onThisDeviceChanged(android.net.wifi.p2p.WifiP2pDevice wifiP2pDevice);
    }

    WifiP2pStateReceiver() {
    }

    void setOnPeersChangedListener(com.share.connect.wifip2p.WifiP2pStateReceiver.OnPeersChangedListener listener) {
        this.mOnPeersChangedListener = listener;
    }

    void setOnConnectionChangedListener(com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener listener) {
        this.mOnConnectionChangedListener = listener;
    }

    void setOnThisDeviceChangedListener(com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener listener) {
        this.mOnThisDeviceChangedListener = listener;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        java.lang.String action = intent.getAction();
        com.easy.logger.EasyLog.i(TAG, "WifiP2pStateReceiver: action:" + action + ", isInitialStickyBroadcast=" + isInitialStickyBroadcast());
        if ("android.net.wifi.p2p.STATE_CHANGED".equals(action)) {
            int state = intent.getIntExtra("wifi_p2p_state", -1);
            com.easy.logger.EasyLog.i(TAG, "onReceive: STATE_CHANGED " + state);
            return;
        }
        if ("android.net.wifi.p2p.PEERS_CHANGED".equals(action)) {
            android.net.wifi.p2p.WifiP2pDeviceList deviceList = (android.net.wifi.p2p.WifiP2pDeviceList) intent.getParcelableExtra("wifiP2pDeviceList");
            if (deviceList != null) {
                java.lang.StringBuilder builder = new java.lang.StringBuilder("Peers changed: ");
                for (android.net.wifi.p2p.WifiP2pDevice device : deviceList.getDeviceList()) {
                    builder.append("\n").append(device.deviceAddress).append(" ").append(device.deviceName);
                }
                com.easy.logger.EasyLog.i(TAG, builder.toString());
                com.share.connect.wifip2p.WifiP2pStateReceiver.OnPeersChangedListener onPeersChangedListener = this.mOnPeersChangedListener;
                if (onPeersChangedListener != null) {
                    onPeersChangedListener.onPeersChanged(deviceList);
                    return;
                }
                return;
            }
            com.easy.logger.EasyLog.i(TAG, "onReceive: WIFI_P2P_PEERS_CHANGED_ACTION deviceList is null ");
            return;
        }
        if ("android.net.wifi.p2p.CONNECTION_STATE_CHANGE".equals(action)) {
            android.net.wifi.p2p.WifiP2pInfo p2pInfo = (android.net.wifi.p2p.WifiP2pInfo) intent.getParcelableExtra("wifiP2pInfo");
            android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup = (android.net.wifi.p2p.WifiP2pGroup) intent.getParcelableExtra("p2pGroupInfo");
            android.net.NetworkInfo networkInfo = (android.net.NetworkInfo) intent.getParcelableExtra("networkInfo");
            com.easy.logger.EasyLog.i(TAG, "Null check: p2pInfo: " + (p2pInfo != null) + ", wifiP2pGroup: " + (wifiP2pGroup != null) + ", networkInfo: " + (networkInfo != null));
            if (p2pInfo != null) {
                com.easy.logger.EasyLog.i(TAG, "p2pInfo: groupFormed: " + p2pInfo.groupFormed + ", isGroupOwner: " + p2pInfo.isGroupOwner);
            }
            if (wifiP2pGroup != null) {
                com.easy.logger.EasyLog.i(TAG, "networkInfo: " + networkInfo + "\nwifiP2pGroup: " + wifiP2pGroup.getNetworkName() + ", " + (wifiP2pGroup.getOwner() != null ? wifiP2pGroup.getOwner().deviceAddress : "null") + "\nClient: " + getClientInfo(wifiP2pGroup.getClientList()));
            }
            com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener onConnectionChangedListener = this.mOnConnectionChangedListener;
            if (onConnectionChangedListener != null) {
                onConnectionChangedListener.onConnectionChanged(p2pInfo, wifiP2pGroup, networkInfo);
                return;
            }
            return;
        }
        if ("android.net.wifi.p2p.THIS_DEVICE_CHANGED".equals(action)) {
            android.net.wifi.p2p.WifiP2pDevice wifiP2pDevice = (android.net.wifi.p2p.WifiP2pDevice) intent.getParcelableExtra("wifiP2pDevice");
            if (com.easy.logger.BuildConfig.DEBUG) {
                com.easy.logger.EasyLog.d(TAG, "wifiP2pDevice: " + wifiP2pDevice);
            }
            if (wifiP2pDevice != null) {
                com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener onThisDeviceChangedListener = this.mOnThisDeviceChangedListener;
                if (onThisDeviceChangedListener != null) {
                    onThisDeviceChangedListener.onThisDeviceChanged(wifiP2pDevice);
                    return;
                }
                return;
            }
            com.easy.logger.EasyLog.d(TAG, "wifiP2pDevice is null");
        }
    }

    private android.content.IntentFilter buildWifiP2pObserverFilter() {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.net.wifi.p2p.STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.p2p.PEERS_CHANGED");
        intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.p2p.THIS_DEVICE_CHANGED");
        return intentFilter;
    }

    synchronized void register(android.content.Context context, boolean isRegister) {
        if (isRegister) {
            if (this.mIsRegistered) {
                try {
                    context.getApplicationContext().unregisterReceiver(this);
                } catch (java.lang.IllegalArgumentException e) {
                    com.easy.logger.EasyLog.e(TAG, e.toString());
                }
            }
            context.getApplicationContext().registerReceiver(this, buildWifiP2pObserverFilter());
            this.mIsRegistered = isRegister;
        } else {
            try {
                context.getApplicationContext().unregisterReceiver(this);
            } catch (java.lang.IllegalArgumentException e2) {
                com.easy.logger.EasyLog.e(TAG, e2.toString());
            }
            this.mIsRegistered = isRegister;
        }
    }

    private java.lang.String getClientInfo(java.util.Collection<android.net.wifi.p2p.WifiP2pDevice> clients) {
        java.lang.StringBuilder builder = new java.lang.StringBuilder();
        if (clients != null && !clients.isEmpty()) {
            for (android.net.wifi.p2p.WifiP2pDevice device : clients) {
                builder.append(device.deviceName).append(", ").append(device.deviceAddress).append(", ").append(device.status).append("\n");
            }
        }
        return builder.toString();
    }
}
