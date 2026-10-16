package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Mac {
    byte[] computeMac(final byte[] data) throws java.security.GeneralSecurityException;

    void verifyMac(final byte[] mac, final byte[] data) throws java.security.GeneralSecurityException;
}
