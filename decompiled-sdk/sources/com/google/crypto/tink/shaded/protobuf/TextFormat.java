package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TextFormat {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.shaded.protobuf.TextFormat.class.getName());
    private static final com.google.crypto.tink.shaded.protobuf.TextFormat.Parser PARSER = com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.newBuilder().build();

    private TextFormat() {
    }

    @java.lang.Deprecated
    public static void print(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final java.lang.Appendable output) throws java.io.IOException {
        printer().print(message, output);
    }

    @java.lang.Deprecated
    public static void print(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields, final java.lang.Appendable output) throws java.io.IOException {
        printer().print(fields, output);
    }

    @java.lang.Deprecated
    public static void printUnicode(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final java.lang.Appendable output) throws java.io.IOException {
        printer().escapingNonAscii(false).print(message, output);
    }

    @java.lang.Deprecated
    public static void printUnicode(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields, final java.lang.Appendable output) throws java.io.IOException {
        printer().escapingNonAscii(false).print(fields, output);
    }

    public static java.lang.String shortDebugString(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
        return printer().shortDebugString(message);
    }

    @java.lang.Deprecated
    public static java.lang.String shortDebugString(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
        return printer().shortDebugString(field, value);
    }

    @java.lang.Deprecated
    public static java.lang.String shortDebugString(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields) {
        return printer().shortDebugString(fields);
    }

    @java.lang.Deprecated
    public static java.lang.String printToString(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
        return printer().printToString(message);
    }

    @java.lang.Deprecated
    public static java.lang.String printToString(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields) {
        return printer().printToString(fields);
    }

    @java.lang.Deprecated
    public static java.lang.String printToUnicodeString(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
        return printer().escapingNonAscii(false).printToString(message);
    }

    @java.lang.Deprecated
    public static java.lang.String printToUnicodeString(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields) {
        return printer().escapingNonAscii(false).printToString(fields);
    }

    @java.lang.Deprecated
    public static void printField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final java.lang.Appendable output) throws java.io.IOException {
        printer().printField(field, value, output);
    }

    @java.lang.Deprecated
    public static java.lang.String printFieldToString(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
        return printer().printFieldToString(field, value);
    }

    @java.lang.Deprecated
    public static void printUnicodeFieldValue(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final java.lang.Appendable output) throws java.io.IOException {
        printer().escapingNonAscii(false).printFieldValue(field, value, output);
    }

    @java.lang.Deprecated
    public static void printFieldValue(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final java.lang.Appendable output) throws java.io.IOException {
        printer().printFieldValue(field, value, output);
    }

    public static void printUnknownFieldValue(final int tag, final java.lang.Object value, final java.lang.Appendable output) throws java.io.IOException {
        printUnknownFieldValue(tag, value, multiLineOutput(output));
    }

    private static void printUnknownFieldValue(final int tag, final java.lang.Object value, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
        int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            generator.print(unsignedToString(((java.lang.Long) value).longValue()));
            return;
        }
        if (tagWireType == 1) {
            generator.print(java.lang.String.format((java.util.Locale) null, "0x%016x", (java.lang.Long) value));
            return;
        }
        if (tagWireType != 2) {
            if (tagWireType == 3) {
                com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.printUnknownFields((com.google.crypto.tink.shaded.protobuf.UnknownFieldSet) value, generator);
                return;
            } else {
                if (tagWireType == 5) {
                    generator.print(java.lang.String.format((java.util.Locale) null, "0x%08x", (java.lang.Integer) value));
                    return;
                }
                throw new java.lang.IllegalArgumentException("Bad tag: " + tag);
            }
        }
        try {
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet message = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.parseFrom((com.google.crypto.tink.shaded.protobuf.ByteString) value);
            generator.print("{");
            generator.eol();
            generator.indent();
            com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.printUnknownFields(message, generator);
            generator.outdent();
            generator.print("}");
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            generator.print("\"");
            generator.print(escapeBytes((com.google.crypto.tink.shaded.protobuf.ByteString) value));
            generator.print("\"");
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.TextFormat.Printer printer() {
        return com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.DEFAULT;
    }

    public static final class Printer {
        private static final com.google.crypto.tink.shaded.protobuf.TextFormat.Printer DEFAULT = new com.google.crypto.tink.shaded.protobuf.TextFormat.Printer(true, com.google.crypto.tink.shaded.protobuf.TypeRegistry.getEmptyTypeRegistry());
        private final boolean escapeNonAscii;
        private final com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry;

        private Printer(boolean escapeNonAscii, com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry) {
            this.escapeNonAscii = escapeNonAscii;
            this.typeRegistry = typeRegistry;
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormat.Printer escapingNonAscii(boolean escapeNonAscii) {
            return new com.google.crypto.tink.shaded.protobuf.TextFormat.Printer(escapeNonAscii, this.typeRegistry);
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormat.Printer usingTypeRegistry(com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry) {
            if (this.typeRegistry != com.google.crypto.tink.shaded.protobuf.TypeRegistry.getEmptyTypeRegistry()) {
                throw new java.lang.IllegalArgumentException("Only one typeRegistry is allowed.");
            }
            return new com.google.crypto.tink.shaded.protobuf.TextFormat.Printer(this.escapeNonAscii, typeRegistry);
        }

        public void print(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final java.lang.Appendable output) throws java.io.IOException {
            print(message, com.google.crypto.tink.shaded.protobuf.TextFormat.multiLineOutput(output));
        }

        public void print(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields, final java.lang.Appendable output) throws java.io.IOException {
            printUnknownFields(fields, com.google.crypto.tink.shaded.protobuf.TextFormat.multiLineOutput(output));
        }

        private void print(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            if (message.getDescriptorForType().getFullName().equals("google.protobuf.Any") && printAny(message, generator)) {
                return;
            }
            printMessage(message, generator);
        }

        private boolean printAny(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor messageType = message.getDescriptorForType();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor typeUrlField = messageType.findFieldByNumber(1);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor valueField = messageType.findFieldByNumber(2);
            if (typeUrlField == null || typeUrlField.getType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.STRING || valueField == null || valueField.getType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BYTES) {
                return false;
            }
            java.lang.String typeUrl = (java.lang.String) message.getField(typeUrlField);
            if (typeUrl.isEmpty()) {
                return false;
            }
            java.lang.Object value = message.getField(valueField);
            try {
                com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor contentType = this.typeRegistry.getDescriptorForTypeUrl(typeUrl);
                if (contentType == null) {
                    return false;
                }
                com.google.crypto.tink.shaded.protobuf.Message.Builder contentBuilder = com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(contentType).newBuilderForType();
                contentBuilder.mergeFrom((com.google.crypto.tink.shaded.protobuf.ByteString) value);
                generator.print("[");
                generator.print(typeUrl);
                generator.print("] {");
                generator.eol();
                generator.indent();
                print(contentBuilder, generator);
                generator.outdent();
                generator.print("}");
                generator.eol();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                return false;
            }
        }

        public java.lang.String printFieldToString(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            try {
                java.lang.StringBuilder text = new java.lang.StringBuilder();
                printField(field, value, text);
                return text.toString();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        public void printField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final java.lang.Appendable output) throws java.io.IOException {
            printField(field, value, com.google.crypto.tink.shaded.protobuf.TextFormat.multiLineOutput(output));
        }

        private void printField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            if (!field.isMapField()) {
                if (field.isRepeated()) {
                    for (java.lang.Object element : (java.util.List) value) {
                        printSingleField(field, element, generator);
                    }
                    return;
                }
                printSingleField(field, value, generator);
                return;
            }
            java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.MapEntryAdapter> adapters = new java.util.ArrayList<>();
            for (java.lang.Object entry : (java.util.List) value) {
                adapters.add(new com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.MapEntryAdapter(entry, field));
            }
            java.util.Collections.sort(adapters);
            for (com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.MapEntryAdapter adapter : adapters) {
                printSingleField(field, adapter.getEntry(), generator);
            }
        }

        private static class MapEntryAdapter implements java.lang.Comparable<com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.MapEntryAdapter> {
            private java.lang.Object entry;
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType fieldType;
            private com.google.crypto.tink.shaded.protobuf.MapEntry mapEntry;

            public MapEntryAdapter(java.lang.Object entry, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
                if (entry instanceof com.google.crypto.tink.shaded.protobuf.MapEntry) {
                    this.mapEntry = (com.google.crypto.tink.shaded.protobuf.MapEntry) entry;
                } else {
                    this.entry = entry;
                }
                this.fieldType = extractFieldType(fieldDescriptor);
            }

            private static com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType extractFieldType(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
                return fieldDescriptor.getMessageType().getFields().get(0).getJavaType();
            }

            public java.lang.Object getKey() {
                com.google.crypto.tink.shaded.protobuf.MapEntry mapEntry = this.mapEntry;
                if (mapEntry != null) {
                    return mapEntry.getKey();
                }
                return null;
            }

            public java.lang.Object getEntry() {
                com.google.crypto.tink.shaded.protobuf.MapEntry mapEntry = this.mapEntry;
                if (mapEntry != null) {
                    return mapEntry;
                }
                return this.entry;
            }

            @Override // java.lang.Comparable
            public int compareTo(com.google.crypto.tink.shaded.protobuf.TextFormat.Printer.MapEntryAdapter b) {
                if (getKey() == null || b.getKey() == null) {
                    com.google.crypto.tink.shaded.protobuf.TextFormat.logger.info("Invalid key for map field.");
                    return -1;
                }
                int i = com.google.crypto.tink.shaded.protobuf.TextFormat.AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[this.fieldType.ordinal()];
                if (i == 1) {
                    return java.lang.Boolean.compare(((java.lang.Boolean) getKey()).booleanValue(), ((java.lang.Boolean) b.getKey()).booleanValue());
                }
                if (i == 2) {
                    return java.lang.Long.compare(((java.lang.Long) getKey()).longValue(), ((java.lang.Long) b.getKey()).longValue());
                }
                if (i == 3) {
                    return java.lang.Integer.compare(((java.lang.Integer) getKey()).intValue(), ((java.lang.Integer) b.getKey()).intValue());
                }
                if (i != 4) {
                    return 0;
                }
                java.lang.String aString = (java.lang.String) getKey();
                java.lang.String bString = (java.lang.String) b.getKey();
                if (aString == null && bString == null) {
                    return 0;
                }
                if (aString == null && bString != null) {
                    return -1;
                }
                if (aString == null || bString != null) {
                    return aString.compareTo(bString);
                }
                return 1;
            }
        }

        public void printFieldValue(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final java.lang.Appendable output) throws java.io.IOException {
            printFieldValue(field, value, com.google.crypto.tink.shaded.protobuf.TextFormat.multiLineOutput(output));
        }

        private void printFieldValue(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            java.lang.String strReplace;
            switch (com.google.crypto.tink.shaded.protobuf.TextFormat.AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[field.getType().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    generator.print(((java.lang.Integer) value).toString());
                    break;
                case 4:
                case 5:
                case 6:
                    generator.print(((java.lang.Long) value).toString());
                    break;
                case 7:
                    generator.print(((java.lang.Boolean) value).toString());
                    break;
                case 8:
                    generator.print(((java.lang.Float) value).toString());
                    break;
                case 9:
                    generator.print(((java.lang.Double) value).toString());
                    break;
                case 10:
                case 11:
                    generator.print(com.google.crypto.tink.shaded.protobuf.TextFormat.unsignedToString(((java.lang.Integer) value).intValue()));
                    break;
                case 12:
                case 13:
                    generator.print(com.google.crypto.tink.shaded.protobuf.TextFormat.unsignedToString(((java.lang.Long) value).longValue()));
                    break;
                case 14:
                    generator.print("\"");
                    if (this.escapeNonAscii) {
                        strReplace = com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeText((java.lang.String) value);
                    } else {
                        strReplace = com.google.crypto.tink.shaded.protobuf.TextFormat.escapeDoubleQuotesAndBackslashes((java.lang.String) value).replace("\n", "\\n");
                    }
                    generator.print(strReplace);
                    generator.print("\"");
                    break;
                case 15:
                    generator.print("\"");
                    if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                        generator.print(com.google.crypto.tink.shaded.protobuf.TextFormat.escapeBytes((com.google.crypto.tink.shaded.protobuf.ByteString) value));
                    } else {
                        generator.print(com.google.crypto.tink.shaded.protobuf.TextFormat.escapeBytes((byte[]) value));
                    }
                    generator.print("\"");
                    break;
                case 16:
                    generator.print(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getName());
                    break;
                case 17:
                case 18:
                    print((com.google.crypto.tink.shaded.protobuf.Message) value, generator);
                    break;
            }
        }

        public java.lang.String printToString(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
            try {
                java.lang.StringBuilder text = new java.lang.StringBuilder();
                print(message, text);
                return text.toString();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        public java.lang.String printToString(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields) {
            try {
                java.lang.StringBuilder text = new java.lang.StringBuilder();
                print(fields, text);
                return text.toString();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        public java.lang.String shortDebugString(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message) {
            try {
                java.lang.StringBuilder text = new java.lang.StringBuilder();
                print(message, com.google.crypto.tink.shaded.protobuf.TextFormat.singleLineOutput(text));
                return text.toString();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        public java.lang.String shortDebugString(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value) {
            try {
                java.lang.StringBuilder text = new java.lang.StringBuilder();
                printField(field, value, com.google.crypto.tink.shaded.protobuf.TextFormat.singleLineOutput(text));
                return text.toString();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        public java.lang.String shortDebugString(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet fields) {
            try {
                java.lang.StringBuilder text = new java.lang.StringBuilder();
                printUnknownFields(fields, com.google.crypto.tink.shaded.protobuf.TextFormat.singleLineOutput(text));
                return text.toString();
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }

        private static void printUnknownFieldValue(final int tag, final java.lang.Object value, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                generator.print(com.google.crypto.tink.shaded.protobuf.TextFormat.unsignedToString(((java.lang.Long) value).longValue()));
                return;
            }
            if (tagWireType == 1) {
                generator.print(java.lang.String.format((java.util.Locale) null, "0x%016x", (java.lang.Long) value));
                return;
            }
            if (tagWireType != 2) {
                if (tagWireType == 3) {
                    printUnknownFields((com.google.crypto.tink.shaded.protobuf.UnknownFieldSet) value, generator);
                    return;
                } else {
                    if (tagWireType == 5) {
                        generator.print(java.lang.String.format((java.util.Locale) null, "0x%08x", (java.lang.Integer) value));
                        return;
                    }
                    throw new java.lang.IllegalArgumentException("Bad tag: " + tag);
                }
            }
            try {
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSet message = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.parseFrom((com.google.crypto.tink.shaded.protobuf.ByteString) value);
                generator.print("{");
                generator.eol();
                generator.indent();
                printUnknownFields(message, generator);
                generator.outdent();
                generator.print("}");
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                generator.print("\"");
                generator.print(com.google.crypto.tink.shaded.protobuf.TextFormat.escapeBytes((com.google.crypto.tink.shaded.protobuf.ByteString) value));
                generator.print("\"");
            }
        }

        private void printMessage(final com.google.crypto.tink.shaded.protobuf.MessageOrBuilder message, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> field : message.getAllFields().entrySet()) {
                printField(field.getKey(), field.getValue(), generator);
            }
            printUnknownFields(message.getUnknownFields(), generator);
        }

        private void printSingleField(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final java.lang.Object value, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            if (field.isExtension()) {
                generator.print("[");
                if (field.getContainingType().getOptions().getMessageSetWireFormat() && field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && field.isOptional() && field.getExtensionScope() == field.getMessageType()) {
                    generator.print(field.getMessageType().getFullName());
                } else {
                    generator.print(field.getFullName());
                }
                generator.print("]");
            } else if (field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP) {
                generator.print(field.getMessageType().getName());
            } else {
                generator.print(field.getName());
            }
            if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                generator.print(" {");
                generator.eol();
                generator.indent();
            } else {
                generator.print(": ");
            }
            printFieldValue(field, value, generator);
            if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                generator.outdent();
                generator.print("}");
            }
            generator.eol();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void printUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            for (java.util.Map.Entry<java.lang.Integer, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field> entry : unknownFields.asMap().entrySet()) {
                int number = entry.getKey().intValue();
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Field field = entry.getValue();
                printUnknownField(number, 0, field.getVarintList(), generator);
                printUnknownField(number, 5, field.getFixed32List(), generator);
                printUnknownField(number, 1, field.getFixed64List(), generator);
                printUnknownField(number, 2, field.getLengthDelimitedList(), generator);
                for (com.google.crypto.tink.shaded.protobuf.UnknownFieldSet value : field.getGroupList()) {
                    generator.print(entry.getKey().toString());
                    generator.print(" {");
                    generator.eol();
                    generator.indent();
                    printUnknownFields(value, generator);
                    generator.outdent();
                    generator.print("}");
                    generator.eol();
                }
            }
        }

        private static void printUnknownField(final int number, final int wireType, final java.util.List<?> values, final com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator generator) throws java.io.IOException {
            for (java.lang.Object value : values) {
                generator.print(java.lang.String.valueOf(number));
                generator.print(": ");
                printUnknownFieldValue(wireType, value, generator);
                generator.eol();
            }
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.TextFormat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = iArr2;
            try {
                iArr2[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.BOOLEAN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.LONG.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.INT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.STRING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e22) {
            }
        }
    }

    public static java.lang.String unsignedToString(final int value) {
        if (value >= 0) {
            return java.lang.Integer.toString(value);
        }
        return java.lang.Long.toString(value & 4294967295L);
    }

    public static java.lang.String unsignedToString(final long value) {
        if (value >= 0) {
            return java.lang.Long.toString(value);
        }
        return java.math.BigInteger.valueOf(Long.MAX_VALUE & value).setBit(63).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator multiLineOutput(java.lang.Appendable output) {
        return new com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator(output, false, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator singleLineOutput(java.lang.Appendable output) {
        return new com.google.crypto.tink.shaded.protobuf.TextFormat.TextGenerator(output, true, null);
    }

    private static final class TextGenerator {
        private boolean atStartOfLine;
        private final java.lang.StringBuilder indent;
        private final java.lang.Appendable output;
        private final boolean singleLineMode;

        /* synthetic */ TextGenerator(java.lang.Appendable x0, boolean x1, com.google.crypto.tink.shaded.protobuf.TextFormat.AnonymousClass1 x2) {
            this(x0, x1);
        }

        private TextGenerator(final java.lang.Appendable output, boolean singleLineMode) {
            this.indent = new java.lang.StringBuilder();
            this.atStartOfLine = false;
            this.output = output;
            this.singleLineMode = singleLineMode;
        }

        public void indent() {
            this.indent.append("  ");
        }

        public void outdent() {
            int length = this.indent.length();
            if (length == 0) {
                throw new java.lang.IllegalArgumentException(" Outdent() without matching Indent().");
            }
            this.indent.setLength(length - 2);
        }

        public void print(final java.lang.CharSequence text) throws java.io.IOException {
            if (this.atStartOfLine) {
                this.atStartOfLine = false;
                this.output.append(this.singleLineMode ? " " : this.indent);
            }
            this.output.append(text);
        }

        public void eol() throws java.io.IOException {
            if (!this.singleLineMode) {
                this.output.append("\n");
            }
            this.atStartOfLine = true;
        }
    }

    private static final class Tokenizer {
        private int column;
        private java.lang.String currentToken;
        private int line;
        private final java.util.regex.Matcher matcher;
        private int pos;
        private int previousColumn;
        private int previousLine;
        private final java.lang.CharSequence text;
        private static final java.util.regex.Pattern WHITESPACE = java.util.regex.Pattern.compile("(\\s|(#.*$))++", 8);
        private static final java.util.regex.Pattern TOKEN = java.util.regex.Pattern.compile("[a-zA-Z_][0-9a-zA-Z_+-]*+|[.]?[0-9+-][0-9a-zA-Z_.+-]*+|\"([^\"\n\\\\]|\\\\.)*+(\"|\\\\?$)|'([^'\n\\\\]|\\\\.)*+('|\\\\?$)", 8);
        private static final java.util.regex.Pattern DOUBLE_INFINITY = java.util.regex.Pattern.compile("-?inf(inity)?", 2);
        private static final java.util.regex.Pattern FLOAT_INFINITY = java.util.regex.Pattern.compile("-?inf(inity)?f?", 2);
        private static final java.util.regex.Pattern FLOAT_NAN = java.util.regex.Pattern.compile("nanf?", 2);

        /* synthetic */ Tokenizer(java.lang.CharSequence x0, com.google.crypto.tink.shaded.protobuf.TextFormat.AnonymousClass1 x1) {
            this(x0);
        }

        private Tokenizer(final java.lang.CharSequence text) {
            this.pos = 0;
            this.line = 0;
            this.column = 0;
            this.previousLine = 0;
            this.previousColumn = 0;
            this.text = text;
            this.matcher = WHITESPACE.matcher(text);
            skipWhitespace();
            nextToken();
        }

        int getPreviousLine() {
            return this.previousLine;
        }

        int getPreviousColumn() {
            return this.previousColumn;
        }

        int getLine() {
            return this.line;
        }

        int getColumn() {
            return this.column;
        }

        public boolean atEnd() {
            return this.currentToken.length() == 0;
        }

        public void nextToken() {
            this.previousLine = this.line;
            this.previousColumn = this.column;
            while (this.pos < this.matcher.regionStart()) {
                if (this.text.charAt(this.pos) == '\n') {
                    this.line++;
                    this.column = 0;
                } else {
                    this.column++;
                }
                this.pos++;
            }
            if (this.matcher.regionStart() == this.matcher.regionEnd()) {
                this.currentToken = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                return;
            }
            this.matcher.usePattern(TOKEN);
            if (this.matcher.lookingAt()) {
                this.currentToken = this.matcher.group();
                java.util.regex.Matcher matcher = this.matcher;
                matcher.region(matcher.end(), this.matcher.regionEnd());
            } else {
                this.currentToken = java.lang.String.valueOf(this.text.charAt(this.pos));
                java.util.regex.Matcher matcher2 = this.matcher;
                matcher2.region(this.pos + 1, matcher2.regionEnd());
            }
            skipWhitespace();
        }

        private void skipWhitespace() {
            this.matcher.usePattern(WHITESPACE);
            if (this.matcher.lookingAt()) {
                java.util.regex.Matcher matcher = this.matcher;
                matcher.region(matcher.end(), this.matcher.regionEnd());
            }
        }

        public boolean tryConsume(final java.lang.String token) {
            if (this.currentToken.equals(token)) {
                nextToken();
                return true;
            }
            return false;
        }

        public void consume(final java.lang.String token) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (!tryConsume(token)) {
                throw parseException("Expected \"" + token + "\".");
            }
        }

        public boolean lookingAtInteger() {
            if (this.currentToken.length() == 0) {
                return false;
            }
            char c = this.currentToken.charAt(0);
            return ('0' <= c && c <= '9') || c == '-' || c == '+';
        }

        public boolean lookingAt(java.lang.String text) {
            return this.currentToken.equals(text);
        }

        public java.lang.String consumeIdentifier() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            for (int i = 0; i < this.currentToken.length(); i++) {
                char c = this.currentToken.charAt(i);
                if (('a' > c || c > 'z') && (('A' > c || c > 'Z') && (('0' > c || c > '9') && c != '_' && c != '.'))) {
                    throw parseException("Expected identifier. Found '" + this.currentToken + "'");
                }
            }
            java.lang.String result = this.currentToken;
            nextToken();
            return result;
        }

        public boolean tryConsumeIdentifier() {
            try {
                consumeIdentifier();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException e) {
                return false;
            }
        }

        public int consumeInt32() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            try {
                int result = com.google.crypto.tink.shaded.protobuf.TextFormat.parseInt32(this.currentToken);
                nextToken();
                return result;
            } catch (java.lang.NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public int consumeUInt32() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            try {
                int result = com.google.crypto.tink.shaded.protobuf.TextFormat.parseUInt32(this.currentToken);
                nextToken();
                return result;
            } catch (java.lang.NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public long consumeInt64() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            try {
                long result = com.google.crypto.tink.shaded.protobuf.TextFormat.parseInt64(this.currentToken);
                nextToken();
                return result;
            } catch (java.lang.NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public boolean tryConsumeInt64() {
            try {
                consumeInt64();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException e) {
                return false;
            }
        }

        public long consumeUInt64() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            try {
                long result = com.google.crypto.tink.shaded.protobuf.TextFormat.parseUInt64(this.currentToken);
                nextToken();
                return result;
            } catch (java.lang.NumberFormatException e) {
                throw integerParseException(e);
            }
        }

        public boolean tryConsumeUInt64() {
            try {
                consumeUInt64();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException e) {
                return false;
            }
        }

        public double consumeDouble() throws java.lang.NumberFormatException, com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (DOUBLE_INFINITY.matcher(this.currentToken).matches()) {
                boolean negative = this.currentToken.startsWith("-");
                nextToken();
                return negative ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
            }
            if (this.currentToken.equalsIgnoreCase("nan")) {
                nextToken();
                return Double.NaN;
            }
            try {
                double result = java.lang.Double.parseDouble(this.currentToken);
                nextToken();
                return result;
            } catch (java.lang.NumberFormatException e) {
                throw floatParseException(e);
            }
        }

        public boolean tryConsumeDouble() throws java.lang.NumberFormatException {
            try {
                consumeDouble();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException e) {
                return false;
            }
        }

        public float consumeFloat() throws java.lang.NumberFormatException, com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (FLOAT_INFINITY.matcher(this.currentToken).matches()) {
                boolean negative = this.currentToken.startsWith("-");
                nextToken();
                return negative ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
            }
            if (FLOAT_NAN.matcher(this.currentToken).matches()) {
                nextToken();
                return Float.NaN;
            }
            try {
                float result = java.lang.Float.parseFloat(this.currentToken);
                nextToken();
                return result;
            } catch (java.lang.NumberFormatException e) {
                throw floatParseException(e);
            }
        }

        public boolean tryConsumeFloat() throws java.lang.NumberFormatException {
            try {
                consumeFloat();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException e) {
                return false;
            }
        }

        public boolean consumeBoolean() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (this.currentToken.equals("true") || this.currentToken.equals("True") || this.currentToken.equals("t") || this.currentToken.equals("1")) {
                nextToken();
                return true;
            }
            if (this.currentToken.equals("false") || this.currentToken.equals("False") || this.currentToken.equals("f") || this.currentToken.equals("0")) {
                nextToken();
                return false;
            }
            throw parseException("Expected \"true\" or \"false\". Found \"" + this.currentToken + "\".");
        }

        public java.lang.String consumeString() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            return consumeByteString().toStringUtf8();
        }

        public boolean tryConsumeString() {
            try {
                consumeString();
                return true;
            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException e) {
                return false;
            }
        }

        public com.google.crypto.tink.shaded.protobuf.ByteString consumeByteString() throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> list = new java.util.ArrayList<>();
            consumeByteString(list);
            while (true) {
                if (this.currentToken.startsWith("'") || this.currentToken.startsWith("\"")) {
                    consumeByteString(list);
                } else {
                    return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(list);
                }
            }
        }

        private void consumeByteString(java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> list) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            char quote = this.currentToken.length() > 0 ? this.currentToken.charAt(0) : (char) 0;
            if (quote != '\"' && quote != '\'') {
                throw parseException("Expected string.");
            }
            if (this.currentToken.length() >= 2) {
                java.lang.String str = this.currentToken;
                if (str.charAt(str.length() - 1) == quote) {
                    try {
                        java.lang.String str2 = this.currentToken;
                        java.lang.String escaped = str2.substring(1, str2.length() - 1);
                        com.google.crypto.tink.shaded.protobuf.ByteString result = com.google.crypto.tink.shaded.protobuf.TextFormat.unescapeBytes(escaped);
                        nextToken();
                        list.add(result);
                        return;
                    } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException e) {
                        throw parseException(e.getMessage());
                    }
                }
            }
            throw parseException("String missing ending quote.");
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException parseException(final java.lang.String description) {
            return new com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException(this.line + 1, this.column + 1, description);
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException parseExceptionPreviousToken(final java.lang.String description) {
            return new com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException(this.previousLine + 1, this.previousColumn + 1, description);
        }

        private com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException integerParseException(final java.lang.NumberFormatException e) {
            return parseException("Couldn't parse integer: " + e.getMessage());
        }

        private com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException floatParseException(final java.lang.NumberFormatException e) {
            return parseException("Couldn't parse number: " + e.getMessage());
        }

        public com.google.crypto.tink.shaded.protobuf.TextFormat.UnknownFieldParseException unknownFieldParseExceptionPreviousToken(final java.lang.String unknownField, final java.lang.String description) {
            return new com.google.crypto.tink.shaded.protobuf.TextFormat.UnknownFieldParseException(this.previousLine + 1, this.previousColumn + 1, unknownField, description);
        }
    }

    public static class ParseException extends java.io.IOException {
        private static final long serialVersionUID = 3196188060225107702L;
        private final int column;
        private final int line;

        public ParseException(final java.lang.String message) {
            this(-1, -1, message);
        }

        public ParseException(final int line, final int column, final java.lang.String message) {
            super(java.lang.Integer.toString(line) + ":" + column + ": " + message);
            this.line = line;
            this.column = column;
        }

        public int getLine() {
            return this.line;
        }

        public int getColumn() {
            return this.column;
        }
    }

    public static class UnknownFieldParseException extends com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
        private final java.lang.String unknownField;

        public UnknownFieldParseException(final java.lang.String message) {
            this(-1, -1, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE, message);
        }

        public UnknownFieldParseException(final int line, final int column, final java.lang.String unknownField, final java.lang.String message) {
            super(line, column, message);
            this.unknownField = unknownField;
        }

        public java.lang.String getUnknownField() {
            return this.unknownField;
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.TextFormat.Parser getParser() {
        return PARSER;
    }

    public static void merge(final java.lang.Readable input, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws java.io.IOException {
        PARSER.merge(input, builder);
    }

    public static void merge(final java.lang.CharSequence input, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
        PARSER.merge(input, builder);
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.Message> T parse(java.lang.CharSequence charSequence, java.lang.Class<T> cls) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
        com.google.crypto.tink.shaded.protobuf.Message.Builder builderNewBuilderForType = ((com.google.crypto.tink.shaded.protobuf.Message) com.google.crypto.tink.shaded.protobuf.Internal.getDefaultInstance(cls)).newBuilderForType();
        merge(charSequence, builderNewBuilderForType);
        return (T) builderNewBuilderForType.build();
    }

    public static void merge(final java.lang.Readable input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws java.io.IOException {
        PARSER.merge(input, extensionRegistry, builder);
    }

    public static void merge(final java.lang.CharSequence input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
        PARSER.merge(input, extensionRegistry, builder);
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.Message> T parse(java.lang.CharSequence charSequence, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, java.lang.Class<T> cls) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
        com.google.crypto.tink.shaded.protobuf.Message.Builder builderNewBuilderForType = ((com.google.crypto.tink.shaded.protobuf.Message) com.google.crypto.tink.shaded.protobuf.Internal.getDefaultInstance(cls)).newBuilderForType();
        merge(charSequence, extensionRegistry, builderNewBuilderForType);
        return (T) builderNewBuilderForType.build();
    }

    public static class Parser {
        private static final int BUFFER_SIZE = 4096;
        private final boolean allowUnknownEnumValues;
        private final boolean allowUnknownExtensions;
        private final boolean allowUnknownFields;
        private com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseInfoTreeBuilder;
        private final com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy singularOverwritePolicy;
        private final com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry;

        public enum SingularOverwritePolicy {
            ALLOW_SINGULAR_OVERWRITES,
            FORBID_SINGULAR_OVERWRITES
        }

        /* synthetic */ Parser(com.google.crypto.tink.shaded.protobuf.TypeRegistry x0, boolean x1, boolean x2, boolean x3, com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy x4, com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder x5, com.google.crypto.tink.shaded.protobuf.TextFormat.AnonymousClass1 x6) {
            this(x0, x1, x2, x3, x4, x5);
        }

        private Parser(com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry, boolean allowUnknownFields, boolean allowUnknownEnumValues, boolean allowUnknownExtensions, com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy singularOverwritePolicy, com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseInfoTreeBuilder) {
            this.typeRegistry = typeRegistry;
            this.allowUnknownFields = allowUnknownFields;
            this.allowUnknownEnumValues = allowUnknownEnumValues;
            this.allowUnknownExtensions = allowUnknownExtensions;
            this.singularOverwritePolicy = singularOverwritePolicy;
            this.parseInfoTreeBuilder = parseInfoTreeBuilder;
        }

        public static com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder newBuilder() {
            return new com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder();
        }

        public static class Builder {
            private boolean allowUnknownFields = false;
            private boolean allowUnknownEnumValues = false;
            private boolean allowUnknownExtensions = false;
            private com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy singularOverwritePolicy = com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy.ALLOW_SINGULAR_OVERWRITES;
            private com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseInfoTreeBuilder = null;
            private com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry = com.google.crypto.tink.shaded.protobuf.TypeRegistry.getEmptyTypeRegistry();

            public com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder setTypeRegistry(com.google.crypto.tink.shaded.protobuf.TypeRegistry typeRegistry) {
                this.typeRegistry = typeRegistry;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder setAllowUnknownFields(boolean allowUnknownFields) {
                this.allowUnknownFields = allowUnknownFields;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder setAllowUnknownExtensions(boolean allowUnknownExtensions) {
                this.allowUnknownExtensions = allowUnknownExtensions;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder setSingularOverwritePolicy(com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy p) {
                this.singularOverwritePolicy = p;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.Builder setParseInfoTreeBuilder(com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseInfoTreeBuilder) {
                this.parseInfoTreeBuilder = parseInfoTreeBuilder;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.TextFormat.Parser build() {
                return new com.google.crypto.tink.shaded.protobuf.TextFormat.Parser(this.typeRegistry, this.allowUnknownFields, this.allowUnknownEnumValues, this.allowUnknownExtensions, this.singularOverwritePolicy, this.parseInfoTreeBuilder, null);
            }
        }

        public void merge(final java.lang.Readable input, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws java.io.IOException {
            merge(input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.getEmptyRegistry(), builder);
        }

        public void merge(final java.lang.CharSequence input, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            merge(input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.getEmptyRegistry(), builder);
        }

        public void merge(final java.lang.Readable input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws java.io.IOException {
            merge(toStringBuilder(input), extensionRegistry, builder);
        }

        private static java.lang.StringBuilder toStringBuilder(final java.lang.Readable input) throws java.io.IOException {
            java.lang.StringBuilder text = new java.lang.StringBuilder();
            java.nio.CharBuffer buffer = java.nio.CharBuffer.allocate(4096);
            while (true) {
                int n = input.read(buffer);
                if (n != -1) {
                    buffer.flip();
                    text.append((java.lang.CharSequence) buffer, 0, n);
                } else {
                    return text;
                }
            }
        }

        static final class UnknownField {
            final java.lang.String message;
            final com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField.Type type;

            enum Type {
                FIELD,
                EXTENSION
            }

            UnknownField(java.lang.String message, com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField.Type type) {
                this.message = message;
                this.type = type;
            }
        }

        private void checkUnknownFields(final java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (unknownFields.isEmpty()) {
                return;
            }
            java.lang.StringBuilder msg = new java.lang.StringBuilder("Input contains unknown fields and/or extensions:");
            for (com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField field : unknownFields) {
                msg.append('\n').append(field.message);
            }
            if (this.allowUnknownFields) {
                com.google.crypto.tink.shaded.protobuf.TextFormat.logger.warning(msg.toString());
                return;
            }
            int firstErrorIndex = 0;
            if (this.allowUnknownExtensions) {
                boolean allUnknownExtensions = true;
                java.util.Iterator<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> it = unknownFields.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField field2 = it.next();
                    if (field2.type == com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField.Type.FIELD) {
                        allUnknownExtensions = false;
                        break;
                    }
                    firstErrorIndex++;
                }
                if (allUnknownExtensions) {
                    com.google.crypto.tink.shaded.protobuf.TextFormat.logger.warning(msg.toString());
                    return;
                }
            }
            java.lang.String[] lineColumn = unknownFields.get(firstErrorIndex).message.split(":");
            throw new com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException(java.lang.Integer.parseInt(lineColumn[0]), java.lang.Integer.parseInt(lineColumn[1]), msg.toString());
        }

        public void merge(final java.lang.CharSequence input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.Message.Builder builder) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer = new com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer(input, null);
            com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter target = new com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter(builder);
            java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields = new java.util.ArrayList<>();
            while (!tokenizer.atEnd()) {
                mergeField(tokenizer, extensionRegistry, target, unknownFields);
            }
            checkUnknownFields(unknownFields);
        }

        private void mergeField(final com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            mergeField(tokenizer, extensionRegistry, target, this.parseInfoTreeBuilder, unknownFields);
        }

        private void mergeField(final com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target, com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseTreeBuilder, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field;
            com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension;
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field2;
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field3;
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field4 = null;
            int startLine = tokenizer.getLine();
            int startColumn = tokenizer.getColumn();
            com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type = target.getDescriptorForType();
            if ("google.protobuf.Any".equals(type.getFullName()) && tokenizer.tryConsume("[")) {
                mergeAnyFieldValue(tokenizer, extensionRegistry, target, parseTreeBuilder, unknownFields, type);
                return;
            }
            if (tokenizer.tryConsume("[")) {
                java.lang.StringBuilder name = new java.lang.StringBuilder(tokenizer.consumeIdentifier());
                while (tokenizer.tryConsume(".")) {
                    name.append('.');
                    name.append(tokenizer.consumeIdentifier());
                }
                com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension2 = target.findExtensionByName(extensionRegistry, name.toString());
                if (extension2 == null) {
                    java.lang.String message = (tokenizer.getPreviousLine() + 1) + ":" + (tokenizer.getPreviousColumn() + 1) + ":\t" + type.getFullName() + ".[" + ((java.lang.Object) name) + "]";
                    unknownFields.add(new com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField(message, com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField.Type.EXTENSION));
                } else {
                    if (extension2.descriptor.getContainingType() != type) {
                        throw tokenizer.parseExceptionPreviousToken("Extension \"" + ((java.lang.Object) name) + "\" does not extend message type \"" + type.getFullName() + "\".");
                    }
                    field4 = extension2.descriptor;
                }
                tokenizer.consume("]");
                extension = extension2;
                field2 = field4;
            } else {
                java.lang.String name2 = tokenizer.consumeIdentifier();
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field5 = type.findFieldByName(name2);
                if (field5 == null) {
                    java.lang.String lowerName = name2.toLowerCase(java.util.Locale.US);
                    com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field6 = type.findFieldByName(lowerName);
                    if (field6 != null) {
                        field3 = field6;
                        if (field6.getType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP) {
                            field5 = null;
                        }
                    } else {
                        field3 = field6;
                    }
                    field5 = field3;
                }
                if (field5 != null && field5.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP && !field5.getMessageType().getName().equals(name2)) {
                    field = null;
                } else {
                    field = field5;
                }
                if (field == null) {
                    java.lang.String message2 = (tokenizer.getPreviousLine() + 1) + ":" + (tokenizer.getPreviousColumn() + 1) + ":\t" + type.getFullName() + "." + name2;
                    unknownFields.add(new com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField(message2, com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField.Type.FIELD));
                }
                extension = null;
                field2 = field;
            }
            if (field2 == null) {
                if (tokenizer.tryConsume(":") && !tokenizer.lookingAt("{") && !tokenizer.lookingAt("<")) {
                    skipFieldValue(tokenizer);
                    return;
                } else {
                    skipFieldMessage(tokenizer);
                    return;
                }
            }
            if (field2.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                tokenizer.tryConsume(":");
                if (parseTreeBuilder != null) {
                    com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder childParseTreeBuilder = parseTreeBuilder.getBuilderForSubMessageField(field2);
                    consumeFieldValues(tokenizer, extensionRegistry, target, field2, extension, childParseTreeBuilder, unknownFields);
                } else {
                    consumeFieldValues(tokenizer, extensionRegistry, target, field2, extension, parseTreeBuilder, unknownFields);
                }
            } else {
                tokenizer.consume(":");
                consumeFieldValues(tokenizer, extensionRegistry, target, field2, extension, parseTreeBuilder, unknownFields);
            }
            if (parseTreeBuilder != null) {
                parseTreeBuilder.setLocation(field2, com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation.create(startLine, startColumn));
            }
            if (!tokenizer.tryConsume(";")) {
                tokenizer.tryConsume(",");
            }
        }

        private void consumeFieldValues(final com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target, final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension, final com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseTreeBuilder, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (field.isRepeated() && tokenizer.tryConsume("[")) {
                if (tokenizer.tryConsume("]")) {
                    return;
                }
                while (true) {
                    consumeFieldValue(tokenizer, extensionRegistry, target, field, extension, parseTreeBuilder, unknownFields);
                    if (!tokenizer.tryConsume("]")) {
                        tokenizer.consume(",");
                    } else {
                        return;
                    }
                }
            } else {
                consumeFieldValue(tokenizer, extensionRegistry, target, field, extension, parseTreeBuilder, unknownFields);
            }
        }

        private void consumeFieldValue(final com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, final com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target, final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension, final com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseTreeBuilder, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            java.lang.String endToken;
            if (this.singularOverwritePolicy == com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.SingularOverwritePolicy.FORBID_SINGULAR_OVERWRITES && !field.isRepeated()) {
                if (target.hasField(field)) {
                    throw tokenizer.parseExceptionPreviousToken("Non-repeated field \"" + field.getFullName() + "\" cannot be overwritten.");
                }
                if (field.getContainingOneof() != null && target.hasOneof(field.getContainingOneof())) {
                    com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof = field.getContainingOneof();
                    throw tokenizer.parseExceptionPreviousToken("Field \"" + field.getFullName() + "\" is specified along with field \"" + target.getOneofFieldDescriptor(oneof).getFullName() + "\", another member of oneof \"" + oneof.getName() + "\".");
                }
            }
            java.lang.Object value = null;
            if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                if (tokenizer.tryConsume("<")) {
                    endToken = ">";
                } else {
                    tokenizer.consume("{");
                    endToken = "}";
                }
                if (field.getMessageType().getFullName().equals("google.protobuf.Any") && tokenizer.tryConsume("[")) {
                    com.google.crypto.tink.shaded.protobuf.Message anyBuilder = com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(field.getMessageType());
                    com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget anyField = target.newMergeTargetForField(field, anyBuilder);
                    mergeAnyFieldValue(tokenizer, extensionRegistry, anyField, parseTreeBuilder, unknownFields, field.getMessageType());
                    java.lang.Object value2 = anyField.finish();
                    tokenizer.consume(endToken);
                    value = value2;
                } else {
                    com.google.crypto.tink.shaded.protobuf.Message defaultInstance = extension == null ? null : extension.defaultInstance;
                    com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget subField = target.newMergeTargetForField(field, defaultInstance);
                    while (!tokenizer.tryConsume(endToken)) {
                        if (tokenizer.atEnd()) {
                            throw tokenizer.parseException("Expected \"" + endToken + "\".");
                        }
                        mergeField(tokenizer, extensionRegistry, subField, parseTreeBuilder, unknownFields);
                    }
                    value = subField.finish();
                }
            } else {
                switch (com.google.crypto.tink.shaded.protobuf.TextFormat.AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[field.getType().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        value = java.lang.Integer.valueOf(tokenizer.consumeInt32());
                        break;
                    case 4:
                    case 5:
                    case 6:
                        value = java.lang.Long.valueOf(tokenizer.consumeInt64());
                        break;
                    case 7:
                        value = java.lang.Boolean.valueOf(tokenizer.consumeBoolean());
                        break;
                    case 8:
                        value = java.lang.Float.valueOf(tokenizer.consumeFloat());
                        break;
                    case 9:
                        value = java.lang.Double.valueOf(tokenizer.consumeDouble());
                        break;
                    case 10:
                    case 11:
                        value = java.lang.Integer.valueOf(tokenizer.consumeUInt32());
                        break;
                    case 12:
                    case 13:
                        value = java.lang.Long.valueOf(tokenizer.consumeUInt64());
                        break;
                    case 14:
                        value = tokenizer.consumeString();
                        break;
                    case 15:
                        value = tokenizer.consumeByteString();
                        break;
                    case 16:
                        com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor enumType = field.getEnumType();
                        if (tokenizer.lookingAtInteger()) {
                            int number = tokenizer.consumeInt32();
                            value = enumType.findValueByNumber(number);
                            if (value == null) {
                                java.lang.String unknownValueMsg = "Enum type \"" + enumType.getFullName() + "\" has no value with number " + number + '.';
                                if (this.allowUnknownEnumValues) {
                                    com.google.crypto.tink.shaded.protobuf.TextFormat.logger.warning(unknownValueMsg);
                                    return;
                                }
                                throw tokenizer.parseExceptionPreviousToken("Enum type \"" + enumType.getFullName() + "\" has no value with number " + number + '.');
                            }
                        } else {
                            java.lang.String id = tokenizer.consumeIdentifier();
                            value = enumType.findValueByName(id);
                            if (value == null) {
                                java.lang.String unknownValueMsg2 = "Enum type \"" + enumType.getFullName() + "\" has no value named \"" + id + "\".";
                                if (this.allowUnknownEnumValues) {
                                    com.google.crypto.tink.shaded.protobuf.TextFormat.logger.warning(unknownValueMsg2);
                                    return;
                                }
                                throw tokenizer.parseExceptionPreviousToken(unknownValueMsg2);
                            }
                        }
                        break;
                    case 17:
                    case 18:
                        throw new java.lang.RuntimeException("Can't get here.");
                }
            }
            if (field.isRepeated()) {
                target.addRepeatedField(field, value);
            } else {
                target.setField(field, value);
            }
        }

        private void mergeAnyFieldValue(final com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry, com.google.crypto.tink.shaded.protobuf.MessageReflection.MergeTarget target, final com.google.crypto.tink.shaded.protobuf.TextFormatParseInfoTree.Builder parseTreeBuilder, java.util.List<com.google.crypto.tink.shaded.protobuf.TextFormat.Parser.UnknownField> unknownFields, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor anyDescriptor) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            java.lang.String anyEndToken;
            java.lang.StringBuilder typeUrlBuilder = new java.lang.StringBuilder();
            while (true) {
                typeUrlBuilder.append(tokenizer.consumeIdentifier());
                if (tokenizer.tryConsume("]")) {
                    tokenizer.tryConsume(":");
                    if (!tokenizer.tryConsume("<")) {
                        tokenizer.consume("{");
                        anyEndToken = "}";
                    } else {
                        anyEndToken = ">";
                    }
                    java.lang.String typeUrl = typeUrlBuilder.toString();
                    try {
                        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor contentType = this.typeRegistry.getDescriptorForTypeUrl(typeUrl);
                        if (contentType == null) {
                            throw tokenizer.parseException("Unable to parse Any of type: " + typeUrl + ". Please make sure that the TypeRegistry contains the descriptors for the given types.");
                        }
                        com.google.crypto.tink.shaded.protobuf.Message.Builder contentBuilder = com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(contentType).newBuilderForType();
                        com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter contentTarget = new com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter(contentBuilder);
                        while (!tokenizer.tryConsume(anyEndToken)) {
                            mergeField(tokenizer, extensionRegistry, contentTarget, parseTreeBuilder, unknownFields);
                        }
                        target.setField(anyDescriptor.findFieldByName("type_url"), typeUrlBuilder.toString());
                        target.setField(anyDescriptor.findFieldByName("value"), contentBuilder.build().toByteString());
                        return;
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw tokenizer.parseException("Invalid valid type URL. Found: " + typeUrl);
                    }
                }
                if (!tokenizer.tryConsume("/")) {
                    if (!tokenizer.tryConsume(".")) {
                        throw tokenizer.parseExceptionPreviousToken("Expected a valid type URL.");
                    }
                    typeUrlBuilder.append(".");
                } else {
                    typeUrlBuilder.append("/");
                }
            }
        }

        private static void skipField(com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (tokenizer.tryConsume("[")) {
                do {
                    tokenizer.consumeIdentifier();
                } while (tokenizer.tryConsume("."));
                tokenizer.consume("]");
            } else {
                tokenizer.consumeIdentifier();
            }
            if (tokenizer.tryConsume(":") && !tokenizer.lookingAt("<") && !tokenizer.lookingAt("{")) {
                skipFieldValue(tokenizer);
            } else {
                skipFieldMessage(tokenizer);
            }
            if (!tokenizer.tryConsume(";")) {
                tokenizer.tryConsume(",");
            }
        }

        private static void skipFieldMessage(com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            java.lang.String delimiter;
            if (tokenizer.tryConsume("<")) {
                delimiter = ">";
            } else {
                tokenizer.consume("{");
                delimiter = "}";
            }
            while (!tokenizer.lookingAt(">") && !tokenizer.lookingAt("}")) {
                skipField(tokenizer);
            }
            tokenizer.consume(delimiter);
        }

        private static void skipFieldValue(com.google.crypto.tink.shaded.protobuf.TextFormat.Tokenizer tokenizer) throws com.google.crypto.tink.shaded.protobuf.TextFormat.ParseException {
            if (tokenizer.tryConsumeString()) {
                while (tokenizer.tryConsumeString()) {
                }
            } else if (!tokenizer.tryConsumeIdentifier() && !tokenizer.tryConsumeInt64() && !tokenizer.tryConsumeUInt64() && !tokenizer.tryConsumeDouble() && !tokenizer.tryConsumeFloat()) {
                throw tokenizer.parseException("Invalid field value: " + tokenizer.currentToken);
            }
        }
    }

    public static java.lang.String escapeBytes(com.google.crypto.tink.shaded.protobuf.ByteString input) {
        return com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeBytes(input);
    }

    public static java.lang.String escapeBytes(byte[] input) {
        return com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeBytes(input);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString unescapeBytes(final java.lang.CharSequence charString) throws com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException {
        com.google.crypto.tink.shaded.protobuf.ByteString input = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(charString.toString());
        byte[] result = new byte[input.size()];
        int pos = 0;
        int i = 0;
        while (i < input.size()) {
            byte c = input.byteAt(i);
            if (c == 92) {
                if (i + 1 < input.size()) {
                    i++;
                    byte c2 = input.byteAt(i);
                    if (isOctal(c2)) {
                        int code = digitValue(c2);
                        if (i + 1 < input.size() && isOctal(input.byteAt(i + 1))) {
                            i++;
                            code = (code * 8) + digitValue(input.byteAt(i));
                        }
                        if (i + 1 < input.size() && isOctal(input.byteAt(i + 1))) {
                            i++;
                            code = (code * 8) + digitValue(input.byteAt(i));
                        }
                        result[pos] = (byte) code;
                        pos++;
                    } else if (c2 == 34) {
                        result[pos] = 34;
                        pos++;
                    } else if (c2 == 39) {
                        result[pos] = 39;
                        pos++;
                    } else if (c2 != 85) {
                        if (c2 == 92) {
                            result[pos] = 92;
                            pos++;
                        } else if (c2 == 102) {
                            result[pos] = com.google.common.base.Ascii.FF;
                            pos++;
                        } else if (c2 == 110) {
                            result[pos] = 10;
                            pos++;
                        } else if (c2 == 114) {
                            result[pos] = com.google.common.base.Ascii.CR;
                            pos++;
                        } else if (c2 != 120) {
                            if (c2 == 97) {
                                result[pos] = 7;
                                pos++;
                            } else if (c2 == 98) {
                                result[pos] = 8;
                                pos++;
                            } else {
                                switch (c2) {
                                    case 116:
                                        result[pos] = 9;
                                        pos++;
                                        break;
                                    case 117:
                                        int i2 = i + 1;
                                        if (i2 + 3 < input.size() && isHex(input.byteAt(i2)) && isHex(input.byteAt(i2 + 1)) && isHex(input.byteAt(i2 + 2)) && isHex(input.byteAt(i2 + 3))) {
                                            char ch = (char) ((digitValue(input.byteAt(i2)) << 12) | (digitValue(input.byteAt(i2 + 1)) << 8) | (digitValue(input.byteAt(i2 + 2)) << 4) | digitValue(input.byteAt(i2 + 3)));
                                            if (java.lang.Character.isSurrogate(ch)) {
                                                throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\u' refers to a surrogate");
                                            }
                                            byte[] chUtf8 = java.lang.Character.toString(ch).getBytes(java.nio.charset.StandardCharsets.UTF_8);
                                            java.lang.System.arraycopy(chUtf8, 0, result, pos, chUtf8.length);
                                            pos += chUtf8.length;
                                            i = i2 + 3;
                                            break;
                                        } else {
                                            throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\u' with too few hex chars");
                                        }
                                    case 118:
                                        result[pos] = com.google.common.base.Ascii.VT;
                                        pos++;
                                        break;
                                    default:
                                        throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\" + ((char) c2) + '\'');
                                }
                            }
                        } else if (i + 1 < input.size() && isHex(input.byteAt(i + 1))) {
                            i++;
                            int code2 = digitValue(input.byteAt(i));
                            if (i + 1 < input.size() && isHex(input.byteAt(i + 1))) {
                                i++;
                                code2 = (code2 * 16) + digitValue(input.byteAt(i));
                            }
                            result[pos] = (byte) code2;
                            pos++;
                        } else {
                            throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\x' with no digits");
                        }
                    } else {
                        int i3 = i + 1;
                        if (i3 + 7 >= input.size()) {
                            throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\U' with too few hex chars");
                        }
                        int codepoint = 0;
                        for (int offset = i3; offset < i3 + 8; offset++) {
                            byte b = input.byteAt(offset);
                            if (!isHex(b)) {
                                throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\U' with too few hex chars");
                            }
                            codepoint = (codepoint << 4) | digitValue(b);
                        }
                        if (!java.lang.Character.isValidCodePoint(codepoint)) {
                            throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\U" + input.substring(i3, i3 + 8).toStringUtf8() + "' is not a valid code point value");
                        }
                        java.lang.Character.UnicodeBlock unicodeBlock = java.lang.Character.UnicodeBlock.of(codepoint);
                        if (unicodeBlock.equals(java.lang.Character.UnicodeBlock.LOW_SURROGATES) || unicodeBlock.equals(java.lang.Character.UnicodeBlock.HIGH_SURROGATES) || unicodeBlock.equals(java.lang.Character.UnicodeBlock.HIGH_PRIVATE_USE_SURROGATES)) {
                            throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\U" + input.substring(i3, i3 + 8).toStringUtf8() + "' refers to a surrogate code unit");
                        }
                        int[] codepoints = {codepoint};
                        byte[] chUtf82 = new java.lang.String(codepoints, 0, 1).getBytes(java.nio.charset.StandardCharsets.UTF_8);
                        java.lang.System.arraycopy(chUtf82, 0, result, pos, chUtf82.length);
                        pos += chUtf82.length;
                        i = i3 + 7;
                    }
                } else {
                    throw new com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException("Invalid escape sequence: '\\' at end of string.");
                }
            } else {
                result[pos] = c;
                pos++;
            }
            i++;
        }
        int i4 = result.length;
        if (i4 == pos) {
            return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(result);
        }
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(result, 0, pos);
    }

    public static class InvalidEscapeSequenceException extends java.io.IOException {
        private static final long serialVersionUID = -8164033650142593304L;

        InvalidEscapeSequenceException(final java.lang.String description) {
            super(description);
        }
    }

    static java.lang.String escapeText(final java.lang.String input) {
        return escapeBytes(com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(input));
    }

    public static java.lang.String escapeDoubleQuotesAndBackslashes(final java.lang.String input) {
        return com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeDoubleQuotesAndBackslashes(input);
    }

    static java.lang.String unescapeText(final java.lang.String input) throws com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException {
        return unescapeBytes(input).toStringUtf8();
    }

    private static boolean isOctal(final byte c) {
        return 48 <= c && c <= 55;
    }

    private static boolean isHex(final byte c) {
        return (48 <= c && c <= 57) || (97 <= c && c <= 102) || (65 <= c && c <= 70);
    }

    private static int digitValue(final byte c) {
        if (48 <= c && c <= 57) {
            return c - 48;
        }
        if (97 <= c && c <= 122) {
            return (c - 97) + 10;
        }
        return (c - 65) + 10;
    }

    static int parseInt32(final java.lang.String text) throws java.lang.NumberFormatException {
        return (int) parseInteger(text, true, false);
    }

    static int parseUInt32(final java.lang.String text) throws java.lang.NumberFormatException {
        return (int) parseInteger(text, false, false);
    }

    static long parseInt64(final java.lang.String text) throws java.lang.NumberFormatException {
        return parseInteger(text, true, true);
    }

    static long parseUInt64(final java.lang.String text) throws java.lang.NumberFormatException {
        return parseInteger(text, false, true);
    }

    private static long parseInteger(final java.lang.String text, final boolean isSigned, final boolean isLong) throws java.lang.NumberFormatException {
        int pos = 0;
        boolean negative = false;
        if (text.startsWith("-", 0)) {
            if (!isSigned) {
                throw new java.lang.NumberFormatException("Number must be positive: " + text);
            }
            pos = 0 + 1;
            negative = true;
        }
        int radix = 10;
        if (text.startsWith("0x", pos)) {
            pos += 2;
            radix = 16;
        } else if (text.startsWith("0", pos)) {
            radix = 8;
        }
        java.lang.String numberText = text.substring(pos);
        if (numberText.length() < 16) {
            long result = java.lang.Long.parseLong(numberText, radix);
            if (negative) {
                result = -result;
            }
            if (!isLong) {
                if (isSigned) {
                    if (result > 2147483647L || result < -2147483648L) {
                        throw new java.lang.NumberFormatException("Number out of range for 32-bit signed integer: " + text);
                    }
                    return result;
                }
                if (result >= 4294967296L || result < 0) {
                    throw new java.lang.NumberFormatException("Number out of range for 32-bit unsigned integer: " + text);
                }
                return result;
            }
            return result;
        }
        java.math.BigInteger bigValue = new java.math.BigInteger(numberText, radix);
        if (negative) {
            bigValue = bigValue.negate();
        }
        if (!isLong) {
            if (isSigned) {
                if (bigValue.bitLength() > 31) {
                    throw new java.lang.NumberFormatException("Number out of range for 32-bit signed integer: " + text);
                }
            } else if (bigValue.bitLength() > 32) {
                throw new java.lang.NumberFormatException("Number out of range for 32-bit unsigned integer: " + text);
            }
        } else if (isSigned) {
            if (bigValue.bitLength() > 63) {
                throw new java.lang.NumberFormatException("Number out of range for 64-bit signed integer: " + text);
            }
        } else if (bigValue.bitLength() > 64) {
            throw new java.lang.NumberFormatException("Number out of range for 64-bit unsigned integer: " + text);
        }
        return bigValue.longValue();
    }
}
