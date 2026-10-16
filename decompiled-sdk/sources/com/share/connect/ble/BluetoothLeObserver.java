package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface BluetoothLeObserver extends android.os.IInterface {
    void onClientInfoReceived(java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.String str4, int i2, java.lang.String str5, int i3) throws android.os.RemoteException;

    void onDeviceLost(com.share.connect.Device device) throws android.os.RemoteException;

    void onDeviceMatch(com.share.connect.Device device) throws android.os.RemoteException;

    void onFailure(int i, int i2) throws android.os.RemoteException;

    void onPinAvailable(java.lang.String str) throws android.os.RemoteException;

    void onServerAddressSent() throws android.os.RemoteException;

    void onServerInfoReceived(java.lang.String str, java.lang.String str2, java.lang.String str3, int i) throws android.os.RemoteException;

    void onSuccess(int i) throws android.os.RemoteException;

    public static class Default implements com.share.connect.ble.BluetoothLeObserver {
        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onSuccess(int operationCode) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onFailure(int operationCode, int errorCode) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onDeviceMatch(com.share.connect.Device device) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onDeviceLost(com.share.connect.Device device) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onPinAvailable(java.lang.String pin) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onServerInfoReceived(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onClientInfoReceived(java.lang.String phoneId, java.lang.String name, java.lang.String model, int band, java.lang.String mac, int expectConnectType, java.lang.String manufactures, int channel) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onServerAddressSent() throws android.os.RemoteException {
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends android.os.Binder implements com.share.connect.ble.BluetoothLeObserver {
        private static final java.lang.String DESCRIPTOR = "com.share.connect.ble.BluetoothLeObserver";
        static final int TRANSACTION_onClientInfoReceived = 7;
        static final int TRANSACTION_onDeviceLost = 4;
        static final int TRANSACTION_onDeviceMatch = 3;
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onPinAvailable = 5;
        static final int TRANSACTION_onServerAddressSent = 8;
        static final int TRANSACTION_onServerInfoReceived = 6;
        static final int TRANSACTION_onSuccess = 1;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static com.share.connect.ble.BluetoothLeObserver asInterface(android.os.IBinder obj) {
            if (obj == null) {
                return null;
            }
            android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof com.share.connect.ble.BluetoothLeObserver)) {
                return (com.share.connect.ble.BluetoothLeObserver) iin;
            }
            return new com.share.connect.ble.BluetoothLeObserver.Stub.Proxy(obj);
        }

        @Override // android.os.IInterface
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException {
            com.share.connect.Device _arg0;
            com.share.connect.Device _arg02;
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg03 = data.readInt();
                    onSuccess(_arg03);
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    int _arg04 = data.readInt();
                    int _arg1 = data.readInt();
                    onFailure(_arg04, _arg1);
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg0 = com.share.connect.Device.CREATOR.createFromParcel(data);
                    } else {
                        _arg0 = null;
                    }
                    onDeviceMatch(_arg0);
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    if (data.readInt() != 0) {
                        _arg02 = com.share.connect.Device.CREATOR.createFromParcel(data);
                    } else {
                        _arg02 = null;
                    }
                    onDeviceLost(_arg02);
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg05 = data.readString();
                    onPinAvailable(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg06 = data.readString();
                    java.lang.String _arg12 = data.readString();
                    java.lang.String _arg2 = data.readString();
                    int _arg3 = data.readInt();
                    onServerInfoReceived(_arg06, _arg12, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    java.lang.String _arg07 = data.readString();
                    java.lang.String _arg13 = data.readString();
                    java.lang.String _arg22 = data.readString();
                    int _arg32 = data.readInt();
                    java.lang.String _arg4 = data.readString();
                    int _arg5 = data.readInt();
                    java.lang.String _arg6 = data.readString();
                    int _arg7 = data.readInt();
                    onClientInfoReceived(_arg07, _arg13, _arg22, _arg32, _arg4, _arg5, _arg6, _arg7);
                    reply.writeNoException();
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    onServerAddressSent();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements com.share.connect.ble.BluetoothLeObserver {
            public static com.share.connect.ble.BluetoothLeObserver sDefaultImpl;
            private android.os.IBinder mRemote;

            Proxy(android.os.IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public android.os.IBinder asBinder() {
                return this.mRemote;
            }

            public java.lang.String getInterfaceDescriptor() {
                return com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR;
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onSuccess(int operationCode) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    _data.writeInt(operationCode);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onSuccess(operationCode);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onFailure(int operationCode, int errorCode) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    _data.writeInt(operationCode);
                    _data.writeInt(errorCode);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onFailure(operationCode, errorCode);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onDeviceMatch(com.share.connect.Device device) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    if (device != null) {
                        _data.writeInt(1);
                        device.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onDeviceMatch(device);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onDeviceLost(com.share.connect.Device device) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    if (device != null) {
                        _data.writeInt(1);
                        device.writeToParcel(_data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onDeviceLost(device);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onPinAvailable(java.lang.String pin) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    _data.writeString(pin);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onPinAvailable(pin);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onServerInfoReceived(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency) throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    _data.writeString(ssid);
                    _data.writeString(password);
                    _data.writeString(macAddress);
                    _data.writeInt(frequency);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onServerInfoReceived(ssid, password, macAddress, frequency);
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onClientInfoReceived(java.lang.String phoneId, java.lang.String name, java.lang.String model, int band, java.lang.String mac, int expectConnectType, java.lang.String manufactures, int channel) throws java.lang.Throwable {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    try {
                        _data.writeString(phoneId);
                        try {
                            _data.writeString(name);
                            try {
                                _data.writeString(model);
                                try {
                                    _data.writeInt(band);
                                    _data.writeString(mac);
                                    _data.writeInt(expectConnectType);
                                    _data.writeString(manufactures);
                                    _data.writeInt(channel);
                                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onClientInfoReceived(phoneId, name, model, band, mac, expectConnectType, manufactures, channel);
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
                } catch (java.lang.Throwable th5) {
                    th = th5;
                }
            }

            @Override // com.share.connect.ble.BluetoothLeObserver
            public void onServerAddressSent() throws android.os.RemoteException {
                android.os.Parcel _data = android.os.Parcel.obtain();
                android.os.Parcel _reply = android.os.Parcel.obtain();
                try {
                    _data.writeInterfaceToken(com.share.connect.ble.BluetoothLeObserver.Stub.DESCRIPTOR);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status && com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl() != null) {
                        com.share.connect.ble.BluetoothLeObserver.Stub.getDefaultImpl().onServerAddressSent();
                    } else {
                        _reply.readException();
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(com.share.connect.ble.BluetoothLeObserver impl) {
            if (com.share.connect.ble.BluetoothLeObserver.Stub.Proxy.sDefaultImpl != null) {
                throw new java.lang.IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                com.share.connect.ble.BluetoothLeObserver.Stub.Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static com.share.connect.ble.BluetoothLeObserver getDefaultImpl() {
            return com.share.connect.ble.BluetoothLeObserver.Stub.Proxy.sDefaultImpl;
        }
    }
}
