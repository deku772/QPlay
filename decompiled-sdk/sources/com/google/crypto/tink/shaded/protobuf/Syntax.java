package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum Syntax implements com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private final int value;
    private static final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.Syntax> internalValueMap = new com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.Syntax>() { // from class: com.google.crypto.tink.shaded.protobuf.Syntax.1
        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap
        public com.google.crypto.tink.shaded.protobuf.Syntax findValueByNumber(int number) {
            return com.google.crypto.tink.shaded.protobuf.Syntax.forNumber(number);
        }
    };
    private static final com.google.crypto.tink.shaded.protobuf.Syntax[] VALUES = values();

    @Override // com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum, com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        return this.value;
    }

    @java.lang.Deprecated
    public static com.google.crypto.tink.shaded.protobuf.Syntax valueOf(int value) {
        return forNumber(value);
    }

    public static com.google.crypto.tink.shaded.protobuf.Syntax forNumber(int value) {
        if (value == 0) {
            return SYNTAX_PROTO2;
        }
        if (value == 1) {
            return SYNTAX_PROTO3;
        }
        return null;
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.Syntax> internalGetValueMap() {
        return internalValueMap;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum
    public final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor() {
        if (this == UNRECOGNIZED) {
            throw new java.lang.IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
        return getDescriptor().getValues().get(ordinal());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum
    public final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor getDescriptorForType() {
        return getDescriptor();
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.TypeProto.getDescriptor().getEnumTypes().get(0);
    }

    public static com.google.crypto.tink.shaded.protobuf.Syntax valueOf(com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor desc) {
        if (desc.getType() != getDescriptor()) {
            throw new java.lang.IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
        if (desc.getIndex() == -1) {
            return UNRECOGNIZED;
        }
        return VALUES[desc.getIndex()];
    }

    Syntax(int value) {
        this.value = value;
    }
}
