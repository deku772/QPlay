package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class GeneratedMessageV3 extends com.google.crypto.tink.shaded.protobuf.AbstractMessage implements java.io.Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields;

    /* JADX INFO: Access modifiers changed from: protected */
    public interface BuilderParent extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent {
    }

    public interface ExtendableMessageOrBuilder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage> extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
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

    protected abstract com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable();

    protected abstract com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent);

    protected GeneratedMessageV3() {
        this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
    }

    protected GeneratedMessageV3(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        this.unknownFields = builder.getUnknownFields();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> getParserForType() {
        throw new java.lang.UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    static void enableAlwaysUseFieldBuildersForTesting() {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    static void setAlwaysUseFieldBuildersForTesting(boolean useBuilders) {
        alwaysUseFieldBuilders = useBuilders;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
        return internalGetFieldAccessorTable().descriptor;
    }

    protected void mergeFromAndMakeImmutableInternal(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        com.google.crypto.tink.shaded.protobuf.Schema<com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> schema = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) this);
        try {
            schema.mergeFrom(this, com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader.forCodedInput(input), extensionRegistry);
            schema.makeImmutable(this);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(this);
        } catch (java.io.IOException e2) {
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
        }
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
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3$FieldAccessorTable r1 = r8.internalGetFieldAccessorTable()
            com.google.crypto.tink.shaded.protobuf.Descriptors$Descriptor r1 = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.access$000(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getAllFieldsMutable(boolean):java.util.Map");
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

    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        throw new java.lang.UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    protected boolean parseUnknownField(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
        if (input.shouldDiscardUnknownFields()) {
            return input.skipField(tag);
        }
        return unknownFields.mergeFieldFrom(tag, input);
    }

    protected boolean parseUnknownFieldProto3(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
        return parseUnknownField(input, unknownFields, extensionRegistry, tag);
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

    protected static boolean canUseUnsafe() {
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.hasUnsafeArrayOperations() && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.hasUnsafeByteBufferOperations();
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.IntList emptyIntList() {
        return com.google.crypto.tink.shaded.protobuf.IntArrayList.emptyList();
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.IntList newIntList() {
        return new com.google.crypto.tink.shaded.protobuf.IntArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$IntList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.IntList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.IntList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.LongList emptyLongList() {
        return com.google.crypto.tink.shaded.protobuf.LongArrayList.emptyList();
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.LongList newLongList() {
        return new com.google.crypto.tink.shaded.protobuf.LongArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$LongList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.LongList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.LongList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.FloatList emptyFloatList() {
        return com.google.crypto.tink.shaded.protobuf.FloatArrayList.emptyList();
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.FloatList newFloatList() {
        return new com.google.crypto.tink.shaded.protobuf.FloatArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$FloatList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.FloatList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.FloatList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList emptyDoubleList() {
        return com.google.crypto.tink.shaded.protobuf.DoubleArrayList.emptyList();
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList newDoubleList() {
        return new com.google.crypto.tink.shaded.protobuf.DoubleArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$DoubleList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.DoubleList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList emptyBooleanList() {
        return com.google.crypto.tink.shaded.protobuf.BooleanArrayList.emptyList();
    }

    protected static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList newBooleanList() {
        return new com.google.crypto.tink.shaded.protobuf.BooleanArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.crypto.tink.shaded.protobuf.Internal$BooleanList] */
    protected static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.BooleanList list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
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

    /* JADX INFO: Access modifiers changed from: protected */
    public static final class UnusedPrivateParameter {
        static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter INSTANCE = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter();

        private UnusedPrivateParameter() {
        }
    }

    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        throw new java.lang.UnsupportedOperationException("This method must be overridden by the subclass.");
    }

    protected void makeExtensionsImmutable() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage
    protected com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForType(final com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent parent) {
        return newBuilderForType(new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent() { // from class: com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.1
            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent
            public void markDirty() {
                parent.markDirty();
            }
        });
    }

    public static abstract class Builder<BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder<BuilderType> {
        private com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent builderParent;
        private boolean isClean;
        private com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<BuilderType>.BuilderParentImpl meAsParent;
        private com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields;

        protected abstract com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable();

        protected Builder() {
            this(null);
        }

        protected Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent builderParent) {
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

        public BuilderType setField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            internalGetFieldAccessorTable().getField(field).set(this, value);
            return this;
        }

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

        public BuilderType setRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index, final java.lang.Object value) {
            internalGetFieldAccessorTable().getField(field).setRepeated(this, index, value);
            return this;
        }

        public BuilderType addRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            internalGetFieldAccessorTable().getField(field).addRepeated(this, value);
            return this;
        }

        private BuilderType setUnknownFieldsInternal(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            this.unknownFields = unknownFields;
            onChanged();
            return this;
        }

        public BuilderType setUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFieldSet) {
            return (BuilderType) setUnknownFieldsInternal(unknownFieldSet);
        }

        protected BuilderType setUnknownFieldsProto3(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFieldSet) {
            return (BuilderType) setUnknownFieldsInternal(unknownFieldSet);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFieldSet) {
            return (BuilderType) setUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFieldSet).build());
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

        private class BuilderParentImpl implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent {
            private BuilderParentImpl() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent
            public void markDirty() {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder.this.onChanged();
            }
        }

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent getParentForChildren() {
            if (this.meAsParent == null) {
                this.meAsParent = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder.BuilderParentImpl();
            }
            return this.meAsParent;
        }

        protected final void onChanged() {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent builderParent;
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

    public static abstract class ExtendableMessage<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage> extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder<MessageType> {
        private static final long serialVersionUID = 1;
        private final com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions;

        protected ExtendableMessage() {
            this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.newFieldSet();
        }

        protected ExtendableMessage(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableBuilder<MessageType, ?> builder) {
            super(builder);
            this.extensions = builder.buildExtensions();
        }

        private void verifyExtensionContainingType(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension) {
            if (extension.getDescriptor().getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("Extension is for type \"" + extension.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + getDescriptorForType().getFullName() + "\".");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            return this.extensions.hasField(extensionCheckNotLite.getDescriptor());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            return this.extensions.getRepeatedFieldCount(descriptor);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            return (Type) extensionCheckNotLite.singularFromReflectionType(this.extensions.getRepeatedField(extensionCheckNotLite.getDescriptor(), i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> generatedExtension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension, i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> generatedExtension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension, i);
        }

        protected boolean extensionsAreInitialized() {
            return this.extensions.isInitialized();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected boolean parseUnknownField(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.mergeFieldFrom(input, input.shouldDiscardUnknownFields() ? null : unknownFields, extensionRegistry, getDescriptorForType(), new com.google.crypto.tink.shaded.protobuf.MessageReflection.ExtensionAdapter(this.extensions), tag);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected boolean parseUnknownFieldProto3(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, int tag) throws java.io.IOException {
            return parseUnknownField(input, unknownFields, extensionRegistry, tag);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        protected class ExtensionWriter {
            private final java.util.Iterator<java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object>> iter;
            private final boolean messageSetWireFormat;
            private java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> next;

            private ExtensionWriter(final boolean messageSetWireFormat) {
                java.util.Iterator<java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object>> it = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage.this.extensions.iterator();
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

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter() {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage.ExtensionWriter(false);
        }

        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage<MessageType>.ExtensionWriter newMessageSetExtensionWriter() {
            return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage.ExtensionWriter(true);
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = getAllFieldsMutable(false);
            result.putAll(getExtensionFields());
            return java.util.Collections.unmodifiableMap(result);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFieldsRaw() {
            java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = getAllFieldsMutable(false);
            result.putAll(getExtensionFields());
            return java.util.Collections.unmodifiableMap(result);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.hasField(field);
            }
            return super.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                return this.extensions.getRepeatedFieldCount(field);
            }
            return super.getRepeatedFieldCount(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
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

    public static abstract class ExtendableBuilder<MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage, BuilderType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableBuilder<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<BuilderType> implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder<MessageType> {
        private com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions;

        protected ExtendableBuilder() {
        }

        protected ExtendableBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
        }

        void internalSetExtensionSet(com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions) {
            this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.Builder.fromFieldSet(extensions);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clear() {
            this.extensions = null;
            return (BuilderType) super.clear();
        }

        private void ensureExtensionsIsMutable() {
            if (this.extensions == null) {
                this.extensions = com.google.crypto.tink.shaded.protobuf.FieldSet.newBuilder();
            }
        }

        private void verifyExtensionContainingType(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension) {
            if (extension.getDescriptor().getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("Extension is for type \"" + extension.getDescriptor().getContainingType().getFullName() + "\" which does not match message type \"" + getDescriptorForType().getFullName() + "\".");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            if (builder == null) {
                return false;
            }
            return builder.hasField(extensionCheckNotLite.getDescriptor());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            if (builder == null) {
                return 0;
            }
            return builder.getRepeatedFieldCount(descriptor);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extensionCheckNotLite.getDescriptor();
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            java.lang.Object field = builder == null ? null : builder.getField(descriptor);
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, int i) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extensionCheckNotLite.getDescriptor();
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            if (builder == null) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            return (Type) extensionCheckNotLite.singularFromReflectionType(builder.getRepeatedField(descriptor, i));
        }

        public final <Type> BuilderType setExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, Type> extensionLite, final Type value) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extensionCheckNotLite = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extensionCheckNotLite);
            ensureExtensionsIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extensionCheckNotLite.getDescriptor();
            this.extensions.setField(descriptor, extensionCheckNotLite.toReflectionType(value));
            onChanged();
            return this;
        }

        public final <Type> BuilderType setExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, final int index, final Type value) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            this.extensions.setRepeatedField(descriptor, index, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final <Type> BuilderType addExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, java.util.List<Type>> extensionLite, final Type value) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = extension.getDescriptor();
            this.extensions.addRepeatedField(descriptor, extension.singularToReflectionType(value));
            onChanged();
            return this;
        }

        public final BuilderType clearExtension(final com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, ?> extensionLite) {
            com.google.crypto.tink.shaded.protobuf.Extension<MessageType, ?> extension = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.checkNotLite(extensionLite);
            verifyExtensionContainingType(extension);
            ensureExtensionsIsMutable();
            this.extensions.clearField(extension.getDescriptor());
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> boolean hasExtension(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> extension) {
            return hasExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> int getExtensionCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, java.util.List<Type>> extension) {
            return getExtensionCount((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, Type> extension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<MessageType, Type> generatedExtension) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) generatedExtension);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
        public final <Type> Type getExtension(com.google.crypto.tink.shaded.protobuf.Extension<MessageType, java.util.List<Type>> extension, int i) {
            return (Type) getExtension((com.google.crypto.tink.shaded.protobuf.ExtensionLite) extension, i);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessageOrBuilder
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
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            if (builder == null) {
                return true;
            }
            return builder.isInitialized();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> buildExtensions() {
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            if (builder == null) {
                return com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet();
            }
            return builder.build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && extensionsAreInitialized();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            java.util.Map allFieldsMutable = getAllFieldsMutable();
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
            if (builder != null) {
                allFieldsMutable.putAll(builder.getAllFields());
            }
            return java.util.Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
                java.lang.Object value = builder == null ? null : builder.getField(field);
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getFieldBuilder(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                if (field.getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
                }
                ensureExtensionsIsMutable();
                java.lang.Object value = this.extensions.getFieldAllowBuilders(field);
                if (value == null) {
                    com.google.crypto.tink.shaded.protobuf.Message.Builder builder = com.google.crypto.tink.shaded.protobuf.DynamicMessage.newBuilder(field.getMessageType());
                    this.extensions.setField(field, builder);
                    onChanged();
                    return builder;
                }
                if (value instanceof com.google.crypto.tink.shaded.protobuf.Message.Builder) {
                    return (com.google.crypto.tink.shaded.protobuf.Message.Builder) value;
                }
                if (value instanceof com.google.crypto.tink.shaded.protobuf.Message) {
                    com.google.crypto.tink.shaded.protobuf.Message.Builder builder2 = ((com.google.crypto.tink.shaded.protobuf.Message) value).toBuilder();
                    this.extensions.setField(field, builder2);
                    onChanged();
                    return builder2;
                }
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            return super.getFieldBuilder(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
                if (builder == null) {
                    return 0;
                }
                return builder.getRepeatedFieldCount(field);
            }
            return super.getRepeatedFieldCount(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getRepeatedField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
            if (field.isExtension()) {
                verifyContainingType(field);
                com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
                if (builder == null) {
                    throw new java.lang.IndexOutOfBoundsException();
                }
                return builder.getRepeatedField(field, index);
            }
            return super.getRepeatedField(field, index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedFieldBuilder(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
            if (field.isExtension()) {
                verifyContainingType(field);
                ensureExtensionsIsMutable();
                if (field.getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
                }
                java.lang.Object value = this.extensions.getRepeatedFieldAllowBuilders(field, index);
                if (value instanceof com.google.crypto.tink.shaded.protobuf.Message.Builder) {
                    return (com.google.crypto.tink.shaded.protobuf.Message.Builder) value;
                }
                if (value instanceof com.google.crypto.tink.shaded.protobuf.Message) {
                    com.google.crypto.tink.shaded.protobuf.Message.Builder builder = ((com.google.crypto.tink.shaded.protobuf.Message) value).toBuilder();
                    this.extensions.setRepeatedField(field, index, builder);
                    onChanged();
                    return builder;
                }
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            return super.getRepeatedFieldBuilder(field, index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                verifyContainingType(field);
                com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> builder = this.extensions;
                if (builder == null) {
                    return false;
                }
                return builder.hasField(field);
            }
            return super.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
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

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.isExtension()) {
                return com.google.crypto.tink.shaded.protobuf.DynamicMessage.newBuilder(field.getMessageType());
            }
            return super.newBuilderForField(field);
        }

        protected final void mergeExtensionFields(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage other) {
            if (other.extensions != null) {
                ensureExtensionsIsMutable();
                this.extensions.mergeFrom(other.extensions);
                onChanged();
            }
        }

        private void verifyContainingType(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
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
        private final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor[] fields;
        private volatile boolean initialized;
        private final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.OneofAccessor[] oneofs;

        private interface FieldAccessor {
            void addRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, java.lang.Object value);

            void clear(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder);

            java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder);

            java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

            com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder);

            java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder);

            java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

            java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index);

            java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, int index);

            com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index);

            int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder);

            int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

            java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index);

            java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, int index);

            boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder);

            boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

            com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder();

            void set(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, java.lang.Object value);

            void setRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index, java.lang.Object value);
        }

        public FieldAccessorTable(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final java.lang.String[] camelCaseNames, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
            this(descriptor, camelCaseNames);
            ensureFieldAccessorsInitialized(messageClass, builderClass);
        }

        public FieldAccessorTable(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final java.lang.String[] camelCaseNames) {
            this.descriptor = descriptor;
            this.camelCaseNames = camelCaseNames;
            this.fields = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor[descriptor.getFields().size()];
            this.oneofs = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.OneofAccessor[descriptor.getOneofs().size()];
            this.initialized = false;
        }

        public com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable ensureFieldAccessorsInitialized(java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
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
                            if (field.isMapField()) {
                                this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.MapFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                            } else {
                                this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedMessageFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                            }
                        } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                            this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedEnumFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                        } else {
                            this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass);
                        }
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularMessageFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularEnumFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.STRING) {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularStringFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    } else {
                        this.fields[i] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor(field, this.camelCaseNames[i], messageClass, builderClass, containingOneofCamelCaseName);
                    }
                }
                int oneofsSize = this.oneofs.length;
                for (int i2 = 0; i2 < oneofsSize; i2++) {
                    this.oneofs[i2] = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.OneofAccessor(this.descriptor, i2, this.camelCaseNames[i2 + fieldsSize], messageClass, builderClass);
                }
                this.initialized = true;
                this.camelCaseNames = null;
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor getField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != this.descriptor) {
                throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (field.isExtension()) {
                throw new java.lang.IllegalArgumentException("This type does not have extensions.");
            }
            return this.fields[field.getIndex()];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.OneofAccessor getOneof(final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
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
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor;

            OneofAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final int oneofIndex, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
                this.descriptor = descriptor;
                com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = descriptor.getOneofs().get(oneofIndex);
                if (!oneofDescriptor.isSynthetic()) {
                    this.caseMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName + "Case", new java.lang.Class[0]);
                    this.caseMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Case", new java.lang.Class[0]);
                    this.fieldDescriptor = null;
                } else {
                    this.caseMethod = null;
                    this.caseMethodBuilder = null;
                    this.fieldDescriptor = oneofDescriptor.getFields().get(0);
                }
                this.clearMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "clear" + camelCaseName, new java.lang.Class[0]);
            }

            public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor = this.fieldDescriptor;
                if (fieldDescriptor != null) {
                    return message.hasField(fieldDescriptor);
                }
                return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.caseMethod, message, new java.lang.Object[0])).getNumber() != 0;
            }

            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor = this.fieldDescriptor;
                if (fieldDescriptor != null) {
                    return builder.hasField(fieldDescriptor);
                }
                return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, builder, new java.lang.Object[0])).getNumber() != 0;
            }

            public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor = this.fieldDescriptor;
                if (fieldDescriptor == null) {
                    int fieldNumber = ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.caseMethod, message, new java.lang.Object[0])).getNumber();
                    if (fieldNumber > 0) {
                        return this.descriptor.findFieldByNumber(fieldNumber);
                    }
                    return null;
                }
                if (message.hasField(fieldDescriptor)) {
                    return this.fieldDescriptor;
                }
                return null;
            }

            public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor = this.fieldDescriptor;
                if (fieldDescriptor == null) {
                    int fieldNumber = ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, builder, new java.lang.Object[0])).getNumber();
                    if (fieldNumber > 0) {
                        return this.descriptor.findFieldByNumber(fieldNumber);
                    }
                    return null;
                }
                if (builder.hasField(fieldDescriptor)) {
                    return this.fieldDescriptor;
                }
                return null;
            }

            public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.clearMethod, builder, new java.lang.Object[0]);
            }
        }

        private static class SingularFieldAccessor implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor {
            protected final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field;
            protected final boolean hasHasMethod;
            protected final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker invoker;
            protected final boolean isOneofField;
            protected final java.lang.Class<?> type;

            private interface MethodInvoker {
                void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

                int getOneofFieldNumber(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                int getOneofFieldNumber(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

                boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

                void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, final java.lang.Object value);
            }

            private static final class ReflectionInvoker implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker {
                protected final java.lang.reflect.Method caseMethod;
                protected final java.lang.reflect.Method caseMethodBuilder;
                protected final java.lang.reflect.Method clearMethod;
                protected final java.lang.reflect.Method getMethod;
                protected final java.lang.reflect.Method getMethodBuilder;
                protected final java.lang.reflect.Method hasMethod;
                protected final java.lang.reflect.Method hasMethodBuilder;
                protected final java.lang.reflect.Method setMethod;

                ReflectionInvoker(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass, final java.lang.String containingOneofCamelCaseName, boolean isOneofField, boolean hasHasMethod) {
                    java.lang.reflect.Method methodOrDie;
                    java.lang.reflect.Method methodOrDie2 = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName, new java.lang.Class[0]);
                    this.getMethod = methodOrDie2;
                    this.getMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName, new java.lang.Class[0]);
                    java.lang.Class<?> type = methodOrDie2.getReturnType();
                    this.setMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "set" + camelCaseName, type);
                    this.hasMethod = hasHasMethod ? com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "has" + camelCaseName, new java.lang.Class[0]) : null;
                    this.hasMethodBuilder = hasHasMethod ? com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "has" + camelCaseName, new java.lang.Class[0]) : null;
                    this.clearMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "clear" + camelCaseName, new java.lang.Class[0]);
                    if (isOneofField) {
                        methodOrDie = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + containingOneofCamelCaseName + "Case", new java.lang.Class[0]);
                    } else {
                        methodOrDie = null;
                    }
                    this.caseMethod = methodOrDie;
                    this.caseMethodBuilder = isOneofField ? com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + containingOneofCamelCaseName + "Case", new java.lang.Class[0]) : null;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getMethod, message, new java.lang.Object[0]);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getMethodBuilder, builder, new java.lang.Object[0]);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public int getOneofFieldNumber(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                    return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.caseMethod, message, new java.lang.Object[0])).getNumber();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public int getOneofFieldNumber(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    return ((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, builder, new java.lang.Object[0])).getNumber();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, final java.lang.Object value) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.setMethod, builder, value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                    return ((java.lang.Boolean) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.hasMethod, message, new java.lang.Object[0])).booleanValue();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    return ((java.lang.Boolean) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.hasMethodBuilder, builder, new java.lang.Object[0])).booleanValue();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker
                public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.clearMethod, builder, new java.lang.Object[0]);
                }
            }

            SingularFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                boolean z = (descriptor.getContainingOneof() == null || descriptor.getContainingOneof().isSynthetic()) ? false : true;
                this.isOneofField = z;
                boolean z2 = descriptor.getFile().getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2 || descriptor.hasOptionalKeyword() || (!z && descriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE);
                this.hasHasMethod = z2;
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.ReflectionInvoker reflectionInvoker = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.ReflectionInvoker(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName, z, z2);
                this.field = descriptor;
                this.type = reflectionInvoker.getMethod.getReturnType();
                this.invoker = getMethodInvoker(reflectionInvoker);
            }

            static com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.MethodInvoker getMethodInvoker(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor.ReflectionInvoker accessor) {
                return accessor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return this.invoker.get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return this.invoker.get((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?>) builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return get(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                this.invoker.set(builder, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, final int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, final int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final int index, final java.lang.Object value) {
                throw new java.lang.UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                throw new java.lang.UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                if (!this.hasHasMethod) {
                    if (this.isOneofField) {
                        return this.invoker.getOneofFieldNumber(message) == this.field.getNumber();
                    }
                    return !get(message).equals(this.field.getDefaultValue());
                }
                return this.invoker.has(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                if (!this.hasHasMethod) {
                    if (this.isOneofField) {
                        return this.invoker.getOneofFieldNumber((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?>) builder) == this.field.getNumber();
                    }
                    return !get(builder).equals(this.field.getDefaultValue());
                }
                return this.invoker.has((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?>) builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                this.invoker.clear(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                throw new java.lang.UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
        }

        private static class RepeatedFieldAccessor implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor {
            protected final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker invoker;
            protected final java.lang.Class type;

            interface MethodInvoker {
                void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, final java.lang.Object value);

                void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

                java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, int index);

                java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, final int index);

                int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder);

                int getRepeatedCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message);

                void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, final int index, final java.lang.Object value);
            }

            private static final class ReflectionInvoker implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker {
                protected final java.lang.reflect.Method addRepeatedMethod;
                protected final java.lang.reflect.Method clearMethod;
                protected final java.lang.reflect.Method getCountMethod;
                protected final java.lang.reflect.Method getCountMethodBuilder;
                protected final java.lang.reflect.Method getMethod;
                protected final java.lang.reflect.Method getMethodBuilder;
                protected final java.lang.reflect.Method getRepeatedMethod;
                protected final java.lang.reflect.Method getRepeatedMethodBuilder;
                protected final java.lang.reflect.Method setRepeatedMethod;

                ReflectionInvoker(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
                    this.getMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName + "List", new java.lang.Class[0]);
                    this.getMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "List", new java.lang.Class[0]);
                    java.lang.reflect.Method methodOrDie = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName, java.lang.Integer.TYPE);
                    this.getRepeatedMethod = methodOrDie;
                    this.getRepeatedMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName, java.lang.Integer.TYPE);
                    java.lang.Class<?> type = methodOrDie.getReturnType();
                    this.setRepeatedMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "set" + camelCaseName, java.lang.Integer.TYPE, type);
                    this.addRepeatedMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "add" + camelCaseName, type);
                    this.getCountMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName + "Count", new java.lang.Class[0]);
                    this.getCountMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Count", new java.lang.Class[0]);
                    this.clearMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "clear" + camelCaseName, new java.lang.Class[0]);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getMethod, message, new java.lang.Object[0]);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getMethodBuilder, builder, new java.lang.Object[0]);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, final int index) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getRepeatedMethod, message, java.lang.Integer.valueOf(index));
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, int index) {
                    return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getRepeatedMethodBuilder, builder, java.lang.Integer.valueOf(index));
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, final int index, final java.lang.Object value) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.setRepeatedMethod, builder, java.lang.Integer.valueOf(index), value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder, final java.lang.Object value) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.addRepeatedMethod, builder, value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public int getRepeatedCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                    return ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getCountMethod, message, new java.lang.Object[0])).intValue();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    return ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getCountMethodBuilder, builder, new java.lang.Object[0])).intValue();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker
                public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.clearMethod, builder, new java.lang.Object[0]);
                }
            }

            RepeatedFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.ReflectionInvoker reflectionInvoker = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.ReflectionInvoker(descriptor, camelCaseName, messageClass, builderClass);
                this.type = reflectionInvoker.getRepeatedMethod.getReturnType();
                this.invoker = getMethodInvoker(reflectionInvoker);
            }

            static com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.MethodInvoker getMethodInvoker(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor.ReflectionInvoker accessor) {
                return accessor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return this.invoker.get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return this.invoker.get((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?>) builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return get(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                clear(builder);
                for (java.lang.Object element : (java.util.List) value) {
                    addRepeated(builder, element);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, final int index) {
                return this.invoker.getRepeated(message, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                return this.invoker.getRepeated((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?>) builder, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, int index) {
                return getRepeated(message, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                return getRepeated(builder, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final int index, final java.lang.Object value) {
                this.invoker.setRepeated(builder, index, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                this.invoker.addRepeated(builder, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public boolean has(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                throw new java.lang.UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                throw new java.lang.UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return this.invoker.getRepeatedCount(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return this.invoker.getRepeatedCount((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?>) builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void clear(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                this.invoker.clear(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                throw new java.lang.UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
        }

        private static class MapFieldAccessor implements com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor {
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field;
            private final com.google.crypto.tink.shaded.protobuf.Message mapEntryMessageDefaultInstance;

            MapFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
                this.field = descriptor;
                java.lang.reflect.Method getDefaultInstanceMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "getDefaultInstance", new java.lang.Class[0]);
                com.google.crypto.tink.shaded.protobuf.MapField defaultMapField = getMapField((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(getDefaultInstanceMethod, null, new java.lang.Object[0]));
                this.mapEntryMessageDefaultInstance = defaultMapField.getMapEntryMessageDefaultInstance();
            }

            private com.google.crypto.tink.shaded.protobuf.MapField<?, ?> getMapField(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return message.internalGetMapField(this.field.getNumber());
            }

            private com.google.crypto.tink.shaded.protobuf.MapField<?, ?> getMapField(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return builder.internalGetMapField(this.field.getNumber());
            }

            private com.google.crypto.tink.shaded.protobuf.MapField<?, ?> getMutableMapField(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return builder.internalGetMutableMapField(this.field.getNumber());
            }

            private com.google.crypto.tink.shaded.protobuf.Message coerceType(com.google.crypto.tink.shaded.protobuf.Message value) {
                if (value == null) {
                    return null;
                }
                if (this.mapEntryMessageDefaultInstance.getClass().isInstance(value)) {
                    return value;
                }
                return this.mapEntryMessageDefaultInstance.toBuilder().mergeFrom(value).build();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                java.util.List result = new java.util.ArrayList();
                for (int i = 0; i < getRepeatedCount(message); i++) {
                    result.add(getRepeated(message, i));
                }
                return java.util.Collections.unmodifiableList(result);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                java.util.List result = new java.util.ArrayList();
                for (int i = 0; i < getRepeatedCount(builder); i++) {
                    result.add(getRepeated(builder, i));
                }
                return java.util.Collections.unmodifiableList(result);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return get(message);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return get(builder);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void set(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, java.lang.Object value) {
                clear(builder);
                for (java.lang.Object entry : (java.util.List) value) {
                    addRepeated(builder, entry);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, int index) {
                return getMapField(message).getList().get(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                return getMapField(builder).getList().get(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, int index) {
                return getRepeated(message, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeatedRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                return getRepeated(builder, index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void setRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index, java.lang.Object value) {
                getMutableMapField(builder).getMutableList().set(index, coerceType((com.google.crypto.tink.shaded.protobuf.Message) value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void addRepeated(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, java.lang.Object value) {
                getMutableMapField(builder).getMutableList().add(coerceType((com.google.crypto.tink.shaded.protobuf.Message) value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                throw new java.lang.UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public boolean has(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                throw new java.lang.UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return getMapField(message).getList().size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public int getRepeatedCount(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return getMapField(builder).getList().size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void clear(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                getMutableMapField(builder).getMutableList().clear();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                return this.mapEntryMessageDefaultInstance.newBuilderForType();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                throw new java.lang.UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, int index) {
                throw new java.lang.UnsupportedOperationException("Nested builder not supported for map fields.");
            }
        }

        private static final class SingularEnumFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor {
            private com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor enumDescriptor;
            private java.lang.reflect.Method getValueDescriptorMethod;
            private java.lang.reflect.Method getValueMethod;
            private java.lang.reflect.Method getValueMethodBuilder;
            private java.lang.reflect.Method setValueMethod;
            private boolean supportUnknownEnumValue;
            private java.lang.reflect.Method valueOfMethod;

            SingularEnumFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                this.enumDescriptor = descriptor.getEnumType();
                this.valueOfMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(this.type, "valueOf", com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor.class);
                this.getValueDescriptorMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(this.type, "getValueDescriptor", new java.lang.Class[0]);
                boolean zSupportsUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                this.supportUnknownEnumValue = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    this.getValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName + "Value", new java.lang.Class[0]);
                    this.getValueMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Value", new java.lang.Class[0]);
                    this.setValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "set" + camelCaseName + "Value", java.lang.Integer.TYPE);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getValueMethod, message, new java.lang.Object[0])).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.get(message), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getValueMethodBuilder, builder, new java.lang.Object[0])).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.get(builder), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                if (this.supportUnknownEnumValue) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.setValueMethod, builder, java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber()));
                } else {
                    super.set(builder, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.valueOfMethod, null, value));
                }
            }
        }

        private static final class RepeatedEnumFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor {
            private java.lang.reflect.Method addRepeatedValueMethod;
            private com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor enumDescriptor;
            private java.lang.reflect.Method getRepeatedValueMethod;
            private java.lang.reflect.Method getRepeatedValueMethodBuilder;
            private final java.lang.reflect.Method getValueDescriptorMethod;
            private java.lang.reflect.Method setRepeatedValueMethod;
            private boolean supportUnknownEnumValue;
            private final java.lang.reflect.Method valueOfMethod;

            RepeatedEnumFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
                super(descriptor, camelCaseName, messageClass, builderClass);
                this.enumDescriptor = descriptor.getEnumType();
                this.valueOfMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(this.type, "valueOf", com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor.class);
                this.getValueDescriptorMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(this.type, "getValueDescriptor", new java.lang.Class[0]);
                boolean zSupportsUnknownEnumValue = descriptor.getFile().supportsUnknownEnumValue();
                this.supportUnknownEnumValue = zSupportsUnknownEnumValue;
                if (zSupportsUnknownEnumValue) {
                    this.getRepeatedValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName + "Value", java.lang.Integer.TYPE);
                    this.getRepeatedValueMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Value", java.lang.Integer.TYPE);
                    this.setRepeatedValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "set" + camelCaseName + "Value", java.lang.Integer.TYPE, java.lang.Integer.TYPE);
                    this.addRepeatedValueMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "add" + camelCaseName + "Value", java.lang.Integer.TYPE);
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                java.util.List newList = new java.util.ArrayList();
                int size = getRepeatedCount(message);
                for (int i = 0; i < size; i++) {
                    newList.add(getRepeated(message, i));
                }
                return java.util.Collections.unmodifiableList(newList);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object get(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                java.util.List newList = new java.util.ArrayList();
                int size = getRepeatedCount(builder);
                for (int i = 0; i < size; i++) {
                    newList.add(getRepeated(builder, i));
                }
                return java.util.Collections.unmodifiableList(newList);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message, final int index) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getRepeatedValueMethod, message, java.lang.Integer.valueOf(index))).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(message, index), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final int index) {
                if (this.supportUnknownEnumValue) {
                    int value = ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getRepeatedValueMethodBuilder, builder, java.lang.Integer.valueOf(index))).intValue();
                    return this.enumDescriptor.findValueByNumberCreatingIfUnknown(value);
                }
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(builder, index), new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final int index, final java.lang.Object value) {
                if (this.supportUnknownEnumValue) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.setRepeatedValueMethod, builder, java.lang.Integer.valueOf(index), java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber()));
                } else {
                    super.setRepeated(builder, index, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.valueOfMethod, null, value));
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                if (this.supportUnknownEnumValue) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.addRepeatedValueMethod, builder, java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber()));
                } else {
                    super.addRepeated(builder, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.valueOfMethod, null, value));
                }
            }
        }

        private static final class SingularStringFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor {
            private final java.lang.reflect.Method getBytesMethod;
            private final java.lang.reflect.Method getBytesMethodBuilder;
            private final java.lang.reflect.Method setBytesMethodBuilder;

            SingularStringFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                this.getBytesMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(messageClass, "get" + camelCaseName + "Bytes", new java.lang.Class[0]);
                this.getBytesMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Bytes", new java.lang.Class[0]);
                this.setBytesMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "set" + camelCaseName + "Bytes", com.google.crypto.tink.shaded.protobuf.ByteString.class);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 message) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getBytesMethod, message, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public java.lang.Object getRaw(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getBytesMethodBuilder, builder, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void set(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, java.lang.Object value) {
                if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.setBytesMethodBuilder, builder, value);
                } else {
                    super.set(builder, value);
                }
            }
        }

        private static final class SingularMessageFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor {
            private final java.lang.reflect.Method getBuilderMethodBuilder;
            private final java.lang.reflect.Method newBuilderMethod;

            SingularMessageFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass, final java.lang.String containingOneofCamelCaseName) {
                super(descriptor, camelCaseName, messageClass, builderClass, containingOneofCamelCaseName);
                this.newBuilderMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(this.type, "newBuilder", new java.lang.Class[0]);
                this.getBuilderMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Builder", new java.lang.Class[0]);
            }

            private java.lang.Object coerceType(final java.lang.Object value) {
                if (this.type.isInstance(value)) {
                    return value;
                }
                return ((com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0])).mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) value).buildPartial();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void set(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                super.set(builder, coerceType(value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.SingularFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getBuilder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder) {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getBuilderMethodBuilder, builder, new java.lang.Object[0]);
            }
        }

        private static final class RepeatedMessageFieldAccessor extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor {
            private final java.lang.reflect.Method getBuilderMethodBuilder;
            private final java.lang.reflect.Method newBuilderMethod;

            RepeatedMessageFieldAccessor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final java.lang.String camelCaseName, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3> messageClass, final java.lang.Class<? extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder> builderClass) {
                super(descriptor, camelCaseName, messageClass, builderClass);
                this.newBuilderMethod = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(this.type, "newBuilder", new java.lang.Class[0]);
                this.getBuilderMethodBuilder = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.getMethodOrDie(builderClass, "get" + camelCaseName + "Builder", java.lang.Integer.TYPE);
            }

            private java.lang.Object coerceType(final java.lang.Object value) {
                if (this.type.isInstance(value)) {
                    return value;
                }
                return ((com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0])).mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) value).build();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void setRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final int index, final java.lang.Object value) {
                super.setRepeated(builder, index, coerceType(value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public void addRepeated(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final java.lang.Object value) {
                super.addRepeated(builder, coerceType(value));
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilder() {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, null, new java.lang.Object[0]);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.RepeatedFieldAccessor, com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable.FieldAccessor
            public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedBuilder(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder builder, final int index) {
                return (com.google.crypto.tink.shaded.protobuf.Message.Builder) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.invokeOrDie(this.getBuilderMethodBuilder, builder, java.lang.Integer.valueOf(index));
            }
        }
    }

    protected java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.SerializedForm(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage<MessageType>, T> com.google.crypto.tink.shaded.protobuf.Extension<MessageType, T> checkNotLite(com.google.crypto.tink.shaded.protobuf.ExtensionLite<MessageType, T> extension) {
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

    protected static <V> void serializeIntegerMapTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream out, com.google.crypto.tink.shaded.protobuf.MapField<java.lang.Integer, V> field, com.google.crypto.tink.shaded.protobuf.MapEntry<java.lang.Integer, V> defaultEntry, int fieldNumber) throws java.io.IOException {
        java.util.Map<java.lang.Integer, V> m = field.getMap();
        if (!out.isSerializationDeterministic()) {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        }
        int[] keys = new int[m.size()];
        int index = 0;
        java.util.Iterator<java.lang.Integer> it = m.keySet().iterator();
        while (it.hasNext()) {
            int k = it.next().intValue();
            keys[index] = k;
            index++;
        }
        java.util.Arrays.sort(keys);
        for (int key : keys) {
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(java.lang.Integer.valueOf(key)).setValue(m.get(java.lang.Integer.valueOf(key))).build());
        }
    }

    protected static <V> void serializeLongMapTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream out, com.google.crypto.tink.shaded.protobuf.MapField<java.lang.Long, V> field, com.google.crypto.tink.shaded.protobuf.MapEntry<java.lang.Long, V> defaultEntry, int fieldNumber) throws java.io.IOException {
        java.util.Map<java.lang.Long, V> m = field.getMap();
        if (!out.isSerializationDeterministic()) {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        }
        long[] keys = new long[m.size()];
        int index = 0;
        java.util.Iterator<java.lang.Long> it = m.keySet().iterator();
        while (it.hasNext()) {
            long k = it.next().longValue();
            keys[index] = k;
            index++;
        }
        java.util.Arrays.sort(keys);
        for (long key : keys) {
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(java.lang.Long.valueOf(key)).setValue(m.get(java.lang.Long.valueOf(key))).build());
        }
    }

    protected static <V> void serializeStringMapTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream out, com.google.crypto.tink.shaded.protobuf.MapField<java.lang.String, V> field, com.google.crypto.tink.shaded.protobuf.MapEntry<java.lang.String, V> defaultEntry, int fieldNumber) throws java.io.IOException {
        java.util.Map<java.lang.String, V> m = field.getMap();
        if (!out.isSerializationDeterministic()) {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
            return;
        }
        java.lang.String[] keys = (java.lang.String[]) m.keySet().toArray(new java.lang.String[m.size()]);
        java.util.Arrays.sort(keys);
        for (java.lang.String key : keys) {
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(key).setValue(m.get(key)).build());
        }
    }

    protected static <V> void serializeBooleanMapTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream out, com.google.crypto.tink.shaded.protobuf.MapField<java.lang.Boolean, V> field, com.google.crypto.tink.shaded.protobuf.MapEntry<java.lang.Boolean, V> defaultEntry, int fieldNumber) throws java.io.IOException {
        java.util.Map<java.lang.Boolean, V> m = field.getMap();
        if (!out.isSerializationDeterministic()) {
            serializeMapTo(out, m, defaultEntry, fieldNumber);
        } else {
            maybeSerializeBooleanEntryTo(out, m, defaultEntry, fieldNumber, false);
            maybeSerializeBooleanEntryTo(out, m, defaultEntry, fieldNumber, true);
        }
    }

    private static <V> void maybeSerializeBooleanEntryTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream out, java.util.Map<java.lang.Boolean, V> m, com.google.crypto.tink.shaded.protobuf.MapEntry<java.lang.Boolean, V> defaultEntry, int fieldNumber, boolean key) throws java.io.IOException {
        if (m.containsKey(java.lang.Boolean.valueOf(key))) {
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(java.lang.Boolean.valueOf(key)).setValue(m.get(java.lang.Boolean.valueOf(key))).build());
        }
    }

    private static <K, V> void serializeMapTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream out, java.util.Map<K, V> m, com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry, int fieldNumber) throws java.io.IOException {
        for (java.util.Map.Entry<K, V> entry : m.entrySet()) {
            out.writeMessage(fieldNumber, defaultEntry.newBuilderForType().setKey(entry.getKey()).setValue(entry.getValue()).build());
        }
    }
}
