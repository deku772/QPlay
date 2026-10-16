package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JavaVersion {
    private static final int majorJavaVersion = determineMajorJavaVersion();

    private static int determineMajorJavaVersion() {
        java.lang.String javaVersion = java.lang.System.getProperty("java.version");
        return getMajorJavaVersion(javaVersion);
    }

    static int getMajorJavaVersion(java.lang.String javaVersion) throws java.lang.NumberFormatException {
        int version = parseDotted(javaVersion);
        if (version == -1) {
            version = extractBeginningInt(javaVersion);
        }
        if (version == -1) {
            return 6;
        }
        return version;
    }

    private static int parseDotted(java.lang.String javaVersion) throws java.lang.NumberFormatException {
        try {
            java.lang.String[] parts = javaVersion.split("[._]");
            int firstVer = java.lang.Integer.parseInt(parts[0]);
            if (firstVer == 1 && parts.length > 1) {
                return java.lang.Integer.parseInt(parts[1]);
            }
            return firstVer;
        } catch (java.lang.NumberFormatException e) {
            return -1;
        }
    }

    private static int extractBeginningInt(java.lang.String javaVersion) {
        try {
            java.lang.StringBuilder num = new java.lang.StringBuilder();
            for (int i = 0; i < javaVersion.length(); i++) {
                char c = javaVersion.charAt(i);
                if (!java.lang.Character.isDigit(c)) {
                    break;
                }
                num.append(c);
            }
            return java.lang.Integer.parseInt(num.toString());
        } catch (java.lang.NumberFormatException e) {
            return -1;
        }
    }

    public static int getMajorJavaVersion() {
        return majorJavaVersion;
    }

    public static boolean isJava9OrLater() {
        return majorJavaVersion >= 9;
    }

    private JavaVersion() {
    }
}
