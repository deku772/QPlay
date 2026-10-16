package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class MessageLiteToString {
    private static final java.lang.String BUILDER_LIST_SUFFIX = "OrBuilderList";
    private static final java.lang.String BYTES_SUFFIX = "Bytes";
    private static final java.lang.String LIST_SUFFIX = "List";
    private static final java.lang.String MAP_SUFFIX = "Map";

    MessageLiteToString() {
    }

    static java.lang.String toString(com.google.crypto.tink.shaded.protobuf.MessageLite messageLite, java.lang.String commentString) throws java.lang.SecurityException {
        java.lang.StringBuilder buffer = new java.lang.StringBuilder();
        buffer.append("# ").append(commentString);
        reflectivePrintWithIndent(messageLite, buffer, 0);
        return buffer.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void reflectivePrintWithIndent(com.google.crypto.tink.shaded.protobuf.MessageLite messageLite, java.lang.StringBuilder sb, int i) throws java.lang.SecurityException {
        java.util.HashMap map;
        int iBooleanValue;
        java.util.HashMap map2 = new java.util.HashMap();
        java.util.HashMap map3 = new java.util.HashMap();
        java.util.TreeSet<java.lang.String> treeSet = new java.util.TreeSet();
        int i2 = 0;
        for (java.lang.reflect.Method method : messageLite.getClass().getDeclaredMethods()) {
            map3.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map2.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (java.lang.String str : treeSet) {
            java.lang.String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            if (strSubstring.endsWith(LIST_SUFFIX) && !strSubstring.endsWith(BUILDER_LIST_SUFFIX) && !strSubstring.equals(LIST_SUFFIX)) {
                java.lang.String str2 = strSubstring.substring(i2, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - LIST_SUFFIX.length());
                java.lang.reflect.Method method2 = (java.lang.reflect.Method) map2.get(str);
                if (method2 != null && method2.getReturnType().equals(java.util.List.class)) {
                    printField(sb, i, camelCaseToSnakeCase(str2), com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.invokeOrDie(method2, messageLite, new java.lang.Object[i2]));
                }
            }
            if (strSubstring.endsWith(MAP_SUFFIX) && !strSubstring.equals(MAP_SUFFIX)) {
                java.lang.String str3 = strSubstring.substring(i2, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - MAP_SUFFIX.length());
                java.lang.reflect.Method method3 = (java.lang.reflect.Method) map2.get(str);
                if (method3 != null && method3.getReturnType().equals(java.util.Map.class) && !method3.isAnnotationPresent(java.lang.Deprecated.class) && java.lang.reflect.Modifier.isPublic(method3.getModifiers())) {
                    printField(sb, i, camelCaseToSnakeCase(str3), com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.invokeOrDie(method3, messageLite, new java.lang.Object[i2]));
                }
            }
            if (((java.lang.reflect.Method) map3.get("set" + strSubstring)) != null && (!strSubstring.endsWith(BYTES_SUFFIX) || !map2.containsKey("get" + strSubstring.substring(i2, strSubstring.length() - BYTES_SUFFIX.length())))) {
                java.lang.String str4 = strSubstring.substring(i2, 1).toLowerCase() + strSubstring.substring(1);
                java.lang.reflect.Method method4 = (java.lang.reflect.Method) map2.get("get" + strSubstring);
                java.lang.reflect.Method method5 = (java.lang.reflect.Method) map2.get("has" + strSubstring);
                if (method4 != null) {
                    java.lang.Object objInvokeOrDie = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.invokeOrDie(method4, messageLite, new java.lang.Object[i2]);
                    if (method5 == null) {
                        map = map2;
                        iBooleanValue = !isDefaultValue(objInvokeOrDie) ? 1 : i2;
                    } else {
                        map = map2;
                        iBooleanValue = ((java.lang.Boolean) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.invokeOrDie(method5, messageLite, new java.lang.Object[i2])).booleanValue();
                    }
                    if (iBooleanValue == 0) {
                        map2 = map;
                        i2 = 0;
                    } else {
                        printField(sb, i, camelCaseToSnakeCase(str4), objInvokeOrDie);
                        map2 = map;
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                }
            }
        }
        if (messageLite instanceof com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) {
            java.util.Iterator<java.util.Map.Entry<T, java.lang.Object>> it = ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtendableMessage) messageLite).extensions.iterator();
            while (it.hasNext()) {
                java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
                printField(sb, i, "[" + ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).getNumber() + "]", entry.getValue());
            }
        }
        if (((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) messageLite).unknownFields != null) {
            ((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) messageLite).unknownFields.printWithIndent(sb, i);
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
            return ((java.lang.Float) o).floatValue() == 0.0f;
        }
        if (o instanceof java.lang.Double) {
            return ((java.lang.Double) o).doubleValue() == 0.0d;
        }
        if (o instanceof java.lang.String) {
            return o.equals(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
        }
        if (o instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
            return o.equals(com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY);
        }
        return o instanceof com.google.crypto.tink.shaded.protobuf.MessageLite ? o == ((com.google.crypto.tink.shaded.protobuf.MessageLite) o).getDefaultInstanceForType() : (o instanceof java.lang.Enum) && ((java.lang.Enum) o).ordinal() == 0;
    }

    static final void printField(java.lang.StringBuilder buffer, int indent, java.lang.String name, java.lang.Object object) throws java.lang.SecurityException {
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
        for (int i = 0; i < indent; i++) {
            buffer.append(' ');
        }
        buffer.append(name);
        if (object instanceof java.lang.String) {
            buffer.append(": \"").append(com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeText((java.lang.String) object)).append('\"');
            return;
        }
        if (object instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
            buffer.append(": \"").append(com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeBytes((com.google.crypto.tink.shaded.protobuf.ByteString) object)).append('\"');
            return;
        }
        if (object instanceof com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) {
            buffer.append(" {");
            reflectivePrintWithIndent((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite) object, buffer, indent + 2);
            buffer.append("\n");
            for (int i2 = 0; i2 < indent; i2++) {
                buffer.append(' ');
            }
            buffer.append("}");
            return;
        }
        if (object instanceof java.util.Map.Entry) {
            buffer.append(" {");
            java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) object;
            printField(buffer, indent + 2, "key", entry.getKey());
            printField(buffer, indent + 2, "value", entry.getValue());
            buffer.append("\n");
            for (int i3 = 0; i3 < indent; i3++) {
                buffer.append(' ');
            }
            buffer.append("}");
            return;
        }
        buffer.append(": ").append(object.toString());
    }

    private static final java.lang.String camelCaseToSnakeCase(java.lang.String camelCase) {
        java.lang.StringBuilder builder = new java.lang.StringBuilder();
        for (int i = 0; i < camelCase.length(); i++) {
            char ch = camelCase.charAt(i);
            if (java.lang.Character.isUpperCase(ch)) {
                builder.append("_");
            }
            builder.append(java.lang.Character.toLowerCase(ch));
        }
        return builder.toString();
    }
}
