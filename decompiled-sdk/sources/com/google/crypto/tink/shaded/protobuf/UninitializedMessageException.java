package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UninitializedMessageException extends java.lang.RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final java.util.List<java.lang.String> missingFields;

    public UninitializedMessageException(final com.google.crypto.tink.shaded.protobuf.MessageLite message) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.missingFields = null;
    }

    public UninitializedMessageException(final java.util.List<java.lang.String> missingFields) {
        super(buildDescription(missingFields));
        this.missingFields = missingFields;
    }

    public java.util.List<java.lang.String> getMissingFields() {
        return java.util.Collections.unmodifiableList(this.missingFields);
    }

    public com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException asInvalidProtocolBufferException() {
        return new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(getMessage());
    }

    private static java.lang.String buildDescription(final java.util.List<java.lang.String> missingFields) {
        java.lang.StringBuilder description = new java.lang.StringBuilder("Message missing required fields: ");
        boolean first = true;
        for (java.lang.String field : missingFields) {
            if (first) {
                first = false;
            } else {
                description.append(", ");
            }
            description.append(field);
        }
        return description.toString();
    }
}
