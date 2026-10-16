package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class DescriptorMessageInfoFactory implements com.google.crypto.tink.shaded.protobuf.MessageInfoFactory {
    private static final java.lang.String GET_DEFAULT_INSTANCE_METHOD_NAME = "getDefaultInstance";
    private static final com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory instance = new com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory();
    private static final java.util.Set<java.lang.String> specialFieldNames = new java.util.HashSet(java.util.Arrays.asList("cached_size", "serialized_size", "class"));
    private static com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer isInitializedCheckAnalyzer = new com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer();

    private DescriptorMessageInfoFactory() {
    }

    public static com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory getInstance() {
        return instance;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    public boolean isSupported(java.lang.Class<?> messageType) {
        return com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.class.isAssignableFrom(messageType);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageInfoFactory
    public com.google.crypto.tink.shaded.protobuf.MessageInfo messageInfoFor(java.lang.Class<?> messageType) {
        if (!com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.class.isAssignableFrom(messageType)) {
            throw new java.lang.IllegalArgumentException("Unsupported message type: " + messageType.getName());
        }
        return convert(messageType, descriptorForType(messageType));
    }

    private static com.google.crypto.tink.shaded.protobuf.Message getDefaultInstance(java.lang.Class<?> messageType) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Method method = messageType.getDeclaredMethod(GET_DEFAULT_INSTANCE_METHOD_NAME, new java.lang.Class[0]);
            return (com.google.crypto.tink.shaded.protobuf.Message) method.invoke(null, new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            throw new java.lang.IllegalArgumentException("Unable to get default instance for message class " + messageType.getName(), e);
        }
    }

    private static com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptorForType(java.lang.Class<?> messageType) {
        return getDefaultInstance(messageType).getDescriptorForType();
    }

    private static com.google.crypto.tink.shaded.protobuf.MessageInfo convert(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor messageDescriptor) {
        int i = com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.AnonymousClass3.$SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[messageDescriptor.getFile().getSyntax().ordinal()];
        if (i == 1) {
            return convertProto2(messageType, messageDescriptor);
        }
        if (i == 2) {
            return convertProto3(messageType, messageDescriptor);
        }
        throw new java.lang.IllegalArgumentException("Unsupported syntax: " + messageDescriptor.getFile().getSyntax());
    }

    static class IsInitializedCheckAnalyzer {
        private final java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor, java.lang.Boolean> resultCache = new java.util.concurrent.ConcurrentHashMap();
        private int index = 0;
        private final java.util.Stack<com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node> stack = new java.util.Stack<>();
        private final java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor, com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node> nodeCache = new java.util.HashMap();

        IsInitializedCheckAnalyzer() {
        }

        public boolean needsIsInitializedCheck(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor) {
            java.lang.Boolean cachedValue = this.resultCache.get(descriptor);
            if (cachedValue != null) {
                return cachedValue.booleanValue();
            }
            synchronized (this) {
                java.lang.Boolean cachedValue2 = this.resultCache.get(descriptor);
                if (cachedValue2 != null) {
                    return cachedValue2.booleanValue();
                }
                return dfs(descriptor).component.needsIsInitializedCheck;
            }
        }

        private static class Node {
            com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.StronglyConnectedComponent component = null;
            final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor;
            final int index;
            int lowLink;

            Node(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, int index) {
                this.descriptor = descriptor;
                this.index = index;
                this.lowLink = index;
            }
        }

        private static class StronglyConnectedComponent {
            final java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> messages;
            boolean needsIsInitializedCheck;

            private StronglyConnectedComponent() {
                this.messages = new java.util.ArrayList();
                this.needsIsInitializedCheck = false;
            }
        }

        private com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node dfs(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor) {
            com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node node;
            int i = this.index;
            this.index = i + 1;
            com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node result = new com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node(descriptor, i);
            this.stack.push(result);
            this.nodeCache.put(descriptor, result);
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : descriptor.getFields()) {
                if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node child = this.nodeCache.get(field.getMessageType());
                    if (child == null) {
                        result.lowLink = java.lang.Math.min(result.lowLink, dfs(field.getMessageType()).lowLink);
                    } else if (child.component == null) {
                        result.lowLink = java.lang.Math.min(result.lowLink, child.lowLink);
                    }
                }
            }
            if (result.index == result.lowLink) {
                com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.StronglyConnectedComponent component = new com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.StronglyConnectedComponent();
                do {
                    node = this.stack.pop();
                    node.component = component;
                    component.messages.add(node.descriptor);
                } while (node != result);
                analyze(component);
            }
            return result;
        }

        private void analyze(com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.StronglyConnectedComponent component) {
            boolean needsIsInitializedCheck = false;
            java.util.Iterator<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> it = component.messages.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = it.next();
                if (descriptor.isExtendable()) {
                    needsIsInitializedCheck = true;
                    break;
                }
                for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : descriptor.getFields()) {
                    if (field.isRequired()) {
                        needsIsInitializedCheck = true;
                        break loop0;
                    } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.IsInitializedCheckAnalyzer.Node node = this.nodeCache.get(field.getMessageType());
                        if (node.component != component && node.component.needsIsInitializedCheck) {
                            needsIsInitializedCheck = true;
                            break loop0;
                        }
                    }
                }
            }
            component.needsIsInitializedCheck = needsIsInitializedCheck;
            java.util.Iterator<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> it2 = component.messages.iterator();
            while (it2.hasNext()) {
                this.resultCache.put(it2.next(), java.lang.Boolean.valueOf(component.needsIsInitializedCheck));
            }
        }
    }

    private static boolean needsIsInitializedCheck(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor) {
        return isInitializedCheckAnalyzer.needsIsInitializedCheck(descriptor);
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0036 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo convertProto2(java.lang.Class<?> r21, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor r22) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.convertProto2(java.lang.Class, com.google.crypto.tink.shaded.protobuf.Descriptors$Descriptor):com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo");
    }

    private static com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo convertProto3(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor messageDescriptor) {
        java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fieldDescriptors = messageDescriptor.getFields();
        com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.Builder builder = com.google.crypto.tink.shaded.protobuf.StructuralMessageInfo.newBuilder(fieldDescriptors.size());
        builder.withDefaultInstance(getDefaultInstance(messageType));
        builder.withSyntax(com.google.crypto.tink.shaded.protobuf.ProtoSyntax.PROTO3);
        com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.OneofState oneofState = new com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.OneofState();
        for (int i = 0; i < fieldDescriptors.size(); i++) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd = fieldDescriptors.get(i);
            if (fd.getContainingOneof() != null) {
                builder.withField(buildOneofMember(messageType, fd, oneofState, true, null));
            } else if (fd.isMapField()) {
                builder.withField(com.google.crypto.tink.shaded.protobuf.FieldInfo.forMapField(field(messageType, fd), fd.getNumber(), com.google.crypto.tink.shaded.protobuf.SchemaUtil.getMapDefaultEntry(messageType, fd.getName()), null));
            } else if (fd.isRepeated() && fd.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                builder.withField(com.google.crypto.tink.shaded.protobuf.FieldInfo.forRepeatedMessageField(field(messageType, fd), fd.getNumber(), getFieldType(fd), getTypeForRepeatedMessageField(messageType, fd)));
            } else if (fd.isPacked()) {
                builder.withField(com.google.crypto.tink.shaded.protobuf.FieldInfo.forPackedField(field(messageType, fd), fd.getNumber(), getFieldType(fd), cachedSizeField(messageType, fd)));
            } else {
                builder.withField(com.google.crypto.tink.shaded.protobuf.FieldInfo.forField(field(messageType, fd), fd.getNumber(), getFieldType(fd), true));
            }
        }
        return builder.build();
    }

    private static com.google.crypto.tink.shaded.protobuf.FieldInfo buildOneofMember(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd, com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.OneofState oneofState, boolean enforceUtf8, com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier enumVerifier) {
        com.google.crypto.tink.shaded.protobuf.OneofInfo oneof = oneofState.getOneof(messageType, fd.getContainingOneof());
        com.google.crypto.tink.shaded.protobuf.FieldType type = getFieldType(fd);
        java.lang.Class<?> oneofStoredType = getOneofStoredType(messageType, fd, type);
        return com.google.crypto.tink.shaded.protobuf.FieldInfo.forOneofMemberField(fd.getNumber(), type, oneof, oneofStoredType, enforceUtf8, enumVerifier);
    }

    private static java.lang.Class<?> getOneofStoredType(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd, com.google.crypto.tink.shaded.protobuf.FieldType type) {
        switch (com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.AnonymousClass3.$SwitchMap$com$google$protobuf$JavaType[type.getJavaType().ordinal()]) {
            case 1:
                return java.lang.Boolean.class;
            case 2:
                return com.google.crypto.tink.shaded.protobuf.ByteString.class;
            case 3:
                return java.lang.Double.class;
            case 4:
                return java.lang.Float.class;
            case 5:
            case 6:
                return java.lang.Integer.class;
            case 7:
                return java.lang.Long.class;
            case 8:
                return java.lang.String.class;
            case 9:
                return getOneofStoredTypeForMessage(messageType, fd);
            default:
                throw new java.lang.IllegalArgumentException("Invalid type for oneof: " + type);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$JavaType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e18) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.shaded.protobuf.JavaType.values().length];
            $SwitchMap$com$google$protobuf$JavaType = iArr2;
            try {
                iArr2[com.google.crypto.tink.shaded.protobuf.JavaType.BOOLEAN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.BYTE_STRING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.DOUBLE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.FLOAT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.ENUM.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e23) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.INT.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.LONG.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e25) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.STRING.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e27) {
            }
            int[] iArr3 = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax = iArr3;
            try {
                iArr3[com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e28) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FileDescriptor$Syntax[com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e29) {
            }
        }
    }

    private static com.google.crypto.tink.shaded.protobuf.FieldType getFieldType(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) {
        switch (com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.AnonymousClass3.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[fd.getType().ordinal()]) {
            case 1:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.BOOL_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.BOOL_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.BOOL;
            case 2:
                return fd.isRepeated() ? com.google.crypto.tink.shaded.protobuf.FieldType.BYTES_LIST : com.google.crypto.tink.shaded.protobuf.FieldType.BYTES;
            case 3:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.DOUBLE;
            case 4:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.ENUM_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.ENUM_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.ENUM;
            case 5:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.FIXED32_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.FIXED32_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.FIXED32;
            case 6:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.FIXED64_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.FIXED64_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.FIXED64;
            case 7:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.FLOAT_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.FLOAT_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.FLOAT;
            case 8:
                return fd.isRepeated() ? com.google.crypto.tink.shaded.protobuf.FieldType.GROUP_LIST : com.google.crypto.tink.shaded.protobuf.FieldType.GROUP;
            case 9:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.INT32_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.INT32_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.INT32;
            case 10:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.INT64_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.INT64_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.INT64;
            case 11:
                if (fd.isMapField()) {
                    return com.google.crypto.tink.shaded.protobuf.FieldType.MAP;
                }
                return fd.isRepeated() ? com.google.crypto.tink.shaded.protobuf.FieldType.MESSAGE_LIST : com.google.crypto.tink.shaded.protobuf.FieldType.MESSAGE;
            case 12:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.SFIXED32_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.SFIXED32_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.SFIXED32;
            case 13:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.SFIXED64_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.SFIXED64_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.SFIXED64;
            case 14:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.SINT32_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.SINT32_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.SINT32;
            case 15:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.SINT64_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.SINT64_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.SINT64;
            case 16:
                return fd.isRepeated() ? com.google.crypto.tink.shaded.protobuf.FieldType.STRING_LIST : com.google.crypto.tink.shaded.protobuf.FieldType.STRING;
            case 17:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.UINT32_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.UINT32_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.UINT32;
            case 18:
                if (fd.isRepeated()) {
                    return fd.isPacked() ? com.google.crypto.tink.shaded.protobuf.FieldType.UINT64_LIST_PACKED : com.google.crypto.tink.shaded.protobuf.FieldType.UINT64_LIST;
                }
                return com.google.crypto.tink.shaded.protobuf.FieldType.UINT64;
            default:
                throw new java.lang.IllegalArgumentException("Unsupported field type: " + fd.getType());
        }
    }

    private static java.lang.reflect.Field bitField(java.lang.Class<?> messageType, int index) {
        return field(messageType, "bitField" + index + "_");
    }

    private static java.lang.reflect.Field field(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) {
        return field(messageType, getFieldName(fd));
    }

    private static java.lang.reflect.Field cachedSizeField(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) {
        return field(messageType, getCachedSizeFieldName(fd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field field(java.lang.Class<?> messageType, java.lang.String fieldName) {
        try {
            return messageType.getDeclaredField(fieldName);
        } catch (java.lang.Exception e) {
            throw new java.lang.IllegalArgumentException("Unable to find field " + fieldName + " in message class " + messageType.getName());
        }
    }

    static java.lang.String getFieldName(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) {
        java.lang.String name;
        if (fd.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP) {
            name = fd.getMessageType().getName();
        } else {
            name = fd.getName();
        }
        java.lang.String suffix = specialFieldNames.contains(name) ? "__" : "_";
        return snakeCaseToCamelCase(name) + suffix;
    }

    private static java.lang.String getCachedSizeFieldName(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) {
        return snakeCaseToCamelCase(fd.getName()) + "MemoizedSerializedSize";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String snakeCaseToCamelCase(java.lang.String snakeCase) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(snakeCase.length() + 1);
        boolean capNext = false;
        for (int ctr = 0; ctr < snakeCase.length(); ctr++) {
            char next = snakeCase.charAt(ctr);
            if (next == '_') {
                capNext = true;
            } else if (java.lang.Character.isDigit(next)) {
                sb.append(next);
                capNext = true;
            } else if (capNext) {
                sb.append(java.lang.Character.toUpperCase(next));
                capNext = false;
            } else if (ctr == 0) {
                sb.append(java.lang.Character.toLowerCase(next));
            } else {
                sb.append(next);
            }
        }
        return sb.toString();
    }

    private static java.lang.Class<?> getOneofStoredTypeForMessage(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.String name = fd.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP ? fd.getMessageType().getName() : fd.getName();
            java.lang.reflect.Method getter = messageType.getDeclaredMethod(getterForField(name), new java.lang.Class[0]);
            return getter.getReturnType();
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private static java.lang.Class<?> getTypeForRepeatedMessageField(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fd) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.String name = fd.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP ? fd.getMessageType().getName() : fd.getName();
            java.lang.reflect.Method getter = messageType.getDeclaredMethod(getterForField(name), java.lang.Integer.TYPE);
            return getter.getReturnType();
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private static java.lang.String getterForField(java.lang.String snakeCase) {
        java.lang.String camelCase = snakeCaseToCamelCase(snakeCase);
        return "get" + java.lang.Character.toUpperCase(camelCase.charAt(0)) + camelCase.substring(1, camelCase.length());
    }

    private static final class OneofState {
        private com.google.crypto.tink.shaded.protobuf.OneofInfo[] oneofs;

        private OneofState() {
            this.oneofs = new com.google.crypto.tink.shaded.protobuf.OneofInfo[2];
        }

        com.google.crypto.tink.shaded.protobuf.OneofInfo getOneof(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor desc) {
            int index = desc.getIndex();
            com.google.crypto.tink.shaded.protobuf.OneofInfo[] oneofInfoArr = this.oneofs;
            if (index >= oneofInfoArr.length) {
                this.oneofs = (com.google.crypto.tink.shaded.protobuf.OneofInfo[]) java.util.Arrays.copyOf(oneofInfoArr, index * 2);
            }
            com.google.crypto.tink.shaded.protobuf.OneofInfo info = this.oneofs[index];
            if (info == null) {
                com.google.crypto.tink.shaded.protobuf.OneofInfo info2 = newInfo(messageType, desc);
                this.oneofs[index] = info2;
                return info2;
            }
            return info;
        }

        private static com.google.crypto.tink.shaded.protobuf.OneofInfo newInfo(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor desc) {
            java.lang.String camelCase = com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.snakeCaseToCamelCase(desc.getName());
            java.lang.String valueFieldName = camelCase + "_";
            java.lang.String caseFieldName = camelCase + "Case_";
            return new com.google.crypto.tink.shaded.protobuf.OneofInfo(desc.getIndex(), com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.field(messageType, caseFieldName), com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory.field(messageType, valueFieldName));
        }
    }
}
