package com.google.crypto.tink.config;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TinkFips {

    public enum AlgorithmFipsCompatibility {
        ALGORITHM_NOT_FIPS { // from class: com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.1
            @Override // com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility
            public boolean isCompatible() {
                return !com.google.crypto.tink.config.TinkFipsStatus.useOnlyFips();
            }
        },
        ALGORITHM_REQUIRES_BORINGCRYPTO { // from class: com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.2
            @Override // com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility
            public boolean isCompatible() {
                return !com.google.crypto.tink.config.TinkFipsStatus.useOnlyFips() || com.google.crypto.tink.config.TinkFipsStatus.fipsModuleAvailable();
            }
        };

        public abstract boolean isCompatible();
    }

    public static boolean useOnlyFips() {
        return com.google.crypto.tink.config.TinkFipsStatus.useOnlyFips();
    }

    public static boolean fipsModuleAvailable() {
        return com.google.crypto.tink.config.TinkFipsStatus.fipsModuleAvailable();
    }

    private TinkFips() {
    }
}
