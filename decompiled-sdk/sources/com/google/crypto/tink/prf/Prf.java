package com.google.crypto.tink.prf;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Prf {
    byte[] compute(byte[] input, int outputLength) throws java.security.GeneralSecurityException;
}
