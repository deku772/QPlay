package com.share.connect.wifiap;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiApConfigHelper {
    private static final int ANDROID_P_BAND_5GHZ = 1;
    private static final int ANDROID_R_BAND_5GHZ = 2;
    private static final java.lang.String TAG = "WifiApConfig";
    private static final int WPA2_PSK = 4;
    private final java.lang.Object mConfig;

    private WifiApConfigHelper(com.share.connect.wifiap.WifiApConfigHelper.Builder b) {
        this.mConfig = b.mConfig;
    }

    public java.lang.String getSsid() {
        if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
            java.lang.Object obj = this.mConfig;
            if (obj instanceof android.net.wifi.WifiConfiguration) {
                return ((android.net.wifi.WifiConfiguration) obj).SSID;
            }
            return null;
        }
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            java.lang.Object obj2 = this.mConfig;
            if (obj2 instanceof android.net.wifi.SoftApConfiguration) {
                return ((android.net.wifi.SoftApConfiguration) obj2).getSsid();
            }
            return null;
        }
        com.easy.logger.EasyLog.e(TAG, "the version less than Android P don't support");
        return null;
    }

    public java.lang.String getPassword() {
        if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
            java.lang.Object obj = this.mConfig;
            if (obj instanceof android.net.wifi.WifiConfiguration) {
                return ((android.net.wifi.WifiConfiguration) obj).preSharedKey;
            }
            return null;
        }
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            java.lang.Object obj2 = this.mConfig;
            if (obj2 instanceof android.net.wifi.SoftApConfiguration) {
                return ((android.net.wifi.SoftApConfiguration) obj2).getPassphrase();
            }
            return null;
        }
        com.easy.logger.EasyLog.e(TAG, "the version less than Android P don't support");
        return null;
    }

    public int getChannel() {
        if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
            if (this.mConfig instanceof android.net.wifi.WifiConfiguration) {
                try {
                    return ((java.lang.Integer) android.net.wifi.WifiConfiguration.class.getDeclaredField("apChannel").get(this.mConfig)).intValue();
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "apChannel filed error: ", e);
                }
            }
        } else if (android.os.Build.VERSION.SDK_INT >= 30) {
            if (this.mConfig instanceof android.net.wifi.SoftApConfiguration) {
                try {
                    return ((java.lang.Integer) android.net.wifi.SoftApConfiguration.class.getDeclaredMethod("getChannel", new java.lang.Class[0]).invoke(this.mConfig, new java.lang.Object[0])).intValue();
                } catch (java.lang.Exception e2) {
                    com.easy.logger.EasyLog.e(TAG, "apChannel method error: ", e2);
                }
            }
        } else {
            com.easy.logger.EasyLog.e(TAG, "the version less than Android P don't support");
        }
        return 0;
    }

    public int getBand() {
        if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
            if (this.mConfig instanceof android.net.wifi.WifiConfiguration) {
                try {
                    return ((java.lang.Integer) android.net.wifi.WifiConfiguration.class.getDeclaredField("apBand").get(this.mConfig)).intValue();
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "apBand filed error: ", e);
                }
            }
        } else if (android.os.Build.VERSION.SDK_INT >= 30) {
            if (this.mConfig instanceof android.net.wifi.SoftApConfiguration) {
                try {
                    return ((java.lang.Integer) android.net.wifi.SoftApConfiguration.class.getDeclaredMethod("getBand", new java.lang.Class[0]).invoke(this.mConfig, new java.lang.Object[0])).intValue();
                } catch (java.lang.Exception e2) {
                    com.easy.logger.EasyLog.e(TAG, "getBand method error: ", e2);
                }
            }
        } else {
            com.easy.logger.EasyLog.e(TAG, "the version less than Android P don't support");
        }
        return 0;
    }

    public java.lang.Object getConfig() {
        return this.mConfig;
    }

    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return this.mConfig.toString();
    }

    public static class Builder {
        private java.lang.Object mConfig;
        private java.lang.Object mConfigBuilder;
        private android.net.wifi.WifiManager mWifiManager;
        private java.lang.reflect.Method passphraseMethod;
        private java.lang.reflect.Method setBandMethod;
        private java.lang.reflect.Method setChannelMethod;
        private java.lang.reflect.Method setSsidMethod;

        public Builder() throws java.lang.ClassNotFoundException {
            try {
                if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
                    java.lang.Class<?> wifiConfigurationClass = java.lang.Class.forName("android.net.wifi.WifiConfiguration");
                    this.mConfig = wifiConfigurationClass.newInstance();
                } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                    java.lang.Class builderClass = java.lang.Class.forName("android.net.wifi.SoftApConfiguration$Builder");
                    this.setSsidMethod = builderClass.getMethod("setSsid", java.lang.String.class);
                    this.passphraseMethod = builderClass.getMethod("setPassphrase", java.lang.String.class, java.lang.Integer.TYPE);
                    this.setChannelMethod = builderClass.getMethod("setChannel", java.lang.Integer.TYPE, java.lang.Integer.TYPE);
                    this.setBandMethod = builderClass.getMethod("setBand", java.lang.Integer.TYPE);
                    this.mConfigBuilder = builderClass.newInstance();
                } else {
                    throw new java.lang.IllegalArgumentException("the version less than Android P don't support");
                }
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "WifiApConfig constructor method error: ", e);
            }
        }

        public Builder(android.net.wifi.WifiManager wifiManager) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
            this.mWifiManager = wifiManager;
            try {
                if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
                    java.lang.reflect.Method getCfgmethod = android.net.wifi.WifiManager.class.getMethod("getWifiApConfiguration", new java.lang.Class[0]);
                    this.mConfig = getCfgmethod.invoke(this.mWifiManager, new java.lang.Object[0]);
                } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                    java.lang.reflect.Method getCfgmethod2 = android.net.wifi.WifiManager.class.getMethod("getSoftApConfiguration", new java.lang.Class[0]);
                    this.mConfig = getCfgmethod2.invoke(this.mWifiManager, new java.lang.Object[0]);
                } else {
                    throw new java.lang.IllegalArgumentException("the version less than Android P don't support");
                }
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "WifiApConfig constructor method error: ", e);
            }
        }

        public com.share.connect.wifiap.WifiApConfigHelper.Builder setSsid(java.lang.String ssid) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
                java.lang.Object obj = this.mConfig;
                if (obj != null) {
                    android.net.wifi.WifiConfiguration cfg = (android.net.wifi.WifiConfiguration) obj;
                    cfg.SSID = ssid;
                }
            } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                try {
                    this.setSsidMethod.invoke(this.mConfigBuilder, ssid);
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "setSsid error: ", e);
                }
            }
            return this;
        }

        public com.share.connect.wifiap.WifiApConfigHelper.Builder setPassword(java.lang.String password) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
                java.lang.Object obj = this.mConfig;
                if (obj != null) {
                    android.net.wifi.WifiConfiguration cfg = (android.net.wifi.WifiConfiguration) obj;
                    cfg.preSharedKey = password;
                    cfg.allowedKeyManagement.set(4);
                }
            } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                try {
                    this.passphraseMethod.invoke(this.mConfigBuilder, password, 1);
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "setSsid error: ", e);
                }
            }
            return this;
        }

        public com.share.connect.wifiap.WifiApConfigHelper.Builder setChannel(int channel) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            try {
                if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
                    java.lang.Object obj = this.mConfig;
                    if (obj != null) {
                        android.net.wifi.WifiConfiguration cfg = (android.net.wifi.WifiConfiguration) obj;
                        java.lang.reflect.Field channelField = cfg.getClass().getDeclaredField("apChannel");
                        channelField.set(cfg, java.lang.Integer.valueOf(channel));
                    }
                } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                    this.setChannelMethod.invoke(this.mConfigBuilder, java.lang.Integer.valueOf(channel), 2);
                }
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "setSsid error: ", e);
            }
            return this;
        }

        public com.share.connect.wifiap.WifiApConfigHelper.Builder setBand(int band) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            try {
                if (android.os.Build.VERSION.SDK_INT >= 28 && android.os.Build.VERSION.SDK_INT < 30) {
                    java.lang.Object obj = this.mConfig;
                    if (obj != null) {
                        android.net.wifi.WifiConfiguration cfg = (android.net.wifi.WifiConfiguration) obj;
                        java.lang.reflect.Field bandField = cfg.getClass().getDeclaredField("apBand");
                        bandField.set(cfg, java.lang.Integer.valueOf(band));
                    }
                } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                    this.setBandMethod.invoke(this.mConfigBuilder, java.lang.Integer.valueOf(band));
                }
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "setSsid error: ", e);
            }
            return this;
        }

        public com.share.connect.wifiap.WifiApConfigHelper build() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
            if (this.mConfig == null && android.os.Build.VERSION.SDK_INT >= 30) {
                try {
                    java.lang.Class builderClass = java.lang.Class.forName("android.net.wifi.SoftApConfiguration$Builder");
                    java.lang.reflect.Method apCfgBuildMethod = builderClass.getMethod("build", new java.lang.Class[0]);
                    this.mConfig = apCfgBuildMethod.invoke(this.mConfigBuilder, new java.lang.Object[0]);
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApConfigHelper.TAG, "get SoftAp Configuration error: ", e);
                }
            }
            return new com.share.connect.wifiap.WifiApConfigHelper(this);
        }
    }
}
