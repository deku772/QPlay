package com.google.common.net;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class InetAddresses {
    private static final int IPV4_PART_COUNT = 4;
    private static final int IPV6_PART_COUNT = 8;
    private static final char IPV4_DELIMITER = '.';
    private static final com.google.common.base.CharMatcher IPV4_DELIMITER_MATCHER = com.google.common.base.CharMatcher.is(IPV4_DELIMITER);
    private static final char IPV6_DELIMITER = ':';
    private static final com.google.common.base.CharMatcher IPV6_DELIMITER_MATCHER = com.google.common.base.CharMatcher.is(IPV6_DELIMITER);
    private static final java.net.Inet4Address LOOPBACK4 = (java.net.Inet4Address) forString(com.ucar.connect.aoa.CommonParams.SERVER_LOCALHOST_URL);
    private static final java.net.Inet4Address ANY4 = (java.net.Inet4Address) forString("0.0.0.0");

    private InetAddresses() {
    }

    private static java.net.Inet4Address getInet4Address(byte[] bytes) {
        com.google.common.base.Preconditions.checkArgument(bytes.length == 4, "Byte array has invalid length for an IPv4 address: %s != 4.", bytes.length);
        return (java.net.Inet4Address) bytesToInetAddress(bytes);
    }

    public static java.net.InetAddress forString(java.lang.String ipString) {
        byte[] addr = ipStringToBytes(ipString);
        if (addr != null) {
            return bytesToInetAddress(addr);
        }
        throw formatIllegalArgumentException("'%s' is not an IP string literal.", ipString);
    }

    public static boolean isInetAddress(java.lang.String ipString) {
        return ipStringToBytes(ipString) != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        if (r1 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
    
        r8 = convertDottedQuadToHex(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        if (r8 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003c, code lost:
    
        if (r2 == (-1)) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003e, code lost:
    
        r8 = r8.substring(0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        return textToNumericFormatV6(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
    
        if (r1 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
    
        if (r2 == (-1)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0051, code lost:
    
        return textToNumericFormatV4(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return null;
     */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] ipStringToBytes(java.lang.String r8) {
        /*
            r0 = 0
            r1 = 0
            r2 = -1
            r3 = 0
        L4:
            int r4 = r8.length()
            r5 = -1
            r6 = 0
            if (r3 >= r4) goto L31
            char r4 = r8.charAt(r3)
            r7 = 46
            if (r4 != r7) goto L16
            r1 = 1
            goto L2e
        L16:
            r7 = 58
            if (r4 != r7) goto L1f
            if (r1 == 0) goto L1d
            return r6
        L1d:
            r0 = 1
            goto L2e
        L1f:
            r7 = 37
            if (r4 != r7) goto L25
            r2 = r3
            goto L31
        L25:
            r7 = 16
            int r7 = java.lang.Character.digit(r4, r7)
            if (r7 != r5) goto L2e
            return r6
        L2e:
            int r3 = r3 + 1
            goto L4
        L31:
            if (r0 == 0) goto L48
            if (r1 == 0) goto L3c
            java.lang.String r8 = convertDottedQuadToHex(r8)
            if (r8 != 0) goto L3c
            return r6
        L3c:
            if (r2 == r5) goto L43
            r3 = 0
            java.lang.String r8 = r8.substring(r3, r2)
        L43:
            byte[] r3 = textToNumericFormatV6(r8)
            return r3
        L48:
            if (r1 == 0) goto L52
            if (r2 == r5) goto L4d
            return r6
        L4d:
            byte[] r3 = textToNumericFormatV4(r8)
            return r3
        L52:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.net.InetAddresses.ipStringToBytes(java.lang.String):byte[]");
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static byte[] textToNumericFormatV4(java.lang.String ipString) {
        if (IPV4_DELIMITER_MATCHER.countIn(ipString) + 1 != 4) {
            return null;
        }
        byte[] bytes = new byte[4];
        int start = 0;
        for (int i = 0; i < 4; i++) {
            int end = ipString.indexOf(46, start);
            if (end == -1) {
                end = ipString.length();
            }
            try {
                bytes[i] = parseOctet(ipString, start, end);
                start = end + 1;
            } catch (java.lang.NumberFormatException e) {
                return null;
            }
        }
        return bytes;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static byte[] textToNumericFormatV6(java.lang.String ipString) {
        int delimiterCount = IPV6_DELIMITER_MATCHER.countIn(ipString);
        if (delimiterCount < 2 || delimiterCount > 8) {
            return null;
        }
        int partsSkipped = 8 - (delimiterCount + 1);
        boolean hasSkip = false;
        for (int i = 0; i < ipString.length() - 1; i++) {
            if (ipString.charAt(i) == ':' && ipString.charAt(i + 1) == ':') {
                if (hasSkip) {
                    return null;
                }
                hasSkip = true;
                partsSkipped++;
                if (i == 0) {
                    partsSkipped++;
                }
                if (i == ipString.length() - 2) {
                    partsSkipped++;
                }
            }
        }
        if (ipString.charAt(0) == ':' && ipString.charAt(1) != ':') {
            return null;
        }
        if (ipString.charAt(ipString.length() - 1) == ':' && ipString.charAt(ipString.length() - 2) != ':') {
            return null;
        }
        if (hasSkip && partsSkipped <= 0) {
            return null;
        }
        if (!hasSkip && delimiterCount + 1 != 8) {
            return null;
        }
        java.nio.ByteBuffer rawBytes = java.nio.ByteBuffer.allocate(16);
        int start = 0;
        try {
            if (ipString.charAt(0) == ':') {
                start = 1;
            }
            while (start < ipString.length()) {
                int end = ipString.indexOf(58, start);
                if (end == -1) {
                    end = ipString.length();
                }
                if (ipString.charAt(start) == ':') {
                    for (int i2 = 0; i2 < partsSkipped; i2++) {
                        rawBytes.putShort((short) 0);
                    }
                } else {
                    rawBytes.putShort(parseHextet(ipString, start, end));
                }
                start = end + 1;
            }
            return rawBytes.array();
        } catch (java.lang.NumberFormatException e) {
            return null;
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.String convertDottedQuadToHex(java.lang.String ipString) {
        int lastColon = ipString.lastIndexOf(58);
        java.lang.String initialPart = ipString.substring(0, lastColon + 1);
        java.lang.String dottedQuad = ipString.substring(lastColon + 1);
        byte[] quad = textToNumericFormatV4(dottedQuad);
        if (quad == null) {
            return null;
        }
        java.lang.String penultimate = java.lang.Integer.toHexString(((quad[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | (quad[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE));
        java.lang.String ultimate = java.lang.Integer.toHexString(((quad[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | (quad[3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE));
        return new java.lang.StringBuilder(java.lang.String.valueOf(initialPart).length() + 1 + java.lang.String.valueOf(penultimate).length() + java.lang.String.valueOf(ultimate).length()).append(initialPart).append(penultimate).append(":").append(ultimate).toString();
    }

    private static byte parseOctet(java.lang.String ipString, int start, int end) {
        int length = end - start;
        if (length <= 0 || length > 3) {
            throw new java.lang.NumberFormatException();
        }
        if (length > 1 && ipString.charAt(start) == '0') {
            throw new java.lang.NumberFormatException();
        }
        int octet = 0;
        for (int i = start; i < end; i++) {
            int octet2 = octet * 10;
            int digit = java.lang.Character.digit(ipString.charAt(i), 10);
            if (digit < 0) {
                throw new java.lang.NumberFormatException();
            }
            octet = octet2 + digit;
        }
        if (octet > 255) {
            throw new java.lang.NumberFormatException();
        }
        return (byte) octet;
    }

    private static short parseHextet(java.lang.String ipString, int start, int end) {
        int length = end - start;
        if (length <= 0 || length > 4) {
            throw new java.lang.NumberFormatException();
        }
        int hextet = 0;
        for (int i = start; i < end; i++) {
            hextet = (hextet << 4) | java.lang.Character.digit(ipString.charAt(i), 16);
        }
        return (short) hextet;
    }

    private static java.net.InetAddress bytesToInetAddress(byte[] addr) {
        try {
            return java.net.InetAddress.getByAddress(addr);
        } catch (java.net.UnknownHostException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    public static java.lang.String toAddrString(java.net.InetAddress ip) {
        com.google.common.base.Preconditions.checkNotNull(ip);
        if (ip instanceof java.net.Inet4Address) {
            return ip.getHostAddress();
        }
        com.google.common.base.Preconditions.checkArgument(ip instanceof java.net.Inet6Address);
        byte[] bytes = ip.getAddress();
        int[] hextets = new int[8];
        for (int i = 0; i < hextets.length; i++) {
            hextets[i] = com.google.common.primitives.Ints.fromBytes((byte) 0, (byte) 0, bytes[i * 2], bytes[(i * 2) + 1]);
        }
        compressLongestRunOfZeroes(hextets);
        return hextetsToIPv6String(hextets);
    }

    private static void compressLongestRunOfZeroes(int[] hextets) {
        int bestRunStart = -1;
        int bestRunLength = -1;
        int runStart = -1;
        for (int i = 0; i < hextets.length + 1; i++) {
            if (i < hextets.length && hextets[i] == 0) {
                if (runStart < 0) {
                    runStart = i;
                }
            } else if (runStart >= 0) {
                int runLength = i - runStart;
                if (runLength > bestRunLength) {
                    bestRunStart = runStart;
                    bestRunLength = runLength;
                }
                runStart = -1;
            }
        }
        if (bestRunLength >= 2) {
            java.util.Arrays.fill(hextets, bestRunStart, bestRunStart + bestRunLength, -1);
        }
    }

    private static java.lang.String hextetsToIPv6String(int[] hextets) {
        java.lang.StringBuilder buf = new java.lang.StringBuilder(39);
        boolean lastWasNumber = false;
        for (int i = 0; i < hextets.length; i++) {
            boolean thisIsNumber = hextets[i] >= 0;
            if (thisIsNumber) {
                if (lastWasNumber) {
                    buf.append(IPV6_DELIMITER);
                }
                buf.append(java.lang.Integer.toHexString(hextets[i]));
            } else if (i == 0 || lastWasNumber) {
                buf.append("::");
            }
            lastWasNumber = thisIsNumber;
        }
        return buf.toString();
    }

    public static java.lang.String toUriString(java.net.InetAddress ip) {
        if (ip instanceof java.net.Inet6Address) {
            java.lang.String addrString = toAddrString(ip);
            return new java.lang.StringBuilder(java.lang.String.valueOf(addrString).length() + 2).append("[").append(addrString).append("]").toString();
        }
        return toAddrString(ip);
    }

    public static java.net.InetAddress forUriString(java.lang.String hostAddr) {
        java.net.InetAddress addr = forUriStringNoThrow(hostAddr);
        if (addr != null) {
            return addr;
        }
        throw formatIllegalArgumentException("Not a valid URI IP literal: '%s'", hostAddr);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.net.InetAddress forUriStringNoThrow(java.lang.String hostAddr) {
        java.lang.String ipString;
        int expectBytes;
        com.google.common.base.Preconditions.checkNotNull(hostAddr);
        if (hostAddr.startsWith("[") && hostAddr.endsWith("]")) {
            ipString = hostAddr.substring(1, hostAddr.length() - 1);
            expectBytes = 16;
        } else {
            ipString = hostAddr;
            expectBytes = 4;
        }
        byte[] addr = ipStringToBytes(ipString);
        if (addr == null || addr.length != expectBytes) {
            return null;
        }
        return bytesToInetAddress(addr);
    }

    public static boolean isUriInetAddress(java.lang.String ipString) {
        return forUriStringNoThrow(ipString) != null;
    }

    public static boolean isCompatIPv4Address(java.net.Inet6Address ip) {
        if (!ip.isIPv4CompatibleAddress()) {
            return false;
        }
        byte[] bytes = ip.getAddress();
        return (bytes[12] == 0 && bytes[13] == 0 && bytes[14] == 0 && (bytes[15] == 0 || bytes[15] == 1)) ? false : true;
    }

    public static java.net.Inet4Address getCompatIPv4Address(java.net.Inet6Address ip) {
        com.google.common.base.Preconditions.checkArgument(isCompatIPv4Address(ip), "Address '%s' is not IPv4-compatible.", toAddrString(ip));
        return getInet4Address(java.util.Arrays.copyOfRange(ip.getAddress(), 12, 16));
    }

    public static boolean is6to4Address(java.net.Inet6Address ip) {
        byte[] bytes = ip.getAddress();
        return bytes[0] == 32 && bytes[1] == 2;
    }

    public static java.net.Inet4Address get6to4IPv4Address(java.net.Inet6Address ip) {
        com.google.common.base.Preconditions.checkArgument(is6to4Address(ip), "Address '%s' is not a 6to4 address.", toAddrString(ip));
        return getInet4Address(java.util.Arrays.copyOfRange(ip.getAddress(), 2, 6));
    }

    public static final class TeredoInfo {
        private final java.net.Inet4Address client;
        private final int flags;
        private final int port;
        private final java.net.Inet4Address server;

        public TeredoInfo(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.net.Inet4Address server, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.net.Inet4Address client, int port, int flags) {
            com.google.common.base.Preconditions.checkArgument(port >= 0 && port <= 65535, "port '%s' is out of range (0 <= port <= 0xffff)", port);
            com.google.common.base.Preconditions.checkArgument(flags >= 0 && flags <= 65535, "flags '%s' is out of range (0 <= flags <= 0xffff)", flags);
            this.server = (java.net.Inet4Address) com.google.common.base.MoreObjects.firstNonNull(server, com.google.common.net.InetAddresses.ANY4);
            this.client = (java.net.Inet4Address) com.google.common.base.MoreObjects.firstNonNull(client, com.google.common.net.InetAddresses.ANY4);
            this.port = port;
            this.flags = flags;
        }

        public java.net.Inet4Address getServer() {
            return this.server;
        }

        public java.net.Inet4Address getClient() {
            return this.client;
        }

        public int getPort() {
            return this.port;
        }

        public int getFlags() {
            return this.flags;
        }
    }

    public static boolean isTeredoAddress(java.net.Inet6Address ip) {
        byte[] bytes = ip.getAddress();
        return bytes[0] == 32 && bytes[1] == 1 && bytes[2] == 0 && bytes[3] == 0;
    }

    public static com.google.common.net.InetAddresses.TeredoInfo getTeredoInfo(java.net.Inet6Address ip) {
        com.google.common.base.Preconditions.checkArgument(isTeredoAddress(ip), "Address '%s' is not a Teredo address.", toAddrString(ip));
        byte[] bytes = ip.getAddress();
        java.net.Inet4Address server = getInet4Address(java.util.Arrays.copyOfRange(bytes, 4, 8));
        int flags = com.google.common.io.ByteStreams.newDataInput(bytes, 8).readShort() & 65535;
        int port = 65535 & (~com.google.common.io.ByteStreams.newDataInput(bytes, 10).readShort());
        byte[] clientBytes = java.util.Arrays.copyOfRange(bytes, 12, 16);
        for (int i = 0; i < clientBytes.length; i++) {
            clientBytes[i] = (byte) (~clientBytes[i]);
        }
        java.net.Inet4Address client = getInet4Address(clientBytes);
        return new com.google.common.net.InetAddresses.TeredoInfo(server, client, port, flags);
    }

    public static boolean isIsatapAddress(java.net.Inet6Address ip) {
        if (isTeredoAddress(ip)) {
            return false;
        }
        byte[] bytes = ip.getAddress();
        return (bytes[8] | 3) == 3 && bytes[9] == 0 && bytes[10] == 94 && bytes[11] == -2;
    }

    public static java.net.Inet4Address getIsatapIPv4Address(java.net.Inet6Address ip) {
        com.google.common.base.Preconditions.checkArgument(isIsatapAddress(ip), "Address '%s' is not an ISATAP address.", toAddrString(ip));
        return getInet4Address(java.util.Arrays.copyOfRange(ip.getAddress(), 12, 16));
    }

    public static boolean hasEmbeddedIPv4ClientAddress(java.net.Inet6Address ip) {
        return isCompatIPv4Address(ip) || is6to4Address(ip) || isTeredoAddress(ip);
    }

    public static java.net.Inet4Address getEmbeddedIPv4ClientAddress(java.net.Inet6Address ip) {
        if (isCompatIPv4Address(ip)) {
            return getCompatIPv4Address(ip);
        }
        if (is6to4Address(ip)) {
            return get6to4IPv4Address(ip);
        }
        if (isTeredoAddress(ip)) {
            return getTeredoInfo(ip).getClient();
        }
        throw formatIllegalArgumentException("'%s' has no embedded IPv4 address.", toAddrString(ip));
    }

    public static boolean isMappedIPv4Address(java.lang.String ipString) {
        byte[] bytes = ipStringToBytes(ipString);
        if (bytes == null || bytes.length != 16) {
            return false;
        }
        for (int i = 0; i < 10; i++) {
            if (bytes[i] != 0) {
                return false;
            }
        }
        for (int i2 = 10; i2 < 12; i2++) {
            if (bytes[i2] != -1) {
                return false;
            }
        }
        return true;
    }

    public static java.net.Inet4Address getCoercedIPv4Address(java.net.InetAddress ip) {
        long addressAsLong;
        if (ip instanceof java.net.Inet4Address) {
            return (java.net.Inet4Address) ip;
        }
        byte[] bytes = ip.getAddress();
        boolean leadingBytesOfZero = true;
        int i = 0;
        while (true) {
            if (i >= 15) {
                break;
            }
            if (bytes[i] == 0) {
                i++;
            } else {
                leadingBytesOfZero = false;
                break;
            }
        }
        if (leadingBytesOfZero && bytes[15] == 1) {
            return LOOPBACK4;
        }
        if (leadingBytesOfZero && bytes[15] == 0) {
            return ANY4;
        }
        java.net.Inet6Address ip6 = (java.net.Inet6Address) ip;
        if (hasEmbeddedIPv4ClientAddress(ip6)) {
            addressAsLong = getEmbeddedIPv4ClientAddress(ip6).hashCode();
        } else {
            addressAsLong = java.nio.ByteBuffer.wrap(ip6.getAddress(), 0, 8).getLong();
        }
        int coercedHash = com.google.common.hash.Hashing.murmur3_32().hashLong(addressAsLong).asInt() | (-536870912);
        if (coercedHash == -1) {
            coercedHash = -2;
        }
        return getInet4Address(com.google.common.primitives.Ints.toByteArray(coercedHash));
    }

    public static int coerceToInteger(java.net.InetAddress ip) {
        return com.google.common.io.ByteStreams.newDataInput(getCoercedIPv4Address(ip).getAddress()).readInt();
    }

    public static java.math.BigInteger toBigInteger(java.net.InetAddress address) {
        return new java.math.BigInteger(1, address.getAddress());
    }

    public static java.net.Inet4Address fromInteger(int address) {
        return getInet4Address(com.google.common.primitives.Ints.toByteArray(address));
    }

    public static java.net.Inet4Address fromIPv4BigInteger(java.math.BigInteger address) {
        return (java.net.Inet4Address) fromBigInteger(address, false);
    }

    public static java.net.Inet6Address fromIPv6BigInteger(java.math.BigInteger address) {
        return (java.net.Inet6Address) fromBigInteger(address, true);
    }

    private static java.net.InetAddress fromBigInteger(java.math.BigInteger address, boolean isIpv6) {
        com.google.common.base.Preconditions.checkArgument(address.signum() >= 0, "BigInteger must be greater than or equal to 0");
        int numBytes = isIpv6 ? 16 : 4;
        byte[] addressBytes = address.toByteArray();
        byte[] targetCopyArray = new byte[numBytes];
        int srcPos = java.lang.Math.max(0, addressBytes.length - numBytes);
        int copyLength = addressBytes.length - srcPos;
        int destPos = numBytes - copyLength;
        for (int i = 0; i < srcPos; i++) {
            if (addressBytes[i] != 0) {
                throw formatIllegalArgumentException("BigInteger cannot be converted to InetAddress because it has more than %d bytes: %s", java.lang.Integer.valueOf(numBytes), address);
            }
        }
        java.lang.System.arraycopy(addressBytes, srcPos, targetCopyArray, destPos, copyLength);
        try {
            return java.net.InetAddress.getByAddress(targetCopyArray);
        } catch (java.net.UnknownHostException impossible) {
            throw new java.lang.AssertionError(impossible);
        }
    }

    public static java.net.InetAddress fromLittleEndianByteArray(byte[] addr) throws java.net.UnknownHostException {
        byte[] reversed = new byte[addr.length];
        for (int i = 0; i < addr.length; i++) {
            reversed[i] = addr[(addr.length - i) - 1];
        }
        return java.net.InetAddress.getByAddress(reversed);
    }

    public static java.net.InetAddress decrement(java.net.InetAddress address) {
        byte[] addr = address.getAddress();
        int i = addr.length - 1;
        while (i >= 0 && addr[i] == 0) {
            addr[i] = -1;
            i--;
        }
        com.google.common.base.Preconditions.checkArgument(i >= 0, "Decrementing %s would wrap.", address);
        addr[i] = (byte) (addr[i] - 1);
        return bytesToInetAddress(addr);
    }

    public static java.net.InetAddress increment(java.net.InetAddress address) {
        byte[] addr = address.getAddress();
        int i = addr.length - 1;
        while (true) {
            if (i < 0 || addr[i] != -1) {
                break;
            }
            addr[i] = 0;
            i--;
        }
        com.google.common.base.Preconditions.checkArgument(i >= 0, "Incrementing %s would wrap.", address);
        addr[i] = (byte) (addr[i] + 1);
        return bytesToInetAddress(addr);
    }

    public static boolean isMaximum(java.net.InetAddress address) {
        byte[] addr = address.getAddress();
        for (byte b : addr) {
            if (b != -1) {
                return false;
            }
        }
        return true;
    }

    private static java.lang.IllegalArgumentException formatIllegalArgumentException(java.lang.String format, java.lang.Object... args) {
        return new java.lang.IllegalArgumentException(java.lang.String.format(java.util.Locale.ROOT, format, args));
    }
}
