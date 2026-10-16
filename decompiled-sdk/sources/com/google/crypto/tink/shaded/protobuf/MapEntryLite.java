package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class MapEntryLite<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata;
    private final V value;

    static class Metadata<K, V> {
        public final K defaultKey;
        public final V defaultValue;
        public final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType;
        public final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType;

        public Metadata(com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType, K defaultKey, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType, V defaultValue) {
            this.keyType = keyType;
            this.defaultKey = defaultKey;
            this.valueType = valueType;
            this.defaultValue = defaultValue;
        }
    }

    private MapEntryLite(com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType, K defaultKey, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType, V defaultValue) {
        this.metadata = new com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<>(keyType, defaultKey, valueType, defaultValue);
        this.key = defaultKey;
        this.value = defaultValue;
    }

    private MapEntryLite(com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata, K key, V value) {
        this.metadata = metadata;
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return this.key;
    }

    public V getValue() {
        return this.value;
    }

    public static <K, V> com.google.crypto.tink.shaded.protobuf.MapEntryLite<K, V> newDefaultInstance(com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType, K defaultKey, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType, V defaultValue) {
        return new com.google.crypto.tink.shaded.protobuf.MapEntryLite<>(keyType, defaultKey, valueType, defaultValue);
    }

    static <K, V> void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata, K key, V value) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.FieldSet.writeElement(output, metadata.keyType, 1, key);
        com.google.crypto.tink.shaded.protobuf.FieldSet.writeElement(output, metadata.valueType, 2, value);
    }

    static <K, V> int computeSerializedSize(com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata, K key, V value) {
        return com.google.crypto.tink.shaded.protobuf.FieldSet.computeElementSize(metadata.keyType, 1, key) + com.google.crypto.tink.shaded.protobuf.FieldSet.computeElementSize(metadata.valueType, 2, value);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.MapEntryLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.MESSAGE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.ENUM.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.GROUP.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
        }
    }

    static <T> T parseField(com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType fieldType, T t) throws java.io.IOException {
        int i = com.google.crypto.tink.shaded.protobuf.MapEntryLite.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()];
        if (i == 1) {
            com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder = ((com.google.crypto.tink.shaded.protobuf.MessageLite) t).toBuilder();
            codedInputStream.readMessage(builder, extensionRegistryLite);
            return (T) builder.buildPartial();
        }
        if (i == 2) {
            return (T) java.lang.Integer.valueOf(codedInputStream.readEnum());
        }
        if (i == 3) {
            throw new java.lang.RuntimeException("Groups are not allowed in maps.");
        }
        return (T) com.google.crypto.tink.shaded.protobuf.FieldSet.readPrimitiveField(codedInputStream, fieldType, true);
    }

    public void serializeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output, int fieldNumber, K key, V value) throws java.io.IOException {
        output.writeTag(fieldNumber, 2);
        output.writeUInt32NoTag(computeSerializedSize(this.metadata, key, value));
        writeTo(output, this.metadata, key, value);
    }

    public int computeMessageSize(int fieldNumber, K key, V value) {
        return com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(fieldNumber) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, key, value));
    }

    public java.util.Map.Entry<K, V> parseEntry(com.google.crypto.tink.shaded.protobuf.ByteString bytes, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return parseEntry(bytes.newCodedInput(), this.metadata, extensionRegistry);
    }

    static <K, V> java.util.Map.Entry<K, V> parseEntry(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> metadata, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        java.lang.Object field = metadata.defaultKey;
        java.lang.Object field2 = metadata.defaultValue;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(1, metadata.keyType.getWireType())) {
                field = parseField(input, extensionRegistry, metadata.keyType, field);
            } else if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(2, metadata.valueType.getWireType())) {
                field2 = parseField(input, extensionRegistry, metadata.valueType, field2);
            } else if (!input.skipField(tag)) {
                break;
            }
        }
        return new java.util.AbstractMap.SimpleImmutableEntry(field, field2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(com.google.crypto.tink.shaded.protobuf.MapFieldLite<K, V> map, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        int length = input.readRawVarint32();
        int oldLimit = input.pushLimit(length);
        java.lang.Object field = this.metadata.defaultKey;
        java.lang.Object field2 = this.metadata.defaultValue;
        while (true) {
            int tag = input.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(1, this.metadata.keyType.getWireType())) {
                field = parseField(input, extensionRegistry, this.metadata.keyType, field);
            } else if (tag == com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(2, this.metadata.valueType.getWireType())) {
                field2 = parseField(input, extensionRegistry, this.metadata.valueType, field2);
            } else if (!input.skipField(tag)) {
                break;
            }
        }
        input.checkLastTagWas(0);
        input.popLimit(oldLimit);
        map.put(field, field2);
    }

    com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> getMetadata() {
        return this.metadata;
    }
}
