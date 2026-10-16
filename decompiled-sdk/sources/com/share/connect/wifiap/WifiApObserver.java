package com.share.connect.wifiap;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface WifiApObserver extends android.os.IInterface {
    void onAcceptFailed() throws android.os.RemoteException;

    void onApCreateFailed() throws android.os.RemoteException;

    void onApCreated(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i) throws android.os.RemoteException;

    void onConnected() throws android.os.RemoteException;

    void onDisconnected(boolean z) throws android.os.RemoteException;

    void onOpenFailed() throws android.os.RemoteException;

    void onOpenSuccess() throws android.os.RemoteException;

    public static class Default implements com.share.connect.wifiap.WifiApObserver {
        @Override // com.share.connect.wifiap.WifiApObserver
        public void onOpenSuccess() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onOpenFailed() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onApCreated(java.lang.String localAddress, java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onApCreateFailed() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onConnected() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onDisconnected(boolean isUserClose) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onAcceptFailed() throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.wifiap.WifiApObserver {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.wifiap.WifiApObserver";
        static final int TRANSACTION_onAcceptFailed = 7;
        static final int TRANSACTION_onApCreateFailed = 4;
        static final int TRANSACTION_onApCreated = 3;
        static final int TRANSACTION_onConnected = 5;
        static final int TRANSACTION_onDisconnected = 6;
        static final int TRANSACTION_onOpenFailed = 2;
        static final int TRANSACTION_onOpenSuccess = 1;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.wifiap.WifiApObserver asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.wifiap.WifiApObserver)) {
                return (com.share.connect.wifiap.WifiApObserver) iin;
            }
            return new com.share.connect.wifiap.WifiApObserver.Stub.Proxy(obj);
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException {
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onOpenSuccess();
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    onOpenFailed();
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg0 = data.readString();
                    java.lang.String _arg1 = data.readString();
                    java.lang.String _arg2 = data.readString();
                    java.lang.String _arg3 = data.readString();
                    int _arg4 = data.readInt();
                    onApCreated(_arg0, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    onApCreateFailed();
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onConnected();
                    reply.writeNoException();
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _arg02 = data.readInt() != 0;
                    onDisconnected(_arg02);
                    reply.writeNoException();
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onAcceptFailed();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements com.share.connect.wifiap.WifiApObserver {
            public static com.share.connect.wifiap.WifiApObserver sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onOpenSuccess() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onOpenSuccess();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onOpenFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onOpenFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onApCreated(java.lang.String localAddress, java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    _data.writeString(localAddress);
                    _data.writeString(ssid);
                    _data.writeString(password);
                    _data.writeString(macAddress);
                    _data.writeInt(frequency);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onApCreated(localAddress, ssid, password, macAddress, frequency);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onApCreateFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onApCreateFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onConnected() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onConnected();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onDisconnected(boolean isUserClose) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isUserClose ? 1 : 0);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onDisconnected(isUserClose);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifiap.WifiApObserver
            public void onAcceptFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifiap.WifiApObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifiap.WifiApObserver.Stub.getDefaultImpl().onAcceptFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.wifiap.WifiApObserver impl) {
            if (com.share.connect.wifiap.WifiApObserver.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.wifiap.WifiApObserver.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.wifiap.WifiApObserver getDefaultImpl() {
            return com.share.connect.wifiap.WifiApObserver.Stub.Proxy.sDefaultImpl;
        }
    }
}
