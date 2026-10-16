package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class NetworkInterfaceUtils {
    private static final java.lang.String TAG = "NetworkInterfaceUtils";

    NetworkInterfaceUtils() {
    }

    @androidx.annotation.Nullable
    private static java.net.NetworkInterface getNetworkInterfaceByRegex(java.util.List<java.lang.String> listOfRegex) throws java.net.SocketException {
        com.easy.logger.EasyLog.i(TAG, "getNetworkInterfaceByRegex: regex=" + listOfRegex);
        java.util.List<java.util.regex.Pattern> patterns = new java.util.ArrayList<>();
        for (java.lang.String regex : listOfRegex) {
            patterns.add(java.util.regex.Pattern.compile(regex));
        }
        try {
            java.util.Enumeration<java.net.NetworkInterface> enumeration = java.net.NetworkInterface.getNetworkInterfaces();
            if (enumeration == null) {
                return null;
            }
            java.util.List<java.net.NetworkInterface> ifaces = java.util.Collections.list(enumeration);
            for (java.util.regex.Pattern pattern : patterns) {
                for (java.net.NetworkInterface iface : ifaces) {
                    if (pattern.matcher(getDisplayNameNotNull(iface)).matches()) {
                        return iface;
                    }
                }
            }
            return null;
        } catch (java.net.SocketException e) {
            com.easy.logger.EasyLog.e(TAG, "Get NetworkInterfaces failed", e);
            return null;
        }
    }

    static java.lang.String getHostAddressByInterface(java.net.NetworkInterface networkInterface) {
        java.util.Enumeration<java.net.InetAddress> enumeration = networkInterface.getInetAddresses();
        while (enumeration != null && enumeration.hasMoreElements()) {
            java.net.InetAddress inetAddress = enumeration.nextElement();
            if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof java.net.Inet4Address)) {
                java.lang.String hostAddress = inetAddress.getHostAddress();
                com.easy.logger.EasyLog.i(TAG, "getHostAddressByInterface: networkInterface=" + networkInterface.getDisplayName() + ", hostAddress=" + hostAddress);
                return hostAddress;
            }
            com.easy.logger.EasyLog.w(TAG, "networkInterface=" + networkInterface.getDisplayName() + ",s InetAddress=" + inetAddress + " not matches.");
        }
        return null;
    }

    static java.lang.String getIpByIFaces(java.util.List<java.lang.String> ifaces) throws java.net.SocketException {
        java.net.NetworkInterface mostFitInterface = getNetworkInterfaceByRegex(ifaces);
        if (mostFitInterface != null) {
            return getHostAddressByInterface(mostFitInterface);
        }
        com.easy.logger.EasyLog.w(TAG, "getSelfHostAddress: mostFitInterface is null");
        return null;
    }

    private static java.lang.String getDisplayNameNotNull(java.net.NetworkInterface iface) {
        java.lang.String displayName = iface.getDisplayName();
        return displayName == null ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : displayName;
    }
}
