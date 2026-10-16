package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ValueOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
    boolean getBoolValue();

    com.google.crypto.tink.shaded.protobuf.Value.KindCase getKindCase();

    com.google.crypto.tink.shaded.protobuf.ListValue getListValue();

    com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder getListValueOrBuilder();

    com.google.crypto.tink.shaded.protobuf.NullValue getNullValue();

    int getNullValueValue();

    double getNumberValue();

    java.lang.String getStringValue();

    com.google.crypto.tink.shaded.protobuf.ByteString getStringValueBytes();

    com.google.crypto.tink.shaded.protobuf.Struct getStructValue();

    com.google.crypto.tink.shaded.protobuf.StructOrBuilder getStructValueOrBuilder();

    boolean hasListValue();

    boolean hasStructValue();
}
