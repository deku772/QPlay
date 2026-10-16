package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Config {
    public static com.google.crypto.tink.proto.KeyTypeEntry getTinkKeyTypeEntry(java.lang.String catalogueName, java.lang.String primitiveName, java.lang.String keyProtoName, int keyManagerVersion, boolean newKeyAllowed) {
        return com.google.crypto.tink.proto.KeyTypeEntry.newBuilder().setPrimitiveName(primitiveName).setTypeUrl("type.googleapis.com/google.crypto.tink." + keyProtoName).setKeyManagerVersion(keyManagerVersion).setNewKeyAllowed(newKeyAllowed).setCatalogueName(catalogueName).build();
    }

    public static void register(com.google.crypto.tink.proto.RegistryConfig config) throws java.security.GeneralSecurityException {
        for (com.google.crypto.tink.proto.KeyTypeEntry entry : config.getEntryList()) {
            registerKeyType(entry);
        }
    }

    public static void registerKeyType(com.google.crypto.tink.proto.KeyTypeEntry entry) throws java.security.GeneralSecurityException {
        validate(entry);
        if (entry.getCatalogueName().equals("TinkAead") || entry.getCatalogueName().equals("TinkMac") || entry.getCatalogueName().equals("TinkHybridDecrypt") || entry.getCatalogueName().equals("TinkHybridEncrypt") || entry.getCatalogueName().equals("TinkPublicKeySign") || entry.getCatalogueName().equals("TinkPublicKeyVerify") || entry.getCatalogueName().equals("TinkStreamingAead") || entry.getCatalogueName().equals("TinkDeterministicAead")) {
            return;
        }
        com.google.crypto.tink.Catalogue<?> catalogue = com.google.crypto.tink.Registry.getCatalogue(entry.getCatalogueName());
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(catalogue.getPrimitiveWrapper());
        com.google.crypto.tink.KeyManager<?> keyManager = catalogue.getKeyManager(entry.getTypeUrl(), entry.getPrimitiveName(), entry.getKeyManagerVersion());
        com.google.crypto.tink.Registry.registerKeyManager(keyManager, entry.getNewKeyAllowed());
    }

    private static void validate(com.google.crypto.tink.proto.KeyTypeEntry entry) throws java.security.GeneralSecurityException {
        if (entry.getTypeUrl().isEmpty()) {
            throw new java.security.GeneralSecurityException("Missing type_url.");
        }
        if (entry.getPrimitiveName().isEmpty()) {
            throw new java.security.GeneralSecurityException("Missing primitive_name.");
        }
        if (entry.getCatalogueName().isEmpty()) {
            throw new java.security.GeneralSecurityException("Missing catalogue_name.");
        }
    }
}
