package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class BleUtils {
    private static final java.lang.String TAG = "BleAssist";

    static void printCharacteristic(android.bluetooth.BluetoothGattCharacteristic characteristic, java.lang.String tag) {
        com.easy.logger.EasyLog.i(TAG, tag + " BluetoothGattCharacteristic begin");
        if (characteristic != null) {
            com.easy.logger.EasyLog.i(TAG, tag + ": uuid " + com.share.connect.ble.Constants.getCharacteristicMeaning(characteristic.getUuid().toString()));
            com.easy.logger.EasyLog.i(TAG, tag + ": properties " + characteristic.getProperties());
            com.easy.logger.EasyLog.i(TAG, tag + ": permissions " + characteristic.getPermissions());
            byte[] data = characteristic.getValue();
            if (data != null && data.length > 0) {
                java.lang.StringBuilder stringBuilder = new java.lang.StringBuilder(data.length);
                for (byte byteChar : data) {
                    stringBuilder.append(java.lang.String.format("%02X ", java.lang.Byte.valueOf(byteChar)));
                }
                try {
                    com.easy.logger.EasyLog.i(TAG, tag + ": value " + new java.lang.String(data, com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT) + "\n" + stringBuilder.toString());
                } catch (java.io.UnsupportedEncodingException e) {
                    com.easy.logger.EasyLog.e(TAG, "printCharacteristic UnsupportedEncodingException", e);
                }
            }
            java.util.List<android.bluetooth.BluetoothGattDescriptor> descriptors = characteristic.getDescriptors();
            com.easy.logger.EasyLog.i(TAG, tag + ": descriptors size " + descriptors.size());
        }
        com.easy.logger.EasyLog.i(TAG, tag + " BluetoothGattCharacteristic end");
    }

    static void printBluetoothGatt(android.bluetooth.BluetoothGatt gatt, java.lang.String tag) {
        android.bluetooth.BluetoothDevice device;
        if (gatt != null && (device = gatt.getDevice()) != null) {
            com.easy.logger.EasyLog.i(TAG, tag + ": Connected to GATT server. address : " + device.getAddress());
            com.easy.logger.EasyLog.i(TAG, tag + ": Connected to GATT server. name : " + device.getName());
        }
    }

    static void printBluetoothGattServices(java.util.List<android.bluetooth.BluetoothGattService> services, java.lang.String tag) {
        com.easy.logger.EasyLog.i(TAG, tag + " BluetoothGatt begin");
        if (services != null && services.size() > 0) {
            for (android.bluetooth.BluetoothGattService bluetoothGattService : services) {
                printBluetoothGattService(bluetoothGattService, tag);
            }
        }
        com.easy.logger.EasyLog.i(TAG, tag + " BluetoothGatt end");
    }

    static void printBluetoothGattService(android.bluetooth.BluetoothGattService bluetoothGattService, java.lang.String tag) {
        com.easy.logger.EasyLog.i(TAG, tag + " BluetoothGattService begin");
        com.easy.logger.EasyLog.i(TAG, tag + " Service uuid " + com.share.connect.ble.Constants.getServiceMeaning(bluetoothGattService.getUuid().toString()));
        java.util.List<android.bluetooth.BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
        if (characteristics != null && characteristics.size() > 0) {
            for (android.bluetooth.BluetoothGattCharacteristic characteristic : characteristics) {
                printCharacteristic(characteristic, tag);
            }
        }
        com.easy.logger.EasyLog.i(TAG, tag + " BluetoothGattService end");
    }

    static java.lang.String bytes2Hex(byte[] bytes) {
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        if (bytes != null) {
            for (byte b : bytes) {
                result.append(java.lang.String.format("%02X ", java.lang.Byte.valueOf(b)));
            }
        }
        return result.toString();
    }

    public static byte[] stringToBytes(java.lang.String value) {
        if (value == null) {
            return new byte[0];
        }
        return value.getBytes(java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT));
    }

    public static byte[] stringToBytes(java.lang.String value, int length) {
        byte[] origin = value.getBytes(java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT));
        while (origin.length > length) {
            value = value.substring(0, value.length() - 1);
            origin = value.getBytes(java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT));
        }
        byte[] result = new byte[length];
        for (int i = 0; i < result.length; i++) {
            if (i < origin.length) {
                result[i] = origin[i];
            } else {
                result[i] = 0;
            }
        }
        return result;
    }

    public static byte[] trimBytes(byte[] origin) {
        int trimIndex = origin.length - 1;
        while (trimIndex >= 0 && origin[trimIndex] == 0) {
            trimIndex--;
        }
        byte[] trimmed = new byte[trimIndex + 1];
        java.lang.System.arraycopy(origin, 0, trimmed, 0, trimmed.length);
        return trimmed;
    }

    public static java.lang.String bytesToString(byte[] value) {
        if (value == null) {
            com.easy.logger.EasyLog.w(TAG, "Can't convert a null byte[] to string.");
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        return new java.lang.String(value, java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT));
    }

    public static int getCrc16(byte[] data) {
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        crc32.update(data);
        return (int) crc32.getValue();
    }

    public static byte[] hexStringToByteArray(java.lang.String hexString) {
        int len = hexString.length();
        byte[] byteArray = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            byteArray[i / 2] = (byte) ((java.lang.Character.digit(hexString.charAt(i), 16) << 4) + java.lang.Character.digit(hexString.charAt(i + 1), 16));
        }
        return byteArray;
    }
}
