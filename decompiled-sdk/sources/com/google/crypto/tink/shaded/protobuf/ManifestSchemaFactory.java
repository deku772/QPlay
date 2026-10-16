package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ManifestSchemaFactory implements com.google.crypto.tink.shaded.protobuf.SchemaFactory {
    private static final com.google.crypto.tink.shaded.protobuf.MessageInfoFactory EMPTY_FACTORY = new com.google.crypto.tink.shaded.protobuf.MessageInfoFactory() { // from class: com.google.crypto.tink.shaded.protobuf.ManifestSchemaFactory.1
        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public boolean isSupported(java.lang.Class<?> clazz) {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfoFor(java.lang.Class<?> clazz) {
            throw new java.lang.IllegalStateException("This should never be called.");
        }
    };
    private final com.google.crypto.tink.shaded.protobuf.MessageInfoFactory messageInfoFactory;

    public ManifestSchemaFactory() {
        this(getDefaultMessageInfoFactory());
    }

    private ManifestSchemaFactory(com.google.crypto.tink.shaded.protobuf.MessageInfoFactory messageInfoFactory) {
        this.messageInfoFactory = (com.google.crypto.tink.shaded.protobuf.MessageInfoFactory) com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(messageInfoFactory, "messageInfoFactory");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.SchemaFactory
    public <T> com.google.crypto.tink.shaded.protobuf.Schema<T> createSchema(java.lang.Class<T> messageType) {
        com.google.crypto.tink.shaded.protobuf.SchemaUtil.requireGeneratedMessage(messageType);
        com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfo = this.messageInfoFactory.messageInfoFor(messageType);
        if (messageInfo.isMessageSetWireFormat()) {
            if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class.isAssignableFrom(messageType)) {
                return com.google.crypto.tink.shaded.protobuf.MessageSetSchema.newSchema(com.google.crypto.tink.shaded.protobuf.SchemaUtil.unknownFieldSetLiteSchema(), com.google.crypto.tink.shaded.protobuf.ExtensionSchemas.lite(), messageInfo.getDefaultInstance());
            }
            return com.google.crypto.tink.shaded.protobuf.MessageSetSchema.newSchema(com.google.crypto.tink.shaded.protobuf.SchemaUtil.proto2UnknownFieldSetSchema(), com.google.crypto.tink.shaded.protobuf.ExtensionSchemas.full(), messageInfo.getDefaultInstance());
        }
        return newSchema(messageType, messageInfo);
    }

    private static <T> com.google.crypto.tink.shaded.protobuf.Schema<T> newSchema(java.lang.Class<T> messageType, com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfo) {
        if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class.isAssignableFrom(messageType)) {
            if (isProto2(messageInfo)) {
                return com.google.crypto.tink.shaded.protobuf.MessageSchema.newSchema(messageType, messageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchemas.lite(), com.google.crypto.tink.shaded.protobuf.ListFieldSchema.lite(), com.google.crypto.tink.shaded.protobuf.SchemaUtil.unknownFieldSetLiteSchema(), com.google.crypto.tink.shaded.protobuf.ExtensionSchemas.lite(), com.google.crypto.tink.shaded.protobuf.MapFieldSchemas.lite());
            }
            return com.google.crypto.tink.shaded.protobuf.MessageSchema.newSchema(messageType, messageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchemas.lite(), com.google.crypto.tink.shaded.protobuf.ListFieldSchema.lite(), com.google.crypto.tink.shaded.protobuf.SchemaUtil.unknownFieldSetLiteSchema(), null, com.google.crypto.tink.shaded.protobuf.MapFieldSchemas.lite());
        }
        if (isProto2(messageInfo)) {
            return com.google.crypto.tink.shaded.protobuf.MessageSchema.newSchema(messageType, messageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchemas.full(), com.google.crypto.tink.shaded.protobuf.ListFieldSchema.full(), com.google.crypto.tink.shaded.protobuf.SchemaUtil.proto2UnknownFieldSetSchema(), com.google.crypto.tink.shaded.protobuf.ExtensionSchemas.full(), com.google.crypto.tink.shaded.protobuf.MapFieldSchemas.full());
        }
        return com.google.crypto.tink.shaded.protobuf.MessageSchema.newSchema(messageType, messageInfo, com.google.crypto.tink.shaded.protobuf.NewInstanceSchemas.full(), com.google.crypto.tink.shaded.protobuf.ListFieldSchema.full(), com.google.crypto.tink.shaded.protobuf.SchemaUtil.proto3UnknownFieldSetSchema(), null, com.google.crypto.tink.shaded.protobuf.MapFieldSchemas.full());
    }

    private static boolean isProto2(com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfo) {
        return messageInfo.getSyntax() == com.google.crypto.tink.shaded.protobuf.ProtoSyntax.PROTO2;
    }

    private static com.google.crypto.tink.shaded.protobuf.MessageInfoFactory getDefaultMessageInfoFactory() {
        return new com.google.crypto.tink.shaded.protobuf.ManifestSchemaFactory.CompositeMessageInfoFactory(com.google.crypto.tink.shaded.protobuf.GeneratedMessageInfoFactory.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static class CompositeMessageInfoFactory implements com.google.crypto.tink.shaded.protobuf.MessageInfoFactory {
        private com.google.crypto.tink.shaded.protobuf.MessageInfoFactory[] factories;

        CompositeMessageInfoFactory(com.google.crypto.tink.shaded.protobuf.MessageInfoFactory... factories) {
            this.factories = factories;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public boolean isSupported(java.lang.Class<?> clazz) {
            for (com.google.crypto.tink.shaded.protobuf.MessageInfoFactory factory : this.factories) {
                if (factory.isSupported(clazz)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
        public com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfoFor(java.lang.Class<?> clazz) {
            for (com.google.crypto.tink.shaded.protobuf.MessageInfoFactory factory : this.factories) {
                if (factory.isSupported(clazz)) {
                    return factory.messageInfoFor(clazz);
                }
            }
            throw new java.lang.UnsupportedOperationException("No factory is available for message type: " + clazz.getName());
        }
    }

    private static com.google.crypto.tink.shaded.protobuf.MessageInfoFactory getDescriptorMessageInfoFactory() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> clazz = java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory");
            return (com.google.crypto.tink.shaded.protobuf.MessageInfoFactory) clazz.getDeclaredMethod("getInstance", new java.lang.Class[0]).invoke(null, new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            return EMPTY_FACTORY;
        }
    }
}
