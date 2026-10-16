package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class UnsafeAllocator {
    public abstract <T> T newInstance(java.lang.Class<T> cls) throws java.lang.Exception;

    public static com.google.gson.internal.UnsafeAllocator create() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        try {
            java.lang.Class<?> unsafeClass = java.lang.Class.forName("sun.misc.Unsafe");
            java.lang.reflect.Field f = unsafeClass.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            final java.lang.Object unsafe = f.get(null);
            final java.lang.reflect.Method allocateInstance = unsafeClass.getMethod("allocateInstance", java.lang.Class.class);
            return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.1
                @Override // com.google.gson.internal.UnsafeAllocator
                public <T> T newInstance(java.lang.Class<T> cls) throws java.lang.Exception {
                    assertInstantiable(cls);
                    return (T) allocateInstance.invoke(unsafe, cls);
                }
            };
        } catch (java.lang.Exception e) {
            try {
                java.lang.reflect.Method getConstructorId = java.io.ObjectStreamClass.class.getDeclaredMethod("getConstructorId", java.lang.Class.class);
                getConstructorId.setAccessible(true);
                final int constructorId = ((java.lang.Integer) getConstructorId.invoke(null, java.lang.Object.class)).intValue();
                final java.lang.reflect.Method newInstance = java.io.ObjectStreamClass.class.getDeclaredMethod("newInstance", java.lang.Class.class, java.lang.Integer.TYPE);
                newInstance.setAccessible(true);
                return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.2
                    @Override // com.google.gson.internal.UnsafeAllocator
                    public <T> T newInstance(java.lang.Class<T> cls) throws java.lang.Exception {
                        assertInstantiable(cls);
                        return (T) newInstance.invoke(null, cls, java.lang.Integer.valueOf(constructorId));
                    }
                };
            } catch (java.lang.Exception e2) {
                try {
                    final java.lang.reflect.Method newInstance2 = java.io.ObjectInputStream.class.getDeclaredMethod("newInstance", java.lang.Class.class, java.lang.Class.class);
                    newInstance2.setAccessible(true);
                    return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.3
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(java.lang.Class<T> cls) throws java.lang.Exception {
                            assertInstantiable(cls);
                            return (T) newInstance2.invoke(null, cls, java.lang.Object.class);
                        }
                    };
                } catch (java.lang.Exception e3) {
                    return new com.google.gson.internal.UnsafeAllocator() { // from class: com.google.gson.internal.UnsafeAllocator.4
                        @Override // com.google.gson.internal.UnsafeAllocator
                        public <T> T newInstance(java.lang.Class<T> c) {
                            throw new java.lang.UnsupportedOperationException("Cannot allocate " + c);
                        }
                    };
                }
            }
        }
    }

    static void assertInstantiable(java.lang.Class<?> c) {
        int modifiers = c.getModifiers();
        if (java.lang.reflect.Modifier.isInterface(modifiers)) {
            throw new java.lang.UnsupportedOperationException("Interface can't be instantiated! Interface name: " + c.getName());
        }
        if (java.lang.reflect.Modifier.isAbstract(modifiers)) {
            throw new java.lang.UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + c.getName());
        }
    }
}
