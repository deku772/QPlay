package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface LazyStringList extends com.google.crypto.tink.shaded.protobuf.ProtocolStringList {
    void add(com.google.crypto.tink.shaded.protobuf.ByteString element);

    void add(byte[] element);

    boolean addAllByteArray(java.util.Collection<byte[]> c);

    boolean addAllByteString(java.util.Collection<? extends com.google.crypto.tink.shaded.protobuf.ByteString> c);

    java.util.List<byte[]> asByteArrayList();

    byte[] getByteArray(int index);

    com.google.crypto.tink.shaded.protobuf.ByteString getByteString(int index);

    java.lang.Object getRaw(int index);

    java.util.List<?> getUnderlyingElements();

    com.google.crypto.tink.shaded.protobuf.LazyStringList getUnmodifiableView();

    void mergeFrom(com.google.crypto.tink.shaded.protobuf.LazyStringList other);

    void set(int index, com.google.crypto.tink.shaded.protobuf.ByteString element);

    void set(int index, byte[] element);
}
