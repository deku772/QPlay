package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface EngineWrapper<T> {
    T getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException;

    public static class TCipher implements com.google.crypto.tink.subtle.EngineWrapper<javax.crypto.Cipher> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public javax.crypto.Cipher getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return javax.crypto.Cipher.getInstance(algorithm);
            }
            return javax.crypto.Cipher.getInstance(algorithm, provider);
        }
    }

    public static class TMac implements com.google.crypto.tink.subtle.EngineWrapper<javax.crypto.Mac> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public javax.crypto.Mac getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return javax.crypto.Mac.getInstance(algorithm);
            }
            return javax.crypto.Mac.getInstance(algorithm, provider);
        }
    }

    public static class TKeyPairGenerator implements com.google.crypto.tink.subtle.EngineWrapper<java.security.KeyPairGenerator> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public java.security.KeyPairGenerator getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return java.security.KeyPairGenerator.getInstance(algorithm);
            }
            return java.security.KeyPairGenerator.getInstance(algorithm, provider);
        }
    }

    public static class TMessageDigest implements com.google.crypto.tink.subtle.EngineWrapper<java.security.MessageDigest> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public java.security.MessageDigest getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return java.security.MessageDigest.getInstance(algorithm);
            }
            return java.security.MessageDigest.getInstance(algorithm, provider);
        }
    }

    public static class TSignature implements com.google.crypto.tink.subtle.EngineWrapper<java.security.Signature> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public java.security.Signature getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return java.security.Signature.getInstance(algorithm);
            }
            return java.security.Signature.getInstance(algorithm, provider);
        }
    }

    public static class TKeyFactory implements com.google.crypto.tink.subtle.EngineWrapper<java.security.KeyFactory> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public java.security.KeyFactory getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return java.security.KeyFactory.getInstance(algorithm);
            }
            return java.security.KeyFactory.getInstance(algorithm, provider);
        }
    }

    public static class TKeyAgreement implements com.google.crypto.tink.subtle.EngineWrapper<javax.crypto.KeyAgreement> {
        @Override // com.google.crypto.tink.subtle.EngineWrapper
        public javax.crypto.KeyAgreement getInstance(java.lang.String algorithm, java.security.Provider provider) throws java.security.GeneralSecurityException {
            if (provider == null) {
                return javax.crypto.KeyAgreement.getInstance(algorithm);
            }
            return javax.crypto.KeyAgreement.getInstance(algorithm, provider);
        }
    }
}
