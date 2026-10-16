package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ExtensionSchemaLite extends com.google.protobuf.ExtensionSchema<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> {
    ExtensionSchemaLite() {
    }

    @Override // com.google.protobuf.ExtensionSchema
    boolean hasExtensions(com.google.protobuf.MessageLite prototype) {
        return prototype instanceof com.google.protobuf.GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.ExtensionSchema
    com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> getExtensions(java.lang.Object message) {
        return ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) message).extensions;
    }

    @Override // com.google.protobuf.ExtensionSchema
    void setExtensions(java.lang.Object message, com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions) {
        ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) message).extensions = extensions;
    }

    @Override // com.google.protobuf.ExtensionSchema
    com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> getMutableExtensions(java.lang.Object message) {
        return ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) message).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.ExtensionSchema
    void makeImmutable(java.lang.Object message) {
        getExtensions(message).makeImmutable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.ExtensionSchema
    <UT, UB> UB parseExtension(java.lang.Object obj, com.google.protobuf.Reader reader, java.lang.Object obj2, com.google.protobuf.ExtensionRegistryLite extensionRegistryLite, com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> fieldSet, UB ub, com.google.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) throws java.io.IOException {
        java.lang.Object field;
        java.util.ArrayList arrayList;
        UB ubFilterUnknownEnumList = ub;
        com.google.protobuf.GeneratedMessageLite.GeneratedExtension generatedExtension = (com.google.protobuf.GeneratedMessageLite.GeneratedExtension) obj2;
        int number = generatedExtension.getNumber();
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (com.google.protobuf.ExtensionSchemaLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    java.util.ArrayList arrayList2 = new java.util.ArrayList();
                    reader.readDoubleList(arrayList2);
                    arrayList = arrayList2;
                    break;
                case 2:
                    java.util.ArrayList arrayList3 = new java.util.ArrayList();
                    reader.readFloatList(arrayList3);
                    arrayList = arrayList3;
                    break;
                case 3:
                    java.util.ArrayList arrayList4 = new java.util.ArrayList();
                    reader.readInt64List(arrayList4);
                    arrayList = arrayList4;
                    break;
                case 4:
                    java.util.ArrayList arrayList5 = new java.util.ArrayList();
                    reader.readUInt64List(arrayList5);
                    arrayList = arrayList5;
                    break;
                case 5:
                    java.util.ArrayList arrayList6 = new java.util.ArrayList();
                    reader.readInt32List(arrayList6);
                    arrayList = arrayList6;
                    break;
                case 6:
                    java.util.ArrayList arrayList7 = new java.util.ArrayList();
                    reader.readFixed64List(arrayList7);
                    arrayList = arrayList7;
                    break;
                case 7:
                    java.util.ArrayList arrayList8 = new java.util.ArrayList();
                    reader.readFixed32List(arrayList8);
                    arrayList = arrayList8;
                    break;
                case 8:
                    java.util.ArrayList arrayList9 = new java.util.ArrayList();
                    reader.readBoolList(arrayList9);
                    arrayList = arrayList9;
                    break;
                case 9:
                    java.util.ArrayList arrayList10 = new java.util.ArrayList();
                    reader.readUInt32List(arrayList10);
                    arrayList = arrayList10;
                    break;
                case 10:
                    java.util.ArrayList arrayList11 = new java.util.ArrayList();
                    reader.readSFixed32List(arrayList11);
                    arrayList = arrayList11;
                    break;
                case 11:
                    java.util.ArrayList arrayList12 = new java.util.ArrayList();
                    reader.readSFixed64List(arrayList12);
                    arrayList = arrayList12;
                    break;
                case 12:
                    java.util.ArrayList arrayList13 = new java.util.ArrayList();
                    reader.readSInt32List(arrayList13);
                    arrayList = arrayList13;
                    break;
                case 13:
                    java.util.ArrayList arrayList14 = new java.util.ArrayList();
                    reader.readSInt64List(arrayList14);
                    arrayList = arrayList14;
                    break;
                case 14:
                    java.util.ArrayList arrayList15 = new java.util.ArrayList();
                    reader.readEnumList(arrayList15);
                    arrayList = arrayList15;
                    ubFilterUnknownEnumList = com.google.protobuf.SchemaUtil.filterUnknownEnumList(obj, number, arrayList15, generatedExtension.descriptor.getEnumType(), ub, unknownFieldSchema);
                    break;
                default:
                    throw new java.lang.IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
            fieldSet.setField(generatedExtension.descriptor, arrayList);
        } else {
            java.lang.Object objValueOf = null;
            if (generatedExtension.getLiteType() == com.google.protobuf.WireFormat.FieldType.ENUM) {
                int int32 = reader.readInt32();
                if (generatedExtension.descriptor.getEnumType().findValueByNumber(int32) == null) {
                    return (UB) com.google.protobuf.SchemaUtil.storeUnknownEnum(obj, number, int32, ubFilterUnknownEnumList, unknownFieldSchema);
                }
                objValueOf = java.lang.Integer.valueOf(int32);
            } else {
                switch (com.google.protobuf.ExtensionSchemaLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                    case 1:
                        objValueOf = java.lang.Double.valueOf(reader.readDouble());
                        break;
                    case 2:
                        objValueOf = java.lang.Float.valueOf(reader.readFloat());
                        break;
                    case 3:
                        objValueOf = java.lang.Long.valueOf(reader.readInt64());
                        break;
                    case 4:
                        objValueOf = java.lang.Long.valueOf(reader.readUInt64());
                        break;
                    case 5:
                        objValueOf = java.lang.Integer.valueOf(reader.readInt32());
                        break;
                    case 6:
                        objValueOf = java.lang.Long.valueOf(reader.readFixed64());
                        break;
                    case 7:
                        objValueOf = java.lang.Integer.valueOf(reader.readFixed32());
                        break;
                    case 8:
                        objValueOf = java.lang.Boolean.valueOf(reader.readBool());
                        break;
                    case 9:
                        objValueOf = java.lang.Integer.valueOf(reader.readUInt32());
                        break;
                    case 10:
                        objValueOf = java.lang.Integer.valueOf(reader.readSFixed32());
                        break;
                    case 11:
                        objValueOf = java.lang.Long.valueOf(reader.readSFixed64());
                        break;
                    case 12:
                        objValueOf = java.lang.Integer.valueOf(reader.readSInt32());
                        break;
                    case 13:
                        objValueOf = java.lang.Long.valueOf(reader.readSInt64());
                        break;
                    case 14:
                        throw new java.lang.IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = reader.readBytes();
                        break;
                    case 16:
                        objValueOf = reader.readString();
                        break;
                    case 17:
                        if (!generatedExtension.isRepeated()) {
                            java.lang.Object field2 = fieldSet.getField(generatedExtension.descriptor);
                            if (field2 instanceof com.google.protobuf.GeneratedMessageLite) {
                                com.google.protobuf.Schema schemaSchemaFor = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) field2);
                                if (!((com.google.protobuf.GeneratedMessageLite) field2).isMutable()) {
                                    java.lang.Object objNewInstance = schemaSchemaFor.newInstance();
                                    schemaSchemaFor.mergeFrom(objNewInstance, field2);
                                    fieldSet.setField(generatedExtension.descriptor, objNewInstance);
                                    field2 = objNewInstance;
                                }
                                reader.mergeGroupField(field2, schemaSchemaFor, extensionRegistryLite);
                                return ubFilterUnknownEnumList;
                            }
                        }
                        objValueOf = reader.readGroup(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        if (!generatedExtension.isRepeated()) {
                            java.lang.Object field3 = fieldSet.getField(generatedExtension.descriptor);
                            if (field3 instanceof com.google.protobuf.GeneratedMessageLite) {
                                com.google.protobuf.Schema schemaSchemaFor2 = com.google.protobuf.Protobuf.getInstance().schemaFor((com.google.protobuf.Protobuf) field3);
                                if (!((com.google.protobuf.GeneratedMessageLite) field3).isMutable()) {
                                    java.lang.Object objNewInstance2 = schemaSchemaFor2.newInstance();
                                    schemaSchemaFor2.mergeFrom(objNewInstance2, field3);
                                    fieldSet.setField(generatedExtension.descriptor, objNewInstance2);
                                    field3 = objNewInstance2;
                                }
                                reader.mergeMessageField(field3, schemaSchemaFor2, extensionRegistryLite);
                                return ubFilterUnknownEnumList;
                            }
                        }
                        objValueOf = reader.readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                }
            }
            if (generatedExtension.isRepeated()) {
                fieldSet.addRepeatedField(generatedExtension.descriptor, objValueOf);
            } else {
                int i = com.google.protobuf.ExtensionSchemaLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()];
                if ((i == 17 || i == 18) && (field = fieldSet.getField(generatedExtension.descriptor)) != null) {
                    objValueOf = com.google.protobuf.Internal.mergeMessage(field, objValueOf);
                }
                fieldSet.setField(generatedExtension.descriptor, objValueOf);
            }
        }
        return ubFilterUnknownEnumList;
    }

    /* renamed from: com.google.protobuf.ExtensionSchemaLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[com.google.protobuf.WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[com.google.protobuf.WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
        }
    }

    @Override // com.google.protobuf.ExtensionSchema
    int extensionNumber(java.util.Map.Entry<?, ?> extension) {
        com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor descriptor = (com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor) extension.getKey();
        return descriptor.getNumber();
    }

    @Override // com.google.protobuf.ExtensionSchema
    void serializeExtension(com.google.protobuf.Writer writer, java.util.Map.Entry<?, ?> extension) throws java.io.IOException {
        com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor descriptor = (com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor) extension.getKey();
        if (descriptor.isRepeated()) {
            switch (com.google.protobuf.ExtensionSchemaLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[descriptor.getLiteType().ordinal()]) {
                case 1:
                    com.google.protobuf.SchemaUtil.writeDoubleList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 2:
                    com.google.protobuf.SchemaUtil.writeFloatList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 3:
                    com.google.protobuf.SchemaUtil.writeInt64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 4:
                    com.google.protobuf.SchemaUtil.writeUInt64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 5:
                    com.google.protobuf.SchemaUtil.writeInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 6:
                    com.google.protobuf.SchemaUtil.writeFixed64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 7:
                    com.google.protobuf.SchemaUtil.writeFixed32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 8:
                    com.google.protobuf.SchemaUtil.writeBoolList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 9:
                    com.google.protobuf.SchemaUtil.writeUInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 10:
                    com.google.protobuf.SchemaUtil.writeSFixed32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 11:
                    com.google.protobuf.SchemaUtil.writeSFixed64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 12:
                    com.google.protobuf.SchemaUtil.writeSInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 13:
                    com.google.protobuf.SchemaUtil.writeSInt64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 14:
                    com.google.protobuf.SchemaUtil.writeInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 15:
                    com.google.protobuf.SchemaUtil.writeBytesList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer);
                    break;
                case 16:
                    com.google.protobuf.SchemaUtil.writeStringList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer);
                    break;
                case 17:
                    java.util.List<?> data = (java.util.List) extension.getValue();
                    if (data != null && !data.isEmpty()) {
                        com.google.protobuf.SchemaUtil.writeGroupList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) data.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    java.util.List<?> data2 = (java.util.List) extension.getValue();
                    if (data2 != null && !data2.isEmpty()) {
                        com.google.protobuf.SchemaUtil.writeMessageList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) data2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (com.google.protobuf.ExtensionSchemaLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[descriptor.getLiteType().ordinal()]) {
            case 1:
                writer.writeDouble(descriptor.getNumber(), ((java.lang.Double) extension.getValue()).doubleValue());
                break;
            case 2:
                writer.writeFloat(descriptor.getNumber(), ((java.lang.Float) extension.getValue()).floatValue());
                break;
            case 3:
                writer.writeInt64(descriptor.getNumber(), ((java.lang.Long) extension.getValue()).longValue());
                break;
            case 4:
                writer.writeUInt64(descriptor.getNumber(), ((java.lang.Long) extension.getValue()).longValue());
                break;
            case 5:
                writer.writeInt32(descriptor.getNumber(), ((java.lang.Integer) extension.getValue()).intValue());
                break;
            case 6:
                writer.writeFixed64(descriptor.getNumber(), ((java.lang.Long) extension.getValue()).longValue());
                break;
            case 7:
                writer.writeFixed32(descriptor.getNumber(), ((java.lang.Integer) extension.getValue()).intValue());
                break;
            case 8:
                writer.writeBool(descriptor.getNumber(), ((java.lang.Boolean) extension.getValue()).booleanValue());
                break;
            case 9:
                writer.writeUInt32(descriptor.getNumber(), ((java.lang.Integer) extension.getValue()).intValue());
                break;
            case 10:
                writer.writeSFixed32(descriptor.getNumber(), ((java.lang.Integer) extension.getValue()).intValue());
                break;
            case 11:
                writer.writeSFixed64(descriptor.getNumber(), ((java.lang.Long) extension.getValue()).longValue());
                break;
            case 12:
                writer.writeSInt32(descriptor.getNumber(), ((java.lang.Integer) extension.getValue()).intValue());
                break;
            case 13:
                writer.writeSInt64(descriptor.getNumber(), ((java.lang.Long) extension.getValue()).longValue());
                break;
            case 14:
                writer.writeInt32(descriptor.getNumber(), ((java.lang.Integer) extension.getValue()).intValue());
                break;
            case 15:
                writer.writeBytes(descriptor.getNumber(), (com.google.protobuf.ByteString) extension.getValue());
                break;
            case 16:
                writer.writeString(descriptor.getNumber(), (java.lang.String) extension.getValue());
                break;
            case 17:
                writer.writeGroup(descriptor.getNumber(), extension.getValue(), com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) extension.getValue().getClass()));
                break;
            case 18:
                writer.writeMessage(descriptor.getNumber(), extension.getValue(), com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) extension.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.protobuf.ExtensionSchema
    java.lang.Object findExtensionByNumber(com.google.protobuf.ExtensionRegistryLite extensionRegistry, com.google.protobuf.MessageLite defaultInstance, int number) {
        return extensionRegistry.findLiteExtensionByNumber(defaultInstance, number);
    }

    @Override // com.google.protobuf.ExtensionSchema
    void parseLengthPrefixedMessageSetItem(com.google.protobuf.Reader reader, java.lang.Object extensionObject, com.google.protobuf.ExtensionRegistryLite extensionRegistry, com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions) throws java.io.IOException {
        com.google.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension = (com.google.protobuf.GeneratedMessageLite.GeneratedExtension) extensionObject;
        java.lang.Object value = reader.readMessage(extension.getMessageDefaultInstance().getClass(), extensionRegistry);
        extensions.setField(extension.descriptor, value);
    }

    @Override // com.google.protobuf.ExtensionSchema
    void parseMessageSetItem(com.google.protobuf.ByteString data, java.lang.Object extensionObject, com.google.protobuf.ExtensionRegistryLite extensionRegistry, com.google.protobuf.FieldSet<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor> extensions) throws java.io.IOException {
        com.google.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension = (com.google.protobuf.GeneratedMessageLite.GeneratedExtension) extensionObject;
        com.google.protobuf.MessageLite.Builder builder = extension.getMessageDefaultInstance().newBuilderForType();
        com.google.protobuf.CodedInputStream input = data.newCodedInput();
        builder.mergeFrom(input, extensionRegistry);
        extensions.setField(extension.descriptor, builder.buildPartial());
        input.checkLastTagWas(0);
    }
}
