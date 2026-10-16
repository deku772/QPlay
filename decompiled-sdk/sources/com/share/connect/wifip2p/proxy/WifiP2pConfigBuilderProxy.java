package com.share.connect.wifip2p.proxy;

@android.annotation.SuppressLint({"NewApi", "PrivateApi"})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiP2pConfigBuilderProxy {
    private static final java.lang.String TAG = "ConfigBuilderProxy";
    private static java.lang.reflect.Method sBuild;
    private static java.lang.Class sConfigBuilder;
    private static java.lang.reflect.Field sNetworkName;
    private static java.lang.reflect.Method sSetGroupOperatingFrequency;
    private static java.lang.reflect.Method sSetNetworkName;
    private static java.lang.reflect.Method sSetPassphrase;
    private static java.lang.reflect.Method setGroupOperatingBand;

    static {
        try {
            java.lang.Class<?> cls = java.lang.Class.forName("android.net.wifi.p2p.WifiP2pConfig$Builder");
            sConfigBuilder = cls;
            sSetNetworkName = cls.getDeclaredMethod("setNetworkName", java.lang.String.class);
            sSetPassphrase = sConfigBuilder.getDeclaredMethod("setPassphrase", java.lang.String.class);
            sSetGroupOperatingFrequency = sConfigBuilder.getDeclaredMethod("setGroupOperatingFrequency", java.lang.Integer.TYPE);
            setGroupOperatingBand = sConfigBuilder.getDeclaredMethod("setGroupOperatingBand", java.lang.Integer.TYPE);
            sBuild = sConfigBuilder.getDeclaredMethod("build", new java.lang.Class[0]);
            try {
                java.lang.reflect.Field declaredField = sConfigBuilder.getDeclaredField("mNetworkName");
                sNetworkName = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.w(TAG, "Reflect private field failed, reasonable. " + e.getMessage());
            }
        } catch (java.lang.Exception e2) {
            com.easy.logger.EasyLog.e(TAG, "Reflect initialize failed.", e2);
        }
    }

    public static android.net.wifi.p2p.WifiP2pConfig getConfig(com.share.connect.wifip2p.proxy.GroupInfo groupProxy) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            java.lang.Object builder = sConfigBuilder.newInstance();
            try {
                sNetworkName.set(builder, groupProxy.getNetworkName());
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.w(TAG, "Set network name by field failed. " + e.getMessage());
                sSetNetworkName.invoke(builder, groupProxy.getNetworkName());
            }
            sSetPassphrase.invoke(builder, groupProxy.getPassphrase());
            if (groupProxy.getFrequency() == 0) {
                setGroupOperatingBand.invoke(builder, java.lang.Integer.valueOf(groupProxy.getBand()));
            } else {
                sSetGroupOperatingFrequency.invoke(builder, java.lang.Integer.valueOf(groupProxy.getFrequency()));
            }
            return (android.net.wifi.p2p.WifiP2pConfig) sBuild.invoke(builder, new java.lang.Object[0]);
        } catch (java.lang.Exception e2) {
            com.easy.logger.EasyLog.e(TAG, "Get WifiP2pConfig failed. " + e2.getMessage());
            return null;
        }
    }
}
