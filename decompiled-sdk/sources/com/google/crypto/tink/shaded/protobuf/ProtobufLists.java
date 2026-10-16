package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ProtobufLists {
    private ProtobufLists() {
    }

    public static <E> com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> emptyProtobufList() {
        return com.google.crypto.tink.shaded.protobuf.ProtobufArrayList.emptyList();
    }

    public static <E> com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> mutableCopy(com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> list) {
        int size = list.size();
        return list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList emptyBooleanList() {
        return com.google.crypto.tink.shaded.protobuf.BooleanArrayList.emptyList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.BooleanList newBooleanList() {
        return new com.google.crypto.tink.shaded.protobuf.BooleanArrayList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.IntList emptyIntList() {
        return com.google.crypto.tink.shaded.protobuf.IntArrayList.emptyList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.IntList newIntList() {
        return new com.google.crypto.tink.shaded.protobuf.IntArrayList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.LongList emptyLongList() {
        return com.google.crypto.tink.shaded.protobuf.LongArrayList.emptyList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.LongList newLongList() {
        return new com.google.crypto.tink.shaded.protobuf.LongArrayList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.FloatList emptyFloatList() {
        return com.google.crypto.tink.shaded.protobuf.FloatArrayList.emptyList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.FloatList newFloatList() {
        return new com.google.crypto.tink.shaded.protobuf.FloatArrayList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList emptyDoubleList() {
        return com.google.crypto.tink.shaded.protobuf.DoubleArrayList.emptyList();
    }

    public static com.google.crypto.tink.shaded.protobuf.Internal.DoubleList newDoubleList() {
        return new com.google.crypto.tink.shaded.protobuf.DoubleArrayList();
    }
}
