package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DiscardUnknownFieldsParser {
    public static final <T extends com.google.crypto.tink.shaded.protobuf.Message> com.google.crypto.tink.shaded.protobuf.Parser<T> wrap(final com.google.crypto.tink.shaded.protobuf.Parser<T> parser) {
        return new com.google.crypto.tink.shaded.protobuf.AbstractParser<T>() { // from class: com.google.crypto.tink.shaded.protobuf.DiscardUnknownFieldsParser.1
            /* JADX WARN: Incorrect return type in method signature: (Lcom/google/crypto/tink/shaded/protobuf/CodedInputStream;Lcom/google/crypto/tink/shaded/protobuf/ExtensionRegistryLite;)TT; */
            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.shaded.protobuf.Message parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                try {
                    input.discardUnknownFields();
                    return (com.google.crypto.tink.shaded.protobuf.Message) parser.parsePartialFrom(input, extensionRegistry);
                } finally {
                    input.unsetDiscardUnknownFields();
                }
            }
        };
    }

    private DiscardUnknownFieldsParser() {
    }
}
