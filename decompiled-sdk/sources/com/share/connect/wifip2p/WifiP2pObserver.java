package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface WifiP2pObserver extends android.os.IInterface {
    void onAcceptFailed() throws android.os.RemoteException;

    void onConnectFailed() throws android.os.RemoteException;

    void onConnected() throws android.os.RemoteException;

    void onCreateGroupFailed() throws android.os.RemoteException;

    void onDeviceChanged(java.lang.String str) throws android.os.RemoteException;

    void onDisconnected(boolean z) throws android.os.RemoteException;

    void onGroupCreated(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup, int i) throws android.os.RemoteException;

    void onOpenFailed() throws android.os.RemoteException;

    void onOpenSuccess() throws android.os.RemoteException;

    public static class Default implements com.share.connect.wifip2p.WifiP2pObserver {
        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onOpenSuccess() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onOpenFailed() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onDeviceChanged(java.lang.String localMacAddress) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onGroupCreated(android.net.wifi.p2p.WifiP2pGroup group, int frequency) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onConnected() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onDisconnected(boolean isUserClose) throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onCreateGroupFailed() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onAcceptFailed() throws android.os.RemoteException {
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onConnectFailed() throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.wifip2p.WifiP2pObserver {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.wifip2p.WifiP2pObserver";
        static final int TRANSACTION_onAcceptFailed = 8;
        static final int TRANSACTION_onConnectFailed = 9;
        static final int TRANSACTION_onConnected = 5;
        static final int TRANSACTION_onCreateGroupFailed = 7;
        static final int TRANSACTION_onDeviceChanged = 3;
        static final int TRANSACTION_onDisconnected = 6;
        static final int TRANSACTION_onGroupCreated = 4;
        static final int TRANSACTION_onOpenFailed = 2;
        static final int TRANSACTION_onOpenSuccess = 1;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.wifip2p.WifiP2pObserver asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.wifip2p.WifiP2pObserver)) {
                return (com.share.connect.wifip2p.WifiP2pObserver) iin;
            }
            return new com.share.connect.wifip2p.WifiP2pObserver.Stub.Proxy(obj);
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException {
            android.net.wifi.p2p.WifiP2pGroup _arg0;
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
                    java.lang.String _arg02 = data.readString();
                    onDeviceChanged(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = (android.net.wifi.p2p.WifiP2pGroup) android.net.wifi.p2p.WifiP2pGroup.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    int _arg1 = data.readInt();
                    onGroupCreated(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onConnected();
                    reply.writeNoException();
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    boolean _arg03 = data.readInt() != 0;
                    onDisconnected(_arg03);
                    reply.writeNoException();
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    onCreateGroupFailed();
                    reply.writeNoException();
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onAcceptFailed();
                    reply.writeNoException();
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    onConnectFailed();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements com.share.connect.wifip2p.WifiP2pObserver {
            public static com.share.connect.wifip2p.WifiP2pObserver sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onOpenSuccess() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onOpenSuccess();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onOpenFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onOpenFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onDeviceChanged(java.lang.String localMacAddress) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    _data.writeString(localMacAddress);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onDeviceChanged(localMacAddress);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onGroupCreated(android.net.wifi.p2p.WifiP2pGroup group, int frequency) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    if (group != null) {
                        _data.writeInt(1);
                        group.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    _data.writeInt(frequency);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onGroupCreated(group, frequency);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onConnected() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onConnected();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onDisconnected(boolean isUserClose) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isUserClose ? 1 : 0);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onDisconnected(isUserClose);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onCreateGroupFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onCreateGroupFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onAcceptFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onAcceptFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.wifip2p.WifiP2pObserver
            public void onConnectFailed() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.wifip2p.WifiP2pObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status && com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.wifip2p.WifiP2pObserver.Stub.getDefaultImpl().onConnectFailed();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.wifip2p.WifiP2pObserver impl) {
            if (com.share.connect.wifip2p.WifiP2pObserver.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.wifip2p.WifiP2pObserver.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.wifip2p.WifiP2pObserver getDefaultImpl() {
            return com.share.connect.wifip2p.WifiP2pObserver.Stub.Proxy.sDefaultImpl;
        }
    }
}
