package com.ucar.connect.aoa;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.connect.aoa.$$Lambda$AOAHostSetup$tbVOWKbbAVtO4B9Q_QCq1XW9UEQ.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AOAHostSetup {
    private static final java.lang.String ACCESSORY = "accessory";
    private static final java.lang.String ADB = "adb";
    private static final java.lang.String AOA_DESCRIPTION = "ICCOA CarLink";
    private static final int AOA_DESCRIPTION_INDEX = 2;
    private static final int AOA_GET_PROTOCOL = 51;
    private static final int AOA_INTERNAL_CONNECT_PROGRESS_100 = 100;
    private static final int AOA_INTERNAL_CONNECT_PROGRESS_20 = 20;
    private static final int AOA_INTERNAL_CONNECT_PROGRESS_40 = 40;
    private static final int AOA_INTERNAL_CONNECT_PROGRESS_60 = 60;
    private static final int AOA_INTERNAL_CONNECT_PROGRESS_80 = 80;
    private static final java.lang.String AOA_MANUFACTURER = "ICCOA";
    private static final int AOA_MANUFACTURER_INDEX = 0;
    private static final java.lang.String AOA_MODEL_NAME = "CarLink";
    private static final int AOA_MODEL_NAME_INDEX = 1;
    private static final int AOA_PROTOCOL_VERSION_1 = 1;
    private static final int AOA_PROTOCOL_VERSION_2 = 2;
    private static final int AOA_PROTOCOL_VERSION_SIZE = 2;
    private static final int AOA_SEND_IDENTITY = 52;
    private static final int AOA_SERIAL_NUMBER_INDEX = 5;
    private static final int AOA_START_ACCESSORY = 53;
    private static final java.lang.String AOA_URI = "http://www.iccoa.cn/";
    private static final int AOA_URI_INDEX = 4;
    private static final java.lang.String AOA_VERSION = "1.0.0";
    private static final int AOA_VERSION_INDEX = 3;
    private static final int BULK_ENDPOINT_IN_ADDRESS = 0;
    private static final int BULK_ENDPOINT_OUT_ADDRESS = 1;
    private static final com.ucar.connect.aoa.AOAHostSetup INSTANCE = new com.ucar.connect.aoa.AOAHostSetup();
    private static final int MAX_TIME_CONNECT_RETRY = 10;
    private static final int MAX_TIME_CONNECT_RETRY_NO_PERMISSION = 5;
    private static final java.lang.String MIDI = "midi";
    private static final int MSG_AOA_TRANSFER_MAX_BYTE_SIZE = 16384;
    private static final java.lang.String MTP = "mtp";
    private static final java.util.Map<java.lang.Integer, java.lang.String> PHONE_VENDOR_ID_TO_MANUFACTURE_NAME;
    private static final int PID_ACCESSORY_ADB = 11521;
    private static final int PID_ACCESSORY_AUDIO_ADB_BULK = 11525;
    private static final int PID_ACCESSORY_AUDIO_BULK = 11524;
    private static final int PID_ACCESSORY_ONLY = 11520;
    private static final java.lang.String PTP = "ptp";
    private static final int PTP_INTERFACE_CLASS = 6;
    private static final int PTP_INTERFACE_PROTOCOL = 1;
    private static final int PTP_INTERFACE_SUBCLASS = 6;
    private static final int READ_WRITE_TIME_OUT = 0;
    private static final int RETRIEVE_WRITE_RESULT_AGAIN_TIME_OUT = 10;
    private static final int STORAGE_INTERFACE_CLASS = 8;
    private static final int STORAGE_INTERFACE_COUNT = 1;
    private static final int STORAGE_INTERFACE_ID = 0;
    private static final int STORAGE_INTERFACE_PROTOCOL = 80;
    private static final int STORAGE_INTERFACE_SUBCLASS = 6;
    private static final java.lang.String TAG = "AOAHostSetup";
    private static final int VID_ACCESSORY = 6353;
    private static final int WAIT_AOA_DEBOUNCE_TIMEOUT_MS = 300;
    private static final int WRITE_BLOCK_TIME_OUT = 500;
    private java.util.concurrent.CountDownLatch mReConnectLatch;
    private java.lang.String mSerialNumber;
    private android.content.Context mContext = null;
    private android.hardware.usb.UsbManager mUsbManager = null;
    private android.hardware.usb.UsbDevice mUsbDevice = null;
    private android.hardware.usb.UsbInterface mUsbInterface = null;
    private android.hardware.usb.UsbDeviceConnection mUsbDeviceConnection = null;
    private android.hardware.usb.UsbEndpoint mUsbEndpointIn = null;
    private android.hardware.usb.UsbEndpoint mUsbEndpointOut = null;
    private int mNumberProgress = 0;
    private int mRetryNoPermission = 0;
    private int mRetryAccessoryMode = 0;
    private boolean mIsAccessoryModeChanged = false;
    private boolean mIsResetCalled = false;

    static {
        java.util.HashMap map = new java.util.HashMap();
        PHONE_VENDOR_ID_TO_MANUFACTURE_NAME = map;
        map.put(java.lang.Integer.valueOf(VID_ACCESSORY), "google");
        map.put(8921, com.ucar.vehiclesdk.MDevice.MANUFACTURERS_OPPO);
        map.put(11669, com.ucar.vehiclesdk.MDevice.MANUFACTURERS_VIVO);
        map.put(java.lang.Integer.valueOf(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_USER_INTERVENTION_TIMEOUT), com.ucar.vehiclesdk.MDevice.MANUFACTURERS_XIAOMI);
        map.put(10864, com.ucar.vehiclesdk.MDevice.MANUFACTURERS_OPPO);
        map.put(10821, com.ucar.vehiclesdk.MDevice.MANUFACTURERS_MEIZU);
    }

    private AOAHostSetup() {
    }

    public static com.ucar.connect.aoa.AOAHostSetup getInstance() {
        return INSTANCE;
    }

    public void init(android.content.Context context, java.lang.String modelId, java.lang.String carId, java.lang.String carShortName, java.lang.String pinCode, java.lang.String protocolVersion, java.lang.String vendorData) {
        com.easy.logger.EasyLog.d(TAG, "init");
        this.mContext = context;
        this.mSerialNumber = com.ucar.connect.aoa.AOAPreambleBuilder.build(carId, modelId, carShortName, pinCode, protocolVersion, vendorData);
        this.mUsbManager = (android.hardware.usb.UsbManager) this.mContext.getSystemService(com.share.connect.ConnectState.CONN_TYPE_USB);
        com.ucar.connect.aoa.UsbNative.initialize(this.mContext.getApplicationInfo().targetSdkVersion);
    }

    public void initParams() {
        this.mNumberProgress = 0;
        this.mRetryAccessoryMode = 0;
        this.mRetryNoPermission = 0;
    }

    public boolean scanUsbDevices() {
        android.hardware.usb.UsbManager usbManager;
        if (this.mContext == null || (usbManager = this.mUsbManager) == null) {
            com.easy.logger.EasyLog.e(TAG, "scanUsbDevices fail");
            return false;
        }
        java.util.HashMap<java.lang.String, android.hardware.usb.UsbDevice> deviceList = usbManager.getDeviceList();
        com.easy.logger.EasyLog.d(TAG, "device count = " + deviceList.size());
        if (deviceList.size() == 0) {
            if (this.mNumberProgress > 0) {
                int i = this.mRetryNoPermission + 1;
                this.mRetryNoPermission = i;
                if (i < 5) {
                    return false;
                }
                com.easy.logger.EasyLog.d(TAG, "can't get devices again after change to AOA mode");
                this.mRetryNoPermission = 0;
                return true;
            }
            this.mRetryNoPermission = 0;
        }
        for (android.hardware.usb.UsbDevice device : deviceList.values()) {
            if (device != null) {
                int vid = device.getVendorId();
                int pid = device.getProductId();
                com.easy.logger.EasyLog.d(TAG, "vid = 0x" + com.ucar.util.DigitalTrans.algorithmToHEXString(vid, 4));
                com.easy.logger.EasyLog.d(TAG, "pid = 0x" + com.ucar.util.DigitalTrans.algorithmToHEXString(pid, 4));
                com.easy.logger.EasyLog.d(TAG, device.toString());
                if (!isPotentialMobileDevice(device)) {
                    com.easy.logger.EasyLog.d(TAG, "ignore non Android device");
                } else if (this.mUsbManager.hasPermission(device) || grantAutomaticPermission(device, this.mContext)) {
                    if (this.mNumberProgress < 20) {
                        this.mNumberProgress = 20;
                    }
                    if (initUsbDevice(device)) {
                        com.easy.logger.EasyLog.d(TAG, "init device success");
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void deInitUsbDevice() {
        deInitUsbDeviceInner();
        this.mIsAccessoryModeChanged = false;
        this.mIsResetCalled = false;
    }

    public boolean isSameDeviceUnsafe(android.hardware.usb.UsbDevice device) {
        android.hardware.usb.UsbDevice currentDevice = this.mUsbDevice;
        if (device == null || currentDevice == null) {
            return true;
        }
        return currentDevice.getProductId() == device.getProductId() && currentDevice.getVendorId() == device.getVendorId() && currentDevice.getDeviceId() == device.getDeviceId();
    }

    private void deInitUsbDeviceInner() {
        com.easy.logger.EasyLog.d(TAG, "deInitUsbDevice");
        try {
            this.mUsbEndpointIn = null;
            this.mUsbEndpointOut = null;
            this.mUsbDevice = null;
            closeUsbDeviceConnection();
            this.mUsbDeviceConnection = null;
        } catch (java.lang.Exception ex) {
            com.easy.logger.EasyLog.e(TAG, "deInitUsbDevice fail", ex);
        }
    }

    public int bulkTransferIn(byte[] data, int len) throws java.io.IOException {
        int offset = 0;
        int remainLen = len;
        int readLen = 0;
        try {
            if (this.mUsbDeviceConnection == null || this.mUsbEndpointIn == null) {
                throw new java.io.IOException("mUsbDeviceConnection or mUsbEndpointIn is null");
            }
            while (remainLen > 0) {
                int ret = bulkTransferInInternal(data, offset, java.lang.Math.min(remainLen, MSG_AOA_TRANSFER_MAX_BYTE_SIZE));
                if (ret <= 0) {
                    break;
                }
                offset += ret;
                readLen = offset;
                remainLen -= ret;
            }
            if (readLen != 0 && readLen != len) {
                throw new java.io.IOException("Expect bulkTransferIn " + len + " bytes, but received " + readLen + " bytes");
            }
            return readLen;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferIn catch exception " + e.getMessage(), e);
            com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyConnectError();
            return -1;
        }
    }

    public synchronized int bulkTransferOut(byte[] head, int lenHead, byte[] msg, int lenMsg) {
        if (bulkTransferOut(head, lenHead) < 0) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferOut fail 1");
            return -1;
        }
        if (bulkTransferOut(msg, lenMsg) < 0) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferOut fail 2");
            return -1;
        }
        return lenHead + lenMsg;
    }

    private int bulkTransferInInternal(byte[] data, int offset, int len) throws java.lang.InterruptedException, java.io.IOException {
        int ret = com.ucar.connect.aoa.UsbNative.bulkRead(this.mUsbDeviceConnection, this.mUsbEndpointIn, data, offset, len, 0L);
        if (ret < 0) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferIn error, ret = " + ret + " , expect len = " + len + " , offset = " + offset);
            try {
                java.util.concurrent.CountDownLatch countDownLatch = this.mReConnectLatch;
                if (countDownLatch != null) {
                    boolean isCountdown = countDownLatch.await(300L, java.util.concurrent.TimeUnit.MILLISECONDS);
                    if (!isCountdown) {
                        throw new java.io.IOException("wait reconnect usb device timeout.");
                    }
                }
                ret = com.ucar.connect.aoa.UsbNative.bulkRead(this.mUsbDeviceConnection, this.mUsbEndpointIn, data, offset, len, 0L);
                if (ret < 0) {
                    throw new java.io.IOException("retry bulkTransferIn error, ret = " + ret);
                }
            } catch (java.lang.InterruptedException e) {
                throw new java.io.IOException("wait reconnect usb device Interrupted.");
            }
        }
        return ret;
    }

    private java.util.concurrent.CompletableFuture<java.lang.Integer> getSendCompletableFuture(final byte[] data, final int offset, final int len) {
        return java.util.concurrent.CompletableFuture.supplyAsync(new java.util.function.Supplier() { // from class: com.ucar.connect.aoa.-$$Lambda$AOAHostSetup$tbVOWKbbAVtO4B9Q_QCq1XW9UEQ
            @Override // java.util.function.Supplier
            public final java.lang.Object get() {
                return this.f$0.lambda$getSendCompletableFuture$0$AOAHostSetup(len, data, offset);
            }
        });
    }

    public /* synthetic */ java.lang.Integer lambda$getSendCompletableFuture$0$AOAHostSetup(int len, byte[] data, int offset) {
        com.easy.logger.EasyLog.e(TAG, "bulkTransferOut begin,len: " + len);
        int sendLen = 0;
        try {
            sendLen = com.ucar.connect.aoa.UsbNative.bulkWrite(this.mUsbDeviceConnection, this.mUsbEndpointOut, data, offset, len, 0L);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferOut end, error", e);
        }
        com.easy.logger.EasyLog.e(TAG, "bulkTransferOut end, len: " + sendLen);
        return java.lang.Integer.valueOf(sendLen);
    }

    private int bulkTransferOutInternal(byte[] data, int offset, int len) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.io.IOException {
        java.lang.Integer ret = 0;
        java.util.concurrent.CompletableFuture<java.lang.Integer> sendFuture = getSendCompletableFuture(data, offset, len);
        try {
            ret = sendFuture.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
            if (ret == null) {
                return -1;
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferOut error", e);
            reConnectUsbDevice();
            try {
                ret = sendFuture.get(10L, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (ret == null) {
                    com.easy.logger.EasyLog.e(TAG, "ret is null after retrieve write result again");
                    ret = -1;
                }
            } catch (java.lang.Exception exception) {
                com.easy.logger.EasyLog.d(TAG, "try get last bulkTransferOut result again error: ", exception);
            }
        }
        if (ret.intValue() <= 0) {
            com.easy.logger.EasyLog.d(TAG, "retry bulkTransferOut");
            try {
                ret = getSendCompletableFuture(data, offset, len).get(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (ret == null) {
                    return -1;
                }
            } catch (java.lang.Exception e2) {
                com.easy.logger.EasyLog.e(TAG, "retry bulkTransferOut error", e2);
                deInitUsbDeviceInner();
                throw new java.io.IOException("retry bulkTransferOut error");
            }
        }
        return ret.intValue();
    }

    private int bulkTransferOut(byte[] data, int len) throws java.io.IOException {
        int offset = 0;
        int remainLen = len;
        int sendLen = 0;
        try {
            if (this.mUsbDeviceConnection == null || this.mUsbEndpointOut == null) {
                throw new java.io.IOException("mUsbDeviceConnection or mUsbEndpointIn is null");
            }
            while (remainLen > 0) {
                int ret = bulkTransferOutInternal(data, offset, java.lang.Math.min(remainLen, MSG_AOA_TRANSFER_MAX_BYTE_SIZE));
                if (ret <= 0) {
                    break;
                }
                offset += ret;
                sendLen = offset;
                remainLen -= ret;
            }
            if (sendLen != len) {
                throw new java.io.IOException("Expect send " + len + " bytes, but sent " + sendLen + " bytes");
            }
            return sendLen;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "bulkTransferOut catch exception" + e.getMessage(), e);
            com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyConnectError();
            return -1;
        }
    }

    private int controlTransferIn(byte[] buffer) {
        android.hardware.usb.UsbDeviceConnection usbDeviceConnection = this.mUsbDeviceConnection;
        if (usbDeviceConnection == null) {
            return -1;
        }
        return usbDeviceConnection.controlTransfer(com.ucar.protocol.channel.socket.SocketChannel.QOS_CS6, 51, 0, 0, buffer, buffer == null ? 0 : buffer.length, 0);
    }

    private int controlTransferOut(int request, int index, byte[] buffer) {
        android.hardware.usb.UsbDeviceConnection usbDeviceConnection = this.mUsbDeviceConnection;
        if (usbDeviceConnection == null) {
            return -1;
        }
        return usbDeviceConnection.controlTransfer(64, request, 0, index, buffer, buffer == null ? 0 : buffer.length, 0);
    }

    private boolean isAccessoryMode() {
        com.easy.logger.EasyLog.d(TAG, "isAccessoryMode");
        boolean flag = false;
        android.hardware.usb.UsbDevice usbDevice = this.mUsbDevice;
        if (usbDevice == null) {
            return false;
        }
        int vid = usbDevice.getVendorId();
        int pid = this.mUsbDevice.getProductId();
        if (vid == VID_ACCESSORY && (pid == PID_ACCESSORY_ONLY || pid == PID_ACCESSORY_ADB || pid == PID_ACCESSORY_AUDIO_BULK || pid == PID_ACCESSORY_AUDIO_ADB_BULK)) {
            flag = true;
        }
        if (flag) {
            com.easy.logger.EasyLog.d(TAG, "Android device attached in Accessory Mode");
        } else {
            com.easy.logger.EasyLog.d(TAG, "Android device attached not in Accessory Mode");
        }
        return flag;
    }

    private boolean isPotentialMobileDevice(android.hardware.usb.UsbDevice device) {
        if (device == null || device.getManufacturerName() == null || device.getProductName() == null || device.getSerialNumber() == null) {
            return false;
        }
        int vendorId = device.getVendorId();
        if (PHONE_VENDOR_ID_TO_MANUFACTURE_NAME.containsKey(java.lang.Integer.valueOf(vendorId))) {
            com.easy.logger.EasyLog.d(TAG, "this device match vendor id");
            return true;
        }
        for (int i = 0; i < device.getInterfaceCount(); i++) {
            android.hardware.usb.UsbInterface usbInter = device.getInterface(i);
            if (usbInter != null) {
                if (device.getInterfaceCount() == 1 && i == 0 && 8 == usbInter.getInterfaceClass() && 6 == usbInter.getInterfaceSubclass() && 80 == usbInter.getInterfaceProtocol()) {
                    com.easy.logger.EasyLog.d(TAG, "this device is storage device, ignore it");
                    return false;
                }
                if (6 == usbInter.getInterfaceClass() && 6 == usbInter.getInterfaceSubclass() && 1 == usbInter.getInterfaceProtocol()) {
                    com.easy.logger.EasyLog.d(TAG, "this device is ptp device");
                    return true;
                }
            }
        }
        for (int i2 = 0; i2 < device.getConfigurationCount(); i2++) {
            android.hardware.usb.UsbConfiguration configuration = device.getConfiguration(i2);
            java.lang.String name = configuration.getName();
            if (name != null) {
                boolean matched = java.util.regex.Pattern.compile(java.util.regex.Pattern.quote(ACCESSORY), 2).matcher(name).find();
                if (matched) {
                    com.easy.logger.EasyLog.d(TAG, "this device has accessory configuration");
                    return true;
                }
                boolean matched2 = java.util.regex.Pattern.compile(java.util.regex.Pattern.quote(ADB), 2).matcher(name).find();
                if (matched2) {
                    com.easy.logger.EasyLog.d(TAG, "this device has adb configuration");
                    return true;
                }
                boolean matched3 = java.util.regex.Pattern.compile(java.util.regex.Pattern.quote(MTP), 2).matcher(name).find();
                if (matched3) {
                    com.easy.logger.EasyLog.d(TAG, "this device has mtp configuration");
                    return true;
                }
                boolean matched4 = java.util.regex.Pattern.compile(java.util.regex.Pattern.quote(PTP), 2).matcher(name).find();
                if (matched4) {
                    com.easy.logger.EasyLog.d(TAG, "this device has ptp configuration");
                    return true;
                }
                boolean matched5 = java.util.regex.Pattern.compile(java.util.regex.Pattern.quote(MIDI), 2).matcher(name).find();
                if (matched5) {
                    com.easy.logger.EasyLog.d(TAG, "this device has midi configuration");
                    return true;
                }
            }
        }
        return false;
    }

    private boolean initUsbInterface() {
        try {
            this.mUsbInterface = this.mUsbDevice.getInterface(0);
            android.hardware.usb.UsbDeviceConnection usbDeviceConnectionOpenDevice = this.mUsbManager.openDevice(this.mUsbDevice);
            this.mUsbDeviceConnection = usbDeviceConnectionOpenDevice;
            usbDeviceConnectionOpenDevice.claimInterface(this.mUsbInterface, true);
            return false;
        } catch (java.lang.Exception ex) {
            com.easy.logger.EasyLog.e(TAG, "initUsbDevice fail", ex);
            deInitUsbDeviceInner();
            return true;
        }
    }

    private void getUsbEndpoint() {
        com.easy.logger.EasyLog.d(TAG, "get endpoint to read/write");
        this.mUsbEndpointIn = this.mUsbInterface.getEndpoint(0);
        this.mUsbEndpointOut = this.mUsbInterface.getEndpoint(1);
    }

    private void closeUsbDeviceConnection() {
        android.hardware.usb.UsbDeviceConnection usbDeviceConnection = this.mUsbDeviceConnection;
        if (usbDeviceConnection != null) {
            usbDeviceConnection.releaseInterface(this.mUsbInterface);
            this.mUsbDeviceConnection.close();
        }
    }

    private boolean initUsbDevice(android.hardware.usb.UsbDevice device) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        com.easy.logger.EasyLog.d(TAG, "initUsbDevice");
        deInitUsbDeviceInner();
        if (device == null) {
            com.easy.logger.EasyLog.e(TAG, "device is null, initUsbDevice fail");
            return false;
        }
        if (this.mUsbManager == null) {
            com.easy.logger.EasyLog.e(TAG, "mUsbManager is null, initUsbDevice fail");
            return false;
        }
        this.mUsbDevice = device;
        if (this.mNumberProgress < 40) {
            this.mNumberProgress = 40;
        }
        if (initUsbInterface()) {
            return false;
        }
        if (!isAccessoryMode()) {
            if (this.mNumberProgress < 60) {
                this.mNumberProgress = 60;
            }
            if (changeToAccessoryMode()) {
                this.mIsAccessoryModeChanged = true;
                com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyUsbPlugged(this.mUsbDevice.getProductName(), PHONE_VENDOR_ID_TO_MANUFACTURE_NAME.get(java.lang.Integer.valueOf(this.mUsbDevice.getVendorId())));
                return false;
            }
            int i = this.mRetryAccessoryMode + 1;
            this.mRetryAccessoryMode = i;
            if (i >= 10) {
                com.easy.logger.EasyLog.e(TAG, "can't change to accessory mode");
                com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyConnectError();
                this.mRetryAccessoryMode = 0;
                return true;
            }
            return false;
        }
        this.mRetryAccessoryMode = 0;
        if (this.mNumberProgress < 60) {
            com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyUsbPlugged(this.mUsbDevice.getProductName(), PHONE_VENDOR_ID_TO_MANUFACTURE_NAME.get(java.lang.Integer.valueOf(this.mUsbDevice.getVendorId())));
        }
        if (this.mNumberProgress < 80) {
            this.mNumberProgress = 80;
        }
        if (!this.mIsAccessoryModeChanged && !this.mIsResetCalled) {
            resetDevice(this.mUsbDeviceConnection);
            this.mIsResetCalled = true;
        }
        getUsbEndpoint();
        if (this.mNumberProgress < 100) {
            this.mNumberProgress = 100;
        }
        com.ucar.connect.aoa.AOAConnectManager.getInstance().notifyUsbConnected();
        this.mNumberProgress = 0;
        com.easy.logger.EasyLog.d(TAG, "initUsbDevice success");
        return true;
    }

    private void reConnectUsbDevice() {
        com.easy.logger.EasyLog.d(TAG, "reConnectUsbDevice");
        this.mReConnectLatch = new java.util.concurrent.CountDownLatch(1);
        closeUsbDeviceConnection();
        initUsbInterface();
        getUsbEndpoint();
        this.mReConnectLatch.countDown();
    }

    private boolean changeToAccessoryMode() {
        com.easy.logger.EasyLog.d(TAG, "changeToAccessoryMode");
        if (this.mUsbDevice == null) {
            return false;
        }
        if (!getProtocolVersion()) {
            com.easy.logger.EasyLog.e(TAG, "Change Accessory Mode getProtocolVersion Fail");
            return false;
        }
        if (!sendIdentityStrings()) {
            com.easy.logger.EasyLog.e(TAG, "Change Accessory Mode sendIdentityStrings Fail");
            return false;
        }
        if (!startAccessoryMode()) {
            com.easy.logger.EasyLog.e(TAG, "Change Accessory Mode startAccessoryMode Fail");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "Change Accessory Mode Success");
        return true;
    }

    private boolean getProtocolVersion() {
        byte[] buffer = new byte[2];
        if (controlTransferIn(buffer) < 0) {
            com.easy.logger.EasyLog.d(TAG, "get protocol version fail");
            return false;
        }
        int version = (buffer[1] << 8) | buffer[0];
        if (version < 1 || version > 2) {
            com.easy.logger.EasyLog.e(TAG, "usb device not capable of AOA 1.0 or 2.0, version = " + version);
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "usb device AOA version is " + version);
        return true;
    }

    private boolean sendIdentityStrings() {
        if (controlTransferOut(52, 0, AOA_MANUFACTURER.getBytes(java.nio.charset.StandardCharsets.UTF_8)) < 0) {
            com.easy.logger.EasyLog.d(TAG, "send identity AOA_MANUFACTURER fail");
            return false;
        }
        if (controlTransferOut(52, 1, AOA_MODEL_NAME.getBytes(java.nio.charset.StandardCharsets.UTF_8)) < 0) {
            com.easy.logger.EasyLog.d(TAG, "send identity AOA_MODEL_NAME fail");
            return false;
        }
        if (controlTransferOut(52, 2, AOA_DESCRIPTION.getBytes(java.nio.charset.StandardCharsets.UTF_8)) < 0) {
            com.easy.logger.EasyLog.d(TAG, "send identity AOA_DESCRIPTION fail");
            return false;
        }
        if (controlTransferOut(52, 3, AOA_VERSION.getBytes(java.nio.charset.StandardCharsets.UTF_8)) < 0) {
            com.easy.logger.EasyLog.d(TAG, "send identity AOA_VERSION fail");
            return false;
        }
        if (controlTransferOut(52, 4, AOA_URI.getBytes(java.nio.charset.StandardCharsets.UTF_8)) < 0) {
            com.easy.logger.EasyLog.d(TAG, "send identity AOA_URI fail");
            return false;
        }
        if (controlTransferOut(52, 5, this.mSerialNumber.getBytes(java.nio.charset.StandardCharsets.UTF_8)) < 0) {
            com.easy.logger.EasyLog.d(TAG, "send identity AOA_SERIAL_NUMBER fail");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "send identity string success");
        return true;
    }

    private boolean startAccessoryMode() {
        if (controlTransferOut(53, 0, null) < 0) {
            com.easy.logger.EasyLog.d(TAG, "start accessory mode fail");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "start accessory mode success");
        return true;
    }

    @android.annotation.SuppressLint({"DiscouragedPrivateApi", "PrivateApi", "SoonBlockedPrivateApi"})
    private boolean grantAutomaticPermission(android.hardware.usb.UsbDevice usbDevice, android.content.Context context) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, android.content.pm.PackageManager.NameNotFoundException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            android.content.pm.PackageManager pkgManager = context.getPackageManager();
            if (pkgManager == null) {
                com.easy.logger.EasyLog.e(TAG, "can't get package manager");
                return false;
            }
            android.content.pm.ApplicationInfo appInfo = pkgManager.getApplicationInfo(context.getPackageName(), com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT);
            java.lang.Class<?> serviceManagerClass = java.lang.Class.forName("android.os.ServiceManager");
            java.lang.reflect.Method getServiceMethod = serviceManagerClass.getDeclaredMethod("getService", java.lang.String.class);
            getServiceMethod.setAccessible(true);
            android.os.IBinder binder = (android.os.IBinder) getServiceMethod.invoke(null, com.share.connect.ConnectState.CONN_TYPE_USB);
            java.lang.Class<?> iUsbManagerClass = java.lang.Class.forName("android.hardware.usb.IUsbManager");
            java.lang.Class<?> stubClass = java.lang.Class.forName("android.hardware.usb.IUsbManager$Stub");
            java.lang.reflect.Method asInterfaceMethod = stubClass.getDeclaredMethod("asInterface", android.os.IBinder.class);
            asInterfaceMethod.setAccessible(true);
            java.lang.Object iUsbManager = asInterfaceMethod.invoke(null, binder);
            com.easy.logger.EasyLog.d(TAG, "UID : " + appInfo.uid + " " + appInfo.processName + " " + appInfo.permission);
            java.lang.reflect.Method grantDevicePermissionMethod = iUsbManagerClass.getDeclaredMethod("grantDevicePermission", android.hardware.usb.UsbDevice.class, java.lang.Integer.TYPE);
            grantDevicePermissionMethod.setAccessible(true);
            grantDevicePermissionMethod.invoke(iUsbManager, usbDevice, java.lang.Integer.valueOf(appInfo.uid));
            com.easy.logger.EasyLog.d(TAG, "Method OK : " + binder + "  " + iUsbManager);
            return true;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Error trying to assigning automatic usb permission : ", e);
            return false;
        }
    }

    private void resetDevice(android.hardware.usb.UsbDeviceConnection usbDeviceConnection) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        try {
            java.lang.Class<?> usbConnectionClass = java.lang.Class.forName("android.hardware.usb.UsbDeviceConnection");
            java.lang.reflect.Method resetMethod = usbConnectionClass.getDeclaredMethod("resetDevice", new java.lang.Class[0]);
            resetMethod.setAccessible(true);
            boolean result = ((java.lang.Boolean) resetMethod.invoke(usbDeviceConnection, new java.lang.Object[0])).booleanValue();
            com.easy.logger.EasyLog.d(TAG, "reset usb connection is " + result);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "try to reset usb connection fail.", e);
        }
    }
}
