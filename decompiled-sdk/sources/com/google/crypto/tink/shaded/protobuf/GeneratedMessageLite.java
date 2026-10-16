package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class GeneratedMessageLite<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite<MessageType, BuilderType> {
    private static java.util.Map<java.lang.Object, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<?, ?>> defaultInstanceMap = new java.util.concurrent.ConcurrentHashMap();
    protected com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance();
    protected int memoizedSerializedSize = -1;

    public interface ExtendableMessageOrBuilder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension);

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension, int index);

        <Type> int getExtensionCount(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension);

        <Type> boolean hasExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension);
    }

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected abstract java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1);

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public final com.google.crypto.tink.shaded.protobuf.Parser<MessageType> getParserForType() {
        return (com.google.crypto.tink.shaded.protobuf.Parser) dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
    }

    public java.lang.String toString() {
        return com.google.crypto.tink.shaded.protobuf.MessageLiteToString.toString(this, super.toString());
    }

    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        this.memoizedHashCode = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this).hashCode(this);
        return this.memoizedHashCode;
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        return com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this).equals(this, (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) other);
    }

    private final void ensureUnknownFieldsInitialized() {
        if (this.unknownFields == com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.newInstance();
        }
    }

    protected boolean parseUnknownField(int tag, com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag) == 4) {
            return false;
        }
        ensureUnknownFieldsInitialized();
        return this.unknownFields.mergeFieldFrom(tag, input);
    }

    protected void mergeVarintField(int tag, int value) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeVarintField(tag, value);
    }

    protected void mergeLengthDelimitedField(int fieldNumber, com.google.crypto.tink.shaded.protobuf.ByteString value) {
        ensureUnknownFieldsInitialized();
        this.unknownFields.mergeLengthDelimitedField(fieldNumber, value);
    }

    protected void makeImmutable() {
        com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this).makeImmutable(this);
    }

    protected final <MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
    }

    protected final <MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder) messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        return isInitialized(this, java.lang.Boolean.TRUE.booleanValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public final BuilderType toBuilder() {
        BuilderType buildertype = (BuilderType) dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
        buildertype.mergeFrom(this);
        return buildertype;
    }

    protected java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0) {
        return dynamicMethod(method, arg0, null);
    }

    protected java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method) {
        return dynamicMethod(method, null, null);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    void setMemoizedSerializedSize(int size) {
        this.memoizedSerializedSize = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this).writeTo(this, com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter.forCodedOutput(output));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this).getSerializedSize(this);
        }
        return this.memoizedSerializedSize;
    }

    java.lang.Object buildMessageInfo() throws java.lang.Exception {
        return dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<?, ?>> T getDefaultInstance(java.lang.Class<T> cls) throws java.lang.ClassNotFoundException {
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (java.lang.ClassNotFoundException e) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (generatedMessageLite == null) {
            generatedMessageLite = (T) ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.allocateInstance(cls)).getDefaultInstanceForType();
            if (generatedMessageLite == null) {
                throw new java.lang.IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<?, ?>> void registerDefaultInstance(java.lang.Class<T> clazz, T defaultInstance) {
        defaultInstanceMap.put(clazz, defaultInstance);
    }

    protected static java.lang.Object newMessageInfo(com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance, java.lang.String info, java.lang.Object[] objects) {
        return new com.google.crypto.tink.shaded.protobuf.RawMessageInfo(defaultInstance, info, objects);
    }

    protected final void mergeUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields) {
        this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.mutableCopyOf(this.unknownFields, unknownFields);
    }

    public static abstract class Builder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder<MessageType, BuilderType> {
        private final MessageType defaultInstance;
        protected MessageType instance;
        protected boolean isBuilt = false;

        protected Builder(MessageType defaultInstance) {
            this.defaultInstance = defaultInstance;
            this.instance = (MessageType) defaultInstance.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        protected final void copyOnWrite() {
            if (this.isBuilt) {
                copyOnWriteInternal();
                this.isBuilt = false;
            }
        }

        protected void copyOnWriteInternal() {
            MessageType messagetype = (MessageType) this.instance.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
            mergeFromInstance(messagetype, this.instance);
            this.instance = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.isInitialized(this.instance, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final BuilderType clear() {
            this.instance = (MessageType) this.instance.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BuilderType mo0clone() {
            com.google.crypto.tink.proto.AesCtrHmacStreamingParams.Builder builder = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            builder.mergeFrom((com.google.crypto.tink.proto.AesCtrHmacStreamingParams.Builder) buildPartial());
            return builder;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public MessageType buildPartial() {
            if (this.isBuilt) {
                return this.instance;
            }
            this.instance.makeImmutable();
            this.isBuilt = true;
            return this.instance;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (!messagetype.isInitialized()) {
                throw newUninitializedMessageException(messagetype);
            }
            return messagetype;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public BuilderType internalMergeFrom(MessageType messagetype) {
            return (BuilderType) mergeFrom((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType>) messagetype);
        }

        public BuilderType mergeFrom(MessageType message) {
            copyOnWrite();
            mergeFromInstance(this.instance, message);
            return this;
        }

        private void mergeFromInstance(MessageType dest, MessageType src) {
            com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) dest).mergeFrom(dest, src);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public MessageType getDefaultInstanceForType() {
            return this.defaultInstance;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            copyOnWrite();
            try {
                com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this.instance).mergeFrom(this.instance, input, offset, offset + length, new com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers(extensionRegistry));
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (java.lang.IndexOutOfBoundsException e3) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(byte[] bArr, int i, int i2) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) mergeFrom(bArr, i, i2, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            copyOnWrite();
            try {
                com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this.instance).mergeFrom(this.instance, com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader.forCodedInput(input), extensionRegistry);
                return this;
            } catch (java.lang.RuntimeException e) {
                if (e.getCause() instanceof java.io.IOException) {
                    throw ((java.io.IOException) e.getCause());
                }
                throw e;
            }
        }
    }

    public static abstract class ExtendableMessage<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<MessageType, BuilderType> implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet();

        protected final void mergeExtensionFields(final MessageType other) {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m1clone();
            }
            this.extensions.mergeFrom(other.extensions);
        }

        protected <MessageType extends com.google.crypto.tink.shaded.protobuf.MessageLite> boolean parseUnknownField(MessageType defaultInstance, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
            int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
            return parseExtension(input, extensionRegistry, extensionRegistry.findLiteExtensionByNumber(defaultInstance, fieldNumber), tag, fieldNumber);
        }

        private boolean parseExtension(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension, int tag, int fieldNumber) throws java.io.IOException {
            java.lang.Object value;
            com.google.crypto.tink.shaded.protobuf.MessageLite existingValue;
            int wireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            boolean unknown = false;
            boolean packed = false;
            if (extension == null) {
                unknown = true;
            } else if (wireType == com.google.crypto.tink.shaded.protobuf.FieldSet.getWireFormatForFieldType(extension.descriptor.getLiteType(), false)) {
                packed = false;
            } else if (extension.descriptor.isRepeated && extension.descriptor.type.isPackable() && wireType == com.google.crypto.tink.shaded.protobuf.FieldSet.getWireFormatForFieldType(extension.descriptor.getLiteType(), true)) {
                packed = true;
            } else {
                unknown = true;
            }
            if (unknown) {
                return parseUnknownField(tag, input);
            }
            ensureExtensionsAreMutable();
            if (packed) {
                int length = input.readRawVarint32();
                int limit = input.pushLimit(length);
                if (extension.descriptor.getLiteType() == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM) {
                    while (input.getBytesUntilLimit() > 0) {
                        java.lang.Object value2 = extension.descriptor.getEnumType().findValueByNumber(input.readEnum());
                        if (value2 == null) {
                            return true;
                        }
                        this.extensions.addRepeatedField(extension.descriptor, extension.singularToFieldSetType(value2));
                    }
                } else {
                    while (input.getBytesUntilLimit() > 0) {
                        java.lang.Object value3 = com.google.crypto.tink.shaded.protobuf.FieldSet.readPrimitiveField(input, extension.descriptor.getLiteType(), false);
                        this.extensions.addRepeatedField(extension.descriptor, value3);
                    }
                }
                input.popLimit(limit);
            } else {
                int i = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[extension.descriptor.getLiteJavaType().ordinal()];
                if (i == 1) {
                    com.google.crypto.tink.shaded.protobuf.MessageLite.Builder subBuilder = null;
                    if (!extension.descriptor.isRepeated() && (existingValue = (com.google.crypto.tink.shaded.protobuf.MessageLite) this.extensions.getField(extension.descriptor)) != null) {
                        subBuilder = existingValue.toBuilder();
                    }
                    if (subBuilder == null) {
                        subBuilder = extension.getMessageDefaultInstance().newBuilderForType();
                    }
                    if (extension.descriptor.getLiteType() == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP) {
                        input.readGroup(extension.getNumber(), subBuilder, extensionRegistry);
                    } else {
                        input.readMessage(subBuilder, extensionRegistry);
                    }
                    java.lang.Object value4 = subBuilder.build();
                    value = value4;
                } else if (i == 2) {
                    int rawValue = input.readEnum();
                    java.lang.Object value5 = extension.descriptor.getEnumType().findValueByNumber(rawValue);
                    if (value5 == null) {
                        mergeVarintField(fieldNumber, rawValue);
                        return true;
                    }
                    value = value5;
                } else {
                    value = com.google.crypto.tink.shaded.protobuf.FieldSet.readPrimitiveField(input, extension.descriptor.getLiteType(), false);
                }
                if (extension.descriptor.isRepeated()) {
                    this.extensions.addRepeatedField(extension.descriptor, extension.singularToFieldSetType(value));
                } else {
                    this.extensions.setField(extension.descriptor, extension.singularToFieldSetType(value));
                }
            }
            return true;
        }

        protected <MessageType extends com.google.crypto.tink.shaded.protobuf.MessageLite> boolean parseUnknownFieldAsMessageSet(MessageType defaultInstance, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
            if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_ITEM_TAG) {
                mergeMessageSetExtensionFromCodedStream(defaultInstance, input, extensionRegistry);
                return true;
            }
            int wireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (wireType == 2) {
                return parseUnknownField(defaultInstance, input, extensionRegistry, tag);
            }
            return input.skipField(tag);
        }

        private <MessageType extends com.google.crypto.tink.shaded.protobuf.MessageLite> void mergeMessageSetExtensionFromCodedStream(MessageType defaultInstance, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int typeId = 0;
            com.google.crypto.tink.shaded.protobuf.ByteString rawBytes = null;
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension = null;
            while (true) {
                int tag = input.readTag();
                if (tag == 0) {
                    break;
                }
                if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                    typeId = input.readUInt32();
                    if (typeId != 0) {
                        extension = extensionRegistry.findLiteExtensionByNumber(defaultInstance, typeId);
                    }
                } else if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                    if (typeId != 0 && extension != null) {
                        eagerlyMergeMessageSetExtension(input, extension, extensionRegistry, typeId);
                        rawBytes = null;
                    } else {
                        rawBytes = input.readBytes();
                    }
                } else if (!input.skipField(tag)) {
                    break;
                }
            }
            input.checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_ITEM_END_TAG);
            if (rawBytes != null && typeId != 0) {
                if (extension != null) {
                    mergeMessageSetExtensionFromBytes(rawBytes, extensionRegistry, extension);
                } else if (rawBytes != null) {
                    mergeLengthDelimitedField(typeId, rawBytes);
                }
            }
        }

        private void eagerlyMergeMessageSetExtension(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int typeId) throws java.io.IOException {
            int tag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(typeId, 2);
            parseExtension(input, extensionRegistry, extension, tag, typeId);
        }

        private void mergeMessageSetExtensionFromBytes(com.google.crypto.tink.shaded.protobuf.ByteString rawBytes, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.MessageLite.Builder subBuilder = null;
            com.google.crypto.tink.shaded.protobuf.MessageLite existingValue = (com.google.crypto.tink.shaded.protobuf.MessageLite) this.extensions.getField(extension.descriptor);
            if (existingValue != null) {
                subBuilder = existingValue.toBuilder();
            }
            if (subBuilder == null) {
                subBuilder = extension.getMessageDefaultInstance().newBuilderForType();
            }
            subBuilder.mergeFrom(rawBytes, extensionRegistry);
            com.google.crypto.tink.shaded.protobuf.MessageLite value = subBuilder.build();
            ensureExtensionsAreMutable().setField(extension.descriptor, extension.singularToFieldSetType(value));
        }

        com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> ensureExtensionsAreMutable() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m1clone();
            }
            return this.extensions;
        }

        private void verifyExtensionContainingType(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> extension) {
            if (extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new java.lang.IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> generatedExtensionCheckIsLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(generatedExtensionCheckIsLite);
            return this.extensions.hasField(generatedExtensionCheckIsLite.descriptor);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, java.util.List<Type>> extensionLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            return this.extensions.getRepeatedFieldCount(extensionLite.descriptor);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> generatedExtensionCheckIsLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(generatedExtensionCheckIsLite);
            java.lang.Object field = this.extensions.getField(generatedExtensionCheckIsLite.descriptor);
            if (field == null) {
                return generatedExtensionCheckIsLite.defaultValue;
            }
            return (Type) generatedExtensionCheckIsLite.fromFieldSetType(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> generatedExtensionCheckIsLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extensionLite);
            verifyExtensionContainingType(generatedExtensionCheckIsLite);
            return (Type) generatedExtensionCheckIsLite.singularFromFieldSetType(this.extensions.getRepeatedField(generatedExtensionCheckIsLite.descriptor, i));
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        protected class ExtensionWriter {
            private final java.util.Iterator<java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object>> iter;
            private final boolean messageSetWireFormat;
            private java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object> next;

            /* synthetic */ ExtensionWriter(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage x0, boolean x1, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.AnonymousClass1 x2) {
                this(x1);
            }

            private ExtensionWriter(boolean messageSetWireFormat) {
                java.util.Iterator it = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage.this.extensions.iterator();
                this.iter = it;
                if (it.hasNext()) {
                    this.next = (java.util.Map.Entry) it.next();
                }
                this.messageSetWireFormat = messageSetWireFormat;
            }

            public void writeUntil(final int end, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
                while (true) {
                    java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object> entry = this.next;
                    if (entry != null && entry.getKey().getNumber() < end) {
                        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor extension = this.next.getKey();
                        if (this.messageSetWireFormat && extension.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE && !extension.isRepeated()) {
                            output.writeMessageSetExtension(extension.getNumber(), (com.google.crypto.tink.shaded.protobuf.MessageLite) this.next.getValue());
                        } else {
                            com.google.crypto.tink.shaded.protobuf.FieldSet.writeField(extension, this.next.getValue(), output);
                        }
                        if (this.iter.hasNext()) {
                            this.next = this.iter.next();
                        } else {
                            this.next = null;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>.ExtensionWriter newExtensionWriter() {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter(this, false, null);
        }

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>.ExtensionWriter newMessageSetExtensionWriter() {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter(this, true, null);
        }

        protected int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.getMessageSetSerializedSize();
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<MessageType, BuilderType> implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder<MessageType, BuilderType> {
        protected ExtendableBuilder(MessageType defaultInstance) {
            super(defaultInstance);
        }

        void internalSetExtensionSet(com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions) {
            copyOnWrite();
            ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions = extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder
        protected void copyOnWriteInternal() {
            super.copyOnWriteInternal();
            ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions = ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions.m1clone();
        }

        private com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> ensureExtensionsAreMutable() {
            com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions = ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions;
            if (extensions.isImmutable()) {
                com.google.crypto.tink.shaded.protobuf.FieldSet fieldSetClone = extensions.m1clone();
                ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions = fieldSetClone;
                return fieldSetClone;
            }
            return extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final MessageType buildPartial() {
            if (this.isBuilt) {
                return (MessageType) this.instance;
            }
            ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).extensions.makeImmutable();
            return (MessageType) super.buildPartial();
        }

        private void verifyExtensionContainingType(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> extension) {
            if (extension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new java.lang.IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension) {
            return ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).hasExtension(extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension) {
            return ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).getExtensionCount(extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            return (Type) ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).getExtension(extensionLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i) {
            return (Type) ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) this.instance).getExtension(extensionLite, i);
        }

        public final <Type> BuilderType setExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension, final Type value) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> generatedExtensionCheckIsLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(generatedExtensionCheckIsLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setField(generatedExtensionCheckIsLite.descriptor, generatedExtensionCheckIsLite.toFieldSetType(value));
            return this;
        }

        public final <Type> BuilderType setExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension, final int index, final Type value) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, java.util.List<Type>> extensionLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().setRepeatedField(extensionLite.descriptor, index, extensionLite.singularToFieldSetType(value));
            return this;
        }

        public final <Type> BuilderType addExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension, final Type value) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, java.util.List<Type>> extensionLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().addRepeatedField(extensionLite.descriptor, extensionLite.singularToFieldSetType(value));
            return this;
        }

        public final BuilderType clearExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, ?> extension) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, ?> extensionLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.checkIsLite(extension);
            verifyExtensionContainingType(extensionLite);
            copyOnWrite();
            ensureExtensionsAreMutable().clearField(extensionLite.descriptor);
            return this;
        }
    }

    public static <ContainingType extends com.google.crypto.tink.shaded.protobuf.MessageLite, Type> com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<ContainingType, Type> newSingularGeneratedExtension(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final com.google.crypto.tink.shaded.protobuf.MessageLite messageDefaultInstance, final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<?> enumTypeMap, final int number, final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final java.lang.Class singularType) {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<>(containingTypeDefaultInstance, defaultValue, messageDefaultInstance, new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor(enumTypeMap, number, type, false, false), singularType);
    }

    public static <ContainingType extends com.google.crypto.tink.shaded.protobuf.MessageLite, Type> com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<ContainingType, Type> newRepeatedGeneratedExtension(final ContainingType containingTypeDefaultInstance, final com.google.crypto.tink.shaded.protobuf.MessageLite messageDefaultInstance, final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<?> enumTypeMap, final int number, final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final boolean isPacked, final java.lang.Class singularType) {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<>(containingTypeDefaultInstance, java.util.Collections.emptyList(), messageDefaultInstance, new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor(enumTypeMap, number, type, true, isPacked), singularType);
    }

    static final class ExtensionDescriptor implements com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor> {
        final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<?> enumTypeMap;
        final boolean isPacked;
        final boolean isRepeated;
        final int number;
        final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type;

        ExtensionDescriptor(final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<?> enumTypeMap, final int number, final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final boolean isRepeated, final boolean isPacked) {
            this.enumTypeMap = enumTypeMap;
            this.number = number;
            this.type = type;
            this.isRepeated = isRepeated;
            this.isPacked = isPacked;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.number;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType getLiteType() {
            return this.type;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType getLiteJavaType() {
            return this.type.getJavaType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.isRepeated;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            return this.isPacked;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<?> getEnumType() {
            return this.enumTypeMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.MessageLite.Builder internalMergeFrom(com.google.crypto.tink.shaded.protobuf.MessageLite.Builder to, com.google.crypto.tink.shaded.protobuf.MessageLite from) {
            return ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder) to).mergeFrom((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder) from);
        }

        @Override // java.lang.Comparable
        public int compareTo(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor other) {
            return this.number - other.number;
        }
    }

    static java.lang.reflect.Method getMethodOrDie(java.lang.Class clazz, java.lang.String name, java.lang.Class... params) {
        try {
            return clazz.getMethod(name, params);
        } catch (java.lang.NoSuchMethodException e) {
            throw new java.lang.RuntimeException("Generated message class \"" + clazz.getName() + "\" missing method \"" + name + "\".", e);
        }
    }

    static java.lang.Object invokeOrDie(java.lang.reflect.Method method, java.lang.Object object, java.lang.Object... params) {
        try {
            return method.invoke(object, params);
        } catch (java.lang.IllegalAccessException e) {
            throw new java.lang.RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (java.lang.reflect.InvocationTargetException e2) {
            java.lang.Throwable cause = e2.getCause();
            if (cause instanceof java.lang.RuntimeException) {
                throw ((java.lang.RuntimeException) cause);
            }
            if (cause instanceof java.lang.Error) {
                throw ((java.lang.Error) cause);
            }
            throw new java.lang.RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static class GeneratedExtension<ContainingType extends com.google.crypto.tink.shaded.protobuf.MessageLite, Type> extends com.google.crypto.tink.shaded.protobuf.ExtensionLite<ContainingType, Type> {
        final ContainingType containingTypeDefaultInstance;
        final Type defaultValue;
        final com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor descriptor;
        final com.google.crypto.tink.shaded.protobuf.MessageLite messageDefaultInstance;

        GeneratedExtension(final ContainingType containingTypeDefaultInstance, final Type defaultValue, final com.google.crypto.tink.shaded.protobuf.MessageLite messageDefaultInstance, final com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor descriptor, final java.lang.Class singularType) {
            if (containingTypeDefaultInstance == null) {
                throw new java.lang.IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (descriptor.getLiteType() == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE && messageDefaultInstance == null) {
                throw new java.lang.IllegalArgumentException("Null messageDefaultInstance");
            }
            this.containingTypeDefaultInstance = containingTypeDefaultInstance;
            this.defaultValue = defaultValue;
            this.messageDefaultInstance = messageDefaultInstance;
            this.descriptor = descriptor;
        }

        public ContainingType getContainingTypeDefaultInstance() {
            return this.containingTypeDefaultInstance;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public int getNumber() {
            return this.descriptor.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public com.google.crypto.tink.shaded.protobuf.MessageLite getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        java.lang.Object fromFieldSetType(final java.lang.Object value) {
            if (this.descriptor.isRepeated()) {
                if (this.descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM) {
                    java.util.List result = new java.util.ArrayList();
                    for (java.lang.Object element : (java.util.List) value) {
                        result.add(singularFromFieldSetType(element));
                    }
                    return result;
                }
                return value;
            }
            return singularFromFieldSetType(value);
        }

        java.lang.Object singularFromFieldSetType(final java.lang.Object value) {
            if (this.descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM) {
                return this.descriptor.enumTypeMap.findValueByNumber(((java.lang.Integer) value).intValue());
            }
            return value;
        }

        java.lang.Object toFieldSetType(final java.lang.Object value) {
            if (this.descriptor.isRepeated()) {
                if (this.descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM) {
                    java.util.List result = new java.util.ArrayList();
                    for (java.lang.Object element : (java.util.List) value) {
                        result.add(singularToFieldSetType(element));
                    }
                    return result;
                }
                return value;
            }
            return singularToFieldSetType(value);
        }

        java.lang.Object singularToFieldSetType(final java.lang.Object value) {
            if (this.descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM) {
                return java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) value).getNumber());
            }
            return value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType getLiteType() {
            return this.descriptor.getLiteType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public boolean isRepeated() {
            return this.descriptor.isRepeated;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public Type getDefaultValue() {
            return this.defaultValue;
        }
    }

    protected static final class SerializedForm implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final byte[] asBytes;
        private final java.lang.Class<?> messageClass;
        private final java.lang.String messageClassName;

        public static com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.SerializedForm of(com.google.crypto.tink.shaded.protobuf.MessageLite message) {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.SerializedForm(message);
        }

        SerializedForm(com.google.crypto.tink.shaded.protobuf.MessageLite regularForm) {
            java.lang.Class<?> cls = regularForm.getClass();
            this.messageClass = cls;
            this.messageClassName = cls.getName();
            this.asBytes = regularForm.toByteArray();
        }

        protected java.lang.Object readResolve() throws java.io.ObjectStreamException, java.lang.NoSuchFieldException {
            try {
                java.lang.Class<?> messageClass = resolveMessageClass();
                java.lang.reflect.Field defaultInstanceField = messageClass.getDeclaredField("DEFAULT_INSTANCE");
                defaultInstanceField.setAccessible(true);
                com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance = (com.google.crypto.tink.shaded.protobuf.MessageLite) defaultInstanceField.get(null);
                return defaultInstance.newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw new java.lang.RuntimeException("Unable to understand proto buffer", e);
            } catch (java.lang.ClassNotFoundException e2) {
                throw new java.lang.RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e2);
            } catch (java.lang.IllegalAccessException e3) {
                throw new java.lang.RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (java.lang.NoSuchFieldException e4) {
                return readResolveFallback();
            } catch (java.lang.SecurityException e5) {
                throw new java.lang.RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, e5);
            }
        }

        @java.lang.Deprecated
        private java.lang.Object readResolveFallback() throws java.io.ObjectStreamException, java.lang.NoSuchFieldException {
            try {
                java.lang.Class<?> messageClass = resolveMessageClass();
                java.lang.reflect.Field defaultInstanceField = messageClass.getDeclaredField("defaultInstance");
                defaultInstanceField.setAccessible(true);
                com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance = (com.google.crypto.tink.shaded.protobuf.MessageLite) defaultInstanceField.get(null);
                return defaultInstance.newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw new java.lang.RuntimeException("Unable to understand proto buffer", e);
            } catch (java.lang.ClassNotFoundException e2) {
                throw new java.lang.RuntimeException("Unable to find proto buffer class: " + this.messageClassName, e2);
            } catch (java.lang.IllegalAccessException e3) {
                throw new java.lang.RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (java.lang.NoSuchFieldException e4) {
                throw new java.lang.RuntimeException("Unable to find defaultInstance in " + this.messageClassName, e4);
            } catch (java.lang.SecurityException e5) {
                throw new java.lang.RuntimeException("Unable to call defaultInstance in " + this.messageClassName, e5);
            }
        }

        private java.lang.Class<?> resolveMessageClass() throws java.lang.ClassNotFoundException {
            java.lang.Class<?> cls = this.messageClass;
            return cls != null ? cls : java.lang.Class.forName(this.messageClassName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableBuilder<MessageType, BuilderType>, T> com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<MessageType, T> checkIsLite(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, T> extension) {
        if (!extension.isLite()) {
            throw new java.lang.IllegalArgumentException("Expected a lite extension.");
        }
        return (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension) extension;
    }

    protected static final <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> boolean isInitialized(T message, boolean shouldMemoize) {
        byte memoizedIsInitialized = ((java.lang.Byte) message.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (memoizedIsInitialized == 1) {
            return true;
        }
        if (memoizedIsInitialized == 0) {
            return false;
        }
        boolean isInitialized = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) message).isInitialized(message);
        if (shouldMemoize) {
            message.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, isInitialized ? message : null);
        }
        return isInitialized;
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.IntList emptyIntList() {
        return com.google.crypto.tink.shaded.protobuf.IntArrayList.emptyList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$IntList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.IntList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.IntList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.LongList emptyLongList() {
        return com.google.crypto.tink.shaded.protobuf.LongArrayList.emptyList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$LongList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.LongList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.LongList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.FloatList emptyFloatList() {
        return com.google.crypto.tink.shaded.protobuf.FloatArrayList.emptyList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$FloatList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.FloatList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.FloatList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList emptyDoubleList() {
        return com.google.crypto.tink.shaded.protobuf.DoubleArrayList.emptyList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$DoubleList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.DoubleList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList emptyBooleanList() {
        return com.google.crypto.tink.shaded.protobuf.BooleanArrayList.emptyList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$BooleanList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.BooleanList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static <E> com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> emptyProtobufList() {
        return com.google.crypto.tink.shaded.protobuf.ProtobufArrayList.emptyList();
    }

    protected static <E> com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static class DefaultInstanceBasedParser<T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> extends com.google.crypto.tink.shaded.protobuf.AbstractParser<T> {
        private final T defaultInstance;

        public DefaultInstanceBasedParser(T defaultInstance) {
            this.defaultInstance = defaultInstance;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public T parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (T) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parsePartialFrom(this.defaultInstance, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractParser, com.google.crypto.tink.shaded.protobuf.Parser
        public T parsePartialFrom(byte[] bArr, int i, int i2, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (T) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parsePartialFrom(this.defaultInstance, bArr, i, i2, extensionRegistryLite);
        }
    }

    static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T instance, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        T t = (T) instance.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            com.google.crypto.tink.shaded.protobuf.Schema schemaSchemaFor = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) t);
            schemaSchemaFor.mergeFrom(t, com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader.forCodedInput(input), extensionRegistry);
            schemaSchemaFor.makeImmutable(t);
            return t;
        } catch (java.io.IOException e) {
            if (e.getCause() instanceof com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) {
                throw ((com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) e.getCause());
            }
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(t);
        } catch (java.lang.RuntimeException e2) {
            if (e2.getCause() instanceof com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) {
                throw ((com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) e2.getCause());
            }
            throw e2;
        }
    }

    static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T instance, byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        T t = (T) instance.dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            com.google.crypto.tink.shaded.protobuf.Schema schemaSchemaFor = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) t);
            schemaSchemaFor.mergeFrom(t, input, offset, offset + length, new com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers(extensionRegistry));
            schemaSchemaFor.makeImmutable(t);
            if (t.memoizedHashCode != 0) {
                throw new java.lang.RuntimeException();
            }
            return t;
        } catch (java.io.IOException e) {
            if (e.getCause() instanceof com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) {
                throw ((com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException) e.getCause());
            }
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(t);
        } catch (java.lang.IndexOutOfBoundsException e2) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(t);
        }
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) parsePartialFrom(t, codedInputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    private static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T checkMessageInitialized(T message) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        if (message != null && !message.isInitialized()) {
            throw message.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(message);
        }
        return message;
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, java.nio.ByteBuffer byteBuffer, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t, com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(byteBuffer), extensionRegistryLite));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, java.nio.ByteBuffer byteBuffer) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) parseFrom(t, byteBuffer, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parseFrom(t, byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, com.google.crypto.tink.shaded.protobuf.ByteString byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, byteString, extensionRegistryLite));
    }

    private static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, com.google.crypto.tink.shaded.protobuf.ByteString byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        try {
            com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
            T t2 = (T) parsePartialFrom(t, codedInputStreamNewCodedInput, extensionRegistryLite);
            try {
                codedInputStreamNewCodedInput.checkLastTagWas(0);
                return t2;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(t2);
            }
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e2) {
            throw e2;
        }
    }

    private static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, byte[] bArr, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, extensionRegistryLite));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, byte[] bArr) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, byte[] bArr, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, extensionRegistryLite));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, java.io.InputStream inputStream) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(inputStream), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, java.io.InputStream inputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(inputStream), extensionRegistryLite));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) parseFrom(t, codedInputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseFrom(T t, com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialFrom(t, codedInputStream, extensionRegistryLite));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T t, java.io.InputStream inputStream) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry()));
    }

    protected static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T t, java.io.InputStream inputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, extensionRegistryLite));
    }

    private static <T extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<T, ?>> T parsePartialDelimitedFrom(T t, java.io.InputStream inputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws java.io.IOException {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStreamNewInstance = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(new com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.LimitedInputStream(inputStream, com.google.crypto.tink.shaded.protobuf.CodedInputStream.readRawVarint32(i, inputStream)));
            T t2 = (T) parsePartialFrom(t, codedInputStreamNewInstance, extensionRegistryLite);
            try {
                codedInputStreamNewInstance.checkLastTagWas(0);
                return t2;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(t2);
            }
        } catch (java.io.IOException e2) {
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2.getMessage());
        }
    }
}
