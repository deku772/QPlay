package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonKeysetReader implements com.google.crypto.tink.KeysetReader {
    private static final java.nio.charset.Charset UTF_8 = java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT);
    private final java.io.InputStream inputStream;
    private final com.google.gson.JsonObject json;
    private boolean urlSafeBase64;

    private JsonKeysetReader(java.io.InputStream inputStream) {
        this.urlSafeBase64 = false;
        this.inputStream = inputStream;
        this.json = null;
    }

    private JsonKeysetReader(com.google.gson.JsonObject json) {
        this.urlSafeBase64 = false;
        this.json = json;
        this.inputStream = null;
    }

    public static com.google.crypto.tink.KeysetReader withInputStream(java.io.InputStream input) throws java.io.IOException {
        return new com.google.crypto.tink.JsonKeysetReader(input);
    }

    @java.lang.Deprecated
    public static com.google.crypto.tink.JsonKeysetReader withJsonObject(java.lang.Object input) {
        return withString(input.toString());
    }

    public static com.google.crypto.tink.JsonKeysetReader withString(java.lang.String input) {
        return new com.google.crypto.tink.JsonKeysetReader(new java.io.ByteArrayInputStream(input.getBytes(UTF_8)));
    }

    public static com.google.crypto.tink.JsonKeysetReader withBytes(final byte[] bytes) {
        return new com.google.crypto.tink.JsonKeysetReader(new java.io.ByteArrayInputStream(bytes));
    }

    public static com.google.crypto.tink.JsonKeysetReader withFile(java.io.File file) throws java.io.IOException {
        return new com.google.crypto.tink.JsonKeysetReader(new java.io.FileInputStream(file));
    }

    public static com.google.crypto.tink.JsonKeysetReader withPath(java.lang.String path) throws java.io.IOException {
        return withFile(new java.io.File(path));
    }

    public static com.google.crypto.tink.JsonKeysetReader withPath(java.nio.file.Path path) throws java.io.IOException {
        return withFile(path.toFile());
    }

    public com.google.crypto.tink.JsonKeysetReader withUrlSafeBase64() {
        this.urlSafeBase64 = true;
        return this;
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.Keyset read() throws java.io.IOException {
        try {
            try {
                com.google.gson.JsonObject jsonObject = this.json;
                if (jsonObject != null) {
                    return keysetFromJson(jsonObject);
                }
                com.google.gson.stream.JsonReader jsonReader = new com.google.gson.stream.JsonReader(new java.io.StringReader(new java.lang.String(com.google.crypto.tink.Util.readAll(this.inputStream), UTF_8)));
                jsonReader.setLenient(false);
                com.google.crypto.tink.proto.Keyset keysetKeysetFromJson = keysetFromJson(com.google.gson.internal.Streams.parse(jsonReader).getAsJsonObject());
                java.io.InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                return keysetKeysetFromJson;
            } catch (com.google.gson.JsonParseException | java.lang.IllegalStateException e) {
                throw new java.io.IOException(e);
            }
        } finally {
            java.io.InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.EncryptedKeyset readEncrypted() throws java.io.IOException {
        try {
            try {
                com.google.gson.JsonObject jsonObject = this.json;
                if (jsonObject != null) {
                    return encryptedKeysetFromJson(jsonObject);
                }
                com.google.crypto.tink.proto.EncryptedKeyset encryptedKeysetEncryptedKeysetFromJson = encryptedKeysetFromJson(com.google.gson.JsonParser.parseString(new java.lang.String(com.google.crypto.tink.Util.readAll(this.inputStream), UTF_8)).getAsJsonObject());
                java.io.InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                return encryptedKeysetEncryptedKeysetFromJson;
            } catch (com.google.gson.JsonParseException | java.lang.IllegalStateException e) {
                throw new java.io.IOException(e);
            }
        } finally {
            java.io.InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
        }
    }

    private com.google.crypto.tink.proto.Keyset keysetFromJson(com.google.gson.JsonObject json) {
        validateKeyset(json);
        com.google.crypto.tink.proto.Keyset.Builder builder = com.google.crypto.tink.proto.Keyset.newBuilder();
        if (json.has("primaryKeyId")) {
            builder.setPrimaryKeyId(json.get("primaryKeyId").getAsInt());
        }
        com.google.gson.JsonArray keys = json.getAsJsonArray("key");
        for (int i = 0; i < keys.size(); i++) {
            builder.addKey(keyFromJson(keys.get(i).getAsJsonObject()));
        }
        return builder.build();
    }

    private com.google.crypto.tink.proto.EncryptedKeyset encryptedKeysetFromJson(com.google.gson.JsonObject json) {
        byte[] encryptedKeyset;
        validateEncryptedKeyset(json);
        if (this.urlSafeBase64) {
            encryptedKeyset = com.google.crypto.tink.subtle.Base64.urlSafeDecode(json.get("encryptedKeyset").getAsString());
        } else {
            encryptedKeyset = com.google.crypto.tink.subtle.Base64.decode(json.get("encryptedKeyset").getAsString());
        }
        return com.google.crypto.tink.proto.EncryptedKeyset.newBuilder().setEncryptedKeyset(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(encryptedKeyset)).setKeysetInfo(keysetInfoFromJson(json.getAsJsonObject("keysetInfo"))).build();
    }

    private com.google.crypto.tink.proto.Keyset.Key keyFromJson(com.google.gson.JsonObject json) {
        validateKey(json);
        return com.google.crypto.tink.proto.Keyset.Key.newBuilder().setStatus(getStatus(json.get("status").getAsString())).setKeyId(json.get("keyId").getAsInt()).setOutputPrefixType(getOutputPrefixType(json.get("outputPrefixType").getAsString())).setKeyData(keyDataFromJson(json.getAsJsonObject("keyData"))).build();
    }

    private static com.google.crypto.tink.proto.KeysetInfo keysetInfoFromJson(com.google.gson.JsonObject json) {
        com.google.crypto.tink.proto.KeysetInfo.Builder builder = com.google.crypto.tink.proto.KeysetInfo.newBuilder();
        if (json.has("primaryKeyId")) {
            builder.setPrimaryKeyId(json.get("primaryKeyId").getAsInt());
        }
        if (json.has("keyInfo")) {
            com.google.gson.JsonArray keyInfos = json.getAsJsonArray("keyInfo");
            for (int i = 0; i < keyInfos.size(); i++) {
                builder.addKeyInfo(keyInfoFromJson(keyInfos.get(i).getAsJsonObject()));
            }
        }
        return builder.build();
    }

    private static com.google.crypto.tink.proto.KeysetInfo.KeyInfo keyInfoFromJson(com.google.gson.JsonObject json) {
        return com.google.crypto.tink.proto.KeysetInfo.KeyInfo.newBuilder().setStatus(getStatus(json.get("status").getAsString())).setKeyId(json.get("keyId").getAsInt()).setOutputPrefixType(getOutputPrefixType(json.get("outputPrefixType").getAsString())).setTypeUrl(json.get("typeUrl").getAsString()).build();
    }

    private com.google.crypto.tink.proto.KeyData keyDataFromJson(com.google.gson.JsonObject json) {
        byte[] value;
        validateKeyData(json);
        if (this.urlSafeBase64) {
            value = com.google.crypto.tink.subtle.Base64.urlSafeDecode(json.get("value").getAsString());
        } else {
            value = com.google.crypto.tink.subtle.Base64.decode(json.get("value").getAsString());
        }
        return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(json.get("typeUrl").getAsString()).setValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(value)).setKeyMaterialType(getKeyMaterialType(json.get("keyMaterialType").getAsString())).build();
    }

    private static com.google.crypto.tink.proto.KeyStatusType getStatus(java.lang.String status) {
        if (status.equals("ENABLED")) {
            return com.google.crypto.tink.proto.KeyStatusType.ENABLED;
        }
        if (status.equals("DISABLED")) {
            return com.google.crypto.tink.proto.KeyStatusType.DISABLED;
        }
        throw new com.google.gson.JsonParseException("unknown status: " + status);
    }

    private static com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType(java.lang.String type) {
        if (type.equals("TINK")) {
            return com.google.crypto.tink.proto.OutputPrefixType.TINK;
        }
        if (type.equals("RAW")) {
            return com.google.crypto.tink.proto.OutputPrefixType.RAW;
        }
        if (type.equals("LEGACY")) {
            return com.google.crypto.tink.proto.OutputPrefixType.LEGACY;
        }
        if (type.equals("CRUNCHY")) {
            return com.google.crypto.tink.proto.OutputPrefixType.CRUNCHY;
        }
        throw new com.google.gson.JsonParseException("unknown output prefix type: " + type);
    }

    private static com.google.crypto.tink.proto.KeyData.KeyMaterialType getKeyMaterialType(java.lang.String type) {
        if (type.equals("SYMMETRIC")) {
            return com.google.crypto.tink.proto.KeyData.KeyMaterialType.SYMMETRIC;
        }
        if (type.equals("ASYMMETRIC_PRIVATE")) {
            return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
        }
        if (type.equals("ASYMMETRIC_PUBLIC")) {
            return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
        }
        if (type.equals("REMOTE")) {
            return com.google.crypto.tink.proto.KeyData.KeyMaterialType.REMOTE;
        }
        throw new com.google.gson.JsonParseException("unknown key material type: " + type);
    }

    private static void validateKeyset(com.google.gson.JsonObject json) {
        if (!json.has("key") || json.getAsJsonArray("key").size() == 0) {
            throw new com.google.gson.JsonParseException("invalid keyset");
        }
    }

    private static void validateEncryptedKeyset(com.google.gson.JsonObject json) {
        if (!json.has("encryptedKeyset")) {
            throw new com.google.gson.JsonParseException("invalid encrypted keyset");
        }
    }

    private static void validateKey(com.google.gson.JsonObject json) {
        if (!json.has("keyData") || !json.has("status") || !json.has("keyId") || !json.has("outputPrefixType")) {
            throw new com.google.gson.JsonParseException("invalid key");
        }
    }

    private static void validateKeyData(com.google.gson.JsonObject json) {
        if (!json.has("typeUrl") || !json.has("value") || !json.has("keyMaterialType")) {
            throw new com.google.gson.JsonParseException("invalid keyData");
        }
    }
}
