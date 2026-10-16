package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class BinaryReader implements com.google.crypto.tink.shaded.protobuf.Reader {
    private static final int FIXED32_MULTIPLE_MASK = 3;
    private static final int FIXED64_MULTIPLE_MASK = 7;

    public abstract int getTotalBytesRead();

    /* synthetic */ BinaryReader(com.google.crypto.tink.shaded.protobuf.BinaryReader.AnonymousClass1 x0) {
        this();
    }

    public static com.google.crypto.tink.shaded.protobuf.BinaryReader newInstance(java.nio.ByteBuffer buffer, boolean bufferIsImmutable) {
        if (buffer.hasArray()) {
            return new com.google.crypto.tink.shaded.protobuf.BinaryReader.SafeHeapReader(buffer, bufferIsImmutable);
        }
        throw new java.lang.IllegalArgumentException("Direct buffers not yet supported");
    }

    private BinaryReader() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public boolean shouldDiscardUnknownFields() {
        return false;
    }

    private static final class SafeHeapReader extends com.google.crypto.tink.shaded.protobuf.BinaryReader {
        private final byte[] buffer;
        private final boolean bufferIsImmutable;
        private int endGroupTag;
        private final int initialPos;
        private int limit;
        private int pos;
        private int tag;

        public SafeHeapReader(java.nio.ByteBuffer bytebuf, boolean bufferIsImmutable) {
            super(null);
            this.bufferIsImmutable = bufferIsImmutable;
            this.buffer = bytebuf.array();
            int iArrayOffset = bytebuf.arrayOffset() + bytebuf.position();
            this.pos = iArrayOffset;
            this.initialPos = iArrayOffset;
            this.limit = bytebuf.arrayOffset() + bytebuf.limit();
        }

        private boolean isAtEnd() {
            return this.pos == this.limit;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BinaryReader
        public int getTotalBytesRead() {
            return this.pos - this.initialPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int getFieldNumber() throws java.io.IOException {
            if (isAtEnd()) {
                return Integer.MAX_VALUE;
            }
            int varint32 = readVarint32();
            this.tag = varint32;
            if (varint32 == this.endGroupTag) {
                return Integer.MAX_VALUE;
            }
            return com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(varint32);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int getTag() {
            return this.tag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public boolean skipField() throws java.io.IOException {
            int i;
            if (isAtEnd() || (i = this.tag) == this.endGroupTag) {
                return false;
            }
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(i);
            if (tagWireType == 0) {
                skipVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipBytes(readVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipGroup();
                return true;
            }
            if (tagWireType == 5) {
                skipBytes(4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public double readDouble() throws java.io.IOException {
            requireWireType(1);
            return java.lang.Double.longBitsToDouble(readLittleEndian64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public float readFloat() throws java.io.IOException {
            requireWireType(5);
            return java.lang.Float.intBitsToFloat(readLittleEndian32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public long readUInt64() throws java.io.IOException {
            requireWireType(0);
            return readVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public long readInt64() throws java.io.IOException {
            requireWireType(0);
            return readVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int readInt32() throws java.io.IOException {
            requireWireType(0);
            return readVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public long readFixed64() throws java.io.IOException {
            requireWireType(1);
            return readLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int readFixed32() throws java.io.IOException {
            requireWireType(5);
            return readLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public boolean readBool() throws java.io.IOException {
            requireWireType(0);
            return readVarint32() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public java.lang.String readString() throws java.io.IOException {
            return readStringInternal(false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            return readStringInternal(true);
        }

        public java.lang.String readStringInternal(boolean requireUtf8) throws java.io.IOException {
            requireWireType(2);
            int size = readVarint32();
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            requireBytes(size);
            if (requireUtf8) {
                byte[] bArr = this.buffer;
                int i = this.pos;
                if (!com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(bArr, i, i + size)) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidUtf8();
                }
            }
            java.lang.String result = new java.lang.String(this.buffer, this.pos, size, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
            this.pos += size;
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> T readMessage(java.lang.Class<T> cls, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            requireWireType(2);
            return (T) readMessage(com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) cls), extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> T readMessageBySchemaWithCheck(com.google.crypto.tink.shaded.protobuf.Schema<T> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            requireWireType(2);
            return (T) readMessage(schema, extensionRegistryLite);
        }

        private <T> T readMessage(com.google.crypto.tink.shaded.protobuf.Schema<T> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int size = readVarint32();
            requireBytes(size);
            int prevLimit = this.limit;
            int newLimit = this.pos + size;
            this.limit = newLimit;
            try {
                T message = schema.newInstance();
                schema.mergeFrom(message, this, extensionRegistry);
                schema.makeImmutable(message);
                if (this.pos != newLimit) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
                }
                return message;
            } finally {
                this.limit = prevLimit;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> T readGroup(java.lang.Class<T> cls, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            requireWireType(3);
            return (T) readGroup(com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) cls), extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> T readGroupBySchemaWithCheck(com.google.crypto.tink.shaded.protobuf.Schema<T> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
            requireWireType(3);
            return (T) readGroup(schema, extensionRegistryLite);
        }

        private <T> T readGroup(com.google.crypto.tink.shaded.protobuf.Schema<T> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int prevEndGroupTag = this.endGroupTag;
            this.endGroupTag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(this.tag), 4);
            try {
                T message = schema.newInstance();
                schema.mergeFrom(message, this, extensionRegistry);
                schema.makeImmutable(message);
                if (this.tag != this.endGroupTag) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
                }
                return message;
            } finally {
                this.endGroupTag = prevEndGroupTag;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public com.google.crypto.tink.shaded.protobuf.ByteString readBytes() throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.ByteString bytes;
            requireWireType(2);
            int size = readVarint32();
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            }
            requireBytes(size);
            if (this.bufferIsImmutable) {
                bytes = com.google.crypto.tink.shaded.protobuf.ByteString.wrap(this.buffer, this.pos, size);
            } else {
                bytes = com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(this.buffer, this.pos, size);
            }
            this.pos += size;
            return bytes;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int readUInt32() throws java.io.IOException {
            requireWireType(0);
            return readVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int readEnum() throws java.io.IOException {
            requireWireType(0);
            return readVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int readSFixed32() throws java.io.IOException {
            requireWireType(5);
            return readLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public long readSFixed64() throws java.io.IOException {
            requireWireType(1);
            return readLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public int readSInt32() throws java.io.IOException {
            requireWireType(0);
            return com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(readVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public long readSInt64() throws java.io.IOException {
            requireWireType(0);
            return com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(readVarint64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readDoubleList(java.util.List<java.lang.Double> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.DoubleArrayList) {
                com.google.crypto.tink.shaded.protobuf.DoubleArrayList plist = (com.google.crypto.tink.shaded.protobuf.DoubleArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 1) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        verifyPackedFixed64Length(bytes);
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addDouble(java.lang.Double.longBitsToDouble(readLittleEndian64_NoCheck()));
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addDouble(readDouble());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 1) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    verifyPackedFixed64Length(bytes2);
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Double.valueOf(java.lang.Double.longBitsToDouble(readLittleEndian64_NoCheck())));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Double.valueOf(readDouble()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readFloatList(java.util.List<java.lang.Float> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.FloatArrayList) {
                com.google.crypto.tink.shaded.protobuf.FloatArrayList plist = (com.google.crypto.tink.shaded.protobuf.FloatArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType == 2) {
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    int fieldEndPos = this.pos + bytes;
                    while (this.pos < fieldEndPos) {
                        plist.addFloat(java.lang.Float.intBitsToFloat(readLittleEndian32_NoCheck()));
                    }
                    return;
                }
                if (tagWireType == 5) {
                    do {
                        plist.addFloat(readFloat());
                        if (isAtEnd()) {
                            return;
                        }
                        prevPos2 = this.pos;
                        nextTag2 = readVarint32();
                    } while (nextTag2 == this.tag);
                    this.pos = prevPos2;
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 == 2) {
                int bytes2 = readVarint32();
                verifyPackedFixed32Length(bytes2);
                int fieldEndPos2 = this.pos + bytes2;
                while (this.pos < fieldEndPos2) {
                    target.add(java.lang.Float.valueOf(java.lang.Float.intBitsToFloat(readLittleEndian32_NoCheck())));
                }
                return;
            }
            if (tagWireType2 == 5) {
                do {
                    target.add(java.lang.Float.valueOf(readFloat()));
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos = this.pos;
                    nextTag = readVarint32();
                } while (nextTag == this.tag);
                this.pos = prevPos;
                return;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readUInt64List(java.util.List<java.lang.Long> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.LongArrayList) {
                com.google.crypto.tink.shaded.protobuf.LongArrayList plist = (com.google.crypto.tink.shaded.protobuf.LongArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addLong(readVarint64());
                        }
                        requirePosition(fieldEndPos);
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addLong(readUInt64());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Long.valueOf(readVarint64()));
                    }
                    requirePosition(fieldEndPos2);
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Long.valueOf(readUInt64()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readInt64List(java.util.List<java.lang.Long> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.LongArrayList) {
                com.google.crypto.tink.shaded.protobuf.LongArrayList plist = (com.google.crypto.tink.shaded.protobuf.LongArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addLong(readVarint64());
                        }
                        requirePosition(fieldEndPos);
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addLong(readInt64());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Long.valueOf(readVarint64()));
                    }
                    requirePosition(fieldEndPos2);
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Long.valueOf(readInt64()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readInt32List(java.util.List<java.lang.Integer> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.IntArrayList) {
                com.google.crypto.tink.shaded.protobuf.IntArrayList plist = (com.google.crypto.tink.shaded.protobuf.IntArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addInt(readVarint32());
                        }
                        requirePosition(fieldEndPos);
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addInt(readInt32());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Integer.valueOf(readVarint32()));
                    }
                    requirePosition(fieldEndPos2);
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Integer.valueOf(readInt32()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readFixed64List(java.util.List<java.lang.Long> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.LongArrayList) {
                com.google.crypto.tink.shaded.protobuf.LongArrayList plist = (com.google.crypto.tink.shaded.protobuf.LongArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 1) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        verifyPackedFixed64Length(bytes);
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addLong(readLittleEndian64_NoCheck());
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addLong(readFixed64());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 1) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    verifyPackedFixed64Length(bytes2);
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Long.valueOf(readLittleEndian64_NoCheck()));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Long.valueOf(readFixed64()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readFixed32List(java.util.List<java.lang.Integer> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.IntArrayList) {
                com.google.crypto.tink.shaded.protobuf.IntArrayList plist = (com.google.crypto.tink.shaded.protobuf.IntArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType == 2) {
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    int fieldEndPos = this.pos + bytes;
                    while (this.pos < fieldEndPos) {
                        plist.addInt(readLittleEndian32_NoCheck());
                    }
                    return;
                }
                if (tagWireType == 5) {
                    do {
                        plist.addInt(readFixed32());
                        if (isAtEnd()) {
                            return;
                        }
                        prevPos2 = this.pos;
                        nextTag2 = readVarint32();
                    } while (nextTag2 == this.tag);
                    this.pos = prevPos2;
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 == 2) {
                int bytes2 = readVarint32();
                verifyPackedFixed32Length(bytes2);
                int fieldEndPos2 = this.pos + bytes2;
                while (this.pos < fieldEndPos2) {
                    target.add(java.lang.Integer.valueOf(readLittleEndian32_NoCheck()));
                }
                return;
            }
            if (tagWireType2 == 5) {
                do {
                    target.add(java.lang.Integer.valueOf(readFixed32()));
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos = this.pos;
                    nextTag = readVarint32();
                } while (nextTag == this.tag);
                this.pos = prevPos;
                return;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readBoolList(java.util.List<java.lang.Boolean> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.BooleanArrayList) {
                com.google.crypto.tink.shaded.protobuf.BooleanArrayList plist = (com.google.crypto.tink.shaded.protobuf.BooleanArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addBoolean(readVarint32() != 0);
                        }
                        requirePosition(fieldEndPos);
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addBoolean(readBool());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Boolean.valueOf(readVarint32() != 0));
                    }
                    requirePosition(fieldEndPos2);
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Boolean.valueOf(readBool()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readStringList(java.util.List<java.lang.String> target) throws java.io.IOException {
            readStringListInternal(target, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readStringListRequireUtf8(java.util.List<java.lang.String> target) throws java.io.IOException {
            readStringListInternal(target, true);
        }

        public void readStringListInternal(java.util.List<java.lang.String> target, boolean requireUtf8) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag) != 2) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            if ((target instanceof com.google.crypto.tink.shaded.protobuf.LazyStringList) && !requireUtf8) {
                com.google.crypto.tink.shaded.protobuf.LazyStringList lazyList = (com.google.crypto.tink.shaded.protobuf.LazyStringList) target;
                do {
                    lazyList.add(readBytes());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            do {
                target.add(readStringInternal(requireUtf8));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> void readMessageList(java.util.List<T> target, java.lang.Class<T> targetType, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Schema<T> schema = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) targetType);
            readMessageList(target, schema, extensionRegistry);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> void readMessageList(java.util.List<T> target, com.google.crypto.tink.shaded.protobuf.Schema<T> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int prevPos;
            int nextTag;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag) != 2) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            int listTag = this.tag;
            do {
                target.add(readMessage(schema, extensionRegistry));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == listTag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> void readGroupList(java.util.List<T> target, java.lang.Class<T> targetType, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Schema<T> schema = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) targetType);
            readGroupList(target, schema, extensionRegistry);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <T> void readGroupList(java.util.List<T> target, com.google.crypto.tink.shaded.protobuf.Schema<T> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int prevPos;
            int nextTag;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag) != 3) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            int listTag = this.tag;
            do {
                target.add(readGroup(schema, extensionRegistry));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == listTag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readBytesList(java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag) != 2) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(readBytes());
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readUInt32List(java.util.List<java.lang.Integer> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.IntArrayList) {
                com.google.crypto.tink.shaded.protobuf.IntArrayList plist = (com.google.crypto.tink.shaded.protobuf.IntArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addInt(readVarint32());
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addInt(readUInt32());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Integer.valueOf(readVarint32()));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Integer.valueOf(readUInt32()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readEnumList(java.util.List<java.lang.Integer> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.IntArrayList) {
                com.google.crypto.tink.shaded.protobuf.IntArrayList plist = (com.google.crypto.tink.shaded.protobuf.IntArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addInt(readVarint32());
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addInt(readEnum());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Integer.valueOf(readVarint32()));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Integer.valueOf(readEnum()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readSFixed32List(java.util.List<java.lang.Integer> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.IntArrayList) {
                com.google.crypto.tink.shaded.protobuf.IntArrayList plist = (com.google.crypto.tink.shaded.protobuf.IntArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType == 2) {
                    int bytes = readVarint32();
                    verifyPackedFixed32Length(bytes);
                    int fieldEndPos = this.pos + bytes;
                    while (this.pos < fieldEndPos) {
                        plist.addInt(readLittleEndian32_NoCheck());
                    }
                    return;
                }
                if (tagWireType == 5) {
                    do {
                        plist.addInt(readSFixed32());
                        if (isAtEnd()) {
                            return;
                        }
                        prevPos2 = this.pos;
                        nextTag2 = readVarint32();
                    } while (nextTag2 == this.tag);
                    this.pos = prevPos2;
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 == 2) {
                int bytes2 = readVarint32();
                verifyPackedFixed32Length(bytes2);
                int fieldEndPos2 = this.pos + bytes2;
                while (this.pos < fieldEndPos2) {
                    target.add(java.lang.Integer.valueOf(readLittleEndian32_NoCheck()));
                }
                return;
            }
            if (tagWireType2 == 5) {
                do {
                    target.add(java.lang.Integer.valueOf(readSFixed32()));
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos = this.pos;
                    nextTag = readVarint32();
                } while (nextTag == this.tag);
                this.pos = prevPos;
                return;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readSFixed64List(java.util.List<java.lang.Long> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.LongArrayList) {
                com.google.crypto.tink.shaded.protobuf.LongArrayList plist = (com.google.crypto.tink.shaded.protobuf.LongArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 1) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        verifyPackedFixed64Length(bytes);
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addLong(readLittleEndian64_NoCheck());
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addLong(readSFixed64());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 1) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    verifyPackedFixed64Length(bytes2);
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Long.valueOf(readLittleEndian64_NoCheck()));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Long.valueOf(readSFixed64()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readSInt32List(java.util.List<java.lang.Integer> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.IntArrayList) {
                com.google.crypto.tink.shaded.protobuf.IntArrayList plist = (com.google.crypto.tink.shaded.protobuf.IntArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addInt(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(readVarint32()));
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addInt(readSInt32());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(readVarint32())));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Integer.valueOf(readSInt32()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public void readSInt64List(java.util.List<java.lang.Long> target) throws java.io.IOException {
            int prevPos;
            int nextTag;
            int prevPos2;
            int nextTag2;
            if (target instanceof com.google.crypto.tink.shaded.protobuf.LongArrayList) {
                com.google.crypto.tink.shaded.protobuf.LongArrayList plist = (com.google.crypto.tink.shaded.protobuf.LongArrayList) target;
                int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
                if (tagWireType != 0) {
                    if (tagWireType == 2) {
                        int bytes = readVarint32();
                        int fieldEndPos = this.pos + bytes;
                        while (this.pos < fieldEndPos) {
                            plist.addLong(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(readVarint64()));
                        }
                        return;
                    }
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
                }
                do {
                    plist.addLong(readSInt64());
                    if (isAtEnd()) {
                        return;
                    }
                    prevPos2 = this.pos;
                    nextTag2 = readVarint32();
                } while (nextTag2 == this.tag);
                this.pos = prevPos2;
                return;
            }
            int tagWireType2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag);
            if (tagWireType2 != 0) {
                if (tagWireType2 == 2) {
                    int bytes2 = readVarint32();
                    int fieldEndPos2 = this.pos + bytes2;
                    while (this.pos < fieldEndPos2) {
                        target.add(java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(readVarint64())));
                    }
                    return;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
            do {
                target.add(java.lang.Long.valueOf(readSInt64()));
                if (isAtEnd()) {
                    return;
                }
                prevPos = this.pos;
                nextTag = readVarint32();
            } while (nextTag == this.tag);
            this.pos = prevPos;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.Reader
        public <K, V> void readMap(java.util.Map<K, V> target, com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            requireWireType(2);
            int size = readVarint32();
            requireBytes(size);
            int prevLimit = this.limit;
            int newLimit = this.pos + size;
            this.limit = newLimit;
            try {
                java.lang.Object field = metadata.defaultKey;
                java.lang.Object field2 = metadata.defaultValue;
                while (true) {
                    int number = getFieldNumber();
                    if (number != Integer.MAX_VALUE) {
                        if (number != 1) {
                            if (number == 2) {
                                field2 = readField(metadata.valueType, metadata.defaultValue.getClass(), extensionRegistry);
                            } else {
                                try {
                                    if (!skipField()) {
                                        throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException("Unable to parse map entry.");
                                    }
                                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.InvalidWireTypeException e) {
                                    if (!skipField()) {
                                        throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException("Unable to parse map entry.");
                                    }
                                }
                            }
                        } else {
                            field = readField(metadata.keyType, null, null);
                        }
                    } else {
                        target.put(field, field2);
                        return;
                    }
                }
            } finally {
                this.limit = prevLimit;
            }
        }

        private java.lang.Object readField(com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType, java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            switch (com.google.crypto.tink.shaded.protobuf.BinaryReader.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
                case 1:
                    return java.lang.Boolean.valueOf(readBool());
                case 2:
                    return readBytes();
                case 3:
                    return java.lang.Double.valueOf(readDouble());
                case 4:
                    return java.lang.Integer.valueOf(readEnum());
                case 5:
                    return java.lang.Integer.valueOf(readFixed32());
                case 6:
                    return java.lang.Long.valueOf(readFixed64());
                case 7:
                    return java.lang.Float.valueOf(readFloat());
                case 8:
                    return java.lang.Integer.valueOf(readInt32());
                case 9:
                    return java.lang.Long.valueOf(readInt64());
                case 10:
                    return readMessage(messageType, extensionRegistry);
                case 11:
                    return java.lang.Integer.valueOf(readSFixed32());
                case 12:
                    return java.lang.Long.valueOf(readSFixed64());
                case 13:
                    return java.lang.Integer.valueOf(readSInt32());
                case 14:
                    return java.lang.Long.valueOf(readSInt64());
                case 15:
                    return readStringRequireUtf8();
                case 16:
                    return java.lang.Integer.valueOf(readUInt32());
                case 17:
                    return java.lang.Long.valueOf(readUInt64());
                default:
                    throw new java.lang.RuntimeException("unsupported field type.");
            }
        }

        private int readVarint32() throws java.io.IOException {
            int i;
            int i2 = this.pos;
            int i3 = this.limit;
            if (i3 == this.pos) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.buffer;
            int i4 = i2 + 1;
            int x = bArr[i2];
            if (x >= 0) {
                this.pos = i4;
                return x;
            }
            if (i3 - i4 < 9) {
                return (int) readVarint64SlowPath();
            }
            int i5 = i4 + 1;
            int x2 = (bArr[i4] << 7) ^ x;
            if (x2 < 0) {
                i = x2 ^ (-128);
            } else {
                int x3 = i5 + 1;
                int x4 = (bArr[i5] << 14) ^ x2;
                if (x4 >= 0) {
                    i = x4 ^ 16256;
                    i5 = x3;
                } else {
                    i5 = x3 + 1;
                    int x5 = (bArr[x3] << 21) ^ x4;
                    if (x5 < 0) {
                        i = (-2080896) ^ x5;
                    } else {
                        int i6 = i5 + 1;
                        int y = bArr[i5];
                        int x6 = (x5 ^ (y << 28)) ^ 266354560;
                        if (y < 0) {
                            int i7 = i6 + 1;
                            if (bArr[i6] < 0) {
                                i6 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i6 + 1;
                                    if (bArr[i6] < 0) {
                                        i6 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            i7 = i6 + 1;
                                            if (bArr[i6] < 0) {
                                                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
                                            }
                                        }
                                    }
                                }
                                i5 = i6;
                                i = x6;
                            }
                            i = x6;
                            i5 = i7;
                        } else {
                            i5 = i6;
                            i = x6;
                        }
                    }
                }
            }
            this.pos = i5;
            return i;
        }

        public long readVarint64() throws java.io.IOException {
            long x;
            int i = this.pos;
            int i2 = this.limit;
            if (i2 == i) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] buffer = this.buffer;
            int i3 = i + 1;
            int y = buffer[i];
            if (y >= 0) {
                this.pos = i3;
                return y;
            }
            if (i2 - i3 < 9) {
                return readVarint64SlowPath();
            }
            int i4 = i3 + 1;
            int y2 = (buffer[i3] << 7) ^ y;
            if (y2 < 0) {
                x = y2 ^ (-128);
            } else {
                int i5 = i4 + 1;
                int y3 = (buffer[i4] << 14) ^ y2;
                if (y3 >= 0) {
                    x = y3 ^ 16256;
                    i4 = i5;
                } else {
                    i4 = i5 + 1;
                    int y4 = (buffer[i5] << 21) ^ y3;
                    if (y4 < 0) {
                        x = (-2080896) ^ y4;
                    } else {
                        long x2 = y4;
                        int i6 = i4 + 1;
                        long x3 = x2 ^ (buffer[i4] << 28);
                        if (x3 >= 0) {
                            x = 266354560 ^ x3;
                            i4 = i6;
                        } else {
                            i4 = i6 + 1;
                            long x4 = (buffer[i6] << 35) ^ x3;
                            if (x4 < 0) {
                                x = (-34093383808L) ^ x4;
                            } else {
                                int i7 = i4 + 1;
                                long x5 = (buffer[i4] << 42) ^ x4;
                                if (x5 >= 0) {
                                    x = 4363953127296L ^ x5;
                                    i4 = i7;
                                } else {
                                    i4 = i7 + 1;
                                    long x6 = (buffer[i7] << 49) ^ x5;
                                    if (x6 < 0) {
                                        x = (-558586000294016L) ^ x6;
                                    } else {
                                        int i8 = i4 + 1;
                                        x = ((buffer[i4] << 56) ^ x6) ^ 71499008037633920L;
                                        if (x >= 0) {
                                            i4 = i8;
                                        } else {
                                            i4 = i8 + 1;
                                            if (buffer[i8] < 0) {
                                                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.pos = i4;
            return x;
        }

        private long readVarint64SlowPath() throws java.io.IOException {
            long result = 0;
            for (int shift = 0; shift < 64; shift += 7) {
                byte b = readByte();
                result |= (b & com.google.common.base.Ascii.DEL) << shift;
                if ((b & com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    return result;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private byte readByte() throws java.io.IOException {
            int i = this.pos;
            if (i == this.limit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.buffer;
            this.pos = i + 1;
            return bArr[i];
        }

        private int readLittleEndian32() throws java.io.IOException {
            requireBytes(4);
            return readLittleEndian32_NoCheck();
        }

        private long readLittleEndian64() throws java.io.IOException {
            requireBytes(8);
            return readLittleEndian64_NoCheck();
        }

        private int readLittleEndian32_NoCheck() {
            int p = this.pos;
            byte[] buffer = this.buffer;
            this.pos = p + 4;
            return (buffer[p] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((buffer[p + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((buffer[p + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((buffer[p + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
        }

        private long readLittleEndian64_NoCheck() {
            int p = this.pos;
            byte[] buffer = this.buffer;
            this.pos = p + 8;
            return (buffer[p] & 255) | ((buffer[p + 1] & 255) << 8) | ((buffer[p + 2] & 255) << 16) | ((buffer[p + 3] & 255) << 24) | ((buffer[p + 4] & 255) << 32) | ((buffer[p + 5] & 255) << 40) | ((buffer[p + 6] & 255) << 48) | ((255 & buffer[p + 7]) << 56);
        }

        private void skipVarint() throws java.io.IOException {
            if (this.limit - this.pos >= 10) {
                byte[] buffer = this.buffer;
                int p = this.pos;
                int i = 0;
                while (i < 10) {
                    int p2 = p + 1;
                    if (buffer[p] < 0) {
                        i++;
                        p = p2;
                    } else {
                        this.pos = p2;
                        return;
                    }
                }
            }
            skipVarintSlowPath();
        }

        private void skipVarintSlowPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                if (readByte() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipBytes(final int size) throws java.io.IOException {
            requireBytes(size);
            this.pos += size;
        }

        private void skipGroup() throws java.io.IOException {
            int prevEndGroupTag = this.endGroupTag;
            this.endGroupTag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(this.tag), 4);
            while (getFieldNumber() != Integer.MAX_VALUE && skipField()) {
            }
            if (this.tag != this.endGroupTag) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
            }
            this.endGroupTag = prevEndGroupTag;
        }

        private void requireBytes(int size) throws java.io.IOException {
            if (size < 0 || size > this.limit - this.pos) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void requireWireType(int requiredWireType) throws java.io.IOException {
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(this.tag) != requiredWireType) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
        }

        private void verifyPackedFixed64Length(int bytes) throws java.io.IOException {
            requireBytes(bytes);
            if ((bytes & 7) != 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
            }
        }

        private void verifyPackedFixed32Length(int bytes) throws java.io.IOException {
            requireBytes(bytes);
            if ((bytes & 3) != 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
            }
        }

        private void requirePosition(int expectedPosition) throws java.io.IOException {
            if (this.pos != expectedPosition) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.BinaryReader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 10;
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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
        }
    }
}
