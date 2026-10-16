package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class StructuralMessageInfo implements com.google.crypto.tink.shaded.protobuf.MessageInfo {
    private final int[] checkInitialized;
    private final com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance;
    private final com.google.crypto.tink.shaded.protobuf.FieldInfo[] fields;
    private final boolean messageSetWireFormat;
    private final com.google.crypto.tink.shaded.protobuf.ProtoSyntax syntax;

    StructuralMessageInfo(com.google.crypto.tink.shaded.protobuf.ProtoSyntax syntax, boolean messageSetWireFormat, int[] checkInitialized, com.google.crypto.tink.shaded.protobuf.FieldInfo[] fields, java.lang.Object defaultInstance) {
        this.syntax = syntax;
        this.messageSetWireFormat = messageSetWireFormat;
        this.checkInitialized = checkInitialized;
        this.fields = fields;
        this.defaultInstance = (com.google.crypto.tink.shaded.protobuf.MessageLite) com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(defaultInstance, "defaultInstance");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public com.google.crypto.tink.shaded.protobuf.ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    public com.google.crypto.tink.shaded.protobuf.FieldInfo[] getFields() {
        return this.fields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfo
    public com.google.crypto.tink.shaded.protobuf.MessageLite getDefaultInstance() {
        return this.defaultInstance;
    }

    public static com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.Builder newBuilder() {
        return new com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.Builder();
    }

    public static com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.Builder newBuilder(int numFields) {
        return new com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.Builder(numFields);
    }

    public static final class Builder {
        private int[] checkInitialized;
        private java.lang.Object defaultInstance;
        private final java.util.List<com.google.crypto.tink.shaded.protobuf.FieldInfo> fields;
        private boolean messageSetWireFormat;
        private com.google.crypto.tink.shaded.protobuf.ProtoSyntax syntax;
        private boolean wasBuilt;

        public Builder() {
            this.checkInitialized = null;
            this.fields = new java.util.ArrayList();
        }

        public Builder(int numFields) {
            this.checkInitialized = null;
            this.fields = new java.util.ArrayList(numFields);
        }

        public void withDefaultInstance(java.lang.Object defaultInstance) {
            this.defaultInstance = defaultInstance;
        }

        public void withSyntax(com.google.crypto.tink.shaded.protobuf.ProtoSyntax syntax) {
            this.syntax = (com.google.crypto.tink.shaded.protobuf.ProtoSyntax) com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(syntax, "syntax");
        }

        public void withMessageSetWireFormat(boolean messageSetWireFormat) {
            this.messageSetWireFormat = messageSetWireFormat;
        }

        public void withCheckInitialized(int[] checkInitialized) {
            this.checkInitialized = checkInitialized;
        }

        public void withField(com.google.crypto.tink.shaded.protobuf.FieldInfo field) {
            if (this.wasBuilt) {
                throw new java.lang.IllegalStateException("Builder can only build once");
            }
            this.fields.add(field);
        }

        public com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo build() {
            if (this.wasBuilt) {
                throw new java.lang.IllegalStateException("Builder can only build once");
            }
            if (this.syntax == null) {
                throw new java.lang.IllegalStateException("Must specify a proto syntax");
            }
            this.wasBuilt = true;
            java.util.Collections.sort(this.fields);
            return new com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo(this.syntax, this.messageSetWireFormat, this.checkInitialized, (com.google.crypto.tink.shaded.protobuf.FieldInfo[]) this.fields.toArray(new com.google.crypto.tink.shaded.protobuf.FieldInfo[0]), this.defaultInstance);
        }
    }
}
