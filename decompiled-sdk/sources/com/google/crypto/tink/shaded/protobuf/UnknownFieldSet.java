package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class UnknownFieldSet implements com.google.crypto.tink.shaded.protobuf.MessageLite {
    private final java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> fields;
    private final java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> fieldsDescending;
    private static final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet defaultInstance = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet(java.util.Collections.emptyMap(), java.util.Collections.emptyMap());
    private static final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Parser PARSER = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Parser();

    private UnknownFieldSet() {
        this.fields = null;
        this.fieldsDescending = null;
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder newBuilder() {
        return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder.create();
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder newBuilder(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet copyFrom) {
        return newBuilder().mergeFrom(copyFrom);
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getDefaultInstance() {
        return defaultInstance;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getDefaultInstanceForType() {
        return defaultInstance;
    }

    UnknownFieldSet(final java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> fields, final java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> fieldsDescending) {
        this.fields = fields;
        this.fieldsDescending = fieldsDescending;
    }

    public boolean equals(final java.lang.Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof com.google.crypto.tink.shaded.protobuf.UnknownFieldSet) && this.fields.equals(((com.google.crypto.tink.shaded.protobuf.UnknownFieldSet) other).fields);
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    public java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> asMap() {
        return this.fields;
    }

    public boolean hasField(final int number) {
        return this.fields.containsKey(java.lang.Integer.valueOf(number));
    }

    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field getField(final int number) {
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field result = this.fields.get(java.lang.Integer.valueOf(number));
        return result == null ? com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.getDefaultInstance() : result;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : this.fields.entrySet()) {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field = entry.getValue();
            field.writeTo(entry.getKey().intValue(), output);
        }
    }

    public java.lang.String toString() {
        return com.google.crypto.tink.shaded.protobuf.TextFormat.printer().printToString(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public com.google.crypto.tink.shaded.protobuf.ByteString toByteString() {
        try {
            com.google.crypto.tink.shaded.protobuf.ByteString.CodedBuilder out = com.google.crypto.tink.shaded.protobuf.ByteString.newCodedBuilder(getSerializedSize());
            writeTo(out.getCodedOutput());
            return out.build();
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public byte[] toByteArray() {
        try {
            byte[] result = new byte[getSerializedSize()];
            com.google.crypto.tink.shaded.protobuf.CodedOutputStream output = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(result);
            writeTo(output);
            output.checkNoSpaceLeft();
            return result;
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(final java.io.OutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.CodedOutputStream codedOutput = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(output);
        writeTo(codedOutput);
        codedOutput.flush();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeDelimitedTo(java.io.OutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.CodedOutputStream codedOutput = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(output);
        codedOutput.writeRawVarint32(getSerializedSize());
        writeTo(codedOutput);
        codedOutput.flush();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int result = 0;
        for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : this.fields.entrySet()) {
            result += entry.getValue().getSerializedSize(entry.getKey().intValue());
        }
        return result;
    }

    public void writeAsMessageSetTo(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : this.fields.entrySet()) {
            entry.getValue().writeAsMessageSetExtensionTo(entry.getKey().intValue(), output);
        }
    }

    void writeTo(com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.DESCENDING) {
            for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : this.fieldsDescending.entrySet()) {
                entry.getValue().writeTo(entry.getKey().intValue(), writer);
            }
            return;
        }
        for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry2 : this.fields.entrySet()) {
            entry2.getValue().writeTo(entry2.getKey().intValue(), writer);
        }
    }

    void writeAsMessageSetTo(final com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.DESCENDING) {
            for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : this.fieldsDescending.entrySet()) {
                entry.getValue().writeAsMessageSetExtensionTo(entry.getKey().intValue(), writer);
            }
            return;
        }
        for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry2 : this.fields.entrySet()) {
            entry2.getValue().writeAsMessageSetExtensionTo(entry2.getKey().intValue(), writer);
        }
    }

    public int getSerializedSizeAsMessageSet() {
        int result = 0;
        for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : this.fields.entrySet()) {
            result += entry.getValue().getSerializedSizeAsMessageSetExtension(entry.getKey().intValue());
        }
        return result;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
        return true;
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet parseFrom(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return newBuilder().mergeFrom(input).build();
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet parseFrom(final com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return newBuilder().mergeFrom(data).build();
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet parseFrom(final byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return newBuilder().mergeFrom(data).build();
    }

    public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet parseFrom(final java.io.InputStream input) throws java.io.IOException {
        return newBuilder().mergeFrom(input).build();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder newBuilderForType() {
        return newBuilder();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder toBuilder() {
        return newBuilder().mergeFrom(this);
    }

    public static final class Builder implements com.google.crypto.tink.shaded.protobuf.MessageLite.Builder {
        private java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> fields;
        private com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder lastField;
        private int lastFieldNumber;

        private Builder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder create() {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder builder = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder();
            builder.reinitialize();
            return builder;
        }

        private com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder getFieldBuilder(final int number) {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder builder = this.lastField;
            if (builder != null) {
                int i = this.lastFieldNumber;
                if (number == i) {
                    return builder;
                }
                addField(i, builder.build());
            }
            if (number == 0) {
                return null;
            }
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field existing = this.fields.get(java.lang.Integer.valueOf(number));
            this.lastFieldNumber = number;
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder builderNewBuilder = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder();
            this.lastField = builderNewBuilder;
            if (existing != null) {
                builderNewBuilder.mergeFrom(existing);
            }
            return this.lastField;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet build() {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet result;
            getFieldBuilder(0);
            if (this.fields.isEmpty()) {
                result = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
            } else {
                java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> descendingFields = java.util.Collections.unmodifiableMap(((java.util.TreeMap) this.fields).descendingMap());
                result = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet(java.util.Collections.unmodifiableMap(this.fields), descendingFields);
            }
            this.fields = null;
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet buildPartial() {
            return build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder m2clone() {
            getFieldBuilder(0);
            java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> descendingFields = java.util.Collections.unmodifiableMap(((java.util.TreeMap) this.fields).descendingMap());
            return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder().mergeFrom(new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet(this.fields, descendingFields));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
        }

        private void reinitialize() {
            this.fields = java.util.Collections.emptyMap();
            this.lastFieldNumber = 0;
            this.lastField = null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder clear() {
            reinitialize();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder clearField(final int number) {
            if (number == 0) {
                throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
            }
            if (this.lastField != null && this.lastFieldNumber == number) {
                this.lastField = null;
                this.lastFieldNumber = 0;
            }
            if (this.fields.containsKey(java.lang.Integer.valueOf(number))) {
                this.fields.remove(java.lang.Integer.valueOf(number));
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet other) {
            if (other != com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance()) {
                for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : other.fields.entrySet()) {
                    mergeField(entry.getKey().intValue(), entry.getValue());
                }
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeField(final int number, final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field) {
            if (number == 0) {
                throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
            }
            if (hasField(number)) {
                getFieldBuilder(number).mergeFrom(field);
            } else {
                addField(number, field);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeVarintField(final int number, final int value) {
            if (number == 0) {
                throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
            }
            getFieldBuilder(number).addVarint(value);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeLengthDelimitedField(final int number, final com.google.crypto.tink.shaded.protobuf.ByteString value) {
            if (number == 0) {
                throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
            }
            getFieldBuilder(number).addLengthDelimited(value);
            return this;
        }

        public boolean hasField(final int number) {
            if (number != 0) {
                return number == this.lastFieldNumber || this.fields.containsKey(java.lang.Integer.valueOf(number));
            }
            throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
        }

        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder addField(final int number, final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field) {
            if (number == 0) {
                throw new java.lang.IllegalArgumentException("Zero is not a valid field number.");
            }
            if (this.lastField != null && this.lastFieldNumber == number) {
                this.lastField = null;
                this.lastFieldNumber = 0;
            }
            if (this.fields.isEmpty()) {
                this.fields = new java.util.TreeMap();
            }
            this.fields.put(java.lang.Integer.valueOf(number), field);
            return this;
        }

        public java.util.Map<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> asMap() {
            getFieldBuilder(0);
            return java.util.Collections.unmodifiableMap(this.fields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            int tag;
            do {
                tag = input.readTag();
                if (tag == 0) {
                    break;
                }
            } while (mergeFieldFrom(tag, input));
            return this;
        }

        public boolean mergeFieldFrom(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            int number = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                getFieldBuilder(number).addVarint(input.readInt64());
                return true;
            }
            if (tagWireType == 1) {
                getFieldBuilder(number).addFixed64(input.readFixed64());
                return true;
            }
            if (tagWireType == 2) {
                getFieldBuilder(number).addLengthDelimited(input.readBytes());
                return true;
            }
            if (tagWireType == 3) {
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder subBuilder = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
                input.readGroup(number, subBuilder, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.getEmptyRegistry());
                getFieldBuilder(number).addGroup(subBuilder.build());
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                getFieldBuilder(number).addFixed32(input.readFixed32());
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(final com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = data.newCodedInput();
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(final byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(data);
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException("Reading from a byte array threw an IOException (should never happen).", e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(final java.io.InputStream input) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInput = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(input);
            mergeFrom(codedInput);
            codedInput.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            int firstByte = input.read();
            if (firstByte == -1) {
                return false;
            }
            int size = com.google.crypto.tink.shaded.protobuf.CodedInputStream.readRawVarint32(firstByte, input);
            java.io.InputStream limitedInput = new com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.LimitedInputStream(input, size);
            mergeFrom(limitedInput);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return mergeDelimitedFrom(input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return mergeFrom(input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return mergeFrom(data);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(byte[] data, int off, int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(data, off, len);
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException("Reading from a byte array threw an IOException (should never happen).", e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return mergeFrom(data);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(byte[] data, int off, int len, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return mergeFrom(data, off, len);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return mergeFrom(input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.MessageLite m) {
            if (m instanceof com.google.crypto.tink.shaded.protobuf.UnknownFieldSet) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.UnknownFieldSet) m);
            }
            throw new java.lang.IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return true;
        }
    }

    public static final class Field {
        private static final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field fieldDefaultInstance = newBuilder().build();
        private java.util.List<java.lang.Integer> fixed32;
        private java.util.List<java.lang.Long> fixed64;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.UnknownFieldSet> group;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> lengthDelimited;
        private java.util.List<java.lang.Long> varint;

        private Field() {
        }

        public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder newBuilder() {
            return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder.create();
        }

        public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder newBuilder(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field copyFrom) {
            return newBuilder().mergeFrom(copyFrom);
        }

        public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field getDefaultInstance() {
            return fieldDefaultInstance;
        }

        public java.util.List<java.lang.Long> getVarintList() {
            return this.varint;
        }

        public java.util.List<java.lang.Integer> getFixed32List() {
            return this.fixed32;
        }

        public java.util.List<java.lang.Long> getFixed64List() {
            return this.fixed64;
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> getLengthDelimitedList() {
            return this.lengthDelimited;
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.UnknownFieldSet> getGroupList() {
            return this.group;
        }

        public boolean equals(final java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field)) {
                return false;
            }
            return java.util.Arrays.equals(getIdentityArray(), ((com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field) other).getIdentityArray());
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(getIdentityArray());
        }

        private java.lang.Object[] getIdentityArray() {
            return new java.lang.Object[]{this.varint, this.fixed32, this.fixed64, this.lengthDelimited, this.group};
        }

        public com.google.crypto.tink.shaded.protobuf.ByteString toByteString(int fieldNumber) {
            try {
                com.google.crypto.tink.shaded.protobuf.ByteString.CodedBuilder out = com.google.crypto.tink.shaded.protobuf.ByteString.newCodedBuilder(getSerializedSize(fieldNumber));
                writeTo(fieldNumber, out.getCodedOutput());
                return out.build();
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException("Serializing to a ByteString should never fail with an IOException", e);
            }
        }

        public void writeTo(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            java.util.Iterator<java.lang.Long> it = this.varint.iterator();
            while (it.hasNext()) {
                long value = it.next().longValue();
                output.writeUInt64(fieldNumber, value);
            }
            java.util.Iterator<java.lang.Integer> it2 = this.fixed32.iterator();
            while (it2.hasNext()) {
                int value2 = it2.next().intValue();
                output.writeFixed32(fieldNumber, value2);
            }
            java.util.Iterator<java.lang.Long> it3 = this.fixed64.iterator();
            while (it3.hasNext()) {
                long value3 = it3.next().longValue();
                output.writeFixed64(fieldNumber, value3);
            }
            for (com.google.crypto.tink.shaded.protobuf.ByteString value4 : this.lengthDelimited) {
                output.writeBytes(fieldNumber, value4);
            }
            for (com.google.crypto.tink.shaded.protobuf.UnknownFieldSet value5 : this.group) {
                output.writeGroup(fieldNumber, value5);
            }
        }

        public int getSerializedSize(final int fieldNumber) {
            int result = 0;
            java.util.Iterator<java.lang.Long> it = this.varint.iterator();
            while (it.hasNext()) {
                long value = it.next().longValue();
                result += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(fieldNumber, value);
            }
            java.util.Iterator<java.lang.Integer> it2 = this.fixed32.iterator();
            while (it2.hasNext()) {
                int value2 = it2.next().intValue();
                result += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32Size(fieldNumber, value2);
            }
            java.util.Iterator<java.lang.Long> it3 = this.fixed64.iterator();
            while (it3.hasNext()) {
                long value3 = it3.next().longValue();
                result += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64Size(fieldNumber, value3);
            }
            for (com.google.crypto.tink.shaded.protobuf.ByteString value4 : this.lengthDelimited) {
                result += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(fieldNumber, value4);
            }
            for (com.google.crypto.tink.shaded.protobuf.UnknownFieldSet value5 : this.group) {
                result += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeGroupSize(fieldNumber, value5);
            }
            return result;
        }

        public void writeAsMessageSetExtensionTo(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            for (com.google.crypto.tink.shaded.protobuf.ByteString value : this.lengthDelimited) {
                output.writeRawMessageSetExtension(fieldNumber, value);
            }
        }

        void writeTo(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
            writer.writeInt64List(fieldNumber, this.varint, false);
            writer.writeFixed32List(fieldNumber, this.fixed32, false);
            writer.writeFixed64List(fieldNumber, this.fixed64, false);
            writer.writeBytesList(fieldNumber, this.lengthDelimited);
            if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.ASCENDING) {
                for (int i = 0; i < this.group.size(); i++) {
                    writer.writeStartGroup(fieldNumber);
                    this.group.get(i).writeTo(writer);
                    writer.writeEndGroup(fieldNumber);
                }
                return;
            }
            for (int i2 = this.group.size() - 1; i2 >= 0; i2--) {
                writer.writeEndGroup(fieldNumber);
                this.group.get(i2).writeTo(writer);
                writer.writeStartGroup(fieldNumber);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void writeAsMessageSetExtensionTo(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
            if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.DESCENDING) {
                java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> list = this.lengthDelimited;
                java.util.ListIterator<com.google.crypto.tink.shaded.protobuf.ByteString> iter = list.listIterator(list.size());
                while (iter.hasPrevious()) {
                    writer.writeMessageSetItem(fieldNumber, iter.previous());
                }
                return;
            }
            for (com.google.crypto.tink.shaded.protobuf.ByteString value : this.lengthDelimited) {
                writer.writeMessageSetItem(fieldNumber, value);
            }
        }

        public int getSerializedSizeAsMessageSetExtension(final int fieldNumber) {
            int result = 0;
            for (com.google.crypto.tink.shaded.protobuf.ByteString value : this.lengthDelimited) {
                result += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeRawMessageSetExtensionSize(fieldNumber, value);
            }
            return result;
        }

        public static final class Builder {
            private com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field result;

            private Builder() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder create() {
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder builder = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder();
                builder.result = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field();
                return builder;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field build() {
                if (this.result.varint == null) {
                    this.result.varint = java.util.Collections.emptyList();
                } else {
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field = this.result;
                    field.varint = java.util.Collections.unmodifiableList(field.varint);
                }
                if (this.result.fixed32 == null) {
                    this.result.fixed32 = java.util.Collections.emptyList();
                } else {
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field2 = this.result;
                    field2.fixed32 = java.util.Collections.unmodifiableList(field2.fixed32);
                }
                if (this.result.fixed64 == null) {
                    this.result.fixed64 = java.util.Collections.emptyList();
                } else {
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field3 = this.result;
                    field3.fixed64 = java.util.Collections.unmodifiableList(field3.fixed64);
                }
                if (this.result.lengthDelimited == null) {
                    this.result.lengthDelimited = java.util.Collections.emptyList();
                } else {
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field4 = this.result;
                    field4.lengthDelimited = java.util.Collections.unmodifiableList(field4.lengthDelimited);
                }
                if (this.result.group == null) {
                    this.result.group = java.util.Collections.emptyList();
                } else {
                    com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field5 = this.result;
                    field5.group = java.util.Collections.unmodifiableList(field5.group);
                }
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field returnMe = this.result;
                this.result = null;
                return returnMe;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder clear() {
                this.result = new com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder mergeFrom(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field other) {
                if (!other.varint.isEmpty()) {
                    if (this.result.varint == null) {
                        this.result.varint = new java.util.ArrayList();
                    }
                    this.result.varint.addAll(other.varint);
                }
                if (!other.fixed32.isEmpty()) {
                    if (this.result.fixed32 == null) {
                        this.result.fixed32 = new java.util.ArrayList();
                    }
                    this.result.fixed32.addAll(other.fixed32);
                }
                if (!other.fixed64.isEmpty()) {
                    if (this.result.fixed64 == null) {
                        this.result.fixed64 = new java.util.ArrayList();
                    }
                    this.result.fixed64.addAll(other.fixed64);
                }
                if (!other.lengthDelimited.isEmpty()) {
                    if (this.result.lengthDelimited == null) {
                        this.result.lengthDelimited = new java.util.ArrayList();
                    }
                    this.result.lengthDelimited.addAll(other.lengthDelimited);
                }
                if (!other.group.isEmpty()) {
                    if (this.result.group == null) {
                        this.result.group = new java.util.ArrayList();
                    }
                    this.result.group.addAll(other.group);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder addVarint(final long value) {
                if (this.result.varint == null) {
                    this.result.varint = new java.util.ArrayList();
                }
                this.result.varint.add(java.lang.Long.valueOf(value));
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder addFixed32(final int value) {
                if (this.result.fixed32 == null) {
                    this.result.fixed32 = new java.util.ArrayList();
                }
                this.result.fixed32.add(java.lang.Integer.valueOf(value));
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder addFixed64(final long value) {
                if (this.result.fixed64 == null) {
                    this.result.fixed64 = new java.util.ArrayList();
                }
                this.result.fixed64.add(java.lang.Long.valueOf(value));
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder addLengthDelimited(final com.google.crypto.tink.shaded.protobuf.ByteString value) {
                if (this.result.lengthDelimited == null) {
                    this.result.lengthDelimited = new java.util.ArrayList();
                }
                this.result.lengthDelimited.add(value);
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.Builder addGroup(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet value) {
                if (this.result.group == null) {
                    this.result.group = new java.util.ArrayList();
                }
                this.result.group.add(value);
                return this;
            }
        }
    }

    public static final class Parser extends com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.UnknownFieldSet> {
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder builder = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
            try {
                builder.mergeFrom(input);
                return builder.buildPartial();
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(builder.buildPartial());
            } catch (java.io.IOException e2) {
                throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(builder.buildPartial());
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Parser getParserForType() {
        return PARSER;
    }
}
