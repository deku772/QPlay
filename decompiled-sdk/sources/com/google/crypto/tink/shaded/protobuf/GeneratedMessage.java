package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class GeneratedMessage extends com.google.crypto.tink.shaded.protobuf.AbstractMessage implements java.io.Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields;

    protected interface BuilderParent extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent {
    }

    public interface ExtendableMessageOrBuilder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage> extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        com.google.crypto.tink.shaded.protobuf.Message getDefaultInstanceForType();

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension);

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, int index);

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension);

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension, int index);

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> extension);

        <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> extension, int index);

        <Type> int getExtensionCount(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension);

        <Type> int getExtensionCount(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extension);

        <Type> int getExtensionCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> extension);

        <Type> boolean hasExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension);

        <Type> boolean hasExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extension);

        <Type> boolean hasExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> extension);
    }

    interface ExtensionDescriptorRetriever {
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getDescriptor();
    }

    protected abstract com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable();

    protected abstract com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent parent);

    protected GeneratedMessage() {
        this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
    }

    protected GeneratedMessage(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder<?> builder) {
        this.unknownFields = builder.getUnknownFields();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> getParserForType() {
        throw new java.lang.UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    static void enableAlwaysUseFieldBuildersForTesting() {
        alwaysUseFieldBuilders = true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
        return internalGetFieldAccessorTable().descriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFieldsMutable(boolean r9) {
        /*
            r8 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            com.google.crypto.tink.shaded.protobuf.GeneratedMessage$FieldAccessorTable r1 = r8.internalGetFieldAccessorTable()
            com.google.crypto.tink.shaded.protobuf.Descriptors$Descriptor r1 = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.access$000(r1)
            java.util.List r2 = r1.getFields()
            r3 = 0
        L12:
            int r4 = r2.size()
            if (r3 >= r4) goto L70
            java.lang.Object r4 = r2.get(r3)
            com.google.crypto.tink.shaded.protobuf.Descriptors$FieldDescriptor r4 = (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) r4
            com.google.crypto.tink.shaded.protobuf.Descriptors$OneofDescriptor r5 = r4.getContainingOneof()
            if (r5 == 0) goto L37
            int r6 = r5.getFieldCount()
            int r6 = r6 + (-1)
            int r3 = r3 + r6
            boolean r6 = r8.hasOneof(r5)
            if (r6 != 0) goto L32
            goto L6d
        L32:
            com.google.crypto.tink.shaded.protobuf.Descriptors$FieldDescriptor r4 = r8.getOneofFieldDescriptor(r5)
            goto L54
        L37:
            boolean r6 = r4.isRepeated()
            if (r6 == 0) goto L4d
            java.lang.Object r6 = r8.getField(r4)
            java.util.List r6 = (java.util.List) r6
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L6d
            r0.put(r4, r6)
            goto L6d
        L4d:
            boolean r6 = r8.hasField(r4)
            if (r6 != 0) goto L54
            goto L6d
        L54:
            if (r9 == 0) goto L66
            com.google.crypto.tink.shaded.protobuf.Descriptors$FieldDescriptor$JavaType r6 = r4.getJavaType()
            com.google.crypto.tink.shaded.protobuf.Descriptors$FieldDescriptor$JavaType r7 = com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.STRING
            if (r6 != r7) goto L66
            java.lang.Object r6 = r8.getFieldRaw(r4)
            r0.put(r4, r6)
            goto L6d
        L66:
            java.lang.Object r6 = r8.getField(r4)
            r0.put(r4, r6)
        L6d:
            int r3 = r3 + 1
            goto L12
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getAllFieldsMutable(boolean):java.util.Map");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
        for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : getDescriptorForType().getFields()) {
            if (field.isRequired() && !hasField(field)) {
                return false;
            }
            if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (field.isRepeated()) {
                    java.util.List<com.google.crypto.tink.shaded.protobuf.Message> messageList = (java.util.List) getField(field);
                    for (com.google.crypto.tink.shaded.protobuf.Message element : messageList) {
                        if (!element.isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(field) && !((com.google.crypto.tink.shaded.protobuf.Message) getField(field)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
        return java.util.Collections.unmodifiableMap(getAllFieldsMutable(false));
    }

    java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFieldsRaw() {
        return java.util.Collections.unmodifiableMap(getAllFieldsMutable(true));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public boolean hasOneof(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        return internalGetFieldAccessorTable().getOneof(oneof).has(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        return internalGetFieldAccessorTable().getOneof(oneof).get(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public boolean hasField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        return internalGetFieldAccessorTable().getField(field).has(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.Object getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        return internalGetFieldAccessorTable().getField(field).get(this);
    }

    java.lang.Object getFieldRaw(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        return internalGetFieldAccessorTable().getField(field).getRaw(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        return internalGetFieldAccessorTable().getField(field).getRepeatedCount(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.Object getRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
        return internalGetFieldAccessorTable().getField(field).getRepeated(this, index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        throw new java.lang.UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected boolean parseUnknownField(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
        return unknownFields.mergeFieldFrom(tag, input);
    }

    protected static <M extends com.google.crypto.tink.shaded.protobuf.Message> M parseWithIOException(com.google.crypto.tink.shaded.protobuf.Parser<M> parser, java.io.InputStream input) throws java.io.IOException {
        try {
            return parser.parseFrom(input);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    protected static <M extends com.google.crypto.tink.shaded.protobuf.Message> M parseWithIOException(com.google.crypto.tink.shaded.protobuf.Parser<M> parser, java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensions) throws java.io.IOException {
        try {
            return parser.parseFrom(input, extensions);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    protected static <M extends com.google.crypto.tink.shaded.protobuf.Message> M parseWithIOException(com.google.crypto.tink.shaded.protobuf.Parser<M> parser, com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        try {
            return parser.parseFrom(input);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    protected static <M extends com.google.crypto.tink.shaded.protobuf.Message> M parseWithIOException(com.google.crypto.tink.shaded.protobuf.Parser<M> parser, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensions) throws java.io.IOException {
        try {
            return parser.parseFrom(input, extensions);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    protected static <M extends com.google.crypto.tink.shaded.protobuf.Message> M parseDelimitedWithIOException(com.google.crypto.tink.shaded.protobuf.Parser<M> parser, java.io.InputStream input) throws java.io.IOException {
        try {
            return parser.parseDelimitedFrom(input);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    protected static <M extends com.google.crypto.tink.shaded.protobuf.Message> M parseDelimitedWithIOException(com.google.crypto.tink.shaded.protobuf.Parser<M> parser, java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensions) throws java.io.IOException {
        try {
            return parser.parseDelimitedFrom(input, extensions);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.unwrapIOException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.MessageReflection.writeMessageTo(this, getAllFieldsRaw(), output, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        this.memoizedSize = com.google.crypto.tink.shaded.protobuf.MessageReflection.getSerializedSize(this, getAllFieldsRaw());
        return this.memoizedSize;
    }

    protected void makeExtensionsImmutable() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage
    protected com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForType(final com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent parent) {
        return newBuilderForType(new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent() { // from class: com.google.crypto.tink.shaded.protobuf.GeneratedMessage.1
            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent
            public void markDirty() {
                parent.markDirty();
            }
        });
    }

    public static abstract class Builder<BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder<BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder<BuilderType> {
        private com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent builderParent;
        private boolean isClean;
        private com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder<BuilderType>.BuilderParentImpl meAsParent;
        private com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields;

        protected abstract com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable();

        protected Builder() {
            this(null);
        }

        protected Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent builderParent) {
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
            this.builderParent = builderParent;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder
        void dispose() {
            this.builderParent = null;
        }

        protected void onBuilt() {
            if (this.builderParent != null) {
                markClean();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder
        protected void markClean() {
            this.isClean = true;
        }

        protected boolean isClean() {
            return this.isClean;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public BuilderType mo0clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.mergeFrom(buildPartial());
            return buildertype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clear() {
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return internalGetFieldAccessorTable().descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            return java.util.Collections.unmodifiableMap(getAllFieldsMutable());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFieldsMutable() {
            java.util.TreeMap<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = new java.util.TreeMap<>();
            com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = internalGetFieldAccessorTable().descriptor;
            java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fields = descriptor.getFields();
            int i = 0;
            while (i < fields.size()) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = fields.get(i);
                com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
                if (oneofDescriptor != null) {
                    i += oneofDescriptor.getFieldCount() - 1;
                    if (hasOneof(oneofDescriptor)) {
                        field = getOneofFieldDescriptor(oneofDescriptor);
                        result.put(field, getField(field));
                    }
                } else if (field.isRepeated()) {
                    java.util.List<?> value = (java.util.List) getField(field);
                    if (!value.isEmpty()) {
                        result.put(field, value);
                    }
                } else if (hasField(field)) {
                    result.put(field, getField(field));
                }
                i++;
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return internalGetFieldAccessorTable().getField(field).newBuilder();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getFieldBuilder(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return internalGetFieldAccessorTable().getField(field).getBuilder(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedFieldBuilder(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
            return internalGetFieldAccessorTable().getField(field).getRepeatedBuilder(this, index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasOneof(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return internalGetFieldAccessorTable().getOneof(oneof).has(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return internalGetFieldAccessorTable().getOneof(oneof).get(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return internalGetFieldAccessorTable().getField(field).has(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            java.lang.Object object = internalGetFieldAccessorTable().getField(field).get(this);
            if (field.isRepeated()) {
                return java.util.Collections.unmodifiableList((java.util.List) object);
            }
            return object;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType setField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            internalGetFieldAccessorTable().getField(field).set(this, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clearField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            internalGetFieldAccessorTable().getField(field).clear(this);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clearOneof(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            internalGetFieldAccessorTable().getOneof(oneof).clear(this);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return internalGetFieldAccessorTable().getField(field).getRepeatedCount(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
            return internalGetFieldAccessorTable().getField(field).getRepeated(this, index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType setRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index, final java.lang.Object value) {
            internalGetFieldAccessorTable().getField(field).setRepeated(this, index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType addRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            internalGetFieldAccessorTable().getField(field).addRepeated(this, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            this.unknownFields = unknownFields;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFields).build();
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : getDescriptorForType().getFields()) {
                if (field.isRequired() && !hasField(field)) {
                    return false;
                }
                if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    if (field.isRepeated()) {
                        java.util.List<com.google.crypto.tink.shaded.protobuf.Message> messageList = (java.util.List) getField(field);
                        for (com.google.crypto.tink.shaded.protobuf.Message element : messageList) {
                            if (!element.isInitialized()) {
                                return false;
                            }
                        }
                    } else if (hasField(field) && !((com.google.crypto.tink.shaded.protobuf.Message) getField(field)).isInitialized()) {
                        return false;
                    }
                }
            }
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        protected boolean parseUnknownField(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input, final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, final int tag) throws java.io.IOException {
            return unknownFields.mergeFieldFrom(tag, input);
        }

        private class BuilderParentImpl implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent {
            private BuilderParentImpl() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent
            public void markDirty() {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder.this.onChanged();
            }
        }

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent getParentForChildren() {
            if (this.meAsParent == null) {
                this.meAsParent = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder.BuilderParentImpl();
            }
            return this.meAsParent;
        }

        protected final void onChanged() {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent builderParent;
            if (this.isClean && (builderParent = this.builderParent) != null) {
                builderParent.markDirty();
                this.isClean = false;
            }
        }

        protected com.google.crypto.tink.shaded.protobuf.MapField internalGetMapField(int fieldNumber) {
            throw new java.lang.RuntimeException("No map fields found in " + getClass().getName());
        }

        protected com.google.crypto.tink.shaded.protobuf.MapField internalGetMutableMapField(int fieldNumber) {
            throw new java.lang.RuntimeException("No map fields found in " + getClass().getName());
        }
    }

    public static abstract class ExtendableMessage<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage> extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder<MessageType> {
        private static final long serialVersionUID = 1;
        private final com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions;

        protected ExtendableMessage() {
            this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.newFieldSet();
        }

        protected ExtendableMessage(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableBuilder<MessageType, ?> builder) {
            super(builder);
            this.extensions = builder.buildExtensions();
        }

        private void verifyExtensionContainingType(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension) {
            if (extension.getDescriptor().getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("Extension is for type \"" + extension.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + getDescriptorForType().getFullName() + "\".");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.hasField(extensionCheckNotLite.getDescriptor());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return this.extensions.getRepeatedFieldCount(descriptor);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extensionCheckNotLite.getDescriptor();
            java.lang.Object field = this.extensions.getField(descriptor);
            if (field == null) {
                if (descriptor.isRepeated()) {
                    return (Type) java.util.Collections.emptyList();
                }
                if (descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    return (Type) extensionCheckNotLite.getMessageDefaultInstance();
                }
                return (Type) extensionCheckNotLite.fromReflectionType(descriptor.getDefaultValue());
            }
            return (Type) extensionCheckNotLite.fromReflectionType(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            return (Type) extensionCheckNotLite.singularFromReflectionType(this.extensions.getRepeatedField(extensionCheckNotLite.getDescriptor(), i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> generatedExtension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension, i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> generatedExtension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension, i);
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage
        protected boolean parseUnknownField(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.mergeFieldFrom(input, unknownFields, extensionRegistry, getDescriptorForType(), new com.google.crypto.tink.shaded.protobuf.MessageReflection.ExtensionAdapter(this.extensions), tag);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage
        protected void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        protected class ExtensionWriter {
            private final java.util.Iterator<java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object>> iter;
            private final boolean messageSetWireFormat;
            private java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> next;

            private ExtensionWriter(final boolean messageSetWireFormat) {
                java.util.Iterator<java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object>> it = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage.this.extensions.iterator();
                this.iter = it;
                if (it.hasNext()) {
                    this.next = it.next();
                }
                this.messageSetWireFormat = messageSetWireFormat;
            }

            public void writeUntil(final int end, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
                while (true) {
                    java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry = this.next;
                    if (entry != null && entry.getKey().getNumber() < end) {
                        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = this.next.getKey();
                        if (this.messageSetWireFormat && descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE && !descriptor.isRepeated()) {
                            if (this.next instanceof com.google.crypto.tink.shaded.protobuf.LazyField.LazyEntry) {
                                output.writeRawMessageSetExtension(descriptor.getNumber(), ((com.google.crypto.tink.shaded.protobuf.LazyField.LazyEntry) this.next).getField().toByteString());
                            } else {
                                output.writeMessageSetExtension(descriptor.getNumber(), (com.google.crypto.tink.shaded.protobuf.Message) this.next.getValue());
                            }
                        } else {
                            com.google.crypto.tink.shaded.protobuf.FieldSet.writeField(descriptor, this.next.getValue(), output);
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

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter() {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage.ExtensionWriter(false);
        }

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage<MessageType>.ExtensionWriter newMessageSetExtensionWriter() {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage.ExtensionWriter(true);
        }

        protected int extensionsSerializedSize() {
            return this.extensions.getSerializedSize();
        }

        protected int extensionsSerializedSizeAsMessageSet() {
            return this.extensions.getMessageSetSerializedSize();
        }

        protected java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getExtensionFields() {
            return this.extensions.getAllFields();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = getAllFieldsMutable(false);
            result.putAll(getExtensionFields());
            return java.util.Collections.unmodifiableMap(result);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFieldsRaw() {
            java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = getAllFieldsMutable(false);
            result.putAll(getExtensionFields());
            return java.util.Collections.unmodifiableMap(result);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.hasField(field);
            }
            return super.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                java.lang.Object value = this.extensions.getField(field);
                if (value == null) {
                    if (field.isRepeated()) {
                        return java.util.Collections.emptyList();
                    }
                    if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        return com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(field.getMessageType());
                    }
                    return field.getDefaultValue();
                }
                return value;
            }
            return super.getField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.getRepeatedFieldCount(field);
            }
            return super.getRepeatedFieldCount(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.getRepeatedField(field, index);
            }
            return super.getRepeatedField(field, index);
        }

        private void verifyContainingType(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableBuilder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder<BuilderType> implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder<MessageType> {
        private com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions;

        protected ExtendableBuilder() {
            this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet();
        }

        protected ExtendableBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent parent) {
            super(parent);
            this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet();
        }

        void internalSetExtensionSet(com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions) {
            this.extensions = extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clear() {
            this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet();
            return (BuilderType) super.clear();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public BuilderType mo0clone() {
            return (BuilderType) super.mo0clone();
        }

        private void ensureExtensionsIsMutable() {
            if (this.extensions.isImmutable()) {
                this.extensions = this.extensions.m1clone();
            }
        }

        private void verifyExtensionContainingType(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension) {
            if (extension.getDescriptor().getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("Extension is for type \"" + extension.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + getDescriptorForType().getFullName() + "\".");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.hasField(extensionCheckNotLite.getDescriptor());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return this.extensions.getRepeatedFieldCount(descriptor);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extensionCheckNotLite.getDescriptor();
            java.lang.Object field = this.extensions.getField(descriptor);
            if (field == null) {
                if (descriptor.isRepeated()) {
                    return (Type) java.util.Collections.emptyList();
                }
                if (descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    return (Type) extensionCheckNotLite.getMessageDefaultInstance();
                }
                return (Type) extensionCheckNotLite.fromReflectionType(descriptor.getDefaultValue());
            }
            return (Type) extensionCheckNotLite.fromReflectionType(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            return (Type) extensionCheckNotLite.singularFromReflectionType(this.extensions.getRepeatedField(extensionCheckNotLite.getDescriptor(), i));
        }

        public final <Type> BuilderType setExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite, final Type value) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            ensureExtensionsIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extensionCheckNotLite.getDescriptor();
            this.extensions.setField(descriptor, extensionCheckNotLite.toReflectionType(value));
            onChanged();
            return this;
        }

        public final <Type> BuilderType setExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, final int index, final Type value) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            this.extensions.setRepeatedField(descriptor, index, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final <Type> BuilderType addExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, final Type value) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            this.extensions.addRepeatedField(descriptor, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final <Type> BuilderType clearExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, ?> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            this.extensions.clearField(extension.getDescriptor());
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> generatedExtension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension, i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> generatedExtension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension, i);
        }

        public final <Type> BuilderType setExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension, Type type) {
            return (BuilderType) setExtension(extension, (com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type>) type);
        }

        public <Type> BuilderType setExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> generatedExtension, Type type) {
            return (BuilderType) setExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type>>) generatedExtension, (com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type>) type);
        }

        public final <Type> BuilderType setExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, int i, Type type) {
            return (BuilderType) setExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<int>>) extension, i, (int) type);
        }

        public <Type> BuilderType setExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> generatedExtension, int i, Type type) {
            return (BuilderType) setExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<int>>) generatedExtension, i, (int) type);
        }

        public final <Type> BuilderType addExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, Type type) {
            return (BuilderType) addExtension(extension, (com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>>) type);
        }

        public <Type> BuilderType addExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> generatedExtension, Type type) {
            return (BuilderType) addExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>>>>) generatedExtension, (com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>>) type);
        }

        public final <Type> BuilderType clearExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension) {
            return (BuilderType) clearExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        public <Type> BuilderType clearExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, ?> generatedExtension) {
            return (BuilderType) clearExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension);
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> buildExtensions() {
            this.extensions.makeImmutable();
            return this.extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder
        protected boolean parseUnknownField(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input, final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, final int tag) throws java.io.IOException {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.mergeFieldFrom(input, unknownFields, extensionRegistry, getDescriptorForType(), new com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter(this), tag);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            java.util.Map allFieldsMutable = getAllFieldsMutable();
            allFieldsMutable.putAll(this.extensions.getAllFields());
            return java.util.Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                java.lang.Object value = this.extensions.getField(field);
                if (value == null) {
                    if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        return com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(field.getMessageType());
                    }
                    return field.getDefaultValue();
                }
                return value;
            }
            return super.getField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.getRepeatedFieldCount(field);
            }
            return super.getRepeatedFieldCount(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.getRepeatedField(field, index);
            }
            return super.getRepeatedField(field, index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.hasField(field);
            }
            return super.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType setField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            if (field.isExtension()) {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                this.extensions.setField(field, value);
                onChanged();
                return this;
            }
            return (BuilderType) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clearField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                this.extensions.clearField(field);
                onChanged();
                return this;
            }
            return (BuilderType) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType setRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index, final java.lang.Object value) {
            if (field.isExtension()) {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                this.extensions.setRepeatedField(field, index, value);
                onChanged();
                return this;
            }
            return (BuilderType) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType addRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            if (field.isExtension()) {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                this.extensions.addRepeatedField(field, value);
                onChanged();
                return this;
            }
            return (BuilderType) super.addRepeatedField(field, value);
        }

        protected final void mergeExtensionFields(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage other) {
            ensureExtensionsIsMutable();
            this.extensions.mergeFrom(other.extensions);
            onChanged();
        }

        private void verifyContainingType(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }
    }

    public static <ContainingType extends com.google.crypto.tink.shaded.protobuf.Message, Type> com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<ContainingType, Type> newMessageScopedGeneratedExtension(final com.google.crypto.tink.shaded.protobuf.Message scope, final int descriptorIndex, final java.lang.Class singularType, final com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<>(new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.CachedDescriptorRetriever() { // from class: com.google.crypto.tink.shaded.protobuf.GeneratedMessage.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.CachedDescriptorRetriever
            public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor loadDescriptor() {
                return scope.getDescriptorForType().getExtensions().get(descriptorIndex);
            }
        }, singularType, defaultInstance, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.IMMUTABLE);
    }

    public static <ContainingType extends com.google.crypto.tink.shaded.protobuf.Message, Type> com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<ContainingType, Type> newFileScopedGeneratedExtension(final java.lang.Class singularType, final com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<>(null, singularType, defaultInstance, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.IMMUTABLE);
    }

    private static abstract class CachedDescriptorRetriever implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever {
        private volatile com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor;

        protected abstract com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor loadDescriptor();

        private CachedDescriptorRetriever() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getDescriptor() {
            if (this.descriptor == null) {
                synchronized (this) {
                    if (this.descriptor == null) {
                        this.descriptor = loadDescriptor();
                    }
                }
            }
            return this.descriptor;
        }
    }

    public static <ContainingType extends com.google.crypto.tink.shaded.protobuf.Message, Type> com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<ContainingType, Type> newMessageScopedGeneratedExtension(final com.google.crypto.tink.shaded.protobuf.Message scope, final java.lang.String name, final java.lang.Class singularType, final com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<>(new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.CachedDescriptorRetriever() { // from class: com.google.crypto.tink.shaded.protobuf.GeneratedMessage.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.CachedDescriptorRetriever
            protected com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor loadDescriptor() {
                return scope.getDescriptorForType().findFieldByName(name);
            }
        }, singularType, defaultInstance, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.MUTABLE);
    }

    public static <ContainingType extends com.google.crypto.tink.shaded.protobuf.Message, Type> com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<ContainingType, Type> newFileScopedGeneratedExtension(final java.lang.Class singularType, final com.google.crypto.tink.shaded.protobuf.Message defaultInstance, final java.lang.String descriptorOuterClass, final java.lang.String extensionName) {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<>(new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.CachedDescriptorRetriever() { // from class: com.google.crypto.tink.shaded.protobuf.GeneratedMessage.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.CachedDescriptorRetriever
            protected com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor loadDescriptor() throws java.lang.ClassNotFoundException {
                try {
                    java.lang.Class clazz = singularType.getClassLoader().loadClass(descriptorOuterClass);
                    com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file = (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor) clazz.getField("descriptor").get(null);
                    return file.findExtensionByName(extensionName);
                } catch (java.lang.Exception e) {
                    throw new java.lang.RuntimeException("Cannot load descriptors: " + descriptorOuterClass + " is not a valid descriptor class name", e);
                }
            }
        }, singularType, defaultInstance, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.MUTABLE);
    }

    public static class GeneratedExtension<ContainingType extends com.google.crypto.tink.shaded.protobuf.Message, Type> extends com.google.crypto.tink.shaded.protobuf.Extension<ContainingType, Type> {
        private com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever descriptorRetriever;
        private final java.lang.reflect.Method enumGetValueDescriptor;
        private final java.lang.reflect.Method enumValueOf;
        private final com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType extensionType;
        private final com.google.crypto.tink.shaded.protobuf.Message messageDefaultInstance;
        private final java.lang.Class singularType;

        GeneratedExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever descriptorRetriever, java.lang.Class singularType, com.google.crypto.tink.shaded.protobuf.Message messageDefaultInstance, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType extensionType) {
            if (com.google.crypto.tink.shaded.protobuf.Message.class.isAssignableFrom(singularType) && !singularType.isInstance(messageDefaultInstance)) {
                throw new java.lang.IllegalArgumentException("Bad messageDefaultInstance for " + singularType.getName());
            }
            this.descriptorRetriever = descriptorRetriever;
            this.singularType = singularType;
            this.messageDefaultInstance = messageDefaultInstance;
            if (com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum.class.isAssignableFrom(singularType)) {
                this.enumValueOf = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(singularType, "valueOf", com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor.class);
                this.enumGetValueDescriptor = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(singularType, "getValueDescriptor", new java.lang.Class[0]);
            } else {
                this.enumValueOf = null;
                this.enumGetValueDescriptor = null;
            }
            this.extensionType = extensionType;
        }

        public void internalInit(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor) {
            if (this.descriptorRetriever != null) {
                throw new java.lang.IllegalStateException("Already initialized.");
            }
            this.descriptorRetriever = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever() { // from class: com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension.1
                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever
                public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getDescriptor() {
                    return descriptor;
                }
            };
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getDescriptor() {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtensionDescriptorRetriever extensionDescriptorRetriever = this.descriptorRetriever;
            if (extensionDescriptorRetriever == null) {
                throw new java.lang.IllegalStateException("getDescriptor() called before internalInit()");
            }
            return extensionDescriptorRetriever.getDescriptor();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension, com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public com.google.crypto.tink.shaded.protobuf.Message getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension
        protected com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType getExtensionType() {
            return this.extensionType;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension
        protected java.lang.Object fromReflectionType(final java.lang.Object value) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = getDescriptor();
            if (descriptor.isRepeated()) {
                if (descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE || descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                    java.util.List result = new java.util.ArrayList();
                    for (java.lang.Object element : (java.util.List) value) {
                        result.add(singularFromReflectionType(element));
                    }
                    return result;
                }
                return value;
            }
            return singularFromReflectionType(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension
        protected java.lang.Object singularFromReflectionType(final java.lang.Object value) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = getDescriptor();
            int i = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.AnonymousClass5.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[descriptor.getJavaType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.enumValueOf, null, (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value);
                }
                return value;
            }
            if (this.singularType.isInstance(value)) {
                return value;
            }
            return this.messageDefaultInstance.newBuilderForType().mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) value).build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension
        protected java.lang.Object toReflectionType(final java.lang.Object value) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = getDescriptor();
            if (descriptor.isRepeated()) {
                if (descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                    java.util.List result = new java.util.ArrayList();
                    for (java.lang.Object element : (java.util.List) value) {
                        result.add(singularToReflectionType(element));
                    }
                    return result;
                }
                return value;
            }
            return singularToReflectionType(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Extension
        protected java.lang.Object singularToReflectionType(final java.lang.Object value) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = getDescriptor();
            if (com.google.crypto.tink.shaded.protobuf.GeneratedMessage.AnonymousClass5.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[descriptor.getJavaType().ordinal()] == 2) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.enumGetValueDescriptor, value, new java.lang.Object[0]);
            }
            return value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public int getNumber() {
            return getDescriptor().getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType getLiteType() {
            return getDescriptor().getLiteType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public boolean isRepeated() {
            return getDescriptor().isRepeated();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
        public Type getDefaultValue() {
            if (isRepeated()) {
                return (Type) java.util.Collections.emptyList();
            }
            if (getDescriptor().getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                return (Type) this.messageDefaultInstance;
            }
            return (Type) singularFromReflectionType(getDescriptor().getDefaultValue());
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.GeneratedMessage$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Method getMethodOrDie(final java.lang.Class clazz, final java.lang.String name, final java.lang.Class... params) {
        try {
            return clazz.getMethod(name, params);
        } catch (java.lang.NoSuchMethodException e) {
            throw new java.lang.RuntimeException("Generated message class \"" + clazz.getName() + "\" missing method \"" + name + "\".", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.Object invokeOrDie(final java.lang.reflect.Method method, final java.lang.Object object, final java.lang.Object... params) {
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

    protected com.google.crypto.tink.shaded.protobuf.MapField internalGetMapField(int fieldNumber) {
        throw new java.lang.RuntimeException("No map fields found in " + getClass().getName());
    }

    public static final class FieldAccessorTable {
        private java.lang.String[] camelCaseNames;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor;
        private final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor[] fields;
        private volatile boolean initialized;
        private final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.OneofAccessor[] oneofs;

        private interface FieldAccessor {
            void addRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, java.lang.Object value);

            void clear(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder);

            java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder);

            java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message);

            com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder);

            java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder);

            java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message);

            java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index);

            java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, int index);

            com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index);

            int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder);

            int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message);

            java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index);

            java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, int index);

            boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder);

            boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message);

            com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder();

            void set(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, java.lang.Object value);

            void setRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index, java.lang.Object value);
        }

        public FieldAccessorTable(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final java.lang.String[] camelCaseNames, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
            this(descriptor, camelCaseNames);
            ensureFieldAccessorsInitialized(messageClass, builderClass);
        }

        public FieldAccessorTable(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final java.lang.String[] camelCaseNames) {
            this.descriptor = descriptor;
            this.camelCaseNames = camelCaseNames;
            this.fields = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor[descriptor.getFields().size()];
            this.oneofs = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.OneofAccessor[descriptor.getOneofs().size()];
            this.initialized = false;
        }

        private boolean isMapFieldEnabled(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return true;
        }

        public com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable ensureFieldAccessorsInitialized(java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
            java.lang.String containingOneofCamelCaseName;
            if (this.initialized) {
                return this;
            }
            synchronized (this) {
                if (this.initialized) {
                    return this;
                }
                int fieldsSize = this.fields.length;
                for (int i = 0; i < fieldsSize; i++) {
                    com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = this.descriptor.getFields().get(i);
                    if (field.getContainingOneof() == null) {
                        containingOneofCamelCaseName = null;
                    } else {
                        java.lang.String containingOneofCamelCaseName2 = this.camelCaseNames[field.getContainingOneof().getIndex() + fieldsSize];
                        containingOneofCamelCaseName = containingOneofCamelCaseName2;
                    }
                    if (field.isRepeated()) {
                        if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                            if (field.isMapField() && isMapFieldEnabled(field)) {
                                this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.MapFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                            } else {
                                this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedMessageFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                            }
                        } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                            this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedEnumFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                        } else {
                            this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                        }
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularMessageFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularEnumFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.STRING) {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularStringFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    } else {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    }
                }
                int oneofsSize = this.oneofs.length;
                for (int i2 = 0; i2 < oneofsSize; i2++) {
                    this.oneofs[i2] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.OneofAccessor(this.descriptor, this.camelCaseNames[i2 + fieldsSize], messageClass, builderClass);
                }
                this.initialized = true;
                this.camelCaseNames = null;
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != this.descriptor) {
                throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (field.isExtension()) {
                throw new java.lang.IllegalArgumentException("This type does not have extensions.");
            }
            return this.fields[field.getIndex()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.OneofAccessor getOneof(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            if (oneof.getContainingType() != this.descriptor) {
                throw new java.lang.IllegalArgumentException("OneofDescriptor does not match message type.");
            }
            return this.oneofs[oneof.getIndex()];
        }

        private static class OneofAccessor {
            private final java.lang.reflect.Method caseMethod;
            private final java.lang.reflect.Method caseMethodBuilder;
            private final java.lang.reflect.Method clearMethod;
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor;

            OneofAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
                this.descriptor = descriptor;
                this.caseMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName + "Case", new java.lang.Class[0]);
                this.caseMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Case", new java.lang.Class[0]);
                this.clearMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "clear" + camelCaseName, new java.lang.Class[0]);
            }

            public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.caseMethod, message, new java.lang.Object[0])).getNumber() != 0;
            }

            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.caseMethodBuilder, builder, new java.lang.Object[0])).getNumber() != 0;
            }

            public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                int fieldNumber = ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.caseMethod, message, new java.lang.Object[0])).getNumber();
                if (fieldNumber > 0) {
                    return this.descriptor.findFieldByNumber(fieldNumber);
                }
                return null;
            }

            public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                int fieldNumber = ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.caseMethodBuilder, builder, new java.lang.Object[0])).getNumber();
                if (fieldNumber > 0) {
                    return this.descriptor.findFieldByNumber(fieldNumber);
                }
                return null;
            }

            public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.clearMethod, builder, new java.lang.Object[0]);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean supportFieldPresence(com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file) {
            return file.getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2;
        }

        private static class SingularFieldAccessor implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor {
            protected final java.lang.reflect.Method caseMethod;
            protected final java.lang.reflect.Method caseMethodBuilder;
            protected final java.lang.reflect.Method clearMethod;
            protected final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field;
            protected final java.lang.reflect.Method getMethod;
            protected final java.lang.reflect.Method getMethodBuilder;
            protected final boolean hasHasMethod;
            protected final java.lang.reflect.Method hasMethod;
            protected final java.lang.reflect.Method hasMethodBuilder;
            protected final boolean isOneofField;
            protected final java.lang.reflect.Method setMethod;
            protected final java.lang.Class<?> type;

            SingularFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                java.lang.reflect.Method methodOrDie;
                this.field = descriptor;
                boolean z = descriptor.getContainingOneof() != null;
                this.isOneofField = z;
                boolean z2 = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.supportFieldPresence(descriptor.getFile()) || (!z && descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE);
                this.hasHasMethod = z2;
                java.lang.reflect.Method methodOrDie2 = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName, new java.lang.Class[0]);
                this.getMethod = methodOrDie2;
                this.getMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName, new java.lang.Class[0]);
                java.lang.Class<?> returnType = methodOrDie2.getReturnType();
                this.type = returnType;
                this.setMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "set" + camelCaseName, returnType);
                this.hasMethod = z2 ? com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "has" + camelCaseName, new java.lang.Class[0]) : null;
                this.hasMethodBuilder = z2 ? com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "has" + camelCaseName, new java.lang.Class[0]) : null;
                this.clearMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "clear" + camelCaseName, new java.lang.Class[0]);
                if (z) {
                    methodOrDie = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + containingOneofCamelCaseName + "Case", new java.lang.Class[0]);
                } else {
                    methodOrDie = null;
                }
                this.caseMethod = methodOrDie;
                this.caseMethodBuilder = z ? com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + containingOneofCamelCaseName + "Case", new java.lang.Class[0]) : null;
            }

            private int getOneofFieldNumber(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.caseMethod, message, new java.lang.Object[0])).getNumber();
            }

            private int getOneofFieldNumber(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.caseMethodBuilder, builder, new java.lang.Object[0])).getNumber();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getMethod, message, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getMethodBuilder, builder, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return get(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.setMethod, builder, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, final int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, final int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final int index, final java.lang.Object value) {
                throw new java.lang.UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                throw new java.lang.UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                if (this.hasHasMethod) {
                    return ((java.lang.Boolean) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.hasMethod, message, new java.lang.Object[0])).booleanValue();
                }
                if (this.isOneofField) {
                    return getOneofFieldNumber(message) == this.field.getNumber();
                }
                return !get(message).equals(this.field.getDefaultValue());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                if (this.hasHasMethod) {
                    return ((java.lang.Boolean) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.hasMethodBuilder, builder, new java.lang.Object[0])).booleanValue();
                }
                if (this.isOneofField) {
                    return getOneofFieldNumber(builder) == this.field.getNumber();
                }
                return !get(builder).equals(this.field.getDefaultValue());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.clearMethod, builder, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                throw new java.lang.UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
        }

        private static class RepeatedFieldAccessor implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor {
            protected final java.lang.reflect.Method addRepeatedMethod;
            protected final java.lang.reflect.Method clearMethod;
            protected final java.lang.reflect.Method getCountMethod;
            protected final java.lang.reflect.Method getCountMethodBuilder;
            protected final java.lang.reflect.Method getMethod;
            protected final java.lang.reflect.Method getMethodBuilder;
            protected final java.lang.reflect.Method getRepeatedMethod;
            protected final java.lang.reflect.Method getRepeatedMethodBuilder;
            protected final java.lang.reflect.Method setRepeatedMethod;
            protected final java.lang.Class type;

            RepeatedFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
                this.getMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName + "List", new java.lang.Class[0]);
                this.getMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "List", new java.lang.Class[0]);
                java.lang.reflect.Method methodOrDie = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName, java.lang.Integer.TYPE);
                this.getRepeatedMethod = methodOrDie;
                this.getRepeatedMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName, java.lang.Integer.TYPE);
                java.lang.Class<?> returnType = methodOrDie.getReturnType();
                this.type = returnType;
                this.setRepeatedMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "set" + camelCaseName, java.lang.Integer.TYPE, returnType);
                this.addRepeatedMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "add" + camelCaseName, returnType);
                this.getCountMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName + "Count", new java.lang.Class[0]);
                this.getCountMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Count", new java.lang.Class[0]);
                this.clearMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "clear" + camelCaseName, new java.lang.Class[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getMethod, message, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getMethodBuilder, builder, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return get(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                clear(builder);
                for (java.lang.Object element : (java.util.List) value) {
                    addRepeated(builder, element);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, final int index) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getRepeatedMethod, message, java.lang.Integer.valueOf(index));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getRepeatedMethodBuilder, builder, java.lang.Integer.valueOf(index));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, int index) {
                return getRepeated(message, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                return getRepeated(builder, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final int index, final java.lang.Object value) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.setRepeatedMethod, builder, java.lang.Integer.valueOf(index), value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.addRepeatedMethod, builder, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                throw new java.lang.UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                throw new java.lang.UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getCountMethod, message, new java.lang.Object[0])).intValue();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getCountMethodBuilder, builder, new java.lang.Object[0])).intValue();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.clearMethod, builder, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                throw new java.lang.UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
        }

        private static class MapFieldAccessor implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor {
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field;
            private final com.google.crypto.tink.shaded.protobuf.Message mapEntryMessageDefaultInstance;

            MapFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
                this.field = descriptor;
                java.lang.reflect.Method getDefaultInstanceMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "getDefaultInstance", new java.lang.Class[0]);
                com.google.crypto.tink.shaded.protobuf.MapField defaultMapField = getMapField((com.google.crypto.tink.shaded.protobuf.GeneratedMessage) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(getDefaultInstanceMethod, null, new java.lang.Object[0]));
                this.mapEntryMessageDefaultInstance = defaultMapField.getMapEntryMessageDefaultInstance();
            }

            private com.google.crypto.tink.shaded.protobuf.MapField<?, ?> getMapField(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return message.internalGetMapField(this.field.getNumber());
            }

            private com.google.crypto.tink.shaded.protobuf.MapField<?, ?> getMapField(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return builder.internalGetMapField(this.field.getNumber());
            }

            private com.google.crypto.tink.shaded.protobuf.MapField<?, ?> getMutableMapField(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return builder.internalGetMutableMapField(this.field.getNumber());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                java.util.List result = new java.util.ArrayList();
                for (int i = 0; i < getRepeatedCount(message); i++) {
                    result.add(getRepeated(message, i));
                }
                return java.util.Collections.unmodifiableList(result);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                java.util.List result = new java.util.ArrayList();
                for (int i = 0; i < getRepeatedCount(builder); i++) {
                    result.add(getRepeated(builder, i));
                }
                return java.util.Collections.unmodifiableList(result);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return get(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void set(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, java.lang.Object value) {
                clear(builder);
                for (java.lang.Object entry : (java.util.List) value) {
                    addRepeated(builder, entry);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, int index) {
                return getMapField(message).getList().get(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                return getMapField(builder).getList().get(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, int index) {
                return getRepeated(message, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                return getRepeated(builder, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void setRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index, java.lang.Object value) {
                getMutableMapField(builder).getMutableList().set(index, (com.google.crypto.tink.shaded.protobuf.Message) value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void addRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, java.lang.Object value) {
                getMutableMapField(builder).getMutableList().add((com.google.crypto.tink.shaded.protobuf.Message) value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                throw new java.lang.UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                throw new java.lang.UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return getMapField(message).getList().size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return getMapField(builder).getList().size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void clear(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                getMutableMapField(builder).getMutableList().clear();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                return this.mapEntryMessageDefaultInstance.newBuilderForType();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                throw new java.lang.UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("Nested builder not supported for map fields.");
            }
        }

        private static final class SingularEnumFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor {
            private com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor enumDescriptor;
            private java.lang.reflect.Method getValueDescriptorMethod;
            private java.lang.reflect.Method getValueMethod;
            private java.lang.reflect.Method getValueMethodBuilder;
            private java.lang.reflect.Method setValueMethod;
            private boolean supportUnknownEnumValue;
            private java.lang.reflect.Method valueOfMethod;

            SingularEnumFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                this.enumDescriptor = descriptor.getEnumType();
                this.valueOfMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(this.type, "valueOf", com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor.class);
                this.getValueDescriptorMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(this.type, "getValueDescriptor", new java.lang.Class[0]);
                boolean zSupportsUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                this.supportUnknownEnumValue = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    this.getValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName + "Value", new java.lang.Class[0]);
                    this.getValueMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Value", new java.lang.Class[0]);
                    this.setValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "set" + camelCaseName + "Value", java.lang.Integer.TYPE);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getValueMethod, message, new java.lang.Object[0])).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.get(message), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getValueMethodBuilder, builder, new java.lang.Object[0])).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.get(builder), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                if (this.supportUnknownEnumValue) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.setValueMethod, builder, java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber()));
                } else {
                    super.set(builder, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.valueOfMethod, null, value));
                }
            }
        }

        private static final class RepeatedEnumFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor {
            private java.lang.reflect.Method addRepeatedValueMethod;
            private com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor enumDescriptor;
            private java.lang.reflect.Method getRepeatedValueMethod;
            private java.lang.reflect.Method getRepeatedValueMethodBuilder;
            private final java.lang.reflect.Method getValueDescriptorMethod;
            private java.lang.reflect.Method setRepeatedValueMethod;
            private boolean supportUnknownEnumValue;
            private final java.lang.reflect.Method valueOfMethod;

            RepeatedEnumFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
                super(descriptor, camelCaseName, messageClass, builderClass);
                this.enumDescriptor = descriptor.getEnumType();
                this.valueOfMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(this.type, "valueOf", com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor.class);
                this.getValueDescriptorMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(this.type, "getValueDescriptor", new java.lang.Class[0]);
                boolean zSupportsUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                this.supportUnknownEnumValue = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    this.getRepeatedValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName + "Value", java.lang.Integer.TYPE);
                    this.getRepeatedValueMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Value", java.lang.Integer.TYPE);
                    this.setRepeatedValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "set" + camelCaseName + "Value", java.lang.Integer.TYPE, java.lang.Integer.TYPE);
                    this.addRepeatedValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "add" + camelCaseName + "Value", java.lang.Integer.TYPE);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                java.util.List newList = new java.util.ArrayList();
                int size = getRepeatedCount(message);
                for (int i = 0; i < size; i++) {
                    newList.add(getRepeated(message, i));
                }
                return java.util.Collections.unmodifiableList(newList);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                java.util.List newList = new java.util.ArrayList();
                int size = getRepeatedCount(builder);
                for (int i = 0; i < size; i++) {
                    newList.add(getRepeated(builder, i));
                }
                return java.util.Collections.unmodifiableList(newList);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message, final int index) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getRepeatedValueMethod, message, java.lang.Integer.valueOf(index))).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(message, index), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final int index) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getRepeatedValueMethodBuilder, builder, java.lang.Integer.valueOf(index))).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(builder, index), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final int index, final java.lang.Object value) {
                if (this.supportUnknownEnumValue) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.setRepeatedValueMethod, builder, java.lang.Integer.valueOf(index), java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber()));
                } else {
                    super.setRepeated(builder, index, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.valueOfMethod, null, value));
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                if (this.supportUnknownEnumValue) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.addRepeatedValueMethod, builder, java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber()));
                } else {
                    super.addRepeated(builder, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.valueOfMethod, null, value));
                }
            }
        }

        private static final class SingularStringFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor {
            private final java.lang.reflect.Method getBytesMethod;
            private final java.lang.reflect.Method getBytesMethodBuilder;
            private final java.lang.reflect.Method setBytesMethodBuilder;

            SingularStringFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                this.getBytesMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(messageClass, "get" + camelCaseName + "Bytes", new java.lang.Class[0]);
                this.getBytesMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Bytes", new java.lang.Class[0]);
                this.setBytesMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "set" + camelCaseName + "Bytes", com.google.crypto.tink.shaded.protobuf.ByteString.class);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage message) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getBytesMethod, message, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getBytesMethodBuilder, builder, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void set(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, java.lang.Object value) {
                if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.setBytesMethodBuilder, builder, value);
                } else {
                    super.set(builder, value);
                }
            }
        }

        private static final class SingularMessageFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor {
            private final java.lang.reflect.Method getBuilderMethodBuilder;
            private final java.lang.reflect.Method newBuilderMethod;

            SingularMessageFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                this.newBuilderMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(this.type, "newBuilder", new java.lang.Class[0]);
                this.getBuilderMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Builder", new java.lang.Class[0]);
            }

            private java.lang.Object coerceType(final java.lang.Object value) {
                if (this.type.isInstance(value)) {
                    return value;
                }
                return ((com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0])).mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) value).buildPartial();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                super.set(builder, coerceType(value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder) {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getBuilderMethodBuilder, builder, new java.lang.Object[0]);
            }
        }

        private static final class RepeatedMessageFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor {
            private final java.lang.reflect.Method getBuilderMethodBuilder;
            private final java.lang.reflect.Method newBuilderMethod;

            RepeatedMessageFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder> builderClass) {
                super(descriptor, camelCaseName, messageClass, builderClass);
                this.newBuilderMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(this.type, "newBuilder", new java.lang.Class[0]);
                this.getBuilderMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessage.getMethodOrDie(builderClass, "get" + camelCaseName + "Builder", java.lang.Integer.TYPE);
            }

            private java.lang.Object coerceType(final java.lang.Object value) {
                if (this.type.isInstance(value)) {
                    return value;
                }
                return ((com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0])).mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) value).build();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final int index, final java.lang.Object value) {
                super.setRepeated(builder, index, coerceType(value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final java.lang.Object value) {
                super.addRepeated(builder, coerceType(value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder builder, final int index) {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessage.invokeOrDie(this.getBuilderMethodBuilder, builder, java.lang.Integer.valueOf(index));
            }
        }
    }

    protected java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.SerializedForm(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.ExtendableMessage<MessageType>, T> com.google.crypto.tink.shaded.protobuf.Extension<MessageType, T> checkNotLite(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, T> extension) {
        if (extension.isLite()) {
            throw new java.lang.IllegalArgumentException("Expected non-lite extension.");
        }
        return (com.google.crypto.tink.shaded.protobuf.Extension) extension;
    }

    protected static int computeStringSize(final int fieldNumber, final java.lang.Object value) {
        if (value instanceof java.lang.String) {
            return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSize(fieldNumber, (java.lang.String) value);
        }
        return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) value);
    }

    protected static int computeStringSizeNoTag(final java.lang.Object value) {
        if (value instanceof java.lang.String) {
            return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSizeNoTag((java.lang.String) value);
        }
        return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.crypto.tink.shaded.protobuf.ByteString) value);
    }

    protected static void writeString(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, final int fieldNumber, final java.lang.Object value) throws java.io.IOException {
        if (value instanceof java.lang.String) {
            output.writeString(fieldNumber, (java.lang.String) value);
        } else {
            output.writeBytes(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) value);
        }
    }

    protected static void writeStringNoTag(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, final java.lang.Object value) throws java.io.IOException {
        if (value instanceof java.lang.String) {
            output.writeStringNoTag((java.lang.String) value);
        } else {
            output.writeBytesNoTag((com.google.crypto.tink.shaded.protobuf.ByteString) value);
        }
    }
}
