package com.share.connect.wifip2p.proxy;

@android.annotation.SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiP2pManagerProxy {
    private static final java.lang.String TAG = "WifiP2pManagerProxy";

    public interface PersistentGroupInfoListener {
        void onPersistentGroupInfoAvailable(java.util.Collection<android.net.wifi.p2p.WifiP2pGroup> collection);
    }

    public static boolean setP2pChannel(android.net.wifi.p2p.WifiP2pManager manager, android.net.wifi.p2p.WifiP2pManager.Channel channel, int operatingChannel, android.net.wifi.p2p.WifiP2pManager.ActionListener actionListener) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        com.easy.logger.EasyLog.d(TAG, "Try to set channel to " + operatingChannel);
        try {
            java.lang.reflect.Method setChannel = android.net.wifi.p2p.WifiP2pManager.class.getDeclaredMethod("setWifiP2pChannels", android.net.wifi.p2p.WifiP2pManager.Channel.class, java.lang.Integer.TYPE, java.lang.Integer.TYPE, android.net.wifi.p2p.WifiP2pManager.ActionListener.class);
            setChannel.invoke(manager, channel, 0, java.lang.Integer.valueOf(operatingChannel), actionListener);
            return true;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "setWifiP2pChannels invoke failed", e);
            return false;
        }
    }

    public static boolean requestPersistentGroupInfo(android.net.wifi.p2p.WifiP2pManager manager, android.net.wifi.p2p.WifiP2pManager.Channel channel, final com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.PersistentGroupInfoListener listener) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            java.lang.Class groupListClazz = java.lang.Class.forName("android.net.wifi.p2p.WifiP2pGroupList");
            final java.lang.reflect.Method getGroupList = groupListClazz.getDeclaredMethod("getGroupList", new java.lang.Class[0]);
            java.lang.reflect.InvocationHandler handler = new java.lang.reflect.InvocationHandler() { // from class: com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.1
                @Override // java.lang.reflect.InvocationHandler
                public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] args) throws java.lang.Throwable {
                    if (android.text.TextUtils.equals("onPersistentGroupInfoAvailable", method.getName())) {
                        java.util.Collection<android.net.wifi.p2p.WifiP2pGroup> groups = (java.util.Collection) getGroupList.invoke(args[0], new java.lang.Object[0]);
                        com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.PersistentGroupInfoListener persistentGroupInfoListener = listener;
                        if (persistentGroupInfoListener != null) {
                            persistentGroupInfoListener.onPersistentGroupInfoAvailable(groups);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
            };
            java.lang.Class listenerClazz = java.lang.Class.forName("android.net.wifi.p2p.WifiP2pManager$PersistentGroupInfoListener");
            java.lang.reflect.Method requestPersistentGroupInfo = android.net.wifi.p2p.WifiP2pManager.class.getDeclaredMethod("requestPersistentGroupInfo", android.net.wifi.p2p.WifiP2pManager.Channel.class, listenerClazz);
            java.lang.ClassLoader classLoader = listenerClazz.getClassLoader();
            if (classLoader != null) {
                requestPersistentGroupInfo.invoke(manager, channel, java.lang.reflect.Proxy.newProxyInstance(classLoader, new java.lang.Class[]{listenerClazz}, handler));
            }
            return true;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.w(TAG, "Request persistent group info failed.", e);
            return false;
        }
    }

    public static void deletePersistentGroup(android.net.wifi.p2p.WifiP2pManager manager, android.net.wifi.p2p.WifiP2pManager.Channel channel, int netId, android.net.wifi.p2p.WifiP2pManager.ActionListener actionListener) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        com.easy.logger.EasyLog.d(TAG, "Delete persistent group.");
        try {
            java.lang.reflect.Method deletePersistentGroup = android.net.wifi.p2p.WifiP2pManager.class.getDeclaredMethod("deletePersistentGroup", android.net.wifi.p2p.WifiP2pManager.Channel.class, java.lang.Integer.TYPE, android.net.wifi.p2p.WifiP2pManager.ActionListener.class);
            deletePersistentGroup.invoke(manager, channel, java.lang.Integer.valueOf(netId), actionListener);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.d(TAG, "Delete persistent group failed.", e);
        }
    }

    public static void deleteAllPersistentGroup(final android.net.wifi.p2p.WifiP2pManager manager, final android.net.wifi.p2p.WifiP2pManager.Channel channel) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        com.easy.logger.EasyLog.d(TAG, "Delete all persistent groups.");
        try {
            final java.lang.reflect.Method getNetworkId = android.net.wifi.p2p.WifiP2pGroup.class.getDeclaredMethod("getNetworkId", new java.lang.Class[0]);
            requestPersistentGroupInfo(manager, channel, new com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.PersistentGroupInfoListener() { // from class: com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.2
                @Override // com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.PersistentGroupInfoListener
                public void onPersistentGroupInfoAvailable(java.util.Collection<android.net.wifi.p2p.WifiP2pGroup> groups) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                    for (android.net.wifi.p2p.WifiP2pGroup group : groups) {
                        int netId = 0;
                        try {
                            netId = ((java.lang.Integer) getNetworkId.invoke(group, new java.lang.Object[0])).intValue();
                        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException e) {
                            com.easy.logger.EasyLog.e(com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.TAG, "getNetworkId exception ", e);
                        }
                        com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.deletePersistentGroup(manager, channel, netId, new com.share.connect.wifip2p.LogActionListener(com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.TAG, "Delete " + netId));
                    }
                }
            });
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.w(TAG, "Delete all persistent group failed.", e);
        }
    }
}
