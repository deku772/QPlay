package com.google.crypto.tink.subtle.prf;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface StreamingPrf {
    java.io.InputStream computePrf(final byte[] input);
}
