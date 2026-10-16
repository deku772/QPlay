package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface AesCtrHmacStreamingParamsOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
    int getCiphertextSegmentSize();

    int getDerivedKeySize();

    com.google.crypto.tink.proto.HashType getHkdfHashType();

    int getHkdfHashTypeValue();

    com.google.crypto.tink.proto.HmacParams getHmacParams();

    boolean hasHmacParams();
}
