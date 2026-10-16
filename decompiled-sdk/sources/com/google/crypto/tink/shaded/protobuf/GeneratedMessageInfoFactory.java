package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class GeneratedMessageInfoFactory implements com.google.crypto.tink.shaded.protobuf.MessageInfoFactory {
    private static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageInfoFactory instance = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageInfoFactory();

    private GeneratedMessageInfoFactory() {
    }

    public static com.google.crypto.tink.shaded.protobuf.GeneratedMessageInfoFactory getInstance() {
        return instance;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    public boolean isSupported(java.lang.Class<?> messageType) {
        return com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class.isAssignableFrom(messageType);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    public com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfoFor(java.lang.Class<?> messageType) {
        if (!com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class.isAssignableFrom(messageType)) {
            throw new java.lang.IllegalArgumentException("Unsupported message type: " + messageType.getName());
        }
        try {
            return (com.google.crypto.tink.shaded.protobuf.MessageInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.getDefaultInstance(messageType.asSubclass(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class)).buildMessageInfo();
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException("Unable to get message info for " + messageType.getName(), e);
        }
    }
}
