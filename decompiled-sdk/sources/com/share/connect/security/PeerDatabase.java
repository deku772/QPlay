package com.share.connect.security;

@androidx.room.Database(entities = {com.share.connect.security.Peer.class}, exportSchema = com.ucar.sdk.BuildConfig.ENABLE_DISPLAY_SIZE_EMULATION, version = 1)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class PeerDatabase extends androidx.room.RoomDatabase {
    public abstract com.share.connect.security.PeerDao peerDao();
}
