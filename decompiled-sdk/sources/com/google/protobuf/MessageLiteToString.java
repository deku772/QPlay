package com.google.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class MessageLiteToString {
    private static final java.lang.String BUILDER_LIST_SUFFIX = "OrBuilderList";
    private static final java.lang.String BYTES_SUFFIX = "Bytes";
    private static final char[] INDENT_BUFFER;
    private static final java.lang.String LIST_SUFFIX = "List";
    private static final java.lang.String MAP_SUFFIX = "Map";

    static {
        char[] cArr = new char[80];
        INDENT_BUFFER = cArr;
        java.util.Arrays.fill(cArr, ' ');
    }

    private MessageLiteToString() {
    }

    static java.lang.String toString(com.google.protobuf.MessageLite messageLite, java.lang.String commentString) throws java.lang.SecurityException {
        java.lang.StringBuilder buffer = new java.lang.StringBuilder();
        buffer.append("# ").append(commentString);
        reflectivePrintWithIndent(messageLite, buffer, 0);
        return buffer.toString();
    }

    private static void reflectivePrintWithIndent(com.google.protobuf.MessageLite messageLite, java.lang.StringBuilder buffer, int indent) throws java.lang.SecurityException {
        int i;
        java.util.Set<java.lang.String> setters;
        boolean hasValue;
        java.lang.reflect.Method mapMethod;
        java.lang.reflect.Method listMethod;
        java.util.Set<java.lang.String> setters2 = new java.util.HashSet<>();
        java.util.Map<java.lang.String, java.lang.reflect.Method> hazzers = new java.util.HashMap<>();
        java.util.Map<java.lang.String, java.lang.reflect.Method> getters = new java.util.TreeMap<>();
        java.lang.reflect.Method[] declaredMethods = messageLite.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i2 = 0;
        while (true) {
            i = 3;
            if (i2 >= length) {
                break;
            }
            java.lang.reflect.Method method = declaredMethods[i2];
            if (!java.lang.reflect.Modifier.isStatic(method.getModifiers()) && method.getName().length() >= 3) {
                if (method.getName().startsWith("set")) {
                    setters2.add(method.getName());
                } else if (java.lang.reflect.Modifier.isPublic(method.getModifiers()) && method.getParameterTypes().length == 0) {
                    if (method.getName().startsWith("has")) {
                        hazzers.put(method.getName(), method);
                    } else if (method.getName().startsWith("get")) {
                        getters.put(method.getName(), method);
                    }
                }
            }
            i2++;
        }
        for (java.util.Map.Entry<java.lang.String, java.lang.reflect.Method> getter : getters.entrySet()) {
            java.lang.String suffix = getter.getKey().substring(i);
            if (suffix.endsWith(LIST_SUFFIX) && !suffix.endsWith(BUILDER_LIST_SUFFIX) && !suffix.equals(LIST_SUFFIX) && (listMethod = getter.getValue()) != null && listMethod.getReturnType().equals(java.util.List.class)) {
                printField(buffer, indent, suffix.substring(0, suffix.length() - LIST_SUFFIX.length()), com.google.protobuf.GeneratedMessageLite.invokeOrDie(listMethod, messageLite, new java.lang.Object[0]));
                i = 3;
            } else if (suffix.endsWith(MAP_SUFFIX) && !suffix.equals(MAP_SUFFIX) && (mapMethod = getter.getValue()) != null && mapMethod.getReturnType().equals(java.util.Map.class) && !mapMethod.isAnnotationPresent(java.lang.Deprecated.class) && java.lang.reflect.Modifier.isPublic(mapMethod.getModifiers())) {
                printField(buffer, indent, suffix.substring(0, suffix.length() - MAP_SUFFIX.length()), com.google.protobuf.GeneratedMessageLite.invokeOrDie(mapMethod, messageLite, new java.lang.Object[0]));
                i = 3;
            } else if (!setters2.contains("set" + suffix)) {
                i = 3;
            } else if (suffix.endsWith(BYTES_SUFFIX) && getters.containsKey("get" + suffix.substring(0, suffix.length() - BYTES_SUFFIX.length()))) {
                i = 3;
            } else {
                java.lang.reflect.Method getMethod = getter.getValue();
                java.lang.reflect.Method hasMethod = hazzers.get("has" + suffix);
                if (getMethod != null) {
                    java.lang.Object value = com.google.protobuf.GeneratedMessageLite.invokeOrDie(getMethod, messageLite, new java.lang.Object[0]);
                    if (hasMethod == null) {
                        if (isDefaultValue(value)) {
                            setters = setters2;
                            hasValue = false;
                        } else {
                            setters = setters2;
                            hasValue = true;
                        }
                    } else {
                        setters = setters2;
                        hasValue = ((java.lang.Boolean) com.google.protobuf.GeneratedMessageLite.invokeOrDie(hasMethod, messageLite, new java.lang.Object[0])).booleanValue();
                    }
                    if (!hasValue) {
                        setters2 = setters;
                        i = 3;
                    } else {
                        printField(buffer, indent, suffix, value);
                        setters2 = setters;
                        i = 3;
                    }
                } else {
                    i = 3;
                }
            }
        }
        if (messageLite instanceof com.google.protobuf.GeneratedMessageLite.ExtendableMessage) {
            java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = ((com.google.protobuf.GeneratedMessageLite.ExtendableMessage) messageLite).extensions.iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<com.google.protobuf.GeneratedMessageLite.ExtensionDescriptor, java.lang.Object> entry = (java.util.Map.Entry) it.next();
                printField(buffer, indent, "[" + entry.getKey().getNumber() + "]", entry.getValue());
            }
        }
        if (((com.google.protobuf.GeneratedMessageLite) messageLite).unknownFields != null) {
            ((com.google.protobuf.GeneratedMessageLite) messageLite).unknownFields.printWithIndent(buffer, indent);
        }
    }

    private static boolean isDefaultValue(java.lang.Object o) {
        if (o instanceof java.lang.Boolean) {
            return !((java.lang.Boolean) o).booleanValue();
        }
        if (o instanceof java.lang.Integer) {
            return ((java.lang.Integer) o).intValue() == 0;
        }
        if (o instanceof java.lang.Float) {
            return java.lang.Float.floatToRawIntBits(((java.lang.Float) o).floatValue()) == 0;
        }
        if (o instanceof java.lang.Double) {
            return java.lang.Double.doubleToRawLongBits(((java.lang.Double) o).doubleValue()) == 0;
        }
        if (o instanceof java.lang.String) {
            return o.equals(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
        }
        if (o instanceof com.google.protobuf.ByteString) {
            return o.equals(com.google.protobuf.ByteString.EMPTY);
        }
        return o instanceof com.google.protobuf.MessageLite ? o == ((com.google.protobuf.MessageLite) o).getDefaultInstanceForType() : (o instanceof java.lang.Enum) && ((java.lang.Enum) o).ordinal() == 0;
    }

    static void printField(java.lang.StringBuilder buffer, int indent, java.lang.String name, java.lang.Object object) throws java.lang.SecurityException {
        if (object instanceof java.util.List) {
            java.util.List<?> list = (java.util.List) object;
            java.util.Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                printField(buffer, indent, name, it.next());
            }
            return;
        }
        if (object instanceof java.util.Map) {
            java.util.Map<?, ?> map = (java.util.Map) object;
            java.util.Iterator<java.util.Map.Entry<?, ?>> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                printField(buffer, indent, name, it2.next());
            }
            return;
        }
        buffer.append('\n');
        indent(indent, buffer);
        buffer.append(pascalCaseToSnakeCase(name));
        if (object instanceof java.lang.String) {
            buffer.append(": \"").append(com.google.protobuf.TextFormatEscaper.escapeText((java.lang.String) object)).append('\"');
            return;
        }
        if (object instanceof com.google.protobuf.ByteString) {
            buffer.append(": \"").append(com.google.protobuf.TextFormatEscaper.escapeBytes((com.google.protobuf.ByteString) object)).append('\"');
            return;
        }
        if (object instanceof com.google.protobuf.GeneratedMessageLite) {
            buffer.append(" {");
            reflectivePrintWithIndent((com.google.protobuf.GeneratedMessageLite) object, buffer, indent + 2);
            buffer.append("\n");
            indent(indent, buffer);
            buffer.append("}");
            return;
        }
        if (object instanceof java.util.Map.Entry) {
            buffer.append(" {");
            java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) object;
            printField(buffer, indent + 2, "key", entry.getKey());
            printField(buffer, indent + 2, "value", entry.getValue());
            buffer.append("\n");
            indent(indent, buffer);
            buffer.append("}");
            return;
        }
        buffer.append(": ").append(object);
    }

    private static void indent(int indent, java.lang.StringBuilder buffer) {
        while (indent > 0) {
            int partialIndent = indent;
            char[] cArr = INDENT_BUFFER;
            if (partialIndent > cArr.length) {
                partialIndent = cArr.length;
            }
            buffer.append(cArr, 0, partialIndent);
            indent -= partialIndent;
        }
    }

    private static java.lang.String pascalCaseToSnakeCase(java.lang.String pascalCase) {
        if (pascalCase.isEmpty()) {
            return pascalCase;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder();
        builder.append(java.lang.Character.toLowerCase(pascalCase.charAt(0)));
        for (int i = 1; i < pascalCase.length(); i++) {
            char ch = pascalCase.charAt(i);
            if (java.lang.Character.isUpperCase(ch)) {
                builder.append("_");
            }
            builder.append(java.lang.Character.toLowerCase(ch));
        }
        return builder.toString();
    }
}
