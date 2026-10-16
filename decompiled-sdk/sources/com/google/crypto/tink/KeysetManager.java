package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeysetManager {
    private final com.google.crypto.tink.proto.Keyset.Builder keysetBuilder;

    private KeysetManager(com.google.crypto.tink.proto.Keyset.Builder val) {
        this.keysetBuilder = val;
    }

    public static com.google.crypto.tink.KeysetManager withKeysetHandle(com.google.crypto.tink.KeysetHandle val) {
        return new com.google.crypto.tink.KeysetManager(val.getKeyset().toBuilder());
    }

    public static com.google.crypto.tink.KeysetManager withEmptyKeyset() {
        return new com.google.crypto.tink.KeysetManager(com.google.crypto.tink.proto.Keyset.newBuilder());
    }

    public synchronized com.google.crypto.tink.KeysetHandle getKeysetHandle() throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.KeysetHandle.fromKeyset(this.keysetBuilder.build());
    }

    @java.lang.Deprecated
    public synchronized com.google.crypto.tink.KeysetManager rotate(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        addNewKey(keyTemplate, true);
        return this;
    }

    @java.lang.Deprecated
    public synchronized com.google.crypto.tink.KeysetManager add(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        addNewKey(keyTemplate, false);
        return this;
    }

    public synchronized com.google.crypto.tink.KeysetManager add(com.google.crypto.tink.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        addNewKey(keyTemplate.getProto(), false);
        return this;
    }

    public synchronized com.google.crypto.tink.KeysetManager add(com.google.crypto.tink.tinkkey.KeyHandle keyHandle, com.google.crypto.tink.tinkkey.KeyAccess access) throws java.security.GeneralSecurityException {
        try {
            com.google.crypto.tink.tinkkey.ProtoKey pkey = (com.google.crypto.tink.tinkkey.ProtoKey) keyHandle.getKey(access);
            this.keysetBuilder.addKey(createKeysetKey(pkey.getProtoKey(), com.google.crypto.tink.KeyTemplate.toProto(pkey.getOutputPrefixType())));
        } catch (java.lang.ClassCastException e) {
            throw new java.lang.UnsupportedOperationException("KeyHandles which contain TinkKeys that are not ProtoKeys are not yet supported.", e);
        }
        return this;
    }

    @java.lang.Deprecated
    public synchronized int addNewKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate, boolean asPrimary) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.proto.Keyset.Key key;
        key = newKey(keyTemplate);
        this.keysetBuilder.addKey(key);
        if (asPrimary) {
            this.keysetBuilder.setPrimaryKeyId(key.getKeyId());
        }
        return key.getKeyId();
    }

    public synchronized com.google.crypto.tink.KeysetManager setPrimary(int keyId) throws java.security.GeneralSecurityException {
        for (int i = 0; i < this.keysetBuilder.getKeyCount(); i++) {
            com.google.crypto.tink.proto.Keyset.Key key = this.keysetBuilder.getKey(i);
            if (key.getKeyId() == keyId) {
                if (!key.getStatus().equals(com.google.crypto.tink.proto.KeyStatusType.ENABLED)) {
                    throw new java.security.GeneralSecurityException("cannot set key as primary because it's not enabled: " + keyId);
                }
                this.keysetBuilder.setPrimaryKeyId(keyId);
            }
        }
        throw new java.security.GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    @java.lang.Deprecated
    public synchronized com.google.crypto.tink.KeysetManager promote(int keyId) throws java.security.GeneralSecurityException {
        return setPrimary(keyId);
    }

    public synchronized com.google.crypto.tink.KeysetManager enable(int keyId) throws java.security.GeneralSecurityException {
        for (int i = 0; i < this.keysetBuilder.getKeyCount(); i++) {
            com.google.crypto.tink.proto.Keyset.Key key = this.keysetBuilder.getKey(i);
            if (key.getKeyId() == keyId) {
                if (key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.ENABLED && key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.DISABLED) {
                    throw new java.security.GeneralSecurityException("cannot enable key with id " + keyId);
                }
                this.keysetBuilder.setKey(i, key.toBuilder().setStatus(com.google.crypto.tink.proto.KeyStatusType.ENABLED).build());
            }
        }
        throw new java.security.GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    public synchronized com.google.crypto.tink.KeysetManager disable(int keyId) throws java.security.GeneralSecurityException {
        if (keyId == this.keysetBuilder.getPrimaryKeyId()) {
            throw new java.security.GeneralSecurityException("cannot disable the primary key");
        }
        for (int i = 0; i < this.keysetBuilder.getKeyCount(); i++) {
            com.google.crypto.tink.proto.Keyset.Key key = this.keysetBuilder.getKey(i);
            if (key.getKeyId() == keyId) {
                if (key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.ENABLED && key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.DISABLED) {
                    throw new java.security.GeneralSecurityException("cannot disable key with id " + keyId);
                }
                this.keysetBuilder.setKey(i, key.toBuilder().setStatus(com.google.crypto.tink.proto.KeyStatusType.DISABLED).build());
            }
        }
        throw new java.security.GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    public synchronized com.google.crypto.tink.KeysetManager delete(int keyId) throws java.security.GeneralSecurityException {
        if (keyId == this.keysetBuilder.getPrimaryKeyId()) {
            throw new java.security.GeneralSecurityException("cannot delete the primary key");
        }
        for (int i = 0; i < this.keysetBuilder.getKeyCount(); i++) {
            com.google.crypto.tink.proto.Keyset.Key key = this.keysetBuilder.getKey(i);
            if (key.getKeyId() == keyId) {
                this.keysetBuilder.removeKey(i);
            }
        }
        throw new java.security.GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    public synchronized com.google.crypto.tink.KeysetManager destroy(int keyId) throws java.security.GeneralSecurityException {
        if (keyId == this.keysetBuilder.getPrimaryKeyId()) {
            throw new java.security.GeneralSecurityException("cannot destroy the primary key");
        }
        for (int i = 0; i < this.keysetBuilder.getKeyCount(); i++) {
            com.google.crypto.tink.proto.Keyset.Key key = this.keysetBuilder.getKey(i);
            if (key.getKeyId() == keyId) {
                if (key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.ENABLED && key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.DISABLED && key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.DESTROYED) {
                    throw new java.security.GeneralSecurityException("cannot destroy key with id " + keyId);
                }
                this.keysetBuilder.setKey(i, key.toBuilder().setStatus(com.google.crypto.tink.proto.KeyStatusType.DESTROYED).clearKeyData().build());
            }
        }
        throw new java.security.GeneralSecurityException("key not found: " + keyId);
        return this;
    }

    private synchronized com.google.crypto.tink.proto.Keyset.Key newKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        return createKeysetKey(com.google.crypto.tink.Registry.newKeyData(keyTemplate), keyTemplate.getOutputPrefixType());
    }

    private synchronized com.google.crypto.tink.proto.Keyset.Key createKeysetKey(com.google.crypto.tink.proto.KeyData keyData, com.google.crypto.tink.proto.OutputPrefixType outputPrefixType) throws java.security.GeneralSecurityException {
        int keyId;
        keyId = newKeyId();
        if (outputPrefixType == com.google.crypto.tink.proto.OutputPrefixType.UNKNOWN_PREFIX) {
            throw new java.security.GeneralSecurityException("unknown output prefix type");
        }
        return com.google.crypto.tink.proto.Keyset.Key.newBuilder().setKeyData(keyData).setKeyId(keyId).setStatus(com.google.crypto.tink.proto.KeyStatusType.ENABLED).setOutputPrefixType(outputPrefixType).build();
    }

    private synchronized boolean keyIdExists(int keyId) {
        for (com.google.crypto.tink.proto.Keyset.Key key : this.keysetBuilder.getKeyList()) {
            if (key.getKeyId() == keyId) {
                return true;
            }
        }
        return false;
    }

    private synchronized int newKeyId() {
        int keyId;
        keyId = randPositiveInt();
        while (keyIdExists(keyId)) {
            keyId = randPositiveInt();
        }
        return keyId;
    }

    private static int randPositiveInt() {
        java.security.SecureRandom secureRandom = new java.security.SecureRandom();
        byte[] rand = new byte[4];
        int result = 0;
        while (result == 0) {
            secureRandom.nextBytes(rand);
            result = ((rand[0] & com.google.common.base.Ascii.DEL) << 24) | ((rand[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((rand[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | (rand[3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
        }
        return result;
    }
}
