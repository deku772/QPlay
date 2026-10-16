package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public com.google.gson.JsonElement serialize(java.lang.Long value) {
            return new com.google.gson.JsonPrimitive(value);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public com.google.gson.JsonElement serialize(java.lang.Long value) {
            return new com.google.gson.JsonPrimitive(java.lang.String.valueOf(value));
        }
    };

    public abstract com.google.gson.JsonElement serialize(java.lang.Long l);
}
