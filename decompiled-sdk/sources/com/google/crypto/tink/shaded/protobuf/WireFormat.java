package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class WireFormat {
    static final int FIXED32_SIZE = 4;
    static final int FIXED64_SIZE = 8;
    static final int MAX_VARINT32_SIZE = 5;
    static final int MAX_VARINT64_SIZE = 10;
    static final int MAX_VARINT_SIZE = 10;
    static final int MESSAGE_SET_ITEM = 1;
    static final int MESSAGE_SET_MESSAGE = 3;
    static final int MESSAGE_SET_TYPE_ID = 2;
    static final int TAG_TYPE_BITS = 3;
    static final int TAG_TYPE_MASK = 7;
    public static final int WIRETYPE_END_GROUP = 4;
    public static final int WIRETYPE_FIXED32 = 5;
    public static final int WIRETYPE_FIXED64 = 1;
    public static final int WIRETYPE_LENGTH_DELIMITED = 2;
    public static final int WIRETYPE_START_GROUP = 3;
    public static final int WIRETYPE_VARINT = 0;
    static final int MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
    static final int MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
    static final int MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);
    static final int MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);

    private WireFormat() {
    }

    public static int getTagWireType(final int tag) {
        return tag & 7;
    }

    public static int getTagFieldNumber(final int tag) {
        return tag >>> 3;
    }

    static int makeTag(final int fieldNumber, final int wireType) {
        return (fieldNumber << 3) | wireType;
    }

    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(java.lang.Float.valueOf(0.0f)),
        DOUBLE(java.lang.Double.valueOf(0.0d)),
        BOOLEAN(false),
        STRING(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE),
        BYTE_STRING(com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY),
        ENUM(null),
        MESSAGE(null);

        private final java.lang.Object defaultDefault;

        JavaType(final java.lang.Object defaultDefault) {
            this.defaultDefault = defaultDefault;
        }

        java.lang.Object getDefaultDefault() {
            return this.defaultDefault;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'STRING' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static class FieldType {
        private static final /* synthetic */ com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType[] $VALUES;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType BOOL;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType BYTES;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType DOUBLE;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType ENUM;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType FIXED32;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType FIXED64;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType FLOAT;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType GROUP;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType INT32;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType INT64;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType MESSAGE;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType SFIXED32;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType SFIXED64;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType SINT32;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType SINT64;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType STRING;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType UINT32;
        public static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType UINT64;
        private final com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType javaType;
        private final int wireType;

        /* synthetic */ FieldType(java.lang.String x0, int x1, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType x2, int x3, com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1 x4) {
            this(x0, x1, x2, x3);
        }

        public static com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueOf(java.lang.String name) {
            return (com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType) java.lang.Enum.valueOf(com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.class, name);
        }

        public static com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType[] values() {
            return (com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType[]) $VALUES.clone();
        }

        static {
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("DOUBLE", 0, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.DOUBLE, 1);
            DOUBLE = fieldType;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType2 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("FLOAT", 1, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.FLOAT, 5);
            FLOAT = fieldType2;
            int i = 2;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType3 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("INT64", 2, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.LONG, 0);
            INT64 = fieldType3;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType4 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("UINT64", 3, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.LONG, 0);
            UINT64 = fieldType4;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType5 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("INT32", 4, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.INT, 0);
            INT32 = fieldType5;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType6 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("FIXED64", 5, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.LONG, 1);
            FIXED64 = fieldType6;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType7 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("FIXED32", 6, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.INT, 5);
            FIXED32 = fieldType7;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType8 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("BOOL", 7, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.BOOLEAN, 0);
            BOOL = fieldType8;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType9 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("STRING", 8, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.STRING, i) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.1
                {
                    com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1 anonymousClass1 = null;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            STRING = fieldType9;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType10 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("GROUP", 9, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE, 3) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.2
                {
                    com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1 anonymousClass1 = null;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            GROUP = fieldType10;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType11 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("MESSAGE", 10, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE, i) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.3
                {
                    com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1 anonymousClass1 = null;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            MESSAGE = fieldType11;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType12 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("BYTES", 11, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.BYTE_STRING, i) { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.4
                {
                    com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1 anonymousClass1 = null;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType
                public boolean isPackable() {
                    return false;
                }
            };
            BYTES = fieldType12;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType13 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("UINT32", 12, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.INT, 0);
            UINT32 = fieldType13;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType14 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("ENUM", 13, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM, 0);
            ENUM = fieldType14;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType15 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("SFIXED32", 14, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.INT, 5);
            SFIXED32 = fieldType15;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType16 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("SFIXED64", 15, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.LONG, 1);
            SFIXED64 = fieldType16;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType17 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("SINT32", 16, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.INT, 0);
            SINT32 = fieldType17;
            com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType18 = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType("SINT64", 17, com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.LONG, 0);
            SINT64 = fieldType18;
            $VALUES = new com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18};
        }

        private FieldType(java.lang.String $enum$name, int $enum$ordinal, final com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType javaType, final int wireType) {
            this.javaType = javaType;
            this.wireType = wireType;
        }

        public com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType getJavaType() {
            return this.javaType;
        }

        public int getWireType() {
            return this.wireType;
        }

        public boolean isPackable() {
            return true;
        }
    }

    enum Utf8Validation {
        LOOSE { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.1
            @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation
            java.lang.Object readString(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
                return input.readString();
            }
        },
        STRICT { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.2
            @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation
            java.lang.Object readString(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
                return input.readStringRequireUtf8();
            }
        },
        LAZY { // from class: com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.3
            @Override // com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation
            java.lang.Object readString(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
                return input.readBytes();
            }
        };

        abstract java.lang.Object readString(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException;

        /* synthetic */ Utf8Validation(com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1 x2) {
            this();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
        }
    }

    static java.lang.Object readPrimitiveField(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation utf8Validation) throws java.io.IOException {
        switch (com.google.crypto.tink.shaded.protobuf.WireFormat.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[type.ordinal()]) {
            case 1:
                return java.lang.Double.valueOf(input.readDouble());
            case 2:
                return java.lang.Float.valueOf(input.readFloat());
            case 3:
                return java.lang.Long.valueOf(input.readInt64());
            case 4:
                return java.lang.Long.valueOf(input.readUInt64());
            case 5:
                return java.lang.Integer.valueOf(input.readInt32());
            case 6:
                return java.lang.Long.valueOf(input.readFixed64());
            case 7:
                return java.lang.Integer.valueOf(input.readFixed32());
            case 8:
                return java.lang.Boolean.valueOf(input.readBool());
            case 9:
                return input.readBytes();
            case 10:
                return java.lang.Integer.valueOf(input.readUInt32());
            case 11:
                return java.lang.Integer.valueOf(input.readSFixed32());
            case 12:
                return java.lang.Long.valueOf(input.readSFixed64());
            case 13:
                return java.lang.Integer.valueOf(input.readSInt32());
            case 14:
                return java.lang.Long.valueOf(input.readSInt64());
            case 15:
                return utf8Validation.readString(input);
            case 16:
                throw new java.lang.IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new java.lang.IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new java.lang.IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new java.lang.RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
