package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class SchemaUtil {
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;
    private static final java.lang.Class<?> GENERATED_MESSAGE_CLASS = getGeneratedMessageClass();
    private static final com.google.protobuf.UnknownFieldSchema<?, ?> PROTO2_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(false);
    private static final com.google.protobuf.UnknownFieldSchema<?, ?> PROTO3_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(true);
    private static final com.google.protobuf.UnknownFieldSchema<?, ?> UNKNOWN_FIELD_SET_LITE_SCHEMA = new com.google.protobuf.UnknownFieldSetLiteSchema();

    private SchemaUtil() {
    }

    public static void requireGeneratedMessage(java.lang.Class<?> messageType) {
        java.lang.Class<?> cls;
        if (!com.google.protobuf.GeneratedMessageLite.class.isAssignableFrom(messageType) && (cls = GENERATED_MESSAGE_CLASS) != null && !cls.isAssignableFrom(messageType)) {
            throw new java.lang.IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
    }

    public static void writeDouble(int fieldNumber, double value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (java.lang.Double.doubleToRawLongBits(value) != 0) {
            writer.writeDouble(fieldNumber, value);
        }
    }

    public static void writeFloat(int fieldNumber, float value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (java.lang.Float.floatToRawIntBits(value) != 0) {
            writer.writeFloat(fieldNumber, value);
        }
    }

    public static void writeInt64(int fieldNumber, long value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeInt64(fieldNumber, value);
        }
    }

    public static void writeUInt64(int fieldNumber, long value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeUInt64(fieldNumber, value);
        }
    }

    public static void writeSInt64(int fieldNumber, long value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeSInt64(fieldNumber, value);
        }
    }

    public static void writeFixed64(int fieldNumber, long value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeFixed64(fieldNumber, value);
        }
    }

    public static void writeSFixed64(int fieldNumber, long value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeSFixed64(fieldNumber, value);
        }
    }

    public static void writeInt32(int fieldNumber, int value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeInt32(fieldNumber, value);
        }
    }

    public static void writeUInt32(int fieldNumber, int value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeUInt32(fieldNumber, value);
        }
    }

    public static void writeSInt32(int fieldNumber, int value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeSInt32(fieldNumber, value);
        }
    }

    public static void writeFixed32(int fieldNumber, int value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeFixed32(fieldNumber, value);
        }
    }

    public static void writeSFixed32(int fieldNumber, int value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeSFixed32(fieldNumber, value);
        }
    }

    public static void writeEnum(int fieldNumber, int value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != 0) {
            writer.writeEnum(fieldNumber, value);
        }
    }

    public static void writeBool(int fieldNumber, boolean value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value) {
            writer.writeBool(fieldNumber, true);
        }
    }

    public static void writeString(int fieldNumber, java.lang.Object value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value instanceof java.lang.String) {
            writeStringInternal(fieldNumber, (java.lang.String) value, writer);
        } else {
            writeBytes(fieldNumber, (com.google.protobuf.ByteString) value, writer);
        }
    }

    private static void writeStringInternal(int fieldNumber, java.lang.String value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeString(fieldNumber, value);
        }
    }

    public static void writeBytes(int fieldNumber, com.google.protobuf.ByteString value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeBytes(fieldNumber, value);
        }
    }

    public static void writeMessage(int fieldNumber, java.lang.Object value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null) {
            writer.writeMessage(fieldNumber, value);
        }
    }

    public static void writeDoubleList(int fieldNumber, java.util.List<java.lang.Double> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeDoubleList(fieldNumber, value, packed);
        }
    }

    public static void writeFloatList(int fieldNumber, java.util.List<java.lang.Float> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeFloatList(fieldNumber, value, packed);
        }
    }

    public static void writeInt64List(int fieldNumber, java.util.List<java.lang.Long> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeInt64List(fieldNumber, value, packed);
        }
    }

    public static void writeUInt64List(int fieldNumber, java.util.List<java.lang.Long> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeUInt64List(fieldNumber, value, packed);
        }
    }

    public static void writeSInt64List(int fieldNumber, java.util.List<java.lang.Long> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeSInt64List(fieldNumber, value, packed);
        }
    }

    public static void writeFixed64List(int fieldNumber, java.util.List<java.lang.Long> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeFixed64List(fieldNumber, value, packed);
        }
    }

    public static void writeSFixed64List(int fieldNumber, java.util.List<java.lang.Long> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeSFixed64List(fieldNumber, value, packed);
        }
    }

    public static void writeInt32List(int fieldNumber, java.util.List<java.lang.Integer> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeInt32List(fieldNumber, value, packed);
        }
    }

    public static void writeUInt32List(int fieldNumber, java.util.List<java.lang.Integer> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeUInt32List(fieldNumber, value, packed);
        }
    }

    public static void writeSInt32List(int fieldNumber, java.util.List<java.lang.Integer> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeSInt32List(fieldNumber, value, packed);
        }
    }

    public static void writeFixed32List(int fieldNumber, java.util.List<java.lang.Integer> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeFixed32List(fieldNumber, value, packed);
        }
    }

    public static void writeSFixed32List(int fieldNumber, java.util.List<java.lang.Integer> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeSFixed32List(fieldNumber, value, packed);
        }
    }

    public static void writeEnumList(int fieldNumber, java.util.List<java.lang.Integer> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeEnumList(fieldNumber, value, packed);
        }
    }

    public static void writeBoolList(int fieldNumber, java.util.List<java.lang.Boolean> value, com.google.protobuf.Writer writer, boolean packed) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeBoolList(fieldNumber, value, packed);
        }
    }

    public static void writeStringList(int fieldNumber, java.util.List<java.lang.String> value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeStringList(fieldNumber, value);
        }
    }

    public static void writeBytesList(int fieldNumber, java.util.List<com.google.protobuf.ByteString> value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeBytesList(fieldNumber, value);
        }
    }

    public static void writeMessageList(int fieldNumber, java.util.List<?> value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeMessageList(fieldNumber, value);
        }
    }

    public static void writeMessageList(int fieldNumber, java.util.List<?> value, com.google.protobuf.Writer writer, com.google.protobuf.Schema schema) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeMessageList(fieldNumber, value, schema);
        }
    }

    public static void writeLazyFieldList(int fieldNumber, java.util.List<?> value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            for (java.lang.Object item : value) {
                ((com.google.protobuf.LazyFieldLite) item).writeTo(writer, fieldNumber);
            }
        }
    }

    public static void writeGroupList(int fieldNumber, java.util.List<?> value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeGroupList(fieldNumber, value);
        }
    }

    public static void writeGroupList(int fieldNumber, java.util.List<?> value, com.google.protobuf.Writer writer, com.google.protobuf.Schema schema) throws java.io.IOException {
        if (value != null && !value.isEmpty()) {
            writer.writeGroupList(fieldNumber, value, schema);
        }
    }

    static int computeSizeInt64ListNoTag(java.util.List<java.lang.Long> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.LongArrayList) {
            com.google.protobuf.LongArrayList primitiveList = (com.google.protobuf.LongArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeInt64SizeNoTag(primitiveList.getLong(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeInt64SizeNoTag(list.get(i2).longValue());
            }
        }
        return size;
    }

    static int computeSizeInt64List(int fieldNumber, java.util.List<java.lang.Long> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeInt64ListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (list.size() * com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber)) + size;
    }

    static int computeSizeUInt64ListNoTag(java.util.List<java.lang.Long> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.LongArrayList) {
            com.google.protobuf.LongArrayList primitiveList = (com.google.protobuf.LongArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeUInt64SizeNoTag(primitiveList.getLong(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeUInt64SizeNoTag(list.get(i2).longValue());
            }
        }
        return size;
    }

    static int computeSizeUInt64List(int fieldNumber, java.util.List<java.lang.Long> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeUInt64ListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length) + size;
    }

    static int computeSizeSInt64ListNoTag(java.util.List<java.lang.Long> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.LongArrayList) {
            com.google.protobuf.LongArrayList primitiveList = (com.google.protobuf.LongArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeSInt64SizeNoTag(primitiveList.getLong(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeSInt64SizeNoTag(list.get(i2).longValue());
            }
        }
        return size;
    }

    static int computeSizeSInt64List(int fieldNumber, java.util.List<java.lang.Long> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeSInt64ListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length) + size;
    }

    static int computeSizeEnumListNoTag(java.util.List<java.lang.Integer> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.IntArrayList) {
            com.google.protobuf.IntArrayList primitiveList = (com.google.protobuf.IntArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeEnumSizeNoTag(primitiveList.getInt(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeEnumSizeNoTag(list.get(i2).intValue());
            }
        }
        return size;
    }

    static int computeSizeEnumList(int fieldNumber, java.util.List<java.lang.Integer> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeEnumListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length) + size;
    }

    static int computeSizeInt32ListNoTag(java.util.List<java.lang.Integer> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.IntArrayList) {
            com.google.protobuf.IntArrayList primitiveList = (com.google.protobuf.IntArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeInt32SizeNoTag(primitiveList.getInt(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeInt32SizeNoTag(list.get(i2).intValue());
            }
        }
        return size;
    }

    static int computeSizeInt32List(int fieldNumber, java.util.List<java.lang.Integer> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeInt32ListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length) + size;
    }

    static int computeSizeUInt32ListNoTag(java.util.List<java.lang.Integer> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.IntArrayList) {
            com.google.protobuf.IntArrayList primitiveList = (com.google.protobuf.IntArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(primitiveList.getInt(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(list.get(i2).intValue());
            }
        }
        return size;
    }

    static int computeSizeUInt32List(int fieldNumber, java.util.List<java.lang.Integer> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeUInt32ListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length) + size;
    }

    static int computeSizeSInt32ListNoTag(java.util.List<java.lang.Integer> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        if (list instanceof com.google.protobuf.IntArrayList) {
            com.google.protobuf.IntArrayList primitiveList = (com.google.protobuf.IntArrayList) list;
            for (int i = 0; i < length; i++) {
                size += com.google.protobuf.CodedOutputStream.computeSInt32SizeNoTag(primitiveList.getInt(i));
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                size += com.google.protobuf.CodedOutputStream.computeSInt32SizeNoTag(list.get(i2).intValue());
            }
        }
        return size;
    }

    static int computeSizeSInt32List(int fieldNumber, java.util.List<java.lang.Integer> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = computeSizeSInt32ListNoTag(list);
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(size);
        }
        return (com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length) + size;
    }

    static int computeSizeFixed32ListNoTag(java.util.List<?> list) {
        return list.size() * 4;
    }

    static int computeSizeFixed32List(int fieldNumber, java.util.List<?> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        if (packed) {
            int dataSize = length * 4;
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(dataSize);
        }
        int dataSize2 = com.google.protobuf.CodedOutputStream.computeFixed32Size(fieldNumber, 0);
        return dataSize2 * length;
    }

    static int computeSizeFixed64ListNoTag(java.util.List<?> list) {
        return list.size() * 8;
    }

    static int computeSizeFixed64List(int fieldNumber, java.util.List<?> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        if (packed) {
            int dataSize = length * 8;
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(dataSize);
        }
        return com.google.protobuf.CodedOutputStream.computeFixed64Size(fieldNumber, 0L) * length;
    }

    static int computeSizeBoolListNoTag(java.util.List<?> list) {
        return list.size();
    }

    static int computeSizeBoolList(int fieldNumber, java.util.List<?> list, boolean packed) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        if (packed) {
            return com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(length);
        }
        return com.google.protobuf.CodedOutputStream.computeBoolSize(fieldNumber, true) * length;
    }

    static int computeSizeStringList(int fieldNumber, java.util.List<?> list) {
        int iComputeStringSizeNoTag;
        int iComputeStringSizeNoTag2;
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length;
        if (list instanceof com.google.protobuf.LazyStringList) {
            com.google.protobuf.LazyStringList lazyList = (com.google.protobuf.LazyStringList) list;
            for (int i = 0; i < length; i++) {
                java.lang.Object value = lazyList.getRaw(i);
                if (value instanceof com.google.protobuf.ByteString) {
                    iComputeStringSizeNoTag2 = com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.protobuf.ByteString) value);
                } else {
                    iComputeStringSizeNoTag2 = com.google.protobuf.CodedOutputStream.computeStringSizeNoTag((java.lang.String) value);
                }
                size += iComputeStringSizeNoTag2;
            }
        } else {
            for (int i2 = 0; i2 < length; i2++) {
                java.lang.Object value2 = list.get(i2);
                if (value2 instanceof com.google.protobuf.ByteString) {
                    iComputeStringSizeNoTag = com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.protobuf.ByteString) value2);
                } else {
                    iComputeStringSizeNoTag = com.google.protobuf.CodedOutputStream.computeStringSizeNoTag((java.lang.String) value2);
                }
                size += iComputeStringSizeNoTag;
            }
        }
        return size;
    }

    static int computeSizeMessage(int fieldNumber, java.lang.Object value, com.google.protobuf.Schema schema) {
        if (value instanceof com.google.protobuf.LazyFieldLite) {
            return com.google.protobuf.CodedOutputStream.computeLazyFieldSize(fieldNumber, (com.google.protobuf.LazyFieldLite) value);
        }
        return com.google.protobuf.CodedOutputStream.computeMessageSize(fieldNumber, (com.google.protobuf.MessageLite) value, schema);
    }

    static int computeSizeMessageList(int fieldNumber, java.util.List<?> list) {
        int iComputeMessageSizeNoTag;
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length;
        for (int i = 0; i < length; i++) {
            java.lang.Object value = list.get(i);
            if (value instanceof com.google.protobuf.LazyFieldLite) {
                iComputeMessageSizeNoTag = com.google.protobuf.CodedOutputStream.computeLazyFieldSizeNoTag((com.google.protobuf.LazyFieldLite) value);
            } else {
                iComputeMessageSizeNoTag = com.google.protobuf.CodedOutputStream.computeMessageSizeNoTag((com.google.protobuf.MessageLite) value);
            }
            size += iComputeMessageSizeNoTag;
        }
        return size;
    }

    static int computeSizeMessageList(int fieldNumber, java.util.List<?> list, com.google.protobuf.Schema schema) {
        int iComputeMessageSizeNoTag;
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length;
        for (int i = 0; i < length; i++) {
            java.lang.Object value = list.get(i);
            if (value instanceof com.google.protobuf.LazyFieldLite) {
                iComputeMessageSizeNoTag = com.google.protobuf.CodedOutputStream.computeLazyFieldSizeNoTag((com.google.protobuf.LazyFieldLite) value);
            } else {
                iComputeMessageSizeNoTag = com.google.protobuf.CodedOutputStream.computeMessageSizeNoTag((com.google.protobuf.MessageLite) value, schema);
            }
            size += iComputeMessageSizeNoTag;
        }
        return size;
    }

    static int computeSizeByteStringList(int fieldNumber, java.util.List<com.google.protobuf.ByteString> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = com.google.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * length;
        for (int i = 0; i < list.size(); i++) {
            size += com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag(list.get(i));
        }
        return size;
    }

    static int computeSizeGroupList(int fieldNumber, java.util.List<com.google.protobuf.MessageLite> list) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        for (int i = 0; i < length; i++) {
            size += com.google.protobuf.CodedOutputStream.computeGroupSize(fieldNumber, list.get(i));
        }
        return size;
    }

    static int computeSizeGroupList(int fieldNumber, java.util.List<com.google.protobuf.MessageLite> list, com.google.protobuf.Schema schema) {
        int length = list.size();
        if (length == 0) {
            return 0;
        }
        int size = 0;
        for (int i = 0; i < length; i++) {
            size += com.google.protobuf.CodedOutputStream.computeGroupSize(fieldNumber, list.get(i), schema);
        }
        return size;
    }

    public static boolean shouldUseTableSwitch(com.google.protobuf.FieldInfo[] fields) {
        if (fields.length == 0) {
            return false;
        }
        int lo = fields[0].getFieldNumber();
        int hi = fields[fields.length - 1].getFieldNumber();
        return shouldUseTableSwitch(lo, hi, fields.length);
    }

    public static boolean shouldUseTableSwitch(int lo, int hi, int numFields) {
        if (hi < 40) {
            return true;
        }
        long tableSpaceCost = (hi - lo) + 1;
        long lookupSpaceCost = (numFields * 2) + 3;
        long lookupTimeCost = numFields + 3;
        return (3 * 3) + tableSpaceCost <= (3 * lookupTimeCost) + lookupSpaceCost;
    }

    public static com.google.protobuf.UnknownFieldSchema<?, ?> proto2UnknownFieldSetSchema() {
        return PROTO2_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static com.google.protobuf.UnknownFieldSchema<?, ?> proto3UnknownFieldSetSchema() {
        return PROTO3_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static com.google.protobuf.UnknownFieldSchema<?, ?> unknownFieldSetLiteSchema() {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    private static com.google.protobuf.UnknownFieldSchema<?, ?> getUnknownFieldSetSchema(boolean proto3) {
        try {
            java.lang.Class<?> clz = getUnknownFieldSetSchemaClass();
            if (clz == null) {
                return null;
            }
            return (com.google.protobuf.UnknownFieldSchema) clz.getConstructor(java.lang.Boolean.TYPE).newInstance(java.lang.Boolean.valueOf(proto3));
        } catch (java.lang.Throwable th) {
            return null;
        }
    }

    private static java.lang.Class<?> getGeneratedMessageClass() {
        try {
            return java.lang.Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (java.lang.Throwable th) {
            return null;
        }
    }

    private static java.lang.Class<?> getUnknownFieldSetSchemaClass() {
        try {
            return java.lang.Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (java.lang.Throwable th) {
            return null;
        }
    }

    static java.lang.Object getMapDefaultEntry(java.lang.Class<?> clazz, java.lang.String name) {
        try {
            java.lang.Class<?> holder = java.lang.Class.forName(clazz.getName() + "$" + toCamelCase(name, true) + "DefaultEntryHolder");
            java.lang.reflect.Field[] fields = holder.getDeclaredFields();
            if (fields.length != 1) {
                throw new java.lang.IllegalStateException("Unable to look up map field default entry holder class for " + name + " in " + clazz.getName());
            }
            return com.google.protobuf.UnsafeUtil.getStaticObject(fields[0]);
        } catch (java.lang.Throwable t) {
            throw new java.lang.RuntimeException(t);
        }
    }

    static java.lang.String toCamelCase(java.lang.String name, boolean capNext) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if ('a' <= c && c <= 'z') {
                if (capNext) {
                    sb.append((char) (c - ' '));
                } else {
                    sb.append(c);
                }
                capNext = false;
            } else if ('A' <= c && c <= 'Z') {
                if (i == 0 && !capNext) {
                    sb.append((char) (c + ' '));
                } else {
                    sb.append(c);
                }
                capNext = false;
            } else if ('0' <= c && c <= '9') {
                sb.append(c);
                capNext = true;
            } else {
                capNext = true;
            }
        }
        return sb.toString();
    }

    static boolean safeEquals(java.lang.Object a, java.lang.Object b) {
        return a == b || (a != null && a.equals(b));
    }

    static <T> void mergeMap(com.google.protobuf.MapFieldSchema mapFieldSchema, T message, T o, long offset) {
        java.lang.Object merged = mapFieldSchema.mergeFrom(com.google.protobuf.UnsafeUtil.getObject(message, offset), com.google.protobuf.UnsafeUtil.getObject(o, offset));
        com.google.protobuf.UnsafeUtil.putObject(message, offset, merged);
    }

    static <T, FT extends com.google.protobuf.FieldSet.FieldDescriptorLite<FT>> void mergeExtensions(com.google.protobuf.ExtensionSchema<FT> schema, T message, T other) {
        com.google.protobuf.FieldSet<T> extensions = schema.getExtensions(other);
        if (!extensions.isEmpty()) {
            schema.getMutableExtensions(message).mergeFrom(extensions);
        }
    }

    static <T, UT, UB> void mergeUnknownFields(com.google.protobuf.UnknownFieldSchema<UT, UB> schema, T message, T other) {
        UT messageUnknowns = schema.getFromMessage(message);
        UT otherUnknowns = schema.getFromMessage(other);
        UT merged = schema.merge(messageUnknowns, otherUnknowns);
        schema.setToMessage(message, merged);
    }

    static <UT, UB> UB filterUnknownEnumList(java.lang.Object obj, int i, java.util.List<java.lang.Integer> list, com.google.protobuf.Internal.EnumLiteMap<?> enumLiteMap, UB ub, com.google.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (enumLiteMap == null) {
            return ub;
        }
        if (list instanceof java.util.RandomAccess) {
            int i2 = 0;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (enumLiteMap.findValueByNumber(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, java.lang.Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) storeUnknownEnum(obj, i, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            java.util.Iterator<java.lang.Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (enumLiteMap.findValueByNumber(iIntValue2) == null) {
                    ub = (UB) storeUnknownEnum(obj, i, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB filterUnknownEnumList(java.lang.Object obj, int i, java.util.List<java.lang.Integer> list, com.google.protobuf.Internal.EnumVerifier enumVerifier, UB ub, com.google.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (enumVerifier == null) {
            return ub;
        }
        if (list instanceof java.util.RandomAccess) {
            int i2 = 0;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (enumVerifier.isInRange(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, java.lang.Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) storeUnknownEnum(obj, i, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            java.util.Iterator<java.lang.Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!enumVerifier.isInRange(iIntValue2)) {
                    ub = (UB) storeUnknownEnum(obj, i, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB storeUnknownEnum(java.lang.Object obj, int i, int i2, UB ub, com.google.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (ub == null) {
            ub = unknownFieldSchema.getBuilderFromMessage(obj);
        }
        unknownFieldSchema.addVarint(ub, i, i2);
        return ub;
    }
}
