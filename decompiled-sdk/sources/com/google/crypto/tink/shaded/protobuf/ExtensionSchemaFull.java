package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ExtensionSchemaFull extends com.google.crypto.tink.shaded.protobuf.ExtensionSchema<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> {
    private static final long EXTENSION_FIELD_OFFSET = getExtensionsFieldOffset();

    ExtensionSchemaFull() {
    }

    private static <T> long getExtensionsFieldOffset() {
        try {
            java.lang.reflect.Field field = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage.class.getDeclaredField("extensions");
            return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(field);
        } catch (java.lang.Throwable th) {
            throw new java.lang.IllegalStateException("Unable to lookup extension field offset");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    boolean hasExtensions(com.google.crypto.tink.shaded.protobuf.MessageLite prototype) {
        return prototype instanceof com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.ExtendableMessage;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> getExtensions(java.lang.Object message) {
        return (com.google.crypto.tink.shaded.protobuf.FieldSet) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, EXTENSION_FIELD_OFFSET);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    void setExtensions(java.lang.Object message, com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions) {
        com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, EXTENSION_FIELD_OFFSET, extensions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> getMutableExtensions(java.lang.Object message) {
        com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions = getExtensions(message);
        if (extensions.isImmutable()) {
            com.google.crypto.tink.shaded.protobuf.FieldSet fieldSetM1clone = extensions.m1clone();
            setExtensions(message, fieldSetM1clone);
            return fieldSetM1clone;
        }
        return extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    void makeImmutable(java.lang.Object message) {
        getExtensions(message).makeImmutable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    <UT, UB> UB parseExtension(com.google.crypto.tink.shaded.protobuf.Reader reader, java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite, com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fieldSet, UB ub, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) throws java.io.IOException {
        java.lang.Object field;
        java.util.ArrayList arrayList;
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extensionInfo = (com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo) obj;
        int number = extensionInfo.descriptor.getNumber();
        if (extensionInfo.descriptor.isRepeated() && extensionInfo.descriptor.isPacked()) {
            switch (com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extensionInfo.descriptor.getLiteType().ordinal()]) {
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
                    java.util.ArrayList arrayList16 = new java.util.ArrayList();
                    java.util.Iterator<java.lang.Integer> it = arrayList15.iterator();
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor enumValueDescriptorFindValueByNumber = extensionInfo.descriptor.getEnumType().findValueByNumber(iIntValue);
                        if (enumValueDescriptorFindValueByNumber != null) {
                            arrayList16.add(enumValueDescriptorFindValueByNumber);
                        } else {
                            ub = (UB) com.google.crypto.tink.shaded.protobuf.SchemaUtil.storeUnknownEnum(number, iIntValue, ub, unknownFieldSchema);
                        }
                    }
                    arrayList = arrayList16;
                    break;
                default:
                    throw new java.lang.IllegalStateException("Type cannot be packed: " + extensionInfo.descriptor.getLiteType());
            }
            fieldSet.setField(extensionInfo.descriptor, arrayList);
        } else {
            java.lang.Object objValueOf = null;
            if (extensionInfo.descriptor.getLiteType() == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM) {
                int int32 = reader.readInt32();
                com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor enumValueDescriptorFindValueByNumber2 = extensionInfo.descriptor.getEnumType().findValueByNumber(int32);
                if (enumValueDescriptorFindValueByNumber2 == null) {
                    return (UB) com.google.crypto.tink.shaded.protobuf.SchemaUtil.storeUnknownEnum(number, int32, ub, unknownFieldSchema);
                }
                objValueOf = enumValueDescriptorFindValueByNumber2;
            } else {
                switch (com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extensionInfo.descriptor.getLiteType().ordinal()]) {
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
                        objValueOf = reader.readGroup(extensionInfo.defaultInstance.getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        objValueOf = reader.readMessage(extensionInfo.defaultInstance.getClass(), extensionRegistryLite);
                        break;
                }
            }
            if (extensionInfo.descriptor.isRepeated()) {
                fieldSet.addRepeatedField(extensionInfo.descriptor, objValueOf);
            } else {
                int i = com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extensionInfo.descriptor.getLiteType().ordinal()];
                if ((i == 17 || i == 18) && (field = fieldSet.getField(extensionInfo.descriptor)) != null) {
                    objValueOf = com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(field, objValueOf);
                }
                fieldSet.setField(extensionInfo.descriptor, objValueOf);
            }
        }
        return ub;
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull$1, reason: invalid class name */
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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 11;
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

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    int extensionNumber(java.util.Map.Entry<?, ?> extension) {
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) extension.getKey();
        return descriptor.getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    void serializeExtension(com.google.crypto.tink.shaded.protobuf.Writer writer, java.util.Map.Entry<?, ?> extension) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor = (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) extension.getKey();
        if (descriptor.isRepeated()) {
            switch (com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[descriptor.getLiteType().ordinal()]) {
                case 1:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 2:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 3:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 4:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 5:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 6:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 7:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 8:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 9:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 10:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 11:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 12:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 13:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(descriptor.getNumber(), (java.util.List) extension.getValue(), writer, descriptor.isPacked());
                    break;
                case 14:
                    java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor> enumList = (java.util.List) extension.getValue();
                    java.util.List<java.lang.Integer> list = new java.util.ArrayList<>();
                    for (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor d : enumList) {
                        list.add(java.lang.Integer.valueOf(d.getNumber()));
                    }
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(descriptor.getNumber(), list, writer, descriptor.isPacked());
                    break;
                case 15:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBytesList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer);
                    break;
                case 16:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeStringList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer);
                    break;
                case 17:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeGroupList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer);
                    break;
                case 18:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeMessageList(descriptor.getNumber(), (java.util.List) extension.getValue(), writer);
                    break;
            }
        }
        switch (com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[descriptor.getLiteType().ordinal()]) {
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
                writer.writeInt32(descriptor.getNumber(), ((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) extension.getValue()).getNumber());
                break;
            case 15:
                writer.writeBytes(descriptor.getNumber(), (com.google.crypto.tink.shaded.protobuf.ByteString) extension.getValue());
                break;
            case 16:
                writer.writeString(descriptor.getNumber(), (java.lang.String) extension.getValue());
                break;
            case 17:
                writer.writeGroup(descriptor.getNumber(), extension.getValue());
                break;
            case 18:
                writer.writeMessage(descriptor.getNumber(), extension.getValue());
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    java.lang.Object findExtensionByNumber(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance, int number) {
        return ((com.google.crypto.tink.shaded.protobuf.ExtensionRegistry) extensionRegistry).findExtensionByNumber(((com.google.crypto.tink.shaded.protobuf.Message) defaultInstance).getDescriptorForType(), number);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    void parseLengthPrefixedMessageSetItem(com.google.crypto.tink.shaded.protobuf.Reader reader, java.lang.Object extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extensionInfo = (com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo) extension;
        if (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.isEagerlyParseMessageSets()) {
            java.lang.Object value = reader.readMessage(extensionInfo.defaultInstance.getClass(), extensionRegistry);
            extensions.setField(extensionInfo.descriptor, value);
        } else {
            extensions.setField(extensionInfo.descriptor, new com.google.crypto.tink.shaded.protobuf.LazyField(extensionInfo.defaultInstance, extensionRegistry, reader.readBytes()));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    void parseMessageSetItem(com.google.crypto.tink.shaded.protobuf.ByteString data, java.lang.Object extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> extensions) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extensionInfo = (com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo) extension;
        com.google.crypto.tink.shaded.protobuf.Message messageBuildPartial = extensionInfo.defaultInstance.newBuilderForType().buildPartial();
        if (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.isEagerlyParseMessageSets()) {
            com.google.crypto.tink.shaded.protobuf.Reader reader = com.google.crypto.tink.shaded.protobuf.BinaryReader.newInstance(java.nio.ByteBuffer.wrap(data.toByteArray()), true);
            com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().mergeFrom(messageBuildPartial, reader, extensionRegistry);
            extensions.setField(extensionInfo.descriptor, messageBuildPartial);
            if (reader.getFieldNumber() != Integer.MAX_VALUE) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
            return;
        }
        extensions.setField(extensionInfo.descriptor, new com.google.crypto.tink.shaded.protobuf.LazyField(extensionInfo.defaultInstance, extensionRegistry, data));
    }
}
