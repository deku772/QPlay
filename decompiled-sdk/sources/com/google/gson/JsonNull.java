package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonNull extends com.google.gson.JsonElement {
    public static final com.google.gson.JsonNull INSTANCE = new com.google.gson.JsonNull();

    @java.lang.Deprecated
    public JsonNull() {
    }

    @Override // com.google.gson.JsonElement
    public com.google.gson.JsonNull deepCopy() {
        return INSTANCE;
    }

    public int hashCode() {
        return com.google.gson.JsonNull.class.hashCode();
    }

    public boolean equals(java.lang.Object other) {
        return this == other || (other instanceof com.google.gson.JsonNull);
    }
}
