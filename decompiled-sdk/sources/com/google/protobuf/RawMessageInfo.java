package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class RawMessageInfo implements com.google.protobuf.MessageInfo {
    private final com.google.protobuf.MessageLite defaultInstance;
    private final int flags;
    private final java.lang.String info;
    private final java.lang.Object[] objects;

    RawMessageInfo(com.google.protobuf.MessageLite defaultInstance, java.lang.String info, java.lang.Object[] objects) {
        this.defaultInstance = defaultInstance;
        this.info = info;
        this.objects = objects;
        int position = 0 + 1;
        int value = info.charAt(0);
        if (value < 55296) {
            this.flags = value;
            return;
        }
        int result = value & 8191;
        int shift = 13;
        while (true) {
            int position2 = position + 1;
            int value2 = info.charAt(position);
            if (value2 >= 55296) {
                result |= (value2 & 8191) << shift;
                shift += 13;
                position = position2;
            } else {
                this.flags = (value2 << shift) | result;
                return;
            }
        }
    }

    java.lang.String getStringInfo() {
        return this.info;
    }

    java.lang.Object[] getObjects() {
        return this.objects;
    }

    @Override // com.google.protobuf.MessageInfo
    public com.google.protobuf.MessageLite getDefaultInstance() {
        return this.defaultInstance;
    }

    @Override // com.google.protobuf.MessageInfo
    public com.google.protobuf.ProtoSyntax getSyntax() {
        return (this.flags & 1) == 1 ? com.google.protobuf.ProtoSyntax.PROTO2 : com.google.protobuf.ProtoSyntax.PROTO3;
    }

    @Override // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return (this.flags & 2) == 2;
    }
}
