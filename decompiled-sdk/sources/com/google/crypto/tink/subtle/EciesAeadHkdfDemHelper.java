package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface EciesAeadHkdfDemHelper {
    com.google.crypto.tink.hybrid.subtle.AeadOrDaead getAeadOrDaead(final byte[] symmetricKeyValue) throws java.security.GeneralSecurityException;

    int getSymmetricKeySizeInBytes();
}
