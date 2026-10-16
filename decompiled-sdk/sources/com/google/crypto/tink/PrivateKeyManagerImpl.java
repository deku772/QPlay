package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class PrivateKeyManagerImpl<PrimitiveT, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, PublicKeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> extends com.google.crypto.tink.KeyManagerImpl<PrimitiveT, KeyProtoT> implements com.google.crypto.tink.PrivateKeyManager<PrimitiveT> {
    private final com.google.crypto.tink.PrivateKeyTypeManager<KeyProtoT, PublicKeyProtoT> privateKeyManager;
    private final com.google.crypto.tink.KeyTypeManager<PublicKeyProtoT> publicKeyManager;

    @Override // com.google.crypto.tink.KeyManagerImpl, com.google.crypto.tink.KeyManager
    public /* bridge */ /* synthetic */ int getVersion() {
        return super.getVersion();
    }

    public PrivateKeyManagerImpl(com.google.crypto.tink.PrivateKeyTypeManager<KeyProtoT, PublicKeyProtoT> privateKeyManager, com.google.crypto.tink.KeyTypeManager<PublicKeyProtoT> publicKeyManager, java.lang.Class<PrimitiveT> primitiveClass) {
        super(privateKeyManager, primitiveClass);
        this.privateKeyManager = privateKeyManager;
        this.publicKeyManager = publicKeyManager;
    }

    @Override // com.google.crypto.tink.PrivateKeyManager
    public com.google.crypto.tink.proto.KeyData getPublicKeyData(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws java.security.GeneralSecurityException {
        try {
            KeyProtoT privKeyProto = this.privateKeyManager.parseKey(serializedKey);
            this.privateKeyManager.validateKey(privKeyProto);
            com.google.crypto.tink.shaded.protobuf.MessageLite publicKey = this.privateKeyManager.getPublicKey(privKeyProto);
            this.publicKeyManager.validateKey(publicKey);
            return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(this.publicKeyManager.getKeyType()).setValue(publicKey.toByteString()).setKeyMaterialType(this.publicKeyManager.keyMaterialType()).build();
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("expected serialized proto of type ", e);
        }
    }
}
