package com.google.crypto.tink.config;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TinkConfig {

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig TINK_1_0_0 = com.google.crypto.tink.proto.RegistryConfig.newBuilder().mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.hybrid.HybridConfig.TINK_1_0_0).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.signature.SignatureConfig.TINK_1_0_0).setConfigName("TINK_1_0_0").build();

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig TINK_1_1_0 = com.google.crypto.tink.proto.RegistryConfig.newBuilder().mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.hybrid.HybridConfig.TINK_1_1_0).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.signature.SignatureConfig.TINK_1_1_0).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.daead.DeterministicAeadConfig.TINK_1_1_0).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.streamingaead.StreamingAeadConfig.TINK_1_1_0).setConfigName("TINK_1_1_0").build();

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig LATEST = com.google.crypto.tink.proto.RegistryConfig.newBuilder().mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.hybrid.HybridConfig.LATEST).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.signature.SignatureConfig.LATEST).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.daead.DeterministicAeadConfig.LATEST).mergeFrom((com.google.crypto.tink.proto.RegistryConfig.Builder) com.google.crypto.tink.streamingaead.StreamingAeadConfig.LATEST).setConfigName("TINK").build();

    @java.lang.Deprecated
    public static void init() throws java.security.GeneralSecurityException {
        register();
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.daead.DeterministicAeadConfig.register();
        com.google.crypto.tink.hybrid.HybridConfig.register();
        com.google.crypto.tink.prf.PrfConfig.register();
        com.google.crypto.tink.signature.SignatureConfig.register();
        com.google.crypto.tink.streamingaead.StreamingAeadConfig.register();
    }
}
