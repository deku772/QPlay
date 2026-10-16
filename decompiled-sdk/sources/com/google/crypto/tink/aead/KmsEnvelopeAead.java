package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KmsEnvelopeAead implements com.google.crypto.tink.Aead {
    private static final byte[] EMPTY_AAD = new byte[0];
    private static final int LENGTH_ENCRYPTED_DEK = 4;
    private final com.google.crypto.tink.proto.KeyTemplate dekTemplate;
    private final com.google.crypto.tink.Aead remote;

    public KmsEnvelopeAead(com.google.crypto.tink.proto.KeyTemplate dekTemplate, com.google.crypto.tink.Aead remote) {
        this.dekTemplate = dekTemplate;
        this.remote = remote;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        byte[] dek = com.google.crypto.tink.Registry.newKey(this.dekTemplate).toByteArray();
        byte[] encryptedDek = this.remote.encrypt(dek, EMPTY_AAD);
        com.google.crypto.tink.Aead aead = (com.google.crypto.tink.Aead) com.google.crypto.tink.Registry.getPrimitive(this.dekTemplate.getTypeUrl(), dek, com.google.crypto.tink.Aead.class);
        byte[] payload = aead.encrypt(plaintext, associatedData);
        return buildCiphertext(encryptedDek, payload);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        try {
            java.nio.ByteBuffer buffer = java.nio.ByteBuffer.wrap(ciphertext);
            int encryptedDekSize = buffer.getInt();
            if (encryptedDekSize <= 0 || encryptedDekSize > ciphertext.length - 4) {
                throw new java.security.GeneralSecurityException("invalid ciphertext");
            }
            byte[] encryptedDek = new byte[encryptedDekSize];
            buffer.get(encryptedDek, 0, encryptedDekSize);
            byte[] payload = new byte[buffer.remaining()];
            buffer.get(payload, 0, buffer.remaining());
            byte[] dek = this.remote.decrypt(encryptedDek, EMPTY_AAD);
            com.google.crypto.tink.Aead aead = (com.google.crypto.tink.Aead) com.google.crypto.tink.Registry.getPrimitive(this.dekTemplate.getTypeUrl(), dek, com.google.crypto.tink.Aead.class);
            return aead.decrypt(payload, associatedData);
        } catch (java.lang.IndexOutOfBoundsException | java.lang.NegativeArraySizeException | java.nio.BufferUnderflowException e) {
            throw new java.security.GeneralSecurityException("invalid ciphertext", e);
        }
    }

    private byte[] buildCiphertext(final byte[] encryptedDek, final byte[] payload) {
        return java.nio.ByteBuffer.allocate(encryptedDek.length + 4 + payload.length).putInt(encryptedDek.length).put(encryptedDek).put(payload).array();
    }
}
