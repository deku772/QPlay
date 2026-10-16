package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IWifiP2p extends android.os.IInterface {
    void cancelConnect() throws android.os.RemoteException;

    void close() throws android.os.RemoteException;

    void connectGroupOwner(java.lang.String str, java.lang.String str2, java.lang.String str3, int i) throws android.os.RemoteException;

    void createGroupForClient(int i, java.lang.String str, int i2) throws android.os.RemoteException;

    boolean isUserClose() throws android.os.RemoteException;

    void open() throws android.os.RemoteException;

    void registerWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver wifiP2pObserver) throws android.os.RemoteException;

    void unregisterWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver wifiP2pObserver) throws android.os.RemoteException;

    public static class Default implements com.share.connect.wifip2p.IWifiP2p {
        @Override // com.share.connect.wifip2p.IWifiP2p
        public void open() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void close() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void createGroupForClient(int preferBand, java.lang.String clientMacAddress, int channel) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void connectGroupOwner(java.lang.String ssid, java.lang.String password, java.lang.String address, int frequency) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void cancelConnect() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public boolean isUserClose() throws android.os.RemoteException {
            return false;
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void registerWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void unregisterWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.wifip2p.IWifiP2p {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.wifip2p.IWifiP2p";
        static final int TRANSACTION_cancelConnect = 5;
        static final int TRANSACTION_close = 2;
        static final int TRANSACTION_connectGroupOwner = 4;
        static final int TRANSACTION_createGroupForClient = 3;
        static final int TRANSACTION_isUserClose = 6;
        static final int TRANSACTION_open = 1;
        static final int TRANSACTION_registerWifiP2pObserver = 7;
        static final int TRANSACTION_unregisterWifiP2pObserver = 8;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.wifip2p.IWifiP2p asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.wifip2p.IWifiP2p)) {
                return (com.share.connect.wifip2p.IWifiP2p) iin;
            }
            return new com.share.connect.wifip2p.IWifiP2p.Stub.Proxy(obj);
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    open();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    close();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    createGroupForClient(parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    connectGroupOwner(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    cancelConnect();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsUserClose = isUserClose();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsUserClose ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    registerWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    unregisterWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements com.share.connect.wifip2p.IWifiP2p {
            public static com.share.connect.wifip2p.IWifiP2p sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void open() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().open();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void close() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().close();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void createGroupForClient(int preferBand, java.lang.String clientMacAddress, int channel) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    _data.writeInt(preferBand);
                    _data.writeString(clientMacAddress);
                    _data.writeInt(channel);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().createGroupForClient(preferBand, clientMacAddress, channel);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void connectGroupOwner(java.lang.String ssid, java.lang.String password, java.lang.String address, int frequency) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    _data.writeString(ssid);
                    _data.writeString(password);
                    _data.writeString(address);
                    _data.writeInt(frequency);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().connectGroupOwner(ssid, password, address, frequency);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void cancelConnect() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().cancelConnect();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public boolean isUserClose() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        return com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().isUserClose();
                    }
                    _reply.readException();
                    boolean _status2 = _reply.readInt() != 0;
                    return _status2;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void registerWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().registerWifiP2pObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.IWifiP2p
            public void unregisterWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.IWifiP2p.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.IWifiP2p.Stub.getDefaultImpl().unregisterWifiP2pObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.wifip2p.IWifiP2p impl) {
            if (com.share.connect.wifip2p.IWifiP2p.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.wifip2p.IWifiP2p.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.wifip2p.IWifiP2p getDefaultImpl() {
            return com.share.connect.wifip2p.IWifiP2p.Stub.Proxy.sDefaultImpl;
        }
    }
}
