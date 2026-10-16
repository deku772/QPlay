package com.share.connect.security;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PeerDatabase_Impl extends com.share.connect.security.PeerDatabase {
    private volatile com.share.connect.security.PeerDao _peerDao;

    protected androidx.sqlite.db.SupportSQLiteOpenHelper createOpenHelper(androidx.room.DatabaseConfiguration configuration) {
        androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration _sqliteConfig = androidx.sqlite.db.SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new androidx.room.RoomOpenHelper(configuration, new androidx.room.RoomOpenHelper.Delegate(1) { // from class: com.share.connect.security.PeerDatabase_Impl.1
            public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `Peer` (`id` TEXT NOT NULL, `auth_key` TEXT, `connection_time` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4243c174af6db32a5c9f09d053c8940f')");
            }

            public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase _db) {
                _db.execSQL("DROP TABLE IF EXISTS `Peer`");
                if (com.share.connect.security.PeerDatabase_Impl.this.mCallbacks != null) {
                    int _size = com.share.connect.security.PeerDatabase_Impl.this.mCallbacks.size();
                    for (int _i = 0; _i < _size; _i++) {
                        ((androidx.room.RoomDatabase.Callback) com.share.connect.security.PeerDatabase_Impl.this.mCallbacks.get(_i)).onDestructiveMigration(_db);
                    }
                }
            }

            protected void onCreate(androidx.sqlite.db.SupportSQLiteDatabase _db) {
                if (com.share.connect.security.PeerDatabase_Impl.this.mCallbacks != null) {
                    int _size = com.share.connect.security.PeerDatabase_Impl.this.mCallbacks.size();
                    for (int _i = 0; _i < _size; _i++) {
                        ((androidx.room.RoomDatabase.Callback) com.share.connect.security.PeerDatabase_Impl.this.mCallbacks.get(_i)).onCreate(_db);
                    }
                }
            }

            public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase _db) {
                com.share.connect.security.PeerDatabase_Impl.this.mDatabase = _db;
                com.share.connect.security.PeerDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (com.share.connect.security.PeerDatabase_Impl.this.mCallbacks != null) {
                    int _size = com.share.connect.security.PeerDatabase_Impl.this.mCallbacks.size();
                    for (int _i = 0; _i < _size; _i++) {
                        ((androidx.room.RoomDatabase.Callback) com.share.connect.security.PeerDatabase_Impl.this.mCallbacks.get(_i)).onOpen(_db);
                    }
                }
            }

            public void onPreMigrate(androidx.sqlite.db.SupportSQLiteDatabase _db) {
                androidx.room.util.DBUtil.dropFtsSyncTriggers(_db);
            }

            public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase _db) {
            }

            protected androidx.room.RoomOpenHelper.ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase _db) {
                java.util.HashMap<java.lang.String, androidx.room.util.TableInfo.Column> _columnsPeer = new java.util.HashMap<>(3);
                _columnsPeer.put("id", new androidx.room.util.TableInfo.Column("id", "TEXT", true, 1, (java.lang.String) null, 1));
                _columnsPeer.put("auth_key", new androidx.room.util.TableInfo.Column("auth_key", "TEXT", false, 0, (java.lang.String) null, 1));
                _columnsPeer.put("connection_time", new androidx.room.util.TableInfo.Column("connection_time", "INTEGER", true, 0, (java.lang.String) null, 1));
                java.util.HashSet<androidx.room.util.TableInfo.ForeignKey> _foreignKeysPeer = new java.util.HashSet<>(0);
                java.util.HashSet<androidx.room.util.TableInfo.Index> _indicesPeer = new java.util.HashSet<>(0);
                androidx.room.util.TableInfo _infoPeer = new androidx.room.util.TableInfo("Peer", _columnsPeer, _foreignKeysPeer, _indicesPeer);
                androidx.room.util.TableInfo _existingPeer = androidx.room.util.TableInfo.read(_db, "Peer");
                if (!_infoPeer.equals(_existingPeer)) {
                    return new androidx.room.RoomOpenHelper.ValidationResult(false, "Peer(com.share.connect.security.Peer).\n Expected:\n" + _infoPeer + "\n Found:\n" + _existingPeer);
                }
                return new androidx.room.RoomOpenHelper.ValidationResult(true, (java.lang.String) null);
            }
        }, "4243c174af6db32a5c9f09d053c8940f", "d4081c6b96ff6901349afea96b2e0acf")).build();
        androidx.sqlite.db.SupportSQLiteOpenHelper _helper = configuration.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    protected androidx.room.InvalidationTracker createInvalidationTracker() {
        java.util.HashMap<java.lang.String, java.lang.String> _shadowTablesMap = new java.util.HashMap<>(0);
        java.util.HashMap<java.lang.String, java.util.Set<java.lang.String>> _viewTables = new java.util.HashMap<>(0);
        return new androidx.room.InvalidationTracker(this, _shadowTablesMap, _viewTables, new java.lang.String[]{"Peer"});
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        androidx.sqlite.db.SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `Peer`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    protected java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> getRequiredTypeConverters() {
        java.util.HashMap<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> _typeConvertersMap = new java.util.HashMap<>();
        _typeConvertersMap.put(com.share.connect.security.PeerDao.class, com.share.connect.security.PeerDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // com.share.connect.security.PeerDatabase
    public com.share.connect.security.PeerDao peerDao() {
        com.share.connect.security.PeerDao peerDao;
        if (this._peerDao != null) {
            return this._peerDao;
        }
        synchronized (this) {
            if (this._peerDao == null) {
                this._peerDao = new com.share.connect.security.PeerDao_Impl(this);
            }
            peerDao = this._peerDao;
        }
        return peerDao;
    }
}
