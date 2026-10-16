package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface RsaSsaPssParamsOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
    com.google.crypto.tink.proto.HashType getMgf1Hash();

    int getMgf1HashValue();

    int getSaltLength();

    com.google.crypto.tink.proto.HashType getSigHash();

    int getSigHashValue();
}
