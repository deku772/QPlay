package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class UnknownFieldSetLiteSchema extends com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite> {
    UnknownFieldSetLiteSchema() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    boolean shouldDiscardUnknownFields(com.google.crypto.tink.shaded.protobuf.Reader reader) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite newBuilder() {
        return com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addVarint(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, int number, long value) {
        fields.storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(number, 0), java.lang.Long.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addFixed32(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, int number, int value) {
        fields.storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(number, 5), java.lang.Integer.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addFixed64(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, int number, long value) {
        fields.storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(number, 1), java.lang.Long.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addLengthDelimited(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, int number, com.google.crypto.tink.shaded.protobuf.ByteString value) {
        fields.storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(number, 2), value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addGroup(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, int number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite subFieldSet) {
        fields.storeField(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(number, 3), subFieldSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite toImmutable(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields) {
        fields.makeImmutable();
        return fields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void setToMessage(java.lang.Object message, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields) {
        ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) message).unknownFields = fields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite getFromMessage(java.lang.Object message) {
        return ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) message).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite getBuilderFromMessage(java.lang.Object message) {
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields = getFromMessage(message);
        if (unknownFields == com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance()) {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknownFields2 = com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.newInstance();
            setToMessage(message, unknownFields2);
            return unknownFields2;
        }
        return unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void setBuilderToMessage(java.lang.Object message, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields) {
        setToMessage(message, fields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    void makeImmutable(java.lang.Object message) {
        getFromMessage(message).makeImmutable();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void writeTo(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        fields.writeTo(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void writeAsMessageSetTo(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite fields, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        fields.writeAsMessageSetTo(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite merge(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite message, com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite other) {
        if (other.equals(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.getDefaultInstance())) {
            return message;
        }
        return com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite.mutableCopyOf(message, other);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public int getSerializedSize(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknowns) {
        return unknowns.getSerializedSize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public int getSerializedSizeAsMessageSet(com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLite unknowns) {
        return unknowns.getSerializedSizeAsMessageSet();
    }
}
