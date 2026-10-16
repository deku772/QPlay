package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ShareLinkObserver extends android.os.IInterface {
    void onAuthenticationOk() throws android.os.RemoteException;

    void onConnectFailed(int i) throws android.os.RemoteException;

    void onConnected() throws android.os.RemoteException;

    void onDeviceDiscover(boolean z, com.share.connect.Device device) throws android.os.RemoteException;

    void onDisconnected(boolean z) throws android.os.RemoteException;

    void onOpenResult(boolean z) throws android.os.RemoteException;

    void onProgress(int i) throws android.os.RemoteException;

    void onReconfigureWifi(com.share.connect.WifiOwnerConfig wifiOwnerConfig) throws android.os.RemoteException;

    void onScanResult(boolean z) throws android.os.RemoteException;

    int onSelectWorkMode(int i) throws android.os.RemoteException;

    void onUserInterventionNeeded(boolean z) throws android.os.RemoteException;

    void receivedClientAddress(java.lang.String str, int i) throws android.os.RemoteException;

    void receivedClientHello(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i) throws android.os.RemoteException;

    void receivedClientInfo(java.lang.String str, java.lang.String str2, java.lang.String str3) throws android.os.RemoteException;

    public static class Default implements com.share.connect.ShareLinkObserver {
        @Override // com.share.connect.ShareLinkObserver
        public void onOpenResult(boolean isSuccess) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onScanResult(boolean isSuccess) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onDeviceDiscover(boolean isMatch, com.share.connect.Device device) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void receivedClientInfo(java.lang.String clientId, java.lang.String model, java.lang.String manufacturers) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onConnected() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void receivedClientAddress(java.lang.String clientP2pAddress, int selectedWorkMode) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void receivedClientHello(java.lang.String clientId, java.lang.String clientModel, java.lang.String connectionType, java.lang.String productName, int protocolVersion) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onAuthenticationOk() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onReconfigureWifi(com.share.connect.WifiOwnerConfig config) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onDisconnected(boolean isUserCloseWifi) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onConnectFailed(int reason) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onProgress(int step) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onUserInterventionNeeded(boolean isTimeout) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public int onSelectWorkMode(int supportedWorkModes) throws android.os.RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.ShareLinkObserver {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.ShareLinkObserver";
        static final int TRANSACTION_onAuthenticationOk = 8;
        static final int TRANSACTION_onConnectFailed = 11;
        static final int TRANSACTION_onConnected = 5;
        static final int TRANSACTION_onDeviceDiscover = 3;
        static final int TRANSACTION_onDisconnected = 10;
        static final int TRANSACTION_onOpenResult = 1;
        static final int TRANSACTION_onProgress = 12;
        static final int TRANSACTION_onReconfigureWifi = 9;
        static final int TRANSACTION_onScanResult = 2;
        static final int TRANSACTION_onSelectWorkMode = 14;
        static final int TRANSACTION_onUserInterventionNeeded = 13;
        static final int TRANSACTION_receivedClientAddress = 6;
        static final int TRANSACTION_receivedClientHello = 7;
        static final int TRANSACTION_receivedClientInfo = 4;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.ShareLinkObserver asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.ShareLinkObserver)) {
                return (com.share.connect.ShareLinkObserver) iin;
            }
            return new com.share.connect.ShareLinkObserver.Stub.Proxy(obj);
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException {
            boolean _arg0;
            com.share.connect.Device _arg1;
            com.share.connect.WifiOwnerConfig _arg02;
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    _arg0 = data.readInt() != 0;
                    onOpenResult(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    _arg0 = data.readInt() != 0;
                    onScanResult(_arg0);
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    _arg0 = data.readInt() != 0;
                    if (data.readInt() != 0) {
                        _arg1 = com.share.connect.Device.CREATOR.createFromParcel(data);
                    } else {
                        _arg1 = null;
                    }
                    onDeviceDiscover(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg03 = data.readString();
                    java.lang.String _arg12 = data.readString();
                    java.lang.String _arg2 = data.readString();
                    receivedClientInfo(_arg03, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    onConnected();
                    reply.writeNoException();
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg04 = data.readString();
                    int _arg13 = data.readInt();
                    receivedClientAddress(_arg04, _arg13);
                    reply.writeNoException();
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg05 = data.readString();
                    java.lang.String _arg14 = data.readString();
                    java.lang.String _arg22 = data.readString();
                    java.lang.String _arg3 = data.readString();
                    int _arg4 = data.readInt();
                    receivedClientHello(_arg05, _arg14, _arg22, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onAuthenticationOk();
                    reply.writeNoException();
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg02 = com.share.connect.WifiOwnerConfig.CREATOR.createFromParcel(data);
                    } else {
                        _arg02 = null;
                    }
                    onReconfigureWifi(_arg02);
                    reply.writeNoException();
                    if (_arg02 != null) {
                        reply.writeInt(1);
                        _arg02.writeToParcel(reply, 1);
                    } else {
                        reply.writeInt(0);
                    }
                    return true;
                case 10:
                    data.enforceInterface(DESCRIPTOR);
                    _arg0 = data.readInt() != 0;
                    onDisconnected(_arg0);
                    reply.writeNoException();
                    return true;
                case 11:
                    data.enforceInterface(DESCRIPTOR);
                    onConnectFailed(data.readInt());
                    reply.writeNoException();
                    return true;
                case 12:
                    data.enforceInterface(DESCRIPTOR);
                    onProgress(data.readInt());
                    reply.writeNoException();
                    return true;
                case 13:
                    data.enforceInterface(DESCRIPTOR);
                    _arg0 = data.readInt() != 0;
                    onUserInterventionNeeded(_arg0);
                    reply.writeNoException();
                    return true;
                case 14:
                    data.enforceInterface(DESCRIPTOR);
                    int _result = onSelectWorkMode(data.readInt());
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements com.share.connect.ShareLinkObserver {
            public static com.share.connect.ShareLinkObserver sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onOpenResult(boolean isSuccess) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isSuccess ? 1 : 0);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onOpenResult(isSuccess);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onScanResult(boolean isSuccess) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isSuccess ? 1 : 0);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onScanResult(isSuccess);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onDeviceDiscover(boolean isMatch, com.share.connect.Device device) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isMatch ? 1 : 0);
                    if (device != null) {
                        _data.writeInt(1);
                        device.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onDeviceDiscover(isMatch, device);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void receivedClientInfo(java.lang.String clientId, java.lang.String model, java.lang.String manufacturers) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeString(clientId);
                    _data.writeString(model);
                    _data.writeString(manufacturers);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().receivedClientInfo(clientId, model, manufacturers);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onConnected() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onConnected();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void receivedClientAddress(java.lang.String clientP2pAddress, int selectedWorkMode) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeString(clientP2pAddress);
                    _data.writeInt(selectedWorkMode);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().receivedClientAddress(clientP2pAddress, selectedWorkMode);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void receivedClientHello(java.lang.String clientId, java.lang.String clientModel, java.lang.String connectionType, java.lang.String productName, int protocolVersion) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeString(clientId);
                    _data.writeString(clientModel);
                    _data.writeString(connectionType);
                    _data.writeString(productName);
                    _data.writeInt(protocolVersion);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().receivedClientHello(clientId, clientModel, connectionType, productName, protocolVersion);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onAuthenticationOk() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onAuthenticationOk();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onReconfigureWifi(com.share.connect.WifiOwnerConfig config) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    if (config != null) {
                        _data.writeInt(1);
                        config.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onReconfigureWifi(config);
                        return;
                    }
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        config.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onDisconnected(boolean isUserCloseWifi) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isUserCloseWifi ? 1 : 0);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onDisconnected(isUserCloseWifi);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onConnectFailed(int reason) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(reason);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onConnectFailed(reason);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onProgress(int step) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(step);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onProgress(step);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public void onUserInterventionNeeded(boolean isTimeout) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(isTimeout ? 1 : 0);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onUserInterventionNeeded(isTimeout);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ShareLinkObserver
            public int onSelectWorkMode(int supportedWorkModes) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ShareLinkObserver.Stub.DESCRIPTOR);
                    _data.writeInt(supportedWorkModes);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status && com.share.connect.ShareLinkObserver.Stub.getDefaultImpl() != null) {
                        return com.share.connect.ShareLinkObserver.Stub.getDefaultImpl().onSelectWorkMode(supportedWorkModes);
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.ShareLinkObserver impl) {
            if (com.share.connect.ShareLinkObserver.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.ShareLinkObserver.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.ShareLinkObserver getDefaultImpl() {
            return com.share.connect.ShareLinkObserver.Stub.Proxy.sDefaultImpl;
        }
    }
}
