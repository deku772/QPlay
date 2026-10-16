package com.google.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ExtensionLite<ContainingType extends com.google.protobuf.MessageLite, Type> {
    public abstract Type getDefaultValue();

    public abstract com.google.protobuf.WireFormat.FieldType getLiteType();

    public abstract com.google.protobuf.MessageLite getMessageDefaultInstance();

    public abstract int getNumber();

    public abstract boolean isRepeated();

    boolean isLite() {
        return true;
    }
}
