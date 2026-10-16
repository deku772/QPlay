package com.share.connect.wifip2p;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiUtils {
    public static final int MAX_2_4G_CHANNEL = 14;
    public static final int MAX_5G_CHANNEL = 165;
    public static final int MIN_2_4G_CHANNEL = 1;
    public static final int MIN_5G_CHANNEL = 36;
    private static final java.lang.String TAG = "WifiUtils";
    private static final androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer> WIFI_CHANNELS = new androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer>() { // from class: com.share.connect.wifip2p.WifiUtils.1
        {
            put(1, 2412);
            put(2, 2417);
            put(3, 2422);
            put(4, 2427);
            put(5, 2432);
            put(6, 2437);
            put(7, 2442);
            put(8, 2447);
            put(9, 2452);
            put(10, 2457);
            put(11, 2462);
            put(12, 2467);
            put(13, 2472);
            put(14, 2484);
            put(36, 5180);
            put(40, 5200);
            put(44, 5220);
            put(48, 5240);
            put(52, 5260);
            put(56, 5280);
            put(60, 5300);
            put(64, 5320);
            put(100, 5500);
            put(104, 5520);
            put(108, 5540);
            put(112, 5560);
            put(116, 5580);
            put(120, 5600);
            put(124, 5620);
            put(java.lang.Integer.valueOf(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT), 5640);
            put(132, 5660);
            put(136, 5680);
            put(140, 5700);
            put(149, 5745);
            put(153, 5765);
            put(157, 5785);
            put(161, 5805);
            put(java.lang.Integer.valueOf(com.share.connect.wifip2p.WifiUtils.MAX_5G_CHANNEL), 5825);
        }
    };
    private static final androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer> ALLOWED_CHANNELS = new androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer>() { // from class: com.share.connect.wifip2p.WifiUtils.2
        {
            put(1, 2412);
            put(36, 5180);
        }
    };

    private static boolean is5GHzChannel(int channel) {
        androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer> arrayMap = WIFI_CHANNELS;
        if (arrayMap.containsKey(java.lang.Integer.valueOf(channel))) {
            return ((java.lang.Integer) arrayMap.get(java.lang.Integer.valueOf(channel))).intValue() >= 5000;
        }
        com.easy.logger.EasyLog.w(TAG, "Channel: " + channel + " isn't recognized channel, returning false.");
        return false;
    }

    public static int getCurrentWifiFrequency(android.net.wifi.WifiManager manager) {
        int frequency = -1;
        android.net.wifi.WifiInfo wifiInfo = manager.getConnectionInfo();
        if (wifiInfo != null) {
            if (android.os.Build.VERSION.SDK_INT >= 21) {
                frequency = wifiInfo.getFrequency();
            } else {
                java.util.List<android.net.wifi.ScanResult> results = manager.getScanResults();
                for (android.net.wifi.ScanResult result : results) {
                    if (result.BSSID.equalsIgnoreCase(wifiInfo.getBSSID())) {
                        frequency = result.frequency;
                    }
                }
            }
        }
        com.easy.logger.EasyLog.i(TAG, "Current AP frequency: " + frequency);
        return frequency;
    }

    static int getChannelByFrequency(int frequency) {
        for (java.util.Map.Entry<java.lang.Integer, java.lang.Integer> entry : ALLOWED_CHANNELS.entrySet()) {
            if (entry.getValue().intValue() == frequency) {
                int channel = entry.getKey().intValue();
                return channel;
            }
        }
        return 0;
    }

    public static void updateWifiChannelMaps(int[] channelArray) {
        ALLOWED_CHANNELS.clear();
        boolean has2GChannel = false;
        boolean has5GChannel = false;
        for (int channel : channelArray) {
            androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer> arrayMap = WIFI_CHANNELS;
            if (arrayMap.containsKey(java.lang.Integer.valueOf(channel))) {
                ALLOWED_CHANNELS.put(java.lang.Integer.valueOf(channel), (java.lang.Integer) arrayMap.get(java.lang.Integer.valueOf(channel)));
            }
            if (channel >= 36) {
                has5GChannel = true;
            } else {
                has2GChannel = true;
            }
        }
        if (!has2GChannel) {
            ALLOWED_CHANNELS.put(1, 2412);
        }
        if (!has5GChannel) {
            ALLOWED_CHANNELS.put(36, 5180);
        }
        com.easy.logger.EasyLog.i(TAG, "updateWifiChannelMaps: " + ALLOWED_CHANNELS.toString());
    }

    public static int getFrequencyByChannel(int channel) {
        androidx.collection.ArrayMap<java.lang.Integer, java.lang.Integer> arrayMap = WIFI_CHANNELS;
        if (!arrayMap.containsKey(java.lang.Integer.valueOf(channel))) {
            return 0;
        }
        int frequency = ((java.lang.Integer) arrayMap.get(java.lang.Integer.valueOf(channel))).intValue();
        return frequency;
    }

    public static int selectChannel(int perfBand, int phoneChannel, android.net.wifi.WifiManager wifiManager) {
        int selectedChannel;
        int selectedChannel2 = 0;
        int frequency = getCurrentWifiFrequency(wifiManager);
        if (frequency != -1 && ((frequency > 5000 && perfBand == 1) || (frequency < 5000 && perfBand == 0))) {
            selectedChannel2 = getChannelByFrequency(frequency);
        }
        if (selectedChannel2 > 0) {
            com.easy.logger.EasyLog.i(TAG, "Selected wifi sta channel: " + selectedChannel2);
            return selectedChannel2;
        }
        if ((phoneChannel >= 36 || perfBand == 0) && ALLOWED_CHANNELS.containsKey(java.lang.Integer.valueOf(phoneChannel))) {
            com.easy.logger.EasyLog.i(TAG, "Selected wifi phone channel: " + phoneChannel);
            return phoneChannel;
        }
        int selected2GChannel = 14;
        int selected5GChannel = MAX_5G_CHANNEL;
        java.util.Iterator it = ALLOWED_CHANNELS.keySet().iterator();
        while (it.hasNext()) {
            int channel = ((java.lang.Integer) it.next()).intValue();
            if (channel >= 36) {
                selected5GChannel = java.lang.Math.min(channel, selected5GChannel);
            } else if (channel >= 1) {
                selected2GChannel = java.lang.Math.min(channel, selected2GChannel);
            }
        }
        if (perfBand == 1) {
            selectedChannel = selected5GChannel;
        } else {
            selectedChannel = selected2GChannel;
        }
        com.easy.logger.EasyLog.i(TAG, "Selected wifi min channel: " + selectedChannel);
        return selectedChannel;
    }

    static boolean is5GHzSupported(android.net.wifi.WifiManager manager) throws java.io.IOException {
        if (!com.easy.logger.BuildConfig.DEBUG) {
            return getSys5GHzSupported(manager);
        }
        java.io.File configFile = new java.io.File(android.os.Environment.getExternalStorageDirectory(), "share-wifi-config.txt");
        if (!configFile.exists()) {
            return getSys5GHzSupported(manager);
        }
        java.io.FileInputStream in = null;
        try {
            in = new java.io.FileInputStream(configFile);
            byte[] buffer = new byte[1048576];
            int length = in.read(buffer);
            org.json.JSONObject config = new org.json.JSONObject(new java.lang.String(buffer, 0, length, java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT)));
            java.lang.String band = config.getString("band");
            com.easy.logger.EasyLog.d(TAG, "Read \"band\": " + band + ", and the truth is is5GHzBandSupported=" + manager.is5GHzBandSupported());
            if (android.text.TextUtils.isEmpty(band)) {
                return getSys5GHzSupported(manager);
            }
            if ("1".equals(band)) {
                return true;
            }
            if ("0".equals(band)) {
                return false;
            }
            return getSys5GHzSupported(manager);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Error while read debug 5GHz supported value", e);
            return getSys5GHzSupported(manager);
        } finally {
            closeQuietly(in);
        }
    }

    private static boolean getSys5GHzSupported(android.net.wifi.WifiManager manager) {
        boolean is5GHzBandSupported = manager.is5GHzBandSupported();
        com.easy.logger.EasyLog.i(TAG, "System 5GHz supported=" + is5GHzBandSupported);
        return is5GHzBandSupported;
    }

    static void closeQuietly(java.io.Closeable closeable) throws java.io.IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.lang.Exception e) {
            }
        }
    }
}
