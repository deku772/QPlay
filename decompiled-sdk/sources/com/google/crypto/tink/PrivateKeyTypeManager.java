package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class PrivateKeyTypeManager<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, PublicKeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> extends com.google.crypto.tink.KeyTypeManager<KeyProtoT> {
    private final java.lang.Class<PublicKeyProtoT> publicKeyClazz;

    public abstract PublicKeyProtoT getPublicKey(KeyProtoT keyProto) throws java.security.GeneralSecurityException;

    @java.lang.SafeVarargs
    protected PrivateKeyTypeManager(java.lang.Class<KeyProtoT> clazz, java.lang.Class<PublicKeyProtoT> publicKeyClazz, com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<?, KeyProtoT>... factories) {
        super(clazz, factories);
        this.publicKeyClazz = publicKeyClazz;
    }

    public final java.lang.Class<PublicKeyProtoT> getPublicKeyClass() {
        return this.publicKeyClazz;
    }
}
