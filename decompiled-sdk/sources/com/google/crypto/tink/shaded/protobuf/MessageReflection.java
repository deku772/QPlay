package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class MessageReflection {

    interface MergeTarget {

        public enum ContainerType {
            MESSAGE,
            EXTENSION_SET
        }

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value);

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof);

        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByName(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry, java.lang.String name);

        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByNumber(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType, int fieldNumber);

        java.lang.Object finish();

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget.ContainerType getContainerType();

        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType();

        java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof);

        com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation getUtf8Validation(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor);

        boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

        boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof);

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget newEmptyTargetForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance);

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget newMergeTargetForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance);

        java.lang.Object parseGroup(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException;

        java.lang.Object parseMessage(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException;

        java.lang.Object parseMessageFromBytes(com.google.crypto.tink.shaded.protobuf.ByteString bytes, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value);

        com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value);
    }

    MessageReflection() {
    }

    static void writeMessageTo(com.google.crypto.tink.shaded.protobuf.Message message, java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> fields, com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, boolean alwaysWriteRequiredFields) throws java.io.IOException {
        boolean isMessageSet = message.getDescriptorForType().getOptions().getMessageSetWireFormat();
        if (alwaysWriteRequiredFields) {
            fields = new java.util.TreeMap(fields);
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : message.getDescriptorForType().getFields()) {
                if (field.isRequired() && !fields.containsKey(field)) {
                    fields.put(field, message.getField(field));
                }
            }
        }
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : fields.entrySet()) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field2 = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (isMessageSet && field2.isExtension() && field2.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && !field2.isRepeated()) {
                output.writeMessageSetExtension(field2.getNumber(), (com.google.crypto.tink.shaded.protobuf.Message) value);
            } else {
                com.google.crypto.tink.shaded.protobuf.FieldSet.writeField(field2, value, output);
            }
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields = message.getUnknownFields();
        if (isMessageSet) {
            unknownFields.writeAsMessageSetTo(output);
        } else {
            unknownFields.writeTo(output);
        }
    }

    static int getSerializedSize(com.google.crypto.tink.shaded.protobuf.Message message, java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> fields) {
        int size = 0;
        boolean isMessageSet = message.getDescriptorForType().getOptions().getMessageSetWireFormat();
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : fields.entrySet()) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (isMessageSet && field.isExtension() && field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && !field.isRepeated()) {
                size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSetExtensionSize(field.getNumber(), (com.google.crypto.tink.shaded.protobuf.Message) value);
            } else {
                size += com.google.crypto.tink.shaded.protobuf.FieldSet.computeFieldSize(field, value);
            }
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields = message.getUnknownFields();
        if (isMessageSet) {
            return size + unknownFields.getSerializedSizeAsMessageSet();
        }
        return size + unknownFields.getSerializedSize();
    }

    static java.lang.String delimitWithCommas(java.util.List<java.lang.String> parts) {
        java.lang.StringBuilder result = new java.lang.StringBuilder();
        for (java.lang.String part : parts) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append(part);
        }
        return result.toString();
    }

    static boolean isInitialized(com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
        for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : message.getDescriptorForType().getFields()) {
            if (field.isRequired() && !message.hasField(field)) {
                return false;
            }
        }
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : message.getAllFields().entrySet()) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field2 = entry.getKey();
            if (field2.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (field2.isRepeated()) {
                    for (com.google.crypto.tink.shaded.protobuf.Message element : (java.util.List) entry.getValue()) {
                        if (!element.isInitialized()) {
                            return false;
                        }
                    }
                } else if (!((com.google.crypto.tink.shaded.protobuf.Message) entry.getValue()).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static java.lang.String subMessagePrefix(final java.lang.String prefix, final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final int index) {
        java.lang.StringBuilder result = new java.lang.StringBuilder(prefix);
        if (field.isExtension()) {
            result.append('(').append(field.getFullName()).append(')');
        } else {
            result.append(field.getName());
        }
        if (index != -1) {
            result.append('[').append(index).append(']');
        }
        result.append('.');
        return result.toString();
    }

    private static void findMissingFields(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final java.lang.String prefix, final java.util.List<java.lang.String> results) {
        for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : message.getDescriptorForType().getFields()) {
            if (field.isRequired() && !message.hasField(field)) {
                results.add(prefix + field.getName());
            }
        }
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : message.getAllFields().entrySet()) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field2 = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (field2.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (field2.isRepeated()) {
                    int i = 0;
                    for (java.lang.Object element : (java.util.List) value) {
                        findMissingFields((com.google.crypto.tink.shaded.protobuf.MessageOrBuilder) element, subMessagePrefix(prefix, field2, i), results);
                        i++;
                    }
                } else if (message.hasField(field2)) {
                    findMissingFields((com.google.crypto.tink.shaded.protobuf.MessageOrBuilder) value, subMessagePrefix(prefix, field2, -1), results);
                }
            }
        }
    }

    static java.util.List<java.lang.String> findMissingFields(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
        java.util.List<java.lang.String> results = new java.util.ArrayList<>();
        findMissingFields(message, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE, results);
        return results;
    }

    static class BuilderAdapter implements com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget {
        private final com.google.crypto.tink.shaded.protobuf.Message.Builder builder;

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return this.builder.getDescriptorForType();
        }

        public BuilderAdapter(com.google.crypto.tink.shaded.protobuf.Message.Builder builder) {
            this.builder = builder;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return this.builder.getField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return this.builder.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            this.builder.setField(field, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            this.builder.clearField(field);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            this.builder.setRepeatedField(field, index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            this.builder.addRepeatedField(field, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return this.builder.hasOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            this.builder.clearOneof(oneof);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return this.builder.getOneofFieldDescriptor(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget.ContainerType getContainerType() {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget.ContainerType.MESSAGE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByName(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry, java.lang.String name) {
            return registry.findImmutableExtensionByName(name);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByNumber(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType, int fieldNumber) {
            return registry.findImmutableExtensionByNumber(containingType, fieldNumber);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object parseGroup(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder;
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            if (defaultInstance != null) {
                subBuilder = defaultInstance.newBuilderForType();
            } else {
                com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder2 = this.builder;
                subBuilder = subBuilder2.newBuilderForField(field);
            }
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            input.readGroup(field.getNumber(), subBuilder, extensionRegistry);
            return subBuilder.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object parseMessage(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder;
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            if (defaultInstance != null) {
                subBuilder = defaultInstance.newBuilderForType();
            } else {
                com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder2 = this.builder;
                subBuilder = subBuilder2.newBuilderForField(field);
            }
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            input.readMessage(subBuilder, extensionRegistry);
            return subBuilder.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object parseMessageFromBytes(com.google.crypto.tink.shaded.protobuf.ByteString bytes, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder;
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            if (defaultInstance != null) {
                subBuilder = defaultInstance.newBuilderForType();
            } else {
                com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder2 = this.builder;
                subBuilder = subBuilder2.newBuilderForField(field);
            }
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            subBuilder.mergeFrom(bytes, extensionRegistry);
            return subBuilder.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget newMergeTargetForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder;
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            if (defaultInstance != null) {
                subBuilder = defaultInstance.newBuilderForType();
            } else {
                com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder2 = this.builder;
                subBuilder = subBuilder2.newBuilderForField(field);
            }
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            return new com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter(subBuilder);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget newEmptyTargetForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder;
            if (defaultInstance != null) {
                subBuilder = defaultInstance.newBuilderForType();
            } else {
                com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder2 = this.builder;
                subBuilder = subBuilder2.newBuilderForField(field);
            }
            return new com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter(subBuilder);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation getUtf8Validation(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor) {
            if (descriptor.needsUtf8Check()) {
                return com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.STRICT;
            }
            if (!descriptor.isRepeated() && (this.builder instanceof com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder)) {
                return com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.LAZY;
            }
            return com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.LOOSE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object finish() {
            return this.builder.buildPartial();
        }
    }

    static class ExtensionAdapter implements com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget {
        private final com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions;

        ExtensionAdapter(com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions) {
            this.extensions = extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            throw new java.lang.UnsupportedOperationException("getDescriptorForType() called on FieldSet object");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return this.extensions.getField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return this.extensions.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            this.extensions.setField(field, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            this.extensions.clearField(field);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            this.extensions.setRepeatedField(field, index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            this.extensions.addRepeatedField(field, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget.ContainerType getContainerType() {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget.ContainerType.EXTENSION_SET;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByName(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry, java.lang.String name) {
            return registry.findImmutableExtensionByName(name);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByNumber(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType, int fieldNumber) {
            return registry.findImmutableExtensionByNumber(containingType, fieldNumber);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object parseGroup(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            input.readGroup(field.getNumber(), subBuilder, registry);
            return subBuilder.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object parseMessage(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            input.readMessage(subBuilder, registry);
            return subBuilder.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object parseMessageFromBytes(com.google.crypto.tink.shaded.protobuf.ByteString bytes, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Message originalMessage;
            com.google.crypto.tink.shaded.protobuf.Message.Builder subBuilder = defaultInstance.newBuilderForType();
            if (!field.isRepeated() && (originalMessage = (com.google.crypto.tink.shaded.protobuf.Message) getField(field)) != null) {
                subBuilder.mergeFrom(originalMessage);
            }
            subBuilder.mergeFrom(bytes, registry);
            return subBuilder.buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget newMergeTargetForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
            throw new java.lang.UnsupportedOperationException("newMergeTargetForField() called on FieldSet object");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget newEmptyTargetForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
            throw new java.lang.UnsupportedOperationException("newEmptyTargetForField() called on FieldSet object");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation getUtf8Validation(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor) {
            if (descriptor.needsUtf8Check()) {
                return com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.STRICT;
            }
            return com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.LOOSE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget
        public java.lang.Object finish() {
            throw new java.lang.UnsupportedOperationException("finish() called on FieldSet object");
        }
    }

    static boolean mergeFieldFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target, int tag) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field;
        java.lang.Object value;
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension;
        if (type.getOptions().getMessageSetWireFormat() && tag == com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_ITEM_TAG) {
            mergeMessageSetExtensionFromCodedStream(input, unknownFields, extensionRegistry, type, target);
            return true;
        }
        int wireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
        int fieldNumber = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag);
        com.google.crypto.tink.shaded.protobuf.Message defaultInstance = null;
        if (type.isExtensionNumber(fieldNumber)) {
            if (!(extensionRegistry instanceof com.google.crypto.tink.shaded.protobuf.ExtensionRegistry) || (extension = target.findExtensionByNumber((com.google.crypto.tink.shaded.protobuf.ExtensionRegistry) extensionRegistry, type, fieldNumber)) == null) {
                field = null;
            } else {
                field = extension.descriptor;
                defaultInstance = extension.defaultInstance;
                if (defaultInstance == null && field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    throw new java.lang.IllegalStateException("Message-typed extension lacked default instance: " + field.getFullName());
                }
            }
        } else {
            field = target.getContainerType() == com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget.ContainerType.MESSAGE ? type.findFieldByNumber(fieldNumber) : null;
        }
        boolean unknown = false;
        boolean packed = false;
        if (field == null) {
            unknown = true;
        } else if (wireType == com.google.crypto.tink.shaded.protobuf.FieldSet.getWireFormatForFieldType(field.getLiteType(), false)) {
            packed = false;
        } else if (field.isPackable() && wireType == com.google.crypto.tink.shaded.protobuf.FieldSet.getWireFormatForFieldType(field.getLiteType(), true)) {
            packed = true;
        } else {
            unknown = true;
        }
        if (unknown) {
            if (unknownFields != null) {
                return unknownFields.mergeFieldFrom(tag, input);
            }
            return input.skipField(tag);
        }
        if (packed) {
            int length = input.readRawVarint32();
            int limit = input.pushLimit(length);
            if (field.getLiteType() == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM) {
                while (input.getBytesUntilLimit() > 0) {
                    int rawValue = input.readEnum();
                    if (field.getFile().supportsUnknownEnumValue()) {
                        target.addRepeatedField(field, field.getEnumType().findValueByNumberCreatingIfUnknown(rawValue));
                    } else {
                        java.lang.Object value2 = field.getEnumType().findValueByNumber(rawValue);
                        if (value2 == null) {
                            if (unknownFields != null) {
                                unknownFields.mergeVarintField(fieldNumber, rawValue);
                            }
                        } else {
                            target.addRepeatedField(field, value2);
                        }
                    }
                }
            } else {
                while (input.getBytesUntilLimit() > 0) {
                    java.lang.Object value3 = com.google.crypto.tink.shaded.protobuf.WireFormat.readPrimitiveField(input, field.getLiteType(), target.getUtf8Validation(field));
                    target.addRepeatedField(field, value3);
                }
            }
            input.popLimit(limit);
            return true;
        }
        int i = com.google.crypto.tink.shaded.protobuf.MessageReflection.AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[field.getType().ordinal()];
        if (i == 1) {
            value = target.parseGroup(input, extensionRegistry, field, defaultInstance);
        } else if (i == 2) {
            value = target.parseMessage(input, extensionRegistry, field, defaultInstance);
        } else if (i == 3) {
            int rawValue2 = input.readEnum();
            if (field.getFile().supportsUnknownEnumValue()) {
                value = field.getEnumType().findValueByNumberCreatingIfUnknown(rawValue2);
            } else {
                java.lang.Object value4 = field.getEnumType().findValueByNumber(rawValue2);
                if (value4 != null) {
                    value = value4;
                } else {
                    if (unknownFields != null) {
                        unknownFields.mergeVarintField(fieldNumber, rawValue2);
                        return true;
                    }
                    return true;
                }
            }
        } else {
            value = com.google.crypto.tink.shaded.protobuf.WireFormat.readPrimitiveField(input, field.getLiteType(), target.getUtf8Validation(field));
        }
        if (field.isRepeated()) {
            target.addRepeatedField(field, value);
            return true;
        }
        target.setField(field, value);
        return true;
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.MessageReflection$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
        }
    }

    private static void mergeMessageSetExtensionFromCodedStream(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target) throws java.io.IOException {
        int typeId = 0;
        com.google.crypto.tink.shaded.protobuf.ByteString rawBytes = null;
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension = null;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
                typeId = input.readUInt32();
                if (typeId != 0 && (extensionRegistry instanceof com.google.crypto.tink.shaded.protobuf.ExtensionRegistry)) {
                    extension = target.findExtensionByNumber((com.google.crypto.tink.shaded.protobuf.ExtensionRegistry) extensionRegistry, type, typeId);
                }
            } else if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.MESSAGE_SET_MESSAGE_TAG) {
                if (typeId != 0 && extension != null && com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.isEagerlyParseMessageSets()) {
                    eagerlyMergeMessageSetExtension(input, extension, extensionRegistry, target);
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
                mergeMessageSetExtensionFromBytes(rawBytes, extension, extensionRegistry, target);
            } else if (rawBytes != null && unknownFields != null) {
                unknownFields.mergeField(typeId, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder().addLengthDelimited(rawBytes).build());
            }
        }
    }

    private static void mergeMessageSetExtensionFromBytes(com.google.crypto.tink.shaded.protobuf.ByteString rawBytes, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = extension.descriptor;
        boolean hasOriginalValue = target.hasField(field);
        if (hasOriginalValue || com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.isEagerlyParseMessageSets()) {
            java.lang.Object value = target.parseMessageFromBytes(rawBytes, extensionRegistry, field, extension.defaultInstance);
            target.setField(field, value);
        } else {
            com.google.crypto.tink.shaded.protobuf.LazyField lazyField = new com.google.crypto.tink.shaded.protobuf.LazyField(extension.defaultInstance, extensionRegistry, rawBytes);
            target.setField(field, lazyField);
        }
    }

    private static void eagerlyMergeMessageSetExtension(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = extension.descriptor;
        java.lang.Object value = target.parseMessage(input, extensionRegistry, field, extension.defaultInstance);
        target.setField(field, value);
    }
}
