package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface TypeOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
    com.google.crypto.tink.shaded.protobuf.Field getFields(int index);

    int getFieldsCount();

    java.util.List<com.google.crypto.tink.shaded.protobuf.Field> getFieldsList();

    com.google.crypto.tink.shaded.protobuf.FieldOrBuilder getFieldsOrBuilder(int index);

    java.util.List<? extends com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> getFieldsOrBuilderList();

    java.lang.String getName();

    com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes();

    java.lang.String getOneofs(int index);

    com.google.crypto.tink.shaded.protobuf.ByteString getOneofsBytes(int index);

    int getOneofsCount();

    java.util.List<java.lang.String> getOneofsList();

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
