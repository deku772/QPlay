package com.share.connect.wifiap;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IWifiAp extends android.os.IInterface {
    void cancelConnect() throws android.os.RemoteException;

    void close() throws android.os.RemoteException;

    void createSoftAp(int i, java.lang.String str, java.lang.String str2, boolean z, boolean z2) throws android.os.RemoteException;

    boolean isUserClose() throws android.os.RemoteException;

    void open() throws android.os.RemoteException;

    void registerWifiApObserver(com.share.connect.wifiap.WifiApObserver wifiApObserver) throws android.os.RemoteException;

    void unregisterWifiApObserver(com.share.connect.wifiap.WifiApObserver wifiApObserver) throws android.os.RemoteException;

    public static class Default implements com.share.connect.wifiap.IWifiAp {
        @Override // com.share.connect.wifiap.IWifiAp
        public void open() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void close() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void createSoftAp(int channel, java.lang.String ssid, java.lang.String password, boolean isApStaCoexist, boolean ssidNeedPrefix) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void cancelConnect() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public boolean isUserClose() throws android.os.RemoteException {
            return false;
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void registerWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void unregisterWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.wifiap.IWifiAp {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.wifiap.IWifiAp";
        static final int TRANSACTION_cancelConnect = 4;
        static final int TRANSACTION_close = 2;
        static final int TRANSACTION_createSoftAp = 3;
        static final int TRANSACTION_isUserClose = 5;
        static final int TRANSACTION_open = 1;
        static final int TRANSACTION_registerWifiApObserver = 6;
        static final int TRANSACTION_unregisterWifiApObserver = 7;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.wifiap.IWifiAp asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.wifiap.IWifiAp)) {
                return (com.share.connect.wifiap.IWifiAp) iin;
            }
            return new com.share.connect.wifiap.IWifiAp.Stub.Proxy(obj);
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
                    createSoftAp(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    cancelConnect();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsUserClose = isUserClose();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsUserClose ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    registerWifiApObserver(com.share.connect.wifiap.WifiApObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    unregisterWifiApObserver(com.share.connect.wifiap.WifiApObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements com.share.connect.wifiap.IWifiAp {
            public static com.share.connect.wifiap.IWifiAp sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public void open() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().open();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public void close() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().close();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public void createSoftAp(int channel, java.lang.String ssid, java.lang.String password, boolean isApStaCoexist, boolean ssidNeedPrefix) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    _data.writeInt(channel);
                    _data.writeString(ssid);
                    _data.writeString(password);
                    int i = 1;
                    _data.writeInt(isApStaCoexist ? 1 : 0);
                    if (!ssidNeedPrefix) {
                        i = 0;
                    }
                    _data.writeInt(i);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().createSoftAp(channel, ssid, password, isApStaCoexist, ssidNeedPrefix);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public void cancelConnect() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().cancelConnect();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public boolean isUserClose() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        return com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().isUserClose();
                    }
                    _reply.readException();
                    boolean _status2 = _reply.readInt() != 0;
                    return _status2;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public void registerWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().registerWifiApObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.IWifiAp
            public void unregisterWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.IWifiAp.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.IWifiAp.Stub.getDefaultImpl().unregisterWifiApObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.wifiap.IWifiAp impl) {
            if (com.share.connect.wifiap.IWifiAp.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.wifiap.IWifiAp.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.wifiap.IWifiAp getDefaultImpl() {
            return com.share.connect.wifiap.IWifiAp.Stub.Proxy.sDefaultImpl;
        }
    }
}
