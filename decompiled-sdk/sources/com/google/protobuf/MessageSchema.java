package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class MessageSchema<T> implements com.google.protobuf.Schema<T> {
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int NO_PRESENCE_SENTINEL = 1048575;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final com.google.protobuf.MessageLite defaultInstance;
    private final com.google.protobuf.ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final com.google.protobuf.ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final com.google.protobuf.MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final com.google.protobuf.NewInstanceSchema newInstanceSchema;
    private final java.lang.Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final com.google.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final sun.misc.Unsafe UNSAFE = com.google.protobuf.UnsafeUtil.getUnsafe();

    private MessageSchema(int[] buffer, java.lang.Object[] objects, int minFieldNumber, int maxFieldNumber, com.google.protobuf.MessageLite defaultInstance, boolean proto3, boolean useCachedSizeField, int[] intArray, int checkInitialized, int mapFieldPositions, com.google.protobuf.NewInstanceSchema newInstanceSchema, com.google.protobuf.ListFieldSchema listFieldSchema, com.google.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema, com.google.protobuf.ExtensionSchema<?> extensionSchema, com.google.protobuf.MapFieldSchema mapFieldSchema) {
        this.buffer = buffer;
        this.objects = objects;
        this.minFieldNumber = minFieldNumber;
        this.maxFieldNumber = maxFieldNumber;
        this.lite = defaultInstance instanceof com.google.protobuf.GeneratedMessageLite;
        this.proto3 = proto3;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(defaultInstance);
        this.useCachedSizeField = useCachedSizeField;
        this.intArray = intArray;
        this.checkInitializedCount = checkInitialized;
        this.repeatedFieldOffsetStart = mapFieldPositions;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = defaultInstance;
        this.mapFieldSchema = mapFieldSchema;
    }

    static <T> com.google.protobuf.MessageSchema<T> newSchema(java.lang.Class<T> messageClass, com.google.protobuf.MessageInfo messageInfo, com.google.protobuf.NewInstanceSchema newInstanceSchema, com.google.protobuf.ListFieldSchema listFieldSchema, com.google.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema, com.google.protobuf.ExtensionSchema<?> extensionSchema, com.google.protobuf.MapFieldSchema mapFieldSchema) {
        if (messageInfo instanceof com.google.protobuf.RawMessageInfo) {
            return newSchemaForRawMessageInfo((com.google.protobuf.RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
        }
        return newSchemaForMessageInfo((com.google.protobuf.StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static <T> com.google.protobuf.MessageSchema<T> newSchemaForRawMessageInfo(com.google.protobuf.RawMessageInfo messageInfo, com.google.protobuf.NewInstanceSchema newInstanceSchema, com.google.protobuf.ListFieldSchema listFieldSchema, com.google.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema, com.google.protobuf.ExtensionSchema<?> extensionSchema, com.google.protobuf.MapFieldSchema mapFieldSchema) {
        int objectsPosition;
        int[] intArray;
        int oneofCount;
        int minFieldNumber;
        int maxFieldNumber;
        int numEntries;
        int mapFieldCount;
        int checkInitialized;
        int i;
        int next;
        int i2;
        int next2;
        int i3;
        int next3;
        int i4;
        int next4;
        int i5;
        int next5;
        int i6;
        int next6;
        int i7;
        int next7;
        int i8;
        int next8;
        int fieldNumber;
        boolean z;
        int fieldOffset;
        java.lang.String info;
        int oneofCount2;
        int presenceFieldOffset;
        int next9;
        int i9;
        int presenceMaskShift;
        java.lang.reflect.Field hasBitsField;
        int i10;
        int next10;
        java.lang.reflect.Field oneofField;
        java.lang.reflect.Field oneofCaseField;
        int i11;
        int next11;
        int i12;
        int next12;
        int i13;
        int next13;
        int i14;
        int next14;
        int i15;
        int next15;
        boolean isProto3 = messageInfo.getSyntax() == com.google.protobuf.ProtoSyntax.PROTO3;
        java.lang.String info2 = messageInfo.getStringInfo();
        int length = info2.length();
        int i16 = 0 + 1;
        int next16 = info2.charAt(0);
        int i17 = 55296;
        if (next16 >= 55296) {
            int result = next16 & 8191;
            int shift = 13;
            while (true) {
                i15 = i16 + 1;
                next15 = info2.charAt(i16);
                if (next15 < 55296) {
                    break;
                }
                result |= (next15 & 8191) << shift;
                shift += 13;
                i16 = i15;
            }
            next16 = result | (next15 << shift);
            i16 = i15;
        }
        int i18 = i16 + 1;
        int next17 = info2.charAt(i16);
        if (next17 >= 55296) {
            int result2 = next17 & 8191;
            int shift2 = 13;
            while (true) {
                i14 = i18 + 1;
                next14 = info2.charAt(i18);
                if (next14 < 55296) {
                    break;
                }
                result2 |= (next14 & 8191) << shift2;
                shift2 += 13;
                i18 = i14;
            }
            next17 = result2 | (next14 << shift2);
            i18 = i14;
        }
        int fieldCount = next17;
        if (fieldCount == 0) {
            int[] intArray2 = EMPTY_INT_ARRAY;
            oneofCount = 0;
            minFieldNumber = 0;
            maxFieldNumber = 0;
            numEntries = 0;
            mapFieldCount = 0;
            checkInitialized = 0;
            intArray = intArray2;
            objectsPosition = 0;
        } else {
            int i19 = i18 + 1;
            int next18 = info2.charAt(i18);
            if (next18 >= 55296) {
                int result3 = next18 & 8191;
                int shift3 = 13;
                while (true) {
                    i8 = i19 + 1;
                    next8 = info2.charAt(i19);
                    if (next8 < 55296) {
                        break;
                    }
                    result3 |= (next8 & 8191) << shift3;
                    shift3 += 13;
                    i19 = i8;
                }
                next18 = result3 | (next8 << shift3);
                i19 = i8;
            }
            int result4 = next18;
            int i20 = i19 + 1;
            int next19 = info2.charAt(i19);
            if (next19 >= 55296) {
                int result5 = next19 & 8191;
                int shift4 = 13;
                while (true) {
                    i7 = i20 + 1;
                    next7 = info2.charAt(i20);
                    if (next7 < 55296) {
                        break;
                    }
                    result5 |= (next7 & 8191) << shift4;
                    shift4 += 13;
                    i20 = i7;
                }
                next19 = result5 | (next7 << shift4);
                i20 = i7;
            }
            int result6 = next19;
            int i21 = i20 + 1;
            int next20 = info2.charAt(i20);
            if (next20 >= 55296) {
                int result7 = next20 & 8191;
                int shift5 = 13;
                while (true) {
                    i6 = i21 + 1;
                    next6 = info2.charAt(i21);
                    if (next6 < 55296) {
                        break;
                    }
                    result7 |= (next6 & 8191) << shift5;
                    shift5 += 13;
                    i21 = i6;
                }
                next20 = result7 | (next6 << shift5);
                i21 = i6;
            }
            int result8 = next20;
            int i22 = i21 + 1;
            int next21 = info2.charAt(i21);
            if (next21 >= 55296) {
                int result9 = next21 & 8191;
                int shift6 = 13;
                while (true) {
                    i5 = i22 + 1;
                    next5 = info2.charAt(i22);
                    if (next5 < 55296) {
                        break;
                    }
                    result9 |= (next5 & 8191) << shift6;
                    shift6 += 13;
                    i22 = i5;
                }
                next21 = result9 | (next5 << shift6);
                i22 = i5;
            }
            int result10 = next21;
            int i23 = i22 + 1;
            int next22 = info2.charAt(i22);
            if (next22 >= 55296) {
                int result11 = next22 & 8191;
                int shift7 = 13;
                while (true) {
                    i4 = i23 + 1;
                    next4 = info2.charAt(i23);
                    if (next4 < 55296) {
                        break;
                    }
                    result11 |= (next4 & 8191) << shift7;
                    shift7 += 13;
                    i23 = i4;
                }
                next22 = result11 | (next4 << shift7);
                i23 = i4;
            }
            int result12 = next22;
            int i24 = i23 + 1;
            int next23 = info2.charAt(i23);
            if (next23 >= 55296) {
                int result13 = next23 & 8191;
                int shift8 = 13;
                while (true) {
                    i3 = i24 + 1;
                    next3 = info2.charAt(i24);
                    if (next3 < 55296) {
                        break;
                    }
                    result13 |= (next3 & 8191) << shift8;
                    shift8 += 13;
                    i24 = i3;
                }
                next23 = result13 | (next3 << shift8);
                i24 = i3;
            }
            int result14 = next23;
            int i25 = i24 + 1;
            int next24 = info2.charAt(i24);
            if (next24 >= 55296) {
                int result15 = next24 & 8191;
                int shift9 = 13;
                while (true) {
                    i2 = i25 + 1;
                    next2 = info2.charAt(i25);
                    if (next2 < 55296) {
                        break;
                    }
                    result15 |= (next2 & 8191) << shift9;
                    shift9 += 13;
                    i25 = i2;
                }
                next24 = result15 | (next2 << shift9);
                i25 = i2;
            }
            int result16 = next24;
            int i26 = i25 + 1;
            next17 = info2.charAt(i25);
            if (next17 >= 55296) {
                int result17 = next17 & 8191;
                int shift10 = 13;
                while (true) {
                    i = i26 + 1;
                    next = info2.charAt(i26);
                    if (next < 55296) {
                        break;
                    }
                    result17 |= (next & 8191) << shift10;
                    shift10 += 13;
                    i26 = i;
                }
                next17 = result17 | (next << shift10);
                i26 = i;
            }
            int result18 = next17;
            int[] intArray3 = new int[result18 + result14 + result16];
            objectsPosition = (result4 * 2) + result6;
            intArray = intArray3;
            oneofCount = result4;
            minFieldNumber = result8;
            maxFieldNumber = result10;
            numEntries = result12;
            mapFieldCount = result14;
            checkInitialized = result18;
            i18 = i26;
        }
        sun.misc.Unsafe unsafe = UNSAFE;
        java.lang.Object[] messageInfoObjects = messageInfo.getObjects();
        java.lang.Class<?> messageClass = messageInfo.getDefaultInstance().getClass();
        int[] buffer = new int[numEntries * 3];
        java.lang.Object[] objects = new java.lang.Object[numEntries * 2];
        int mapFieldIndex = checkInitialized;
        int repeatedFieldIndex = checkInitialized + mapFieldCount;
        int checkInitializedPosition = 0;
        int mapFieldIndex2 = mapFieldIndex;
        int repeatedFieldIndex2 = repeatedFieldIndex;
        int bufferIndex = 0;
        int objectsPosition2 = objectsPosition;
        int i27 = i18;
        while (i27 < length) {
            int i28 = i27 + 1;
            int next25 = info2.charAt(i27);
            if (next25 >= i17) {
                int result19 = next25 & 8191;
                int shift11 = 13;
                while (true) {
                    i13 = i28 + 1;
                    next13 = info2.charAt(i28);
                    if (next13 < i17) {
                        break;
                    }
                    result19 |= (next13 & 8191) << shift11;
                    shift11 += 13;
                    i28 = i13;
                }
                next25 = result19 | (next13 << shift11);
                i28 = i13;
            }
            int result20 = next25;
            int i29 = i28 + 1;
            int next26 = info2.charAt(i28);
            if (next26 >= i17) {
                int result21 = next26 & 8191;
                int shift12 = 13;
                while (true) {
                    i12 = i29 + 1;
                    next12 = info2.charAt(i29);
                    if (next12 < i17) {
                        break;
                    }
                    result21 |= (next12 & 8191) << shift12;
                    shift12 += 13;
                    i29 = i12;
                }
                next26 = result21 | (next12 << shift12);
                i29 = i12;
            }
            int result22 = next26;
            int fieldType = result22 & 255;
            if ((result22 & 1024) != 0) {
                intArray[checkInitializedPosition] = bufferIndex;
                checkInitializedPosition++;
            }
            if (fieldType >= 51) {
                i27 = i29 + 1;
                int next27 = info2.charAt(i29);
                if (next27 >= i17) {
                    int result23 = next27 & 8191;
                    int shift13 = 13;
                    while (true) {
                        i11 = i27 + 1;
                        next11 = info2.charAt(i27);
                        if (next11 < i17) {
                            break;
                        }
                        result23 |= (next11 & 8191) << shift13;
                        shift13 += 13;
                        i27 = i11;
                    }
                    next27 = result23 | (next11 << shift13);
                    i27 = i11;
                }
                int result24 = next27;
                int oneofFieldType = fieldType - 51;
                if (oneofFieldType == 9 || oneofFieldType == 17) {
                    objects[((bufferIndex / 3) * 2) + 1] = messageInfoObjects[objectsPosition2];
                    objectsPosition2++;
                } else if (oneofFieldType == 12 && !isProto3) {
                    objects[((bufferIndex / 3) * 2) + 1] = messageInfoObjects[objectsPosition2];
                    objectsPosition2++;
                }
                int index = result24 * 2;
                java.lang.Object o = messageInfoObjects[index];
                if (o instanceof java.lang.reflect.Field) {
                    oneofField = (java.lang.reflect.Field) o;
                } else {
                    oneofField = reflectField(messageClass, (java.lang.String) o);
                    messageInfoObjects[index] = oneofField;
                }
                fieldNumber = result20;
                fieldOffset = (int) unsafe.objectFieldOffset(oneofField);
                int index2 = index + 1;
                java.lang.Object o2 = messageInfoObjects[index2];
                if (o2 instanceof java.lang.reflect.Field) {
                    oneofCaseField = (java.lang.reflect.Field) o2;
                } else {
                    oneofCaseField = reflectField(messageClass, (java.lang.String) o2);
                    messageInfoObjects[index2] = oneofCaseField;
                }
                presenceFieldOffset = (int) unsafe.objectFieldOffset(oneofCaseField);
                presenceMaskShift = 0;
                info = info2;
                oneofCount2 = oneofCount;
            } else {
                fieldNumber = result20;
                int objectsPosition3 = objectsPosition2 + 1;
                java.lang.reflect.Field field = reflectField(messageClass, (java.lang.String) messageInfoObjects[objectsPosition2]);
                if (fieldType == 9 || fieldType == 17) {
                    z = true;
                    objects[((bufferIndex / 3) * 2) + 1] = field.getType();
                } else if (fieldType == 27 || fieldType == 49) {
                    objects[((bufferIndex / 3) * 2) + 1] = messageInfoObjects[objectsPosition3];
                    objectsPosition3++;
                    z = true;
                } else if (fieldType == 12 || fieldType == 30 || fieldType == 44) {
                    if (isProto3) {
                        z = true;
                    } else {
                        objects[((bufferIndex / 3) * 2) + 1] = messageInfoObjects[objectsPosition3];
                        objectsPosition3++;
                        z = true;
                    }
                } else if (fieldType != 50) {
                    z = true;
                } else {
                    int mapFieldIndex3 = mapFieldIndex2 + 1;
                    intArray[mapFieldIndex2] = bufferIndex;
                    int objectsPosition4 = objectsPosition3 + 1;
                    objects[(bufferIndex / 3) * 2] = messageInfoObjects[objectsPosition3];
                    if ((result22 & 2048) == 0) {
                        mapFieldIndex2 = mapFieldIndex3;
                        objectsPosition3 = objectsPosition4;
                        z = true;
                    } else {
                        objects[((bufferIndex / 3) * 2) + 1] = messageInfoObjects[objectsPosition4];
                        mapFieldIndex2 = mapFieldIndex3;
                        objectsPosition3 = objectsPosition4 + 1;
                        z = true;
                    }
                }
                int i30 = i29;
                fieldOffset = (int) unsafe.objectFieldOffset(field);
                int objectsPosition5 = objectsPosition3;
                boolean hasHasBit = (result22 & 4096) == 4096 ? z : false;
                if (!hasHasBit || fieldType > 17) {
                    info = info2;
                    oneofCount2 = oneofCount;
                    presenceFieldOffset = 1048575;
                    next9 = next26;
                    i9 = i30;
                    presenceMaskShift = 0;
                } else {
                    i9 = i30 + 1;
                    int next28 = info2.charAt(i30);
                    if (next28 < 55296) {
                        info = info2;
                    } else {
                        int result25 = next28 & 8191;
                        int shift14 = 13;
                        while (true) {
                            i10 = i9 + 1;
                            next10 = info2.charAt(i9);
                            info = info2;
                            if (next10 < 55296) {
                                break;
                            }
                            result25 |= (next10 & 8191) << shift14;
                            shift14 += 13;
                            i9 = i10;
                            info2 = info;
                        }
                        next28 = result25 | (next10 << shift14);
                        i9 = i10;
                    }
                    int hasBitsIndex = next28;
                    int index3 = (oneofCount * 2) + (hasBitsIndex / 32);
                    java.lang.Object o3 = messageInfoObjects[index3];
                    oneofCount2 = oneofCount;
                    if (o3 instanceof java.lang.reflect.Field) {
                        hasBitsField = (java.lang.reflect.Field) o3;
                    } else {
                        hasBitsField = reflectField(messageClass, (java.lang.String) o3);
                        messageInfoObjects[index3] = hasBitsField;
                    }
                    next9 = next28;
                    presenceFieldOffset = (int) unsafe.objectFieldOffset(hasBitsField);
                    int presenceMaskShift2 = hasBitsIndex % 32;
                    presenceMaskShift = presenceMaskShift2;
                }
                if (fieldType >= 18 && fieldType <= 49) {
                    intArray[repeatedFieldIndex2] = fieldOffset;
                    repeatedFieldIndex2++;
                    i27 = i9;
                    objectsPosition2 = objectsPosition5;
                } else {
                    i27 = i9;
                    objectsPosition2 = objectsPosition5;
                }
            }
            int bufferIndex2 = bufferIndex + 1;
            buffer[bufferIndex] = fieldNumber;
            int bufferIndex3 = bufferIndex2 + 1;
            buffer[bufferIndex2] = ((result22 & 512) != 0 ? ENFORCE_UTF8_MASK : 0) | ((result22 & 256) != 0 ? REQUIRED_MASK : 0) | (fieldType << 20) | fieldOffset;
            bufferIndex = bufferIndex3 + 1;
            buffer[bufferIndex3] = (presenceMaskShift << 20) | presenceFieldOffset;
            info2 = info;
            oneofCount = oneofCount2;
            i17 = 55296;
        }
        int length2 = checkInitialized + mapFieldCount;
        return new com.google.protobuf.MessageSchema<>(buffer, objects, minFieldNumber, maxFieldNumber, messageInfo.getDefaultInstance(), isProto3, false, intArray, checkInitialized, length2, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private static java.lang.reflect.Field reflectField(java.lang.Class<?> messageClass, java.lang.String fieldName) {
        try {
            return messageClass.getDeclaredField(fieldName);
        } catch (java.lang.NoSuchFieldException e) {
            java.lang.reflect.Field[] fields = messageClass.getDeclaredFields();
            for (java.lang.reflect.Field field : fields) {
                if (fieldName.equals(field.getName())) {
                    return field;
                }
            }
            throw new java.lang.RuntimeException("Field " + fieldName + " for " + messageClass.getName() + " not found. Known fields are " + java.util.Arrays.toString(fields));
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:34:0x0087 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.protobuf.MessageSchema<T> newSchemaForMessageInfo(com.google.protobuf.StructuralMessageInfo r32, com.google.protobuf.NewInstanceSchema r33, com.google.protobuf.ListFieldSchema r34, com.google.protobuf.UnknownFieldSchema<?, ?> r35, com.google.protobuf.ExtensionSchema<?> r36, com.google.protobuf.MapFieldSchema r37) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.newSchemaForMessageInfo(com.google.protobuf.StructuralMessageInfo, com.google.protobuf.NewInstanceSchema, com.google.protobuf.ListFieldSchema, com.google.protobuf.UnknownFieldSchema, com.google.protobuf.ExtensionSchema, com.google.protobuf.MapFieldSchema):com.google.protobuf.MessageSchema");
    }

    private static void storeFieldData(com.google.protobuf.FieldInfo fi, int[] buffer, int bufferIndex, java.lang.Object[] objects) {
        int fieldOffset;
        int typeId;
        int typeId2;
        int presenceFieldOffset;
        int presenceFieldOffset2;
        com.google.protobuf.OneofInfo oneof = fi.getOneof();
        if (oneof != null) {
            typeId = fi.getType().id() + 51;
            fieldOffset = (int) com.google.protobuf.UnsafeUtil.objectFieldOffset(oneof.getValueField());
            typeId2 = (int) com.google.protobuf.UnsafeUtil.objectFieldOffset(oneof.getCaseField());
            presenceFieldOffset = 0;
        } else {
            com.google.protobuf.FieldType type = fi.getType();
            fieldOffset = (int) com.google.protobuf.UnsafeUtil.objectFieldOffset(fi.getField());
            int typeId3 = type.id();
            if (!type.isList() && !type.isMap()) {
                java.lang.reflect.Field presenceField = fi.getPresenceField();
                if (presenceField == null) {
                    presenceFieldOffset2 = 1048575;
                } else {
                    presenceFieldOffset2 = (int) com.google.protobuf.UnsafeUtil.objectFieldOffset(presenceField);
                }
                presenceFieldOffset = java.lang.Integer.numberOfTrailingZeros(fi.getPresenceMask());
                typeId = typeId3;
                typeId2 = presenceFieldOffset2;
            } else if (fi.getCachedSizeField() == null) {
                typeId = typeId3;
                typeId2 = 0;
                presenceFieldOffset = 0;
            } else {
                int presenceFieldOffset3 = (int) com.google.protobuf.UnsafeUtil.objectFieldOffset(fi.getCachedSizeField());
                typeId = typeId3;
                typeId2 = presenceFieldOffset3;
                presenceFieldOffset = 0;
            }
        }
        buffer[bufferIndex] = fi.getFieldNumber();
        buffer[bufferIndex + 1] = (fi.isEnforceUtf8() ? ENFORCE_UTF8_MASK : 0) | (fi.isRequired() ? REQUIRED_MASK : 0) | (typeId << 20) | fieldOffset;
        buffer[bufferIndex + 2] = (presenceFieldOffset << 20) | typeId2;
        java.lang.Object messageFieldClass = fi.getMessageFieldClass();
        if (fi.getMapDefaultEntry() != null) {
            objects[(bufferIndex / 3) * 2] = fi.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objects[((bufferIndex / 3) * 2) + 1] = messageFieldClass;
                return;
            } else {
                if (fi.getEnumVerifier() != null) {
                    objects[((bufferIndex / 3) * 2) + 1] = fi.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        if (messageFieldClass != null) {
            objects[((bufferIndex / 3) * 2) + 1] = messageFieldClass;
        } else if (fi.getEnumVerifier() != null) {
            objects[((bufferIndex / 3) * 2) + 1] = fi.getEnumVerifier();
        }
    }

    @Override // com.google.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    @Override // com.google.protobuf.Schema
    public boolean equals(T message, T other) {
        int bufferLength = this.buffer.length;
        for (int pos = 0; pos < bufferLength; pos += 3) {
            if (!equals(message, other, pos)) {
                return false;
            }
        }
        java.lang.Object messageUnknown = this.unknownFieldSchema.getFromMessage(message);
        java.lang.Object otherUnknown = this.unknownFieldSchema.getFromMessage(other);
        if (!messageUnknown.equals(otherUnknown)) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(message).equals(this.extensionSchema.getExtensions(other));
        }
        return true;
    }

    private boolean equals(T message, T other, int pos) {
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        switch (type(typeAndOffset)) {
            case 0:
                if (arePresentForEquals(message, other, pos) && java.lang.Double.doubleToLongBits(com.google.protobuf.UnsafeUtil.getDouble(message, offset)) == java.lang.Double.doubleToLongBits(com.google.protobuf.UnsafeUtil.getDouble(other, offset))) {
                    break;
                }
                break;
            case 1:
                if (arePresentForEquals(message, other, pos) && java.lang.Float.floatToIntBits(com.google.protobuf.UnsafeUtil.getFloat(message, offset)) == java.lang.Float.floatToIntBits(com.google.protobuf.UnsafeUtil.getFloat(other, offset))) {
                    break;
                }
                break;
            case 2:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getLong(message, offset) == com.google.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 3:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getLong(message, offset) == com.google.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 4:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getInt(message, offset) == com.google.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 5:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getLong(message, offset) == com.google.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 6:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getInt(message, offset) == com.google.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 7:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getBoolean(message, offset) == com.google.protobuf.UnsafeUtil.getBoolean(other, offset)) {
                    break;
                }
                break;
            case 8:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.SchemaUtil.safeEquals(com.google.protobuf.UnsafeUtil.getObject(message, offset), com.google.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 9:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.SchemaUtil.safeEquals(com.google.protobuf.UnsafeUtil.getObject(message, offset), com.google.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 10:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.SchemaUtil.safeEquals(com.google.protobuf.UnsafeUtil.getObject(message, offset), com.google.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 11:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getInt(message, offset) == com.google.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 12:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getInt(message, offset) == com.google.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 13:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getInt(message, offset) == com.google.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 14:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getLong(message, offset) == com.google.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 15:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getInt(message, offset) == com.google.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 16:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.UnsafeUtil.getLong(message, offset) == com.google.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 17:
                if (arePresentForEquals(message, other, pos) && com.google.protobuf.SchemaUtil.safeEquals(com.google.protobuf.UnsafeUtil.getObject(message, offset), com.google.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                if (isOneofCaseEqual(message, other, pos) && com.google.protobuf.SchemaUtil.safeEquals(com.google.protobuf.UnsafeUtil.getObject(message, offset), com.google.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // com.google.protobuf.Schema
    public int hashCode(T message) {
        int hashCode = 0;
        int bufferLength = this.buffer.length;
        for (int pos = 0; pos < bufferLength; pos += 3) {
            int typeAndOffset = typeAndOffsetAt(pos);
            int entryNumber = numberAt(pos);
            long offset = offset(typeAndOffset);
            switch (type(typeAndOffset)) {
                case 0:
                    hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(com.google.protobuf.UnsafeUtil.getDouble(message, offset)));
                    break;
                case 1:
                    hashCode = (hashCode * 53) + java.lang.Float.floatToIntBits(com.google.protobuf.UnsafeUtil.getFloat(message, offset));
                    break;
                case 2:
                    hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(com.google.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 3:
                    hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(com.google.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 4:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 5:
                    hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(com.google.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 6:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 7:
                    hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashBoolean(com.google.protobuf.UnsafeUtil.getBoolean(message, offset));
                    break;
                case 8:
                    int protoHash = hashCode * 53;
                    int hashCode2 = protoHash + ((java.lang.String) com.google.protobuf.UnsafeUtil.getObject(message, offset)).hashCode();
                    hashCode = hashCode2;
                    break;
                case 9:
                    int protoHash2 = 37;
                    java.lang.Object submessage = com.google.protobuf.UnsafeUtil.getObject(message, offset);
                    if (submessage != null) {
                        protoHash2 = submessage.hashCode();
                    }
                    hashCode = (hashCode * 53) + protoHash2;
                    break;
                case 10:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 11:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 12:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 13:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 14:
                    hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(com.google.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 15:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 16:
                    int protoHash3 = hashCode * 53;
                    int hashCode3 = protoHash3 + com.google.protobuf.Internal.hashLong(com.google.protobuf.UnsafeUtil.getLong(message, offset));
                    hashCode = hashCode3;
                    break;
                case 17:
                    int protoHash4 = 37;
                    java.lang.Object submessage2 = com.google.protobuf.UnsafeUtil.getObject(message, offset);
                    if (submessage2 != null) {
                        protoHash4 = submessage2.hashCode();
                    }
                    hashCode = (hashCode * 53) + protoHash4;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 50:
                    hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 51:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(oneofDoubleAt(message, offset)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + java.lang.Float.floatToIntBits(oneofFloatAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashBoolean(oneofBooleanAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + ((java.lang.String) com.google.protobuf.UnsafeUtil.getObject(message, offset)).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + oneofIntAt(message, offset);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
            }
        }
        int pos2 = hashCode * 53;
        int hashCode4 = pos2 + this.unknownFieldSchema.getFromMessage(message).hashCode();
        if (this.hasExtensions) {
            return (hashCode4 * 53) + this.extensionSchema.getExtensions(message).hashCode();
        }
        return hashCode4;
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T message, T other) {
        checkMutable(message);
        if (other == null) {
            throw new java.lang.NullPointerException();
        }
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(message, other, i);
        }
        com.google.protobuf.SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, message, other);
        if (this.hasExtensions) {
            com.google.protobuf.SchemaUtil.mergeExtensions(this.extensionSchema, message, other);
        }
    }

    private void mergeSingleField(T message, T other, int pos) {
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        int number = numberAt(pos);
        switch (type(typeAndOffset)) {
            case 0:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putDouble(message, offset, com.google.protobuf.UnsafeUtil.getDouble(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 1:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putFloat(message, offset, com.google.protobuf.UnsafeUtil.getFloat(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 2:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putLong(message, offset, com.google.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 3:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putLong(message, offset, com.google.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 4:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putInt(message, offset, com.google.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 5:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putLong(message, offset, com.google.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 6:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putInt(message, offset, com.google.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 7:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putBoolean(message, offset, com.google.protobuf.UnsafeUtil.getBoolean(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 8:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putObject(message, offset, com.google.protobuf.UnsafeUtil.getObject(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 9:
                mergeMessage(message, other, pos);
                break;
            case 10:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putObject(message, offset, com.google.protobuf.UnsafeUtil.getObject(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 11:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putInt(message, offset, com.google.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 12:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putInt(message, offset, com.google.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 13:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putInt(message, offset, com.google.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 14:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putLong(message, offset, com.google.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 15:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putInt(message, offset, com.google.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 16:
                if (isFieldPresent(other, pos)) {
                    com.google.protobuf.UnsafeUtil.putLong(message, offset, com.google.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 17:
                mergeMessage(message, other, pos);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(message, other, offset);
                break;
            case 50:
                com.google.protobuf.SchemaUtil.mergeMap(this.mapFieldSchema, message, other, offset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(other, number, pos)) {
                    com.google.protobuf.UnsafeUtil.putObject(message, offset, com.google.protobuf.UnsafeUtil.getObject(other, offset));
                    setOneofPresent(message, number, pos);
                    break;
                }
                break;
            case 60:
                mergeOneofMessage(message, other, pos);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(other, number, pos)) {
                    com.google.protobuf.UnsafeUtil.putObject(message, offset, com.google.protobuf.UnsafeUtil.getObject(other, offset));
                    setOneofPresent(message, number, pos);
                    break;
                }
                break;
            case 68:
                mergeOneofMessage(message, other, pos);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeMessage(T targetParent, T sourceParent, int pos) {
        if (!isFieldPresent(sourceParent, pos)) {
            return;
        }
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        sun.misc.Unsafe unsafe = UNSAFE;
        java.lang.Object source = unsafe.getObject(sourceParent, offset);
        if (source == null) {
            throw new java.lang.IllegalStateException("Source subfield " + numberAt(pos) + " is present but null: " + sourceParent);
        }
        com.google.protobuf.Schema messageFieldSchema = getMessageFieldSchema(pos);
        if (!isFieldPresent(targetParent, pos)) {
            if (!isMutable(source)) {
                unsafe.putObject(targetParent, offset, source);
            } else {
                java.lang.Object copyOfSource = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(copyOfSource, source);
                unsafe.putObject(targetParent, offset, copyOfSource);
            }
            setFieldPresent(targetParent, pos);
            return;
        }
        java.lang.Object target = unsafe.getObject(targetParent, offset);
        if (!isMutable(target)) {
            java.lang.Object newInstance = messageFieldSchema.newInstance();
            messageFieldSchema.mergeFrom(newInstance, target);
            unsafe.putObject(targetParent, offset, newInstance);
            target = newInstance;
        }
        messageFieldSchema.mergeFrom(target, source);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void mergeOneofMessage(T targetParent, T sourceParent, int pos) {
        int number = numberAt(pos);
        if (!isOneofPresent(sourceParent, number, pos)) {
            return;
        }
        long offset = offset(typeAndOffsetAt(pos));
        sun.misc.Unsafe unsafe = UNSAFE;
        java.lang.Object source = unsafe.getObject(sourceParent, offset);
        if (source == null) {
            throw new java.lang.IllegalStateException("Source subfield " + numberAt(pos) + " is present but null: " + sourceParent);
        }
        com.google.protobuf.Schema messageFieldSchema = getMessageFieldSchema(pos);
        if (!isOneofPresent(targetParent, number, pos)) {
            if (!isMutable(source)) {
                unsafe.putObject(targetParent, offset, source);
            } else {
                java.lang.Object copyOfSource = messageFieldSchema.newInstance();
                messageFieldSchema.mergeFrom(copyOfSource, source);
                unsafe.putObject(targetParent, offset, copyOfSource);
            }
            setOneofPresent(targetParent, number, pos);
            return;
        }
        java.lang.Object target = unsafe.getObject(targetParent, offset);
        if (!isMutable(target)) {
            java.lang.Object newInstance = messageFieldSchema.newInstance();
            messageFieldSchema.mergeFrom(newInstance, target);
            unsafe.putObject(targetParent, offset, newInstance);
            target = newInstance;
        }
        messageFieldSchema.mergeFrom(target, source);
    }

    @Override // com.google.protobuf.Schema
    public int getSerializedSize(T message) {
        return this.proto3 ? getSerializedSizeProto3(message) : getSerializedSizeProto2(message);
    }

    private int getSerializedSizeProto2(T message) {
        int currentPresenceFieldOffset;
        int size = 0;
        sun.misc.Unsafe unsafe = UNSAFE;
        int currentPresenceFieldOffset2 = 1048575;
        int currentPresenceField = 0;
        int i = 0;
        while (i < this.buffer.length) {
            int typeAndOffset = typeAndOffsetAt(i);
            int number = numberAt(i);
            int fieldType = type(typeAndOffset);
            int presenceMaskAndOffset = 0;
            int presenceMask = 0;
            if (fieldType > 17) {
                if (this.useCachedSizeField && fieldType >= com.google.protobuf.FieldType.DOUBLE_LIST_PACKED.id() && fieldType <= com.google.protobuf.FieldType.SINT64_LIST_PACKED.id()) {
                    presenceMaskAndOffset = this.buffer[i + 2] & 1048575;
                }
            } else {
                presenceMaskAndOffset = this.buffer[i + 2];
                int presenceFieldOffset = presenceMaskAndOffset & 1048575;
                presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                if (presenceFieldOffset != currentPresenceFieldOffset2) {
                    currentPresenceFieldOffset2 = presenceFieldOffset;
                    currentPresenceField = unsafe.getInt(message, presenceFieldOffset);
                }
            }
            long offset = offset(typeAndOffset);
            switch (fieldType) {
                case 0:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset3 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset3 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        break;
                    }
                case 1:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset4 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset4 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        break;
                    }
                case 2:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset5 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset5 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeInt64Size(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 3:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset6 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset6 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeUInt64Size(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 4:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset7 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset7 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeInt32Size(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 5:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset8 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset8 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        break;
                    }
                case 6:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset9 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset9 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        break;
                    }
                case 7:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset10 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset10 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        break;
                    }
                case 8:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset11 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset11 == 0) {
                        break;
                    } else {
                        java.lang.Object value = unsafe.getObject(message, offset);
                        if (value instanceof com.google.protobuf.ByteString) {
                            size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) value);
                            break;
                        } else {
                            size += com.google.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value);
                            break;
                        }
                    }
                case 9:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset12 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset12 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.SchemaUtil.computeSizeMessage(number, unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    }
                case 10:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset13 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset13 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) unsafe.getObject(message, offset));
                        break;
                    }
                case 11:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset14 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset14 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeUInt32Size(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 12:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset15 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset15 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeEnumSize(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 13:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset16 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset16 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        break;
                    }
                case 14:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset17 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset17 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        break;
                    }
                case 15:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset18 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset18 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSInt32Size(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 16:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset19 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset19 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSInt64Size(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 17:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset20 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset20 == 0) {
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.protobuf.MessageLite) unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    }
                case 18:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 19:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 20:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeInt64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 21:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeUInt64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 22:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeInt32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 23:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 24:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 25:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeBoolList(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 26:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeStringList(number, (java.util.List) unsafe.getObject(message, offset));
                    break;
                case 27:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeMessageList(number, (java.util.List) unsafe.getObject(message, offset), getMessageFieldSchema(i));
                    break;
                case 28:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeByteStringList(number, (java.util.List) unsafe.getObject(message, offset));
                    break;
                case 29:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeUInt32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 30:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeEnumList(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 31:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 32:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 33:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeSInt32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 34:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeSInt64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 35:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize = com.google.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize2 = com.google.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize2 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize2);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize2) + fieldSize2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize3 = com.google.protobuf.SchemaUtil.computeSizeInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize3 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize3);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize3) + fieldSize3;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize4 = com.google.protobuf.SchemaUtil.computeSizeUInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize4 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize4);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize4) + fieldSize4;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize5 = com.google.protobuf.SchemaUtil.computeSizeInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize5 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize5);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize5) + fieldSize5;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize6 = com.google.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize6 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize6);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize6) + fieldSize6;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize7 = com.google.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize7 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize7);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize7) + fieldSize7;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize8 = com.google.protobuf.SchemaUtil.computeSizeBoolListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize8 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize8);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize8) + fieldSize8;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize9 = com.google.protobuf.SchemaUtil.computeSizeUInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize9 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize9);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize9) + fieldSize9;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize10 = com.google.protobuf.SchemaUtil.computeSizeEnumListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize10 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize10);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize10) + fieldSize10;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize11 = com.google.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize11 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize11);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize11) + fieldSize11;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize12 = com.google.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize12 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize12);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize12) + fieldSize12;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize13 = com.google.protobuf.SchemaUtil.computeSizeSInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize13 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize13);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize13) + fieldSize13;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize14 = com.google.protobuf.SchemaUtil.computeSizeSInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize14 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize14);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize14) + fieldSize14;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.protobuf.SchemaUtil.computeSizeGroupList(number, (java.util.List) unsafe.getObject(message, offset), getMessageFieldSchema(i));
                    break;
                case 50:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += this.mapFieldSchema.getSerializedSize(number, unsafe.getObject(message, offset), getMapFieldDefaultEntry(i));
                    break;
                case 51:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 52:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 53:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeInt64Size(number, oneofLongAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 54:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeUInt64Size(number, oneofLongAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 55:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeInt32Size(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 56:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 57:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 58:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 59:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        java.lang.Object value2 = unsafe.getObject(message, offset);
                        if (value2 instanceof com.google.protobuf.ByteString) {
                            size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) value2);
                        } else {
                            size += com.google.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value2);
                        }
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 60:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.SchemaUtil.computeSizeMessage(number, unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 61:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) unsafe.getObject(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 62:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeUInt32Size(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 63:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeEnumSize(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 64:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 65:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 66:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSInt32Size(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 67:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeSInt64Size(number, oneofLongAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 68:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.protobuf.MessageLite) unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                default:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    break;
            }
            i += 3;
            currentPresenceFieldOffset2 = currentPresenceFieldOffset;
        }
        int size2 = size + getUnknownFieldsSerializedSize(this.unknownFieldSchema, message);
        if (this.hasExtensions) {
            return size2 + this.extensionSchema.getExtensions(message).getSerializedSize();
        }
        return size2;
    }

    private int getSerializedSizeProto3(T message) {
        sun.misc.Unsafe unsafe = UNSAFE;
        int size = 0;
        for (int i = 0; i < this.buffer.length; i += 3) {
            int typeAndOffset = typeAndOffsetAt(i);
            int fieldType = type(typeAndOffset);
            int number = numberAt(i);
            long offset = offset(typeAndOffset);
            int cachedSizeOffset = (fieldType < com.google.protobuf.FieldType.DOUBLE_LIST_PACKED.id() || fieldType > com.google.protobuf.FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i + 2] & 1048575;
            switch (fieldType) {
                case 0:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeInt64Size(number, com.google.protobuf.UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeUInt64Size(number, com.google.protobuf.UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeInt32Size(number, com.google.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (isFieldPresent(message, i)) {
                        java.lang.Object value = com.google.protobuf.UnsafeUtil.getObject(message, offset);
                        if (value instanceof com.google.protobuf.ByteString) {
                            size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) value);
                            break;
                        } else {
                            size += com.google.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.SchemaUtil.computeSizeMessage(number, com.google.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) com.google.protobuf.UnsafeUtil.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeUInt32Size(number, com.google.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeEnumSize(number, com.google.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSInt32Size(number, com.google.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSInt64Size(number, com.google.protobuf.UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (isFieldPresent(message, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.protobuf.MessageLite) com.google.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                    break;
                case 19:
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                    break;
                case 20:
                    size += com.google.protobuf.SchemaUtil.computeSizeInt64List(number, listAt(message, offset), false);
                    break;
                case 21:
                    size += com.google.protobuf.SchemaUtil.computeSizeUInt64List(number, listAt(message, offset), false);
                    break;
                case 22:
                    size += com.google.protobuf.SchemaUtil.computeSizeInt32List(number, listAt(message, offset), false);
                    break;
                case 23:
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                    break;
                case 24:
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                    break;
                case 25:
                    size += com.google.protobuf.SchemaUtil.computeSizeBoolList(number, listAt(message, offset), false);
                    break;
                case 26:
                    size += com.google.protobuf.SchemaUtil.computeSizeStringList(number, listAt(message, offset));
                    break;
                case 27:
                    size += com.google.protobuf.SchemaUtil.computeSizeMessageList(number, listAt(message, offset), getMessageFieldSchema(i));
                    break;
                case 28:
                    size += com.google.protobuf.SchemaUtil.computeSizeByteStringList(number, listAt(message, offset));
                    break;
                case 29:
                    size += com.google.protobuf.SchemaUtil.computeSizeUInt32List(number, listAt(message, offset), false);
                    break;
                case 30:
                    size += com.google.protobuf.SchemaUtil.computeSizeEnumList(number, listAt(message, offset), false);
                    break;
                case 31:
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                    break;
                case 32:
                    size += com.google.protobuf.SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                    break;
                case 33:
                    size += com.google.protobuf.SchemaUtil.computeSizeSInt32List(number, listAt(message, offset), false);
                    break;
                case 34:
                    size += com.google.protobuf.SchemaUtil.computeSizeSInt64List(number, listAt(message, offset), false);
                    break;
                case 35:
                    int fieldSize = com.google.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                        break;
                    }
                case 36:
                    int fieldSize2 = com.google.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize2 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize2);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize2) + fieldSize2;
                        break;
                    }
                case 37:
                    int fieldSize3 = com.google.protobuf.SchemaUtil.computeSizeInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize3 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize3);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize3) + fieldSize3;
                        break;
                    }
                case 38:
                    int fieldSize4 = com.google.protobuf.SchemaUtil.computeSizeUInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize4 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize4);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize4) + fieldSize4;
                        break;
                    }
                case 39:
                    int fieldSize5 = com.google.protobuf.SchemaUtil.computeSizeInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize5 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize5);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize5) + fieldSize5;
                        break;
                    }
                case 40:
                    int fieldSize6 = com.google.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize6 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize6);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize6) + fieldSize6;
                        break;
                    }
                case 41:
                    int fieldSize7 = com.google.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize7 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize7);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize7) + fieldSize7;
                        break;
                    }
                case 42:
                    int fieldSize8 = com.google.protobuf.SchemaUtil.computeSizeBoolListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize8 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize8);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize8) + fieldSize8;
                        break;
                    }
                case 43:
                    int fieldSize9 = com.google.protobuf.SchemaUtil.computeSizeUInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize9 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize9);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize9) + fieldSize9;
                        break;
                    }
                case 44:
                    int fieldSize10 = com.google.protobuf.SchemaUtil.computeSizeEnumListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize10 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize10);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize10) + fieldSize10;
                        break;
                    }
                case 45:
                    int fieldSize11 = com.google.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize11 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize11);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize11) + fieldSize11;
                        break;
                    }
                case 46:
                    int fieldSize12 = com.google.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize12 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize12);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize12) + fieldSize12;
                        break;
                    }
                case 47:
                    int fieldSize13 = com.google.protobuf.SchemaUtil.computeSizeSInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize13 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize13);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize13) + fieldSize13;
                        break;
                    }
                case 48:
                    int fieldSize14 = com.google.protobuf.SchemaUtil.computeSizeSInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize14 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize14);
                        }
                        size += com.google.protobuf.CodedOutputStream.computeTagSize(number) + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize14) + fieldSize14;
                        break;
                    }
                case 49:
                    size += com.google.protobuf.SchemaUtil.computeSizeGroupList(number, listAt(message, offset), getMessageFieldSchema(i));
                    break;
                case 50:
                    size += this.mapFieldSchema.getSerializedSize(number, com.google.protobuf.UnsafeUtil.getObject(message, offset), getMapFieldDefaultEntry(i));
                    break;
                case 51:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeInt64Size(number, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeUInt64Size(number, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeInt32Size(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, number, i)) {
                        java.lang.Object value2 = com.google.protobuf.UnsafeUtil.getObject(message, offset);
                        if (value2 instanceof com.google.protobuf.ByteString) {
                            size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) value2);
                            break;
                        } else {
                            size += com.google.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value2);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.SchemaUtil.computeSizeMessage(number, com.google.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.protobuf.ByteString) com.google.protobuf.UnsafeUtil.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeUInt32Size(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeEnumSize(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSInt32Size(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeSInt64Size(number, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.protobuf.MessageLite) com.google.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        return size + getUnknownFieldsSerializedSize(this.unknownFieldSchema, message);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(com.google.protobuf.UnknownFieldSchema<UT, UB> schema, T message) {
        UT unknowns = schema.getFromMessage(message);
        return schema.getSerializedSize(unknowns);
    }

    private static java.util.List<?> listAt(java.lang.Object message, long offset) {
        return (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset);
    }

    @Override // com.google.protobuf.Schema
    public void writeTo(T message, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (writer.fieldOrder() == com.google.protobuf.Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(message, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(message, writer);
        } else {
            writeFieldsInAscendingOrderProto2(message, writer);
        }
    }

    private void writeFieldsInAscendingOrderProto2(T message, com.google.protobuf.Writer writer) throws java.io.IOException {
        java.util.Map.Entry nextExtension;
        int currentPresenceFieldOffset;
        java.util.Iterator<? extends java.util.Map.Entry<?, ?>> extensionIterator = null;
        java.util.Map.Entry nextExtension2 = null;
        if (this.hasExtensions) {
            com.google.protobuf.FieldSet<T> extensions = this.extensionSchema.getExtensions(message);
            if (!extensions.isEmpty()) {
                extensionIterator = extensions.iterator();
                nextExtension2 = extensionIterator.next();
            }
        }
        int currentPresenceFieldOffset2 = 1048575;
        int currentPresenceField = 0;
        int bufferLength = this.buffer.length;
        sun.misc.Unsafe unsafe = UNSAFE;
        int pos = 0;
        while (pos < bufferLength) {
            int typeAndOffset = typeAndOffsetAt(pos);
            int number = numberAt(pos);
            int fieldType = type(typeAndOffset);
            int presenceMask = 0;
            java.util.Map.Entry nextExtension3 = nextExtension2;
            if (fieldType > 17) {
                nextExtension = nextExtension3;
            } else {
                int presenceMaskAndOffset = this.buffer[pos + 2];
                int presenceFieldOffset = 1048575 & presenceMaskAndOffset;
                if (presenceFieldOffset != currentPresenceFieldOffset2) {
                    currentPresenceField = unsafe.getInt(message, presenceFieldOffset);
                    currentPresenceFieldOffset2 = presenceFieldOffset;
                }
                presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                nextExtension = nextExtension3;
            }
            while (nextExtension != null && this.extensionSchema.extensionNumber(nextExtension) <= number) {
                this.extensionSchema.serializeExtension(writer, nextExtension);
                nextExtension = extensionIterator.hasNext() ? extensionIterator.next() : null;
            }
            java.util.Map.Entry nextExtension4 = nextExtension;
            int currentPresenceFieldOffset3 = currentPresenceFieldOffset2;
            long offset = offset(typeAndOffset);
            int bufferLength2 = bufferLength;
            switch (fieldType) {
                case 0:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeDouble(number, doubleAt(message, offset));
                        break;
                    }
                case 1:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeFloat(number, floatAt(message, offset));
                        break;
                    }
                case 2:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeInt64(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 3:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeUInt64(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 4:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeInt32(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 5:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeFixed64(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 6:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeFixed32(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 7:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeBool(number, booleanAt(message, offset));
                        break;
                    }
                case 8:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writeString(number, unsafe.getObject(message, offset), writer);
                        break;
                    }
                case 9:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        java.lang.Object value = unsafe.getObject(message, offset);
                        writer.writeMessage(number, value, getMessageFieldSchema(pos));
                        break;
                    }
                case 10:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeBytes(number, (com.google.protobuf.ByteString) unsafe.getObject(message, offset));
                        break;
                    }
                case 11:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeUInt32(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 12:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeEnum(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 13:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeSFixed32(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 14:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeSFixed64(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 15:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeSInt32(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 16:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeSInt64(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 17:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if ((currentPresenceField & presenceMask) == 0) {
                        break;
                    } else {
                        writer.writeGroup(number, unsafe.getObject(message, offset), getMessageFieldSchema(pos));
                        break;
                    }
                case 18:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset4 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeDoubleList(currentPresenceFieldOffset4, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 19:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset5 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeFloatList(currentPresenceFieldOffset5, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 20:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset6 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeInt64List(currentPresenceFieldOffset6, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 21:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset7 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeUInt64List(currentPresenceFieldOffset7, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 22:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset8 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeInt32List(currentPresenceFieldOffset8, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 23:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset9 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeFixed64List(currentPresenceFieldOffset9, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 24:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset10 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeFixed32List(currentPresenceFieldOffset10, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 25:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset11 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeBoolList(currentPresenceFieldOffset11, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 26:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeStringList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer);
                    break;
                case 27:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeMessageList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, getMessageFieldSchema(pos));
                    break;
                case 28:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeBytesList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer);
                    break;
                case 29:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset12 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeUInt32List(currentPresenceFieldOffset12, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 30:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset13 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeEnumList(currentPresenceFieldOffset13, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 31:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset14 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeSFixed32List(currentPresenceFieldOffset14, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 32:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset15 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeSFixed64List(currentPresenceFieldOffset15, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 33:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset16 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeSInt32List(currentPresenceFieldOffset16, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 34:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset17 = numberAt(pos);
                    com.google.protobuf.SchemaUtil.writeSInt64List(currentPresenceFieldOffset17, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 35:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 36:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 37:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 38:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 39:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 40:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 41:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 42:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 43:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 44:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 45:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 46:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 47:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 48:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 49:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.protobuf.SchemaUtil.writeGroupList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, getMessageFieldSchema(pos));
                    break;
                case 50:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    writeMapHelper(writer, number, unsafe.getObject(message, offset), pos);
                    break;
                case 51:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeDouble(number, oneofDoubleAt(message, offset));
                        break;
                    }
                case 52:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeFloat(number, oneofFloatAt(message, offset));
                        break;
                    }
                case 53:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeInt64(number, oneofLongAt(message, offset));
                        break;
                    }
                case 54:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeUInt64(number, oneofLongAt(message, offset));
                        break;
                    }
                case 55:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeInt32(number, oneofIntAt(message, offset));
                        break;
                    }
                case 56:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeFixed64(number, oneofLongAt(message, offset));
                        break;
                    }
                case 57:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeFixed32(number, oneofIntAt(message, offset));
                        break;
                    }
                case 58:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeBool(number, oneofBooleanAt(message, offset));
                        break;
                    }
                case 59:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writeString(number, unsafe.getObject(message, offset), writer);
                        break;
                    }
                case 60:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        java.lang.Object value2 = unsafe.getObject(message, offset);
                        writer.writeMessage(number, value2, getMessageFieldSchema(pos));
                        break;
                    }
                case 61:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeBytes(number, (com.google.protobuf.ByteString) unsafe.getObject(message, offset));
                        break;
                    }
                case 62:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeUInt32(number, oneofIntAt(message, offset));
                        break;
                    }
                case 63:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeEnum(number, oneofIntAt(message, offset));
                        break;
                    }
                case 64:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeSFixed32(number, oneofIntAt(message, offset));
                        break;
                    }
                case 65:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeSFixed64(number, oneofLongAt(message, offset));
                        break;
                    }
                case 66:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeSInt32(number, oneofIntAt(message, offset));
                        break;
                    }
                case 67:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    if (!isOneofPresent(message, number, pos)) {
                        break;
                    } else {
                        writer.writeSInt64(number, oneofLongAt(message, offset));
                        break;
                    }
                case 68:
                    if (!isOneofPresent(message, number, pos)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset3;
                        break;
                    } else {
                        currentPresenceFieldOffset = currentPresenceFieldOffset3;
                        writer.writeGroup(number, unsafe.getObject(message, offset), getMessageFieldSchema(pos));
                        break;
                    }
                default:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    break;
            }
            pos += 3;
            currentPresenceFieldOffset2 = currentPresenceFieldOffset;
            nextExtension2 = nextExtension4;
            bufferLength = bufferLength2;
        }
        while (nextExtension2 != null) {
            this.extensionSchema.serializeExtension(writer, nextExtension2);
            nextExtension2 = extensionIterator.hasNext() ? extensionIterator.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, message, writer);
    }

    private void writeFieldsInAscendingOrderProto3(T message, com.google.protobuf.Writer writer) throws java.io.IOException {
        java.util.Iterator<? extends java.util.Map.Entry<?, ?>> extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if (this.hasExtensions) {
            com.google.protobuf.FieldSet<T> extensions = this.extensionSchema.getExtensions(message);
            if (!extensions.isEmpty()) {
                extensionIterator = extensions.iterator();
                nextExtension = extensionIterator.next();
            }
        }
        int bufferLength = this.buffer.length;
        for (int pos = 0; pos < bufferLength; pos += 3) {
            int typeAndOffset = typeAndOffsetAt(pos);
            int number = numberAt(pos);
            while (nextExtension != null && this.extensionSchema.extensionNumber(nextExtension) <= number) {
                this.extensionSchema.serializeExtension(writer, nextExtension);
                nextExtension = extensionIterator.hasNext() ? extensionIterator.next() : null;
            }
            switch (type(typeAndOffset)) {
                case 0:
                    if (isFieldPresent(message, pos)) {
                        writer.writeDouble(number, doubleAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (isFieldPresent(message, pos)) {
                        writer.writeFloat(number, floatAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (isFieldPresent(message, pos)) {
                        writer.writeInt64(number, longAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (isFieldPresent(message, pos)) {
                        writer.writeUInt64(number, longAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (isFieldPresent(message, pos)) {
                        writer.writeInt32(number, intAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (isFieldPresent(message, pos)) {
                        writer.writeFixed64(number, longAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (isFieldPresent(message, pos)) {
                        writer.writeFixed32(number, intAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (isFieldPresent(message, pos)) {
                        writer.writeBool(number, booleanAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (isFieldPresent(message, pos)) {
                        writeString(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (isFieldPresent(message, pos)) {
                        java.lang.Object value = com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                        writer.writeMessage(number, value, getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (isFieldPresent(message, pos)) {
                        writer.writeBytes(number, (com.google.protobuf.ByteString) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (isFieldPresent(message, pos)) {
                        writer.writeUInt32(number, intAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (isFieldPresent(message, pos)) {
                        writer.writeEnum(number, intAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (isFieldPresent(message, pos)) {
                        writer.writeSFixed32(number, intAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (isFieldPresent(message, pos)) {
                        writer.writeSFixed64(number, longAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (isFieldPresent(message, pos)) {
                        writer.writeSInt32(number, intAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (isFieldPresent(message, pos)) {
                        writer.writeSInt64(number, longAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (isFieldPresent(message, pos)) {
                        writer.writeGroup(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    com.google.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 19:
                    com.google.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 20:
                    com.google.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 21:
                    com.google.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 22:
                    com.google.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 23:
                    com.google.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 24:
                    com.google.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 25:
                    com.google.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 26:
                    com.google.protobuf.SchemaUtil.writeStringList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                    break;
                case 27:
                    com.google.protobuf.SchemaUtil.writeMessageList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                    break;
                case 28:
                    com.google.protobuf.SchemaUtil.writeBytesList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                    break;
                case 29:
                    com.google.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 30:
                    com.google.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 31:
                    com.google.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 32:
                    com.google.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 33:
                    com.google.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 34:
                    com.google.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 35:
                    com.google.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 36:
                    com.google.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 37:
                    com.google.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 38:
                    com.google.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 39:
                    com.google.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 40:
                    com.google.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 41:
                    com.google.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 42:
                    com.google.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 43:
                    com.google.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 44:
                    com.google.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 45:
                    com.google.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 46:
                    com.google.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 47:
                    com.google.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 48:
                    com.google.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 49:
                    com.google.protobuf.SchemaUtil.writeGroupList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                    break;
                case 50:
                    writeMapHelper(writer, number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), pos);
                    break;
                case 51:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeDouble(number, oneofDoubleAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeFloat(number, oneofFloatAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeUInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeBool(number, oneofBooleanAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, number, pos)) {
                        writeString(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, number, pos)) {
                        java.lang.Object value2 = com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                        writer.writeMessage(number, value2, getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeBytes(number, (com.google.protobuf.ByteString) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeUInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeEnum(number, oneofIntAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeSFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeSFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeSInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeSInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeGroup(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
            }
        }
        while (nextExtension != null) {
            this.extensionSchema.serializeExtension(writer, nextExtension);
            nextExtension = extensionIterator.hasNext() ? extensionIterator.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, message, writer);
    }

    private void writeFieldsInDescendingOrder(T message, com.google.protobuf.Writer writer) throws java.io.IOException {
        writeUnknownInMessageTo(this.unknownFieldSchema, message, writer);
        java.util.Iterator<? extends java.util.Map.Entry<?, ?>> extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if (this.hasExtensions) {
            com.google.protobuf.FieldSet<T> extensions = this.extensionSchema.getExtensions(message);
            if (!extensions.isEmpty()) {
                extensionIterator = extensions.descendingIterator();
                nextExtension = extensionIterator.next();
            }
        }
        int pos = this.buffer.length;
        while (true) {
            pos -= 3;
            if (pos >= 0) {
                int typeAndOffset = typeAndOffsetAt(pos);
                int number = numberAt(pos);
                while (nextExtension != null && this.extensionSchema.extensionNumber(nextExtension) > number) {
                    this.extensionSchema.serializeExtension(writer, nextExtension);
                    nextExtension = extensionIterator.hasNext() ? extensionIterator.next() : null;
                }
                switch (type(typeAndOffset)) {
                    case 0:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeDouble(number, doubleAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 1:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeFloat(number, floatAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 2:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeInt64(number, longAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 3:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeUInt64(number, longAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 4:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeInt32(number, intAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 5:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeFixed64(number, longAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 6:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeFixed32(number, intAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 7:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeBool(number, booleanAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 8:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writeString(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                            break;
                        }
                    case 9:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            java.lang.Object value = com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                            writer.writeMessage(number, value, getMessageFieldSchema(pos));
                            break;
                        }
                    case 10:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeBytes(number, (com.google.protobuf.ByteString) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
                            break;
                        }
                    case 11:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeUInt32(number, intAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 12:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeEnum(number, intAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 13:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeSFixed32(number, intAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 14:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeSFixed64(number, longAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 15:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeSInt32(number, intAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 16:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeSInt64(number, longAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 17:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeGroup(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                            break;
                        }
                    case 18:
                        com.google.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 19:
                        com.google.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 20:
                        com.google.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 21:
                        com.google.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 22:
                        com.google.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 23:
                        com.google.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 24:
                        com.google.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 25:
                        com.google.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 26:
                        com.google.protobuf.SchemaUtil.writeStringList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    case 27:
                        com.google.protobuf.SchemaUtil.writeMessageList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                        break;
                    case 28:
                        com.google.protobuf.SchemaUtil.writeBytesList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    case 29:
                        com.google.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 30:
                        com.google.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 31:
                        com.google.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 32:
                        com.google.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 33:
                        com.google.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 34:
                        com.google.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 35:
                        com.google.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 36:
                        com.google.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 37:
                        com.google.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 38:
                        com.google.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 39:
                        com.google.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 40:
                        com.google.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 41:
                        com.google.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 42:
                        com.google.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 43:
                        com.google.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 44:
                        com.google.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 45:
                        com.google.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 46:
                        com.google.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 47:
                        com.google.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 48:
                        com.google.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 49:
                        com.google.protobuf.SchemaUtil.writeGroupList(numberAt(pos), (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                        break;
                    case 50:
                        writeMapHelper(writer, number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), pos);
                        break;
                    case 51:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeDouble(number, oneofDoubleAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 52:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeFloat(number, oneofFloatAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 53:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 54:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeUInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 55:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 56:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 57:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 58:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeBool(number, oneofBooleanAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 59:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writeString(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                            break;
                        }
                    case 60:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            java.lang.Object value2 = com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                            writer.writeMessage(number, value2, getMessageFieldSchema(pos));
                            break;
                        }
                    case 61:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeBytes(number, (com.google.protobuf.ByteString) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
                            break;
                        }
                    case 62:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeUInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 63:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeEnum(number, oneofIntAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 64:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeSFixed32(number, oneofIntAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 65:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeSFixed64(number, oneofLongAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 66:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeSInt32(number, oneofIntAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 67:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeSInt64(number, oneofLongAt(message, offset(typeAndOffset)));
                            break;
                        }
                    case 68:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeGroup(number, com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                            break;
                        }
                }
            } else {
                while (nextExtension != null) {
                    this.extensionSchema.serializeExtension(writer, nextExtension);
                    nextExtension = extensionIterator.hasNext() ? extensionIterator.next() : null;
                }
                return;
            }
        }
    }

    private <K, V> void writeMapHelper(com.google.protobuf.Writer writer, int number, java.lang.Object mapField, int pos) throws java.io.IOException {
        if (mapField != null) {
            writer.writeMap(number, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos)), this.mapFieldSchema.forMapData(mapField));
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(com.google.protobuf.UnknownFieldSchema<UT, UB> schema, T message, com.google.protobuf.Writer writer) throws java.io.IOException {
        schema.writeTo(schema.getFromMessage(message), writer);
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T message, com.google.protobuf.Reader reader, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.lang.Throwable {
        if (extensionRegistry == null) {
            throw new java.lang.NullPointerException();
        }
        checkMutable(message);
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, message, reader, extensionRegistry);
    }

    /* JADX WARN: Code restructure failed: missing block: B:279:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cc, code lost:
    
        r10 = r20.checkInitializedCount;
        r11 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d2, code lost:
    
        if (r10 >= r20.repeatedFieldOffsetStart) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d4, code lost:
    
        r11 = filterMapUnknownEnumValues(r23, r20.intArray[r10], r11, r21, r23);
        r10 = r10 + 1;
        r5 = r5;
        r2 = r2;
        r3 = r3;
        r4 = r4;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f8, code lost:
    
        r14 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0100, code lost:
    
        if (r11 == null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0102, code lost:
    
        r7.setBuilderToMessage(r14, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0105, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x06fa A[Catch: all -> 0x0764, TRY_LEAVE, TryCatch #0 {all -> 0x0764, blocks: (B:174:0x06b6, B:191:0x06f4, B:193:0x06fa, B:206:0x0730, B:207:0x0735, B:72:0x014a, B:73:0x0160, B:74:0x0176, B:75:0x018c, B:76:0x01a2, B:78:0x01ac, B:81:0x01b3, B:82:0x01bd, B:83:0x01ce, B:84:0x01e4, B:85:0x01f5, B:86:0x020a, B:87:0x0213, B:88:0x0229, B:89:0x023f, B:90:0x0255, B:91:0x026b, B:92:0x0281, B:93:0x0297, B:94:0x02ad, B:71:0x0136), top: B:230:0x06b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x077b A[LOOP:2: B:224:0x0777->B:226:0x077b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:283:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends com.google.protobuf.FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(com.google.protobuf.UnknownFieldSchema<UT, UB> r21, com.google.protobuf.ExtensionSchema<ET> r22, T r23, com.google.protobuf.Reader r24, com.google.protobuf.ExtensionRegistryLite r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.mergeFromHelper(com.google.protobuf.UnknownFieldSchema, com.google.protobuf.ExtensionSchema, java.lang.Object, com.google.protobuf.Reader, com.google.protobuf.ExtensionRegistryLite):void");
    }

    static com.google.protobuf.UnknownFieldSetLite getMutableUnknownFields(java.lang.Object message) {
        com.google.protobuf.UnknownFieldSetLite unknownFields = ((com.google.protobuf.GeneratedMessageLite) message).unknownFields;
        if (unknownFields == com.google.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
            com.google.protobuf.UnknownFieldSetLite unknownFields2 = com.google.protobuf.UnknownFieldSetLite.newInstance();
            ((com.google.protobuf.GeneratedMessageLite) message).unknownFields = unknownFields2;
            return unknownFields2;
        }
        return unknownFields;
    }

    /* renamed from: com.google.protobuf.MessageSchema$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[com.google.protobuf.WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[com.google.protobuf.WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
        }
    }

    private int decodeMapEntryValue(byte[] data, int position, int limit, com.google.protobuf.WireFormat.FieldType fieldType, java.lang.Class<?> messageType, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        switch (com.google.protobuf.MessageSchema.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int position2 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = java.lang.Boolean.valueOf(registers.long1 != 0);
                return position2;
            case 2:
                return com.google.protobuf.ArrayDecoders.decodeBytes(data, position, registers);
            case 3:
                registers.object1 = java.lang.Double.valueOf(com.google.protobuf.ArrayDecoders.decodeDouble(data, position));
                return position + 8;
            case 4:
            case 5:
                registers.object1 = java.lang.Integer.valueOf(com.google.protobuf.ArrayDecoders.decodeFixed32(data, position));
                return position + 4;
            case 6:
            case 7:
                registers.object1 = java.lang.Long.valueOf(com.google.protobuf.ArrayDecoders.decodeFixed64(data, position));
                return position + 8;
            case 8:
                registers.object1 = java.lang.Float.valueOf(com.google.protobuf.ArrayDecoders.decodeFloat(data, position));
                return position + 4;
            case 9:
            case 10:
            case 11:
                int position3 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                registers.object1 = java.lang.Integer.valueOf(registers.int1);
                return position3;
            case 12:
            case 13:
                int position4 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = java.lang.Long.valueOf(registers.long1);
                return position4;
            case 14:
                return com.google.protobuf.ArrayDecoders.decodeMessageField(com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) messageType), data, position, limit, registers);
            case 15:
                int position5 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                registers.object1 = java.lang.Integer.valueOf(com.google.protobuf.CodedInputStream.decodeZigZag32(registers.int1));
                return position5;
            case 16:
                int position6 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = java.lang.Long.valueOf(com.google.protobuf.CodedInputStream.decodeZigZag64(registers.long1));
                return position6;
            case 17:
                return com.google.protobuf.ArrayDecoders.decodeStringRequireUtf8(data, position, registers);
            default:
                throw new java.lang.RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] data, int position, int limit, com.google.protobuf.MapEntryLite.Metadata<K, V> metadata, java.util.Map<K, V> map, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int tag;
        int position2;
        int position3;
        int length;
        int position4 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
        int wireType = registers.int1;
        if (wireType < 0 || wireType > limit - position4) {
            throw com.google.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        int end = position4 + wireType;
        K key = metadata.defaultKey;
        java.lang.Object obj = key;
        java.lang.Object obj2 = metadata.defaultValue;
        while (position4 < end) {
            int position5 = position4 + 1;
            int tag2 = data[position4];
            if (tag2 >= 0) {
                tag = tag2;
                position2 = position5;
            } else {
                int position6 = com.google.protobuf.ArrayDecoders.decodeVarint32(tag2, data, position5, registers);
                tag = registers.int1;
                position2 = position6;
            }
            int fieldNumber = tag >>> 3;
            int wireType2 = tag & 7;
            if (fieldNumber != 1) {
                if (fieldNumber != 2) {
                    position3 = position2;
                    length = wireType;
                } else if (wireType2 == metadata.valueType.getWireType()) {
                    int length2 = wireType;
                    position4 = decodeMapEntryValue(data, position2, limit, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    obj2 = registers.object1;
                    wireType = length2;
                } else {
                    position3 = position2;
                    length = wireType;
                }
                position4 = com.google.protobuf.ArrayDecoders.skipField(tag, data, position3, limit, registers);
                wireType = length;
            } else {
                position3 = position2;
                length = wireType;
                if (wireType2 != metadata.keyType.getWireType()) {
                    position4 = com.google.protobuf.ArrayDecoders.skipField(tag, data, position3, limit, registers);
                    wireType = length;
                } else {
                    position4 = decodeMapEntryValue(data, position3, limit, metadata.keyType, null, registers);
                    obj = registers.object1;
                    wireType = length;
                }
            }
        }
        if (position4 != end) {
            throw com.google.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return end;
    }

    private int parseRepeatedField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int bufferPosition, long typeAndOffset, int fieldType, long fieldOffset, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.protobuf.Internal.ProtobufList<?> list;
        int position2;
        int position3;
        sun.misc.Unsafe unsafe = UNSAFE;
        com.google.protobuf.Internal.ProtobufList<?> list2 = (com.google.protobuf.Internal.ProtobufList) unsafe.getObject(message, fieldOffset);
        if (list2.isModifiable()) {
            list = list2;
        } else {
            int size = list2.size();
            com.google.protobuf.Internal.ProtobufList<?> list3 = list2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(message, fieldOffset, list3);
            list = list3;
        }
        switch (fieldType) {
            case 18:
            case 35:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list4 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedDoubleList(data, position2, list4, registers);
                }
                if (wireType == 1) {
                    return com.google.protobuf.ArrayDecoders.decodeDoubleList(tag, data, position, limit, list4, registers);
                }
                break;
            case 19:
            case 36:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list5 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedFloatList(data, position2, list5, registers);
                }
                if (wireType == 5) {
                    return com.google.protobuf.ArrayDecoders.decodeFloatList(tag, data, position, limit, list5, registers);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list6 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedVarint64List(data, position2, list6, registers);
                }
                if (wireType == 0) {
                    return com.google.protobuf.ArrayDecoders.decodeVarint64List(tag, data, position, limit, list6, registers);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list7 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedVarint32List(data, position2, list7, registers);
                }
                if (wireType == 0) {
                    return com.google.protobuf.ArrayDecoders.decodeVarint32List(tag, data, position, limit, list7, registers);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list8 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedFixed64List(data, position2, list8, registers);
                }
                if (wireType == 1) {
                    return com.google.protobuf.ArrayDecoders.decodeFixed64List(tag, data, position, limit, list8, registers);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list9 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedFixed32List(data, position2, list9, registers);
                }
                if (wireType == 5) {
                    return com.google.protobuf.ArrayDecoders.decodeFixed32List(tag, data, position, limit, list9, registers);
                }
                break;
            case 25:
            case 42:
                position2 = position;
                com.google.protobuf.Internal.ProtobufList<?> list10 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedBoolList(data, position2, list10, registers);
                }
                if (wireType == 0) {
                    return com.google.protobuf.ArrayDecoders.decodeBoolList(tag, data, position, limit, list10, registers);
                }
                break;
            case 26:
                com.google.protobuf.Internal.ProtobufList<?> list11 = list;
                if (wireType != 2) {
                    position2 = position;
                    break;
                } else {
                    return (typeAndOffset & 536870912) == 0 ? com.google.protobuf.ArrayDecoders.decodeStringList(tag, data, position, limit, list11, registers) : com.google.protobuf.ArrayDecoders.decodeStringListRequireUtf8(tag, data, position, limit, list11, registers);
                }
            case 27:
                com.google.protobuf.Internal.ProtobufList<?> list12 = list;
                if (wireType != 2) {
                    position2 = position;
                    break;
                } else {
                    return com.google.protobuf.ArrayDecoders.decodeMessageList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, list12, registers);
                }
            case 28:
                com.google.protobuf.Internal.ProtobufList<?> list13 = list;
                if (wireType != 2) {
                    position2 = position;
                    break;
                } else {
                    return com.google.protobuf.ArrayDecoders.decodeBytesList(tag, data, position, limit, list13, registers);
                }
            case 30:
            case 44:
                com.google.protobuf.Internal.ProtobufList<?> list14 = list;
                if (wireType == 2) {
                    position3 = com.google.protobuf.ArrayDecoders.decodePackedVarint32List(data, position, list14, registers);
                } else if (wireType != 0) {
                    position2 = position;
                    break;
                } else {
                    position3 = com.google.protobuf.ArrayDecoders.decodeVarint32List(tag, data, position, limit, list14, registers);
                }
                com.google.protobuf.SchemaUtil.filterUnknownEnumList((java.lang.Object) message, number, (java.util.List<java.lang.Integer>) list14, getEnumFieldVerifier(bufferPosition), (java.lang.Object) null, (com.google.protobuf.UnknownFieldSchema<UT, java.lang.Object>) this.unknownFieldSchema);
                return position3;
            case 33:
            case 47:
                com.google.protobuf.Internal.ProtobufList<?> list15 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedSInt32List(data, position, list15, registers);
                }
                if (wireType != 0) {
                    position2 = position;
                    break;
                } else {
                    return com.google.protobuf.ArrayDecoders.decodeSInt32List(tag, data, position, limit, list15, registers);
                }
            case 34:
            case 48:
                com.google.protobuf.Internal.ProtobufList<?> list16 = list;
                if (wireType == 2) {
                    return com.google.protobuf.ArrayDecoders.decodePackedSInt64List(data, position, list16, registers);
                }
                if (wireType != 0) {
                    position2 = position;
                    break;
                } else {
                    return com.google.protobuf.ArrayDecoders.decodeSInt64List(tag, data, position, limit, list16, registers);
                }
            case 49:
                if (wireType != 3) {
                    position2 = position;
                    break;
                } else {
                    return com.google.protobuf.ArrayDecoders.decodeGroupList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, list, registers);
                }
            default:
                position2 = position;
                break;
        }
        return position2;
    }

    private <K, V> int parseMapField(T message, byte[] data, int position, int limit, int bufferPosition, long fieldOffset, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        java.lang.Object mapField;
        sun.misc.Unsafe unsafe = UNSAFE;
        java.lang.Object mapDefaultEntry = getMapFieldDefaultEntry(bufferPosition);
        java.lang.Object mapField2 = unsafe.getObject(message, fieldOffset);
        if (!this.mapFieldSchema.isImmutable(mapField2)) {
            mapField = mapField2;
        } else {
            java.lang.Object mapField3 = this.mapFieldSchema.newMapField(mapDefaultEntry);
            this.mapFieldSchema.mergeFrom(mapField3, mapField2);
            unsafe.putObject(message, fieldOffset, mapField3);
            mapField = mapField3;
        }
        return decodeMapEntry(data, position, limit, this.mapFieldSchema.forMapMetadata(mapDefaultEntry), this.mapFieldSchema.forMutableMapData(mapField), registers);
    }

    private int parseOneofField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int typeAndOffset, int fieldType, long fieldOffset, int bufferPosition, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        sun.misc.Unsafe unsafe = UNSAFE;
        long oneofCaseOffset = this.buffer[bufferPosition + 2] & 1048575;
        switch (fieldType) {
            case 51:
                if (wireType == 1) {
                    unsafe.putObject(message, fieldOffset, java.lang.Double.valueOf(com.google.protobuf.ArrayDecoders.decodeDouble(data, position)));
                    int position2 = position + 8;
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position2;
                }
                break;
            case 52:
                if (wireType == 5) {
                    unsafe.putObject(message, fieldOffset, java.lang.Float.valueOf(com.google.protobuf.ArrayDecoders.decodeFloat(data, position)));
                    int position3 = position + 4;
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position3;
                }
                break;
            case 53:
            case 54:
                if (wireType == 0) {
                    int position4 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe.putObject(message, fieldOffset, java.lang.Long.valueOf(registers.long1));
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position4;
                }
                break;
            case 55:
            case 62:
                if (wireType == 0) {
                    int position5 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                    unsafe.putObject(message, fieldOffset, java.lang.Integer.valueOf(registers.int1));
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position5;
                }
                break;
            case 56:
            case 65:
                if (wireType == 1) {
                    unsafe.putObject(message, fieldOffset, java.lang.Long.valueOf(com.google.protobuf.ArrayDecoders.decodeFixed64(data, position)));
                    int position6 = position + 8;
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position6;
                }
                break;
            case 57:
            case 64:
                if (wireType == 5) {
                    unsafe.putObject(message, fieldOffset, java.lang.Integer.valueOf(com.google.protobuf.ArrayDecoders.decodeFixed32(data, position)));
                    int position7 = position + 4;
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position7;
                }
                break;
            case 58:
                if (wireType == 0) {
                    int position8 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe.putObject(message, fieldOffset, java.lang.Boolean.valueOf(registers.long1 != 0));
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position8;
                }
                break;
            case 59:
                if (wireType != 2) {
                    break;
                } else {
                    int position9 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                    int length = registers.int1;
                    if (length == 0) {
                        unsafe.putObject(message, fieldOffset, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
                    } else {
                        if ((typeAndOffset & ENFORCE_UTF8_MASK) != 0 && !com.google.protobuf.Utf8.isValidUtf8(data, position9, position9 + length)) {
                            throw com.google.protobuf.InvalidProtocolBufferException.invalidUtf8();
                        }
                        java.lang.String value = new java.lang.String(data, position9, length, com.google.protobuf.Internal.UTF_8);
                        unsafe.putObject(message, fieldOffset, value);
                        position9 += length;
                    }
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position9;
                }
                break;
            case 60:
                if (wireType != 2) {
                    break;
                } else {
                    java.lang.Object current = mutableOneofMessageFieldForMerge(message, number, bufferPosition);
                    int position10 = com.google.protobuf.ArrayDecoders.mergeMessageField(current, getMessageFieldSchema(bufferPosition), data, position, limit, registers);
                    storeOneofMessageField(message, number, bufferPosition, current);
                    return position10;
                }
            case 61:
                if (wireType != 2) {
                    break;
                } else {
                    int position11 = com.google.protobuf.ArrayDecoders.decodeBytes(data, position, registers);
                    unsafe.putObject(message, fieldOffset, registers.object1);
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position11;
                }
            case 63:
                if (wireType != 0) {
                    break;
                } else {
                    int position12 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                    int enumValue = registers.int1;
                    com.google.protobuf.Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(bufferPosition);
                    if (enumVerifier == null || enumVerifier.isInRange(enumValue)) {
                        unsafe.putObject(message, fieldOffset, java.lang.Integer.valueOf(enumValue));
                        unsafe.putInt(message, oneofCaseOffset, number);
                        return position12;
                    }
                    getMutableUnknownFields(message).storeField(tag, java.lang.Long.valueOf(enumValue));
                    return position12;
                }
                break;
            case 66:
                if (wireType != 0) {
                    break;
                } else {
                    int position13 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                    unsafe.putObject(message, fieldOffset, java.lang.Integer.valueOf(com.google.protobuf.CodedInputStream.decodeZigZag32(registers.int1)));
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position13;
                }
            case 67:
                if (wireType != 0) {
                    break;
                } else {
                    int position14 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe.putObject(message, fieldOffset, java.lang.Long.valueOf(com.google.protobuf.CodedInputStream.decodeZigZag64(registers.long1)));
                    unsafe.putInt(message, oneofCaseOffset, number);
                    return position14;
                }
            case 68:
                if (wireType != 3) {
                    break;
                } else {
                    java.lang.Object current2 = mutableOneofMessageFieldForMerge(message, number, bufferPosition);
                    int endTag = (tag & (-8)) | 4;
                    int position15 = com.google.protobuf.ArrayDecoders.mergeGroupField(current2, getMessageFieldSchema(bufferPosition), data, position, limit, endTag, registers);
                    storeOneofMessageField(message, number, bufferPosition, current2);
                    return position15;
                }
        }
        return position;
    }

    private com.google.protobuf.Schema getMessageFieldSchema(int pos) {
        int index = (pos / 3) * 2;
        com.google.protobuf.Schema schema = (com.google.protobuf.Schema) this.objects[index];
        if (schema != null) {
            return schema;
        }
        com.google.protobuf.Schema schema2 = com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) this.objects[index + 1]);
        this.objects[index] = schema2;
        return schema2;
    }

    private java.lang.Object getMapFieldDefaultEntry(int pos) {
        return this.objects[(pos / 3) * 2];
    }

    private com.google.protobuf.Internal.EnumVerifier getEnumFieldVerifier(int pos) {
        return (com.google.protobuf.Internal.EnumVerifier) this.objects[((pos / 3) * 2) + 1];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0097. Please report as an issue. */
    int parseProto2Message(T message, byte[] data, int position, int limit, int endGroup, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        sun.misc.Unsafe unsafe;
        int i;
        com.google.protobuf.MessageSchema<T> messageSchema;
        int position2;
        int tag;
        T t;
        int tag2;
        int position3;
        int pos;
        int wireType;
        int tag3;
        int pos2;
        int position4;
        int currentPresenceField;
        com.google.protobuf.ArrayDecoders.Registers registers2;
        int position5;
        int currentPresenceFieldOffset;
        int currentPresenceFieldOffset2;
        int presenceFieldOffset;
        int tag4;
        int pos3;
        com.google.protobuf.MessageSchema<T> messageSchema2 = this;
        T t2 = message;
        byte[] bArr = data;
        int pos4 = limit;
        int wireType2 = endGroup;
        com.google.protobuf.ArrayDecoders.Registers registers3 = registers;
        checkMutable(message);
        sun.misc.Unsafe unsafe2 = UNSAFE;
        int tag5 = 0;
        int oldNumber = -1;
        int pos5 = 0;
        int currentPresenceFieldOffset3 = 1048575;
        int currentPresenceField2 = 0;
        int position6 = position;
        while (true) {
            if (position6 < pos4) {
                int position7 = position6 + 1;
                int tag6 = bArr[position6];
                if (tag6 >= 0) {
                    tag2 = tag6;
                    position3 = position7;
                } else {
                    int position8 = com.google.protobuf.ArrayDecoders.decodeVarint32(tag6, bArr, position7, registers3);
                    int tag7 = registers3.int1;
                    tag2 = tag7;
                    position3 = position8;
                }
                int position9 = tag2 >>> 3;
                int wireType3 = tag2 & 7;
                if (position9 > oldNumber) {
                    pos = messageSchema2.positionForFieldNumber(position9, pos5 / 3);
                } else {
                    int pos6 = messageSchema2.positionForFieldNumber(position9);
                    pos = pos6;
                }
                if (pos == -1) {
                    wireType = wireType3;
                    tag3 = tag2;
                    pos2 = 0;
                    position4 = position3;
                    currentPresenceField = currentPresenceField2;
                    unsafe = unsafe2;
                } else {
                    int typeAndOffset = messageSchema2.buffer[pos + 1];
                    int fieldType = type(typeAndOffset);
                    long fieldOffset = offset(typeAndOffset);
                    int tag8 = tag2;
                    if (fieldType <= 17) {
                        int presenceMaskAndOffset = messageSchema2.buffer[pos + 2];
                        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                        int presenceFieldOffset2 = presenceMaskAndOffset & 1048575;
                        if (presenceFieldOffset2 == currentPresenceFieldOffset3) {
                            position5 = position3;
                        } else {
                            if (currentPresenceFieldOffset3 == 1048575) {
                                position5 = position3;
                            } else {
                                position5 = position3;
                                unsafe2.putInt(t2, currentPresenceFieldOffset3, currentPresenceField2);
                            }
                            currentPresenceField2 = unsafe2.getInt(t2, presenceFieldOffset2);
                            currentPresenceFieldOffset3 = presenceFieldOffset2;
                        }
                        switch (fieldType) {
                            case 0:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                pos3 = pos;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset == 1) {
                                    com.google.protobuf.UnsafeUtil.putDouble(t2, fieldOffset, com.google.protobuf.ArrayDecoders.decodeDouble(data, currentPresenceFieldOffset2));
                                    position6 = currentPresenceFieldOffset2 + 8;
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    bArr = data;
                                    oldNumber = position9;
                                    pos5 = pos3;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                } else {
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 1:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                pos3 = pos;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset == 5) {
                                    com.google.protobuf.UnsafeUtil.putFloat(t2, fieldOffset, com.google.protobuf.ArrayDecoders.decodeFloat(data, currentPresenceFieldOffset2));
                                    position6 = currentPresenceFieldOffset2 + 4;
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    bArr = data;
                                    oldNumber = position9;
                                    pos5 = pos3;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                } else {
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 2:
                            case 3:
                                int pos7 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 0) {
                                    pos3 = pos7;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    int position10 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, currentPresenceFieldOffset2, registers3);
                                    unsafe2.putLong(message, fieldOffset, registers3.long1);
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    bArr = data;
                                    position6 = position10;
                                    oldNumber = position9;
                                    pos5 = pos7;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                }
                            case 4:
                            case 11:
                                int pos8 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset == 0) {
                                    position6 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, currentPresenceFieldOffset2, registers3);
                                    unsafe2.putInt(t2, fieldOffset, registers3.int1);
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    pos5 = pos8;
                                    oldNumber = position9;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    bArr = data;
                                } else {
                                    pos3 = pos8;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 5:
                            case 14:
                                int pos9 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                tag4 = tag8;
                                if (presenceFieldOffset == 1) {
                                    unsafe2.putLong(message, fieldOffset, com.google.protobuf.ArrayDecoders.decodeFixed64(data, currentPresenceFieldOffset2));
                                    position6 = currentPresenceFieldOffset2 + 8;
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    pos5 = pos9;
                                    oldNumber = position9;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    bArr = data;
                                } else {
                                    pos3 = pos9;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 6:
                            case 13:
                                int pos10 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                tag4 = tag8;
                                if (presenceFieldOffset == 5) {
                                    unsafe2.putInt(t2, fieldOffset, com.google.protobuf.ArrayDecoders.decodeFixed32(data, currentPresenceFieldOffset2));
                                    int position11 = currentPresenceFieldOffset2 + 4;
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    position6 = position11;
                                    pos5 = pos10;
                                    oldNumber = position9;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    bArr = data;
                                } else {
                                    pos3 = pos10;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 7:
                                int pos11 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 0) {
                                    pos3 = pos11;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position6 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, currentPresenceFieldOffset2, registers3);
                                    com.google.protobuf.UnsafeUtil.putBoolean(t2, fieldOffset, registers3.long1 != 0);
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    pos5 = pos11;
                                    oldNumber = position9;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    bArr = data;
                                }
                            case 8:
                                int pos12 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                sun.misc.Unsafe unsafe3 = unsafe2;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 2) {
                                    unsafe2 = unsafe3;
                                    pos3 = pos12;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    if ((typeAndOffset & ENFORCE_UTF8_MASK) == 0) {
                                        position6 = com.google.protobuf.ArrayDecoders.decodeString(data, currentPresenceFieldOffset2, registers3);
                                    } else {
                                        position6 = com.google.protobuf.ArrayDecoders.decodeStringRequireUtf8(data, currentPresenceFieldOffset2, registers3);
                                    }
                                    unsafe2 = unsafe3;
                                    unsafe2.putObject(t2, fieldOffset, registers3.object1);
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    pos5 = pos12;
                                    oldNumber = position9;
                                    tag5 = tag4;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    bArr = data;
                                }
                            case 9:
                                int pos13 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 2) {
                                    tag4 = tag8;
                                    pos3 = pos13;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    java.lang.Object current = messageSchema2.mutableMessageFieldForMerge(t2, pos13);
                                    position6 = com.google.protobuf.ArrayDecoders.mergeMessageField(current, messageSchema2.getMessageFieldSchema(pos13), data, currentPresenceFieldOffset2, limit, registers);
                                    messageSchema2.storeMessageField(t2, pos13, current);
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    pos5 = pos13;
                                    oldNumber = position9;
                                    unsafe2 = unsafe2;
                                    tag5 = tag8;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    bArr = data;
                                }
                            case 10:
                                int pos14 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 2) {
                                    tag4 = tag8;
                                    pos3 = pos14;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position6 = com.google.protobuf.ArrayDecoders.decodeBytes(data, currentPresenceFieldOffset2, registers3);
                                    unsafe2.putObject(t2, fieldOffset, registers3.object1);
                                    currentPresenceField2 |= presenceMask;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    tag5 = tag8;
                                    bArr = data;
                                    oldNumber = position9;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    pos5 = pos14;
                                }
                            case 12:
                                int pos15 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 0) {
                                    tag4 = tag8;
                                    pos3 = pos15;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position6 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, currentPresenceFieldOffset2, registers3);
                                    int enumValue = registers3.int1;
                                    com.google.protobuf.Internal.EnumVerifier enumVerifier = messageSchema2.getEnumFieldVerifier(pos15);
                                    if (enumVerifier == null || enumVerifier.isInRange(enumValue)) {
                                        unsafe2.putInt(t2, fieldOffset, enumValue);
                                        currentPresenceField2 |= presenceMask;
                                        pos4 = limit;
                                        wireType2 = endGroup;
                                        tag5 = tag8;
                                        bArr = data;
                                        oldNumber = position9;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                        pos5 = pos15;
                                    } else {
                                        getMutableUnknownFields(message).storeField(tag8, java.lang.Long.valueOf(enumValue));
                                        pos4 = limit;
                                        wireType2 = endGroup;
                                        tag5 = tag8;
                                        bArr = data;
                                        oldNumber = position9;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                        pos5 = pos15;
                                    }
                                }
                                break;
                            case 15:
                                int pos16 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset != 0) {
                                    tag4 = tag8;
                                    pos3 = pos16;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position6 = com.google.protobuf.ArrayDecoders.decodeVarint32(data, currentPresenceFieldOffset2, registers3);
                                    unsafe2.putInt(t2, fieldOffset, com.google.protobuf.CodedInputStream.decodeZigZag32(registers3.int1));
                                    currentPresenceField2 |= presenceMask;
                                    tag5 = tag8;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    bArr = data;
                                    oldNumber = position9;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    pos5 = pos16;
                                }
                            case 16:
                                int pos17 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                presenceFieldOffset = wireType3;
                                if (presenceFieldOffset == 0) {
                                    int position12 = com.google.protobuf.ArrayDecoders.decodeVarint64(data, currentPresenceFieldOffset2, registers3);
                                    unsafe2.putLong(message, fieldOffset, com.google.protobuf.CodedInputStream.decodeZigZag64(registers3.long1));
                                    currentPresenceField2 |= presenceMask;
                                    tag5 = tag8;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    bArr = data;
                                    position6 = position12;
                                    oldNumber = position9;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    pos5 = pos17;
                                } else {
                                    tag4 = tag8;
                                    pos3 = pos17;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 17:
                                if (wireType3 == 3) {
                                    java.lang.Object current2 = messageSchema2.mutableMessageFieldForMerge(t2, pos);
                                    int endTag = pos;
                                    position6 = com.google.protobuf.ArrayDecoders.mergeGroupField(current2, messageSchema2.getMessageFieldSchema(pos), data, position5, limit, (position9 << 3) | 4, registers);
                                    messageSchema2.storeMessageField(t2, endTag, current2);
                                    currentPresenceField2 |= presenceMask;
                                    bArr = data;
                                    tag5 = tag8;
                                    wireType2 = endGroup;
                                    pos5 = endTag;
                                    oldNumber = position9;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset3;
                                    pos4 = limit;
                                } else {
                                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                    currentPresenceFieldOffset2 = position5;
                                    presenceFieldOffset = wireType3;
                                    tag4 = tag8;
                                    pos3 = pos;
                                    currentPresenceField = currentPresenceField2;
                                    unsafe = unsafe2;
                                    wireType = presenceFieldOffset;
                                    pos2 = pos3;
                                    tag3 = tag4;
                                    position4 = currentPresenceFieldOffset2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            default:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = position5;
                                pos3 = pos;
                                tag4 = tag8;
                                presenceFieldOffset = wireType3;
                                currentPresenceField = currentPresenceField2;
                                unsafe = unsafe2;
                                wireType = presenceFieldOffset;
                                pos2 = pos3;
                                tag3 = tag4;
                                position4 = currentPresenceFieldOffset2;
                                currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                break;
                        }
                    } else {
                        int pos18 = pos;
                        int currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                        int currentPresenceFieldOffset5 = position3;
                        if (fieldType != 27) {
                            pos2 = pos18;
                            if (fieldType <= 49) {
                                currentPresenceField = currentPresenceField2;
                                tag3 = tag8;
                                unsafe = unsafe2;
                                position6 = parseRepeatedField(message, data, currentPresenceFieldOffset5, limit, tag8, position9, wireType3, pos2, typeAndOffset, fieldType, fieldOffset, registers);
                                if (position6 != currentPresenceFieldOffset5) {
                                    messageSchema2 = this;
                                    t2 = message;
                                    bArr = data;
                                    tag5 = tag3;
                                    pos4 = limit;
                                    wireType2 = endGroup;
                                    registers3 = registers;
                                    oldNumber = position9;
                                    pos5 = pos2;
                                    currentPresenceField2 = currentPresenceField;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                    unsafe2 = unsafe;
                                } else {
                                    position4 = position6;
                                    wireType = wireType3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                }
                            } else {
                                currentPresenceField = currentPresenceField2;
                                position4 = currentPresenceFieldOffset5;
                                unsafe = unsafe2;
                                tag3 = tag8;
                                if (fieldType == 50) {
                                    wireType = wireType3;
                                    if (wireType == 2) {
                                        position6 = parseMapField(message, data, position4, limit, pos2, fieldOffset, registers);
                                        if (position6 != position4) {
                                            messageSchema2 = this;
                                            t2 = message;
                                            bArr = data;
                                            tag5 = tag3;
                                            pos4 = limit;
                                            wireType2 = endGroup;
                                            registers3 = registers;
                                            oldNumber = position9;
                                            pos5 = pos2;
                                            currentPresenceField2 = currentPresenceField;
                                            currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                            unsafe2 = unsafe;
                                        } else {
                                            position4 = position6;
                                            currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                        }
                                    } else {
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                    }
                                } else {
                                    wireType = wireType3;
                                    position6 = parseOneofField(message, data, position4, limit, tag3, position9, wireType, typeAndOffset, fieldType, fieldOffset, pos2, registers);
                                    if (position6 == position4) {
                                        position4 = position6;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                    } else {
                                        messageSchema2 = this;
                                        t2 = message;
                                        bArr = data;
                                        tag5 = tag3;
                                        pos4 = limit;
                                        wireType2 = endGroup;
                                        registers3 = registers;
                                        oldNumber = position9;
                                        pos5 = pos2;
                                        currentPresenceField2 = currentPresenceField;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                        unsafe2 = unsafe;
                                    }
                                }
                            }
                        } else if (wireType3 == 2) {
                            com.google.protobuf.Internal.ProtobufList<?> list = (com.google.protobuf.Internal.ProtobufList) unsafe2.getObject(t2, fieldOffset);
                            if (!list.isModifiable()) {
                                int size = list.size();
                                list = list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t2, fieldOffset, list);
                            }
                            position6 = com.google.protobuf.ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(pos18), tag8, data, currentPresenceFieldOffset5, limit, list, registers);
                            bArr = data;
                            pos4 = limit;
                            wireType2 = endGroup;
                            oldNumber = position9;
                            pos5 = pos18;
                            tag5 = tag8;
                            currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                        } else {
                            pos2 = pos18;
                            currentPresenceField = currentPresenceField2;
                            position4 = currentPresenceFieldOffset5;
                            unsafe = unsafe2;
                            wireType = wireType3;
                            tag3 = tag8;
                            currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                        }
                    }
                }
                tag = tag3;
                i = endGroup;
                if (tag == i && i != 0) {
                    messageSchema = this;
                    currentPresenceField2 = currentPresenceField;
                    position2 = position4;
                } else {
                    if (!this.hasExtensions) {
                        registers2 = registers;
                    } else {
                        registers2 = registers;
                        if (registers2.extensionRegistry != com.google.protobuf.ExtensionRegistryLite.getEmptyRegistry()) {
                            position6 = com.google.protobuf.ArrayDecoders.decodeExtensionOrUnknownField(tag, data, position4, limit, message, this.defaultInstance, this.unknownFieldSchema, registers);
                        }
                        t2 = message;
                        bArr = data;
                        tag5 = tag;
                        messageSchema2 = this;
                        oldNumber = position9;
                        pos5 = pos2;
                        currentPresenceField2 = currentPresenceField;
                        unsafe2 = unsafe;
                        wireType2 = i;
                        registers3 = registers2;
                        pos4 = limit;
                    }
                    position6 = com.google.protobuf.ArrayDecoders.decodeUnknownField(tag, data, position4, limit, getMutableUnknownFields(message), registers);
                    t2 = message;
                    bArr = data;
                    tag5 = tag;
                    messageSchema2 = this;
                    oldNumber = position9;
                    pos5 = pos2;
                    currentPresenceField2 = currentPresenceField;
                    unsafe2 = unsafe;
                    wireType2 = i;
                    registers3 = registers2;
                    pos4 = limit;
                }
            } else {
                unsafe = unsafe2;
                i = wireType2;
                messageSchema = messageSchema2;
                position2 = position6;
                tag = tag5;
            }
        }
        if (currentPresenceFieldOffset3 == 1048575) {
            t = message;
        } else {
            t = message;
            unsafe.putInt(t, currentPresenceFieldOffset3, currentPresenceField2);
        }
        com.google.protobuf.UnknownFieldSetLite unknownFields = null;
        for (int i2 = messageSchema.checkInitializedCount; i2 < messageSchema.repeatedFieldOffsetStart; i2++) {
            unknownFields = (com.google.protobuf.UnknownFieldSetLite) filterMapUnknownEnumValues(message, messageSchema.intArray[i2], unknownFields, messageSchema.unknownFieldSchema, message);
        }
        if (unknownFields != null) {
            messageSchema.unknownFieldSchema.setBuilderToMessage(t, unknownFields);
        }
        if (i == 0) {
            if (position2 != limit) {
                throw com.google.protobuf.InvalidProtocolBufferException.parseFailure();
            }
        } else if (position2 > limit || tag != i) {
            throw com.google.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        return position2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private java.lang.Object mutableMessageFieldForMerge(T message, int pos) {
        com.google.protobuf.Schema messageFieldSchema = getMessageFieldSchema(pos);
        long offset = offset(typeAndOffsetAt(pos));
        if (!isFieldPresent(message, pos)) {
            return messageFieldSchema.newInstance();
        }
        java.lang.Object current = UNSAFE.getObject(message, offset);
        if (isMutable(current)) {
            return current;
        }
        java.lang.Object newMessage = messageFieldSchema.newInstance();
        if (current != null) {
            messageFieldSchema.mergeFrom(newMessage, current);
        }
        return newMessage;
    }

    private void storeMessageField(T message, int pos, java.lang.Object field) {
        UNSAFE.putObject(message, offset(typeAndOffsetAt(pos)), field);
        setFieldPresent(message, pos);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private java.lang.Object mutableOneofMessageFieldForMerge(T message, int fieldNumber, int pos) {
        com.google.protobuf.Schema messageFieldSchema = getMessageFieldSchema(pos);
        if (!isOneofPresent(message, fieldNumber, pos)) {
            return messageFieldSchema.newInstance();
        }
        java.lang.Object current = UNSAFE.getObject(message, offset(typeAndOffsetAt(pos)));
        if (isMutable(current)) {
            return current;
        }
        java.lang.Object newMessage = messageFieldSchema.newInstance();
        if (current != null) {
            messageFieldSchema.mergeFrom(newMessage, current);
        }
        return newMessage;
    }

    private void storeOneofMessageField(T message, int fieldNumber, int pos, java.lang.Object field) {
        UNSAFE.putObject(message, offset(typeAndOffsetAt(pos)), field);
        setOneofPresent(message, fieldNumber, pos);
    }

    private int parseProto3Message(T message, byte[] data, int position, int limit, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int tag;
        int position2;
        int pos;
        int currentPresenceFieldOffset;
        sun.misc.Unsafe unsafe;
        int typeAndOffset;
        int typeAndOffset2;
        int currentPresenceFieldOffset2;
        int pos2;
        int position3;
        int position4;
        int currentPresenceField;
        int currentPresenceFieldOffset3;
        com.google.protobuf.MessageSchema<T> messageSchema = this;
        T t = message;
        byte[] bArr = data;
        int fieldType = limit;
        com.google.protobuf.ArrayDecoders.Registers registers2 = registers;
        checkMutable(message);
        sun.misc.Unsafe unsafe2 = UNSAFE;
        int oldNumber = -1;
        int pos3 = 0;
        int currentPresenceFieldOffset4 = 1048575;
        int currentPresenceField2 = 0;
        int position5 = position;
        while (position5 < fieldType) {
            int position6 = position5 + 1;
            int tag2 = bArr[position5];
            if (tag2 >= 0) {
                tag = tag2;
                position2 = position6;
            } else {
                int position7 = com.google.protobuf.ArrayDecoders.decodeVarint32(tag2, bArr, position6, registers2);
                tag = registers2.int1;
                position2 = position7;
            }
            int number = tag >>> 3;
            int wireType = tag & 7;
            if (number > oldNumber) {
                pos = messageSchema.positionForFieldNumber(number, pos3 / 3);
            } else {
                int pos4 = messageSchema.positionForFieldNumber(number);
                pos = pos4;
            }
            if (pos == -1) {
                currentPresenceFieldOffset = 0;
                unsafe = unsafe2;
            } else {
                int typeAndOffset3 = messageSchema.buffer[pos + 1];
                int fieldType2 = type(typeAndOffset3);
                int position8 = position2;
                long fieldOffset = offset(typeAndOffset3);
                if (fieldType2 <= 17) {
                    int presenceMaskAndOffset = messageSchema.buffer[pos + 2];
                    int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                    int presenceFieldOffset = presenceMaskAndOffset & 1048575;
                    if (presenceFieldOffset == currentPresenceFieldOffset4) {
                        typeAndOffset = typeAndOffset3;
                    } else {
                        if (currentPresenceFieldOffset4 == 1048575) {
                            typeAndOffset = typeAndOffset3;
                        } else {
                            typeAndOffset = typeAndOffset3;
                            unsafe2.putInt(t, currentPresenceFieldOffset4, currentPresenceField2);
                        }
                        if (presenceFieldOffset != 1048575) {
                            currentPresenceField2 = unsafe2.getInt(t, presenceFieldOffset);
                        }
                        currentPresenceFieldOffset4 = presenceFieldOffset;
                    }
                    switch (fieldType2) {
                        case 0:
                            pos2 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            if (currentPresenceFieldOffset2 == 1) {
                                com.google.protobuf.UnsafeUtil.putDouble(t, fieldOffset, com.google.protobuf.ArrayDecoders.decodeDouble(bArr, position3));
                                position5 = position3 + 8;
                                currentPresenceField2 |= presenceMask;
                                fieldType = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                pos3 = pos2;
                                break;
                            } else {
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            }
                        case 1:
                            pos2 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            if (currentPresenceFieldOffset2 == 5) {
                                t = message;
                                com.google.protobuf.UnsafeUtil.putFloat(t, fieldOffset, com.google.protobuf.ArrayDecoders.decodeFloat(bArr, position3));
                                position5 = position3 + 4;
                                currentPresenceField2 |= presenceMask;
                                fieldType = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                pos3 = pos2;
                                break;
                            } else {
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            }
                        case 2:
                        case 3:
                            pos2 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            if (currentPresenceFieldOffset2 == 0) {
                                int position9 = com.google.protobuf.ArrayDecoders.decodeVarint64(bArr, position3, registers2);
                                unsafe2.putLong(message, fieldOffset, registers2.long1);
                                currentPresenceField2 |= presenceMask;
                                t = message;
                                fieldType = limit;
                                position5 = position9;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                pos3 = pos2;
                                break;
                            } else {
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            }
                        case 4:
                        case 11:
                            pos2 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            if (currentPresenceFieldOffset2 == 0) {
                                position5 = com.google.protobuf.ArrayDecoders.decodeVarint32(bArr, position3, registers2);
                                t = message;
                                unsafe2.putInt(t, fieldOffset, registers2.int1);
                                currentPresenceField2 |= presenceMask;
                                fieldType = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                pos3 = pos2;
                                break;
                            } else {
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            }
                        case 5:
                        case 14:
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            int presenceFieldOffset2 = pos;
                            if (currentPresenceFieldOffset2 != 1) {
                                pos2 = presenceFieldOffset2;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                unsafe2.putLong(message, fieldOffset, com.google.protobuf.ArrayDecoders.decodeFixed64(bArr, position3));
                                position5 = position3 + 8;
                                currentPresenceField2 |= presenceMask;
                                t = message;
                                fieldType = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                pos3 = presenceFieldOffset2;
                                break;
                            }
                        case 6:
                        case 13:
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            int presenceFieldOffset3 = pos;
                            if (currentPresenceFieldOffset2 != 5) {
                                pos2 = presenceFieldOffset3;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                unsafe2.putInt(t, fieldOffset, com.google.protobuf.ArrayDecoders.decodeFixed32(bArr, position3));
                                position5 = position3 + 4;
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset3;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            }
                        case 7:
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            int presenceFieldOffset4 = pos;
                            if (currentPresenceFieldOffset2 != 0) {
                                pos2 = presenceFieldOffset4;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                position5 = com.google.protobuf.ArrayDecoders.decodeVarint64(bArr, position3, registers2);
                                com.google.protobuf.UnsafeUtil.putBoolean(t, fieldOffset, registers2.long1 != 0);
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset4;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            }
                        case 8:
                            int typeAndOffset4 = typeAndOffset;
                            position3 = position8;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            int presenceFieldOffset5 = pos;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 == 2) {
                                if ((typeAndOffset4 & ENFORCE_UTF8_MASK) == 0) {
                                    position5 = com.google.protobuf.ArrayDecoders.decodeString(bArr, position3, registers2);
                                } else {
                                    position5 = com.google.protobuf.ArrayDecoders.decodeStringRequireUtf8(bArr, position3, registers2);
                                }
                                unsafe2.putObject(t, fieldOffset, registers2.object1);
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset5;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            } else {
                                pos2 = presenceFieldOffset5;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            }
                        case 9:
                            int presenceFieldOffset6 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 2) {
                                position3 = position8;
                                pos2 = presenceFieldOffset6;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                java.lang.Object current = messageSchema.mutableMessageFieldForMerge(t, presenceFieldOffset6);
                                position5 = com.google.protobuf.ArrayDecoders.mergeMessageField(current, messageSchema.getMessageFieldSchema(presenceFieldOffset6), data, position8, limit, registers);
                                messageSchema.storeMessageField(t, presenceFieldOffset6, current);
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset6;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            }
                        case 10:
                            int presenceFieldOffset7 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 2) {
                                pos2 = presenceFieldOffset7;
                                position3 = position8;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                position5 = com.google.protobuf.ArrayDecoders.decodeBytes(bArr, position8, registers2);
                                unsafe2.putObject(t, fieldOffset, registers2.object1);
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset7;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            }
                        case 12:
                            int presenceFieldOffset8 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 0) {
                                pos2 = presenceFieldOffset8;
                                position3 = position8;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                position5 = com.google.protobuf.ArrayDecoders.decodeVarint32(bArr, position8, registers2);
                                unsafe2.putInt(t, fieldOffset, registers2.int1);
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset8;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            }
                        case 15:
                            int presenceFieldOffset9 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 0) {
                                pos2 = presenceFieldOffset9;
                                position3 = position8;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                position5 = com.google.protobuf.ArrayDecoders.decodeVarint32(bArr, position8, registers2);
                                unsafe2.putInt(t, fieldOffset, com.google.protobuf.CodedInputStream.decodeZigZag32(registers2.int1));
                                currentPresenceField2 |= presenceMask;
                                pos3 = presenceFieldOffset9;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                fieldType = limit;
                                break;
                            }
                        case 16:
                            if (wireType != 0) {
                                typeAndOffset2 = currentPresenceFieldOffset4;
                                currentPresenceFieldOffset2 = wireType;
                                pos2 = pos;
                                position3 = position8;
                                position2 = position3;
                                unsafe = unsafe2;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = pos2;
                                break;
                            } else {
                                int position10 = com.google.protobuf.ArrayDecoders.decodeVarint64(bArr, position8, registers2);
                                unsafe2.putLong(message, fieldOffset, com.google.protobuf.CodedInputStream.decodeZigZag64(registers2.long1));
                                currentPresenceField2 |= presenceMask;
                                pos3 = pos;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = currentPresenceFieldOffset4;
                                position5 = position10;
                                fieldType = limit;
                                break;
                            }
                        default:
                            pos2 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            position3 = position8;
                            position2 = position3;
                            unsafe = unsafe2;
                            currentPresenceFieldOffset4 = typeAndOffset2;
                            currentPresenceFieldOffset = pos2;
                            break;
                    }
                } else {
                    int pos5 = pos;
                    int currentPresenceFieldOffset5 = currentPresenceFieldOffset4;
                    if (fieldType2 != 27) {
                        position4 = position8;
                        if (fieldType2 <= 49) {
                            int currentPresenceField3 = currentPresenceField2;
                            unsafe = unsafe2;
                            currentPresenceFieldOffset = pos5;
                            position5 = parseRepeatedField(message, data, position4, limit, tag, number, wireType, pos5, typeAndOffset3, fieldType2, fieldOffset, registers);
                            if (position5 != position4) {
                                messageSchema = this;
                                t = message;
                                bArr = data;
                                fieldType = limit;
                                registers2 = registers;
                                oldNumber = number;
                                pos3 = currentPresenceFieldOffset;
                                currentPresenceField2 = currentPresenceField3;
                                unsafe2 = unsafe;
                                currentPresenceFieldOffset4 = currentPresenceFieldOffset5;
                            } else {
                                position2 = position5;
                                currentPresenceField2 = currentPresenceField3;
                                currentPresenceFieldOffset4 = currentPresenceFieldOffset5;
                            }
                        } else {
                            currentPresenceField = currentPresenceField2;
                            unsafe = unsafe2;
                            currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                            currentPresenceFieldOffset = pos5;
                            if (fieldType2 == 50) {
                                if (wireType == 2) {
                                    position5 = parseMapField(message, data, position4, limit, currentPresenceFieldOffset, fieldOffset, registers);
                                    if (position5 != position4) {
                                        messageSchema = this;
                                        t = message;
                                        bArr = data;
                                        fieldType = limit;
                                        registers2 = registers;
                                        oldNumber = number;
                                        pos3 = currentPresenceFieldOffset;
                                        currentPresenceField2 = currentPresenceField;
                                        unsafe2 = unsafe;
                                        currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                    } else {
                                        position2 = position5;
                                        currentPresenceField2 = currentPresenceField;
                                        currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                    }
                                } else {
                                    position2 = position4;
                                    currentPresenceField2 = currentPresenceField;
                                    currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                }
                            } else {
                                position5 = parseOneofField(message, data, position4, limit, tag, number, wireType, typeAndOffset3, fieldType2, fieldOffset, currentPresenceFieldOffset, registers);
                                if (position5 == position4) {
                                    position2 = position5;
                                    currentPresenceField2 = currentPresenceField;
                                    currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                } else {
                                    messageSchema = this;
                                    t = message;
                                    bArr = data;
                                    fieldType = limit;
                                    registers2 = registers;
                                    oldNumber = number;
                                    pos3 = currentPresenceFieldOffset;
                                    currentPresenceField2 = currentPresenceField;
                                    unsafe2 = unsafe;
                                    currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                }
                            }
                        }
                    } else if (wireType == 2) {
                        com.google.protobuf.Internal.ProtobufList<?> list = (com.google.protobuf.Internal.ProtobufList) unsafe2.getObject(t, fieldOffset);
                        if (!list.isModifiable()) {
                            int size = list.size();
                            list = list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t, fieldOffset, list);
                        }
                        position5 = com.google.protobuf.ArrayDecoders.decodeMessageList(messageSchema.getMessageFieldSchema(pos5), tag, data, position8, limit, list, registers);
                        fieldType = limit;
                        oldNumber = number;
                        currentPresenceFieldOffset4 = currentPresenceFieldOffset5;
                        pos3 = pos5;
                    } else {
                        position4 = position8;
                        currentPresenceField = currentPresenceField2;
                        unsafe = unsafe2;
                        currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                        currentPresenceFieldOffset = pos5;
                        position2 = position4;
                        currentPresenceField2 = currentPresenceField;
                        currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                    }
                }
            }
            position5 = com.google.protobuf.ArrayDecoders.decodeUnknownField(tag, data, position2, limit, getMutableUnknownFields(message), registers);
            messageSchema = this;
            t = message;
            bArr = data;
            fieldType = limit;
            registers2 = registers;
            oldNumber = number;
            pos3 = currentPresenceFieldOffset;
            unsafe2 = unsafe;
        }
        int currentPresenceField4 = currentPresenceField2;
        sun.misc.Unsafe unsafe3 = unsafe2;
        if (currentPresenceFieldOffset4 != 1048575) {
            unsafe3.putInt(message, currentPresenceFieldOffset4, currentPresenceField4);
        }
        if (position5 != limit) {
            throw com.google.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        return position5;
    }

    @Override // com.google.protobuf.Schema
    public void mergeFrom(T message, byte[] data, int position, int limit, com.google.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        if (this.proto3) {
            parseProto3Message(message, data, position, limit, registers);
        } else {
            parseProto2Message(message, data, position, limit, 0, registers);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    @Override // com.google.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void makeImmutable(T r9) {
        /*
            r8 = this;
            boolean r0 = isMutable(r9)
            if (r0 != 0) goto L7
            return
        L7:
            boolean r0 = r9 instanceof com.google.protobuf.GeneratedMessageLite
            if (r0 == 0) goto L17
            r0 = r9
            com.google.protobuf.GeneratedMessageLite r0 = (com.google.protobuf.GeneratedMessageLite) r0
            r0.clearMemoizedSerializedSize()
            r0.clearMemoizedHashCode()
            r0.markImmutable()
        L17:
            int[] r0 = r8.buffer
            int r0 = r0.length
            r1 = 0
        L1b:
            if (r1 >= r0) goto L5f
            int r2 = r8.typeAndOffsetAt(r1)
            long r3 = offset(r2)
            int r5 = type(r2)
            r6 = 9
            if (r5 == r6) goto L49
            switch(r5) {
                case 17: goto L49;
                case 18: goto L43;
                case 19: goto L43;
                case 20: goto L43;
                case 21: goto L43;
                case 22: goto L43;
                case 23: goto L43;
                case 24: goto L43;
                case 25: goto L43;
                case 26: goto L43;
                case 27: goto L43;
                case 28: goto L43;
                case 29: goto L43;
                case 30: goto L43;
                case 31: goto L43;
                case 32: goto L43;
                case 33: goto L43;
                case 34: goto L43;
                case 35: goto L43;
                case 36: goto L43;
                case 37: goto L43;
                case 38: goto L43;
                case 39: goto L43;
                case 40: goto L43;
                case 41: goto L43;
                case 42: goto L43;
                case 43: goto L43;
                case 44: goto L43;
                case 45: goto L43;
                case 46: goto L43;
                case 47: goto L43;
                case 48: goto L43;
                case 49: goto L43;
                case 50: goto L31;
                default: goto L30;
            }
        L30:
            goto L5c
        L31:
            sun.misc.Unsafe r5 = com.google.protobuf.MessageSchema.UNSAFE
            java.lang.Object r6 = r5.getObject(r9, r3)
            if (r6 == 0) goto L5c
            com.google.protobuf.MapFieldSchema r7 = r8.mapFieldSchema
            java.lang.Object r7 = r7.toImmutable(r6)
            r5.putObject(r9, r3, r7)
            goto L5c
        L43:
            com.google.protobuf.ListFieldSchema r5 = r8.listFieldSchema
            r5.makeImmutableListAt(r9, r3)
            goto L5c
        L49:
            boolean r5 = r8.isFieldPresent(r9, r1)
            if (r5 == 0) goto L5c
            com.google.protobuf.Schema r5 = r8.getMessageFieldSchema(r1)
            sun.misc.Unsafe r6 = com.google.protobuf.MessageSchema.UNSAFE
            java.lang.Object r6 = r6.getObject(r9, r3)
            r5.makeImmutable(r6)
        L5c:
            int r1 = r1 + 3
            goto L1b
        L5f:
            com.google.protobuf.UnknownFieldSchema<?, ?> r1 = r8.unknownFieldSchema
            r1.makeImmutable(r9)
            boolean r1 = r8.hasExtensions
            if (r1 == 0) goto L6d
            com.google.protobuf.ExtensionSchema<?> r1 = r8.extensionSchema
            r1.makeImmutable(r9)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.makeImmutable(java.lang.Object):void");
    }

    private final <K, V> void mergeMap(java.lang.Object message, int pos, java.lang.Object mapDefaultEntry, com.google.protobuf.ExtensionRegistryLite extensionRegistry, com.google.protobuf.Reader reader) throws java.io.IOException {
        long offset = offset(typeAndOffsetAt(pos));
        java.lang.Object mapField = com.google.protobuf.UnsafeUtil.getObject(message, offset);
        if (mapField == null) {
            mapField = this.mapFieldSchema.newMapField(mapDefaultEntry);
            com.google.protobuf.UnsafeUtil.putObject(message, offset, mapField);
        } else if (this.mapFieldSchema.isImmutable(mapField)) {
            mapField = this.mapFieldSchema.newMapField(mapDefaultEntry);
            this.mapFieldSchema.mergeFrom(mapField, mapField);
            com.google.protobuf.UnsafeUtil.putObject(message, offset, mapField);
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(mapField), this.mapFieldSchema.forMapMetadata(mapDefaultEntry), extensionRegistry);
    }

    private <UT, UB> UB filterMapUnknownEnumValues(java.lang.Object obj, int i, UB ub, com.google.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema, java.lang.Object obj2) {
        com.google.protobuf.Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i);
        java.lang.Object object = com.google.protobuf.UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i)));
        if (object == null || (enumFieldVerifier = getEnumFieldVerifier(i)) == null) {
            return ub;
        }
        return (UB) filterUnknownEnumMap(i, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, unknownFieldSchema, obj2);
    }

    private <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, java.util.Map<K, V> map, com.google.protobuf.Internal.EnumVerifier enumVerifier, UB ub, com.google.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema, java.lang.Object obj) {
        com.google.protobuf.MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i));
        java.util.Iterator<java.util.Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((java.lang.Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.getBuilderFromMessage(obj);
                }
                com.google.protobuf.ByteString.CodedBuilder codedBuilderNewCodedBuilder = com.google.protobuf.ByteString.newCodedBuilder(com.google.protobuf.MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    com.google.protobuf.MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(ub, i2, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (java.io.IOException e) {
                    throw new java.lang.RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    @Override // com.google.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInitialized(T r19) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r2 = 0
            r8 = r2
        La:
            int r2 = r6.checkInitializedCount
            r3 = 1
            r9 = 0
            if (r8 >= r2) goto Lbf
            int[] r2 = r6.intArray
            r10 = r2[r8]
            int r11 = r6.numberAt(r10)
            int r12 = r6.typeAndOffsetAt(r10)
            int[] r2 = r6.buffer
            int r4 = r10 + 2
            r13 = r2[r4]
            r2 = 1048575(0xfffff, float:1.469367E-39)
            r14 = r13 & r2
            int r4 = r13 >>> 20
            int r15 = r3 << r4
            if (r14 == r0) goto L41
            r0 = r14
            if (r0 == r2) goto L3c
            sun.misc.Unsafe r2 = com.google.protobuf.MessageSchema.UNSAFE
            long r3 = (long) r14
            int r1 = r2.getInt(r7, r3)
            r16 = r0
            r17 = r1
            goto L45
        L3c:
            r16 = r0
            r17 = r1
            goto L45
        L41:
            r16 = r0
            r17 = r1
        L45:
            boolean r0 = isRequired(r12)
            if (r0 == 0) goto L5c
            r0 = r18
            r1 = r19
            r2 = r10
            r3 = r16
            r4 = r17
            r5 = r15
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 != 0) goto L5c
            return r9
        L5c:
            int r0 = type(r12)
            r1 = 9
            if (r0 == r1) goto L9c
            r1 = 17
            if (r0 == r1) goto L9c
            r1 = 27
            if (r0 == r1) goto L95
            r1 = 60
            if (r0 == r1) goto L84
            r1 = 68
            if (r0 == r1) goto L84
            r1 = 49
            if (r0 == r1) goto L95
            r1 = 50
            if (r0 == r1) goto L7d
            goto Lb7
        L7d:
            boolean r0 = r6.isMapInitialized(r7, r12, r10)
            if (r0 != 0) goto Lb7
            return r9
        L84:
            boolean r0 = r6.isOneofPresent(r7, r11, r10)
            if (r0 == 0) goto Lb7
            com.google.protobuf.Schema r0 = r6.getMessageFieldSchema(r10)
            boolean r0 = isInitialized(r7, r12, r0)
            if (r0 != 0) goto Lb7
            return r9
        L95:
            boolean r0 = r6.isListInitialized(r7, r12, r10)
            if (r0 != 0) goto Lb7
            return r9
        L9c:
            r0 = r18
            r1 = r19
            r2 = r10
            r3 = r16
            r4 = r17
            r5 = r15
            boolean r0 = r0.isFieldPresent(r1, r2, r3, r4, r5)
            if (r0 == 0) goto Lb7
            com.google.protobuf.Schema r0 = r6.getMessageFieldSchema(r10)
            boolean r0 = isInitialized(r7, r12, r0)
            if (r0 != 0) goto Lb7
            return r9
        Lb7:
            int r8 = r8 + 1
            r0 = r16
            r1 = r17
            goto La
        Lbf:
            boolean r2 = r6.hasExtensions
            if (r2 == 0) goto Ld0
            com.google.protobuf.ExtensionSchema<?> r2 = r6.extensionSchema
            com.google.protobuf.FieldSet r2 = r2.getExtensions(r7)
            boolean r2 = r2.isInitialized()
            if (r2 != 0) goto Ld0
            return r9
        Ld0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.MessageSchema.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(java.lang.Object message, int typeAndOffset, com.google.protobuf.Schema schema) {
        java.lang.Object nested = com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
        return schema.isInitialized(nested);
    }

    private <N> boolean isListInitialized(java.lang.Object message, int typeAndOffset, int pos) {
        java.util.List<N> list = (java.util.List) com.google.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
        if (list.isEmpty()) {
            return true;
        }
        com.google.protobuf.Schema schema = getMessageFieldSchema(pos);
        for (int i = 0; i < list.size(); i++) {
            N nested = list.get(i);
            if (!schema.isInitialized(nested)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    private boolean isMapInitialized(T t, int i, int i2) {
        java.util.Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(com.google.protobuf.UnsafeUtil.getObject(t, offset(i)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)).valueType.getJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (java.lang.Object obj : mapForMapData.values()) {
            SchemaFor = SchemaFor;
            if (SchemaFor == 0) {
                SchemaFor = com.google.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) obj.getClass());
            }
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private void writeString(int fieldNumber, java.lang.Object value, com.google.protobuf.Writer writer) throws java.io.IOException {
        if (value instanceof java.lang.String) {
            writer.writeString(fieldNumber, (java.lang.String) value);
        } else {
            writer.writeBytes(fieldNumber, (com.google.protobuf.ByteString) value);
        }
    }

    private void readString(java.lang.Object message, int typeAndOffset, com.google.protobuf.Reader reader) throws java.io.IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            com.google.protobuf.UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readStringRequireUtf8());
        } else if (this.lite) {
            com.google.protobuf.UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readString());
        } else {
            com.google.protobuf.UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readBytes());
        }
    }

    private void readStringList(java.lang.Object message, int typeAndOffset, com.google.protobuf.Reader reader) throws java.io.IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        }
    }

    private <E> void readMessageList(java.lang.Object message, int typeAndOffset, com.google.protobuf.Reader reader, com.google.protobuf.Schema<E> schema, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        long offset = offset(typeAndOffset);
        reader.readMessageList(this.listFieldSchema.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private <E> void readGroupList(java.lang.Object message, long offset, com.google.protobuf.Reader reader, com.google.protobuf.Schema<E> schema, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        reader.readGroupList(this.listFieldSchema.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private int numberAt(int pos) {
        return this.buffer[pos];
    }

    private int typeAndOffsetAt(int pos) {
        return this.buffer[pos + 1];
    }

    private int presenceMaskAndOffsetAt(int pos) {
        return this.buffer[pos + 2];
    }

    private static int type(int value) {
        return (FIELD_TYPE_MASK & value) >>> 20;
    }

    private static boolean isRequired(int value) {
        return (REQUIRED_MASK & value) != 0;
    }

    private static boolean isEnforceUtf8(int value) {
        return (ENFORCE_UTF8_MASK & value) != 0;
    }

    private static long offset(int value) {
        return 1048575 & value;
    }

    private static boolean isMutable(java.lang.Object message) {
        if (message == null) {
            return false;
        }
        if (message instanceof com.google.protobuf.GeneratedMessageLite) {
            return ((com.google.protobuf.GeneratedMessageLite) message).isMutable();
        }
        return true;
    }

    private static void checkMutable(java.lang.Object message) {
        if (!isMutable(message)) {
            throw new java.lang.IllegalArgumentException("Mutating immutable message: " + message);
        }
    }

    private static <T> double doubleAt(T message, long offset) {
        return com.google.protobuf.UnsafeUtil.getDouble(message, offset);
    }

    private static <T> float floatAt(T message, long offset) {
        return com.google.protobuf.UnsafeUtil.getFloat(message, offset);
    }

    private static <T> int intAt(T message, long offset) {
        return com.google.protobuf.UnsafeUtil.getInt(message, offset);
    }

    private static <T> long longAt(T message, long offset) {
        return com.google.protobuf.UnsafeUtil.getLong(message, offset);
    }

    private static <T> boolean booleanAt(T message, long offset) {
        return com.google.protobuf.UnsafeUtil.getBoolean(message, offset);
    }

    private static <T> double oneofDoubleAt(T message, long offset) {
        return ((java.lang.Double) com.google.protobuf.UnsafeUtil.getObject(message, offset)).doubleValue();
    }

    private static <T> float oneofFloatAt(T message, long offset) {
        return ((java.lang.Float) com.google.protobuf.UnsafeUtil.getObject(message, offset)).floatValue();
    }

    private static <T> int oneofIntAt(T message, long offset) {
        return ((java.lang.Integer) com.google.protobuf.UnsafeUtil.getObject(message, offset)).intValue();
    }

    private static <T> long oneofLongAt(T message, long offset) {
        return ((java.lang.Long) com.google.protobuf.UnsafeUtil.getObject(message, offset)).longValue();
    }

    private static <T> boolean oneofBooleanAt(T message, long offset) {
        return ((java.lang.Boolean) com.google.protobuf.UnsafeUtil.getObject(message, offset)).booleanValue();
    }

    private boolean arePresentForEquals(T message, T other, int pos) {
        return isFieldPresent(message, pos) == isFieldPresent(other, pos);
    }

    private boolean isFieldPresent(T message, int pos, int presenceFieldOffset, int presenceField, int presenceMask) {
        if (presenceFieldOffset == 1048575) {
            return isFieldPresent(message, pos);
        }
        return (presenceField & presenceMask) != 0;
    }

    private boolean isFieldPresent(T message, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        long presenceFieldOffset = presenceMaskAndOffset & 1048575;
        if (presenceFieldOffset == 1048575) {
            int typeAndOffset = typeAndOffsetAt(pos);
            long offset = offset(typeAndOffset);
            switch (type(typeAndOffset)) {
                case 0:
                    return java.lang.Double.doubleToRawLongBits(com.google.protobuf.UnsafeUtil.getDouble(message, offset)) != 0;
                case 1:
                    return java.lang.Float.floatToRawIntBits(com.google.protobuf.UnsafeUtil.getFloat(message, offset)) != 0;
                case 2:
                    return com.google.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 3:
                    return com.google.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 4:
                    return com.google.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 5:
                    return com.google.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 6:
                    return com.google.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 7:
                    return com.google.protobuf.UnsafeUtil.getBoolean(message, offset);
                case 8:
                    java.lang.Object value = com.google.protobuf.UnsafeUtil.getObject(message, offset);
                    if (value instanceof java.lang.String) {
                        return !((java.lang.String) value).isEmpty();
                    }
                    if (value instanceof com.google.protobuf.ByteString) {
                        return !com.google.protobuf.ByteString.EMPTY.equals(value);
                    }
                    throw new java.lang.IllegalArgumentException();
                case 9:
                    return com.google.protobuf.UnsafeUtil.getObject(message, offset) != null;
                case 10:
                    return !com.google.protobuf.ByteString.EMPTY.equals(com.google.protobuf.UnsafeUtil.getObject(message, offset));
                case 11:
                    return com.google.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 12:
                    return com.google.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 13:
                    return com.google.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 14:
                    return com.google.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 15:
                    return com.google.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 16:
                    return com.google.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 17:
                    return com.google.protobuf.UnsafeUtil.getObject(message, offset) != null;
                default:
                    throw new java.lang.IllegalArgumentException();
            }
        }
        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
        return (com.google.protobuf.UnsafeUtil.getInt(message, (long) (1048575 & presenceMaskAndOffset)) & presenceMask) != 0;
    }

    private void setFieldPresent(T message, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        long presenceFieldOffset = 1048575 & presenceMaskAndOffset;
        if (presenceFieldOffset == 1048575) {
            return;
        }
        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
        com.google.protobuf.UnsafeUtil.putInt(message, presenceFieldOffset, com.google.protobuf.UnsafeUtil.getInt(message, presenceFieldOffset) | presenceMask);
    }

    private boolean isOneofPresent(T message, int fieldNumber, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        return com.google.protobuf.UnsafeUtil.getInt(message, (long) (1048575 & presenceMaskAndOffset)) == fieldNumber;
    }

    private boolean isOneofCaseEqual(T message, T other, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        return com.google.protobuf.UnsafeUtil.getInt(message, (long) (presenceMaskAndOffset & 1048575)) == com.google.protobuf.UnsafeUtil.getInt(other, (long) (1048575 & presenceMaskAndOffset));
    }

    private void setOneofPresent(T message, int fieldNumber, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        com.google.protobuf.UnsafeUtil.putInt(message, 1048575 & presenceMaskAndOffset, fieldNumber);
    }

    private int positionForFieldNumber(int number) {
        if (number >= this.minFieldNumber && number <= this.maxFieldNumber) {
            return slowPositionForFieldNumber(number, 0);
        }
        return -1;
    }

    private int positionForFieldNumber(int number, int min) {
        if (number >= this.minFieldNumber && number <= this.maxFieldNumber) {
            return slowPositionForFieldNumber(number, min);
        }
        return -1;
    }

    private int slowPositionForFieldNumber(int number, int min) {
        int max = (this.buffer.length / 3) - 1;
        while (min <= max) {
            int mid = (max + min) >>> 1;
            int pos = mid * 3;
            int midFieldNumber = numberAt(pos);
            if (number == midFieldNumber) {
                return pos;
            }
            if (number < midFieldNumber) {
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return -1;
    }

    int getSchemaSize() {
        return this.buffer.length * 3;
    }
}
