package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KeysetOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
    com.google.crypto.tink.proto.Keyset.Key getKey(int index);

    int getKeyCount();

    java.util.List<com.google.crypto.tink.proto.Keyset.Key> getKeyList();

    int getPrimaryKeyId();
}
