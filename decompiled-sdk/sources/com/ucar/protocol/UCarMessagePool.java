package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class UCarMessagePool {
    private static final com.ucar.protocol.UCarMessagePool INSTANCE = new com.ucar.protocol.UCarMessagePool();
    private static final int POOLED_MESSAGE_COUNT = 20;
    private static final java.lang.String TAG = "UCarMessagePool";
    private final java.util.Stack<com.ucar.protocol.UCarMessage> POOLED_MESSAGES = new java.util.Stack<>();
    private final java.util.Set<java.lang.Integer> POOLED_MESSAGE_TRACK = new java.util.HashSet();

    public static com.ucar.protocol.UCarMessagePool get() {
        return INSTANCE;
    }

    private UCarMessagePool() {
        for (int i = 0; i < 20; i++) {
            com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarMessage.newEmptyMessage(true);
            this.POOLED_MESSAGES.add(message);
            this.POOLED_MESSAGE_TRACK.add(java.lang.Integer.valueOf(message.getPoolTrackId()));
        }
    }

    public synchronized com.ucar.protocol.UCarMessage obtain() {
        if (this.POOLED_MESSAGES.isEmpty()) {
            com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "UCarMessage pool is empty, please check whether release message correctly or not");
            return com.ucar.protocol.UCarMessage.newEmptyMessage(false);
        }
        com.ucar.protocol.UCarMessage message = this.POOLED_MESSAGES.pop();
        this.POOLED_MESSAGE_TRACK.remove(java.lang.Integer.valueOf(message.getPoolTrackId()));
        return message;
    }

    public synchronized void release(com.ucar.protocol.UCarMessage message) {
        if (message.isPooled() && !this.POOLED_MESSAGE_TRACK.contains(java.lang.Integer.valueOf(message.getPoolTrackId()))) {
            this.POOLED_MESSAGES.push(message);
            this.POOLED_MESSAGE_TRACK.add(java.lang.Integer.valueOf(message.getPoolTrackId()));
        }
    }
}
