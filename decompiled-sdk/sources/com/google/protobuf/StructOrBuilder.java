package com.google.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface StructOrBuilder extends com.google.protobuf.MessageLiteOrBuilder {
    boolean containsFields(java.lang.String str);

    @java.lang.Deprecated
    java.util.Map<java.lang.String, com.google.protobuf.Value> getFields();

    int getFieldsCount();

    java.util.Map<java.lang.String, com.google.protobuf.Value> getFieldsMap();

    com.google.protobuf.Value getFieldsOrDefault(java.lang.String str, com.google.protobuf.Value value);

    com.google.protobuf.Value getFieldsOrThrow(java.lang.String str);
}
