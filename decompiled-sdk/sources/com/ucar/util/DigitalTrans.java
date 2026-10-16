package com.ucar.util;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class DigitalTrans {
    public static java.lang.String stringToAsciiString(java.lang.String content) {
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        int max = content.length();
        for (int i = 0; i < max; i++) {
            char c = content.charAt(i);
            java.lang.String b = java.lang.Integer.toHexString(c);
            result.append(b);
        }
        return result.toString();
    }

    public static java.lang.String hexStringToString(java.lang.String hexString, int encodeType) {
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        int max = hexString.length() / encodeType;
        for (int i = 0; i < max; i++) {
            char c = (char) hexStringToAlgorithm(hexString.substring(i * encodeType, (i + 1) * encodeType));
            result.append(c);
        }
        return result.toString();
    }

    public static int hexStringToAlgorithm(java.lang.String hex) {
        java.lang.String hex2 = hex.toUpperCase();
        int max = hex2.length();
        int result = 0;
        for (int i = max; i > 0; i--) {
            char c = hex2.charAt(i - 1);
            int algorism = (c >= '0' && c <= '9') ? c - '0' : (c - 'A') + 10;
            result = (int) (result + (java.lang.Math.pow(16.0d, max - i) * algorism));
        }
        return result;
    }

    public static java.lang.String hexStringToBinary(java.lang.String hex) {
        java.lang.String hex2 = hex.toUpperCase();
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        int max = hex2.length();
        for (int i = 0; i < max; i++) {
            char c = hex2.charAt(i);
            switch (c) {
                case '0':
                    result.append(com.ucar.vehiclesdk.connect.UCarConnectProxy.DEFAULT_CUSTOM_DATA);
                    break;
                case '1':
                    result.append("0001");
                    break;
                case '2':
                    result.append("0010");
                    break;
                case '3':
                    result.append("0011");
                    break;
                case '4':
                    result.append("0100");
                    break;
                case '5':
                    result.append("0101");
                    break;
                case '6':
                    result.append("0110");
                    break;
                case '7':
                    result.append("0111");
                    break;
                case '8':
                    result.append("1000");
                    break;
                case '9':
                    result.append("1001");
                    break;
                default:
                    switch (c) {
                        case 'A':
                            result.append("1010");
                            break;
                        case 'B':
                            result.append("1011");
                            break;
                        case 'C':
                            result.append("1100");
                            break;
                        case 'D':
                            result.append("1101");
                            break;
                        case 'E':
                            result.append("1110");
                            break;
                        case 'F':
                            result.append("1111");
                            break;
                    }
            }
        }
        return result.toString();
    }

    public static java.lang.String asciiStringToString(java.lang.String content) {
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        int length = content.length() / 2;
        for (int i = 0; i < length; i++) {
            java.lang.String c = content.substring(i * 2, (i * 2) + 2);
            int a = hexStringToAlgorithm(c);
            char b = (char) a;
            java.lang.String d = java.lang.String.valueOf(b);
            result.append(d);
        }
        return result.toString();
    }

    public static java.lang.String algorithmToHEXString(int algorithm, int maxLength) {
        java.lang.String result = java.lang.Integer.toHexString(algorithm);
        if (result.length() % 2 == 1) {
            result = "0" + result;
        }
        return patchHexString(result.toUpperCase(), maxLength);
    }

    public static java.lang.String algorithmToHEXString(int algorithm) {
        java.lang.String result = java.lang.Integer.toHexString(algorithm);
        if (result.length() % 2 == 1) {
            result = "0" + result;
        }
        return result.toUpperCase();
    }

    public static java.lang.String byteToString(byte[] byteArray) {
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        for (byte b : byteArray) {
            char temp = (char) b;
            result.append(temp);
        }
        return result.toString();
    }

    public static int binaryToAlgorithm(java.lang.String binary) {
        int max = binary.length();
        int result = 0;
        for (int i = max; i > 0; i--) {
            char c = binary.charAt(i - 1);
            int algorism = c - '0';
            result = (int) (result + (java.lang.Math.pow(2.0d, max - i) * algorism));
        }
        return result;
    }

    public static java.lang.String patchHexString(java.lang.String str, int maxLength) {
        java.lang.StringBuilder temp = new java.lang.StringBuilder();
        for (int i = 0; i < maxLength - str.length(); i++) {
            temp.insert(0, "0");
        }
        return (((java.lang.Object) temp) + str).substring(0, maxLength);
    }

    public static int parseToInt(java.lang.String s, int defaultInt, int radix) throws java.lang.NumberFormatException {
        try {
            int i = java.lang.Integer.parseInt(s, radix);
            return i;
        } catch (java.lang.NumberFormatException e) {
            return defaultInt;
        }
    }

    public static int parseToInt(java.lang.String s, int defaultInt) throws java.lang.NumberFormatException {
        try {
            int i = java.lang.Integer.parseInt(s);
            return i;
        } catch (java.lang.NumberFormatException e) {
            return defaultInt;
        }
    }

    public static byte[] hexStringToByte(java.lang.String hex) {
        int max = hex.length() / 2;
        byte[] bytes = new byte[max];
        java.lang.String binarys = hexStringToBinary(hex);
        for (int i = 0; i < max; i++) {
            bytes[i] = (byte) binaryToAlgorithm(binarys.substring((i * 8) + 1, (i + 1) * 8));
            if (binarys.charAt(i * 8) == '1') {
                bytes[i] = (byte) (-bytes[i]);
            }
        }
        return bytes;
    }

    public static byte[] hex2byte(java.lang.String hex) throws java.lang.IllegalArgumentException {
        if (hex.length() % 2 != 0) {
            throw new java.lang.IllegalArgumentException();
        }
        char[] arr = hex.toCharArray();
        byte[] b = new byte[hex.length() / 2];
        int i = 0;
        int j = 0;
        int l = hex.length();
        while (i < l) {
            int i2 = i + 1;
            java.lang.String swap = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE + arr[i] + arr[i2];
            int byteInt = java.lang.Integer.parseInt(swap, 16) & 255;
            b[j] = java.lang.Integer.valueOf(byteInt).byteValue();
            i = i2 + 1;
            j++;
        }
        return b;
    }

    public static java.lang.String byte2hex(byte[] b) {
        if (b == null) {
            throw new java.lang.IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        java.lang.StringBuilder hs = new java.lang.StringBuilder();
        for (byte value : b) {
            java.lang.String stmp = java.lang.Integer.toHexString(value & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
            if (stmp.length() == 1) {
                hs.append("0").append(stmp);
            } else {
                hs.append(stmp);
            }
        }
        return hs.toString().toUpperCase();
    }
}
