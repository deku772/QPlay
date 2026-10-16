package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KmsEnvelopeAeadKeyFormatOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
    com.google.crypto.tink.proto.KeyTemplate getDekTemplate();

    java.lang.String getKekUri();

    com.google.crypto.tink.shaded.protobuf.ByteString getKekUriBytes();

    boolean hasDekTemplate();
}
