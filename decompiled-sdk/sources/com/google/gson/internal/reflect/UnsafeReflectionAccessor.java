package com.google.gson.internal.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class UnsafeReflectionAccessor extends com.google.gson.internal.reflect.ReflectionAccessor {
    private static java.lang.Class unsafeClass;
    private final java.lang.Object theUnsafe = getUnsafeInstance();
    private final java.lang.reflect.Field overrideField = getOverrideField();

    UnsafeReflectionAccessor() {
    }

    @Override // com.google.gson.internal.reflect.ReflectionAccessor
    public void makeAccessible(java.lang.reflect.AccessibleObject ao) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        boolean success = makeAccessibleWithUnsafe(ao);
        if (!success) {
            try {
                ao.setAccessible(true);
            } catch (java.lang.SecurityException e) {
                throw new com.google.gson.JsonIOException("Gson couldn't modify fields for " + ao + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    boolean makeAccessibleWithUnsafe(java.lang.reflect.AccessibleObject ao) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.theUnsafe != null && this.overrideField != null) {
            try {
                java.lang.reflect.Method method = unsafeClass.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                long overrideOffset = ((java.lang.Long) method.invoke(this.theUnsafe, this.overrideField)).longValue();
                java.lang.reflect.Method putBooleanMethod = unsafeClass.getMethod("putBoolean", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Boolean.TYPE);
                putBooleanMethod.invoke(this.theUnsafe, ao, java.lang.Long.valueOf(overrideOffset), true);
                return true;
            } catch (java.lang.Exception e) {
            }
        }
        return false;
    }

    private static java.lang.Object getUnsafeInstance() throws java.lang.NoSuchFieldException, java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> cls = java.lang.Class.forName("sun.misc.Unsafe");
            unsafeClass = cls;
            java.lang.reflect.Field unsafeField = cls.getDeclaredField("theUnsafe");
            unsafeField.setAccessible(true);
            return unsafeField.get(null);
        } catch (java.lang.Exception e) {
            return null;
        }
    }

    private static java.lang.reflect.Field getOverrideField() {
        try {
            return java.lang.reflect.AccessibleObject.class.getDeclaredField("override");
        } catch (java.lang.NoSuchFieldException e) {
            return null;
        }
    }
}
