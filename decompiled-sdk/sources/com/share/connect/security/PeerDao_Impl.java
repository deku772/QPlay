package com.share.connect.security;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PeerDao_Impl implements com.share.connect.security.PeerDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter<com.share.connect.security.Peer> __insertionAdapterOfPeer;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateLast;

    public PeerDao_Impl(androidx.room.RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPeer = new androidx.room.EntityInsertionAdapter<com.share.connect.security.Peer>(__db) { // from class: com.share.connect.security.PeerDao_Impl.1
            public java.lang.String createQuery() {
                return "INSERT OR REPLACE INTO `Peer` (`id`,`auth_key`,`connection_time`) VALUES (?,?,?)";
            }

            public void bind(androidx.sqlite.db.SupportSQLiteStatement stmt, com.share.connect.security.Peer value) {
                if (value.id == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.id);
                }
                if (value.authKey == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.authKey);
                }
                stmt.bindLong(3, value.connectionTime);
            }
        };
        this.__preparedStmtOfUpdateLast = new androidx.room.SharedSQLiteStatement(__db) { // from class: com.share.connect.security.PeerDao_Impl.2
            public java.lang.String createQuery() {
                return "UPDATE peer SET connection_time= CASE WHEN id=? THEN 1 ELSE 0 END";
            }
        };
        this.__preparedStmtOfDelete = new androidx.room.SharedSQLiteStatement(__db) { // from class: com.share.connect.security.PeerDao_Impl.3
            public java.lang.String createQuery() {
                return "DELETE FROM peer WHERE id=?";
            }
        };
    }

    @Override // com.share.connect.security.PeerDao
    public long insert(com.share.connect.security.Peer peer) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long _result = this.__insertionAdapterOfPeer.insertAndReturnId(peer);
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.share.connect.security.PeerDao
    public int updateLast(java.lang.String id) {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement _stmt = this.__preparedStmtOfUpdateLast.acquire();
        if (id == null) {
            _stmt.bindNull(1);
        } else {
            _stmt.bindString(1, id);
        }
        this.__db.beginTransaction();
        try {
            int _result = _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return _result;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateLast.release(_stmt);
        }
    }

    @Override // com.share.connect.security.PeerDao
    public void delete(java.lang.String id) {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement _stmt = this.__preparedStmtOfDelete.acquire();
        if (id == null) {
            _stmt.bindNull(1);
        } else {
            _stmt.bindString(1, id);
        }
        this.__db.beginTransaction();
        try {
            _stmt.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDelete.release(_stmt);
        }
    }

    @Override // com.share.connect.security.PeerDao
    public com.share.connect.security.Peer get(java.lang.String id) {
        com.share.connect.security.Peer _result;
        androidx.room.RoomSQLiteQuery _statement = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM peer WHERE id=?", 1);
        if (id == null) {
            _statement.bindNull(1);
        } else {
            _statement.bindString(1, id);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor _cursor = androidx.room.util.DBUtil.query(this.__db, _statement, false, (android.os.CancellationSignal) null);
        try {
            int _cursorIndexOfId = androidx.room.util.CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfAuthKey = androidx.room.util.CursorUtil.getColumnIndexOrThrow(_cursor, "auth_key");
            int _cursorIndexOfConnectionTime = androidx.room.util.CursorUtil.getColumnIndexOrThrow(_cursor, "connection_time");
            if (_cursor.moveToFirst()) {
                _result = new com.share.connect.security.Peer();
                if (_cursor.isNull(_cursorIndexOfId)) {
                    _result.id = null;
                } else {
                    _result.id = _cursor.getString(_cursorIndexOfId);
                }
                if (_cursor.isNull(_cursorIndexOfAuthKey)) {
                    _result.authKey = null;
                } else {
                    _result.authKey = _cursor.getString(_cursorIndexOfAuthKey);
                }
                _result.connectionTime = _cursor.getLong(_cursorIndexOfConnectionTime);
            } else {
                _result = null;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    @Override // com.share.connect.security.PeerDao
    public com.share.connect.security.Peer getLast() {
        com.share.connect.security.Peer _result;
        androidx.room.RoomSQLiteQuery _statement = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM peer ORDER BY connection_time DESC LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor _cursor = androidx.room.util.DBUtil.query(this.__db, _statement, false, (android.os.CancellationSignal) null);
        try {
            int _cursorIndexOfId = androidx.room.util.CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            int _cursorIndexOfAuthKey = androidx.room.util.CursorUtil.getColumnIndexOrThrow(_cursor, "auth_key");
            int _cursorIndexOfConnectionTime = androidx.room.util.CursorUtil.getColumnIndexOrThrow(_cursor, "connection_time");
            if (_cursor.moveToFirst()) {
                _result = new com.share.connect.security.Peer();
                if (_cursor.isNull(_cursorIndexOfId)) {
                    _result.id = null;
                } else {
                    _result.id = _cursor.getString(_cursorIndexOfId);
                }
                if (_cursor.isNull(_cursorIndexOfAuthKey)) {
                    _result.authKey = null;
                } else {
                    _result.authKey = _cursor.getString(_cursorIndexOfAuthKey);
                }
                _result.connectionTime = _cursor.getLong(_cursorIndexOfConnectionTime);
            } else {
                _result = null;
            }
            return _result;
        } finally {
            _cursor.close();
            _statement.release();
        }
    }

    public static java.util.List<java.lang.Class<?>> getRequiredConverters() {
        return java.util.Collections.emptyList();
    }
}
