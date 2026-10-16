package com.ucar.protocol.security;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SecurityManager {
    private static final int PREFIX_LEN = 4;
    private static final java.util.Map<java.lang.String, javax.crypto.SecretKey> SESSION_KEY_MAP = new java.util.concurrent.ConcurrentHashMap();
    private static final java.lang.String TAG = "SecurityManager";
    private static final int TAG_LENGTH = 16;
    private javax.crypto.Cipher mDecryptCipher;
    private javax.crypto.Cipher mEncryptorCipher;
    private java.security.SecureRandom mRandom;
    private java.lang.String mSessionKeyAlias;

    private static int toInt(byte[] a, int off, int len) {
        return java.nio.ByteBuffer.wrap(a, off, len).order(java.nio.ByteOrder.BIG_ENDIAN).getInt();
    }

    private static byte[] toByteArray(int i) {
        return java.nio.ByteBuffer.allocate(4).order(java.nio.ByteOrder.BIG_ENDIAN).putInt(i).array();
    }

    public static void setSessionKey(byte[] key, java.lang.String alias) {
        SESSION_KEY_MAP.put(alias, new javax.crypto.spec.SecretKeySpec(key, "AES"));
    }

    public static byte[] getSessionKey(java.lang.String alias) {
        javax.crypto.SecretKey key = SESSION_KEY_MAP.get(alias);
        if (key != null) {
            return key.getEncoded();
        }
        return null;
    }

    public SecurityManager(java.lang.String keyAlias) {
        try {
            this.mSessionKeyAlias = keyAlias;
            this.mEncryptorCipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            this.mDecryptCipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
            this.mRandom = java.security.SecureRandom.getInstance("SHA1PRNG");
        } catch (java.lang.Exception e) {
            com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "Init SecurityManager error.", e);
        }
    }

    public SecurityManager() {
        this("session_key");
    }

    public byte[] encrypt(byte[] data) {
        byte[] bArrConcat;
        javax.crypto.SecretKey key = SESSION_KEY_MAP.get(this.mSessionKeyAlias);
        synchronized (this) {
            try {
                checkSecurityManager(key);
                this.mEncryptorCipher.init(1, key, this.mRandom);
                byte[] iv = this.mEncryptorCipher.getIV();
                byte[] ci = this.mEncryptorCipher.doFinal(data);
                if (iv == null) {
                    throw new java.lang.SecurityException("invalid IV for encryption");
                }
                if (ci == null) {
                    throw new java.lang.SecurityException("encryption returns nothing");
                }
                bArrConcat = com.google.common.primitives.Bytes.concat(toByteArray(iv.length), iv, toByteArray(ci.length), ci);
            } catch (java.lang.Exception e) {
                com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "encrypt error.", e);
                return new byte[0];
            }
        }
        return bArrConcat;
    }

    public java.nio.ByteBuffer encrypt(java.nio.ByteBuffer data) {
        javax.crypto.SecretKey key = SESSION_KEY_MAP.get(this.mSessionKeyAlias);
        if (data == null || data.remaining() == 0) {
            return com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
        }
        synchronized (this) {
            try {
                checkSecurityManager(key);
                this.mEncryptorCipher.init(1, key, this.mRandom);
                byte[] iv = this.mEncryptorCipher.getIV();
                int ciLen = this.mEncryptorCipher.getOutputSize(data.remaining());
                if (iv == null) {
                    throw new java.lang.SecurityException("invalid IV for encryption");
                }
                if (ciLen <= 0) {
                    throw new java.lang.SecurityException("encryption returns nothing");
                }
                int outputSize = iv.length + 4 + 4 + ciLen;
                java.nio.ByteBuffer buffer = com.ucar.protocol.MemUtil.tempBuffer(outputSize);
                if (buffer == null) {
                    com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "encrypt: alloc buffer error:" + outputSize);
                    return com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
                }
                buffer.putInt(iv.length);
                buffer.put(iv);
                buffer.putInt(ciLen);
                this.mEncryptorCipher.doFinal(data, buffer);
                buffer.flip();
                return buffer;
            } catch (java.lang.Exception e) {
                com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "encrypt error.", e);
                return com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
            }
        }
    }

    public byte[] decrypt(byte[] data) {
        byte[] byteArray;
        javax.crypto.SecretKey key = SESSION_KEY_MAP.get(this.mSessionKeyAlias);
        synchronized (this) {
            try {
                try {
                    checkSecurityManager(key);
                    java.io.ByteArrayOutputStream ret = new java.io.ByteArrayOutputStream();
                    int pos = 0;
                    while (pos < data.length) {
                        int ivLen = toInt(data, pos, 4);
                        this.mDecryptCipher.init(2, key, new javax.crypto.spec.GCMParameterSpec(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT, data, pos + 4, ivLen));
                        int ciLen = toInt(data, pos + 4 + ivLen, 4);
                        ret.write(this.mDecryptCipher.doFinal(data, pos + 4 + ivLen + 4, ciLen));
                        pos += ivLen + 4 + 4 + ciLen;
                    }
                    byteArray = ret.toByteArray();
                } catch (java.lang.Exception e) {
                    com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "decrypt error.", e);
                    return new byte[0];
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return byteArray;
    }

    public java.nio.ByteBuffer decrypt(java.nio.ByteBuffer data) {
        return decrypt(data, true);
    }

    public java.nio.ByteBuffer decrypt(java.nio.ByteBuffer data, boolean safe) {
        if (data == null || data.remaining() == 0) {
            return com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
        }
        javax.crypto.SecretKey key = SESSION_KEY_MAP.get(this.mSessionKeyAlias);
        synchronized (this) {
            try {
                try {
                    checkSecurityManager(key);
                    int ivLen = data.getInt();
                    byte[] ivData = com.ucar.protocol.MemUtil.tempArray(ivLen);
                    data.get(ivData, 0, ivLen);
                    this.mDecryptCipher.init(2, key, new javax.crypto.spec.GCMParameterSpec(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT, ivData, 0, ivLen));
                    int ciLen = data.getInt();
                    byte[] ciData = com.ucar.protocol.MemUtil.tempArray(ciLen);
                    data.get(ciData, 0, ciLen);
                    int outputSize = this.mDecryptCipher.getOutputSize(ciLen);
                    java.nio.ByteBuffer outputBuffer = safe ? java.nio.ByteBuffer.allocate(outputSize) : com.ucar.protocol.MemUtil.tempBuffer(outputSize);
                    if (outputBuffer != null) {
                        this.mDecryptCipher.doFinal(java.nio.ByteBuffer.wrap(ciData, 0, ciLen), outputBuffer);
                        outputBuffer.flip();
                        return outputBuffer;
                    }
                    com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "decrypt: allocate buffer error:" + outputSize);
                    return com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
                } catch (java.lang.Exception e) {
                    com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "decrypt error.", e);
                    return com.ucar.protocol.MemUtil.EMPTY_BYTE_BUFFER;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private void checkSecurityManager(javax.crypto.SecretKey key) {
        if (key == null) {
            throw new java.lang.SecurityException("no session key: " + this.mSessionKeyAlias);
        }
        if (this.mDecryptCipher == null) {
            throw new java.lang.SecurityException("encryption cipher is not created");
        }
        if (this.mRandom == null) {
            throw new java.lang.SecurityException("random generator is not created");
        }
    }
}
