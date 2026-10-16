package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonKeysetWriter implements com.google.crypto.tink.KeysetWriter {
    private static final java.nio.charset.Charset UTF_8 = java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT);
    private final java.io.OutputStream outputStream;

    private JsonKeysetWriter(java.io.OutputStream stream) {
        this.outputStream = stream;
    }

    public static com.google.crypto.tink.KeysetWriter withOutputStream(java.io.OutputStream stream) {
        return new com.google.crypto.tink.JsonKeysetWriter(stream);
    }

    public static com.google.crypto.tink.KeysetWriter withFile(java.io.File file) throws java.io.IOException {
        return new com.google.crypto.tink.JsonKeysetWriter(new java.io.FileOutputStream(file));
    }

    public static com.google.crypto.tink.KeysetWriter withPath(java.lang.String path) throws java.io.IOException {
        return withFile(new java.io.File(path));
    }

    public static com.google.crypto.tink.KeysetWriter withPath(java.nio.file.Path path) throws java.io.IOException {
        return withFile(path.toFile());
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(com.google.crypto.tink.proto.Keyset keyset) throws java.io.IOException {
        try {
            try {
                java.io.OutputStream outputStream = this.outputStream;
                java.lang.String string = toJson(keyset).toString();
                java.nio.charset.Charset charset = UTF_8;
                outputStream.write(string.getBytes(charset));
                this.outputStream.write(java.lang.System.lineSeparator().getBytes(charset));
            } catch (com.google.gson.JsonParseException e) {
                throw new java.io.IOException(e);
            }
        } finally {
            this.outputStream.close();
        }
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(com.google.crypto.tink.proto.EncryptedKeyset keyset) throws java.io.IOException {
        java.io.OutputStream outputStream = this.outputStream;
        java.lang.String string = toJson(keyset).toString();
        java.nio.charset.Charset charset = UTF_8;
        outputStream.write(string.getBytes(charset));
        this.outputStream.write(java.lang.System.lineSeparator().getBytes(charset));
        this.outputStream.close();
    }

    private long toUnsignedLong(int x) {
        return x & 4294967295L;
    }

    private com.google.gson.JsonObject toJson(com.google.crypto.tink.proto.Keyset keyset) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("primaryKeyId", java.lang.Long.valueOf(toUnsignedLong(keyset.getPrimaryKeyId())));
        com.google.gson.JsonArray keys = new com.google.gson.JsonArray();
        for (com.google.crypto.tink.proto.Keyset.Key key : keyset.getKeyList()) {
            keys.add(toJson(key));
        }
        json.add("key", keys);
        return json;
    }

    private com.google.gson.JsonObject toJson(com.google.crypto.tink.proto.Keyset.Key key) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.add("keyData", toJson(key.getKeyData()));
        json.addProperty("status", key.getStatus().name());
        json.addProperty("keyId", java.lang.Long.valueOf(toUnsignedLong(key.getKeyId())));
        json.addProperty("outputPrefixType", key.getOutputPrefixType().name());
        return json;
    }

    private com.google.gson.JsonObject toJson(com.google.crypto.tink.proto.KeyData keyData) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("typeUrl", keyData.getTypeUrl());
        json.addProperty("value", com.google.crypto.tink.subtle.Base64.encode(keyData.getValue().toByteArray()));
        json.addProperty("keyMaterialType", keyData.getKeyMaterialType().name());
        return json;
    }

    private com.google.gson.JsonObject toJson(com.google.crypto.tink.proto.EncryptedKeyset keyset) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("encryptedKeyset", com.google.crypto.tink.subtle.Base64.encode(keyset.getEncryptedKeyset().toByteArray()));
        json.add("keysetInfo", toJson(keyset.getKeysetInfo()));
        return json;
    }

    private com.google.gson.JsonObject toJson(com.google.crypto.tink.proto.KeysetInfo keysetInfo) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("primaryKeyId", java.lang.Long.valueOf(toUnsignedLong(keysetInfo.getPrimaryKeyId())));
        com.google.gson.JsonArray keyInfos = new com.google.gson.JsonArray();
        for (com.google.crypto.tink.proto.KeysetInfo.KeyInfo keyInfo : keysetInfo.getKeyInfoList()) {
            keyInfos.add(toJson(keyInfo));
        }
        json.add("keyInfo", keyInfos);
        return json;
    }

    private com.google.gson.JsonObject toJson(com.google.crypto.tink.proto.KeysetInfo.KeyInfo keyInfo) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("typeUrl", keyInfo.getTypeUrl());
        json.addProperty("status", keyInfo.getStatus().name());
        json.addProperty("keyId", java.lang.Integer.valueOf(keyInfo.getKeyId()));
        json.addProperty("outputPrefixType", keyInfo.getOutputPrefixType().name());
        return json;
    }
}
