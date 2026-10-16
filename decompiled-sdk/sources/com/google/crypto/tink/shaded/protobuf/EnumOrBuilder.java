package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface EnumOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
    com.google.crypto.tink.shaded.protobuf.EnumValue getEnumvalue(int index);

    int getEnumvalueCount();

    java.util.List<com.google.crypto.tink.shaded.protobuf.EnumValue> getEnumvalueList();

    com.google.crypto.tink.shaded.protobuf.EnumValueOrBuilder getEnumvalueOrBuilder(int index);

    java.util.List<? extends com.google.crypto.tink.shaded.protobuf.EnumValueOrBuilder> getEnumvalueOrBuilderList();

    java.lang.String getName();

    com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes();

    com.google.crypto.tink.shaded.protobuf.Option getOptions(int index);

    int getOptionsCount();

    java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList();

    com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index);

    java.util.List<? extends com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsOrBuilderList();

    com.google.crypto.tink.shaded.protobuf.SourceContext getSourceContext();

    com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder getSourceContextOrBuilder();

    com.google.crypto.tink.shaded.protobuf.Syntax getSyntax();

    int getSyntaxValue();

    boolean hasSourceContext();
}
