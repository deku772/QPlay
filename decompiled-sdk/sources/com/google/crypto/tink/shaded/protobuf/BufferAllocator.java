package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class BufferAllocator {
    private static final com.google.crypto.tink.shaded.protobuf.BufferAllocator UNPOOLED = new com.google.crypto.tink.shaded.protobuf.BufferAllocator() { // from class: com.google.crypto.tink.shaded.protobuf.BufferAllocator.1
        @Override // com.google.crypto.tink.shaded.protobuf.BufferAllocator
        public com.google.crypto.tink.shaded.protobuf.AllocatedBuffer allocateHeapBuffer(int capacity) {
            return com.google.crypto.tink.shaded.protobuf.AllocatedBuffer.wrap(new byte[capacity]);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.BufferAllocator
        public com.google.crypto.tink.shaded.protobuf.AllocatedBuffer allocateDirectBuffer(int capacity) {
            return com.google.crypto.tink.shaded.protobuf.AllocatedBuffer.wrap(java.nio.ByteBuffer.allocateDirect(capacity));
        }
    };

    public abstract com.google.crypto.tink.shaded.protobuf.AllocatedBuffer allocateDirectBuffer(int capacity);

    public abstract com.google.crypto.tink.shaded.protobuf.AllocatedBuffer allocateHeapBuffer(int capacity);

    BufferAllocator() {
    }

    public static com.google.crypto.tink.shaded.protobuf.BufferAllocator unpooled() {
        return UNPOOLED;
    }
}
