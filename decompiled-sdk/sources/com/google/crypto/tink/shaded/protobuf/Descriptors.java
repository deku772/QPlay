package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Descriptors {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.shaded.protobuf.Descriptors.class.getName());

    public static final class FileDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[] enumTypes;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] extensions;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[] messageTypes;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool pool;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] publicDependencies;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor[] services;

        @java.lang.Deprecated
        public interface InternalDescriptorAssigner {
            com.google.crypto.tink.shaded.protobuf.ExtensionRegistry assignDescriptors(com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor root);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.proto.getName();
        }

        public java.lang.String getPackage() {
            return this.proto.getPackage();
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileOptions getOptions() {
            return this.proto.getOptions();
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> getMessageTypes() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.messageTypes));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor> getEnumTypes() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.enumTypes));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor> getServices() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.services));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> getExtensions() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.extensions));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor> getDependencies() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.dependencies));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor> getPublicDependencies() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.publicDependencies));
        }

        public enum Syntax {
            UNKNOWN(com.ucar.protocol.CmdDescription.UNKNOWN_METHOD_NAME),
            PROTO2("proto2"),
            PROTO3("proto3");

            private final java.lang.String name;

            Syntax(java.lang.String name) {
                this.name = name;
            }
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax getSyntax() {
            if (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3.name.equals(this.proto.getSyntax())) {
                return com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3;
            }
            return com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor findMessageTypeByName(java.lang.String name) {
            if (name.indexOf(46) != -1) {
                return null;
            }
            java.lang.String packageName = getPackage();
            if (!packageName.isEmpty()) {
                name = packageName + '.' + name;
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.pool.findSymbol(name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) && result.getFile() == this) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) result;
            }
            return null;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor findEnumTypeByName(java.lang.String name) {
            if (name.indexOf(46) != -1) {
                return null;
            }
            java.lang.String packageName = getPackage();
            if (!packageName.isEmpty()) {
                name = packageName + '.' + name;
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.pool.findSymbol(name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor) && result.getFile() == this) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor) result;
            }
            return null;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor findServiceByName(java.lang.String name) {
            if (name.indexOf(46) != -1) {
                return null;
            }
            java.lang.String packageName = getPackage();
            if (!packageName.isEmpty()) {
                name = packageName + '.' + name;
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.pool.findSymbol(name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor) && result.getFile() == this) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor) result;
            }
            return null;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor findExtensionByName(java.lang.String name) {
            if (name.indexOf(46) != -1) {
                return null;
            }
            java.lang.String packageName = getPackage();
            if (!packageName.isEmpty()) {
                name = packageName + '.' + name;
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.pool.findSymbol(name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) && result.getFile() == this) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) result;
            }
            return null;
        }

        public static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor buildFrom(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            return buildFrom(proto, dependencies, false);
        }

        public static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor buildFrom(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies, final boolean allowUnknownDependencies) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool pool = new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool(dependencies, allowUnknownDependencies);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor result = new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor(proto, dependencies, pool, allowUnknownDependencies);
            result.crossLink();
            return result;
        }

        private static byte[] latin1Cat(final java.lang.String[] strings) {
            if (strings.length == 1) {
                return strings[0].getBytes(com.google.crypto.tink.shaded.protobuf.Internal.ISO_8859_1);
            }
            java.lang.StringBuilder descriptorData = new java.lang.StringBuilder();
            for (java.lang.String part : strings) {
                descriptorData.append(part);
            }
            return descriptorData.toString().getBytes(com.google.crypto.tink.shaded.protobuf.Internal.ISO_8859_1);
        }

        private static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] findDescriptors(final java.lang.Class<?> descriptorOuterClass, final java.lang.String[] dependencyClassNames, final java.lang.String[] dependencyFileNames) throws java.lang.ClassNotFoundException {
            java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor> descriptors = new java.util.ArrayList<>();
            for (int i = 0; i < dependencyClassNames.length; i++) {
                try {
                    java.lang.Class<?> clazz = descriptorOuterClass.getClassLoader().loadClass(dependencyClassNames[i]);
                    descriptors.add((com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor) clazz.getField("descriptor").get(null));
                } catch (java.lang.Exception e) {
                    com.google.crypto.tink.shaded.protobuf.Descriptors.logger.warning("Descriptors for \"" + dependencyFileNames[i] + "\" can not be found.");
                }
            }
            return (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[]) descriptors.toArray(new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0]);
        }

        @java.lang.Deprecated
        public static void internalBuildGeneratedFileFrom(final java.lang.String[] descriptorDataParts, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner descriptorAssigner) {
            byte[] descriptorBytes = latin1Cat(descriptorDataParts);
            try {
                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.parseFrom(descriptorBytes);
                try {
                    com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor result = buildFrom(proto, dependencies, true);
                    com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry = descriptorAssigner.assignDescriptors(result);
                    if (registry != null) {
                        try {
                            result.setProto(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.parseFrom(descriptorBytes, registry));
                        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                            throw new java.lang.IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e);
                        }
                    }
                } catch (com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException e2) {
                    throw new java.lang.IllegalArgumentException("Invalid embedded descriptor for \"" + proto.getName() + "\".", e2);
                }
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e3) {
                throw new java.lang.IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e3);
            }
        }

        public static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor internalBuildGeneratedFileFrom(final java.lang.String[] descriptorDataParts, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies) {
            byte[] descriptorBytes = latin1Cat(descriptorDataParts);
            try {
                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.parseFrom(descriptorBytes);
                try {
                    return buildFrom(proto, dependencies, true);
                } catch (com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException e) {
                    throw new java.lang.IllegalArgumentException("Invalid embedded descriptor for \"" + proto.getName() + "\".", e);
                }
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e2) {
                throw new java.lang.IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e2);
            }
        }

        @java.lang.Deprecated
        public static void internalBuildGeneratedFileFrom(final java.lang.String[] descriptorDataParts, final java.lang.Class<?> descriptorOuterClass, final java.lang.String[] dependencyClassNames, final java.lang.String[] dependencyFileNames, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.InternalDescriptorAssigner descriptorAssigner) throws java.lang.ClassNotFoundException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies = findDescriptors(descriptorOuterClass, dependencyClassNames, dependencyFileNames);
            internalBuildGeneratedFileFrom(descriptorDataParts, dependencies, descriptorAssigner);
        }

        public static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor internalBuildGeneratedFileFrom(final java.lang.String[] descriptorDataParts, final java.lang.Class<?> descriptorOuterClass, final java.lang.String[] dependencyClassNames, final java.lang.String[] dependencyFileNames) throws java.lang.ClassNotFoundException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies = findDescriptors(descriptorOuterClass, dependencyClassNames, dependencyFileNames);
            return internalBuildGeneratedFileFrom(descriptorDataParts, dependencies);
        }

        public static void internalUpdateFileDescriptor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor descriptor, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry) {
            com.google.crypto.tink.shaded.protobuf.ByteString bytes = descriptor.proto.toByteString();
            try {
                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.parseFrom(bytes, registry);
                descriptor.setProto(proto);
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw new java.lang.IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e);
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private FileDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies, final com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool pool, boolean allowUnknownDependencies) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            super(anonymousClass1);
            this.pool = pool;
            this.proto = proto;
            this.dependencies = (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[]) dependencies.clone();
            java.util.HashMap<java.lang.String, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor> nameToFileMap = new java.util.HashMap<>();
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file : dependencies) {
                nameToFileMap.put(file.getName(), file);
            }
            java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor> publicDependencies = new java.util.ArrayList<>();
            for (int i = 0; i < proto.getPublicDependencyCount(); i++) {
                int index = proto.getPublicDependency(i);
                if (index < 0 || index >= proto.getDependencyCount()) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Invalid public dependency index.", anonymousClass1);
                }
                java.lang.String name = proto.getDependency(index);
                com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file2 = nameToFileMap.get(name);
                if (file2 == null) {
                    if (!allowUnknownDependencies) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Invalid public dependency: " + name, anonymousClass1);
                    }
                } else {
                    publicDependencies.add(file2);
                }
            }
            int i2 = publicDependencies.size();
            com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] fileDescriptorArr = new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[i2];
            this.publicDependencies = fileDescriptorArr;
            publicDependencies.toArray(fileDescriptorArr);
            pool.addPackage(getPackage(), this);
            this.messageTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[proto.getMessageTypeCount()];
            for (int i3 = 0; i3 < proto.getMessageTypeCount(); i3++) {
                this.messageTypes[i3] = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor(proto.getMessageType(i3), this, null, i3, null);
            }
            this.enumTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[proto.getEnumTypeCount()];
            for (int i4 = 0; i4 < proto.getEnumTypeCount(); i4++) {
                this.enumTypes[i4] = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor(proto.getEnumType(i4), this, null, i4, null);
            }
            this.services = new com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor[proto.getServiceCount()];
            for (int i5 = 0; i5 < proto.getServiceCount(); i5++) {
                this.services[i5] = new com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor(proto.getService(i5), this, i5, anonymousClass1);
            }
            int i6 = proto.getExtensionCount();
            this.extensions = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[i6];
            for (int i7 = 0; i7 < proto.getExtensionCount(); i7++) {
                this.extensions[i7] = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor(proto.getExtension(i7), this, null, i7, true, null);
            }
        }

        FileDescriptor(java.lang.String packageName, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor message) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            super(null);
            com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool descriptorPool = new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool(new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0], true);
            this.pool = descriptorPool;
            this.proto = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.newBuilder().setName(message.getFullName() + ".placeholder.proto").setPackage(packageName).addMessageType(message.toProto()).build();
            this.dependencies = new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0];
            this.publicDependencies = new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0];
            this.messageTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[]{message};
            this.enumTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[0];
            this.services = new com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor[0];
            this.extensions = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[0];
            descriptorPool.addPackage(packageName, this);
            descriptorPool.addSymbol(message);
        }

        private void crossLink() throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor messageType : this.messageTypes) {
                messageType.crossLink();
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor service : this.services) {
                service.crossLink();
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor extension : this.extensions) {
                extension.crossLink();
            }
        }

        private void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto proto) {
            this.proto = proto;
            int i = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[] descriptorArr = this.messageTypes;
                if (i >= descriptorArr.length) {
                    break;
                }
                descriptorArr[i].setProto(proto.getMessageType(i));
                i++;
            }
            int i2 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[] enumDescriptorArr = this.enumTypes;
                if (i2 >= enumDescriptorArr.length) {
                    break;
                }
                enumDescriptorArr[i2].setProto(proto.getEnumType(i2));
                i2++;
            }
            int i3 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor[] serviceDescriptorArr = this.services;
                if (i3 >= serviceDescriptorArr.length) {
                    break;
                }
                serviceDescriptorArr[i3].setProto(proto.getService(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.extensions;
                if (i4 >= fieldDescriptorArr.length) {
                    return;
                }
                fieldDescriptorArr[i4].setProto(proto.getExtension(i4));
                i4++;
            }
        }

        boolean supportsUnknownEnumValue() {
            return getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3;
        }
    }

    public static final class Descriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[] enumTypes;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] extensions;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fields;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[] nestedTypes;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor[] oneofs;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto proto;
        private final int realOneofCount;

        /* synthetic */ Descriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor x2, int x3, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x4) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2, x3);
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getContainingType() {
            return this.containingType;
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MessageOptions getOptions() {
            return this.proto.getOptions();
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> getFields() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.fields));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor> getOneofs() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.oneofs));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor> getRealOneofs() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.oneofs).subList(0, this.realOneofCount));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> getExtensions() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.extensions));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> getNestedTypes() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.nestedTypes));
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor> getEnumTypes() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.enumTypes));
        }

        public boolean isExtensionNumber(final int number) {
            for (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange range : this.proto.getExtensionRangeList()) {
                if (range.getStart() <= number && number < range.getEnd()) {
                    return true;
                }
            }
            return false;
        }

        public boolean isReservedNumber(final int number) {
            for (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto.ReservedRange range : this.proto.getReservedRangeList()) {
                if (range.getStart() <= number && number < range.getEnd()) {
                    return true;
                }
            }
            return false;
        }

        public boolean isReservedName(final java.lang.String name) {
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(name);
            for (java.lang.String reservedName : this.proto.getReservedNameList()) {
                if (reservedName.equals(name)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isExtendable() {
            return this.proto.getExtensionRangeList().size() != 0;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor findFieldByName(final java.lang.String name) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.file.pool.findSymbol(this.fullName + '.' + name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor)) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) result;
            }
            return null;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor findFieldByNumber(final int number) {
            return (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor) this.file.pool.fieldsByNumber.get(new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair(this, number));
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor findNestedTypeByName(final java.lang.String name) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.file.pool.findSymbol(this.fullName + '.' + name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor)) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) result;
            }
            return null;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor findEnumTypeByName(final java.lang.String name) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.file.pool.findSymbol(this.fullName + '.' + name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor)) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor) result;
            }
            return null;
        }

        Descriptor(final java.lang.String fullname) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            super(null);
            java.lang.String name = fullname;
            java.lang.String packageName = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            int pos = fullname.lastIndexOf(46);
            if (pos != -1) {
                name = fullname.substring(pos + 1);
                packageName = fullname.substring(0, pos);
            }
            this.index = 0;
            this.proto = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto.newBuilder().setName(name).addExtensionRange(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto.ExtensionRange.newBuilder().setStart(1).setEnd(536870912).build()).build();
            this.fullName = fullname;
            this.containingType = null;
            this.nestedTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[0];
            this.enumTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[0];
            this.fields = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[0];
            this.extensions = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[0];
            this.oneofs = new com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor[0];
            this.realOneofCount = 0;
            this.file = new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor(packageName, this);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private Descriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor parent, final int index) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            int i;
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            super(anonymousClass1);
            this.index = index;
            this.proto = proto;
            this.fullName = com.google.crypto.tink.shaded.protobuf.Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            this.containingType = parent;
            this.oneofs = new com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor[proto.getOneofDeclCount()];
            for (int i2 = 0; i2 < proto.getOneofDeclCount(); i2++) {
                this.oneofs[i2] = new com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor(proto.getOneofDecl(i2), file, this, i2, null);
            }
            int i3 = proto.getNestedTypeCount();
            this.nestedTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[i3];
            for (int i4 = 0; i4 < proto.getNestedTypeCount(); i4++) {
                this.nestedTypes[i4] = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor(proto.getNestedType(i4), file, this, i4);
            }
            int i5 = proto.getEnumTypeCount();
            this.enumTypes = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[i5];
            for (int i6 = 0; i6 < proto.getEnumTypeCount(); i6++) {
                this.enumTypes[i6] = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor(proto.getEnumType(i6), file, this, i6, null);
            }
            int i7 = proto.getFieldCount();
            this.fields = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[i7];
            for (int i8 = 0; i8 < proto.getFieldCount(); i8++) {
                this.fields[i8] = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor(proto.getField(i8), file, this, i8, false, null);
            }
            int i9 = proto.getExtensionCount();
            this.extensions = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[i9];
            for (int i10 = 0; i10 < proto.getExtensionCount(); i10++) {
                this.extensions[i10] = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor(proto.getExtension(i10), file, this, i10, true, null);
            }
            int i11 = 0;
            while (true) {
                if (i11 >= proto.getOneofDeclCount()) {
                    break;
                }
                com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor[] oneofDescriptorArr = this.oneofs;
                oneofDescriptorArr[i11].fields = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[oneofDescriptorArr[i11].getFieldCount()];
                this.oneofs[i11].fieldCount = 0;
                i11++;
            }
            for (int i12 = 0; i12 < proto.getFieldCount(); i12++) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = this.fields[i12].getContainingOneof();
                if (oneofDescriptor != null) {
                    oneofDescriptor.fields[com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor.access$2008(oneofDescriptor)] = this.fields[i12];
                }
            }
            int syntheticOneofCount = 0;
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof : this.oneofs) {
                if (oneof.isSynthetic()) {
                    syntheticOneofCount++;
                } else if (syntheticOneofCount > 0) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Synthetic oneofs must come last.", anonymousClass1);
                }
            }
            this.realOneofCount = this.oneofs.length - syntheticOneofCount;
            file.pool.addSymbol(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void crossLink() throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor nestedType : this.nestedTypes) {
                nestedType.crossLink();
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : this.fields) {
                field.crossLink();
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor extension : this.extensions) {
                extension.crossLink();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.DescriptorProto proto) {
            this.proto = proto;
            int i = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor[] descriptorArr = this.nestedTypes;
                if (i >= descriptorArr.length) {
                    break;
                }
                descriptorArr[i].setProto(proto.getNestedType(i));
                i++;
            }
            int i2 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor[] oneofDescriptorArr = this.oneofs;
                if (i2 >= oneofDescriptorArr.length) {
                    break;
                }
                oneofDescriptorArr[i2].setProto(proto.getOneofDecl(i2));
                i2++;
            }
            int i3 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor[] enumDescriptorArr = this.enumTypes;
                if (i3 >= enumDescriptorArr.length) {
                    break;
                }
                enumDescriptorArr[i3].setProto(proto.getEnumType(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.fields;
                if (i4 >= fieldDescriptorArr.length) {
                    break;
                }
                fieldDescriptorArr[i4].setProto(proto.getField(i4));
                i4++;
            }
            int i5 = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr2 = this.extensions;
                if (i5 >= fieldDescriptorArr2.length) {
                    return;
                }
                fieldDescriptorArr2[i5].setProto(proto.getExtension(i5));
                i5++;
            }
        }
    }

    public static final class FieldDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor implements java.lang.Comparable<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor>, com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> {
        private static final com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType[] table = com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType.values();
        private com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor containingOneof;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType;
        private java.lang.Object defaultValue;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor enumType;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor extensionScope;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private final boolean isProto3Optional;
        private final java.lang.String jsonName;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor messageType;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto proto;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type type;

        /* synthetic */ FieldDescriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor x2, int x3, boolean x4, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x5) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2, x3, x4);
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public int getNumber() {
            return this.proto.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        public java.lang.String getJsonName() {
            return this.jsonName;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType getJavaType() {
            return this.type.getJavaType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType getLiteJavaType() {
            return getLiteType().getJavaType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type getType() {
            return this.type;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType getLiteType() {
            return table[this.type.ordinal()];
        }

        public boolean needsUtf8Check() {
            if (this.type != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.STRING) {
                return false;
            }
            if (getContainingType().getOptions().getMapEntry() || getFile().getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3) {
                return true;
            }
            return getFile().getOptions().getJavaStringCheckUtf8();
        }

        public boolean isMapField() {
            return getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && isRepeated() && getMessageType().getOptions().getMapEntry();
        }

        static {
            if (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.values().length != com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Type.values().length) {
                throw new java.lang.RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
            }
        }

        public boolean isRequired() {
            return this.proto.getLabel() == com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED;
        }

        public boolean isOptional() {
            return this.proto.getLabel() == com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean isRepeated() {
            return this.proto.getLabel() == com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public boolean isPacked() {
            if (!isPackable()) {
                return false;
            }
            if (getFile().getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2) {
                return getOptions().getPacked();
            }
            return !getOptions().hasPacked() || getOptions().getPacked();
        }

        public boolean isPackable() {
            return isRepeated() && getLiteType().isPackable();
        }

        public boolean hasDefaultValue() {
            return this.proto.hasDefaultValue();
        }

        public java.lang.Object getDefaultValue() {
            if (getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                throw new java.lang.UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
            }
            return this.defaultValue;
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldOptions getOptions() {
            return this.proto.getOptions();
        }

        public boolean isExtension() {
            return this.proto.hasExtendee();
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getContainingType() {
            return this.containingType;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor getContainingOneof() {
            return this.containingOneof;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor getRealContainingOneof() {
            com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = this.containingOneof;
            if (oneofDescriptor == null || oneofDescriptor.isSynthetic()) {
                return null;
            }
            return this.containingOneof;
        }

        public boolean hasOptionalKeyword() {
            return this.isProto3Optional || (this.file.getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2 && isOptional() && getContainingOneof() == null);
        }

        boolean hasPresence() {
            if (isRepeated()) {
                return false;
            }
            return getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE || getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP || getContainingOneof() != null || this.file.getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO2;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getExtensionScope() {
            if (!isExtension()) {
                throw new java.lang.UnsupportedOperationException(java.lang.String.format("This field is not an extension. (%s)", this.fullName));
            }
            return this.extensionScope;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getMessageType() {
            if (getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                throw new java.lang.UnsupportedOperationException(java.lang.String.format("This field is not of message type. (%s)", this.fullName));
            }
            return this.messageType;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor getEnumType() {
            if (getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                throw new java.lang.UnsupportedOperationException(java.lang.String.format("This field is not of enum type. (%s)", this.fullName));
            }
            return this.enumType;
        }

        @Override // java.lang.Comparable
        public int compareTo(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor other) {
            if (other.containingType != this.containingType) {
                throw new java.lang.IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
            }
            return getNumber() - other.getNumber();
        }

        public java.lang.String toString() {
            return getFullName();
        }

        public enum Type {
            DOUBLE(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.DOUBLE),
            FLOAT(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.FLOAT),
            INT64(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.LONG),
            UINT64(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.LONG),
            INT32(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.INT),
            FIXED64(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.LONG),
            FIXED32(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.INT),
            BOOL(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.BOOLEAN),
            STRING(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.STRING),
            GROUP(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE),
            MESSAGE(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE),
            BYTES(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.BYTE_STRING),
            UINT32(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.INT),
            ENUM(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM),
            SFIXED32(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.INT),
            SFIXED64(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.LONG),
            SINT32(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.INT),
            SINT64(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.LONG);

            private com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType javaType;

            Type(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType javaType) {
                this.javaType = javaType;
            }

            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Type toProto() {
                return com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Type.forNumber(ordinal() + 1);
            }

            public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType getJavaType() {
                return this.javaType;
            }

            public static com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type valueOf(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto.Type type) {
                return values()[type.getNumber() - 1];
            }
        }

        public enum JavaType {
            INT(0),
            LONG(0L),
            FLOAT(java.lang.Float.valueOf(0.0f)),
            DOUBLE(java.lang.Double.valueOf(0.0d)),
            BOOLEAN(false),
            STRING(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE),
            BYTE_STRING(com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY),
            ENUM(null),
            MESSAGE(null);

            private final java.lang.Object defaultDefault;

            JavaType(final java.lang.Object defaultDefault) {
                this.defaultDefault = defaultDefault;
            }
        }

        private static java.lang.String fieldNameToJsonName(java.lang.String name) {
            int length = name.length();
            java.lang.StringBuilder result = new java.lang.StringBuilder(length);
            boolean isNextUpperCase = false;
            for (int i = 0; i < length; i++) {
                char ch = name.charAt(i);
                if (ch == '_') {
                    isNextUpperCase = true;
                } else if (isNextUpperCase) {
                    if ('a' <= ch && ch <= 'z') {
                        ch = (char) ((ch - 'a') + 65);
                    }
                    result.append(ch);
                    isNextUpperCase = false;
                } else {
                    result.append(ch);
                }
            }
            return result.toString();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private FieldDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor parent, final int index, final boolean isExtension) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            super(anonymousClass1);
            this.index = index;
            this.proto = proto;
            this.fullName = com.google.crypto.tink.shaded.protobuf.Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            if (proto.hasJsonName()) {
                this.jsonName = proto.getJsonName();
            } else {
                this.jsonName = fieldNameToJsonName(proto.getName());
            }
            if (proto.hasType()) {
                this.type = com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.valueOf(proto.getType());
            }
            this.isProto3Optional = proto.getProto3Optional();
            if (getNumber() <= 0) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Field numbers must be positive integers.", anonymousClass1);
            }
            if (isExtension) {
                if (!proto.hasExtendee()) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "FieldDescriptorProto.extendee not set for extension field.", anonymousClass1);
                }
                this.containingType = null;
                if (parent != null) {
                    this.extensionScope = parent;
                } else {
                    this.extensionScope = null;
                }
                if (proto.hasOneofIndex()) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "FieldDescriptorProto.oneof_index set for extension field.", anonymousClass1);
                }
                this.containingOneof = null;
            } else {
                if (proto.hasExtendee()) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "FieldDescriptorProto.extendee set for non-extension field.", anonymousClass1);
                }
                this.containingType = parent;
                if (proto.hasOneofIndex()) {
                    if (proto.getOneofIndex() < 0 || proto.getOneofIndex() >= parent.toProto().getOneofDeclCount()) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "FieldDescriptorProto.oneof_index is out of range for type " + parent.getName(), anonymousClass1);
                    }
                    com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = parent.getOneofs().get(proto.getOneofIndex());
                    this.containingOneof = oneofDescriptor;
                    com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor.access$2008(oneofDescriptor);
                } else {
                    this.containingOneof = null;
                }
                this.extensionScope = null;
            }
            file.pool.addSymbol(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void crossLink() throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            if (this.proto.hasExtendee()) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor extendee = this.file.pool.lookupSymbol(this.proto.getExtendee(), this, com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY);
                if (!(extendee instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor)) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + this.proto.getExtendee() + "\" is not a message type.", anonymousClass1);
                }
                this.containingType = (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) extendee;
                if (!getContainingType().isExtensionNumber(getNumber())) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + getContainingType().getFullName() + "\" does not declare " + getNumber() + " as an extension number.", anonymousClass1);
                }
            }
            if (this.proto.hasTypeName()) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor typeDescriptor = this.file.pool.lookupSymbol(this.proto.getTypeName(), this, com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY);
                if (!this.proto.hasType()) {
                    if (typeDescriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) {
                        this.type = com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE;
                    } else if (typeDescriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor) {
                        this.type = com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM;
                    } else {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + this.proto.getTypeName() + "\" is not a type.", anonymousClass1);
                    }
                }
                if (getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    if (!(typeDescriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor)) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + this.proto.getTypeName() + "\" is not a message type.", anonymousClass1);
                    }
                    this.messageType = (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) typeDescriptor;
                    if (this.proto.hasDefaultValue()) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Messages can't have default values.", anonymousClass1);
                    }
                } else if (getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                    if (!(typeDescriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor)) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + this.proto.getTypeName() + "\" is not an enum type.", anonymousClass1);
                    }
                    this.enumType = (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor) typeDescriptor;
                } else {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Field with primitive type has type_name.", anonymousClass1);
                }
            } else if (getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE || getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Field with message or enum type missing type_name.", anonymousClass1);
            }
            if (this.proto.getOptions().getPacked() && !isPackable()) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "[packed = true] can only be specified for repeated primitive fields.", anonymousClass1);
            }
            if (this.proto.hasDefaultValue()) {
                if (isRepeated()) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Repeated fields cannot have default values.", anonymousClass1);
                }
                try {
                    switch (com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[getType().ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            this.defaultValue = java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.TextFormat.parseInt32(this.proto.getDefaultValue()));
                            break;
                        case 4:
                        case 5:
                            this.defaultValue = java.lang.Integer.valueOf(com.google.crypto.tink.shaded.protobuf.TextFormat.parseUInt32(this.proto.getDefaultValue()));
                            break;
                        case 6:
                        case 7:
                        case 8:
                            this.defaultValue = java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.TextFormat.parseInt64(this.proto.getDefaultValue()));
                            break;
                        case 9:
                        case 10:
                            this.defaultValue = java.lang.Long.valueOf(com.google.crypto.tink.shaded.protobuf.TextFormat.parseUInt64(this.proto.getDefaultValue()));
                            break;
                        case 11:
                            if (this.proto.getDefaultValue().equals("inf")) {
                                this.defaultValue = java.lang.Float.valueOf(Float.POSITIVE_INFINITY);
                                break;
                            } else if (this.proto.getDefaultValue().equals("-inf")) {
                                this.defaultValue = java.lang.Float.valueOf(Float.NEGATIVE_INFINITY);
                                break;
                            } else if (this.proto.getDefaultValue().equals("nan")) {
                                this.defaultValue = java.lang.Float.valueOf(Float.NaN);
                                break;
                            } else {
                                this.defaultValue = java.lang.Float.valueOf(this.proto.getDefaultValue());
                                break;
                            }
                        case 12:
                            if (this.proto.getDefaultValue().equals("inf")) {
                                this.defaultValue = java.lang.Double.valueOf(Double.POSITIVE_INFINITY);
                                break;
                            } else if (this.proto.getDefaultValue().equals("-inf")) {
                                this.defaultValue = java.lang.Double.valueOf(Double.NEGATIVE_INFINITY);
                                break;
                            } else if (this.proto.getDefaultValue().equals("nan")) {
                                this.defaultValue = java.lang.Double.valueOf(Double.NaN);
                                break;
                            } else {
                                this.defaultValue = java.lang.Double.valueOf(this.proto.getDefaultValue());
                                break;
                            }
                        case 13:
                            this.defaultValue = java.lang.Boolean.valueOf(this.proto.getDefaultValue());
                            break;
                        case 14:
                            this.defaultValue = this.proto.getDefaultValue();
                            break;
                        case 15:
                            try {
                                this.defaultValue = com.google.crypto.tink.shaded.protobuf.TextFormat.unescapeBytes(this.proto.getDefaultValue());
                                break;
                            } catch (com.google.crypto.tink.shaded.protobuf.TextFormat.InvalidEscapeSequenceException e) {
                                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Couldn't parse default value: " + e.getMessage(), e, anonymousClass1);
                            }
                        case 16:
                            com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor enumValueDescriptorFindValueByName = this.enumType.findValueByName(this.proto.getDefaultValue());
                            this.defaultValue = enumValueDescriptorFindValueByName;
                            if (enumValueDescriptorFindValueByName == null) {
                                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Unknown enum default value: \"" + this.proto.getDefaultValue() + '\"', anonymousClass1);
                            }
                            break;
                        case 17:
                        case 18:
                            throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Message type had default value.", anonymousClass1);
                    }
                } catch (java.lang.NumberFormatException e2) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Could not parse default value: \"" + this.proto.getDefaultValue() + '\"', e2, anonymousClass1);
                }
            } else if (isRepeated()) {
                this.defaultValue = java.util.Collections.emptyList();
            } else {
                int i = com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[getJavaType().ordinal()];
                if (i == 1) {
                    this.defaultValue = this.enumType.getValues().get(0);
                } else if (i != 2) {
                    this.defaultValue = getJavaType().defaultDefault;
                } else {
                    this.defaultValue = null;
                }
            }
            if (!isExtension()) {
                this.file.pool.addFieldByNumber(this);
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = this.containingType;
            if (descriptor != null && descriptor.getOptions().getMessageSetWireFormat()) {
                if (isExtension()) {
                    if (!isOptional() || getType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Extensions of MessageSets must be optional messages.", anonymousClass1);
                    }
                    return;
                }
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "MessageSets cannot have fields, only extensions.", anonymousClass1);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FieldDescriptorProto proto) {
            this.proto = proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite
        public com.google.crypto.tink.shaded.protobuf.MessageLite.Builder internalMergeFrom(com.google.crypto.tink.shaded.protobuf.MessageLite.Builder to, com.google.crypto.tink.shaded.protobuf.MessageLite from) {
            return ((com.google.crypto.tink.shaded.protobuf.Message.Builder) to).mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) from);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.Descriptors$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.ENUM.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = iArr2;
            try {
                iArr2[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.INT32.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SINT32.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.UINT32.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FIXED32.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.INT64.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SINT64.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.SFIXED64.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.UINT64.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FIXED64.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.FLOAT.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.DOUBLE.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BOOL.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.STRING.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BYTES.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.GROUP.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError e20) {
            }
        }
    }

    public static final class EnumDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor implements com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor> {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumDescriptorProto proto;
        private final java.util.WeakHashMap<java.lang.Integer, java.lang.ref.WeakReference<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor>> unknownValues;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor[] values;

        /* synthetic */ EnumDescriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumDescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor x2, int x3, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x4) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2, x3);
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumDescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getContainingType() {
            return this.containingType;
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumOptions getOptions() {
            return this.proto.getOptions();
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor> getValues() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.values));
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor findValueByName(final java.lang.String name) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.file.pool.findSymbol(this.fullName + '.' + name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor)) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) result;
            }
            return null;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap
        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor findValueByNumber(final int number) {
            return (com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) this.file.pool.enumValuesByNumber.get(new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair(this, number));
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor findValueByNumberCreatingIfUnknown(final int number) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor result = findValueByNumber(number);
            if (result != null) {
                return result;
            }
            synchronized (this) {
                java.lang.Integer key = new java.lang.Integer(number);
                java.lang.ref.WeakReference<com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor> reference = this.unknownValues.get(key);
                if (reference != null) {
                    result = reference.get();
                }
                if (result == null) {
                    result = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor(this.file, this, key, (com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1) null);
                    this.unknownValues.put(key, new java.lang.ref.WeakReference<>(result));
                }
            }
            return result;
        }

        int getUnknownEnumValueDescriptorCount() {
            return this.unknownValues.size();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        private EnumDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor parent, final int index) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            super(anonymousClass1);
            this.unknownValues = new java.util.WeakHashMap<>();
            this.index = index;
            this.proto = proto;
            this.fullName = com.google.crypto.tink.shaded.protobuf.Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            this.containingType = parent;
            if (proto.getValueCount() == 0) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, "Enums must contain at least one value.", anonymousClass1);
            }
            this.values = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor[proto.getValueCount()];
            for (int i = 0; i < proto.getValueCount(); i++) {
                this.values[i] = new com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor(proto.getValue(i), file, this, i, null);
            }
            file.pool.addSymbol(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumDescriptorProto proto) {
            this.proto = proto;
            int i = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor[] enumValueDescriptorArr = this.values;
                if (i >= enumValueDescriptorArr.length) {
                    return;
                }
                enumValueDescriptorArr[i].setProto(proto.getValue(i));
                i++;
            }
        }
    }

    public static final class EnumValueDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor implements com.google.crypto.tink.shaded.protobuf.Internal.EnumLite {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto proto;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor type;

        /* synthetic */ EnumValueDescriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor x2, int x3, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x4) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2, x3);
        }

        /* synthetic */ EnumValueDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x0, com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor x1, java.lang.Integer x2, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x3) {
            this(x0, x1, x2);
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
        public int getNumber() {
            return this.proto.getNumber();
        }

        public java.lang.String toString() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor getType() {
            return this.type;
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueOptions getOptions() {
            return this.proto.getOptions();
        }

        private EnumValueDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor parent, final int index) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            super(null);
            this.index = index;
            this.proto = proto;
            this.file = file;
            this.type = parent;
            this.fullName = parent.getFullName() + '.' + proto.getName();
            file.pool.addSymbol(this);
            file.pool.addEnumValueByNumber(this);
        }

        private EnumValueDescriptor(final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor parent, final java.lang.Integer number) {
            super(null);
            java.lang.String name = "UNKNOWN_ENUM_VALUE_" + parent.getName() + "_" + number;
            com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto proto = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto.newBuilder().setName(name).setNumber(number.intValue()).build();
            this.index = -1;
            this.proto = proto;
            this.file = file;
            this.type = parent;
            this.fullName = parent.getFullName() + '.' + proto.getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.EnumValueDescriptorProto proto) {
            this.proto = proto;
        }
    }

    public static final class ServiceDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor[] methods;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.ServiceDescriptorProto proto;

        /* synthetic */ ServiceDescriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.ServiceDescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, int x2, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x3) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2);
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.ServiceDescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.ServiceOptions getOptions() {
            return this.proto.getOptions();
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor> getMethods() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.methods));
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor findMethodByName(final java.lang.String name) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.file.pool.findSymbol(this.fullName + '.' + name);
            if (result != null && (result instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor)) {
                return (com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor) result;
            }
            return null;
        }

        private ServiceDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.ServiceDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final int index) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            super(null);
            this.index = index;
            this.proto = proto;
            this.fullName = com.google.crypto.tink.shaded.protobuf.Descriptors.computeFullName(file, null, proto.getName());
            this.file = file;
            this.methods = new com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor[proto.getMethodCount()];
            for (int i = 0; i < proto.getMethodCount(); i++) {
                this.methods[i] = new com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor(proto.getMethod(i), file, this, i, null);
            }
            file.pool.addSymbol(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void crossLink() throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor method : this.methods) {
                method.crossLink();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.ServiceDescriptorProto proto) {
            this.proto = proto;
            int i = 0;
            while (true) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor[] methodDescriptorArr = this.methods;
                if (i >= methodDescriptorArr.length) {
                    return;
                }
                methodDescriptorArr[i].setProto(proto.getMethod(i));
                i++;
            }
        }
    }

    public static final class MethodDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor inputType;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor outputType;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MethodDescriptorProto proto;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor service;

        /* synthetic */ MethodDescriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MethodDescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor x2, int x3, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x4) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2, x3);
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MethodDescriptorProto toProto() {
            return this.proto;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor getService() {
            return this.service;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getInputType() {
            return this.inputType;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getOutputType() {
            return this.outputType;
        }

        public boolean isClientStreaming() {
            return this.proto.getClientStreaming();
        }

        public boolean isServerStreaming() {
            return this.proto.getServerStreaming();
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MethodOptions getOptions() {
            return this.proto.getOptions();
        }

        private MethodDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MethodDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor parent, final int index) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            super(null);
            this.index = index;
            this.proto = proto;
            this.file = file;
            this.service = parent;
            this.fullName = parent.getFullName() + '.' + proto.getName();
            file.pool.addSymbol(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void crossLink() throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor input = this.file.pool.lookupSymbol(this.proto.getInputType(), this, com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY);
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            if (!(input instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor)) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + this.proto.getInputType() + "\" is not a message type.", anonymousClass1);
            }
            this.inputType = (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) input;
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor output = this.file.pool.lookupSymbol(this.proto.getOutputType(), this, com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY);
            if (!(output instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor)) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(this, '\"' + this.proto.getOutputType() + "\" is not a message type.", anonymousClass1);
            }
            this.outputType = (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) output;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.MethodDescriptorProto proto) {
            this.proto = proto;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String computeFullName(final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor parent, final java.lang.String name) {
        if (parent != null) {
            return parent.getFullName() + '.' + name;
        }
        java.lang.String packageName = file.getPackage();
        if (!packageName.isEmpty()) {
            return packageName + '.' + name;
        }
        return name;
    }

    public static abstract class GenericDescriptor {
        public abstract com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile();

        public abstract java.lang.String getFullName();

        public abstract java.lang.String getName();

        public abstract com.google.crypto.tink.shaded.protobuf.Message toProto();

        /* synthetic */ GenericDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x0) {
            this();
        }

        private GenericDescriptor() {
        }
    }

    public static class DescriptorValidationException extends java.lang.Exception {
        private static final long serialVersionUID = 5750205775490483148L;
        private final java.lang.String description;
        private final java.lang.String name;
        private final com.google.crypto.tink.shaded.protobuf.Message proto;

        /* synthetic */ DescriptorValidationException(com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x0, java.lang.String x1, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x2) {
            this(x0, x1);
        }

        /* synthetic */ DescriptorValidationException(com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor x0, java.lang.String x1, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x2) {
            this(x0, x1);
        }

        /* synthetic */ DescriptorValidationException(com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor x0, java.lang.String x1, java.lang.Throwable x2, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x3) {
            this(x0, x1, x2);
        }

        public java.lang.String getProblemSymbolName() {
            return this.name;
        }

        public com.google.crypto.tink.shaded.protobuf.Message getProblemProto() {
            return this.proto;
        }

        public java.lang.String getDescription() {
            return this.description;
        }

        private DescriptorValidationException(final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor problemDescriptor, final java.lang.String description) {
            super(problemDescriptor.getFullName() + ": " + description);
            this.name = problemDescriptor.getFullName();
            this.proto = problemDescriptor.toProto();
            this.description = description;
        }

        private DescriptorValidationException(final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor problemDescriptor, final java.lang.String description, final java.lang.Throwable cause) {
            this(problemDescriptor, description);
            initCause(cause);
        }

        private DescriptorValidationException(final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor problemDescriptor, final java.lang.String description) {
            super(problemDescriptor.getName() + ": " + description);
            this.name = problemDescriptor.getName();
            this.proto = problemDescriptor.toProto();
            this.description = description;
        }
    }

    private static final class DescriptorPool {
        private boolean allowUnknownDependencies;
        private final java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor> descriptorsByName = new java.util.HashMap();
        private final java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fieldsByNumber = new java.util.HashMap();
        private final java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair, com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor> enumValuesByNumber = new java.util.HashMap();
        private final java.util.Set<com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor> dependencies = new java.util.HashSet();

        enum SearchFilter {
            TYPES_ONLY,
            AGGREGATES_ONLY,
            ALL_SYMBOLS
        }

        DescriptorPool(final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[] dependencies, boolean allowUnknownDependencies) {
            this.allowUnknownDependencies = allowUnknownDependencies;
            for (int i = 0; i < dependencies.length; i++) {
                this.dependencies.add(dependencies[i]);
                importPublicDependencies(dependencies[i]);
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor dependency : this.dependencies) {
                try {
                    addPackage(dependency.getPackage(), dependency);
                } catch (com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException e) {
                    throw new java.lang.AssertionError(e);
                }
            }
        }

        private void importPublicDependencies(final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file) {
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor dependency : file.getPublicDependencies()) {
                if (this.dependencies.add(dependency)) {
                    importPublicDependencies(dependency);
                }
            }
        }

        com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor findSymbol(final java.lang.String fullName) {
            return findSymbol(fullName, com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS);
        }

        com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor findSymbol(final java.lang.String fullName, final com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter filter) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result = this.descriptorsByName.get(fullName);
            if (result != null && (filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS || ((filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY && isType(result)) || (filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY && isAggregate(result))))) {
                return result;
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor dependency : this.dependencies) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result2 = dependency.pool.descriptorsByName.get(fullName);
                if (result2 != null && (filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS || ((filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY && isType(result2)) || (filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY && isAggregate(result2))))) {
                    return result2;
                }
            }
            return null;
        }

        boolean isType(com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor descriptor) {
            return (descriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) || (descriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor);
        }

        boolean isAggregate(com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor descriptor) {
            return (descriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor) || (descriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor) || (descriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.PackageDescriptor) || (descriptor instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor);
        }

        com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor lookupSymbol(final java.lang.String name, final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor relativeTo, final com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter filter) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            java.lang.String firstPart;
            java.lang.String fullname;
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result;
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result2;
            if (name.startsWith(".")) {
                fullname = name.substring(1);
                result = findSymbol(fullname, filter);
            } else {
                int firstPartLength = name.indexOf(46);
                if (firstPartLength == -1) {
                    firstPart = name;
                } else {
                    firstPart = name.substring(0, firstPartLength);
                }
                java.lang.StringBuilder scopeToTry = new java.lang.StringBuilder(relativeTo.getFullName());
                while (true) {
                    int dotpos = scopeToTry.lastIndexOf(".");
                    if (dotpos == -1) {
                        fullname = name;
                        com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result3 = findSymbol(name, filter);
                        result = result3;
                        break;
                    }
                    scopeToTry.setLength(dotpos + 1);
                    scopeToTry.append(firstPart);
                    com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result4 = findSymbol(scopeToTry.toString(), com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY);
                    if (result4 != null) {
                        if (firstPartLength == -1) {
                            result2 = result4;
                        } else {
                            scopeToTry.setLength(dotpos + 1);
                            scopeToTry.append(name);
                            result2 = findSymbol(scopeToTry.toString(), filter);
                        }
                        java.lang.String fullname2 = scopeToTry.toString();
                        result = result2;
                        fullname = fullname2;
                    } else {
                        scopeToTry.setLength(dotpos);
                    }
                }
            }
            if (result == null) {
                if (this.allowUnknownDependencies && filter == com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY) {
                    com.google.crypto.tink.shaded.protobuf.Descriptors.logger.warning("The descriptor for message type \"" + name + "\" can not be found and a placeholder is created for it");
                    com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor result5 = new com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor(fullname);
                    this.dependencies.add(result5.getFile());
                    return result5;
                }
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(relativeTo, '\"' + name + "\" is not defined.", (com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1) null);
            }
            return result;
        }

        void addSymbol(final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor descriptor) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            validateSymbolName(descriptor);
            java.lang.String fullName = descriptor.getFullName();
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor old = this.descriptorsByName.put(fullName, descriptor);
            if (old != null) {
                this.descriptorsByName.put(fullName, old);
                com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
                if (descriptor.getFile() == old.getFile()) {
                    int dotpos = fullName.lastIndexOf(46);
                    if (dotpos == -1) {
                        throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(descriptor, '\"' + fullName + "\" is already defined.", anonymousClass1);
                    }
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(descriptor, '\"' + fullName.substring(dotpos + 1) + "\" is already defined in \"" + fullName.substring(0, dotpos) + "\".", anonymousClass1);
                }
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(descriptor, '\"' + fullName + "\" is already defined in file \"" + old.getFile().getName() + "\".", anonymousClass1);
            }
        }

        private static final class PackageDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor {
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
            private final java.lang.String fullName;
            private final java.lang.String name;

            @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
            public com.google.crypto.tink.shaded.protobuf.Message toProto() {
                return this.file.toProto();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
            public java.lang.String getName() {
                return this.name;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
            public java.lang.String getFullName() {
                return this.fullName;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
            public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
                return this.file;
            }

            PackageDescriptor(final java.lang.String name, final java.lang.String fullName, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file) {
                super(null);
                this.file = file;
                this.fullName = fullName;
                this.name = name;
            }
        }

        void addPackage(final java.lang.String fullName, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            java.lang.String name;
            int dotpos = fullName.lastIndexOf(46);
            if (dotpos == -1) {
                name = fullName;
            } else {
                addPackage(fullName.substring(0, dotpos), file);
                name = fullName.substring(dotpos + 1);
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor old = this.descriptorsByName.put(fullName, new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.PackageDescriptor(name, fullName, file));
            if (old != null) {
                this.descriptorsByName.put(fullName, old);
                if (!(old instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.PackageDescriptor)) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(file, '\"' + name + "\" is already defined (as something other than a package) in file \"" + old.getFile().getName() + "\".", (com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1) null);
                }
            }
        }

        private static final class DescriptorIntPair {
            private final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor descriptor;
            private final int number;

            DescriptorIntPair(final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor descriptor, final int number) {
                this.descriptor = descriptor;
                this.number = number;
            }

            public int hashCode() {
                return (this.descriptor.hashCode() * 65535) + this.number;
            }

            public boolean equals(final java.lang.Object obj) {
                if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair)) {
                    return false;
                }
                com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair other = (com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair) obj;
                return this.descriptor == other.descriptor && this.number == other.number;
            }
        }

        void addFieldByNumber(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair key = new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair(field.getContainingType(), field.getNumber());
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor old = this.fieldsByNumber.put(key, field);
            if (old != null) {
                this.fieldsByNumber.put(key, old);
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(field, "Field number " + field.getNumber() + " has already been used in \"" + field.getContainingType().getFullName() + "\" by field \"" + old.getName() + "\".", (com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1) null);
            }
        }

        void addEnumValueByNumber(final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor value) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair key = new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorPool.DescriptorIntPair(value.getType(), value.getNumber());
            com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor old = this.enumValuesByNumber.put(key, value);
            if (old != null) {
                this.enumValuesByNumber.put(key, old);
            }
        }

        static void validateSymbolName(final com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor descriptor) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            java.lang.String name = descriptor.getName();
            com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 anonymousClass1 = null;
            if (name.length() == 0) {
                throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(descriptor, "Missing name.", anonymousClass1);
            }
            for (int i = 0; i < name.length(); i++) {
                char c = name.charAt(i);
                if (('a' > c || c > 'z') && (('A' > c || c > 'Z') && c != '_' && ('0' > c || c > '9' || i <= 0))) {
                    throw new com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException(descriptor, '\"' + name + "\" is not a valid identifier.", anonymousClass1);
                }
            }
        }
    }

    public static final class OneofDescriptor extends com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor {
        private com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType;
        private int fieldCount;
        private com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fields;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file;
        private final java.lang.String fullName;
        private final int index;
        private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.OneofDescriptorProto proto;

        /* synthetic */ OneofDescriptor(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.OneofDescriptorProto x0, com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor x1, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor x2, int x3, com.google.crypto.tink.shaded.protobuf.Descriptors.AnonymousClass1 x4) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            this(x0, x1, x2, x3);
        }

        static /* synthetic */ int access$2008(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor x0) {
            int i = x0.fieldCount;
            x0.fieldCount = i + 1;
            return i;
        }

        public int getIndex() {
            return this.index;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getName() {
            return this.proto.getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public java.lang.String getFullName() {
            return this.fullName;
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getContainingType() {
            return this.containingType;
        }

        public int getFieldCount() {
            return this.fieldCount;
        }

        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.OneofOptions getOptions() {
            return this.proto.getOptions();
        }

        public boolean isSynthetic() {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.fields;
            return fieldDescriptorArr.length == 1 && fieldDescriptorArr[0].isProto3Optional;
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> getFields() {
            return java.util.Collections.unmodifiableList(java.util.Arrays.asList(this.fields));
        }

        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getField(int index) {
            return this.fields[index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Descriptors.GenericDescriptor
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.OneofDescriptorProto toProto() {
            return this.proto;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProto(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.OneofDescriptorProto proto) {
            this.proto = proto;
        }

        private OneofDescriptor(final com.google.crypto.tink.shaded.protobuf.DescriptorProtos.OneofDescriptorProto proto, final com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file, final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor parent, final int index) throws com.google.crypto.tink.shaded.protobuf.Descriptors.DescriptorValidationException {
            super(null);
            this.proto = proto;
            this.fullName = com.google.crypto.tink.shaded.protobuf.Descriptors.computeFullName(file, parent, proto.getName());
            this.file = file;
            this.index = index;
            this.containingType = parent;
            this.fieldCount = 0;
        }
    }
}
