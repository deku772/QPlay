package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class UnknownFieldSetSchema extends com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<com.google.crypto.tink.shaded.protobuf.UnknownFieldSet, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder> {
    private final boolean proto3;

    public UnknownFieldSetSchema(boolean proto3) {
        this.proto3 = proto3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    boolean shouldDiscardUnknownFields(com.google.crypto.tink.shaded.protobuf.Reader reader) {
        return reader.shouldDiscardUnknownFields();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder newBuilder() {
        return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addVarint(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder fields, int number, long value) {
        fields.mergeField(number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder().addVarint(value).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addFixed32(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder fields, int number, int value) {
        fields.mergeField(number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder().addFixed32(value).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addFixed64(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder fields, int number, long value) {
        fields.mergeField(number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder().addFixed64(value).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addLengthDelimited(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder fields, int number, com.google.crypto.tink.shaded.protobuf.ByteString value) {
        fields.mergeField(number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder().addLengthDelimited(value).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void addGroup(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder fields, int number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet subFieldSet) {
        fields.mergeField(number, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field.newBuilder().addGroup(subFieldSet).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet toImmutable(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder fields) {
        return fields.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void writeTo(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        message.writeTo(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void writeAsMessageSetTo(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        message.writeAsMessageSetTo(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getFromMessage(java.lang.Object message) {
        return ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3) message).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void setToMessage(java.lang.Object message, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields) {
        ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3) message).unknownFields = fields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder getBuilderFromMessage(java.lang.Object message) {
        return ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3) message).unknownFields.toBuilder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public void setBuilderToMessage(java.lang.Object message, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder builder) {
        ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3) message).unknownFields = builder.build();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    void makeImmutable(java.lang.Object message) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet merge(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet message, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet other) {
        return message.toBuilder().mergeFrom(other).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public int getSerializedSize(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet message) {
        return message.getSerializedSize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema
    public int getSerializedSizeAsMessageSet(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknowns) {
        return unknowns.getSerializedSizeAsMessageSet();
    }
}
