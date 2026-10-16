package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface FieldOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
    com.google.crypto.tink.shaded.protobuf.Field.Cardinality getCardinality();

    int getCardinalityValue();

    java.lang.String getDefaultValue();

    com.google.crypto.tink.shaded.protobuf.ByteString getDefaultValueBytes();

    java.lang.String getJsonName();

    com.google.crypto.tink.shaded.protobuf.ByteString getJsonNameBytes();

    com.google.crypto.tink.shaded.protobuf.Field.Kind getKind();

    int getKindValue();

    java.lang.String getName();

    com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes();

    int getNumber();

    int getOneofIndex();

    com.google.crypto.tink.shaded.protobuf.Option getOptions(int index);

    int getOptionsCount();

    java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList();

    com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index);

    java.util.List<? extends com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsOrBuilderList();

    boolean getPacked();

    java.lang.String getTypeUrl();

    com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes();
}
