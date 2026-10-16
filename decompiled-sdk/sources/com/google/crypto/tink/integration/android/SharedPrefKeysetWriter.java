package com.google.crypto.tink.integration.android;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SharedPrefKeysetWriter implements com.google.crypto.tink.KeysetWriter {
    private final android.content.SharedPreferences.Editor editor;
    private final java.lang.String keysetName;

    public SharedPrefKeysetWriter(android.content.Context context, java.lang.String keysetName, java.lang.String prefFileName) {
        if (keysetName == null) {
            throw new java.lang.IllegalArgumentException("keysetName cannot be null");
        }
        this.keysetName = keysetName;
        android.content.Context appContext = context.getApplicationContext();
        if (prefFileName == null) {
            this.editor = android.preference.PreferenceManager.getDefaultSharedPreferences(appContext).edit();
        } else {
            this.editor = appContext.getSharedPreferences(prefFileName, 0).edit();
        }
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(com.google.crypto.tink.proto.Keyset keyset) throws java.io.IOException {
        boolean success = this.editor.putString(this.keysetName, com.google.crypto.tink.subtle.Hex.encode(keyset.toByteArray())).commit();
        if (!success) {
            throw new java.io.IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(com.google.crypto.tink.proto.EncryptedKeyset keyset) throws java.io.IOException {
        boolean success = this.editor.putString(this.keysetName, com.google.crypto.tink.subtle.Hex.encode(keyset.toByteArray())).commit();
        if (!success) {
            throw new java.io.IOException("Failed to write to SharedPreferences");
        }
    }
}
