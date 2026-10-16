package com.google.crypto.tink.prf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class HkdfPrfKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.HkdfPrfKey> {
    private static final int MIN_KEY_SIZE = 32;

    /* renamed from: com.google.crypto.tink.prf.HkdfPrfKeyManager$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.proto.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$proto$HashType = iArr;
            try {
                iArr[com.google.crypto.tink.proto.HashType.SHA1.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA256.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA384.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA512.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.subtle.Enums.HashType convertHash(com.google.crypto.tink.proto.HashType hashType) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.prf.HkdfPrfKeyManager.AnonymousClass4.$SwitchMap$com$google$crypto$tink$proto$HashType[hashType.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA1;
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA256;
        }
        if (i == 3) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA384;
        }
        if (i == 4) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA512;
        }
        throw new java.security.GeneralSecurityException("HashType " + hashType.name() + " not known in");
    }

    HkdfPrfKeyManager() {
        super(com.google.crypto.tink.proto.HkdfPrfKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.subtle.prf.StreamingPrf, com.google.crypto.tink.proto.HkdfPrfKey>(com.google.crypto.tink.subtle.prf.StreamingPrf.class) { // from class: com.google.crypto.tink.prf.HkdfPrfKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.subtle.prf.StreamingPrf getPrimitive(com.google.crypto.tink.proto.HkdfPrfKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.prf.HkdfStreamingPrf(com.google.crypto.tink.prf.HkdfPrfKeyManager.convertHash(key.getParams().getHash()), key.getKeyValue().toByteArray(), key.getParams().getSalt().toByteArray());
            }
        }, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.prf.Prf, com.google.crypto.tink.proto.HkdfPrfKey>(com.google.crypto.tink.prf.Prf.class) { // from class: com.google.crypto.tink.prf.HkdfPrfKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.prf.Prf getPrimitive(com.google.crypto.tink.proto.HkdfPrfKey key) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.subtle.prf.PrfImpl.wrap(new com.google.crypto.tink.subtle.prf.HkdfStreamingPrf(com.google.crypto.tink.prf.HkdfPrfKeyManager.convertHash(key.getParams().getHash()), key.getKeyValue().toByteArray(), key.getParams().getSalt().toByteArray()));
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.HkdfPrfKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.SYMMETRIC;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.HkdfPrfKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        validateKeySize(key.getKeyValue().size());
        validateParams(key.getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.HkdfPrfKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.HkdfPrfKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.HkdfPrfKeyFormat, com.google.crypto.tink.proto.HkdfPrfKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.HkdfPrfKeyFormat, com.google.crypto.tink.proto.HkdfPrfKey>(com.google.crypto.tink.proto.HkdfPrfKeyFormat.class) { // from class: com.google.crypto.tink.prf.HkdfPrfKeyManager.3
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.HkdfPrfKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.prf.HkdfPrfKeyManager.validateKeySize(format.getKeySize());
                com.google.crypto.tink.prf.HkdfPrfKeyManager.validateParams(format.getParams());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HkdfPrfKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.HkdfPrfKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HkdfPrfKey createKey(com.google.crypto.tink.proto.HkdfPrfKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.HkdfPrfKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setVersion(com.google.crypto.tink.prf.HkdfPrfKeyManager.this.getVersion()).setParams(format.getParams()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HkdfPrfKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HkdfPrfKeyFormat>> result = new java.util.HashMap<>();
                result.put("HKDF_SHA256", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.HkdfPrfKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.HkdfPrfParams.newBuilder().setHash(com.google.crypto.tink.proto.HashType.SHA256)).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateKeySize(int keySize) throws java.security.GeneralSecurityException {
        if (keySize < 32) {
            throw new java.security.GeneralSecurityException("Invalid HkdfPrfKey/HkdfPrfKeyFormat: Key size too short");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateParams(com.google.crypto.tink.proto.HkdfPrfParams params) throws java.security.GeneralSecurityException {
        if (params.getHash() != com.google.crypto.tink.proto.HashType.SHA256 && params.getHash() != com.google.crypto.tink.proto.HashType.SHA512) {
            throw new java.security.GeneralSecurityException("Invalid HkdfPrfKey/HkdfPrfKeyFormat: Unsupported hash");
        }
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.prf.HkdfPrfKeyManager(), newKeyAllowed);
    }

    public static java.lang.String staticKeyType() {
        return new com.google.crypto.tink.prf.HkdfPrfKeyManager().getKeyType();
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hkdfSha256Template() {
        com.google.crypto.tink.proto.HkdfPrfKeyFormat format = com.google.crypto.tink.proto.HkdfPrfKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.HkdfPrfParams.newBuilder().setHash(com.google.crypto.tink.proto.HashType.SHA256)).build();
        return com.google.crypto.tink.KeyTemplate.create(staticKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }
}
