package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class UnknownFieldSetLite {
    private static final com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite(0, new int[0], new java.lang.Object[0], false);
    private static final int MIN_CAPACITY = 8;
    private int count;
    private boolean isMutable;
    private int memoizedSerializedSize;
    private java.lang.Object[] objects;
    private int[] tags;

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    static com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite newInstance() {
        return new com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite();
    }

    static com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite mutableCopyOf(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite first, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite second) {
        int count = first.count + second.count;
        int[] tags = java.util.Arrays.copyOf(first.tags, count);
        java.lang.System.arraycopy(second.tags, 0, tags, first.count, second.count);
        java.lang.Object[] objects = java.util.Arrays.copyOf(first.objects, count);
        java.lang.System.arraycopy(second.objects, 0, objects, first.count, second.count);
        return new com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite(count, tags, objects, true);
    }

    private UnknownFieldSetLite() {
        this(0, new int[8], new java.lang.Object[8], true);
    }

    private UnknownFieldSetLite(int count, int[] tags, java.lang.Object[] objects, boolean isMutable) {
        this.memoizedSerializedSize = -1;
        this.count = count;
        this.tags = tags;
        this.objects = objects;
        this.isMutable = isMutable;
    }

    public void makeImmutable() {
        this.isMutable = false;
    }

    void checkMutable() {
        if (!this.isMutable) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.count; i++) {
            int tag = this.tags[i];
            int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                output.writeUInt64(fieldNumber, ((java.lang.Long) this.objects[i]).longValue());
            } else if (tagWireType == 1) {
                output.writeFixed64(fieldNumber, ((java.lang.Long) this.objects[i]).longValue());
            } else if (tagWireType == 2) {
                output.writeBytes(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) this.objects[i]);
            } else if (tagWireType == 3) {
                output.writeTag(fieldNumber, 3);
                ((com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) this.objects[i]).writeTo(output);
                output.writeTag(fieldNumber, 4);
            } else if (tagWireType == 5) {
                output.writeFixed32(fieldNumber, ((java.lang.Integer) this.objects[i]).intValue());
            } else {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public void writeAsMessageSetTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.count; i++) {
            int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(this.tags[i]);
            output.writeRawMessageSetExtension(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) this.objects[i]);
        }
    }

    void writeAsMessageSetTo(com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.DESCENDING) {
            for (int i = this.count - 1; i >= 0; i--) {
                int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(this.tags[i]);
                writer.writeMessageSetItem(fieldNumber, this.objects[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.count; i2++) {
            int fieldNumber2 = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(this.tags[i2]);
            writer.writeMessageSetItem(fieldNumber2, this.objects[i2]);
        }
    }

    public void writeTo(com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        if (this.count == 0) {
            return;
        }
        if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.ASCENDING) {
            for (int i = 0; i < this.count; i++) {
                writeField(this.tags[i], this.objects[i], writer);
            }
            return;
        }
        for (int i2 = this.count - 1; i2 >= 0; i2--) {
            writeField(this.tags[i2], this.objects[i2], writer);
        }
    }

    private static void writeField(int tag, java.lang.Object object, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
        int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            writer.writeInt64(fieldNumber, ((java.lang.Long) object).longValue());
            return;
        }
        if (tagWireType == 1) {
            writer.writeFixed64(fieldNumber, ((java.lang.Long) object).longValue());
            return;
        }
        if (tagWireType == 2) {
            writer.writeBytes(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) object);
            return;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                writer.writeFixed32(fieldNumber, ((java.lang.Integer) object).intValue());
                return;
            }
            throw new java.lang.RuntimeException(com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType());
        }
        if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.ASCENDING) {
            writer.writeStartGroup(fieldNumber);
            ((com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) object).writeTo(writer);
            writer.writeEndGroup(fieldNumber);
        } else {
            writer.writeEndGroup(fieldNumber);
            ((com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) object).writeTo(writer);
            writer.writeStartGroup(fieldNumber);
        }
    }

    public int getSerializedSizeAsMessageSet() {
        int size = this.memoizedSerializedSize;
        if (size != -1) {
            return size;
        }
        int size2 = 0;
        for (int i = 0; i < this.count; i++) {
            int tag = this.tags[i];
            int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeRawMessageSetExtensionSize(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) this.objects[i]);
        }
        this.memoizedSerializedSize = size2;
        return size2;
    }

    public int getSerializedSize() {
        int iComputeUInt64Size;
        int size = this.memoizedSerializedSize;
        if (size != -1) {
            return size;
        }
        int size2 = 0;
        for (int i = 0; i < this.count; i++) {
            int tag = this.tags[i];
            int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                iComputeUInt64Size = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(fieldNumber, ((java.lang.Long) this.objects[i]).longValue());
            } else if (tagWireType == 1) {
                iComputeUInt64Size = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64Size(fieldNumber, ((java.lang.Long) this.objects[i]).longValue());
            } else if (tagWireType == 2) {
                iComputeUInt64Size = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) this.objects[i]);
            } else if (tagWireType == 3) {
                iComputeUInt64Size = (com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(fieldNumber) * 2) + ((com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) this.objects[i]).getSerializedSize();
            } else if (tagWireType == 5) {
                iComputeUInt64Size = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32Size(fieldNumber, ((java.lang.Integer) this.objects[i]).intValue());
            } else {
                throw new java.lang.IllegalStateException(com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType());
            }
            size2 += iComputeUInt64Size;
        }
        this.memoizedSerializedSize = size2;
        return size2;
    }

    private static boolean tagsEquals(int[] tags1, int[] tags2, int count) {
        for (int i = 0; i < count; i++) {
            if (tags1[i] != tags2[i]) {
                return false;
            }
        }
        return true;
    }

    private static boolean objectsEquals(java.lang.Object[] objects1, java.lang.Object[] objects2, int count) {
        for (int i = 0; i < count; i++) {
            if (!objects1[i].equals(objects2[i])) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite other = (com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) obj;
        int i = this.count;
        if (i == other.count && tagsEquals(this.tags, other.tags, i) && objectsEquals(this.objects, other.objects, this.count)) {
            return true;
        }
        return false;
    }

    private static int hashCode(int[] tags, int count) {
        int hashCode = 17;
        for (int i = 0; i < count; i++) {
            hashCode = (hashCode * 31) + tags[i];
        }
        return hashCode;
    }

    private static int hashCode(java.lang.Object[] objects, int count) {
        int hashCode = 17;
        for (int i = 0; i < count; i++) {
            hashCode = (hashCode * 31) + objects[i].hashCode();
        }
        return hashCode;
    }

    public int hashCode() {
        int i = this.count;
        int hashCode = (17 * 31) + i;
        return (((hashCode * 31) + hashCode(this.tags, i)) * 31) + hashCode(this.objects, this.count);
    }

    final void printWithIndent(java.lang.StringBuilder buffer, int indent) {
        for (int i = 0; i < this.count; i++) {
            int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(this.tags[i]);
            com.google.crypto.tink.shaded.protobuf.MessageLiteToString.printField(buffer, indent, java.lang.String.valueOf(fieldNumber), this.objects[i]);
        }
    }

    void storeField(int tag, java.lang.Object value) {
        checkMutable();
        ensureCapacity();
        int[] iArr = this.tags;
        int i = this.count;
        iArr[i] = tag;
        this.objects[i] = value;
        this.count = i + 1;
    }

    private void ensureCapacity() {
        int i = this.count;
        int[] iArr = this.tags;
        if (i == iArr.length) {
            int increment = i < 4 ? 8 : i >> 1;
            int newLength = i + increment;
            this.tags = java.util.Arrays.copyOf(iArr, newLength);
            this.objects = java.util.Arrays.copyOf(this.objects, newLength);
        }
    }

    boolean mergeFieldFrom(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        checkMutable();
        int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
        int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            storeField(tag, java.lang.Long.valueOf(input.readInt64()));
            return true;
        }
        if (tagWireType == 1) {
            storeField(tag, java.lang.Long.valueOf(input.readFixed64()));
            return true;
        }
        if (tagWireType == 2) {
            storeField(tag, input.readBytes());
            return true;
        }
        if (tagWireType == 3) {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite subFieldSet = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite();
            subFieldSet.mergeFrom(input);
            input.checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            storeField(tag, subFieldSet);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType == 5) {
            storeField(tag, java.lang.Integer.valueOf(input.readFixed32()));
            return true;
        }
        throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
    }

    com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite mergeVarintField(int fieldNumber, int value) {
        checkMutable();
        if (fieldNumber == 0) {
            throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
        }
        storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 0), java.lang.Long.valueOf(value));
        return this;
    }

    com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite mergeLengthDelimitedField(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkMutable();
        if (fieldNumber == 0) {
            throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
        }
        storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 2), value);
        return this;
    }

    private com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite mergeFrom(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        int tag;
        do {
            tag = input.readTag();
            if (tag == 0) {
                break;
            }
        } while (mergeFieldFrom(tag, input));
        return this;
    }
}
