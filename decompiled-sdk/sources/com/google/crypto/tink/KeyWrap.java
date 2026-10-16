package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KeyWrap {
    byte[] unwrap(final byte[] data) throws java.security.GeneralSecurityException;

    byte[] wrap(final byte[] data) throws java.security.GeneralSecurityException;
}
