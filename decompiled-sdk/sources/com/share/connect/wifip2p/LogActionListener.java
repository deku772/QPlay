package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class LogActionListener implements android.net.wifi.p2p.WifiP2pManager.ActionListener {
    private java.lang.String mActionName;
    private java.lang.String mTag;

    public LogActionListener(java.lang.String tag, java.lang.String actionName) {
        this.mTag = tag;
        this.mActionName = actionName;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onSuccess() {
        com.easy.logger.EasyLog.i(this.mTag, this.mActionName + " onSuccess.");
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onFailure(int reason) {
        com.easy.logger.EasyLog.w(this.mTag, this.mActionName + " onFailure with reason: " + reason);
    }
}
