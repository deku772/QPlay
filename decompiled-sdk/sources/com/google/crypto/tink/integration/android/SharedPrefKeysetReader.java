package com.google.crypto.tink.integration.android;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SharedPrefKeysetReader implements com.google.crypto.tink.KeysetReader {
    private final java.lang.String keysetName;
    private final android.content.SharedPreferences sharedPreferences;

    public SharedPrefKeysetReader(android.content.Context context, java.lang.String keysetName, java.lang.String prefFilename) throws java.io.IOException {
        if (keysetName == null) {
            throw new java.lang.IllegalArgumentException("keysetName cannot be null");
        }
        this.keysetName = keysetName;
        android.content.Context appContext = context.getApplicationContext();
        if (prefFilename == null) {
            this.sharedPreferences = android.preference.PreferenceManager.getDefaultSharedPreferences(appContext);
        } else {
            this.sharedPreferences = appContext.getSharedPreferences(prefFilename, 0);
        }
    }

    private byte[] readPref() throws java.io.IOException {
        try {
            java.lang.String keysetHex = this.sharedPreferences.getString(this.keysetName, null);
            if (keysetHex == null) {
                throw new java.io.FileNotFoundException(java.lang.String.format("can't read keyset; the pref value %s does not exist", this.keysetName));
            }
            return com.google.crypto.tink.subtle.Hex.decode(keysetHex);
        } catch (java.lang.ClassCastException | java.lang.IllegalArgumentException e) {
            throw new java.io.CharConversionException(java.lang.String.format("can't read keyset; the pref value %s is not a valid hex string", this.keysetName));
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.Keyset read() throws java.io.IOException {
        return com.google.crypto.tink.proto.Keyset.parseFrom(readPref(), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.EncryptedKeyset readEncrypted() throws java.io.IOException {
        return com.google.crypto.tink.proto.EncryptedKeyset.parseFrom(readPref(), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }
}
