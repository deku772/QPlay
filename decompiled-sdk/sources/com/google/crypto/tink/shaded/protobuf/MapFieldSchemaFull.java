package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class MapFieldSchemaFull implements com.google.crypto.tink.shaded.protobuf.MapFieldSchema {
    MapFieldSchemaFull() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public java.util.Map<?, ?> forMutableMapData(java.lang.Object mapField) {
        return ((com.google.crypto.tink.shaded.protobuf.MapField) mapField).getMutableMap();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public java.util.Map<?, ?> forMapData(java.lang.Object mapField) {
        return ((com.google.crypto.tink.shaded.protobuf.MapField) mapField).getMap();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public boolean isImmutable(java.lang.Object mapField) {
        return !((com.google.crypto.tink.shaded.protobuf.MapField) mapField).isMutable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public java.lang.Object toImmutable(java.lang.Object mapField) {
        ((com.google.crypto.tink.shaded.protobuf.MapField) mapField).makeImmutable();
        return mapField;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public java.lang.Object newMapField(java.lang.Object mapDefaultEntry) {
        return com.google.crypto.tink.shaded.protobuf.MapField.newMapField((com.google.crypto.tink.shaded.protobuf.MapEntry) mapDefaultEntry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<?, ?> forMapMetadata(java.lang.Object mapDefaultEntry) {
        return ((com.google.crypto.tink.shaded.protobuf.MapEntry) mapDefaultEntry).getMetadata();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public java.lang.Object mergeFrom(java.lang.Object destMapField, java.lang.Object srcMapField) {
        return mergeFromFull(destMapField, srcMapField);
    }

    private static <K, V> java.lang.Object mergeFromFull(java.lang.Object destMapField, java.lang.Object srcMapField) {
        com.google.crypto.tink.shaded.protobuf.MapField<K, V> mine = (com.google.crypto.tink.shaded.protobuf.MapField) destMapField;
        com.google.crypto.tink.shaded.protobuf.MapField<K, V> other = (com.google.crypto.tink.shaded.protobuf.MapField) srcMapField;
        if (!mine.isMutable()) {
            mine.copy();
        }
        mine.mergeFrom(other);
        return mine;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public int getSerializedSize(int number, java.lang.Object mapField, java.lang.Object mapDefaultEntry) {
        return getSerializedSizeFull(number, mapField, mapDefaultEntry);
    }

    private static <K, V> int getSerializedSizeFull(int number, java.lang.Object mapField, java.lang.Object defaultEntryObject) {
        if (mapField == null) {
            return 0;
        }
        java.util.Map<K, V> map = ((com.google.crypto.tink.shaded.protobuf.MapField) mapField).getMap();
        com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry = (com.google.crypto.tink.shaded.protobuf.MapEntry) defaultEntryObject;
        if (map.isEmpty()) {
            return 0;
        }
        int size = 0;
        for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
            size += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeTagSize(number) + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeLengthDelimitedFieldSize(com.google.crypto.tink.shaded.protobuf.MapEntryLite.computeSerializedSize(defaultEntry.getMetadata(), entry.getKey(), entry.getValue()));
        }
        return size;
    }
}
