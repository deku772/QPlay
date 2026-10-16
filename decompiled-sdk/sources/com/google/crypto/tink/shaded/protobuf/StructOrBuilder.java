package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface StructOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
    boolean containsFields(java.lang.String key);

    @java.lang.Deprecated
    java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.Value> getFields();

    int getFieldsCount();

    java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.Value> getFieldsMap();

    com.google.crypto.tink.shaded.protobuf.Value getFieldsOrDefault(java.lang.String key, com.google.crypto.tink.shaded.protobuf.Value defaultValue);

    com.google.crypto.tink.shaded.protobuf.Value getFieldsOrThrow(java.lang.String key);
}
