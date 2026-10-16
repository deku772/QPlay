package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IBluetoothLe extends android.os.IInterface {
    void allowProcessNewConnection() throws android.os.RemoteException;

    void close() throws android.os.RemoteException;

    boolean connect(java.lang.String str) throws android.os.RemoteException;

    void connectDone() throws android.os.RemoteException;

    void disconnect() throws android.os.RemoteException;

    void disconnectWithoutState() throws android.os.RemoteException;

    java.util.Map getDevicesSignal(int i, int i2) throws android.os.RemoteException;

    boolean isDeviceInMatch(java.lang.String str) throws android.os.RemoteException;

    void notifyServerInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, int i, int i2) throws android.os.RemoteException;

    void open(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, boolean z, int i, java.lang.String str7) throws android.os.RemoteException;

    void registerBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver bluetoothLeObserver) throws android.os.RemoteException;

    void setBandSupported(int i) throws android.os.RemoteException;

    void setP2pDeviceMac(java.lang.String str) throws android.os.RemoteException;

    void startScan() throws android.os.RemoteException;

    void stopAdvertise() throws android.os.RemoteException;

    void stopScan() throws android.os.RemoteException;

    void unregisterBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver bluetoothLeObserver) throws android.os.RemoteException;

    public static class Default implements com.share.connect.ble.IBluetoothLe {
        @Override // com.share.connect.ble.IBluetoothLe
        public void open(java.lang.String id, java.lang.String model, java.lang.String name, java.lang.String shortName, java.lang.String pin, java.lang.String customData, boolean isReconnect, int rssiThreshold, java.lang.String phoneId) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void close() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void startScan() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void stopScan() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public boolean isDeviceInMatch(java.lang.String id) throws android.os.RemoteException {
            return false;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public java.util.Map getDevicesSignal(int start, int length) throws android.os.RemoteException {
            return null;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public boolean connect(java.lang.String id) throws android.os.RemoteException {
            return false;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void disconnect() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void connectDone() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void disconnectWithoutState() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void registerBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver observer) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void unregisterBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver observer) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void setBandSupported(int band) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void setP2pDeviceMac(java.lang.String macAddress) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void notifyServerInfo(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency, int connectType) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void stopAdvertise() throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void allowProcessNewConnection() throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.ble.IBluetoothLe {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.ble.IBluetoothLe";
        static final int TRANSACTION_allowProcessNewConnection = 17;
        static final int TRANSACTION_close = 2;
        static final int TRANSACTION_connect = 7;
        static final int TRANSACTION_connectDone = 9;
        static final int TRANSACTION_disconnect = 8;
        static final int TRANSACTION_disconnectWithoutState = 10;
        static final int TRANSACTION_getDevicesSignal = 6;
        static final int TRANSACTION_isDeviceInMatch = 5;
        static final int TRANSACTION_notifyServerInfo = 15;
        static final int TRANSACTION_open = 1;
        static final int TRANSACTION_registerBluetoothLeObserver = 11;
        static final int TRANSACTION_setBandSupported = 13;
        static final int TRANSACTION_setP2pDeviceMac = 14;
        static final int TRANSACTION_startScan = 3;
        static final int TRANSACTION_stopAdvertise = 16;
        static final int TRANSACTION_stopScan = 4;
        static final int TRANSACTION_unregisterBluetoothLeObserver = 12;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.ble.IBluetoothLe asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.ble.IBluetoothLe)) {
                return (com.share.connect.ble.IBluetoothLe) iin;
            }
            return new com.share.connect.ble.IBluetoothLe.Stub.Proxy(obj);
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
                    open(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readString());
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
                    boolean zConnect = connect(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zConnect ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    disconnect();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    connectDone();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    disconnectWithoutState();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    registerBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    unregisterBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    setBandSupported(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    setP2pDeviceMac(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    notifyServerInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface(DESCRIPTOR);
                    stopAdvertise();
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface(DESCRIPTOR);
                    allowProcessNewConnection();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements com.share.connect.ble.IBluetoothLe {
            public static com.share.connect.ble.IBluetoothLe sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void open(java.lang.String id, java.lang.String model, java.lang.String name, java.lang.String shortName, java.lang.String pin, java.lang.String customData, boolean isReconnect, int rssiThreshold, java.lang.String phoneId) throws java.lang.Throwable {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                } catch (java.lang.Throwable th) {
                    th = th;
                }
                try {
                    _data.writeString(id);
                    try {
                        _data.writeString(model);
                        try {
                            _data.writeString(name);
                            _data.writeString(shortName);
                            _data.writeString(pin);
                            _data.writeString(customData);
                            _data.writeInt(isReconnect ? 1 : 0);
                            _data.writeInt(rssiThreshold);
                            _data.writeString(phoneId);
                            boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                            if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                                com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().open(id, model, name, shortName, pin, customData, isReconnect, rssiThreshold, phoneId);
                                _reply.recycle();
                                _data.recycle();
                            } else {
                                _reply.readException();
                                _reply.recycle();
                                _data.recycle();
                            }
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (java.lang.Throwable th3) {
                        th = th3;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (java.lang.Throwable th4) {
                    th = th4;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void close() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().close();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void startScan() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().startScan();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void stopScan() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().stopScan();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public boolean isDeviceInMatch(java.lang.String id) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeString(id);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        return com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().isDeviceInMatch(id);
                    }
                    _reply.readException();
                    boolean _status2 = _reply.readInt() != 0;
                    return _status2;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public java.util.Map getDevicesSignal(int start, int length) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeInt(start);
                    _data.writeInt(length);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        return com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().getDevicesSignal(start, length);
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

            @Override // com.share.connect.ble.IBluetoothLe
            public boolean connect(java.lang.String id) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeString(id);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        return com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().connect(id);
                    }
                    _reply.readException();
                    boolean _status2 = _reply.readInt() != 0;
                    return _status2;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void disconnect() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().disconnect();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void connectDone() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().connectDone();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void disconnectWithoutState() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().disconnectWithoutState();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void registerBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().registerBluetoothLeObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void unregisterBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver observer) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeStrongBinder(observer != null ? observer.asBinder() : null);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().unregisterBluetoothLeObserver(observer);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void setBandSupported(int band) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeInt(band);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().setBandSupported(band);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void setP2pDeviceMac(java.lang.String macAddress) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeString(macAddress);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().setP2pDeviceMac(macAddress);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void notifyServerInfo(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency, int connectType) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    _data.writeString(ssid);
                    _data.writeString(password);
                    _data.writeString(macAddress);
                    _data.writeInt(frequency);
                    _data.writeInt(connectType);
                    boolean _status = this.mRemote.transact(15, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().notifyServerInfo(ssid, password, macAddress, frequency, connectType);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void stopAdvertise() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(16, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().stopAdvertise();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.IBluetoothLe
            public void allowProcessNewConnection() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.IBluetoothLe.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(17, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.IBluetoothLe.Stub.getDefaultImpl().allowProcessNewConnection();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.ble.IBluetoothLe impl) {
            if (com.share.connect.ble.IBluetoothLe.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.ble.IBluetoothLe.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.ble.IBluetoothLe getDefaultImpl() {
            return com.share.connect.ble.IBluetoothLe.Stub.Proxy.sDefaultImpl;
        }
    }
}
