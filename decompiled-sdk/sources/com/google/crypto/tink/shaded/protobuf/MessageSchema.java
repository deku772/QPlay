package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class MessageSchema<T> implements com.google.crypto.tink.shaded.protobuf.Schema<T> {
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
    private final com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance;
    private final com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final com.google.crypto.tink.shaded.protobuf.ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final com.google.crypto.tink.shaded.protobuf.MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final com.google.crypto.tink.shaded.protobuf.NewInstanceSchema newInstanceSchema;
    private final java.lang.Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final sun.misc.Unsafe UNSAFE = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getUnsafe();

    private MessageSchema(int[] buffer, java.lang.Object[] objects, int minFieldNumber, int maxFieldNumber, com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance, boolean proto3, boolean useCachedSizeField, int[] intArray, int checkInitialized, int mapFieldPositions, com.google.crypto.tink.shaded.protobuf.NewInstanceSchema newInstanceSchema, com.google.crypto.tink.shaded.protobuf.ListFieldSchema listFieldSchema, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> extensionSchema, com.google.crypto.tink.shaded.protobuf.MapFieldSchema mapFieldSchema) {
        this.buffer = buffer;
        this.objects = objects;
        this.minFieldNumber = minFieldNumber;
        this.maxFieldNumber = maxFieldNumber;
        this.lite = defaultInstance instanceof com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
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

    static <T> com.google.crypto.tink.shaded.protobuf.MessageSchema<T> newSchema(java.lang.Class<T> messageClass, com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchema newInstanceSchema, com.google.crypto.tink.shaded.protobuf.ListFieldSchema listFieldSchema, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> extensionSchema, com.google.crypto.tink.shaded.protobuf.MapFieldSchema mapFieldSchema) {
        if (messageInfo instanceof com.google.crypto.tink.shaded.protobuf.RawMessageInfo) {
            return newSchemaForRawMessageInfo((com.google.crypto.tink.shaded.protobuf.RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
        }
        return newSchemaForMessageInfo((com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static <T> com.google.crypto.tink.shaded.protobuf.MessageSchema<T> newSchemaForRawMessageInfo(com.google.crypto.tink.shaded.protobuf.RawMessageInfo messageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchema newInstanceSchema, com.google.crypto.tink.shaded.protobuf.ListFieldSchema listFieldSchema, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<?, ?> unknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> extensionSchema, com.google.crypto.tink.shaded.protobuf.MapFieldSchema mapFieldSchema) {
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
        boolean isProto3 = messageInfo.getSyntax() == com.google.crypto.tink.shaded.protobuf.ProtoSyntax.PROTO3;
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
        return new com.google.crypto.tink.shaded.protobuf.MessageSchema<>(buffer, objects, minFieldNumber, maxFieldNumber, messageInfo.getDefaultInstance(), isProto3, false, intArray, checkInitialized, length2, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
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
    static <T> com.google.crypto.tink.shaded.protobuf.MessageSchema<T> newSchemaForMessageInfo(com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo r32, com.google.crypto.tink.shaded.protobuf.NewInstanceSchema r33, com.google.crypto.tink.shaded.protobuf.ListFieldSchema r34, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<?, ?> r35, com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> r36, com.google.crypto.tink.shaded.protobuf.MapFieldSchema r37) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.MessageSchema.newSchemaForMessageInfo(com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchema, com.google.crypto.tink.shaded.protobuf.ListFieldSchema, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ExtensionSchema, com.google.crypto.tink.shaded.protobuf.MapFieldSchema):com.google.crypto.tink.shaded.protobuf.MessageSchema");
    }

    private static void storeFieldData(com.google.crypto.tink.shaded.protobuf.FieldInfo fi, int[] buffer, int bufferIndex, java.lang.Object[] objects) {
        int fieldOffset;
        int typeId;
        int typeId2;
        int presenceFieldOffset;
        int presenceFieldOffset2;
        com.google.crypto.tink.shaded.protobuf.OneofInfo oneof = fi.getOneof();
        if (oneof != null) {
            typeId = fi.getType().id() + 51;
            fieldOffset = (int) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(oneof.getValueField());
            typeId2 = (int) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(oneof.getCaseField());
            presenceFieldOffset = 0;
        } else {
            com.google.crypto.tink.shaded.protobuf.FieldType type = fi.getType();
            fieldOffset = (int) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(fi.getField());
            int typeId3 = type.id();
            if (!type.isList() && !type.isMap()) {
                java.lang.reflect.Field presenceField = fi.getPresenceField();
                if (presenceField == null) {
                    presenceFieldOffset2 = 1048575;
                } else {
                    presenceFieldOffset2 = (int) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(presenceField);
                }
                presenceFieldOffset = java.lang.Integer.numberOfTrailingZeros(fi.getPresenceMask());
                typeId = typeId3;
                typeId2 = presenceFieldOffset2;
            } else if (fi.getCachedSizeField() == null) {
                typeId = typeId3;
                typeId2 = 0;
                presenceFieldOffset = 0;
            } else {
                int presenceFieldOffset3 = (int) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(fi.getCachedSizeField());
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

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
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
                if (arePresentForEquals(message, other, pos) && java.lang.Double.doubleToLongBits(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getDouble(message, offset)) == java.lang.Double.doubleToLongBits(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getDouble(other, offset))) {
                    break;
                }
                break;
            case 1:
                if (arePresentForEquals(message, other, pos) && java.lang.Float.floatToIntBits(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getFloat(message, offset)) == java.lang.Float.floatToIntBits(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getFloat(other, offset))) {
                    break;
                }
                break;
            case 2:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 3:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 4:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 5:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 6:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 7:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getBoolean(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getBoolean(other, offset)) {
                    break;
                }
                break;
            case 8:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.SchemaUtil.safeEquals(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 9:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.SchemaUtil.safeEquals(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 10:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.SchemaUtil.safeEquals(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
            case 11:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 12:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 13:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 14:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 15:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset)) {
                    break;
                }
                break;
            case 16:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset)) {
                    break;
                }
                break;
            case 17:
                if (arePresentForEquals(message, other, pos) && com.google.crypto.tink.shaded.protobuf.SchemaUtil.safeEquals(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset))) {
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
                if (isOneofCaseEqual(message, other, pos) && com.google.crypto.tink.shaded.protobuf.SchemaUtil.safeEquals(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset))) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public int hashCode(T message) {
        int hashCode = 0;
        int bufferLength = this.buffer.length;
        for (int pos = 0; pos < bufferLength; pos += 3) {
            int typeAndOffset = typeAndOffsetAt(pos);
            int entryNumber = numberAt(pos);
            long offset = offset(typeAndOffset);
            switch (type(typeAndOffset)) {
                case 0:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getDouble(message, offset)));
                    break;
                case 1:
                    hashCode = (hashCode * 53) + java.lang.Float.floatToIntBits(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getFloat(message, offset));
                    break;
                case 2:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 3:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 4:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 5:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 6:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 7:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashBoolean(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getBoolean(message, offset));
                    break;
                case 8:
                    int protoHash = hashCode * 53;
                    int hashCode2 = protoHash + ((java.lang.String) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).hashCode();
                    hashCode = hashCode2;
                    break;
                case 9:
                    int protoHash2 = 37;
                    java.lang.Object submessage = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
                    if (submessage != null) {
                        protoHash2 = submessage.hashCode();
                    }
                    hashCode = (hashCode * 53) + protoHash2;
                    break;
                case 10:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 11:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 12:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 13:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 14:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                    break;
                case 15:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
                    break;
                case 16:
                    int protoHash3 = hashCode * 53;
                    int hashCode3 = protoHash3 + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                    hashCode = hashCode3;
                    break;
                case 17:
                    int protoHash4 = 37;
                    java.lang.Object submessage2 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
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
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 50:
                    hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                    break;
                case 51:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(oneofDoubleAt(message, offset)));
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
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(oneofLongAt(message, offset));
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
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(oneofLongAt(message, offset));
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
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashBoolean(oneofBooleanAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + ((java.lang.String) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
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
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(oneofLongAt(message, offset));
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
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, entryNumber, pos)) {
                        hashCode = (hashCode * 53) + com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset).hashCode();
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

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(T message, T other) {
        if (other == null) {
            throw new java.lang.NullPointerException();
        }
        for (int i = 0; i < this.buffer.length; i += 3) {
            mergeSingleField(message, other, i);
        }
        com.google.crypto.tink.shaded.protobuf.SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, message, other);
        if (this.hasExtensions) {
            com.google.crypto.tink.shaded.protobuf.SchemaUtil.mergeExtensions(this.extensionSchema, message, other);
        }
    }

    private void mergeSingleField(T message, T other, int pos) {
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        int number = numberAt(pos);
        switch (type(typeAndOffset)) {
            case 0:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putDouble(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getDouble(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 1:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putFloat(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getFloat(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 2:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putLong(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 3:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putLong(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 4:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 5:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putLong(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 6:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 7:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putBoolean(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getBoolean(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 8:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 9:
                mergeMessage(message, other, pos);
                break;
            case 10:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 11:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 12:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 13:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 14:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putLong(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 15:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, offset));
                    setFieldPresent(message, pos);
                    break;
                }
                break;
            case 16:
                if (isFieldPresent(other, pos)) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putLong(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(other, offset));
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
                com.google.crypto.tink.shaded.protobuf.SchemaUtil.mergeMap(this.mapFieldSchema, message, other, offset);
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
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset));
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
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset));
                    setOneofPresent(message, number, pos);
                    break;
                }
                break;
            case 68:
                mergeOneofMessage(message, other, pos);
                break;
        }
    }

    private void mergeMessage(T message, T other, int pos) {
        int typeAndOffset = typeAndOffsetAt(pos);
        long offset = offset(typeAndOffset);
        if (!isFieldPresent(other, pos)) {
            return;
        }
        java.lang.Object mine = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
        java.lang.Object theirs = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset);
        if (mine != null && theirs != null) {
            java.lang.Object merged = com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(mine, theirs);
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, merged);
            setFieldPresent(message, pos);
        } else if (theirs != null) {
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, theirs);
            setFieldPresent(message, pos);
        }
    }

    private void mergeOneofMessage(T message, T other, int pos) {
        int typeAndOffset = typeAndOffsetAt(pos);
        int number = numberAt(pos);
        long offset = offset(typeAndOffset);
        if (!isOneofPresent(other, number, pos)) {
            return;
        }
        java.lang.Object mine = null;
        if (isOneofPresent(message, number, pos)) {
            mine = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
        }
        java.lang.Object theirs = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(other, offset);
        if (mine != null && theirs != null) {
            java.lang.Object merged = com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(mine, theirs);
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, merged);
            setOneofPresent(message, number, pos);
        } else if (theirs != null) {
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, theirs);
            setOneofPresent(message, number, pos);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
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
                if (this.useCachedSizeField && fieldType >= com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE_LIST_PACKED.id() && fieldType <= com.google.crypto.tink.shaded.protobuf.FieldType.SINT64_LIST_PACKED.id()) {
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
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        break;
                    }
                case 1:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset4 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset4 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        break;
                    }
                case 2:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset5 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset5 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt64Size(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 3:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset6 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset6 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 4:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset7 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset7 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 5:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset8 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset8 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        break;
                    }
                case 6:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset9 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset9 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        break;
                    }
                case 7:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset10 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset10 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        break;
                    }
                case 8:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset11 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset11 == 0) {
                        break;
                    } else {
                        java.lang.Object value = unsafe.getObject(message, offset);
                        if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) value);
                            break;
                        } else {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value);
                            break;
                        }
                    }
                case 9:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset12 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset12 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeMessage(number, unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    }
                case 10:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset13 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset13 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) unsafe.getObject(message, offset));
                        break;
                    }
                case 11:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset14 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset14 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32Size(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 12:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset15 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset15 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 13:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset16 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset16 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        break;
                    }
                case 14:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset17 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset17 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        break;
                    }
                case 15:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset18 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset18 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt32Size(number, unsafe.getInt(message, offset));
                        break;
                    }
                case 16:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset19 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset19 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt64Size(number, unsafe.getLong(message, offset));
                        break;
                    }
                case 17:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int currentPresenceFieldOffset20 = currentPresenceField & presenceMask;
                    if (currentPresenceFieldOffset20 == 0) {
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.crypto.tink.shaded.protobuf.MessageLite) unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    }
                case 18:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 19:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 20:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 21:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 22:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 23:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 24:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 25:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeBoolList(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 26:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeStringList(number, (java.util.List) unsafe.getObject(message, offset));
                    break;
                case 27:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeMessageList(number, (java.util.List) unsafe.getObject(message, offset), getMessageFieldSchema(i));
                    break;
                case 28:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeByteStringList(number, (java.util.List) unsafe.getObject(message, offset));
                    break;
                case 29:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 30:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeEnumList(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 31:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 32:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 33:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt32List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 34:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt64List(number, (java.util.List) unsafe.getObject(message, offset), false);
                    break;
                case 35:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize2 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize2 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize2);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize2) + fieldSize2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize3 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize3 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize3);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize3) + fieldSize3;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize4 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize4 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize4);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize4) + fieldSize4;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize5 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize5 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize5);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize5) + fieldSize5;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize6 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize6 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize6);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize6) + fieldSize6;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize7 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize7 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize7);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize7) + fieldSize7;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize8 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeBoolListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize8 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize8);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize8) + fieldSize8;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize9 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize9 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize9);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize9) + fieldSize9;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize10 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeEnumListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize10 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize10);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize10) + fieldSize10;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize11 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize11 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize11);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize11) + fieldSize11;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize12 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize12 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize12);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize12) + fieldSize12;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize13 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize13 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize13);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize13) + fieldSize13;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    int fieldSize14 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize14 > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, presenceMaskAndOffset, fieldSize14);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize14) + fieldSize14;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    currentPresenceFieldOffset = currentPresenceFieldOffset2;
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeGroupList(number, (java.util.List) unsafe.getObject(message, offset), getMessageFieldSchema(i));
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
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 52:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 53:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt64Size(number, oneofLongAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 54:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(number, oneofLongAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 55:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 56:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 57:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 58:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 59:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        java.lang.Object value2 = unsafe.getObject(message, offset);
                        if (value2 instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) value2);
                        } else {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value2);
                        }
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 60:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeMessage(number, unsafe.getObject(message, offset), getMessageFieldSchema(i));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 61:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) unsafe.getObject(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 62:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32Size(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 63:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 64:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 65:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 66:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt32Size(number, oneofIntAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 67:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt64Size(number, oneofLongAt(message, offset));
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    }
                case 68:
                    if (!isOneofPresent(message, number, i)) {
                        currentPresenceFieldOffset = currentPresenceFieldOffset2;
                        break;
                    } else {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.crypto.tink.shaded.protobuf.MessageLite) unsafe.getObject(message, offset), getMessageFieldSchema(i));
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
        int cachedSizeOffset;
        sun.misc.Unsafe unsafe = UNSAFE;
        int size = 0;
        for (int i = 0; i < this.buffer.length; i += 3) {
            int typeAndOffset = typeAndOffsetAt(i);
            int fieldType = type(typeAndOffset);
            int number = numberAt(i);
            long offset = offset(typeAndOffset);
            if (fieldType >= com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE_LIST_PACKED.id() && fieldType <= com.google.crypto.tink.shaded.protobuf.FieldType.SINT64_LIST_PACKED.id()) {
                cachedSizeOffset = this.buffer[i + 2] & 1048575;
            } else {
                cachedSizeOffset = 0;
            }
            switch (fieldType) {
                case 0:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt64Size(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (isFieldPresent(message, i)) {
                        java.lang.Object value = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
                        if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) value);
                            break;
                        } else {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeMessage(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32Size(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt32Size(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt64Size(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (isFieldPresent(message, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.crypto.tink.shaded.protobuf.MessageLite) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                    break;
                case 19:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                    break;
                case 20:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt64List(number, listAt(message, offset), false);
                    break;
                case 21:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt64List(number, listAt(message, offset), false);
                    break;
                case 22:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt32List(number, listAt(message, offset), false);
                    break;
                case 23:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                    break;
                case 24:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                    break;
                case 25:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeBoolList(number, listAt(message, offset), false);
                    break;
                case 26:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeStringList(number, listAt(message, offset));
                    break;
                case 27:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeMessageList(number, listAt(message, offset), getMessageFieldSchema(i));
                    break;
                case 28:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeByteStringList(number, listAt(message, offset));
                    break;
                case 29:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt32List(number, listAt(message, offset), false);
                    break;
                case 30:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeEnumList(number, listAt(message, offset), false);
                    break;
                case 31:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32List(number, listAt(message, offset), false);
                    break;
                case 32:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64List(number, listAt(message, offset), false);
                    break;
                case 33:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt32List(number, listAt(message, offset), false);
                    break;
                case 34:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt64List(number, listAt(message, offset), false);
                    break;
                case 35:
                    int fieldSize = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize) + fieldSize;
                        break;
                    }
                case 36:
                    int fieldSize2 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize2 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize2);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize2) + fieldSize2;
                        break;
                    }
                case 37:
                    int fieldSize3 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize3 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize3);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize3) + fieldSize3;
                        break;
                    }
                case 38:
                    int fieldSize4 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize4 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize4);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize4) + fieldSize4;
                        break;
                    }
                case 39:
                    int fieldSize5 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize5 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize5);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize5) + fieldSize5;
                        break;
                    }
                case 40:
                    int fieldSize6 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize6 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize6);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize6) + fieldSize6;
                        break;
                    }
                case 41:
                    int fieldSize7 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize7 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize7);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize7) + fieldSize7;
                        break;
                    }
                case 42:
                    int fieldSize8 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeBoolListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize8 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize8);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize8) + fieldSize8;
                        break;
                    }
                case 43:
                    int fieldSize9 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeUInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize9 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize9);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize9) + fieldSize9;
                        break;
                    }
                case 44:
                    int fieldSize10 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeEnumListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize10 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize10);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize10) + fieldSize10;
                        break;
                    }
                case 45:
                    int fieldSize11 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize11 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize11);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize11) + fieldSize11;
                        break;
                    }
                case 46:
                    int fieldSize12 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeFixed64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize12 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize12);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize12) + fieldSize12;
                        break;
                    }
                case 47:
                    int fieldSize13 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt32ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize13 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize13);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize13) + fieldSize13;
                        break;
                    }
                case 48:
                    int fieldSize14 = com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeSInt64ListNoTag((java.util.List) unsafe.getObject(message, offset));
                    if (fieldSize14 <= 0) {
                        break;
                    } else {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(message, cachedSizeOffset, fieldSize14);
                        }
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(fieldSize14) + fieldSize14;
                        break;
                    }
                case 49:
                    size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeGroupList(number, listAt(message, offset), getMessageFieldSchema(i));
                    break;
                case 50:
                    size += this.mapFieldSchema.getSerializedSize(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), getMapFieldDefaultEntry(i));
                    break;
                case 51:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSize(number, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFloatSize(number, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt64Size(number, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(number, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(number, true);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (isOneofPresent(message, number, i)) {
                        java.lang.Object value2 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
                        if (value2 instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) value2);
                            break;
                        } else {
                            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSize(number, (java.lang.String) value2);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.SchemaUtil.computeSizeMessage(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(number, (com.google.crypto.tink.shaded.protobuf.ByteString) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32Size(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed32Size(number, 0);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed64Size(number, 0L);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt32Size(number, oneofIntAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt64Size(number, oneofLongAt(message, offset));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (isOneofPresent(message, number, i)) {
                        size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeGroupSize(number, (com.google.crypto.tink.shaded.protobuf.MessageLite) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset), getMessageFieldSchema(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        return size + getUnknownFieldsSerializedSize(this.unknownFieldSchema, message);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> schema, T message) {
        UT unknowns = schema.getFromMessage(message);
        return schema.getSerializedSize(unknowns);
    }

    private static java.util.List<?> listAt(java.lang.Object message, long offset) {
        return (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void writeTo(T message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        if (writer.fieldOrder() == com.google.crypto.tink.shaded.protobuf.Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(message, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(message, writer);
        } else {
            writeFieldsInAscendingOrderProto2(message, writer);
        }
    }

    private void writeFieldsInAscendingOrderProto2(T message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        java.util.Map.Entry nextExtension;
        int currentPresenceFieldOffset;
        java.util.Iterator<? extends java.util.Map.Entry<?, ?>> extensionIterator = null;
        java.util.Map.Entry nextExtension2 = null;
        if (this.hasExtensions) {
            com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions = this.extensionSchema.getExtensions(message);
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
                        writer.writeBytes(number, (com.google.crypto.tink.shaded.protobuf.ByteString) unsafe.getObject(message, offset));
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
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(currentPresenceFieldOffset4, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 19:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset5 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(currentPresenceFieldOffset5, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 20:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset6 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(currentPresenceFieldOffset6, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 21:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset7 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(currentPresenceFieldOffset7, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 22:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset8 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(currentPresenceFieldOffset8, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 23:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset9 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(currentPresenceFieldOffset9, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 24:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset10 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(currentPresenceFieldOffset10, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 25:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset11 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(currentPresenceFieldOffset11, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 26:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeStringList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer);
                    break;
                case 27:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeMessageList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, getMessageFieldSchema(pos));
                    break;
                case 28:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBytesList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer);
                    break;
                case 29:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset12 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(currentPresenceFieldOffset12, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 30:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset13 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeEnumList(currentPresenceFieldOffset13, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 31:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset14 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(currentPresenceFieldOffset14, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 32:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset15 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(currentPresenceFieldOffset15, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 33:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset16 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(currentPresenceFieldOffset16, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 34:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    int currentPresenceFieldOffset17 = numberAt(pos);
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(currentPresenceFieldOffset17, (java.util.List) unsafe.getObject(message, offset), writer, false);
                    break;
                case 35:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 36:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 37:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 38:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 39:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 40:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 41:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 42:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 43:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 44:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 45:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 46:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 47:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 48:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, true);
                    break;
                case 49:
                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeGroupList(numberAt(pos), (java.util.List) unsafe.getObject(message, offset), writer, getMessageFieldSchema(pos));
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
                        writer.writeBytes(number, (com.google.crypto.tink.shaded.protobuf.ByteString) unsafe.getObject(message, offset));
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

    private void writeFieldsInAscendingOrderProto3(T message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        java.util.Iterator<? extends java.util.Map.Entry<?, ?>> extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if (this.hasExtensions) {
            com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions = this.extensionSchema.getExtensions(message);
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
                        writeString(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (isFieldPresent(message, pos)) {
                        java.lang.Object value = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                        writer.writeMessage(number, value, getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (isFieldPresent(message, pos)) {
                        writer.writeBytes(number, (com.google.crypto.tink.shaded.protobuf.ByteString) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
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
                        writer.writeGroup(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 19:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 20:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 21:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 22:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 23:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 24:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 25:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 26:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeStringList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                    break;
                case 27:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeMessageList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                    break;
                case 28:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBytesList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                    break;
                case 29:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 30:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 31:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 32:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 33:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 34:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                    break;
                case 35:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 36:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 37:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 38:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 39:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 40:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 41:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 42:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 43:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 44:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 45:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 46:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 47:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 48:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                    break;
                case 49:
                    com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeGroupList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                    break;
                case 50:
                    writeMapHelper(writer, number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), pos);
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
                        writeString(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (isOneofPresent(message, number, pos)) {
                        java.lang.Object value2 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                        writer.writeMessage(number, value2, getMessageFieldSchema(pos));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (isOneofPresent(message, number, pos)) {
                        writer.writeBytes(number, (com.google.crypto.tink.shaded.protobuf.ByteString) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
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
                        writer.writeGroup(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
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

    private void writeFieldsInDescendingOrder(T message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        writeUnknownInMessageTo(this.unknownFieldSchema, message, writer);
        java.util.Iterator<? extends java.util.Map.Entry<?, ?>> extensionIterator = null;
        java.util.Map.Entry nextExtension = null;
        if (this.hasExtensions) {
            com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions = this.extensionSchema.getExtensions(message);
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
                            writeString(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                            break;
                        }
                    case 9:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            java.lang.Object value = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                            writer.writeMessage(number, value, getMessageFieldSchema(pos));
                            break;
                        }
                    case 10:
                        if (!isFieldPresent(message, pos)) {
                            break;
                        } else {
                            writer.writeBytes(number, (com.google.crypto.tink.shaded.protobuf.ByteString) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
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
                            writer.writeGroup(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
                            break;
                        }
                    case 18:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 19:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 20:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 21:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 22:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 23:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 24:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 25:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 26:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeStringList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    case 27:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeMessageList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                        break;
                    case 28:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBytesList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                        break;
                    case 29:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 30:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 31:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 32:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 33:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 34:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, false);
                        break;
                    case 35:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeDoubleList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 36:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFloatList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 37:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 38:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 39:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 40:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 41:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 42:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeBoolList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 43:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeUInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 44:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeEnumList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 45:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 46:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSFixed64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 47:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt32List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 48:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeSInt64List(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, true);
                        break;
                    case 49:
                        com.google.crypto.tink.shaded.protobuf.SchemaUtil.writeGroupList(numberAt(pos), (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer, getMessageFieldSchema(pos));
                        break;
                    case 50:
                        writeMapHelper(writer, number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), pos);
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
                            writeString(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), writer);
                            break;
                        }
                    case 60:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            java.lang.Object value2 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
                            writer.writeMessage(number, value2, getMessageFieldSchema(pos));
                            break;
                        }
                    case 61:
                        if (!isOneofPresent(message, number, pos)) {
                            break;
                        } else {
                            writer.writeBytes(number, (com.google.crypto.tink.shaded.protobuf.ByteString) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)));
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
                            writer.writeGroup(number, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset)), getMessageFieldSchema(pos));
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

    private <K, V> void writeMapHelper(com.google.crypto.tink.shaded.protobuf.Writer writer, int number, java.lang.Object mapField, int pos) throws java.io.IOException {
        if (mapField != null) {
            writer.writeMap(number, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(pos)), this.mapFieldSchema.forMapData(mapField));
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> schema, T message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        schema.writeTo(schema.getFromMessage(message), writer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(T message, com.google.crypto.tink.shaded.protobuf.Reader reader, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.lang.Throwable {
        if (extensionRegistry == null) {
            throw new java.lang.NullPointerException();
        }
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, message, reader, extensionRegistry);
    }

    /* JADX WARN: Code restructure failed: missing block: B:247:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        r1 = r18.checkInitializedCount;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        if (r1 >= r18.repeatedFieldOffsetStart) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
    
        r13 = filterMapUnknownEnumValues(r21, r18.intArray[r1], r13, r19);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
    
        if (r13 == null) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a4, code lost:
    
        r19.setBuilderToMessage(r21, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a7, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x06ac A[Catch: all -> 0x06f1, TRY_LEAVE, TryCatch #1 {all -> 0x06f1, blocks: (B:27:0x0066, B:28:0x006e, B:30:0x0077, B:34:0x0082, B:35:0x0087, B:46:0x00ab, B:48:0x00b0, B:52:0x00ba, B:161:0x0685, B:173:0x06a6, B:175:0x06ac, B:185:0x06cb, B:186:0x06d0, B:56:0x00d6, B:57:0x00ec, B:58:0x0102, B:59:0x0118, B:60:0x012e, B:62:0x0138, B:65:0x013f, B:66:0x0148, B:67:0x0159, B:68:0x016f, B:69:0x0180, B:71:0x0187, B:73:0x01b6, B:72:0x01a3, B:74:0x01bc, B:75:0x01c5, B:76:0x01db, B:77:0x01f1, B:78:0x0207, B:79:0x021d, B:80:0x0233, B:81:0x0249, B:82:0x025f, B:83:0x0275, B:93:0x02ac, B:94:0x02bf, B:95:0x02d2, B:96:0x02e5, B:97:0x02f8, B:98:0x0315, B:99:0x0328, B:100:0x033b, B:101:0x034e, B:102:0x0361, B:103:0x0374, B:104:0x0387, B:105:0x039a, B:106:0x03ad, B:107:0x03c0, B:108:0x03d3, B:109:0x03e6, B:110:0x03f9, B:111:0x040c, B:112:0x0429, B:113:0x043c, B:114:0x044f, B:119:0x0470, B:120:0x0475, B:121:0x0485, B:122:0x0495, B:123:0x04a5, B:124:0x04b5, B:125:0x04c5, B:126:0x04d5, B:127:0x04e5, B:128:0x04f5, B:130:0x04fd, B:131:0x051a, B:132:0x052f, B:133:0x0540, B:134:0x0551, B:135:0x0562, B:136:0x0573, B:138:0x057e, B:141:0x0585, B:142:0x058d, B:143:0x0599, B:144:0x05aa, B:145:0x05bb, B:147:0x05c3, B:148:0x05e0, B:149:0x05f5, B:150:0x05fe, B:151:0x060f, B:152:0x0620, B:153:0x0631, B:154:0x0641, B:155:0x0651, B:156:0x0661, B:157:0x0671, B:55:0x00c1, B:88:0x028e, B:90:0x02a0), top: B:209:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0700 A[LOOP:5: B:201:0x06fc->B:203:0x0700, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v100 */
    /* JADX WARN: Type inference failed for: r16v101 */
    /* JADX WARN: Type inference failed for: r16v102 */
    /* JADX WARN: Type inference failed for: r16v103 */
    /* JADX WARN: Type inference failed for: r16v104 */
    /* JADX WARN: Type inference failed for: r16v105 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v32 */
    /* JADX WARN: Type inference failed for: r16v33 */
    /* JADX WARN: Type inference failed for: r16v34 */
    /* JADX WARN: Type inference failed for: r16v35 */
    /* JADX WARN: Type inference failed for: r16v36 */
    /* JADX WARN: Type inference failed for: r16v37 */
    /* JADX WARN: Type inference failed for: r16v38 */
    /* JADX WARN: Type inference failed for: r16v39 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v40 */
    /* JADX WARN: Type inference failed for: r16v41 */
    /* JADX WARN: Type inference failed for: r16v42 */
    /* JADX WARN: Type inference failed for: r16v43 */
    /* JADX WARN: Type inference failed for: r16v44 */
    /* JADX WARN: Type inference failed for: r16v45 */
    /* JADX WARN: Type inference failed for: r16v46 */
    /* JADX WARN: Type inference failed for: r16v47 */
    /* JADX WARN: Type inference failed for: r16v48 */
    /* JADX WARN: Type inference failed for: r16v49 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v50 */
    /* JADX WARN: Type inference failed for: r16v51 */
    /* JADX WARN: Type inference failed for: r16v52 */
    /* JADX WARN: Type inference failed for: r16v53 */
    /* JADX WARN: Type inference failed for: r16v54 */
    /* JADX WARN: Type inference failed for: r16v55 */
    /* JADX WARN: Type inference failed for: r16v56 */
    /* JADX WARN: Type inference failed for: r16v57 */
    /* JADX WARN: Type inference failed for: r16v58 */
    /* JADX WARN: Type inference failed for: r16v59 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v60 */
    /* JADX WARN: Type inference failed for: r16v61 */
    /* JADX WARN: Type inference failed for: r16v62 */
    /* JADX WARN: Type inference failed for: r16v63 */
    /* JADX WARN: Type inference failed for: r16v64 */
    /* JADX WARN: Type inference failed for: r16v65 */
    /* JADX WARN: Type inference failed for: r16v66 */
    /* JADX WARN: Type inference failed for: r16v67 */
    /* JADX WARN: Type inference failed for: r16v68 */
    /* JADX WARN: Type inference failed for: r16v69 */
    /* JADX WARN: Type inference failed for: r16v7, types: [int] */
    /* JADX WARN: Type inference failed for: r16v70 */
    /* JADX WARN: Type inference failed for: r16v71 */
    /* JADX WARN: Type inference failed for: r16v72 */
    /* JADX WARN: Type inference failed for: r16v73 */
    /* JADX WARN: Type inference failed for: r16v74 */
    /* JADX WARN: Type inference failed for: r16v75 */
    /* JADX WARN: Type inference failed for: r16v76 */
    /* JADX WARN: Type inference failed for: r16v77 */
    /* JADX WARN: Type inference failed for: r16v78 */
    /* JADX WARN: Type inference failed for: r16v79 */
    /* JADX WARN: Type inference failed for: r16v80 */
    /* JADX WARN: Type inference failed for: r16v81 */
    /* JADX WARN: Type inference failed for: r16v82 */
    /* JADX WARN: Type inference failed for: r16v83 */
    /* JADX WARN: Type inference failed for: r16v84 */
    /* JADX WARN: Type inference failed for: r16v85 */
    /* JADX WARN: Type inference failed for: r16v86 */
    /* JADX WARN: Type inference failed for: r16v87 */
    /* JADX WARN: Type inference failed for: r16v88 */
    /* JADX WARN: Type inference failed for: r16v89 */
    /* JADX WARN: Type inference failed for: r16v90 */
    /* JADX WARN: Type inference failed for: r16v91 */
    /* JADX WARN: Type inference failed for: r16v92 */
    /* JADX WARN: Type inference failed for: r16v93 */
    /* JADX WARN: Type inference failed for: r16v94 */
    /* JADX WARN: Type inference failed for: r16v95 */
    /* JADX WARN: Type inference failed for: r16v96 */
    /* JADX WARN: Type inference failed for: r16v97 */
    /* JADX WARN: Type inference failed for: r16v98 */
    /* JADX WARN: Type inference failed for: r16v99 */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> r19, com.google.crypto.tink.shaded.protobuf.ExtensionSchema<ET> r20, T r21, com.google.crypto.tink.shaded.protobuf.Reader r22, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.MessageSchema.mergeFromHelper(com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema, com.google.crypto.tink.shaded.protobuf.ExtensionSchema, java.lang.Object, com.google.crypto.tink.shaded.protobuf.Reader, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite):void");
    }

    static com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite getMutableUnknownFields(java.lang.Object message) {
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields = ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) message).unknownFields;
        if (unknownFields == com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields2 = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.newInstance();
            ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) message).unknownFields = unknownFields2;
            return unknownFields2;
        }
        return unknownFields;
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.MessageSchema$1, reason: invalid class name */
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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
        }
    }

    private int decodeMapEntryValue(byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType, java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        switch (com.google.crypto.tink.shaded.protobuf.MessageSchema.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int position2 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = java.lang.Boolean.valueOf(registers.long1 != 0);
                return position2;
            case 2:
                return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeBytes(data, position, registers);
            case 3:
                registers.object1 = java.lang.Double.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeDouble(data, position));
                return position + 8;
            case 4:
            case 5:
                registers.object1 = java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed32(data, position));
                return position + 4;
            case 6:
            case 7:
                registers.object1 = java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed64(data, position));
                return position + 8;
            case 8:
                registers.object1 = java.lang.Float.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFloat(data, position));
                return position + 4;
            case 9:
            case 10:
            case 11:
                int position3 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                registers.object1 = java.lang.Integer.valueOf(registers.int1);
                return position3;
            case 12:
            case 13:
                int position4 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = java.lang.Long.valueOf(registers.long1);
                return position4;
            case 14:
                return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageField(com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) messageType), data, position, limit, registers);
            case 15:
                int position5 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
                registers.object1 = java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers.int1));
                return position5;
            case 16:
                int position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                registers.object1 = java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers.long1));
                return position6;
            case 17:
                return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeStringRequireUtf8(data, position, registers);
            default:
                throw new java.lang.RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata, java.util.Map<K, V> target, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int tag;
        int position2;
        int position3;
        int length;
        int position4 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position, registers);
        int wireType = registers.int1;
        if (wireType < 0 || wireType > limit - position4) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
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
                int position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(tag2, data, position5, registers);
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
                position4 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.skipField(tag, data, position3, limit, registers);
                wireType = length;
            } else {
                position3 = position2;
                length = wireType;
                if (wireType2 != metadata.keyType.getWireType()) {
                    position4 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.skipField(tag, data, position3, limit, registers);
                    wireType = length;
                } else {
                    position4 = decodeMapEntryValue(data, position3, limit, metadata.keyType, null, registers);
                    obj = registers.object1;
                    wireType = length;
                }
            }
        }
        if (position4 != end) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        target.put(obj, obj2);
        return end;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int parseRepeatedField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int bufferPosition, long typeAndOffset, int fieldType, long fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list;
        int position2;
        sun.misc.Unsafe unsafe = UNSAFE;
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list2 = (com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) unsafe.getObject(message, fieldOffset);
        if (list2.isModifiable()) {
            list = list2;
        } else {
            int size = list2.size();
            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list3 = list2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(message, fieldOffset, list3);
            list = list3;
        }
        switch (fieldType) {
            case 18:
            case 35:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list4 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedDoubleList(data, position, list4, registers);
                }
                if (wireType == 1) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeDoubleList(tag, data, position, limit, list4, registers);
                }
                break;
            case 19:
            case 36:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list5 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedFloatList(data, position, list5, registers);
                }
                if (wireType == 5) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFloatList(tag, data, position, limit, list5, registers);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list6 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedVarint64List(data, position, list6, registers);
                }
                if (wireType == 0) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64List(tag, data, position, limit, list6, registers);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list7 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedVarint32List(data, position, list7, registers);
                }
                if (wireType == 0) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32List(tag, data, position, limit, list7, registers);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list8 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedFixed64List(data, position, list8, registers);
                }
                if (wireType == 1) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed64List(tag, data, position, limit, list8, registers);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list9 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedFixed32List(data, position, list9, registers);
                }
                if (wireType == 5) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed32List(tag, data, position, limit, list9, registers);
                }
                break;
            case 25:
            case 42:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list10 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedBoolList(data, position, list10, registers);
                }
                if (wireType == 0) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeBoolList(tag, data, position, limit, list10, registers);
                }
                break;
            case 26:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list11 = list;
                if (wireType == 2) {
                    if ((typeAndOffset & 536870912) == 0) {
                        return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeStringList(tag, data, position, limit, list11, registers);
                    }
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeStringListRequireUtf8(tag, data, position, limit, list11, registers);
                }
                break;
            case 27:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list12 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, list12, registers);
                }
                break;
            case 28:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list13 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeBytesList(tag, data, position, limit, list13, registers);
                }
                break;
            case 30:
            case 44:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list14 = list;
                if (wireType == 2) {
                    position2 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedVarint32List(data, position, list14, registers);
                } else if (wireType != 0) {
                    break;
                } else {
                    position2 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32List(tag, data, position, limit, list14, registers);
                }
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields = ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) message).unknownFields;
                if (unknownFields == com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFields = null;
                }
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields2 = (com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) com.google.crypto.tink.shaded.protobuf.SchemaUtil.filterUnknownEnumList(number, (java.util.List<java.lang.Integer>) list14, getEnumFieldVerifier(bufferPosition), unknownFields, (com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite>) this.unknownFieldSchema);
                if (unknownFields2 == null) {
                    return position2;
                }
                ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) message).unknownFields = unknownFields2;
                return position2;
            case 33:
            case 47:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list15 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedSInt32List(data, position, list15, registers);
                }
                if (wireType != 0) {
                    break;
                } else {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeSInt32List(tag, data, position, limit, list15, registers);
                }
            case 34:
            case 48:
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list16 = list;
                if (wireType == 2) {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodePackedSInt64List(data, position, list16, registers);
                }
                if (wireType != 0) {
                    break;
                } else {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeSInt64List(tag, data, position, limit, list16, registers);
                }
            case 49:
                if (wireType != 3) {
                    break;
                } else {
                    return com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeGroupList(getMessageFieldSchema(bufferPosition), tag, data, position, limit, list, registers);
                }
        }
        return position;
    }

    private <K, V> int parseMapField(T message, byte[] data, int position, int limit, int bufferPosition, long fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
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

    private int parseOneofField(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int typeAndOffset, int fieldType, long fieldOffset, int bufferPosition, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int position2;
        sun.misc.Unsafe unsafe;
        sun.misc.Unsafe unsafe2 = UNSAFE;
        long oneofCaseOffset = this.buffer[bufferPosition + 2] & 1048575;
        java.lang.Object object = null;
        switch (fieldType) {
            case 51:
                position2 = position;
                if (wireType == 1) {
                    unsafe2.putObject(message, fieldOffset, java.lang.Double.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeDouble(data, position)));
                    int position3 = position2 + 8;
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position3;
                }
                break;
            case 52:
                position2 = position;
                if (wireType == 5) {
                    unsafe2.putObject(message, fieldOffset, java.lang.Float.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFloat(data, position)));
                    int position4 = position2 + 4;
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position4;
                }
                break;
            case 53:
            case 54:
                position2 = position;
                if (wireType == 0) {
                    int position5 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(data, position2, registers);
                    unsafe2.putObject(message, fieldOffset, java.lang.Long.valueOf(registers.long1));
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position5;
                }
                break;
            case 55:
            case 62:
                position2 = position;
                if (wireType == 0) {
                    int position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position2, registers);
                    unsafe2.putObject(message, fieldOffset, java.lang.Integer.valueOf(registers.int1));
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position6;
                }
                break;
            case 56:
            case 65:
                position2 = position;
                if (wireType == 1) {
                    unsafe2.putObject(message, fieldOffset, java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed64(data, position)));
                    int position7 = position2 + 8;
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position7;
                }
                break;
            case 57:
            case 64:
                position2 = position;
                if (wireType == 5) {
                    unsafe2.putObject(message, fieldOffset, java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed32(data, position)));
                    int position8 = position2 + 4;
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position8;
                }
                break;
            case 58:
                position2 = position;
                if (wireType == 0) {
                    int position9 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(data, position2, registers);
                    unsafe2.putObject(message, fieldOffset, java.lang.Boolean.valueOf(registers.long1 != 0));
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position9;
                }
                break;
            case 59:
                position2 = position;
                if (wireType == 2) {
                    int position10 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position2, registers);
                    int length = registers.int1;
                    if (length == 0) {
                        unsafe2.putObject(message, fieldOffset, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
                    } else {
                        if ((typeAndOffset & ENFORCE_UTF8_MASK) != 0 && !com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(data, position10, position10 + length)) {
                            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidUtf8();
                        }
                        java.lang.String value = new java.lang.String(data, position10, length, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                        unsafe2.putObject(message, fieldOffset, value);
                        position10 += length;
                    }
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position10;
                }
                break;
            case 60:
                position2 = position;
                if (wireType != 2) {
                    break;
                } else {
                    int position11 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageField(getMessageFieldSchema(bufferPosition), data, position2, limit, registers);
                    if (unsafe2.getInt(message, oneofCaseOffset) == number) {
                        object = unsafe2.getObject(message, fieldOffset);
                    }
                    java.lang.Object oldValue = object;
                    if (oldValue == null) {
                        unsafe2.putObject(message, fieldOffset, registers.object1);
                    } else {
                        unsafe2.putObject(message, fieldOffset, com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(oldValue, registers.object1));
                    }
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position11;
                }
            case 61:
                position2 = position;
                if (wireType != 2) {
                    break;
                } else {
                    int position12 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeBytes(data, position2, registers);
                    unsafe2.putObject(message, fieldOffset, registers.object1);
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position12;
                }
            case 63:
                position2 = position;
                if (wireType != 0) {
                    break;
                } else {
                    int position13 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position2, registers);
                    int enumValue = registers.int1;
                    com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier enumVerifier = getEnumFieldVerifier(bufferPosition);
                    if (enumVerifier == null || enumVerifier.isInRange(enumValue)) {
                        unsafe = unsafe2;
                        unsafe.putObject(message, fieldOffset, java.lang.Integer.valueOf(enumValue));
                        unsafe.putInt(message, oneofCaseOffset, number);
                        return position13;
                    }
                    unsafe = unsafe2;
                    getMutableUnknownFields(message).storeField(tag, java.lang.Long.valueOf(enumValue));
                    return position13;
                }
            case 66:
                position2 = position;
                if (wireType != 0) {
                    break;
                } else {
                    int position14 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(data, position2, registers);
                    unsafe2.putObject(message, fieldOffset, java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers.int1)));
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position14;
                }
            case 67:
                if (wireType != 0) {
                    position2 = position;
                    break;
                } else {
                    int position15 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(data, position, registers);
                    unsafe2.putObject(message, fieldOffset, java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers.long1)));
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position15;
                }
            case 68:
                if (wireType != 3) {
                    position2 = position;
                    break;
                } else {
                    int endTag = (tag & (-8)) | 4;
                    int position16 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeGroupField(getMessageFieldSchema(bufferPosition), data, position, limit, endTag, registers);
                    if (unsafe2.getInt(message, oneofCaseOffset) == number) {
                        object = unsafe2.getObject(message, fieldOffset);
                    }
                    java.lang.Object oldValue2 = object;
                    if (oldValue2 == null) {
                        unsafe2.putObject(message, fieldOffset, registers.object1);
                    } else {
                        unsafe2.putObject(message, fieldOffset, com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(oldValue2, registers.object1));
                    }
                    unsafe2.putInt(message, oneofCaseOffset, number);
                    return position16;
                }
            default:
                position2 = position;
                break;
        }
        return position2;
    }

    private com.google.crypto.tink.shaded.protobuf.Schema getMessageFieldSchema(int pos) {
        int index = (pos / 3) * 2;
        com.google.crypto.tink.shaded.protobuf.Schema schema = (com.google.crypto.tink.shaded.protobuf.Schema) this.objects[index];
        if (schema != null) {
            return schema;
        }
        com.google.crypto.tink.shaded.protobuf.Schema schema2 = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) this.objects[index + 1]);
        this.objects[index] = schema2;
        return schema2;
    }

    private java.lang.Object getMapFieldDefaultEntry(int pos) {
        return this.objects[(pos / 3) * 2];
    }

    private com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier getEnumFieldVerifier(int pos) {
        return (com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier) this.objects[((pos / 3) * 2) + 1];
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0094. Please report as an issue. */
    int parseProto2Message(T message, byte[] data, int position, int limit, int endGroup, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        sun.misc.Unsafe unsafe;
        int i;
        com.google.crypto.tink.shaded.protobuf.MessageSchema<T> messageSchema;
        T t;
        int tag;
        int position2;
        int pos;
        int tag2;
        int pos2;
        int position3;
        int currentPresenceField;
        com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers2;
        int position4;
        int position5;
        int currentPresenceFieldOffset;
        int currentPresenceFieldOffset2;
        int pos3;
        sun.misc.Unsafe unsafe2;
        int tag3;
        com.google.crypto.tink.shaded.protobuf.MessageSchema<T> messageSchema2 = this;
        T t2 = message;
        byte[] bArr = data;
        int position6 = limit;
        int i2 = endGroup;
        com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers3 = registers;
        sun.misc.Unsafe unsafe3 = UNSAFE;
        int tag4 = 0;
        int oldNumber = -1;
        int pos4 = 0;
        int currentPresenceFieldOffset3 = 1048575;
        int currentPresenceField2 = 0;
        int position7 = position;
        while (true) {
            if (position7 < position6) {
                int position8 = position7 + 1;
                int tag5 = bArr[position7];
                if (tag5 >= 0) {
                    tag = tag5;
                    position2 = position8;
                } else {
                    int position9 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(tag5, bArr, position8, registers3);
                    int tag6 = registers3.int1;
                    tag = tag6;
                    position2 = position9;
                }
                int position10 = tag >>> 3;
                int wireType = tag & 7;
                if (position10 > oldNumber) {
                    pos = messageSchema2.positionForFieldNumber(position10, pos4 / 3);
                } else {
                    int pos5 = messageSchema2.positionForFieldNumber(position10);
                    pos = pos5;
                }
                if (pos == -1) {
                    tag2 = tag;
                    pos2 = 0;
                    position3 = position2;
                    currentPresenceField = currentPresenceField2;
                    unsafe = unsafe3;
                } else {
                    int typeAndOffset = messageSchema2.buffer[pos + 1];
                    int fieldType = type(typeAndOffset);
                    long fieldOffset = offset(typeAndOffset);
                    int tag7 = tag;
                    if (fieldType <= 17) {
                        int presenceMaskAndOffset = messageSchema2.buffer[pos + 2];
                        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                        int presenceFieldOffset = presenceMaskAndOffset & 1048575;
                        if (presenceFieldOffset == currentPresenceFieldOffset3) {
                            position4 = position2;
                            position5 = fieldType;
                        } else {
                            if (currentPresenceFieldOffset3 == 1048575) {
                                position4 = position2;
                            } else {
                                position4 = position2;
                                unsafe3.putInt(t2, currentPresenceFieldOffset3, currentPresenceField2);
                            }
                            position5 = fieldType;
                            currentPresenceField2 = unsafe3.getInt(t2, presenceFieldOffset);
                            currentPresenceFieldOffset3 = presenceFieldOffset;
                        }
                        switch (position5) {
                            case 0:
                                pos3 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                unsafe2 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 == 1) {
                                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putDouble(t2, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeDouble(bArr, position3));
                                    position7 = position3 + 8;
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag2;
                                    position6 = limit;
                                    i2 = endGroup;
                                    unsafe3 = unsafe2;
                                    pos4 = pos3;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    messageSchema2 = this;
                                } else {
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 1:
                                pos3 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                unsafe2 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 == 5) {
                                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putFloat(t2, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFloat(bArr, position3));
                                    position7 = position3 + 4;
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag2;
                                    position6 = limit;
                                    i2 = endGroup;
                                    unsafe3 = unsafe2;
                                    pos4 = pos3;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    messageSchema2 = this;
                                } else {
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 2:
                            case 3:
                                pos3 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                unsafe2 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 == 0) {
                                    int position11 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(bArr, position3, registers3);
                                    unsafe2.putLong(message, fieldOffset, registers3.long1);
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag2;
                                    i2 = endGroup;
                                    unsafe3 = unsafe2;
                                    position7 = position11;
                                    pos4 = pos3;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    messageSchema2 = this;
                                    position6 = limit;
                                } else {
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 4:
                            case 11:
                                pos3 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                unsafe2 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 == 0) {
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(bArr, position3, registers3);
                                    unsafe2.putInt(t2, fieldOffset, registers3.int1);
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag2;
                                    position6 = limit;
                                    i2 = endGroup;
                                    unsafe3 = unsafe2;
                                    pos4 = pos3;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    messageSchema2 = this;
                                } else {
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 5:
                            case 14:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe4 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                int fieldType2 = pos;
                                position3 = position4;
                                if (currentPresenceFieldOffset2 != 1) {
                                    pos3 = fieldType2;
                                    tag2 = tag7;
                                    unsafe2 = unsafe4;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    unsafe4.putLong(message, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed64(bArr, position3));
                                    position7 = position3 + 8;
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag7;
                                    position6 = limit;
                                    i2 = endGroup;
                                    unsafe3 = unsafe4;
                                    pos4 = fieldType2;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    messageSchema2 = this;
                                }
                            case 6:
                            case 13:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe5 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                int fieldType3 = pos;
                                position3 = position4;
                                if (currentPresenceFieldOffset2 != 5) {
                                    pos3 = fieldType3;
                                    tag2 = tag7;
                                    unsafe2 = unsafe5;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    unsafe5.putInt(t2, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed32(bArr, position3));
                                    position7 = position3 + 4;
                                    currentPresenceField2 |= presenceMask;
                                    i2 = endGroup;
                                    position6 = limit;
                                    unsafe3 = unsafe5;
                                    pos4 = fieldType3;
                                    tag4 = tag7;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                }
                            case 7:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe6 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                int fieldType4 = pos;
                                position3 = position4;
                                if (currentPresenceFieldOffset2 != 0) {
                                    pos3 = fieldType4;
                                    tag2 = tag7;
                                    unsafe2 = unsafe6;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(bArr, position3, registers3);
                                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putBoolean(t2, fieldOffset, registers3.long1 != 0);
                                    currentPresenceField2 |= presenceMask;
                                    i2 = endGroup;
                                    position6 = limit;
                                    unsafe3 = unsafe6;
                                    pos4 = fieldType4;
                                    tag4 = tag7;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                }
                            case 8:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe7 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                int fieldType5 = pos;
                                position3 = position4;
                                if (currentPresenceFieldOffset2 != 2) {
                                    pos3 = fieldType5;
                                    tag2 = tag7;
                                    unsafe2 = unsafe7;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    if ((typeAndOffset & ENFORCE_UTF8_MASK) == 0) {
                                        position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeString(bArr, position3, registers3);
                                    } else {
                                        position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeStringRequireUtf8(bArr, position3, registers3);
                                    }
                                    unsafe7.putObject(t2, fieldOffset, registers3.object1);
                                    currentPresenceField2 |= presenceMask;
                                    i2 = endGroup;
                                    position6 = limit;
                                    unsafe3 = unsafe7;
                                    pos4 = fieldType5;
                                    tag4 = tag7;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                }
                            case 9:
                                int pos6 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe8 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                if (currentPresenceFieldOffset2 == 2) {
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageField(messageSchema2.getMessageFieldSchema(pos6), bArr, position3, limit, registers3);
                                    if ((currentPresenceField2 & presenceMask) == 0) {
                                        unsafe8.putObject(t2, fieldOffset, registers3.object1);
                                    } else {
                                        unsafe8.putObject(t2, fieldOffset, com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(unsafe8.getObject(t2, fieldOffset), registers3.object1));
                                    }
                                    currentPresenceField2 |= presenceMask;
                                    i2 = endGroup;
                                    position6 = limit;
                                    unsafe3 = unsafe8;
                                    pos4 = pos6;
                                    tag4 = tag7;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                } else {
                                    pos3 = pos6;
                                    tag2 = tag7;
                                    unsafe2 = unsafe8;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            case 10:
                                int pos7 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe9 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                if (currentPresenceFieldOffset2 != 2) {
                                    tag2 = tag7;
                                    pos3 = pos7;
                                    unsafe2 = unsafe9;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeBytes(bArr, position3, registers3);
                                    unsafe9.putObject(t2, fieldOffset, registers3.object1);
                                    currentPresenceField2 |= presenceMask;
                                    position6 = limit;
                                    i2 = endGroup;
                                    unsafe3 = unsafe9;
                                    tag4 = tag7;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    pos4 = pos7;
                                }
                            case 12:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe10 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 != 0) {
                                    pos3 = pos;
                                    unsafe2 = unsafe10;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(bArr, position3, registers3);
                                    int enumValue = registers3.int1;
                                    com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier enumVerifier = messageSchema2.getEnumFieldVerifier(pos);
                                    if (enumVerifier == null || enumVerifier.isInRange(enumValue)) {
                                        unsafe10.putInt(t2, fieldOffset, enumValue);
                                        currentPresenceField2 |= presenceMask;
                                        position6 = limit;
                                        i2 = endGroup;
                                        unsafe3 = unsafe10;
                                        tag4 = tag2;
                                        oldNumber = position10;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                        pos4 = pos;
                                    } else {
                                        getMutableUnknownFields(message).storeField(tag2, java.lang.Long.valueOf(enumValue));
                                        position6 = limit;
                                        i2 = endGroup;
                                        unsafe3 = unsafe10;
                                        tag4 = tag2;
                                        oldNumber = position10;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                        pos4 = pos;
                                    }
                                }
                                break;
                            case 15:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                sun.misc.Unsafe unsafe11 = unsafe3;
                                bArr = data;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 != 0) {
                                    pos3 = pos;
                                    unsafe2 = unsafe11;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(bArr, position3, registers3);
                                    unsafe11.putInt(t2, fieldOffset, com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers3.int1));
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag2;
                                    position6 = limit;
                                    i2 = endGroup;
                                    unsafe3 = unsafe11;
                                    pos4 = pos;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                }
                            case 16:
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                if (currentPresenceFieldOffset2 != 0) {
                                    pos3 = pos;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                } else {
                                    bArr = data;
                                    int position12 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(bArr, position3, registers3);
                                    unsafe3.putLong(message, fieldOffset, com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers3.long1));
                                    currentPresenceField2 |= presenceMask;
                                    tag4 = tag2;
                                    i2 = endGroup;
                                    pos4 = pos;
                                    position7 = position12;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    unsafe3 = unsafe3;
                                    position6 = limit;
                                }
                            case 17:
                                if (wireType == 3) {
                                    int endTag = (position10 << 3) | 4;
                                    int currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeGroupField(messageSchema2.getMessageFieldSchema(pos), data, position4, limit, endTag, registers);
                                    if ((currentPresenceField2 & presenceMask) == 0) {
                                        unsafe3.putObject(t2, fieldOffset, registers3.object1);
                                    } else {
                                        unsafe3.putObject(t2, fieldOffset, com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(unsafe3.getObject(t2, fieldOffset), registers3.object1));
                                    }
                                    currentPresenceField2 |= presenceMask;
                                    bArr = data;
                                    tag4 = tag7;
                                    position6 = limit;
                                    i2 = endGroup;
                                    pos4 = pos;
                                    oldNumber = position10;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset4;
                                } else {
                                    currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                    currentPresenceFieldOffset2 = wireType;
                                    position3 = position4;
                                    tag2 = tag7;
                                    pos3 = pos;
                                    unsafe2 = unsafe3;
                                    unsafe = unsafe2;
                                    currentPresenceField = currentPresenceField2;
                                    pos2 = pos3;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                    break;
                                }
                            default:
                                pos3 = pos;
                                currentPresenceFieldOffset = currentPresenceFieldOffset3;
                                unsafe2 = unsafe3;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = position4;
                                tag2 = tag7;
                                unsafe = unsafe2;
                                currentPresenceField = currentPresenceField2;
                                pos2 = pos3;
                                currentPresenceFieldOffset3 = currentPresenceFieldOffset;
                                break;
                        }
                    } else {
                        int position13 = position2;
                        int pos8 = pos;
                        int currentPresenceFieldOffset5 = currentPresenceFieldOffset3;
                        sun.misc.Unsafe unsafe12 = unsafe3;
                        tag2 = tag7;
                        if (fieldType != 27) {
                            pos2 = pos8;
                            if (fieldType <= 49) {
                                currentPresenceField = currentPresenceField2;
                                unsafe = unsafe12;
                                tag2 = tag2;
                                position7 = parseRepeatedField(message, data, position13, limit, tag2, position10, wireType, pos2, typeAndOffset, fieldType, fieldOffset, registers);
                                if (position7 != position13) {
                                    messageSchema2 = this;
                                    t2 = message;
                                    bArr = data;
                                    tag4 = tag2;
                                    position6 = limit;
                                    i2 = endGroup;
                                    registers3 = registers;
                                    oldNumber = position10;
                                    currentPresenceField2 = currentPresenceField;
                                    pos4 = pos2;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                    unsafe3 = unsafe;
                                } else {
                                    position3 = position7;
                                    currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                }
                            } else {
                                currentPresenceField = currentPresenceField2;
                                unsafe = unsafe12;
                                tag2 = tag2;
                                tag3 = position13;
                                if (fieldType == 50) {
                                    if (wireType == 2) {
                                        position7 = parseMapField(message, data, tag3, limit, pos2, fieldOffset, registers);
                                        if (position7 != tag3) {
                                            messageSchema2 = this;
                                            t2 = message;
                                            bArr = data;
                                            tag4 = tag2;
                                            position6 = limit;
                                            i2 = endGroup;
                                            registers3 = registers;
                                            oldNumber = position10;
                                            currentPresenceField2 = currentPresenceField;
                                            pos4 = pos2;
                                            currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                            unsafe3 = unsafe;
                                        } else {
                                            position3 = position7;
                                            currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                        }
                                    } else {
                                        position3 = tag3;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                    }
                                } else {
                                    position7 = parseOneofField(message, data, tag3, limit, tag2, position10, wireType, typeAndOffset, fieldType, fieldOffset, pos2, registers);
                                    if (position7 == tag3) {
                                        position3 = position7;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                    } else {
                                        messageSchema2 = this;
                                        t2 = message;
                                        bArr = data;
                                        tag4 = tag2;
                                        position6 = limit;
                                        i2 = endGroup;
                                        registers3 = registers;
                                        oldNumber = position10;
                                        currentPresenceField2 = currentPresenceField;
                                        pos4 = pos2;
                                        currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                                        unsafe3 = unsafe;
                                    }
                                }
                            }
                        } else if (wireType == 2) {
                            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list = (com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) unsafe12.getObject(t2, fieldOffset);
                            if (!list.isModifiable()) {
                                int size = list.size();
                                list = list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe12.putObject(t2, fieldOffset, list);
                            }
                            messageSchema2 = this;
                            position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(pos8), tag2, data, position13, limit, list, registers);
                            bArr = data;
                            position6 = limit;
                            i2 = endGroup;
                            oldNumber = position10;
                            unsafe3 = unsafe12;
                            tag4 = tag2;
                            pos4 = pos8;
                            currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                        } else {
                            pos2 = pos8;
                            currentPresenceField = currentPresenceField2;
                            unsafe = unsafe12;
                            tag3 = position13;
                            position3 = tag3;
                            currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                        }
                    }
                }
                int tag8 = tag2;
                i = endGroup;
                if (tag8 == i && i != 0) {
                    messageSchema = this;
                    tag4 = tag8;
                    position7 = position3;
                    currentPresenceField2 = currentPresenceField;
                } else {
                    if (!this.hasExtensions) {
                        registers2 = registers;
                    } else {
                        registers2 = registers;
                        if (registers2.extensionRegistry != com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry()) {
                            position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeExtensionOrUnknownField(tag8, data, position3, limit, message, this.defaultInstance, this.unknownFieldSchema, registers);
                        }
                        t2 = message;
                        position6 = limit;
                        tag4 = tag8;
                        messageSchema2 = this;
                        oldNumber = position10;
                        currentPresenceField2 = currentPresenceField;
                        pos4 = pos2;
                        unsafe3 = unsafe;
                        i2 = i;
                        registers3 = registers2;
                        bArr = data;
                    }
                    position7 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeUnknownField(tag8, data, position3, limit, getMutableUnknownFields(message), registers);
                    t2 = message;
                    position6 = limit;
                    tag4 = tag8;
                    messageSchema2 = this;
                    oldNumber = position10;
                    currentPresenceField2 = currentPresenceField;
                    pos4 = pos2;
                    unsafe3 = unsafe;
                    i2 = i;
                    registers3 = registers2;
                    bArr = data;
                }
            } else {
                unsafe = unsafe3;
                i = i2;
                messageSchema = messageSchema2;
            }
        }
        if (currentPresenceFieldOffset3 == 1048575) {
            t = message;
        } else {
            t = message;
            unsafe.putInt(t, currentPresenceFieldOffset3, currentPresenceField2);
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields = null;
        for (int i3 = messageSchema.checkInitializedCount; i3 < messageSchema.repeatedFieldOffsetStart; i3++) {
            unknownFields = (com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(t, messageSchema.intArray[i3], unknownFields, messageSchema.unknownFieldSchema);
        }
        if (unknownFields != null) {
            messageSchema.unknownFieldSchema.setBuilderToMessage(t, unknownFields);
        }
        if (i == 0) {
            if (position7 != limit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
            }
        } else if (position7 > limit || tag4 != i) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        return position7;
    }

    private int parseProto3Message(T message, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        int tag;
        int position2;
        int pos;
        int currentPresenceFieldOffset;
        sun.misc.Unsafe unsafe;
        int typeAndOffset;
        int typeAndOffset2;
        int currentPresenceFieldOffset2;
        int position3;
        int presenceFieldOffset;
        int currentPresenceField;
        int position4;
        int currentPresenceFieldOffset3;
        com.google.crypto.tink.shaded.protobuf.MessageSchema<T> messageSchema = this;
        T t = message;
        byte[] bArr = data;
        int position5 = limit;
        com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers2 = registers;
        sun.misc.Unsafe unsafe2 = UNSAFE;
        int oldNumber = -1;
        int pos2 = 0;
        int currentPresenceFieldOffset4 = 1048575;
        int currentPresenceField2 = 0;
        int position6 = position;
        while (position6 < position5) {
            int position7 = position6 + 1;
            int tag2 = bArr[position6];
            if (tag2 >= 0) {
                tag = tag2;
                position2 = position7;
            } else {
                int position8 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(tag2, bArr, position7, registers2);
                tag = registers2.int1;
                position2 = position8;
            }
            int number = tag >>> 3;
            int wireType = tag & 7;
            if (number > oldNumber) {
                pos = messageSchema.positionForFieldNumber(number, pos2 / 3);
            } else {
                int pos3 = messageSchema.positionForFieldNumber(number);
                pos = pos3;
            }
            if (pos == -1) {
                currentPresenceFieldOffset = 0;
                unsafe = unsafe2;
            } else {
                int typeAndOffset3 = messageSchema.buffer[pos + 1];
                int fieldType = type(typeAndOffset3);
                int position9 = position2;
                long fieldOffset = offset(typeAndOffset3);
                if (fieldType <= 17) {
                    int presenceMaskAndOffset = messageSchema.buffer[pos + 2];
                    int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
                    int presenceFieldOffset2 = presenceMaskAndOffset & 1048575;
                    if (presenceFieldOffset2 == currentPresenceFieldOffset4) {
                        typeAndOffset = typeAndOffset3;
                    } else {
                        if (currentPresenceFieldOffset4 == 1048575) {
                            typeAndOffset = typeAndOffset3;
                        } else {
                            typeAndOffset = typeAndOffset3;
                            unsafe2.putInt(t, currentPresenceFieldOffset4, currentPresenceField2);
                        }
                        if (presenceFieldOffset2 != 1048575) {
                            currentPresenceField2 = unsafe2.getInt(t, presenceFieldOffset2);
                        }
                        currentPresenceFieldOffset4 = presenceFieldOffset2;
                    }
                    switch (fieldType) {
                        case 0:
                            presenceFieldOffset = position9;
                            position3 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 == 1) {
                                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putDouble(t, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeDouble(bArr, presenceFieldOffset));
                                position6 = presenceFieldOffset + 8;
                                currentPresenceField2 |= presenceMask;
                                pos2 = position3;
                                position5 = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                break;
                            } else {
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            }
                        case 1:
                            presenceFieldOffset = position9;
                            position3 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 == 5) {
                                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putFloat(t, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFloat(bArr, presenceFieldOffset));
                                position6 = presenceFieldOffset + 4;
                                currentPresenceField2 |= presenceMask;
                                pos2 = position3;
                                position5 = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                break;
                            } else {
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            }
                        case 2:
                        case 3:
                            presenceFieldOffset = position9;
                            position3 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 == 0) {
                                int position10 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(bArr, presenceFieldOffset, registers2);
                                unsafe2.putLong(message, fieldOffset, registers2.long1);
                                currentPresenceField2 |= presenceMask;
                                pos2 = position3;
                                position6 = position10;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                break;
                            } else {
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            }
                        case 4:
                        case 11:
                            presenceFieldOffset = position9;
                            position3 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 == 0) {
                                position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(bArr, presenceFieldOffset, registers2);
                                unsafe2.putInt(t, fieldOffset, registers2.int1);
                                currentPresenceField2 |= presenceMask;
                                pos2 = position3;
                                position5 = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                break;
                            } else {
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            }
                        case 5:
                        case 14:
                            int presenceFieldOffset3 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 1) {
                                position3 = presenceFieldOffset3;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                unsafe2.putLong(message, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed64(bArr, position9));
                                position6 = position9 + 8;
                                currentPresenceField2 |= presenceMask;
                                pos2 = presenceFieldOffset3;
                                position5 = limit;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                break;
                            }
                        case 6:
                        case 13:
                            int presenceFieldOffset4 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 5) {
                                position3 = presenceFieldOffset4;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                unsafe2.putInt(t, fieldOffset, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeFixed32(bArr, position9));
                                position6 = position9 + 4;
                                currentPresenceField2 |= presenceMask;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                pos2 = presenceFieldOffset4;
                                break;
                            }
                        case 7:
                            int presenceFieldOffset5 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 0) {
                                position3 = presenceFieldOffset5;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(bArr, position9, registers2);
                                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putBoolean(t, fieldOffset, registers2.long1 != 0);
                                currentPresenceField2 |= presenceMask;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                pos2 = presenceFieldOffset5;
                                break;
                            }
                        case 8:
                            int typeAndOffset4 = typeAndOffset;
                            int presenceFieldOffset6 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 2) {
                                position3 = presenceFieldOffset6;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                if ((typeAndOffset4 & ENFORCE_UTF8_MASK) == 0) {
                                    position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeString(bArr, position9, registers2);
                                } else {
                                    position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeStringRequireUtf8(bArr, position9, registers2);
                                }
                                unsafe2.putObject(t, fieldOffset, registers2.object1);
                                currentPresenceField2 |= presenceMask;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                pos2 = presenceFieldOffset6;
                                break;
                            }
                        case 9:
                            int presenceFieldOffset7 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 == 2) {
                                position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageField(messageSchema.getMessageFieldSchema(presenceFieldOffset7), bArr, position9, limit, registers2);
                                java.lang.Object oldValue = unsafe2.getObject(t, fieldOffset);
                                if (oldValue == null) {
                                    unsafe2.putObject(t, fieldOffset, registers2.object1);
                                } else {
                                    unsafe2.putObject(t, fieldOffset, com.google.crypto.tink.shaded.protobuf.Internal.mergeMessage(oldValue, registers2.object1));
                                }
                                currentPresenceField2 |= presenceMask;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                pos2 = presenceFieldOffset7;
                                break;
                            } else {
                                position3 = presenceFieldOffset7;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            }
                        case 10:
                            int presenceFieldOffset8 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 2) {
                                position3 = presenceFieldOffset8;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeBytes(bArr, position9, registers2);
                                unsafe2.putObject(t, fieldOffset, registers2.object1);
                                currentPresenceField2 |= presenceMask;
                                pos2 = presenceFieldOffset8;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                break;
                            }
                        case 12:
                            int presenceFieldOffset9 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 0) {
                                position3 = presenceFieldOffset9;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(bArr, position9, registers2);
                                unsafe2.putInt(t, fieldOffset, registers2.int1);
                                currentPresenceField2 |= presenceMask;
                                pos2 = presenceFieldOffset9;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                break;
                            }
                        case 15:
                            int presenceFieldOffset10 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            if (currentPresenceFieldOffset2 != 0) {
                                position3 = presenceFieldOffset10;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint32(bArr, position9, registers2);
                                unsafe2.putInt(t, fieldOffset, com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag32(registers2.int1));
                                currentPresenceField2 |= presenceMask;
                                pos2 = presenceFieldOffset10;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                position5 = limit;
                                break;
                            }
                        case 16:
                            if (wireType != 0) {
                                typeAndOffset2 = currentPresenceFieldOffset4;
                                currentPresenceFieldOffset2 = wireType;
                                position3 = pos;
                                presenceFieldOffset = position9;
                                unsafe = unsafe2;
                                position2 = presenceFieldOffset;
                                currentPresenceFieldOffset4 = typeAndOffset2;
                                currentPresenceFieldOffset = position3;
                                break;
                            } else {
                                int position11 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeVarint64(bArr, position9, registers2);
                                unsafe2.putLong(message, fieldOffset, com.google.crypto.tink.shaded.protobuf.CodedInputStream.decodeZigZag64(registers2.long1));
                                currentPresenceField2 |= presenceMask;
                                pos2 = pos;
                                oldNumber = number;
                                currentPresenceFieldOffset4 = currentPresenceFieldOffset4;
                                position6 = position11;
                                position5 = limit;
                                break;
                            }
                        default:
                            presenceFieldOffset = position9;
                            position3 = pos;
                            typeAndOffset2 = currentPresenceFieldOffset4;
                            currentPresenceFieldOffset2 = wireType;
                            unsafe = unsafe2;
                            position2 = presenceFieldOffset;
                            currentPresenceFieldOffset4 = typeAndOffset2;
                            currentPresenceFieldOffset = position3;
                            break;
                    }
                } else {
                    int position12 = pos;
                    int currentPresenceFieldOffset5 = currentPresenceFieldOffset4;
                    if (fieldType != 27) {
                        sun.misc.Unsafe unsafe3 = unsafe2;
                        if (fieldType <= 49) {
                            int currentPresenceField3 = currentPresenceField2;
                            unsafe = unsafe3;
                            currentPresenceFieldOffset = position12;
                            position6 = parseRepeatedField(message, data, position9, limit, tag, number, wireType, position12, typeAndOffset3, fieldType, fieldOffset, registers);
                            if (position6 != position9) {
                                messageSchema = this;
                                t = message;
                                bArr = data;
                                position5 = limit;
                                registers2 = registers;
                                oldNumber = number;
                                pos2 = currentPresenceFieldOffset;
                                currentPresenceFieldOffset4 = currentPresenceFieldOffset5;
                                currentPresenceField2 = currentPresenceField3;
                                unsafe2 = unsafe;
                            } else {
                                position2 = position6;
                                currentPresenceFieldOffset4 = currentPresenceFieldOffset5;
                                currentPresenceField2 = currentPresenceField3;
                            }
                        } else {
                            currentPresenceField = currentPresenceField2;
                            position4 = position9;
                            unsafe = unsafe3;
                            currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                            currentPresenceFieldOffset = position12;
                            if (fieldType == 50) {
                                if (wireType == 2) {
                                    position6 = parseMapField(message, data, position4, limit, currentPresenceFieldOffset, fieldOffset, registers);
                                    if (position6 != position4) {
                                        messageSchema = this;
                                        t = message;
                                        bArr = data;
                                        position5 = limit;
                                        registers2 = registers;
                                        oldNumber = number;
                                        pos2 = currentPresenceFieldOffset;
                                        currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                        currentPresenceField2 = currentPresenceField;
                                        unsafe2 = unsafe;
                                    } else {
                                        position2 = position6;
                                        currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                        currentPresenceField2 = currentPresenceField;
                                    }
                                } else {
                                    currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                    position2 = position4;
                                    currentPresenceField2 = currentPresenceField;
                                }
                            } else {
                                position6 = parseOneofField(message, data, position4, limit, tag, number, wireType, typeAndOffset3, fieldType, fieldOffset, currentPresenceFieldOffset, registers);
                                if (position6 == position4) {
                                    position2 = position6;
                                    currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                    currentPresenceField2 = currentPresenceField;
                                } else {
                                    messageSchema = this;
                                    t = message;
                                    bArr = data;
                                    position5 = limit;
                                    registers2 = registers;
                                    oldNumber = number;
                                    pos2 = currentPresenceFieldOffset;
                                    currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                                    currentPresenceField2 = currentPresenceField;
                                    unsafe2 = unsafe;
                                }
                            }
                        }
                    } else if (wireType != 2) {
                        currentPresenceField = currentPresenceField2;
                        position4 = position9;
                        unsafe = unsafe2;
                        currentPresenceFieldOffset3 = currentPresenceFieldOffset5;
                        currentPresenceFieldOffset = position12;
                        currentPresenceFieldOffset4 = currentPresenceFieldOffset3;
                        position2 = position4;
                        currentPresenceField2 = currentPresenceField;
                    } else {
                        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list = (com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) unsafe2.getObject(t, fieldOffset);
                        if (!list.isModifiable()) {
                            int size = list.size();
                            list = list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t, fieldOffset, list);
                        }
                        position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeMessageList(messageSchema.getMessageFieldSchema(position12), tag, data, position9, limit, list, registers);
                        position5 = limit;
                        oldNumber = number;
                        currentPresenceFieldOffset4 = currentPresenceFieldOffset5;
                        pos2 = position12;
                        unsafe2 = unsafe2;
                    }
                }
            }
            position6 = com.google.crypto.tink.shaded.protobuf.ArrayDecoders.decodeUnknownField(tag, data, position2, limit, getMutableUnknownFields(message), registers);
            messageSchema = this;
            t = message;
            bArr = data;
            position5 = limit;
            registers2 = registers;
            oldNumber = number;
            pos2 = currentPresenceFieldOffset;
            unsafe2 = unsafe;
        }
        int currentPresenceField4 = currentPresenceField2;
        sun.misc.Unsafe unsafe4 = unsafe2;
        if (currentPresenceFieldOffset4 != 1048575) {
            unsafe4.putInt(message, currentPresenceFieldOffset4, currentPresenceField4);
        }
        if (position6 != limit) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.parseFailure();
        }
        return position6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void mergeFrom(T message, byte[] data, int position, int limit, com.google.crypto.tink.shaded.protobuf.ArrayDecoders.Registers registers) throws java.io.IOException {
        if (this.proto3) {
            parseProto3Message(message, data, position, limit, registers);
        } else {
            parseProto2Message(message, data, position, limit, 0, registers);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Schema
    public void makeImmutable(T message) {
        for (int i = this.checkInitializedCount; i < this.repeatedFieldOffsetStart; i++) {
            long offset = offset(typeAndOffsetAt(this.intArray[i]));
            java.lang.Object mapField = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
            if (mapField != null) {
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, this.mapFieldSchema.toImmutable(mapField));
            }
        }
        int length = this.intArray.length;
        for (int i2 = this.repeatedFieldOffsetStart; i2 < length; i2++) {
            this.listFieldSchema.makeImmutableListAt(message, this.intArray[i2]);
        }
        this.unknownFieldSchema.makeImmutable(message);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(message);
        }
    }

    private final <K, V> void mergeMap(java.lang.Object message, int pos, java.lang.Object mapDefaultEntry, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.Reader reader) throws java.io.IOException {
        long offset = offset(typeAndOffsetAt(pos));
        java.lang.Object mapField = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
        if (mapField == null) {
            mapField = this.mapFieldSchema.newMapField(mapDefaultEntry);
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, mapField);
        } else if (this.mapFieldSchema.isImmutable(mapField)) {
            mapField = this.mapFieldSchema.newMapField(mapDefaultEntry);
            this.mapFieldSchema.mergeFrom(mapField, mapField);
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, mapField);
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(mapField), this.mapFieldSchema.forMapMetadata(mapDefaultEntry), extensionRegistry);
    }

    private final <UT, UB> UB filterMapUnknownEnumValues(java.lang.Object obj, int i, UB ub, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i);
        java.lang.Object object = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i)));
        if (object == null || (enumFieldVerifier = getEnumFieldVerifier(i)) == null) {
            return ub;
        }
        return (UB) filterUnknownEnumMap(i, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB filterUnknownEnumMap(int i, int i2, java.util.Map<K, V> map, com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier enumVerifier, UB ub, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i));
        java.util.Iterator<java.util.Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((java.lang.Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.newBuilder();
                }
                com.google.crypto.tink.shaded.protobuf.ByteString.CodedBuilder codedBuilderNewCodedBuilder = com.google.crypto.tink.shaded.protobuf.ByteString.newCodedBuilder(com.google.crypto.tink.shaded.protobuf.MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    com.google.crypto.tink.shaded.protobuf.MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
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
    @Override // com.google.crypto.tink.shaded.protobuf.Schema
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
            sun.misc.Unsafe r2 = com.google.crypto.tink.shaded.protobuf.MessageSchema.UNSAFE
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
            com.google.crypto.tink.shaded.protobuf.Schema r0 = r6.getMessageFieldSchema(r10)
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
            com.google.crypto.tink.shaded.protobuf.Schema r0 = r6.getMessageFieldSchema(r10)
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
            com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> r2 = r6.extensionSchema
            com.google.crypto.tink.shaded.protobuf.FieldSet r2 = r2.getExtensions(r7)
            boolean r2 = r2.isInitialized()
            if (r2 != 0) goto Ld0
            return r9
        Ld0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.MessageSchema.isInitialized(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(java.lang.Object message, int typeAndOffset, com.google.crypto.tink.shaded.protobuf.Schema schema) {
        java.lang.Object nested = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
        return schema.isInitialized(nested);
    }

    private <N> boolean isListInitialized(java.lang.Object message, int typeAndOffset, int pos) {
        java.util.List<N> list = (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset(typeAndOffset));
        if (list.isEmpty()) {
            return true;
        }
        com.google.crypto.tink.shaded.protobuf.Schema schema = getMessageFieldSchema(pos);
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
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.crypto.tink.shaded.protobuf.Schema] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    private boolean isMapInitialized(T t, int i, int i2) {
        java.util.Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(t, offset(i)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i2)).valueType.getJavaType() != com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (java.lang.Object obj : mapForMapData.values()) {
            SchemaFor = SchemaFor;
            if (SchemaFor == 0) {
                SchemaFor = com.google.crypto.tink.shaded.protobuf.Protobuf.getInstance().schemaFor((java.lang.Class) obj.getClass());
            }
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private void writeString(int fieldNumber, java.lang.Object value, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        if (value instanceof java.lang.String) {
            writer.writeString(fieldNumber, (java.lang.String) value);
        } else {
            writer.writeBytes(fieldNumber, (com.google.crypto.tink.shaded.protobuf.ByteString) value);
        }
    }

    private void readString(java.lang.Object message, int typeAndOffset, com.google.crypto.tink.shaded.protobuf.Reader reader) throws java.io.IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readStringRequireUtf8());
        } else if (this.lite) {
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readString());
        } else {
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset(typeAndOffset), reader.readBytes());
        }
    }

    private void readStringList(java.lang.Object message, int typeAndOffset, com.google.crypto.tink.shaded.protobuf.Reader reader) throws java.io.IOException {
        if (isEnforceUtf8(typeAndOffset)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(message, offset(typeAndOffset)));
        }
    }

    private <E> void readMessageList(java.lang.Object message, int typeAndOffset, com.google.crypto.tink.shaded.protobuf.Reader reader, com.google.crypto.tink.shaded.protobuf.Schema<E> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        long offset = offset(typeAndOffset);
        reader.readMessageList(this.listFieldSchema.mutableListAt(message, offset), schema, extensionRegistry);
    }

    private <E> void readGroupList(java.lang.Object message, long offset, com.google.crypto.tink.shaded.protobuf.Reader reader, com.google.crypto.tink.shaded.protobuf.Schema<E> schema, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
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

    private static <T> double doubleAt(T message, long offset) {
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getDouble(message, offset);
    }

    private static <T> float floatAt(T message, long offset) {
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getFloat(message, offset);
    }

    private static <T> int intAt(T message, long offset) {
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset);
    }

    private static <T> long longAt(T message, long offset) {
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset);
    }

    private static <T> boolean booleanAt(T message, long offset) {
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getBoolean(message, offset);
    }

    private static <T> double oneofDoubleAt(T message, long offset) {
        return ((java.lang.Double) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).doubleValue();
    }

    private static <T> float oneofFloatAt(T message, long offset) {
        return ((java.lang.Float) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).floatValue();
    }

    private static <T> int oneofIntAt(T message, long offset) {
        return ((java.lang.Integer) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).intValue();
    }

    private static <T> long oneofLongAt(T message, long offset) {
        return ((java.lang.Long) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).longValue();
    }

    private static <T> boolean oneofBooleanAt(T message, long offset) {
        return ((java.lang.Boolean) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset)).booleanValue();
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
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getDouble(message, offset) != 0.0d;
                case 1:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getFloat(message, offset) != 0.0f;
                case 2:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 3:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 4:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 5:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 6:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 7:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getBoolean(message, offset);
                case 8:
                    java.lang.Object value = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
                    if (value instanceof java.lang.String) {
                        return !((java.lang.String) value).isEmpty();
                    }
                    if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                        return !com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY.equals(value);
                    }
                    throw new java.lang.IllegalArgumentException();
                case 9:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset) != null;
                case 10:
                    return !com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY.equals(com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset));
                case 11:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 12:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 13:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 14:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 15:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, offset) != 0;
                case 16:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getLong(message, offset) != 0;
                case 17:
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset) != null;
                default:
                    throw new java.lang.IllegalArgumentException();
            }
        }
        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
        return (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, (long) (1048575 & presenceMaskAndOffset)) & presenceMask) != 0;
    }

    private void setFieldPresent(T message, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        long presenceFieldOffset = 1048575 & presenceMaskAndOffset;
        if (presenceFieldOffset == 1048575) {
            return;
        }
        int presenceMask = 1 << (presenceMaskAndOffset >>> 20);
        com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, presenceFieldOffset, com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, presenceFieldOffset) | presenceMask);
    }

    private boolean isOneofPresent(T message, int fieldNumber, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, (long) (1048575 & presenceMaskAndOffset)) == fieldNumber;
    }

    private boolean isOneofCaseEqual(T message, T other, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(message, (long) (presenceMaskAndOffset & 1048575)) == com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getInt(other, (long) (1048575 & presenceMaskAndOffset));
    }

    private void setOneofPresent(T message, int fieldNumber, int pos) {
        int presenceMaskAndOffset = presenceMaskAndOffsetAt(pos);
        com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putInt(message, 1048575 & presenceMaskAndOffset, fieldNumber);
    }

    private int positionForFieldNumber(final int number) {
        if (number >= this.minFieldNumber && number <= this.maxFieldNumber) {
            return slowPositionForFieldNumber(number, 0);
        }
        return -1;
    }

    private int positionForFieldNumber(final int number, final int min) {
        if (number >= this.minFieldNumber && number <= this.maxFieldNumber) {
            return slowPositionForFieldNumber(number, min);
        }
        return -1;
    }

    private int slowPositionForFieldNumber(final int number, int min) {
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
