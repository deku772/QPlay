package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class LatchActionListener extends com.share.connect.wifip2p.LogActionListener {
    private java.util.concurrent.CountDownLatch mLatch;

    LatchActionListener(java.lang.String tag, java.lang.String actionName, java.util.concurrent.CountDownLatch latch) {
        super(tag, actionName);
        if (latch != null) {
            this.mLatch = latch;
            return;
        }
        throw new java.lang.NullPointerException("Parameter latch should not be null.");
    }

    @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onSuccess() {
        super.onSuccess();
        this.mLatch.countDown();
    }

    @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onFailure(int reason) {
        super.onFailure(reason);
        this.mLatch.countDown();
    }
}
