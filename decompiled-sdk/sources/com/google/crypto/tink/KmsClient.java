package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KmsClient {
    boolean doesSupport(java.lang.String keyUri);

    com.google.crypto.tink.Aead getAead(java.lang.String keyUri) throws java.security.GeneralSecurityException;

    com.google.crypto.tink.KmsClient withCredentials(java.lang.String credentialPath) throws java.security.GeneralSecurityException;

    com.google.crypto.tink.KmsClient withDefaultCredentials() throws java.security.GeneralSecurityException;
}
