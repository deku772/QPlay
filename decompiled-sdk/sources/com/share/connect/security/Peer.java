package com.share.connect.security;

@androidx.room.Entity
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class Peer {

    @androidx.room.ColumnInfo(name = "auth_key")
    public java.lang.String authKey;

    @androidx.room.ColumnInfo(name = "connection_time")
    public long connectionTime;

    @androidx.annotation.NonNull
    @androidx.room.PrimaryKey
    public java.lang.String id;
}
