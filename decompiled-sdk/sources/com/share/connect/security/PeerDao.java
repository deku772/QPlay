package com.share.connect.security;

@androidx.room.Dao
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface PeerDao {
    @androidx.room.Query("DELETE FROM peer WHERE id=:id")
    void delete(java.lang.String str);

    @androidx.room.Query("SELECT * FROM peer WHERE id=:id")
    com.share.connect.security.Peer get(java.lang.String str);

    @androidx.room.Query("SELECT * FROM peer ORDER BY connection_time DESC LIMIT 1")
    com.share.connect.security.Peer getLast();

    @androidx.room.Insert(onConflict = 1)
    long insert(com.share.connect.security.Peer peer);

    @androidx.room.Query("UPDATE peer SET connection_time= CASE WHEN id=:id THEN 1 ELSE 0 END")
    int updateLast(java.lang.String str);
}
