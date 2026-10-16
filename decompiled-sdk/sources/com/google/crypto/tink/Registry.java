package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Registry {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.Registry.class.getName());
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyManagerContainer> keyManagerMap = new java.util.concurrent.ConcurrentHashMap();
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyDeriverContainer> keyDeriverMap = new java.util.concurrent.ConcurrentHashMap();
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Boolean> newKeyAllowedMap = new java.util.concurrent.ConcurrentHashMap();
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Catalogue<?>> catalogueMap = new java.util.concurrent.ConcurrentHashMap();
    private static final java.util.concurrent.ConcurrentMap<java.lang.Class<?>, com.google.crypto.tink.PrimitiveWrapper<?, ?>> primitiveWrapperMap = new java.util.concurrent.ConcurrentHashMap();
    private static final java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.KeyTemplate> keyTemplateMap = new java.util.concurrent.ConcurrentHashMap();

    private interface KeyDeriverContainer {
        com.google.crypto.tink.proto.KeyData deriveKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat, java.io.InputStream stream) throws java.security.GeneralSecurityException;
    }

    private interface KeyManagerContainer {
        java.lang.Class<?> getImplementingClass();

        <P> com.google.crypto.tink.KeyManager<P> getKeyManager(java.lang.Class<P> primitiveClass) throws java.security.GeneralSecurityException;

        com.google.crypto.tink.KeyManager<?> getUntypedKeyManager();

        com.google.crypto.tink.shaded.protobuf.MessageLite parseKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException, java.security.GeneralSecurityException;

        java.lang.Class<?> publicKeyManagerClassOrNull();

        java.util.Set<java.lang.Class<?>> supportedPrimitives();
    }

    private static <P> com.google.crypto.tink.Registry.KeyManagerContainer createContainerFor(final com.google.crypto.tink.KeyManager<P> keyManager) {
        return new com.google.crypto.tink.Registry.KeyManagerContainer() { // from class: com.google.crypto.tink.Registry.1
            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public <Q> com.google.crypto.tink.KeyManager<Q> getKeyManager(java.lang.Class<Q> primitiveClass) throws java.security.GeneralSecurityException {
                if (!keyManager.getPrimitiveClass().equals(primitiveClass)) {
                    throw new java.lang.InternalError("This should never be called, as we always first check supportedPrimitives.");
                }
                com.google.crypto.tink.KeyManager<Q> result = keyManager;
                return result;
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public com.google.crypto.tink.KeyManager<?> getUntypedKeyManager() {
                return keyManager;
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.lang.Class<?> getImplementingClass() {
                return keyManager.getClass();
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.util.Set<java.lang.Class<?>> supportedPrimitives() {
                return java.util.Collections.singleton(keyManager.getPrimitiveClass());
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.lang.Class<?> publicKeyManagerClassOrNull() {
                return null;
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public com.google.crypto.tink.shaded.protobuf.MessageLite parseKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException, java.security.GeneralSecurityException {
                return null;
            }
        };
    }

    private static <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> com.google.crypto.tink.Registry.KeyManagerContainer createContainerFor(final com.google.crypto.tink.KeyTypeManager<KeyProtoT> keyManager) {
        return new com.google.crypto.tink.Registry.KeyManagerContainer() { // from class: com.google.crypto.tink.Registry.2
            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public <Q> com.google.crypto.tink.KeyManager<Q> getKeyManager(java.lang.Class<Q> primitiveClass) throws java.security.GeneralSecurityException {
                try {
                    return new com.google.crypto.tink.KeyManagerImpl(keyManager, primitiveClass);
                } catch (java.lang.IllegalArgumentException e) {
                    throw new java.security.GeneralSecurityException("Primitive type not supported", e);
                }
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public com.google.crypto.tink.KeyManager<?> getUntypedKeyManager() {
                com.google.crypto.tink.KeyTypeManager keyTypeManager = keyManager;
                return new com.google.crypto.tink.KeyManagerImpl(keyTypeManager, keyTypeManager.firstSupportedPrimitiveClass());
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.lang.Class<?> getImplementingClass() {
                return keyManager.getClass();
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.util.Set<java.lang.Class<?>> supportedPrimitives() {
                return keyManager.supportedPrimitives();
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.lang.Class<?> publicKeyManagerClassOrNull() {
                return null;
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public com.google.crypto.tink.shaded.protobuf.MessageLite parseKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException, java.security.GeneralSecurityException {
                com.google.crypto.tink.shaded.protobuf.MessageLite key = keyManager.parseKey(serializedKey);
                keyManager.validateKey(key);
                return key;
            }
        };
    }

    private static <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, PublicKeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> com.google.crypto.tink.Registry.KeyManagerContainer createPrivateKeyContainerFor(final com.google.crypto.tink.PrivateKeyTypeManager<KeyProtoT, PublicKeyProtoT> privateKeyTypeManager, final com.google.crypto.tink.KeyTypeManager<PublicKeyProtoT> publicKeyTypeManager) {
        return new com.google.crypto.tink.Registry.KeyManagerContainer() { // from class: com.google.crypto.tink.Registry.3
            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public <Q> com.google.crypto.tink.KeyManager<Q> getKeyManager(java.lang.Class<Q> primitiveClass) throws java.security.GeneralSecurityException {
                try {
                    return new com.google.crypto.tink.PrivateKeyManagerImpl(privateKeyTypeManager, publicKeyTypeManager, primitiveClass);
                } catch (java.lang.IllegalArgumentException e) {
                    throw new java.security.GeneralSecurityException("Primitive type not supported", e);
                }
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public com.google.crypto.tink.KeyManager<?> getUntypedKeyManager() {
                com.google.crypto.tink.PrivateKeyTypeManager privateKeyTypeManager2 = privateKeyTypeManager;
                return new com.google.crypto.tink.PrivateKeyManagerImpl(privateKeyTypeManager2, publicKeyTypeManager, privateKeyTypeManager2.firstSupportedPrimitiveClass());
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.lang.Class<?> getImplementingClass() {
                return privateKeyTypeManager.getClass();
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.util.Set<java.lang.Class<?>> supportedPrimitives() {
                return privateKeyTypeManager.supportedPrimitives();
            }

            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public java.lang.Class<?> publicKeyManagerClassOrNull() {
                return publicKeyTypeManager.getClass();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.google.crypto.tink.shaded.protobuf.MessageLite] */
            @Override // com.google.crypto.tink.Registry.KeyManagerContainer
            public com.google.crypto.tink.shaded.protobuf.MessageLite parseKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException, java.security.GeneralSecurityException {
                ?? key = privateKeyTypeManager.parseKey(serializedKey);
                privateKeyTypeManager.validateKey(key);
                return key;
            }
        };
    }

    private static <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> com.google.crypto.tink.Registry.KeyDeriverContainer createDeriverFor(final com.google.crypto.tink.KeyTypeManager<KeyProtoT> keyManager) {
        return new com.google.crypto.tink.Registry.KeyDeriverContainer() { // from class: com.google.crypto.tink.Registry.4
            /* JADX WARN: Unknown type variable: KeyProtoT in type: com.google.crypto.tink.KeyTypeManager$KeyFactory<KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, KeyProtoT> */
            private <KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> com.google.crypto.tink.shaded.protobuf.MessageLite deriveKeyWithFactory(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat, java.io.InputStream stream, com.google.crypto.tink.KeyTypeManager.KeyFactory<KeyFormatProtoT, KeyProtoT> keyFactory) throws java.security.GeneralSecurityException {
                try {
                    com.google.crypto.tink.shaded.protobuf.MessageLite keyFormat = keyFactory.parseKeyFormat(serializedKeyFormat);
                    keyFactory.validateKeyFormat(keyFormat);
                    return (com.google.crypto.tink.shaded.protobuf.MessageLite) keyFactory.deriveKey(keyFormat, stream);
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                    throw new java.security.GeneralSecurityException("parsing key format failed in deriveKey", e);
                }
            }

            @Override // com.google.crypto.tink.Registry.KeyDeriverContainer
            public com.google.crypto.tink.proto.KeyData deriveKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat, java.io.InputStream stream) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.shaded.protobuf.MessageLite keyValue = deriveKeyWithFactory(serializedKeyFormat, stream, keyManager.keyFactory());
                return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(keyManager.getKeyType()).setValue(keyValue.toByteString()).setKeyMaterialType(keyManager.keyMaterialType()).build();
            }
        };
    }

    private static synchronized com.google.crypto.tink.Registry.KeyManagerContainer getKeyManagerContainerOrThrow(java.lang.String typeUrl) throws java.security.GeneralSecurityException {
        java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyManagerContainer> concurrentMap;
        concurrentMap = keyManagerMap;
        if (!concurrentMap.containsKey(typeUrl)) {
            throw new java.security.GeneralSecurityException("No key manager found for key type " + typeUrl);
        }
        return concurrentMap.get(typeUrl);
    }

    static synchronized void reset() {
        keyManagerMap.clear();
        keyDeriverMap.clear();
        newKeyAllowedMap.clear();
        catalogueMap.clear();
        primitiveWrapperMap.clear();
        keyTemplateMap.clear();
    }

    @java.lang.Deprecated
    public static synchronized void addCatalogue(java.lang.String catalogueName, com.google.crypto.tink.Catalogue<?> catalogue) throws java.security.GeneralSecurityException {
        if (catalogueName == null) {
            throw new java.lang.IllegalArgumentException("catalogueName must be non-null.");
        }
        if (catalogue == null) {
            throw new java.lang.IllegalArgumentException("catalogue must be non-null.");
        }
        java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Catalogue<?>> concurrentMap = catalogueMap;
        if (concurrentMap.containsKey(catalogueName.toLowerCase(java.util.Locale.US))) {
            com.google.crypto.tink.Catalogue<?> existing = concurrentMap.get(catalogueName.toLowerCase(java.util.Locale.US));
            if (!catalogue.getClass().getName().equals(existing.getClass().getName())) {
                logger.warning("Attempted overwrite of a catalogueName catalogue for name " + catalogueName);
                throw new java.security.GeneralSecurityException("catalogue for name " + catalogueName + " has been already registered");
            }
        }
        concurrentMap.put(catalogueName.toLowerCase(java.util.Locale.US), catalogue);
    }

    @java.lang.Deprecated
    public static com.google.crypto.tink.Catalogue<?> getCatalogue(java.lang.String catalogueName) throws java.security.GeneralSecurityException {
        if (catalogueName == null) {
            throw new java.lang.IllegalArgumentException("catalogueName must be non-null.");
        }
        com.google.crypto.tink.Catalogue<?> catalogue = catalogueMap.get(catalogueName.toLowerCase(java.util.Locale.US));
        if (catalogue == null) {
            java.lang.String error = java.lang.String.format("no catalogue found for %s. ", catalogueName);
            if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkaead")) {
                error = error + "Maybe call AeadConfig.register().";
            }
            if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkdeterministicaead")) {
                error = error + "Maybe call DeterministicAeadConfig.register().";
            } else if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkstreamingaead")) {
                error = error + "Maybe call StreamingAeadConfig.register().";
            } else if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkhybriddecrypt") || catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkhybridencrypt")) {
                error = error + "Maybe call HybridConfig.register().";
            } else if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkmac")) {
                error = error + "Maybe call MacConfig.register().";
            } else if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkpublickeysign") || catalogueName.toLowerCase(java.util.Locale.US).startsWith("tinkpublickeyverify")) {
                error = error + "Maybe call SignatureConfig.register().";
            } else if (catalogueName.toLowerCase(java.util.Locale.US).startsWith("tink")) {
                error = error + "Maybe call TinkConfig.register().";
            }
            throw new java.security.GeneralSecurityException(error);
        }
        return catalogue;
    }

    private static <T> T checkNotNull(T reference) {
        if (reference == null) {
            throw new java.lang.NullPointerException();
        }
        return reference;
    }

    public static synchronized <P> void registerKeyManager(final com.google.crypto.tink.KeyManager<P> manager) throws java.security.GeneralSecurityException {
        registerKeyManager((com.google.crypto.tink.KeyManager) manager, true);
    }

    private static synchronized <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> void ensureKeyManagerInsertable(java.lang.String typeUrl, java.lang.Class<?> implementingClass, java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<KeyFormatProtoT>> keyFormats, boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyManagerContainer> concurrentMap = keyManagerMap;
        com.google.crypto.tink.Registry.KeyManagerContainer container = concurrentMap.get(typeUrl);
        if (container != null && !container.getImplementingClass().equals(implementingClass)) {
            logger.warning("Attempted overwrite of a registered key manager for key type " + typeUrl);
            throw new java.security.GeneralSecurityException(java.lang.String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", typeUrl, container.getImplementingClass().getName(), implementingClass.getName()));
        }
        if (newKeyAllowed) {
            java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Boolean> concurrentMap2 = newKeyAllowedMap;
            if (concurrentMap2.containsKey(typeUrl) && !concurrentMap2.get(typeUrl).booleanValue()) {
                throw new java.security.GeneralSecurityException("New keys are already disallowed for key type " + typeUrl);
            }
        }
        if (newKeyAllowed) {
            if (concurrentMap.containsKey(typeUrl)) {
                for (java.util.Map.Entry<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<KeyFormatProtoT>> entry : keyFormats.entrySet()) {
                    if (!keyTemplateMap.containsKey(entry.getKey())) {
                        throw new java.security.GeneralSecurityException("Attempted to register a new key template " + entry.getKey() + " from an existing key manager of type " + typeUrl);
                    }
                }
            } else {
                for (java.util.Map.Entry<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<KeyFormatProtoT>> entry2 : keyFormats.entrySet()) {
                    if (keyTemplateMap.containsKey(entry2.getKey())) {
                        throw new java.security.GeneralSecurityException("Attempted overwrite of a registered key template " + entry2.getKey());
                    }
                }
            }
        }
    }

    public static synchronized <P> void registerKeyManager(final com.google.crypto.tink.KeyManager<P> manager, boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        if (manager == null) {
            throw new java.lang.IllegalArgumentException("key manager must be non-null.");
        }
        java.lang.String typeUrl = manager.getKeyType();
        ensureKeyManagerInsertable(typeUrl, manager.getClass(), java.util.Collections.emptyMap(), newKeyAllowed);
        keyManagerMap.putIfAbsent(typeUrl, createContainerFor(manager));
        newKeyAllowedMap.put(typeUrl, java.lang.Boolean.valueOf(newKeyAllowed));
    }

    public static synchronized <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> void registerKeyManager(final com.google.crypto.tink.KeyTypeManager<KeyProtoT> manager, boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        if (manager == null) {
            throw new java.lang.IllegalArgumentException("key manager must be non-null.");
        }
        java.lang.String typeUrl = manager.getKeyType();
        ensureKeyManagerInsertable(typeUrl, manager.getClass(), newKeyAllowed ? manager.keyFactory().keyFormats() : java.util.Collections.emptyMap(), newKeyAllowed);
        java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyManagerContainer> concurrentMap = keyManagerMap;
        if (!concurrentMap.containsKey(typeUrl)) {
            concurrentMap.put(typeUrl, createContainerFor(manager));
            keyDeriverMap.put(typeUrl, createDeriverFor(manager));
            if (newKeyAllowed) {
                registerKeyTemplates(typeUrl, manager.keyFactory().keyFormats());
            }
        }
        newKeyAllowedMap.put(typeUrl, java.lang.Boolean.valueOf(newKeyAllowed));
    }

    public static synchronized <KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, PublicKeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> void registerAsymmetricKeyManagers(final com.google.crypto.tink.PrivateKeyTypeManager<KeyProtoT, PublicKeyProtoT> privateKeyTypeManager, final com.google.crypto.tink.KeyTypeManager<PublicKeyProtoT> publicKeyTypeManager, boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        java.lang.Class<?> existingPublicKeyManagerClass;
        if (privateKeyTypeManager == null || publicKeyTypeManager == null) {
            throw new java.lang.IllegalArgumentException("given key managers must be non-null.");
        }
        java.lang.String privateTypeUrl = privateKeyTypeManager.getKeyType();
        java.lang.String publicTypeUrl = publicKeyTypeManager.getKeyType();
        ensureKeyManagerInsertable(privateTypeUrl, privateKeyTypeManager.getClass(), newKeyAllowed ? privateKeyTypeManager.keyFactory().keyFormats() : java.util.Collections.emptyMap(), newKeyAllowed);
        ensureKeyManagerInsertable(publicTypeUrl, publicKeyTypeManager.getClass(), java.util.Collections.emptyMap(), false);
        if (privateTypeUrl.equals(publicTypeUrl)) {
            throw new java.security.GeneralSecurityException("Private and public key type must be different.");
        }
        java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyManagerContainer> concurrentMap = keyManagerMap;
        if (concurrentMap.containsKey(privateTypeUrl) && (existingPublicKeyManagerClass = concurrentMap.get(privateTypeUrl).publicKeyManagerClassOrNull()) != null && !existingPublicKeyManagerClass.getName().equals(publicKeyTypeManager.getClass().getName())) {
            logger.warning("Attempted overwrite of a registered key manager for key type " + privateTypeUrl + " with inconsistent public key type " + publicTypeUrl);
            throw new java.security.GeneralSecurityException(java.lang.String.format("public key manager corresponding to %s is already registered with %s, cannot be re-registered with %s", privateKeyTypeManager.getClass().getName(), existingPublicKeyManagerClass.getName(), publicKeyTypeManager.getClass().getName()));
        }
        if (!concurrentMap.containsKey(privateTypeUrl) || concurrentMap.get(privateTypeUrl).publicKeyManagerClassOrNull() == null) {
            concurrentMap.put(privateTypeUrl, createPrivateKeyContainerFor(privateKeyTypeManager, publicKeyTypeManager));
            keyDeriverMap.put(privateTypeUrl, createDeriverFor(privateKeyTypeManager));
            if (newKeyAllowed) {
                registerKeyTemplates(privateKeyTypeManager.getKeyType(), privateKeyTypeManager.keyFactory().keyFormats());
            }
        }
        java.util.concurrent.ConcurrentMap<java.lang.String, java.lang.Boolean> concurrentMap2 = newKeyAllowedMap;
        concurrentMap2.put(privateTypeUrl, java.lang.Boolean.valueOf(newKeyAllowed));
        if (!concurrentMap.containsKey(publicTypeUrl)) {
            concurrentMap.put(publicTypeUrl, createContainerFor(publicKeyTypeManager));
        }
        concurrentMap2.put(publicTypeUrl, false);
    }

    private static <KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> void registerKeyTemplates(java.lang.String typeUrl, java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<KeyFormatProtoT>> keyFormats) {
        for (java.util.Map.Entry<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<KeyFormatProtoT>> entry : keyFormats.entrySet()) {
            keyTemplateMap.put(entry.getKey(), com.google.crypto.tink.KeyTemplate.create(typeUrl, entry.getValue().keyFormat.toByteArray(), entry.getValue().outputPrefixType));
        }
    }

    @java.lang.Deprecated
    public static synchronized <P> void registerKeyManager(java.lang.String typeUrl, final com.google.crypto.tink.KeyManager<P> manager) throws java.security.GeneralSecurityException {
        registerKeyManager(typeUrl, manager, true);
    }

    @java.lang.Deprecated
    public static synchronized <P> void registerKeyManager(java.lang.String typeUrl, final com.google.crypto.tink.KeyManager<P> manager, boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        try {
            if (manager == null) {
                throw new java.lang.IllegalArgumentException("key manager must be non-null.");
            }
            if (!typeUrl.equals(manager.getKeyType())) {
                throw new java.security.GeneralSecurityException("Manager does not support key type " + typeUrl + ".");
            }
            registerKeyManager(manager, newKeyAllowed);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public static synchronized <B, P> void registerPrimitiveWrapper(final com.google.crypto.tink.PrimitiveWrapper<B, P> wrapper) throws java.security.GeneralSecurityException {
        if (wrapper == null) {
            throw new java.lang.IllegalArgumentException("wrapper must be non-null");
        }
        java.lang.Class<P> classObject = wrapper.getPrimitiveClass();
        java.util.concurrent.ConcurrentMap<java.lang.Class<?>, com.google.crypto.tink.PrimitiveWrapper<?, ?>> concurrentMap = primitiveWrapperMap;
        if (concurrentMap.containsKey(classObject)) {
            com.google.crypto.tink.PrimitiveWrapper<?, ?> primitiveWrapper = concurrentMap.get(classObject);
            if (!wrapper.getClass().getName().equals(primitiveWrapper.getClass().getName())) {
                logger.warning("Attempted overwrite of a registered PrimitiveWrapper for type " + classObject);
                throw new java.security.GeneralSecurityException(java.lang.String.format("PrimitiveWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", classObject.getName(), primitiveWrapper.getClass().getName(), wrapper.getClass().getName()));
            }
        }
        concurrentMap.put(classObject, wrapper);
    }

    @java.lang.Deprecated
    public static <P> com.google.crypto.tink.KeyManager<P> getKeyManager(java.lang.String typeUrl) throws java.security.GeneralSecurityException {
        return getKeyManagerInternal(typeUrl, null);
    }

    public static com.google.crypto.tink.KeyManager<?> getUntypedKeyManager(java.lang.String typeUrl) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.KeyManagerContainer container = getKeyManagerContainerOrThrow(typeUrl);
        return container.getUntypedKeyManager();
    }

    public static <P> com.google.crypto.tink.KeyManager<P> getKeyManager(java.lang.String typeUrl, java.lang.Class<P> primitiveClass) throws java.security.GeneralSecurityException {
        return getKeyManagerInternal(typeUrl, (java.lang.Class) checkNotNull(primitiveClass));
    }

    private static java.lang.String toCommaSeparatedString(java.util.Set<java.lang.Class<?>> setOfClasses) {
        java.lang.StringBuilder b = new java.lang.StringBuilder();
        boolean first = true;
        for (java.lang.Class<?> clazz : setOfClasses) {
            if (!first) {
                b.append(", ");
            }
            b.append(clazz.getCanonicalName());
            first = false;
        }
        return b.toString();
    }

    private static <P> com.google.crypto.tink.KeyManager<P> getKeyManagerInternal(java.lang.String str, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.KeyManagerContainer keyManagerContainerOrThrow = getKeyManagerContainerOrThrow(str);
        if (cls == null) {
            return (com.google.crypto.tink.KeyManager<P>) keyManagerContainerOrThrow.getUntypedKeyManager();
        }
        if (keyManagerContainerOrThrow.supportedPrimitives().contains(cls)) {
            return keyManagerContainerOrThrow.getKeyManager(cls);
        }
        throw new java.security.GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + keyManagerContainerOrThrow.getImplementingClass() + ", supported primitives: " + toCommaSeparatedString(keyManagerContainerOrThrow.supportedPrimitives()));
    }

    public static synchronized com.google.crypto.tink.proto.KeyData newKeyData(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyManager<?> manager;
        manager = getUntypedKeyManager(keyTemplate.getTypeUrl());
        if (newKeyAllowedMap.get(keyTemplate.getTypeUrl()).booleanValue()) {
        } else {
            throw new java.security.GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate.getTypeUrl());
        }
        return manager.newKeyData(keyTemplate.getValue());
    }

    public static synchronized com.google.crypto.tink.proto.KeyData newKeyData(com.google.crypto.tink.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        return newKeyData(keyTemplate.getProto());
    }

    public static synchronized com.google.crypto.tink.shaded.protobuf.MessageLite newKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyManager<?> manager;
        manager = getUntypedKeyManager(keyTemplate.getTypeUrl());
        if (newKeyAllowedMap.get(keyTemplate.getTypeUrl()).booleanValue()) {
        } else {
            throw new java.security.GeneralSecurityException("newKey-operation not permitted for key type " + keyTemplate.getTypeUrl());
        }
        return manager.newKey(keyTemplate.getValue());
    }

    public static synchronized com.google.crypto.tink.shaded.protobuf.MessageLite newKey(java.lang.String typeUrl, com.google.crypto.tink.shaded.protobuf.MessageLite format) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyManager<?> manager;
        manager = getKeyManager(typeUrl);
        if (newKeyAllowedMap.get(typeUrl).booleanValue()) {
        } else {
            throw new java.security.GeneralSecurityException("newKey-operation not permitted for key type " + typeUrl);
        }
        return manager.newKey(format);
    }

    static synchronized com.google.crypto.tink.proto.KeyData deriveKey(com.google.crypto.tink.proto.KeyTemplate keyTemplate, java.io.InputStream randomStream) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.KeyDeriverContainer deriver;
        java.lang.String typeUrl = keyTemplate.getTypeUrl();
        java.util.concurrent.ConcurrentMap<java.lang.String, com.google.crypto.tink.Registry.KeyDeriverContainer> concurrentMap = keyDeriverMap;
        if (!concurrentMap.containsKey(typeUrl)) {
            throw new java.security.GeneralSecurityException("No keymanager registered or key manager cannot derive keys for " + typeUrl);
        }
        deriver = concurrentMap.get(typeUrl);
        return deriver.deriveKey(keyTemplate.getValue(), randomStream);
    }

    public static com.google.crypto.tink.proto.KeyData getPublicKeyData(java.lang.String typeUrl, com.google.crypto.tink.shaded.protobuf.ByteString serializedPrivateKey) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyManager<?> manager = getKeyManager(typeUrl);
        if (!(manager instanceof com.google.crypto.tink.PrivateKeyManager)) {
            throw new java.security.GeneralSecurityException("manager for key type " + typeUrl + " is not a PrivateKeyManager");
        }
        return ((com.google.crypto.tink.PrivateKeyManager) manager).getPublicKeyData(serializedPrivateKey);
    }

    @java.lang.Deprecated
    public static <P> P getPrimitive(java.lang.String str, com.google.crypto.tink.shaded.protobuf.MessageLite messageLite) throws java.security.GeneralSecurityException {
        return (P) getPrimitiveInternal(str, messageLite, (java.lang.Class) null);
    }

    public static <P> P getPrimitive(java.lang.String str, com.google.crypto.tink.shaded.protobuf.MessageLite messageLite, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        return (P) getPrimitiveInternal(str, messageLite, (java.lang.Class) checkNotNull(cls));
    }

    private static <P> P getPrimitiveInternal(java.lang.String typeUrl, com.google.crypto.tink.shaded.protobuf.MessageLite key, java.lang.Class<P> primitiveClass) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyManager<P> manager = getKeyManagerInternal(typeUrl, primitiveClass);
        return manager.getPrimitive(key);
    }

    @java.lang.Deprecated
    public static <P> P getPrimitive(java.lang.String str, com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws java.security.GeneralSecurityException {
        return (P) getPrimitiveInternal(str, byteString, (java.lang.Class) null);
    }

    public static <P> P getPrimitive(java.lang.String str, com.google.crypto.tink.shaded.protobuf.ByteString byteString, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        return (P) getPrimitiveInternal(str, byteString, (java.lang.Class) checkNotNull(cls));
    }

    private static <P> P getPrimitiveInternal(java.lang.String typeUrl, com.google.crypto.tink.shaded.protobuf.ByteString serializedKey, java.lang.Class<P> primitiveClass) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyManager<P> manager = getKeyManagerInternal(typeUrl, primitiveClass);
        return manager.getPrimitive(serializedKey);
    }

    @java.lang.Deprecated
    public static <P> P getPrimitive(java.lang.String str, byte[] bArr) throws java.security.GeneralSecurityException {
        return (P) getPrimitive(str, com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(bArr));
    }

    public static <P> P getPrimitive(java.lang.String str, byte[] bArr, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        return (P) getPrimitive(str, com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(bArr), cls);
    }

    @java.lang.Deprecated
    public static <P> P getPrimitive(com.google.crypto.tink.proto.KeyData keyData) throws java.security.GeneralSecurityException {
        return (P) getPrimitive(keyData.getTypeUrl(), keyData.getValue());
    }

    public static <P> P getPrimitive(com.google.crypto.tink.proto.KeyData keyData, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        return (P) getPrimitive(keyData.getTypeUrl(), keyData.getValue(), cls);
    }

    public static <B, P> P wrap(com.google.crypto.tink.PrimitiveSet<B> primitiveSet, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.PrimitiveWrapper<?, ?> primitiveWrapper = primitiveWrapperMap.get(cls);
        if (primitiveWrapper == null) {
            throw new java.security.GeneralSecurityException("No wrapper found for " + primitiveSet.getPrimitiveClass().getName());
        }
        if (!primitiveWrapper.getInputPrimitiveClass().equals(primitiveSet.getPrimitiveClass())) {
            throw new java.security.GeneralSecurityException("Wrong input primitive class, expected " + primitiveWrapper.getInputPrimitiveClass() + ", got " + primitiveSet.getPrimitiveClass());
        }
        return (P) primitiveWrapper.wrap(primitiveSet);
    }

    public static <P> P wrap(com.google.crypto.tink.PrimitiveSet<P> primitiveSet) throws java.security.GeneralSecurityException {
        return (P) wrap(primitiveSet, primitiveSet.getPrimitiveClass());
    }

    public static synchronized java.util.List<java.lang.String> keyTemplates() {
        java.util.List<java.lang.String> results;
        results = new java.util.ArrayList<>();
        for (java.lang.String name : keyTemplateMap.keySet()) {
            results.add(name);
        }
        return java.util.Collections.unmodifiableList(results);
    }

    static synchronized java.util.Map<java.lang.String, com.google.crypto.tink.KeyTemplate> keyTemplateMap() {
        return java.util.Collections.unmodifiableMap(keyTemplateMap);
    }

    public static java.lang.Class<?> getInputPrimitive(java.lang.Class<?> wrappedPrimitive) {
        com.google.crypto.tink.PrimitiveWrapper<?, ?> wrapper = primitiveWrapperMap.get(wrappedPrimitive);
        if (wrapper == null) {
            return null;
        }
        return wrapper.getInputPrimitiveClass();
    }

    static com.google.crypto.tink.shaded.protobuf.MessageLite parseKeyData(com.google.crypto.tink.proto.KeyData keyData) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException, java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.KeyManagerContainer container = getKeyManagerContainerOrThrow(keyData.getTypeUrl());
        return container.parseKey(keyData.getValue());
    }

    private Registry() {
    }
}
