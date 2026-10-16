package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ApiOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
    com.google.crypto.tink.shaded.protobuf.Method getMethods(int index);

    int getMethodsCount();

    java.util.List<com.google.crypto.tink.shaded.protobuf.Method> getMethodsList();

    com.google.crypto.tink.shaded.protobuf.MethodOrBuilder getMethodsOrBuilder(int index);

    java.util.List<? extends com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> getMethodsOrBuilderList();

    com.google.crypto.tink.shaded.protobuf.Mixin getMixins(int index);

    int getMixinsCount();

    java.util.List<com.google.crypto.tink.shaded.protobuf.Mixin> getMixinsList();

    com.google.crypto.tink.shaded.protobuf.MixinOrBuilder getMixinsOrBuilder(int index);

    java.util.List<? extends com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> getMixinsOrBuilderList();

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

    java.lang.String getVersion();

    com.google.crypto.tink.shaded.protobuf.ByteString getVersionBytes();

    boolean hasSourceContext();
}
