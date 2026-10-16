package com.google.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class FieldSet<T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final com.google.protobuf.FieldSet DEFAULT_INSTANCE = new com.google.protobuf.FieldSet(true);
    private final com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    public interface FieldDescriptorLite<T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> extends java.lang.Comparable<T> {
        com.google.protobuf.Internal.EnumLiteMap<?> getEnumType();

        com.google.protobuf.WireFormat.JavaType getLiteJavaType();

        com.google.protobuf.WireFormat.FieldType getLiteType();

        int getNumber();

        com.google.protobuf.MessageLite.Builder internalMergeFrom(com.google.protobuf.MessageLite.Builder builder, com.google.protobuf.MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    /* synthetic */ FieldSet(com.google.protobuf.SmallSortedMap x0, com.google.protobuf.FieldSet.AnonymousClass1 x1) {
        this(x0);
    }

    private FieldSet() {
        this.fields = com.google.protobuf.SmallSortedMap.newFieldMap(16);
    }

    private FieldSet(boolean dummy) {
        this(com.google.protobuf.SmallSortedMap.newFieldMap(0));
        makeImmutable();
    }

    private FieldSet(com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields) {
        this.fields = fields;
        makeImmutable();
    }

    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet<T> newFieldSet() {
        return new com.google.protobuf.FieldSet<>();
    }

    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet<T> emptySet() {
        return DEFAULT_INSTANCE;
    }

    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet.Builder<T> newBuilder() {
        return new com.google.protobuf.FieldSet.Builder<>((com.google.protobuf.FieldSet.AnonymousClass1) null);
    }

    boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public void makeImmutable() {
        if (this.isImmutable) {
            return;
        }
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            if (arrayEntryAt.getValue() instanceof com.google.protobuf.GeneratedMessageLite) {
                ((com.google.protobuf.GeneratedMessageLite) arrayEntryAt.getValue()).makeImmutable();
            }
        }
        this.fields.makeImmutable();
        this.isImmutable = true;
    }

    public boolean isImmutable() {
        return this.isImmutable;
    }

    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof com.google.protobuf.FieldSet)) {
            return false;
        }
        com.google.protobuf.FieldSet<?> other = (com.google.protobuf.FieldSet) o;
        return this.fields.equals(other.fields);
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public com.google.protobuf.FieldSet<T> m5clone() {
        com.google.protobuf.FieldSet<T> clone = newFieldSet();
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            clone.setField((com.google.protobuf.FieldSet.FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            clone.setField(entry.getKey(), entry.getValue());
        }
        clone.hasLazyField = this.hasLazyField;
        return clone;
    }

    public void clear() {
        this.fields.clear();
        this.hasLazyField = false;
    }

    public java.util.Map<T, java.lang.Object> getAllFields() {
        if (!this.hasLazyField) {
            return this.fields.isImmutable() ? this.fields : java.util.Collections.unmodifiableMap(this.fields);
        }
        com.google.protobuf.SmallSortedMap<T, java.lang.Object> result = cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            result.makeImmutable();
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.SmallSortedMap<T, java.lang.Object> cloneAllFieldsMap(com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields, boolean copyList) {
        com.google.protobuf.SmallSortedMap<T, java.lang.Object> result = com.google.protobuf.SmallSortedMap.newFieldMap(16);
        for (int i = 0; i < fields.getNumArrayEntries(); i++) {
            cloneFieldEntry(result, fields.getArrayEntryAt(i), copyList);
        }
        java.util.Iterator it = fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            cloneFieldEntry(result, entry, copyList);
        }
        return result;
    }

    private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> void cloneFieldEntry(java.util.Map<T, java.lang.Object> map, java.util.Map.Entry<T, java.lang.Object> entry, boolean copyList) {
        T key = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (value instanceof com.google.protobuf.LazyField) {
            map.put(key, ((com.google.protobuf.LazyField) value).getValue());
        } else if (copyList && (value instanceof java.util.List)) {
            map.put(key, new java.util.ArrayList((java.util.List) value));
        } else {
            map.put(key, value);
        }
    }

    public java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> iterator() {
        if (this.hasLazyField) {
            return new com.google.protobuf.LazyField.LazyIterator(this.fields.entrySet().iterator());
        }
        return this.fields.entrySet().iterator();
    }

    java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> descendingIterator() {
        if (this.hasLazyField) {
            return new com.google.protobuf.LazyField.LazyIterator(this.fields.descendingEntrySet().iterator());
        }
        return this.fields.descendingEntrySet().iterator();
    }

    public boolean hasField(T descriptor) {
        if (descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.fields.get(descriptor) != null;
    }

    public java.lang.Object getField(T descriptor) {
        java.lang.Object o = this.fields.get(descriptor);
        if (o instanceof com.google.protobuf.LazyField) {
            return ((com.google.protobuf.LazyField) o).getValue();
        }
        return o;
    }

    public void setField(T descriptor, java.lang.Object value) {
        if (descriptor.isRepeated()) {
            if (!(value instanceof java.util.List)) {
                throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            java.util.List newList = new java.util.ArrayList();
            newList.addAll((java.util.List) value);
            for (java.lang.Object element : newList) {
                verifyType(descriptor, element);
            }
            value = newList;
        } else {
            verifyType(descriptor, value);
        }
        if (value instanceof com.google.protobuf.LazyField) {
            this.hasLazyField = true;
        }
        this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
    }

    public void clearField(T descriptor) {
        this.fields.remove(descriptor);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    public int getRepeatedFieldCount(T descriptor) {
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object value = getField(descriptor);
        if (value == null) {
            return 0;
        }
        return ((java.util.List) value).size();
    }

    public java.lang.Object getRepeatedField(T descriptor, int index) {
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object value = getField(descriptor);
        if (value == null) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        return ((java.util.List) value).get(index);
    }

    public void setRepeatedField(T descriptor, int index, java.lang.Object value) {
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object list = getField(descriptor);
        if (list == null) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        verifyType(descriptor, value);
        ((java.util.List) list).set(index, value);
    }

    public void addRepeatedField(T descriptor, java.lang.Object value) {
        java.util.List<java.lang.Object> list;
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        verifyType(descriptor, value);
        java.lang.Object existingValue = getField(descriptor);
        if (existingValue == null) {
            list = new java.util.ArrayList<>();
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) list);
        } else {
            list = (java.util.List) existingValue;
        }
        list.add(value);
    }

    private void verifyType(T descriptor, java.lang.Object value) {
        if (!isValidType(descriptor.getLiteType(), value)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", java.lang.Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(com.google.protobuf.WireFormat.FieldType type, java.lang.Object value) {
        com.google.protobuf.Internal.checkNotNull(value);
        switch (com.google.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[type.getJavaType().ordinal()]) {
            case 7:
                if (!(value instanceof com.google.protobuf.ByteString) && !(value instanceof byte[])) {
                    break;
                }
                break;
            case 8:
                if (!(value instanceof java.lang.Integer) && !(value instanceof com.google.protobuf.Internal.EnumLite)) {
                    break;
                }
                break;
            case 9:
                if (!(value instanceof com.google.protobuf.MessageLite) && !(value instanceof com.google.protobuf.LazyField)) {
                    break;
                }
                break;
        }
        return false;
    }

    public boolean isInitialized() {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            if (!isInitialized(this.fields.getArrayEntryAt(i))) {
                return false;
            }
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            if (!isInitialized(entry)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> boolean isInitialized(java.util.Map.Entry<T, java.lang.Object> entry) {
        T descriptor = entry.getKey();
        if (descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE) {
            if (descriptor.isRepeated()) {
                for (java.lang.Object element : (java.util.List) entry.getValue()) {
                    if (!isMessageFieldValueInitialized(element)) {
                        return false;
                    }
                }
                return true;
            }
            return isMessageFieldValueInitialized(entry.getValue());
        }
        return true;
    }

    private static boolean isMessageFieldValueInitialized(java.lang.Object value) {
        if (value instanceof com.google.protobuf.MessageLiteOrBuilder) {
            return ((com.google.protobuf.MessageLiteOrBuilder) value).isInitialized();
        }
        if (value instanceof com.google.protobuf.LazyField) {
            return true;
        }
        throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    static int getWireFormatForFieldType(com.google.protobuf.WireFormat.FieldType type, boolean isPacked) {
        if (isPacked) {
            return 2;
        }
        return type.getWireType();
    }

    public void mergeFrom(com.google.protobuf.FieldSet<T> other) {
        for (int i = 0; i < other.fields.getNumArrayEntries(); i++) {
            mergeFromField(other.fields.getArrayEntryAt(i));
        }
        java.util.Iterator it = other.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            mergeFromField(entry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.Object cloneIfMutable(java.lang.Object value) {
        if (value instanceof byte[]) {
            byte[] bytes = (byte[]) value;
            byte[] copy = new byte[bytes.length];
            java.lang.System.arraycopy(bytes, 0, copy, 0, bytes.length);
            return copy;
        }
        return value;
    }

    private void mergeFromField(java.util.Map.Entry<T, java.lang.Object> entry) {
        T descriptor = entry.getKey();
        java.lang.Object otherValue = entry.getValue();
        if (otherValue instanceof com.google.protobuf.LazyField) {
            otherValue = ((com.google.protobuf.LazyField) otherValue).getValue();
        }
        if (descriptor.isRepeated()) {
            java.lang.Object value = getField(descriptor);
            if (value == null) {
                value = new java.util.ArrayList();
            }
            for (java.lang.Object element : (java.util.List) otherValue) {
                ((java.util.List) value).add(cloneIfMutable(element));
            }
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
            return;
        }
        if (descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE) {
            java.lang.Object value2 = getField(descriptor);
            if (value2 == null) {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) cloneIfMutable(otherValue));
                return;
            } else {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) descriptor.internalMergeFrom(((com.google.protobuf.MessageLite) value2).toBuilder(), (com.google.protobuf.MessageLite) otherValue).build());
                return;
            }
        }
        this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) cloneIfMutable(otherValue));
    }

    public static java.lang.Object readPrimitiveField(com.google.protobuf.CodedInputStream input, com.google.protobuf.WireFormat.FieldType type, boolean checkUtf8) throws java.io.IOException {
        if (checkUtf8) {
            return com.google.protobuf.WireFormat.readPrimitiveField(input, type, com.google.protobuf.WireFormat.Utf8Validation.STRICT);
        }
        return com.google.protobuf.WireFormat.readPrimitiveField(input, type, com.google.protobuf.WireFormat.Utf8Validation.LOOSE);
    }

    public void writeTo(com.google.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            writeField((com.google.protobuf.FieldSet.FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue(), output);
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            writeField(entry.getKey(), entry.getValue(), output);
        }
    }

    public void writeMessageSetTo(com.google.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            writeMessageSetTo(this.fields.getArrayEntryAt(i), output);
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            writeMessageSetTo(entry, output);
        }
    }

    private void writeMessageSetTo(java.util.Map.Entry<T, java.lang.Object> entry, com.google.protobuf.CodedOutputStream output) throws java.io.IOException {
        T descriptor = entry.getKey();
        if (descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE && !descriptor.isRepeated() && !descriptor.isPacked()) {
            java.lang.Object value = entry.getValue();
            if (value instanceof com.google.protobuf.LazyField) {
                value = ((com.google.protobuf.LazyField) value).getValue();
            }
            output.writeMessageSetExtension(entry.getKey().getNumber(), (com.google.protobuf.MessageLite) value);
            return;
        }
        writeField(descriptor, entry.getValue(), output);
    }

    static void writeElement(com.google.protobuf.CodedOutputStream output, com.google.protobuf.WireFormat.FieldType type, int number, java.lang.Object value) throws java.io.IOException {
        if (type == com.google.protobuf.WireFormat.FieldType.GROUP) {
            output.writeGroup(number, (com.google.protobuf.MessageLite) value);
        } else {
            output.writeTag(number, getWireFormatForFieldType(type, false));
            writeElementNoTag(output, type, value);
        }
    }

    /* renamed from: com.google.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
            int[] iArr2 = new int[com.google.protobuf.WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr2;
            try {
                iArr2[com.google.protobuf.WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e23) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e25) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.protobuf.WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e27) {
            }
        }
    }

    static void writeElementNoTag(com.google.protobuf.CodedOutputStream output, com.google.protobuf.WireFormat.FieldType type, java.lang.Object value) throws java.io.IOException {
        switch (com.google.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[type.ordinal()]) {
            case 1:
                output.writeDoubleNoTag(((java.lang.Double) value).doubleValue());
                break;
            case 2:
                output.writeFloatNoTag(((java.lang.Float) value).floatValue());
                break;
            case 3:
                output.writeInt64NoTag(((java.lang.Long) value).longValue());
                break;
            case 4:
                output.writeUInt64NoTag(((java.lang.Long) value).longValue());
                break;
            case 5:
                output.writeInt32NoTag(((java.lang.Integer) value).intValue());
                break;
            case 6:
                output.writeFixed64NoTag(((java.lang.Long) value).longValue());
                break;
            case 7:
                output.writeFixed32NoTag(((java.lang.Integer) value).intValue());
                break;
            case 8:
                output.writeBoolNoTag(((java.lang.Boolean) value).booleanValue());
                break;
            case 9:
                output.writeGroupNoTag((com.google.protobuf.MessageLite) value);
                break;
            case 10:
                output.writeMessageNoTag((com.google.protobuf.MessageLite) value);
                break;
            case 11:
                if (value instanceof com.google.protobuf.ByteString) {
                    output.writeBytesNoTag((com.google.protobuf.ByteString) value);
                    break;
                } else {
                    output.writeStringNoTag((java.lang.String) value);
                    break;
                }
            case 12:
                if (value instanceof com.google.protobuf.ByteString) {
                    output.writeBytesNoTag((com.google.protobuf.ByteString) value);
                    break;
                } else {
                    output.writeByteArrayNoTag((byte[]) value);
                    break;
                }
            case 13:
                output.writeUInt32NoTag(((java.lang.Integer) value).intValue());
                break;
            case 14:
                output.writeSFixed32NoTag(((java.lang.Integer) value).intValue());
                break;
            case 15:
                output.writeSFixed64NoTag(((java.lang.Long) value).longValue());
                break;
            case 16:
                output.writeSInt32NoTag(((java.lang.Integer) value).intValue());
                break;
            case 17:
                output.writeSInt64NoTag(((java.lang.Long) value).longValue());
                break;
            case 18:
                if (value instanceof com.google.protobuf.Internal.EnumLite) {
                    output.writeEnumNoTag(((com.google.protobuf.Internal.EnumLite) value).getNumber());
                    break;
                } else {
                    output.writeEnumNoTag(((java.lang.Integer) value).intValue());
                    break;
                }
        }
    }

    public static void writeField(com.google.protobuf.FieldSet.FieldDescriptorLite<?> descriptor, java.lang.Object value, com.google.protobuf.CodedOutputStream output) throws java.io.IOException {
        com.google.protobuf.WireFormat.FieldType type = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (descriptor.isRepeated()) {
            java.util.List<?> valueList = (java.util.List) value;
            if (descriptor.isPacked()) {
                output.writeTag(number, 2);
                int dataSize = 0;
                for (java.lang.Object element : valueList) {
                    dataSize += computeElementSizeNoTag(type, element);
                }
                output.writeUInt32NoTag(dataSize);
                for (java.lang.Object element2 : valueList) {
                    writeElementNoTag(output, type, element2);
                }
                return;
            }
            for (java.lang.Object element3 : valueList) {
                writeElement(output, type, number, element3);
            }
            return;
        }
        if (value instanceof com.google.protobuf.LazyField) {
            writeElement(output, type, number, ((com.google.protobuf.LazyField) value).getValue());
        } else {
            writeElement(output, type, number, value);
        }
    }

    public int getSerializedSize() {
        int size = 0;
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            size += computeFieldSize((com.google.protobuf.FieldSet.FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            size += computeFieldSize(entry.getKey(), entry.getValue());
        }
        return size;
    }

    public int getMessageSetSerializedSize() {
        int size = 0;
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            size += getMessageSetSerializedSize(this.fields.getArrayEntryAt(i));
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            size += getMessageSetSerializedSize(entry);
        }
        return size;
    }

    private int getMessageSetSerializedSize(java.util.Map.Entry<T, java.lang.Object> entry) {
        T descriptor = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE && !descriptor.isRepeated() && !descriptor.isPacked()) {
            if (value instanceof com.google.protobuf.LazyField) {
                return com.google.protobuf.CodedOutputStream.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (com.google.protobuf.LazyField) value);
            }
            return com.google.protobuf.CodedOutputStream.computeMessageSetExtensionSize(entry.getKey().getNumber(), (com.google.protobuf.MessageLite) value);
        }
        return computeFieldSize(descriptor, value);
    }

    static int computeElementSize(com.google.protobuf.WireFormat.FieldType type, int number, java.lang.Object value) {
        int tagSize = com.google.protobuf.CodedOutputStream.computeTagSize(number);
        if (type == com.google.protobuf.WireFormat.FieldType.GROUP) {
            tagSize *= 2;
        }
        return computeElementSizeNoTag(type, value) + tagSize;
    }

    static int computeElementSizeNoTag(com.google.protobuf.WireFormat.FieldType type, java.lang.Object value) {
        switch (com.google.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[type.ordinal()]) {
            case 1:
                return com.google.protobuf.CodedOutputStream.computeDoubleSizeNoTag(((java.lang.Double) value).doubleValue());
            case 2:
                return com.google.protobuf.CodedOutputStream.computeFloatSizeNoTag(((java.lang.Float) value).floatValue());
            case 3:
                return com.google.protobuf.CodedOutputStream.computeInt64SizeNoTag(((java.lang.Long) value).longValue());
            case 4:
                return com.google.protobuf.CodedOutputStream.computeUInt64SizeNoTag(((java.lang.Long) value).longValue());
            case 5:
                return com.google.protobuf.CodedOutputStream.computeInt32SizeNoTag(((java.lang.Integer) value).intValue());
            case 6:
                return com.google.protobuf.CodedOutputStream.computeFixed64SizeNoTag(((java.lang.Long) value).longValue());
            case 7:
                return com.google.protobuf.CodedOutputStream.computeFixed32SizeNoTag(((java.lang.Integer) value).intValue());
            case 8:
                return com.google.protobuf.CodedOutputStream.computeBoolSizeNoTag(((java.lang.Boolean) value).booleanValue());
            case 9:
                return com.google.protobuf.CodedOutputStream.computeGroupSizeNoTag((com.google.protobuf.MessageLite) value);
            case 10:
                if (value instanceof com.google.protobuf.LazyField) {
                    return com.google.protobuf.CodedOutputStream.computeLazyFieldSizeNoTag((com.google.protobuf.LazyField) value);
                }
                return com.google.protobuf.CodedOutputStream.computeMessageSizeNoTag((com.google.protobuf.MessageLite) value);
            case 11:
                if (value instanceof com.google.protobuf.ByteString) {
                    return com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.protobuf.ByteString) value);
                }
                return com.google.protobuf.CodedOutputStream.computeStringSizeNoTag((java.lang.String) value);
            case 12:
                if (value instanceof com.google.protobuf.ByteString) {
                    return com.google.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.protobuf.ByteString) value);
                }
                return com.google.protobuf.CodedOutputStream.computeByteArraySizeNoTag((byte[]) value);
            case 13:
                return com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(((java.lang.Integer) value).intValue());
            case 14:
                return com.google.protobuf.CodedOutputStream.computeSFixed32SizeNoTag(((java.lang.Integer) value).intValue());
            case 15:
                return com.google.protobuf.CodedOutputStream.computeSFixed64SizeNoTag(((java.lang.Long) value).longValue());
            case 16:
                return com.google.protobuf.CodedOutputStream.computeSInt32SizeNoTag(((java.lang.Integer) value).intValue());
            case 17:
                return com.google.protobuf.CodedOutputStream.computeSInt64SizeNoTag(((java.lang.Long) value).longValue());
            case 18:
                if (value instanceof com.google.protobuf.Internal.EnumLite) {
                    return com.google.protobuf.CodedOutputStream.computeEnumSizeNoTag(((com.google.protobuf.Internal.EnumLite) value).getNumber());
                }
                return com.google.protobuf.CodedOutputStream.computeEnumSizeNoTag(((java.lang.Integer) value).intValue());
            default:
                throw new java.lang.RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int computeFieldSize(com.google.protobuf.FieldSet.FieldDescriptorLite<?> descriptor, java.lang.Object value) {
        com.google.protobuf.WireFormat.FieldType type = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (descriptor.isRepeated()) {
            if (descriptor.isPacked()) {
                int dataSize = 0;
                for (java.lang.Object element : (java.util.List) value) {
                    dataSize += computeElementSizeNoTag(type, element);
                }
                return com.google.protobuf.CodedOutputStream.computeTagSize(number) + dataSize + com.google.protobuf.CodedOutputStream.computeUInt32SizeNoTag(dataSize);
            }
            int size = 0;
            for (java.lang.Object element2 : (java.util.List) value) {
                size += computeElementSize(type, number, element2);
            }
            return size;
        }
        int size2 = computeElementSize(type, number, value);
        return size2;
    }

    static final class Builder<T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> {
        private com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        /* synthetic */ Builder(com.google.protobuf.FieldSet.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            this(com.google.protobuf.SmallSortedMap.newFieldMap(16));
        }

        private Builder(com.google.protobuf.SmallSortedMap<T, java.lang.Object> fields) {
            this.fields = fields;
            this.isMutable = true;
        }

        public com.google.protobuf.FieldSet<T> build() {
            return buildImpl(false);
        }

        public com.google.protobuf.FieldSet<T> buildPartial() {
            return buildImpl(true);
        }

        private com.google.protobuf.FieldSet<T> buildImpl(boolean partial) {
            if (this.fields.isEmpty()) {
                return com.google.protobuf.FieldSet.emptySet();
            }
            this.isMutable = false;
            com.google.protobuf.SmallSortedMap<T, java.lang.Object> fieldsForBuild = this.fields;
            if (this.hasNestedBuilders) {
                fieldsForBuild = com.google.protobuf.FieldSet.cloneAllFieldsMap(this.fields, false);
                replaceBuilders(fieldsForBuild, partial);
            }
            com.google.protobuf.FieldSet<T> fieldSet = new com.google.protobuf.FieldSet<>(fieldsForBuild, null);
            ((com.google.protobuf.FieldSet) fieldSet).hasLazyField = this.hasLazyField;
            return fieldSet;
        }

        private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> void replaceBuilders(com.google.protobuf.SmallSortedMap<T, java.lang.Object> fieldMap, boolean partial) {
            for (int i = 0; i < fieldMap.getNumArrayEntries(); i++) {
                replaceBuilders(fieldMap.getArrayEntryAt(i), partial);
            }
            java.util.Iterator it = fieldMap.getOverflowEntries().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
                replaceBuilders(entry, partial);
            }
        }

        private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> void replaceBuilders(java.util.Map.Entry<T, java.lang.Object> entry, boolean partial) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue(), partial));
        }

        private static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> java.lang.Object replaceBuilders(T descriptor, java.lang.Object value, boolean partial) {
            if (value != null && descriptor.getLiteJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE) {
                if (descriptor.isRepeated()) {
                    if (!(value instanceof java.util.List)) {
                        throw new java.lang.IllegalStateException("Repeated field should contains a List but actually contains type: " + value.getClass());
                    }
                    java.util.List<java.lang.Object> list = (java.util.List) value;
                    for (int i = 0; i < list.size(); i++) {
                        java.lang.Object oldElement = list.get(i);
                        java.lang.Object newElement = replaceBuilder(oldElement, partial);
                        if (newElement != oldElement) {
                            if (list == value) {
                                list = new java.util.ArrayList<>(list);
                            }
                            list.set(i, newElement);
                        }
                    }
                    return list;
                }
                return replaceBuilder(value, partial);
            }
            return value;
        }

        private static java.lang.Object replaceBuilder(java.lang.Object value, boolean partial) {
            if (!(value instanceof com.google.protobuf.MessageLite.Builder)) {
                return value;
            }
            com.google.protobuf.MessageLite.Builder builder = (com.google.protobuf.MessageLite.Builder) value;
            if (partial) {
                return builder.buildPartial();
            }
            return builder.build();
        }

        public static <T extends com.google.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.protobuf.FieldSet.Builder<T> fromFieldSet(com.google.protobuf.FieldSet<T> fieldSet) {
            com.google.protobuf.FieldSet.Builder<T> builder = new com.google.protobuf.FieldSet.Builder<>(com.google.protobuf.FieldSet.cloneAllFieldsMap(((com.google.protobuf.FieldSet) fieldSet).fields, true));
            ((com.google.protobuf.FieldSet.Builder) builder).hasLazyField = ((com.google.protobuf.FieldSet) fieldSet).hasLazyField;
            return builder;
        }

        public java.util.Map<T, java.lang.Object> getAllFields() {
            if (!this.hasLazyField) {
                return this.fields.isImmutable() ? this.fields : java.util.Collections.unmodifiableMap(this.fields);
            }
            com.google.protobuf.SmallSortedMap<T, java.lang.Object> result = com.google.protobuf.FieldSet.cloneAllFieldsMap(this.fields, false);
            if (this.fields.isImmutable()) {
                result.makeImmutable();
            } else {
                replaceBuilders((com.google.protobuf.SmallSortedMap) result, true);
            }
            return result;
        }

        public boolean hasField(T descriptor) {
            if (descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.fields.get(descriptor) != null;
        }

        public java.lang.Object getField(T descriptor) {
            java.lang.Object value = getFieldAllowBuilders(descriptor);
            return replaceBuilders(descriptor, value, true);
        }

        java.lang.Object getFieldAllowBuilders(T descriptor) {
            java.lang.Object o = this.fields.get(descriptor);
            if (o instanceof com.google.protobuf.LazyField) {
                return ((com.google.protobuf.LazyField) o).getValue();
            }
            return o;
        }

        private void ensureIsMutable() {
            if (!this.isMutable) {
                this.fields = com.google.protobuf.FieldSet.cloneAllFieldsMap(this.fields, true);
                this.isMutable = true;
            }
        }

        public void setField(T descriptor, java.lang.Object value) {
            ensureIsMutable();
            if (descriptor.isRepeated()) {
                if (!(value instanceof java.util.List)) {
                    throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                java.util.List newList = new java.util.ArrayList((java.util.List) value);
                for (java.lang.Object element : newList) {
                    verifyType(descriptor, element);
                    this.hasNestedBuilders = this.hasNestedBuilders || (element instanceof com.google.protobuf.MessageLite.Builder);
                }
                value = newList;
            } else {
                verifyType(descriptor, value);
            }
            if (value instanceof com.google.protobuf.LazyField) {
                this.hasLazyField = true;
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (value instanceof com.google.protobuf.MessageLite.Builder);
            this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
        }

        public void clearField(T descriptor) {
            ensureIsMutable();
            this.fields.remove(descriptor);
            if (this.fields.isEmpty()) {
                this.hasLazyField = false;
            }
        }

        public int getRepeatedFieldCount(T descriptor) {
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            java.lang.Object value = getFieldAllowBuilders(descriptor);
            if (value == null) {
                return 0;
            }
            return ((java.util.List) value).size();
        }

        public java.lang.Object getRepeatedField(T descriptor, int index) {
            if (this.hasNestedBuilders) {
                ensureIsMutable();
            }
            java.lang.Object value = getRepeatedFieldAllowBuilders(descriptor, index);
            return replaceBuilder(value, true);
        }

        java.lang.Object getRepeatedFieldAllowBuilders(T descriptor, int index) {
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            java.lang.Object value = getFieldAllowBuilders(descriptor);
            if (value == null) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            return ((java.util.List) value).get(index);
        }

        public void setRepeatedField(T descriptor, int index, java.lang.Object value) {
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (value instanceof com.google.protobuf.MessageLite.Builder);
            java.lang.Object list = getFieldAllowBuilders(descriptor);
            if (list == null) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            verifyType(descriptor, value);
            ((java.util.List) list).set(index, value);
        }

        public void addRepeatedField(T descriptor, java.lang.Object value) {
            java.util.List<java.lang.Object> list;
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (value instanceof com.google.protobuf.MessageLite.Builder);
            verifyType(descriptor, value);
            java.lang.Object existingValue = getFieldAllowBuilders(descriptor);
            if (existingValue == null) {
                list = new java.util.ArrayList<>();
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) list);
            } else {
                list = (java.util.List) existingValue;
            }
            list.add(value);
        }

        private void verifyType(T descriptor, java.lang.Object value) {
            if (!com.google.protobuf.FieldSet.isValidType(descriptor.getLiteType(), value)) {
                if (descriptor.getLiteType().getJavaType() == com.google.protobuf.WireFormat.JavaType.MESSAGE && (value instanceof com.google.protobuf.MessageLite.Builder)) {
                } else {
                    throw new java.lang.IllegalArgumentException(java.lang.String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", java.lang.Integer.valueOf(descriptor.getNumber()), descriptor.getLiteType().getJavaType(), value.getClass().getName()));
                }
            }
        }

        public boolean isInitialized() {
            for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
                if (!com.google.protobuf.FieldSet.isInitialized(this.fields.getArrayEntryAt(i))) {
                    return false;
                }
            }
            java.util.Iterator it = this.fields.getOverflowEntries().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
                if (!com.google.protobuf.FieldSet.isInitialized(entry)) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(com.google.protobuf.FieldSet<T> other) {
            ensureIsMutable();
            for (int i = 0; i < ((com.google.protobuf.FieldSet) other).fields.getNumArrayEntries(); i++) {
                mergeFromField(((com.google.protobuf.FieldSet) other).fields.getArrayEntryAt(i));
            }
            for (java.util.Map.Entry<T, java.lang.Object> entry : ((com.google.protobuf.FieldSet) other).fields.getOverflowEntries()) {
                mergeFromField(entry);
            }
        }

        private void mergeFromField(java.util.Map.Entry<T, java.lang.Object> entry) {
            T descriptor = entry.getKey();
            java.lang.Object otherValue = entry.getValue();
            if (otherValue instanceof com.google.protobuf.LazyField) {
                otherValue = ((com.google.protobuf.LazyField) otherValue).getValue();
            }
            if (descriptor.isRepeated()) {
                java.util.List<java.lang.Object> value = (java.util.List) getFieldAllowBuilders(descriptor);
                if (value == null) {
                    value = new java.util.ArrayList<>();
                    this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
                }
                for (java.lang.Object element : (java.util.List) otherValue) {
                    value.add(com.google.protobuf.FieldSet.cloneIfMutable(element));
                }
                return;
            }
            if (descriptor.getLiteJavaType() != com.google.protobuf.WireFormat.JavaType.MESSAGE) {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) com.google.protobuf.FieldSet.cloneIfMutable(otherValue));
                return;
            }
            java.lang.Object value2 = getFieldAllowBuilders(descriptor);
            if (value2 == null) {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) com.google.protobuf.FieldSet.cloneIfMutable(otherValue));
            } else if (value2 instanceof com.google.protobuf.MessageLite.Builder) {
                descriptor.internalMergeFrom((com.google.protobuf.MessageLite.Builder) value2, (com.google.protobuf.MessageLite) otherValue);
            } else {
                this.fields.put((com.google.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) descriptor.internalMergeFrom(((com.google.protobuf.MessageLite) value2).toBuilder(), (com.google.protobuf.MessageLite) otherValue).build());
            }
        }
    }
}
