package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RpcUtil {
    private RpcUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <Type extends com.google.crypto.tink.shaded.protobuf.Message> com.google.crypto.tink.shaded.protobuf.RpcCallback<Type> specializeCallback(final com.google.crypto.tink.shaded.protobuf.RpcCallback<com.google.crypto.tink.shaded.protobuf.Message> originalCallback) {
        return originalCallback;
    }

    public static <Type extends com.google.crypto.tink.shaded.protobuf.Message> com.google.crypto.tink.shaded.protobuf.RpcCallback<com.google.crypto.tink.shaded.protobuf.Message> generalizeCallback(final com.google.crypto.tink.shaded.protobuf.RpcCallback<Type> originalCallback, final java.lang.Class<Type> originalClass, final Type defaultInstance) {
        return new com.google.crypto.tink.shaded.protobuf.RpcCallback<com.google.crypto.tink.shaded.protobuf.Message>() { // from class: com.google.crypto.tink.shaded.protobuf.RpcUtil.1
            @Override // com.google.crypto.tink.shaded.protobuf.RpcCallback
            public void run(final com.google.crypto.tink.shaded.protobuf.Message parameter) {
                com.google.crypto.tink.shaded.protobuf.Message messageCopyAsType;
                try {
                    messageCopyAsType = (com.google.crypto.tink.shaded.protobuf.Message) originalClass.cast(parameter);
                } catch (java.lang.ClassCastException e) {
                    messageCopyAsType = com.google.crypto.tink.shaded.protobuf.RpcUtil.copyAsType(defaultInstance, parameter);
                }
                originalCallback.run(messageCopyAsType);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <Type extends com.google.crypto.tink.shaded.protobuf.Message> Type copyAsType(Type type, com.google.crypto.tink.shaded.protobuf.Message message) {
        return (Type) type.newBuilderForType().mergeFrom(message).build();
    }

    public static <ParameterType> com.google.crypto.tink.shaded.protobuf.RpcCallback<ParameterType> newOneTimeCallback(final com.google.crypto.tink.shaded.protobuf.RpcCallback<ParameterType> originalCallback) {
        return new com.google.crypto.tink.shaded.protobuf.RpcCallback<ParameterType>() { // from class: com.google.crypto.tink.shaded.protobuf.RpcUtil.2
            private boolean alreadyCalled = false;

            @Override // com.google.crypto.tink.shaded.protobuf.RpcCallback
            public void run(final ParameterType parameter) {
                synchronized (this) {
                    if (this.alreadyCalled) {
                        throw new com.google.crypto.tink.shaded.protobuf.RpcUtil.AlreadyCalledException();
                    }
                    this.alreadyCalled = true;
                }
                originalCallback.run(parameter);
            }
        };
    }

    public static final class AlreadyCalledException extends java.lang.RuntimeException {
        private static final long serialVersionUID = 5469741279507848266L;

        public AlreadyCalledException() {
            super("This RpcCallback was already called and cannot be called multiple times.");
        }
    }
}
