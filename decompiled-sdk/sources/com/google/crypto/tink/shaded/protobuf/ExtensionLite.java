package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ExtensionLite<ContainingType extends com.google.crypto.tink.shaded.protobuf.MessageLite, Type> {
    public abstract Type getDefaultValue();

    public abstract com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType getLiteType();

    public abstract com.google.crypto.tink.shaded.protobuf.MessageLite getMessageDefaultInstance();

    public abstract int getNumber();

    public abstract boolean isRepeated();

    boolean isLite() {
        return true;
    }
}
