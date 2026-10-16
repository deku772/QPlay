package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Excluder implements com.google.gson.TypeAdapterFactory, java.lang.Cloneable {
    public static final com.google.gson.internal.Excluder DEFAULT = new com.google.gson.internal.Excluder();
    private static final double IGNORE_VERSIONS = -1.0d;
    private boolean requireExpose;
    private double version = IGNORE_VERSIONS;
    private int modifiers = 136;
    private boolean serializeInnerClasses = true;
    private java.util.List<com.google.gson.ExclusionStrategy> serializationStrategies = java.util.Collections.emptyList();
    private java.util.List<com.google.gson.ExclusionStrategy> deserializationStrategies = java.util.Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public com.google.gson.internal.Excluder m3clone() {
        try {
            return (com.google.gson.internal.Excluder) super.clone();
        } catch (java.lang.CloneNotSupportedException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    public com.google.gson.internal.Excluder withVersion(double ignoreVersionsAfter) {
        com.google.gson.internal.Excluder result = m3clone();
        result.version = ignoreVersionsAfter;
        return result;
    }

    public com.google.gson.internal.Excluder withModifiers(int... modifiers) {
        com.google.gson.internal.Excluder result = m3clone();
        result.modifiers = 0;
        for (int modifier : modifiers) {
            result.modifiers |= modifier;
        }
        return result;
    }

    public com.google.gson.internal.Excluder disableInnerClassSerialization() {
        com.google.gson.internal.Excluder result = m3clone();
        result.serializeInnerClasses = false;
        return result;
    }

    public com.google.gson.internal.Excluder excludeFieldsWithoutExposeAnnotation() {
        com.google.gson.internal.Excluder result = m3clone();
        result.requireExpose = true;
        return result;
    }

    public com.google.gson.internal.Excluder withExclusionStrategy(com.google.gson.ExclusionStrategy exclusionStrategy, boolean serialization, boolean deserialization) {
        com.google.gson.internal.Excluder result = m3clone();
        if (serialization) {
            java.util.ArrayList arrayList = new java.util.ArrayList(this.serializationStrategies);
            result.serializationStrategies = arrayList;
            arrayList.add(exclusionStrategy);
        }
        if (deserialization) {
            java.util.ArrayList arrayList2 = new java.util.ArrayList(this.deserializationStrategies);
            result.deserializationStrategies = arrayList2;
            arrayList2.add(exclusionStrategy);
        }
        return result;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(final com.google.gson.Gson gson, final com.google.gson.reflect.TypeToken<T> type) {
        java.lang.Class<?> rawType = type.getRawType();
        boolean excludeClass = excludeClassChecks(rawType);
        boolean skipSerialize = excludeClass || excludeClassInStrategy(rawType, true);
        boolean skipDeserialize = excludeClass || excludeClassInStrategy(rawType, false);
        if (!skipSerialize && !skipDeserialize) {
            return null;
        }
        final boolean z = skipDeserialize;
        final boolean z2 = skipSerialize;
        return new com.google.gson.TypeAdapter<T>() { // from class: com.google.gson.internal.Excluder.1
            private com.google.gson.TypeAdapter<T> delegate;

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public T read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (z) {
                    in.skipValue();
                    return null;
                }
                return delegate().read2(in);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, T value) throws java.io.IOException {
                if (z2) {
                    out.nullValue();
                } else {
                    delegate().write(out, value);
                }
            }

            private com.google.gson.TypeAdapter<T> delegate() {
                com.google.gson.TypeAdapter<T> d = this.delegate;
                if (d != null) {
                    return d;
                }
                com.google.gson.TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(com.google.gson.internal.Excluder.this, type);
                this.delegate = delegateAdapter;
                return delegateAdapter;
            }
        };
    }

    public boolean excludeField(java.lang.reflect.Field field, boolean serialize) {
        com.google.gson.annotations.Expose annotation;
        if ((this.modifiers & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.version != IGNORE_VERSIONS && !isValidVersion((com.google.gson.annotations.Since) field.getAnnotation(com.google.gson.annotations.Since.class), (com.google.gson.annotations.Until) field.getAnnotation(com.google.gson.annotations.Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.requireExpose && ((annotation = (com.google.gson.annotations.Expose) field.getAnnotation(com.google.gson.annotations.Expose.class)) == null || (!serialize ? annotation.deserialize() : annotation.serialize()))) {
            return true;
        }
        if ((!this.serializeInnerClasses && isInnerClass(field.getType())) || isAnonymousOrLocal(field.getType())) {
            return true;
        }
        java.util.List<com.google.gson.ExclusionStrategy> list = serialize ? this.serializationStrategies : this.deserializationStrategies;
        if (!list.isEmpty()) {
            com.google.gson.FieldAttributes fieldAttributes = new com.google.gson.FieldAttributes(field);
            for (com.google.gson.ExclusionStrategy exclusionStrategy : list) {
                if (exclusionStrategy.shouldSkipField(fieldAttributes)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean excludeClassChecks(java.lang.Class<?> clazz) {
        if (this.version == IGNORE_VERSIONS || isValidVersion((com.google.gson.annotations.Since) clazz.getAnnotation(com.google.gson.annotations.Since.class), (com.google.gson.annotations.Until) clazz.getAnnotation(com.google.gson.annotations.Until.class))) {
            return (!this.serializeInnerClasses && isInnerClass(clazz)) || isAnonymousOrLocal(clazz);
        }
        return true;
    }

    public boolean excludeClass(java.lang.Class<?> clazz, boolean serialize) {
        return excludeClassChecks(clazz) || excludeClassInStrategy(clazz, serialize);
    }

    private boolean excludeClassInStrategy(java.lang.Class<?> clazz, boolean serialize) {
        java.util.List<com.google.gson.ExclusionStrategy> list = serialize ? this.serializationStrategies : this.deserializationStrategies;
        for (com.google.gson.ExclusionStrategy exclusionStrategy : list) {
            if (exclusionStrategy.shouldSkipClass(clazz)) {
                return true;
            }
        }
        return false;
    }

    private boolean isAnonymousOrLocal(java.lang.Class<?> clazz) {
        return !java.lang.Enum.class.isAssignableFrom(clazz) && (clazz.isAnonymousClass() || clazz.isLocalClass());
    }

    private boolean isInnerClass(java.lang.Class<?> clazz) {
        return clazz.isMemberClass() && !isStatic(clazz);
    }

    private boolean isStatic(java.lang.Class<?> clazz) {
        return (clazz.getModifiers() & 8) != 0;
    }

    private boolean isValidVersion(com.google.gson.annotations.Since since, com.google.gson.annotations.Until until) {
        return isValidSince(since) && isValidUntil(until);
    }

    private boolean isValidSince(com.google.gson.annotations.Since annotation) {
        if (annotation != null) {
            double annotationVersion = annotation.value();
            if (annotationVersion > this.version) {
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean isValidUntil(com.google.gson.annotations.Until annotation) {
        if (annotation != null) {
            double annotationVersion = annotation.value();
            if (annotationVersion <= this.version) {
                return false;
            }
            return true;
        }
        return true;
    }
}
