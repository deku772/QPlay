package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ArrayDecoders {
    ArrayDecoders() {
    }

    static final class Registers {
        public final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry;
        public int int1;
        public long long1;
        public java.lang.Object object1;

        Registers() {
            this.extensionRegistry = com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry();
        }

        Registers(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) {
            if (extensionRegistry == null) {
                throw new java.lang.NullPointerException();
            }
            this.extensionRegistry = extensionRegistry;
        }
    }

    static int decodeVarint32(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        int position2 = position + 1;
        int value = data[position];
        if (value >= 0) {
            registers.int1 = value;
            return position2;
        }
        return decodeVarint32(value, data, position2, registers);
    }

    static int decodeVarint32(int firstByte, byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        int value = firstByte & 127;
        int position2 = position + 1;
        byte b2 = data[position];
        if (b2 >= 0) {
            registers.int1 = (b2 << 7) | value;
            return position2;
        }
        int value2 = value | ((b2 & com.google.common.base.Ascii.DEL) << 7);
        int position3 = position2 + 1;
        byte b3 = data[position2];
        if (b3 >= 0) {
            registers.int1 = (b3 << com.google.common.base.Ascii.SO) | value2;
            return position3;
        }
        int value3 = value2 | ((b3 & com.google.common.base.Ascii.DEL) << 14);
        int position4 = position3 + 1;
        byte b4 = data[position3];
        if (b4 >= 0) {
            registers.int1 = (b4 << com.google.common.base.Ascii.NAK) | value3;
            return position4;
        }
        int value4 = value3 | ((b4 & com.google.common.base.Ascii.DEL) << 21);
        int position5 = position4 + 1;
        byte b5 = data[position4];
        if (b5 >= 0) {
            registers.int1 = (b5 << com.google.common.base.Ascii.FS) | value4;
            return position5;
        }
        int value5 = value4 | ((b5 & com.google.common.base.Ascii.DEL) << 28);
        while (true) {
            int position6 = position5 + 1;
            if (data[position5] >= 0) {
                registers.int1 = value5;
                return position6;
            }
            position5 = position6;
        }
    }

    static int decodeVarint64(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        int position2 = position + 1;
        long value = data[position];
        if (value >= 0) {
            registers.long1 = value;
            return position2;
        }
        return decodeVarint64(value, data, position2, registers);
    }

    static int decodeVarint64(long firstByte, byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        long value = 127 & firstByte;
        int position2 = position + 1;
        byte next = data[position];
        int shift = 7;
        long value2 = value | ((next & com.google.common.base.Ascii.DEL) << 7);
        while (next < 0) {
            next = data[position2];
            shift += 7;
            value2 |= (next & com.google.common.base.Ascii.DEL) << shift;
            position2++;
        }
        registers.long1 = value2;
        return position2;
    }

    static int decodeFixed32(byte[] data, int position) {
        return (data[position] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((data[position + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((data[position + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((data[position + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
    }

    static long decodeFixed64(byte[] data, int position) {
        return (data[position] & 255) | ((data[position + 1] & 255) << 8) | ((data[position + 2] & 255) << 16) | ((data[position + 3] & 255) << 24) | ((data[position + 4] & 255) << 32) | ((data[position + 5] & 255) << 40) | ((data[position + 6] & 255) << 48) | ((255 & data[position + 7]) << 56);
    }

    static double decodeDouble(byte[] data, int position) {
        return java.lang.Double.longBitsToDouble(decodeFixed64(data, position));
    }

    static float decodeFloat(byte[] data, int position) {
        return java.lang.Float.intBitsToFloat(decodeFixed32(data, position));
    }

    static int decodeString(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        int position2 = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if (length < 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
        }
        if (length == 0) {
            registers.object1 = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            return position2;
        }
        registers.object1 = new java.lang.String(data, position2, length, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
        return position2 + length;
    }

    static int decodeStringRequireUtf8(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        int position2 = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if (length < 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
        }
        if (length == 0) {
            registers.object1 = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            return position2;
        }
        registers.object1 = com.google.crypto.tink.shaded.protobuf.Utf8.decodeUtf8(data, position2, length);
        return position2 + length;
    }

    static int decodeBytes(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        int position2 = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if (length < 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
        }
        if (length > data.length - position2) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        if (length == 0) {
            registers.object1 = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            return position2;
        }
        registers.object1 = com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(data, position2, length);
        return position2 + length;
    }

    static int decodeMessageField(com.google.crypto.tink.shaded.protobuf.Schema schema, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int position2;
        int position3 = position + 1;
        int i = data[position];
        if (i >= 0) {
            position2 = position3;
        } else {
            int position4 = decodeVarint32(i, data, position3, registers);
            i = registers.int1;
            position2 = position4;
        }
        if (i < 0 || i > limit - position2) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        java.lang.Object result = schema.newInstance();
        schema.mergeFrom(result, data, position2, position2 + i, registers);
        schema.makeImmutable(result);
        registers.object1 = result;
        return position2 + i;
    }

    static int decodeGroupField(com.google.crypto.tink.shaded.protobuf.Schema schema, byte[] data, int position, int limit, int endGroup, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.MessageSchema messageSchema = (com.google.crypto.tink.shaded.protobuf.MessageSchema) schema;
        java.lang.Object result = messageSchema.newInstance();
        int endPosition = messageSchema.parseProto2Message(result, data, position, limit, endGroup, registers);
        messageSchema.makeImmutable(result);
        registers.object1 = result;
        return endPosition;
    }

    static int decodeVarint32List(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.IntArrayList output = (com.google.crypto.tink.shaded.protobuf.IntArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        output.addInt(registers.int1);
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint32(data, nextPosition, registers);
            output.addInt(registers.int1);
        }
        return position2;
    }

    static int decodeVarint64List(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.LongArrayList output = (com.google.crypto.tink.shaded.protobuf.LongArrayList) list;
        int position2 = decodeVarint64(data, position, registers);
        output.addLong(registers.long1);
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint64(data, nextPosition, registers);
            output.addLong(registers.long1);
        }
        return position2;
    }

    static int decodeFixed32List(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.IntArrayList output = (com.google.crypto.tink.shaded.protobuf.IntArrayList) list;
        output.addInt(decodeFixed32(data, position));
        int position2 = position + 4;
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            output.addInt(decodeFixed32(data, nextPosition));
            position2 = nextPosition + 4;
        }
        return position2;
    }

    static int decodeFixed64List(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.LongArrayList output = (com.google.crypto.tink.shaded.protobuf.LongArrayList) list;
        output.addLong(decodeFixed64(data, position));
        int position2 = position + 8;
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            output.addLong(decodeFixed64(data, nextPosition));
            position2 = nextPosition + 8;
        }
        return position2;
    }

    static int decodeFloatList(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.FloatArrayList output = (com.google.crypto.tink.shaded.protobuf.FloatArrayList) list;
        output.addFloat(decodeFloat(data, position));
        int position2 = position + 4;
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            output.addFloat(decodeFloat(data, nextPosition));
            position2 = nextPosition + 4;
        }
        return position2;
    }

    static int decodeDoubleList(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.DoubleArrayList output = (com.google.crypto.tink.shaded.protobuf.DoubleArrayList) list;
        output.addDouble(decodeDouble(data, position));
        int position2 = position + 8;
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            output.addDouble(decodeDouble(data, nextPosition));
            position2 = nextPosition + 8;
        }
        return position2;
    }

    static int decodeBoolList(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.BooleanArrayList output = (com.google.crypto.tink.shaded.protobuf.BooleanArrayList) list;
        int position2 = decodeVarint64(data, position, registers);
        output.addBoolean(registers.long1 != 0);
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint64(data, nextPosition, registers);
            output.addBoolean(registers.long1 != 0);
        }
        return position2;
    }

    static int decodeSInt32List(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.IntArrayList output = (com.google.crypto.tink.shaded.protobuf.IntArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        output.addInt(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers.int1));
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint32(data, nextPosition, registers);
            output.addInt(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers.int1));
        }
        return position2;
    }

    static int decodeSInt64List(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) {
        com.google.crypto.tink.shaded.protobuf.LongArrayList output = (com.google.crypto.tink.shaded.protobuf.LongArrayList) list;
        int position2 = decodeVarint64(data, position, registers);
        output.addLong(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers.long1));
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint64(data, nextPosition, registers);
            output.addLong(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers.long1));
        }
        return position2;
    }

    static int decodePackedVarint32List(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.IntArrayList output = (com.google.crypto.tink.shaded.protobuf.IntArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            position2 = decodeVarint32(data, position2, registers);
            output.addInt(registers.int1);
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedVarint64List(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.LongArrayList output = (com.google.crypto.tink.shaded.protobuf.LongArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            position2 = decodeVarint64(data, position2, registers);
            output.addLong(registers.long1);
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedFixed32List(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.IntArrayList output = (com.google.crypto.tink.shaded.protobuf.IntArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            output.addInt(decodeFixed32(data, position2));
            position2 += 4;
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedFixed64List(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.LongArrayList output = (com.google.crypto.tink.shaded.protobuf.LongArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            output.addLong(decodeFixed64(data, position2));
            position2 += 8;
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedFloatList(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.FloatArrayList output = (com.google.crypto.tink.shaded.protobuf.FloatArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            output.addFloat(decodeFloat(data, position2));
            position2 += 4;
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedDoubleList(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.DoubleArrayList output = (com.google.crypto.tink.shaded.protobuf.DoubleArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            output.addDouble(decodeDouble(data, position2));
            position2 += 8;
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedBoolList(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.BooleanArrayList output = (com.google.crypto.tink.shaded.protobuf.BooleanArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            position2 = decodeVarint64(data, position2, registers);
            output.addBoolean(registers.long1 != 0);
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedSInt32List(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.IntArrayList output = (com.google.crypto.tink.shaded.protobuf.IntArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            position2 = decodeVarint32(data, position2, registers);
            output.addInt(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers.int1));
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodePackedSInt64List(byte[] data, int position, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.LongArrayList output = (com.google.crypto.tink.shaded.protobuf.LongArrayList) list;
        int position2 = decodeVarint32(data, position, registers);
        int fieldLimit = registers.int1 + position2;
        while (position2 < fieldLimit) {
            position2 = decodeVarint64(data, position2, registers);
            output.addLong(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers.long1));
        }
        if (position2 != fieldLimit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return position2;
    }

    static int decodeStringList(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        int position2 = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if (length < 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
        }
        if (length == 0) {
            list.add(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
        } else {
            java.lang.String value = new java.lang.String(data, position2, length, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
            list.add(value);
            position2 += length;
        }
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint32(data, nextPosition, registers);
            int nextLength = registers.int1;
            if (nextLength < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            if (nextLength == 0) {
                list.add(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
            } else {
                java.lang.String value2 = new java.lang.String(data, position2, nextLength, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                list.add(value2);
                position2 += nextLength;
            }
        }
        return position2;
    }

    static int decodeStringListRequireUtf8(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        int position2 = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if (length < 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
        }
        if (length == 0) {
            list.add(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
        } else {
            if (!com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(data, position2, position2 + length)) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidUtf8();
            }
            java.lang.String value = new java.lang.String(data, position2, length, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
            list.add(value);
            position2 += length;
        }
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint32(data, nextPosition, registers);
            int nextLength = registers.int1;
            if (nextLength < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            if (nextLength == 0) {
                list.add(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
            } else {
                if (!com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(data, position2, position2 + nextLength)) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidUtf8();
                }
                java.lang.String value2 = new java.lang.String(data, position2, nextLength, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                list.add(value2);
                position2 += nextLength;
            }
        }
        return position2;
    }

    static int decodeBytesList(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        int position2 = decodeVarint32(data, position, registers);
        int length = registers.int1;
        if (length < 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
        }
        if (length > data.length - position2) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        if (length == 0) {
            list.add(com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY);
        } else {
            list.add(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(data, position2, length));
            position2 += length;
        }
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeVarint32(data, nextPosition, registers);
            int nextLength = registers.int1;
            if (nextLength < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            if (nextLength > data.length - position2) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (nextLength == 0) {
                list.add(com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY);
            } else {
                list.add(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(data, position2, nextLength));
                position2 += nextLength;
            }
        }
        return position2;
    }

    static int decodeMessageList(com.google.crypto.tink.shaded.protobuf.Schema<?> schema, int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int position2 = decodeMessageField(schema, data, position, limit, registers);
        list.add(registers.object1);
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeMessageField(schema, data, nextPosition, limit, registers);
            list.add(registers.object1);
        }
        return position2;
    }

    static int decodeGroupList(com.google.crypto.tink.shaded.protobuf.Schema schema, int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int endgroup = (tag & (-8)) | 4;
        int position2 = decodeGroupField(schema, data, position, limit, endgroup, registers);
        list.add(registers.object1);
        while (position2 < limit) {
            int nextPosition = decodeVarint32(data, position2, registers);
            if (tag != registers.int1) {
                break;
            }
            position2 = decodeGroupField(schema, data, nextPosition, limit, endgroup, registers);
            list.add(registers.object1);
        }
        return position2;
    }

    static int decodeExtensionOrUnknownField(int tag, byte[] data, int position, int limit, java.lang.Object message, com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite> unknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int number = tag >>> 3;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension extension = registers.extensionRegistry.findLiteExtensionByNumber(defaultInstance, number);
        if (extension == null) {
            return decodeUnknownField(tag, data, position, limit, com.google.crypto.tink.shaded.protobuf.MessageSchema.getMutableUnknownFields(message), registers);
        }
        ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) message).ensureExtensionsAreMutable();
        return decodeExtension(tag, data, position, limit, (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) message, extension, unknownFieldSchema, registers);
    }

    static int decodeExtension(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<?, ?> message, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite> unknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int position2;
        java.lang.Object oldValue;
        com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions = message.extensions;
        int fieldNumber = tag >>> 3;
        if (extension.descriptor.isRepeated() && extension.descriptor.isPacked()) {
            switch (com.google.crypto.tink.shaded.protobuf.ArrayDecoders.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extension.getLiteType().ordinal()]) {
                case 1:
                    com.google.crypto.tink.shaded.protobuf.DoubleArrayList list = new com.google.crypto.tink.shaded.protobuf.DoubleArrayList();
                    int position3 = decodePackedDoubleList(data, position, list, registers);
                    extensions.setField(extension.descriptor, list);
                    return position3;
                case 2:
                    com.google.crypto.tink.shaded.protobuf.FloatArrayList list2 = new com.google.crypto.tink.shaded.protobuf.FloatArrayList();
                    int position4 = decodePackedFloatList(data, position, list2, registers);
                    extensions.setField(extension.descriptor, list2);
                    return position4;
                case 3:
                case 4:
                    com.google.crypto.tink.shaded.protobuf.LongArrayList list3 = new com.google.crypto.tink.shaded.protobuf.LongArrayList();
                    int position5 = decodePackedVarint64List(data, position, list3, registers);
                    extensions.setField(extension.descriptor, list3);
                    return position5;
                case 5:
                case 6:
                    com.google.crypto.tink.shaded.protobuf.IntArrayList list4 = new com.google.crypto.tink.shaded.protobuf.IntArrayList();
                    int position6 = decodePackedVarint32List(data, position, list4, registers);
                    extensions.setField(extension.descriptor, list4);
                    return position6;
                case 7:
                case 8:
                    com.google.crypto.tink.shaded.protobuf.LongArrayList list5 = new com.google.crypto.tink.shaded.protobuf.LongArrayList();
                    int position7 = decodePackedFixed64List(data, position, list5, registers);
                    extensions.setField(extension.descriptor, list5);
                    return position7;
                case 9:
                case 10:
                    com.google.crypto.tink.shaded.protobuf.IntArrayList list6 = new com.google.crypto.tink.shaded.protobuf.IntArrayList();
                    int position8 = decodePackedFixed32List(data, position, list6, registers);
                    extensions.setField(extension.descriptor, list6);
                    return position8;
                case 11:
                    com.google.crypto.tink.shaded.protobuf.BooleanArrayList list7 = new com.google.crypto.tink.shaded.protobuf.BooleanArrayList();
                    int position9 = decodePackedBoolList(data, position, list7, registers);
                    extensions.setField(extension.descriptor, list7);
                    return position9;
                case 12:
                    com.google.crypto.tink.shaded.protobuf.IntArrayList list8 = new com.google.crypto.tink.shaded.protobuf.IntArrayList();
                    int position10 = decodePackedSInt32List(data, position, list8, registers);
                    extensions.setField(extension.descriptor, list8);
                    return position10;
                case 13:
                    com.google.crypto.tink.shaded.protobuf.LongArrayList list9 = new com.google.crypto.tink.shaded.protobuf.LongArrayList();
                    int position11 = decodePackedSInt64List(data, position, list9, registers);
                    extensions.setField(extension.descriptor, list9);
                    return position11;
                case 14:
                    com.google.crypto.tink.shaded.protobuf.IntArrayList list10 = new com.google.crypto.tink.shaded.protobuf.IntArrayList();
                    int position12 = decodePackedVarint32List(data, position, list10, registers);
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields = message.unknownFields;
                    if (unknownFields == com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
                        unknownFields = null;
                    }
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields2 = (com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) com.google.crypto.tink.shaded.protobuf.SchemaUtil.filterUnknownEnumList(fieldNumber, (java.util.List<java.lang.Integer>) list10, extension.descriptor.getEnumType(), unknownFields, (com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite>) unknownFieldSchema);
                    if (unknownFields2 != null) {
                        message.unknownFields = unknownFields2;
                    }
                    extensions.setField(extension.descriptor, list10);
                    return position12;
                default:
                    throw new java.lang.IllegalStateException("Type cannot be packed: " + extension.descriptor.getLiteType());
            }
        }
        java.lang.Object value = null;
        if (extension.getLiteType() == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM) {
            position2 = decodeVarint32(data, position, registers);
            java.lang.Object enumValue = extension.descriptor.getEnumType().findValueByNumber(registers.int1);
            if (enumValue == null) {
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields3 = message.unknownFields;
                if (unknownFields3 == com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFields3 = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.newInstance();
                    message.unknownFields = unknownFields3;
                }
                com.google.crypto.tink.shaded.protobuf.SchemaUtil.storeUnknownEnum(fieldNumber, registers.int1, unknownFields3, unknownFieldSchema);
                return position2;
            }
            value = java.lang.Integer.valueOf(registers.int1);
        } else {
            switch (com.google.crypto.tink.shaded.protobuf.ArrayDecoders.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extension.getLiteType().ordinal()]) {
                case 1:
                    value = java.lang.Double.valueOf(decodeDouble(data, position));
                    position2 = position + 8;
                    break;
                case 2:
                    value = java.lang.Float.valueOf(decodeFloat(data, position));
                    position2 = position + 4;
                    break;
                case 3:
                case 4:
                    position2 = decodeVarint64(data, position, registers);
                    value = java.lang.Long.valueOf(registers.long1);
                    break;
                case 5:
                case 6:
                    position2 = decodeVarint32(data, position, registers);
                    value = java.lang.Integer.valueOf(registers.int1);
                    break;
                case 7:
                case 8:
                    value = java.lang.Long.valueOf(decodeFixed64(data, position));
                    position2 = position + 8;
                    break;
                case 9:
                case 10:
                    value = java.lang.Integer.valueOf(decodeFixed32(data, position));
                    position2 = position + 4;
                    break;
                case 11:
                    position2 = decodeVarint64(data, position, registers);
                    value = java.lang.Boolean.valueOf(registers.long1 != 0);
                    break;
                case 12:
                    position2 = decodeVarint32(data, position, registers);
                    value = java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers.int1));
                    break;
                case 13:
                    position2 = decodeVarint64(data, position, registers);
                    value = java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers.long1));
                    break;
                case 14:
                    throw new java.lang.IllegalStateException("Shouldn't reach here.");
                case 15:
                    position2 = decodeBytes(data, position, registers);
                    value = registers.object1;
                    break;
                case 16:
                    position2 = decodeString(data, position, registers);
                    value = registers.object1;
                    break;
                case 17:
                    int endTag = (fieldNumber << 3) | 4;
                    position2 = decodeGroupField(com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) extension.getMessageDefaultInstance().getClass()), data, position, limit, endTag, registers);
                    value = registers.object1;
                    break;
                case 18:
                    position2 = decodeMessageField(com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) extension.getMessageDefaultInstance().getClass()), data, position, limit, registers);
                    value = registers.object1;
                    break;
                default:
                    position2 = position;
                    break;
            }
        }
        if (extension.isRepeated()) {
            extensions.addRepeatedField(extension.descriptor, value);
        } else {
            int i = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extension.getLiteType().ordinal()];
            if ((i == 17 || i == 18) && (oldValue = extensions.getField(extension.descriptor)) != null) {
                value = com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(oldValue, value);
            }
            extensions.setField(extension.descriptor, value);
        }
        return position2;
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.ArrayDecoders$1, reason: invalid class name */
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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
        }
    }

    static int decodeUnknownField(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag) == 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            int position2 = decodeVarint64(data, position, registers);
            unknownFields.storeField(tag, java.lang.Long.valueOf(registers.long1));
            return position2;
        }
        if (tagWireType == 1) {
            unknownFields.storeField(tag, java.lang.Long.valueOf(decodeFixed64(data, position)));
            return position + 8;
        }
        if (tagWireType == 2) {
            int position3 = decodeVarint32(data, position, registers);
            int length = registers.int1;
            if (length < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            if (length > data.length - position3) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if (length == 0) {
                unknownFields.storeField(tag, com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY);
            } else {
                unknownFields.storeField(tag, com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(data, position3, length));
            }
            return position3 + length;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                unknownFields.storeField(tag, java.lang.Integer.valueOf(decodeFixed32(data, position)));
                return position + 4;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite child = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.newInstance();
        int endGroup = (tag & (-8)) | 4;
        int lastTag = 0;
        while (true) {
            if (position >= limit) {
                break;
            }
            position = decodeVarint32(data, position, registers);
            int lastTag2 = registers.int1;
            if (lastTag2 == endGroup) {
                lastTag = lastTag2;
                break;
            }
            lastTag = lastTag2;
            position = decodeUnknownField(lastTag, data, position, limit, child, registers);
        }
        if (position > limit || lastTag != endGroup) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        unknownFields.storeField(tag, child);
        return position;
    }

    static int skipField(int tag, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag) == 0) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            return decodeVarint64(data, position, registers);
        }
        if (tagWireType == 1) {
            return position + 8;
        }
        if (tagWireType == 2) {
            return registers.int1 + decodeVarint32(data, position, registers);
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return position + 4;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
        }
        int endGroup = (tag & (-8)) | 4;
        int lastTag = 0;
        while (position < limit) {
            position = decodeVarint32(data, position, registers);
            lastTag = registers.int1;
            if (lastTag == endGroup) {
                break;
            }
            position = skipField(lastTag, data, position, limit, registers);
        }
        if (position > limit || lastTag != endGroup) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        return position;
    }
}
