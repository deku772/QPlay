package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class FieldSet<T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> {
    private static final int DEFAULT_FIELD_MAP_ARRAY_SIZE = 16;
    private static final com.google.crypto.tink.shaded.protobuf.FieldSet DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.FieldSet(true);
    private final com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fields;
    private boolean hasLazyField;
    private boolean isImmutable;

    public interface FieldDescriptorLite<T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> extends java.lang.Comparable<T> {
        com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<?> getEnumType();

        com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType getLiteJavaType();

        com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType getLiteType();

        int getNumber();

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder internalMergeFrom(com.google.crypto.tink.shaded.protobuf.MessageLite.Builder to, com.google.crypto.tink.shaded.protobuf.MessageLite from);

        boolean isPacked();

        boolean isRepeated();
    }

    /* synthetic */ FieldSet(com.google.crypto.tink.shaded.protobuf.SmallSortedMap x0, com.google.crypto.tink.shaded.protobuf.FieldSet.AnonymousClass1 x1) {
        this(x0);
    }

    private FieldSet() {
        this.fields = com.google.crypto.tink.shaded.protobuf.SmallSortedMap.newFieldMap(16);
    }

    private FieldSet(final boolean dummy) {
        this(com.google.crypto.tink.shaded.protobuf.SmallSortedMap.newFieldMap(0));
        makeImmutable();
    }

    private FieldSet(com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fields) {
        this.fields = fields;
        makeImmutable();
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.crypto.tink.shaded.protobuf.FieldSet<T> newFieldSet() {
        return new com.google.crypto.tink.shaded.protobuf.FieldSet<>();
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.crypto.tink.shaded.protobuf.FieldSet<T> emptySet() {
        return DEFAULT_INSTANCE;
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<T> newBuilder() {
        return new com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<>((com.google.crypto.tink.shaded.protobuf.FieldSet.AnonymousClass1) null);
    }

    boolean isEmpty() {
        return this.fields.isEmpty();
    }

    public void makeImmutable() {
        if (this.isImmutable) {
            return;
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
        if (!(o instanceof com.google.crypto.tink.shaded.protobuf.FieldSet)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.FieldSet<?> other = (com.google.crypto.tink.shaded.protobuf.FieldSet) o;
        return this.fields.equals(other.fields);
    }

    public int hashCode() {
        return this.fields.hashCode();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public com.google.crypto.tink.shaded.protobuf.FieldSet<T> m1clone() {
        com.google.crypto.tink.shaded.protobuf.FieldSet<T> clone = newFieldSet();
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            clone.setField((com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue());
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
        com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> result = cloneAllFieldsMap(this.fields, false);
        if (this.fields.isImmutable()) {
            result.makeImmutable();
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> cloneAllFieldsMap(com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fields, boolean copyList) {
        com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> result = com.google.crypto.tink.shaded.protobuf.SmallSortedMap.newFieldMap(16);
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

    private static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> void cloneFieldEntry(java.util.Map<T, java.lang.Object> map, java.util.Map.Entry<T, java.lang.Object> entry, boolean copyList) {
        T key = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
            map.put(key, ((com.google.crypto.tink.shaded.protobuf.LazyField) value).getValue());
        } else if (copyList && (value instanceof java.util.List)) {
            map.put(key, new java.util.ArrayList((java.util.List) value));
        } else {
            map.put(key, value);
        }
    }

    public java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> iterator() {
        if (this.hasLazyField) {
            return new com.google.crypto.tink.shaded.protobuf.LazyField.LazyIterator(this.fields.entrySet().iterator());
        }
        return this.fields.entrySet().iterator();
    }

    java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> descendingIterator() {
        if (this.hasLazyField) {
            return new com.google.crypto.tink.shaded.protobuf.LazyField.LazyIterator(this.fields.descendingEntrySet().iterator());
        }
        return this.fields.descendingEntrySet().iterator();
    }

    public boolean hasField(final T descriptor) {
        if (descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.fields.get(descriptor) != null;
    }

    public java.lang.Object getField(final T descriptor) {
        java.lang.Object o = this.fields.get(descriptor);
        if (o instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
            return ((com.google.crypto.tink.shaded.protobuf.LazyField) o).getValue();
        }
        return o;
    }

    public void setField(final T descriptor, java.lang.Object value) {
        if (descriptor.isRepeated()) {
            if (!(value instanceof java.util.List)) {
                throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            java.util.List newList = new java.util.ArrayList();
            newList.addAll((java.util.List) value);
            for (java.lang.Object element : newList) {
                verifyType(descriptor.getLiteType(), element);
            }
            value = newList;
        } else {
            verifyType(descriptor.getLiteType(), value);
        }
        if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
            this.hasLazyField = true;
        }
        this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
    }

    public void clearField(final T descriptor) {
        this.fields.remove(descriptor);
        if (this.fields.isEmpty()) {
            this.hasLazyField = false;
        }
    }

    public int getRepeatedFieldCount(final T descriptor) {
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object value = getField(descriptor);
        if (value == null) {
            return 0;
        }
        return ((java.util.List) value).size();
    }

    public java.lang.Object getRepeatedField(final T descriptor, final int index) {
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object value = getField(descriptor);
        if (value == null) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        return ((java.util.List) value).get(index);
    }

    public void setRepeatedField(final T descriptor, final int index, final java.lang.Object value) {
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        java.lang.Object list = getField(descriptor);
        if (list == null) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        verifyType(descriptor.getLiteType(), value);
        ((java.util.List) list).set(index, value);
    }

    public void addRepeatedField(final T descriptor, final java.lang.Object value) {
        java.util.List<java.lang.Object> list;
        if (!descriptor.isRepeated()) {
            throw new java.lang.IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        verifyType(descriptor.getLiteType(), value);
        java.lang.Object existingValue = getField(descriptor);
        if (existingValue == null) {
            list = new java.util.ArrayList<>();
            this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) list);
        } else {
            list = (java.util.List) existingValue;
        }
        list.add(value);
    }

    private void verifyType(final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final java.lang.Object value) {
        if (!isValidType(type, value)) {
            throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isValidType(final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final java.lang.Object value) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(value);
        switch (com.google.crypto.tink.shaded.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType[type.getJavaType().ordinal()]) {
            case 7:
                if (!(value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) && !(value instanceof byte[])) {
                    break;
                }
                break;
            case 8:
                if (!(value instanceof java.lang.Integer) && !(value instanceof com.google.crypto.tink.shaded.protobuf.Internal.EnumLite)) {
                    break;
                }
                break;
            case 9:
                if (!(value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite) && !(value instanceof com.google.crypto.tink.shaded.protobuf.LazyField)) {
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
    public static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> boolean isInitialized(final java.util.Map.Entry<T, java.lang.Object> entry) {
        T descriptor = entry.getKey();
        if (descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE) {
            if (descriptor.isRepeated()) {
                for (com.google.crypto.tink.shaded.protobuf.MessageLite element : (java.util.List) entry.getValue()) {
                    if (!element.isInitialized()) {
                        return false;
                    }
                }
            } else {
                java.lang.Object value = entry.getValue();
                if (value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite) {
                    if (!((com.google.crypto.tink.shaded.protobuf.MessageLite) value).isInitialized()) {
                        return false;
                    }
                } else {
                    if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                        return true;
                    }
                    throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    static int getWireFormatForFieldType(final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, boolean isPacked) {
        if (isPacked) {
            return 2;
        }
        return type.getWireType();
    }

    public void mergeFrom(final com.google.crypto.tink.shaded.protobuf.FieldSet<T> other) {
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

    private void mergeFromField(final java.util.Map.Entry<T, java.lang.Object> entry) {
        T descriptor = entry.getKey();
        java.lang.Object otherValue = entry.getValue();
        if (otherValue instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
            otherValue = ((com.google.crypto.tink.shaded.protobuf.LazyField) otherValue).getValue();
        }
        if (descriptor.isRepeated()) {
            java.lang.Object value = getField(descriptor);
            if (value == null) {
                value = new java.util.ArrayList();
            }
            for (java.lang.Object element : (java.util.List) otherValue) {
                ((java.util.List) value).add(cloneIfMutable(element));
            }
            this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
            return;
        }
        if (descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE) {
            java.lang.Object value2 = getField(descriptor);
            if (value2 == null) {
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) cloneIfMutable(otherValue));
                return;
            } else {
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) descriptor.internalMergeFrom(((com.google.crypto.tink.shaded.protobuf.MessageLite) value2).toBuilder(), (com.google.crypto.tink.shaded.protobuf.MessageLite) otherValue).build());
                return;
            }
        }
        this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) cloneIfMutable(otherValue));
    }

    public static java.lang.Object readPrimitiveField(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, boolean checkUtf8) throws java.io.IOException {
        if (checkUtf8) {
            return com.google.crypto.tink.shaded.protobuf.WireFormat.readPrimitiveField(input, type, com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.STRICT);
        }
        return com.google.crypto.tink.shaded.protobuf.WireFormat.readPrimitiveField(input, type, com.google.crypto.tink.shaded.protobuf.WireFormat.Utf8Validation.LOOSE);
    }

    public void writeTo(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            writeField((com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue(), output);
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            writeField(entry.getKey(), entry.getValue(), output);
        }
    }

    public void writeMessageSetTo(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            writeMessageSetTo(this.fields.getArrayEntryAt(i), output);
        }
        java.util.Iterator it = this.fields.getOverflowEntries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
            writeMessageSetTo(entry, output);
        }
    }

    private void writeMessageSetTo(final java.util.Map.Entry<T, java.lang.Object> entry, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        T descriptor = entry.getKey();
        if (descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE && !descriptor.isRepeated() && !descriptor.isPacked()) {
            java.lang.Object value = entry.getValue();
            if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                value = ((com.google.crypto.tink.shaded.protobuf.LazyField) value).getValue();
            }
            output.writeMessageSetExtension(entry.getKey().getNumber(), (com.google.crypto.tink.shaded.protobuf.MessageLite) value);
            return;
        }
        writeField(descriptor, entry.getValue(), output);
    }

    static void writeElement(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final int number, final java.lang.Object value) throws java.io.IOException {
        if (type == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP) {
            output.writeGroup(number, (com.google.crypto.tink.shaded.protobuf.MessageLite) value);
        } else {
            output.writeTag(number, getWireFormatForFieldType(type, false));
            writeElementNoTag(output, type, value);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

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
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr2;
            try {
                iArr2[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e23) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e25) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e27) {
            }
        }
    }

    static void writeElementNoTag(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final java.lang.Object value) throws java.io.IOException {
        switch (com.google.crypto.tink.shaded.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[type.ordinal()]) {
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
                output.writeGroupNoTag((com.google.crypto.tink.shaded.protobuf.MessageLite) value);
                break;
            case 10:
                output.writeMessageNoTag((com.google.crypto.tink.shaded.protobuf.MessageLite) value);
                break;
            case 11:
                if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                    output.writeBytesNoTag((com.google.crypto.tink.shaded.protobuf.ByteString) value);
                    break;
                } else {
                    output.writeStringNoTag((java.lang.String) value);
                    break;
                }
            case 12:
                if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                    output.writeBytesNoTag((com.google.crypto.tink.shaded.protobuf.ByteString) value);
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
                if (value instanceof com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) {
                    output.writeEnumNoTag(((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) value).getNumber());
                    break;
                } else {
                    output.writeEnumNoTag(((java.lang.Integer) value).intValue());
                    break;
                }
        }
    }

    public static void writeField(final com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<?> descriptor, final java.lang.Object value, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (descriptor.isRepeated()) {
            java.util.List<?> valueList = (java.util.List) value;
            if (descriptor.isPacked()) {
                output.writeTag(number, 2);
                int dataSize = 0;
                for (java.lang.Object element : valueList) {
                    dataSize += computeElementSizeNoTag(type, element);
                }
                output.writeRawVarint32(dataSize);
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
        if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
            writeElement(output, type, number, ((com.google.crypto.tink.shaded.protobuf.LazyField) value).getValue());
        } else {
            writeElement(output, type, number, value);
        }
    }

    public int getSerializedSize() {
        int size = 0;
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            java.util.Map.Entry<K, java.lang.Object> arrayEntryAt = this.fields.getArrayEntryAt(i);
            size += computeFieldSize((com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue());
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

    private int getMessageSetSerializedSize(final java.util.Map.Entry<T, java.lang.Object> entry) {
        T descriptor = entry.getKey();
        java.lang.Object value = entry.getValue();
        if (descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE && !descriptor.isRepeated() && !descriptor.isPacked()) {
            if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeLazyFieldMessageSetExtensionSize(entry.getKey().getNumber(), (com.google.crypto.tink.shaded.protobuf.LazyField) value);
            }
            return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSetExtensionSize(entry.getKey().getNumber(), (com.google.crypto.tink.shaded.protobuf.MessageLite) value);
        }
        return computeFieldSize(descriptor, value);
    }

    static int computeElementSize(final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final int number, final java.lang.Object value) {
        int tagSize = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number);
        if (type == com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP) {
            tagSize *= 2;
        }
        return computeElementSizeNoTag(type, value) + tagSize;
    }

    static int computeElementSizeNoTag(final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final java.lang.Object value) {
        switch (com.google.crypto.tink.shaded.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[type.ordinal()]) {
            case 1:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSizeNoTag(((java.lang.Double) value).doubleValue());
            case 2:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFloatSizeNoTag(((java.lang.Float) value).floatValue());
            case 3:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt64SizeNoTag(((java.lang.Long) value).longValue());
            case 4:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64SizeNoTag(((java.lang.Long) value).longValue());
            case 5:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32SizeNoTag(((java.lang.Integer) value).intValue());
            case 6:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed64SizeNoTag(((java.lang.Long) value).longValue());
            case 7:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeFixed32SizeNoTag(((java.lang.Integer) value).intValue());
            case 8:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSizeNoTag(((java.lang.Boolean) value).booleanValue());
            case 9:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeGroupSizeNoTag((com.google.crypto.tink.shaded.protobuf.MessageLite) value);
            case 10:
                if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                    return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeLazyFieldSizeNoTag((com.google.crypto.tink.shaded.protobuf.LazyField) value);
                }
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSizeNoTag((com.google.crypto.tink.shaded.protobuf.MessageLite) value);
            case 11:
                if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                    return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.crypto.tink.shaded.protobuf.ByteString) value);
                }
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeStringSizeNoTag((java.lang.String) value);
            case 12:
                if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                    return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSizeNoTag((com.google.crypto.tink.shaded.protobuf.ByteString) value);
                }
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeByteArraySizeNoTag((byte[]) value);
            case 13:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt32SizeNoTag(((java.lang.Integer) value).intValue());
            case 14:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed32SizeNoTag(((java.lang.Integer) value).intValue());
            case 15:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSFixed64SizeNoTag(((java.lang.Long) value).longValue());
            case 16:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt32SizeNoTag(((java.lang.Integer) value).intValue());
            case 17:
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeSInt64SizeNoTag(((java.lang.Long) value).longValue());
            case 18:
                if (value instanceof com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) {
                    return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSizeNoTag(((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) value).getNumber());
                }
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSizeNoTag(((java.lang.Integer) value).intValue());
            default:
                throw new java.lang.RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int computeFieldSize(final com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<?> descriptor, final java.lang.Object value) {
        com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type = descriptor.getLiteType();
        int number = descriptor.getNumber();
        if (descriptor.isRepeated()) {
            if (descriptor.isPacked()) {
                int dataSize = 0;
                for (java.lang.Object element : (java.util.List) value) {
                    dataSize += computeElementSizeNoTag(type, element);
                }
                return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + dataSize + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeRawVarint32Size(dataSize);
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

    static final class Builder<T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> {
        private com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fields;
        private boolean hasLazyField;
        private boolean hasNestedBuilders;
        private boolean isMutable;

        /* synthetic */ Builder(com.google.crypto.tink.shaded.protobuf.FieldSet.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            this(com.google.crypto.tink.shaded.protobuf.SmallSortedMap.newFieldMap(16));
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fields) {
            this.fields = fields;
            this.isMutable = true;
        }

        public com.google.crypto.tink.shaded.protobuf.FieldSet<T> build() {
            if (this.fields.isEmpty()) {
                return com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet();
            }
            this.isMutable = false;
            com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fieldsForBuild = this.fields;
            if (this.hasNestedBuilders) {
                fieldsForBuild = com.google.crypto.tink.shaded.protobuf.FieldSet.cloneAllFieldsMap(this.fields, false);
                replaceBuilders(fieldsForBuild);
            }
            com.google.crypto.tink.shaded.protobuf.FieldSet<T> fieldSet = new com.google.crypto.tink.shaded.protobuf.FieldSet<>(fieldsForBuild, null);
            ((com.google.crypto.tink.shaded.protobuf.FieldSet) fieldSet).hasLazyField = this.hasLazyField;
            return fieldSet;
        }

        private static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> void replaceBuilders(com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> fieldMap) {
            for (int i = 0; i < fieldMap.getNumArrayEntries(); i++) {
                replaceBuilders(fieldMap.getArrayEntryAt(i));
            }
            java.util.Iterator it = fieldMap.getOverflowEntries().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
                replaceBuilders(entry);
            }
        }

        private static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> void replaceBuilders(java.util.Map.Entry<T, java.lang.Object> entry) {
            entry.setValue(replaceBuilders(entry.getKey(), entry.getValue()));
        }

        private static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> java.lang.Object replaceBuilders(T descriptor, java.lang.Object value) {
            if (value != null && descriptor.getLiteJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE) {
                if (descriptor.isRepeated()) {
                    if (!(value instanceof java.util.List)) {
                        throw new java.lang.IllegalStateException("Repeated field should contains a List but actually contains type: " + value.getClass());
                    }
                    java.util.List<java.lang.Object> list = (java.util.List) value;
                    for (int i = 0; i < list.size(); i++) {
                        java.lang.Object oldElement = list.get(i);
                        java.lang.Object newElement = replaceBuilder(oldElement);
                        if (newElement != oldElement) {
                            if (list == value) {
                                list = new java.util.ArrayList<>(list);
                            }
                            list.set(i, newElement);
                        }
                    }
                    return list;
                }
                return replaceBuilder(value);
            }
            return value;
        }

        private static java.lang.Object replaceBuilder(java.lang.Object value) {
            return value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder ? ((com.google.crypto.tink.shaded.protobuf.MessageLite.Builder) value).build() : value;
        }

        public static <T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<T> fromFieldSet(com.google.crypto.tink.shaded.protobuf.FieldSet<T> fieldSet) {
            com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<T> builder = new com.google.crypto.tink.shaded.protobuf.FieldSet.Builder<>(com.google.crypto.tink.shaded.protobuf.FieldSet.cloneAllFieldsMap(((com.google.crypto.tink.shaded.protobuf.FieldSet) fieldSet).fields, true));
            ((com.google.crypto.tink.shaded.protobuf.FieldSet.Builder) builder).hasLazyField = ((com.google.crypto.tink.shaded.protobuf.FieldSet) fieldSet).hasLazyField;
            return builder;
        }

        public java.util.Map<T, java.lang.Object> getAllFields() {
            if (!this.hasLazyField) {
                return this.fields.isImmutable() ? this.fields : java.util.Collections.unmodifiableMap(this.fields);
            }
            com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object> result = com.google.crypto.tink.shaded.protobuf.FieldSet.cloneAllFieldsMap(this.fields, false);
            if (this.fields.isImmutable()) {
                result.makeImmutable();
            } else {
                replaceBuilders(result);
            }
            return result;
        }

        public boolean hasField(final T descriptor) {
            if (descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return this.fields.get(descriptor) != null;
        }

        public java.lang.Object getField(final T descriptor) {
            java.lang.Object value = getFieldAllowBuilders(descriptor);
            return replaceBuilders(descriptor, value);
        }

        java.lang.Object getFieldAllowBuilders(final T descriptor) {
            java.lang.Object o = this.fields.get(descriptor);
            if (o instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                return ((com.google.crypto.tink.shaded.protobuf.LazyField) o).getValue();
            }
            return o;
        }

        private void ensureIsMutable() {
            if (!this.isMutable) {
                this.fields = com.google.crypto.tink.shaded.protobuf.FieldSet.cloneAllFieldsMap(this.fields, true);
                this.isMutable = true;
            }
        }

        public void setField(final T descriptor, java.lang.Object value) {
            ensureIsMutable();
            if (descriptor.isRepeated()) {
                if (!(value instanceof java.util.List)) {
                    throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                java.util.List newList = new java.util.ArrayList();
                newList.addAll((java.util.List) value);
                for (java.lang.Object element : newList) {
                    verifyType(descriptor.getLiteType(), element);
                    this.hasNestedBuilders = this.hasNestedBuilders || (element instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder);
                }
                value = newList;
            } else {
                verifyType(descriptor.getLiteType(), value);
            }
            if (value instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                this.hasLazyField = true;
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder);
            this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
        }

        public void clearField(final T descriptor) {
            ensureIsMutable();
            this.fields.remove(descriptor);
            if (this.fields.isEmpty()) {
                this.hasLazyField = false;
            }
        }

        public int getRepeatedFieldCount(final T descriptor) {
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            java.lang.Object value = getField(descriptor);
            if (value == null) {
                return 0;
            }
            return ((java.util.List) value).size();
        }

        public java.lang.Object getRepeatedField(final T descriptor, final int index) {
            if (this.hasNestedBuilders) {
                ensureIsMutable();
            }
            java.lang.Object value = getRepeatedFieldAllowBuilders(descriptor, index);
            return replaceBuilder(value);
        }

        java.lang.Object getRepeatedFieldAllowBuilders(final T descriptor, final int index) {
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            java.lang.Object value = getFieldAllowBuilders(descriptor);
            if (value == null) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            return ((java.util.List) value).get(index);
        }

        public void setRepeatedField(final T descriptor, final int index, final java.lang.Object value) {
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder);
            java.lang.Object list = getField(descriptor);
            if (list == null) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            verifyType(descriptor.getLiteType(), value);
            ((java.util.List) list).set(index, value);
        }

        public void addRepeatedField(final T descriptor, final java.lang.Object value) {
            java.util.List<java.lang.Object> list;
            ensureIsMutable();
            if (!descriptor.isRepeated()) {
                throw new java.lang.IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            this.hasNestedBuilders = this.hasNestedBuilders || (value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder);
            verifyType(descriptor.getLiteType(), value);
            java.lang.Object existingValue = getField(descriptor);
            if (existingValue == null) {
                list = new java.util.ArrayList<>();
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) list);
            } else {
                list = (java.util.List) existingValue;
            }
            list.add(value);
        }

        private static void verifyType(final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType type, final java.lang.Object value) {
            if (!com.google.crypto.tink.shaded.protobuf.FieldSet.isValidType(type, value)) {
                if (type.getJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE && (value instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder)) {
                } else {
                    throw new java.lang.IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }

        public boolean isInitialized() {
            for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
                if (!com.google.crypto.tink.shaded.protobuf.FieldSet.isInitialized(this.fields.getArrayEntryAt(i))) {
                    return false;
                }
            }
            java.util.Iterator it = this.fields.getOverflowEntries().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<T, java.lang.Object> entry = (java.util.Map.Entry) it.next();
                if (!com.google.crypto.tink.shaded.protobuf.FieldSet.isInitialized(entry)) {
                    return false;
                }
            }
            return true;
        }

        public void mergeFrom(final com.google.crypto.tink.shaded.protobuf.FieldSet<T> other) {
            ensureIsMutable();
            for (int i = 0; i < ((com.google.crypto.tink.shaded.protobuf.FieldSet) other).fields.getNumArrayEntries(); i++) {
                mergeFromField(((com.google.crypto.tink.shaded.protobuf.FieldSet) other).fields.getArrayEntryAt(i));
            }
            for (java.util.Map.Entry<T, java.lang.Object> entry : ((com.google.crypto.tink.shaded.protobuf.FieldSet) other).fields.getOverflowEntries()) {
                mergeFromField(entry);
            }
        }

        private void mergeFromField(final java.util.Map.Entry<T, java.lang.Object> entry) {
            T descriptor = entry.getKey();
            java.lang.Object otherValue = entry.getValue();
            if (otherValue instanceof com.google.crypto.tink.shaded.protobuf.LazyField) {
                otherValue = ((com.google.crypto.tink.shaded.protobuf.LazyField) otherValue).getValue();
            }
            if (descriptor.isRepeated()) {
                java.lang.Object value = getField(descriptor);
                if (value == null) {
                    value = new java.util.ArrayList();
                }
                for (java.lang.Object element : (java.util.List) otherValue) {
                    ((java.util.List) value).add(com.google.crypto.tink.shaded.protobuf.FieldSet.cloneIfMutable(element));
                }
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) value);
                return;
            }
            if (descriptor.getLiteJavaType() != com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE) {
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) com.google.crypto.tink.shaded.protobuf.FieldSet.cloneIfMutable(otherValue));
                return;
            }
            java.lang.Object value2 = getField(descriptor);
            if (value2 == null) {
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) com.google.crypto.tink.shaded.protobuf.FieldSet.cloneIfMutable(otherValue));
            } else if (value2 instanceof com.google.crypto.tink.shaded.protobuf.MessageLite.Builder) {
                descriptor.internalMergeFrom((com.google.crypto.tink.shaded.protobuf.MessageLite.Builder) value2, (com.google.crypto.tink.shaded.protobuf.MessageLite) otherValue);
            } else {
                this.fields.put((com.google.crypto.tink.shaded.protobuf.SmallSortedMap<T, java.lang.Object>) descriptor, (T) descriptor.internalMergeFrom(((com.google.crypto.tink.shaded.protobuf.MessageLite) value2).toBuilder(), (com.google.crypto.tink.shaded.protobuf.MessageLite) otherValue).build());
            }
        }
    }
}
