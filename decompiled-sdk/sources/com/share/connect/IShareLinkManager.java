package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IShareLinkManager extends android.os.IInterface {
    void close() throws android.os.RemoteException;

    void connect(java.lang.String str) throws android.os.RemoteException;

    void disconnect() throws android.os.RemoteException;

    void disconnectBle() throws android.os.RemoteException;

    void enableUsbDeviceScanning(boolean z) throws android.os.RemoteException;

    java.util.Map getDevicesSignal(int i, int i2) throws android.os.RemoteException;

    boolean isDeviceInMatch(java.lang.String str) throws android.os.RemoteException;

    void open(boolean z, int i, int[] iArr, boolean z2, java.lang.String str, java.lang.String str2, boolean z3, boolean z4, java.lang.String str3) throws android.os.RemoteException;

    void registerLinkObserver(com.share.connect.ShareLinkObserver shareLinkObserver) throws android.os.RemoteException;

    void startScan() throws android.os.RemoteException;

    void stopAdvertise() throws android.os.RemoteException;

    void stopScan() throws android.os.RemoteException;

    void unregisterLinkObserver(com.share.connect.ShareLinkObserver shareLinkObserver) throws android.os.RemoteException;

    void updateDayOrNightMode(int i) throws android.os.RemoteException;

    void updatePinCode(java.lang.String str) throws android.os.RemoteException;

    public static class Default implements com.share.connect.IShareLinkManager {
        @Override // com.share.connect.IShareLinkManager
        public void open(boolean isReconnect, int connectType, int[] allowedChannelList, boolean isSupportRealWifiAddress, java.lang.String ssid, java.lang.String password, boolean isApStaCoexist, boolean isAllowReconfigureWifi, java.lang.String phoneId) throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void close() throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void startScan() throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void stopScan() throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public boolean isDeviceInMatch(java.lang.String id) throws android.os.RemoteException {
            return false;
        }

        @Override // com.share.connect.IShareLinkManager
        public java.util.Map getDevicesSignal(int start, int length) throws android.os.RemoteException {
            return null;
        }

        @Override // com.share.connect.IShareLinkManager
        public void enableUsbDeviceScanning(boolean enable) throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void connect(java.lang.String carId) throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void disconnect() throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void disconnectBle() throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void registerLinkObserver(com.share.connect.ShareLinkObserver observer) throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void unregisterLinkObserver(com.share.connect.ShareLinkObserver observer) throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void stopAdvertise() throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void updatePinCode(java.lang.String pinCode) throws android.os.RemoteException {
        }

        @Override // com.share.connect.IShareLinkManager
        public void updateDayOrNightMode(int mode) throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.IShareLinkManager {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.IShareLinkManager";
        static final int TRANSACTION_close = 2;
        static final int TRANSACTION_connect = 8;
        static final int TRANSACTION_disconnect = 9;
        static final int TRANSACTION_disconnectBle = 10;
        static final int TRANSACTION_enableUsbDeviceScanning = 7;
        static final int TRANSACTION_getDevicesSignal = 6;
        static final int TRANSACTION_isDeviceInMatch = 5;
        static final int TRANSACTION_open = 1;
        static final int TRANSACTION_registerLinkObserver = 11;
        static final int TRANSACTION_startScan = 3;
        static final int TRANSACTION_stopAdvertise = 13;
        static final int TRANSACTION_stopScan = 4;
        static final int TRANSACTION_unregisterLinkObserver = 12;
        static final int TRANSACTION_updateDayOrNightMode = 15;
        static final int TRANSACTION_updatePinCode = 14;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.IShareLinkManager asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.IShareLinkManager)) {
                return (com.share.connect.IShareLinkManager) iin;
            }
            return new com.share.connect.IShareLinkManager.Stub.Proxy(obj);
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
                    open(parcel.readInt() != 0, parcel.readInt(), parcel.createIntArray(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    close();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    startScan();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    stopScan();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsDeviceInMatch = isDeviceInMatch(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsDeviceInMatch ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    java.util.Map devicesSignal = getDevicesSignal(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeMap(devicesSignal);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    enableUsbDeviceScanning(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    connect(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    disconnect();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    disconnectBle();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    registerLinkObserver(com.share.connect.ShareLinkObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    unregisterLinkObserver(com.share.connect.ShareLinkObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    stopAdvertise();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    updatePinCode(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    updateDayOrNightMode(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements com.share.connect.IShareLinkManager {
            public static com.share.connect.IShareLinkManager sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.IShareLinkManager.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.IShareLinkManager
            public void open(boolean isReconnect, int connectType, int[] allowedChannelList, boolean isSupportRealWifiAddress, java.lang.String ssid, java.lang.String password, boolean isApStaCoexist, boolean isAllowReconfigureWifi, java.lang.String phoneId) throws java.lang.Throwable {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeInt(isReconnect ? 1 : 0);
                    try {
                        _data.writeInt(connectType);
                        try {
                            _data.writeIntArray(allowedChannelList);
                            _data.writeInt(isSupportRealWifiAddress ? 1 : 0);
                            _data.writeString(ssid);
                            _data.writeString(password);
                            _data.writeInt(isApStaCoexist ? 1 : 0);
                            _data.writeInt(isAllowReconfigureWifi ? 1 : 0);
                            _data.writeString(phoneId);
                            boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                            if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                                com.share.connect.IShareLinkManager.Stub.getDefaultImpl().open(isReconnect, connectType, allowedChannelList, isSupportRealWifiAddress, ssid, password, isApStaCoexist, isAllowReconfigureWifi, phoneId);
                                _reply.recycle();
                                _data.recycle();
                            } else {
                                _reply.readException();
                                _reply.recycle();
                                _data.recycle();
                            }
                        } catch (java.lang.Throwable th) {
                            th = th;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (java.lang.Throwable th3) {
                    th = th3;
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void close() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().close();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void startScan() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().startScan();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void stopScan() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().stopScan();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public boolean isDeviceInMatch(java.lang.String id) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeString(id);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        return com.share.connect.IShareLinkManager.Stub.getDefaultImpl().isDeviceInMatch(id);
                    }
                    _reply.readException();
                    boolean _status2 = _reply.readInt() != 0;
                    return _status2;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public java.util.Map getDevicesSignal(int start, int length) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeInt(start);
                    _data.writeInt(length);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        return com.share.connect.IShareLinkManager.Stub.getDefaultImpl().getDevicesSignal(start, length);
                    }
                    _reply.readException();
                    java.lang.ClassLoader cl = getClass().getClassLoader();
                    java.util.Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void enableUsbDeviceScanning(boolean enable) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeInt(enable ? 1 : 0);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().enableUsbDeviceScanning(enable);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void connect(java.lang.String carId) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeString(carId);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().connect(carId);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void disconnect() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().disconnect();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void disconnectBle() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().disconnectBle();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void registerLinkObserver(com.share.connect.ShareLinkObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().registerLinkObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void unregisterLinkObserver(com.share.connect.ShareLinkObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().unregisterLinkObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void stopAdvertise() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().stopAdvertise();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void updatePinCode(java.lang.String pinCode) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeString(pinCode);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().updatePinCode(pinCode);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.IShareLinkManager
            public void updateDayOrNightMode(int mode) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.IShareLinkManager.Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    boolean _status = this.mRemote.transact(15, _data, _reply, 0);
                    if (!_status && com.share.connect.IShareLinkManager.Stub.getDefaultImpl() != null) {
                        com.share.connect.IShareLinkManager.Stub.getDefaultImpl().updateDayOrNightMode(mode);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.IShareLinkManager impl) {
            if (com.share.connect.IShareLinkManager.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.IShareLinkManager.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.IShareLinkManager getDefaultImpl() {
            return com.share.connect.IShareLinkManager.Stub.Proxy.sDefaultImpl;
        }
    }
}
