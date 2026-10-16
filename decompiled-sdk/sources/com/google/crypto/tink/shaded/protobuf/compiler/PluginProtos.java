package com.google.crypto.tink.shaded.protobuf.compiler;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PluginProtos {
    private static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor descriptor;
    private static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
    private static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable;
    private static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
    private static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable;
    private static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
    private static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable;
    private static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_compiler_Version_descriptor;
    private static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_Version_fieldAccessorTable;

    public interface CodeGeneratorRequestOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
        com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version getCompilerVersion();

        com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder getCompilerVersionOrBuilder();

        java.lang.String getFileToGenerate(int index);

        com.google.crypto.tink.shaded.protobuf.ByteString getFileToGenerateBytes(int index);

        int getFileToGenerateCount();

        java.util.List<java.lang.String> getFileToGenerateList();

        java.lang.String getParameter();

        com.google.crypto.tink.shaded.protobuf.ByteString getParameterBytes();

        com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto getProtoFile(int index);

        int getProtoFileCount();

        java.util.List<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto> getProtoFileList();

        com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int index);

        java.util.List<? extends com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileOrBuilderList();

        boolean hasCompilerVersion();

        boolean hasParameter();
    }

    public interface CodeGeneratorResponseOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
        java.lang.String getError();

        com.google.crypto.tink.shaded.protobuf.ByteString getErrorBytes();

        com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File getFile(int index);

        int getFileCount();

        java.util.List<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> getFileList();

        com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder getFileOrBuilder(int index);

        java.util.List<? extends com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> getFileOrBuilderList();

        long getSupportedFeatures();

        boolean hasError();

        boolean hasSupportedFeatures();
    }

    public interface VersionOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
        int getMajor();

        int getMinor();

        int getPatch();

        java.lang.String getSuffix();

        com.google.crypto.tink.shaded.protobuf.ByteString getSuffixBytes();

        boolean hasMajor();

        boolean hasMinor();

        boolean hasPatch();

        boolean hasSuffix();
    }

    private PluginProtos() {
    }

    public static void registerAllExtensions(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry) {
    }

    public static void registerAllExtensions(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry) {
        registerAllExtensions((com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) registry);
    }

    public static final class Version extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder {
        public static final int MAJOR_FIELD_NUMBER = 1;
        public static final int MINOR_FIELD_NUMBER = 2;
        public static final int PATCH_FIELD_NUMBER = 3;
        public static final int SUFFIX_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private int major_;
        private byte memoizedIsInitialized;
        private int minor_;
        private int patch_;
        private volatile java.lang.Object suffix_;
        private static final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version();

        @java.lang.Deprecated
        public static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version>() { // from class: com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.1
            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version(input, extensionRegistry);
            }
        };

        private Version(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Version() {
            this.memoizedIsInitialized = (byte) -1;
            this.suffix_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private Version(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
            boolean done = false;
            while (!done) {
                try {
                    try {
                        try {
                            int tag = input.readTag();
                            if (tag == 0) {
                                done = true;
                            } else if (tag == 8) {
                                this.bitField0_ |= 1;
                                this.major_ = input.readInt32();
                            } else if (tag == 16) {
                                this.bitField0_ |= 2;
                                this.minor_ = input.readInt32();
                            } else if (tag == 24) {
                                this.bitField0_ |= 4;
                                this.patch_ = input.readInt32();
                            } else if (tag == 34) {
                                com.google.crypto.tink.shaded.protobuf.ByteString bs = input.readBytes();
                                this.bitField0_ = 8 | this.bitField0_;
                                this.suffix_ = bs;
                            } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        }
                    } catch (java.io.IOException e2) {
                        throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } finally {
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder.class);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public boolean hasMajor() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public int getMajor() {
            return this.major_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public boolean hasMinor() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public int getMinor() {
            return this.minor_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public boolean hasPatch() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public int getPatch() {
            return this.patch_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public boolean hasSuffix() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public java.lang.String getSuffix() {
            java.lang.Object ref = this.suffix_;
            if (ref instanceof java.lang.String) {
                return (java.lang.String) ref;
            }
            com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            java.lang.String s = bs.toStringUtf8();
            if (bs.isValidUtf8()) {
                this.suffix_ = s;
            }
            return s;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getSuffixBytes() {
            java.lang.Object ref = this.suffix_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.suffix_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
        public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            if ((this.bitField0_ & 1) != 0) {
                output.writeInt32(1, this.major_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeInt32(2, this.minor_);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeInt32(3, this.patch_);
            }
            if ((this.bitField0_ & 8) != 0) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 4, this.suffix_);
            }
            this.unknownFields.writeTo(output);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
        public int getSerializedSize() {
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            int size2 = (this.bitField0_ & 1) != 0 ? 0 + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(1, this.major_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(2, this.minor_);
            }
            if ((this.bitField0_ & 4) != 0) {
                size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeInt32Size(3, this.patch_);
            }
            if ((this.bitField0_ & 8) != 0) {
                size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(4, this.suffix_);
            }
            int size3 = size2 + this.unknownFields.getSerializedSize();
            this.memoizedSize = size3;
            return size3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
        public boolean equals(final java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version)) {
                return super.equals(obj);
            }
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version other = (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) obj;
            if (hasMajor() != other.hasMajor()) {
                return false;
            }
            if ((hasMajor() && getMajor() != other.getMajor()) || hasMinor() != other.hasMinor()) {
                return false;
            }
            if ((hasMinor() && getMinor() != other.getMinor()) || hasPatch() != other.hasPatch()) {
                return false;
            }
            if ((!hasPatch() || getPatch() == other.getPatch()) && hasSuffix() == other.hasSuffix()) {
                return (!hasSuffix() || getSuffix().equals(other.getSuffix())) && this.unknownFields.equals(other.unknownFields);
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int hash = (41 * 19) + getDescriptor().hashCode();
            if (hasMajor()) {
                hash = (((hash * 37) + 1) * 53) + getMajor();
            }
            if (hasMinor()) {
                hash = (((hash * 37) + 2) * 53) + getMinor();
            }
            if (hasPatch()) {
                hash = (((hash * 37) + 3) * 53) + getPatch();
            }
            if (hasSuffix()) {
                hash = (((hash * 37) + 4) * 53) + getSuffix().hashCode();
            }
            int hash2 = (hash * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = hash2;
            return hash2;
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder newBuilderForType() {
            return newBuilder();
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder() : new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder builder = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder(parent);
            return builder;
        }

        public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder> implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder {
            private int bitField0_;
            private int major_;
            private int minor_;
            private int patch_;
            private java.lang.Object suffix_;

            public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
            protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder.class);
            }

            private Builder() {
                this.suffix_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
                super(parent);
                this.suffix_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.alwaysUseFieldBuilders;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clear() {
                super.clear();
                this.major_ = 0;
                int i = this.bitField0_ & (-2);
                this.bitField0_ = i;
                this.minor_ = 0;
                int i2 = i & (-3);
                this.bitField0_ = i2;
                this.patch_ = 0;
                int i3 = i2 & (-5);
                this.bitField0_ = i3;
                this.suffix_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.bitField0_ = i3 & (-9);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version getDefaultInstanceForType() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version build() {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
                }
                return result;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version buildPartial() {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version result = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version(this);
                int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 1) != 0) {
                    result.major_ = this.major_;
                    to_bitField0_ = 0 | 1;
                }
                if ((from_bitField0_ & 2) != 0) {
                    result.minor_ = this.minor_;
                    to_bitField0_ |= 2;
                }
                if ((from_bitField0_ & 4) != 0) {
                    result.patch_ = this.patch_;
                    to_bitField0_ |= 4;
                }
                if ((from_bitField0_ & 8) != 0) {
                    to_bitField0_ |= 8;
                }
                result.suffix_ = this.suffix_;
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder mo0clone() {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.mo0clone();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.setField(field, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.clearField(field);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.clearOneof(oneof);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.setRepeatedField(field, index, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.addRepeatedField(field, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
                if (other instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) {
                    return mergeFrom((com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) other);
                }
                super.mergeFrom(other);
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version other) {
                if (other == com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance()) {
                    return this;
                }
                if (other.hasMajor()) {
                    setMajor(other.getMajor());
                }
                if (other.hasMinor()) {
                    setMinor(other.getMinor());
                }
                if (other.hasPatch()) {
                    setPatch(other.getPatch());
                }
                if (other.hasSuffix()) {
                    this.bitField0_ |= 8;
                    this.suffix_ = other.suffix_;
                    onChanged();
                }
                mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version parsedMessage = null;
                try {
                    try {
                        parsedMessage = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.PARSER.parsePartialFrom(input, extensionRegistry);
                        return this;
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public boolean hasMajor() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public int getMajor() {
                return this.major_;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setMajor(int value) {
                this.bitField0_ |= 1;
                this.major_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clearMajor() {
                this.bitField0_ &= -2;
                this.major_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public boolean hasMinor() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public int getMinor() {
                return this.minor_;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setMinor(int value) {
                this.bitField0_ |= 2;
                this.minor_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clearMinor() {
                this.bitField0_ &= -3;
                this.minor_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public boolean hasPatch() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public int getPatch() {
                return this.patch_;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setPatch(int value) {
                this.bitField0_ |= 4;
                this.patch_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clearPatch() {
                this.bitField0_ &= -5;
                this.patch_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public boolean hasSuffix() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public java.lang.String getSuffix() {
                java.lang.Object ref = this.suffix_;
                if (!(ref instanceof java.lang.String)) {
                    com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                    java.lang.String s = bs.toStringUtf8();
                    if (bs.isValidUtf8()) {
                        this.suffix_ = s;
                    }
                    return s;
                }
                return (java.lang.String) ref;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getSuffixBytes() {
                java.lang.Object ref = this.suffix_;
                if (ref instanceof java.lang.String) {
                    com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                    this.suffix_ = b;
                    return b;
                }
                return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setSuffix(java.lang.String value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.bitField0_ |= 8;
                this.suffix_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder clearSuffix() {
                this.bitField0_ &= -9;
                this.suffix_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance().getSuffix();
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setSuffixBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.bitField0_ |= 8;
                this.suffix_ = value;
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.setUnknownFields(unknownFields);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) super.mergeUnknownFields(unknownFields);
            }
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version> parser() {
            return PARSER;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version> getParserForType() {
            return PARSER;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class CodeGeneratorRequest extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder {
        public static final int COMPILER_VERSION_FIELD_NUMBER = 3;
        public static final int FILE_TO_GENERATE_FIELD_NUMBER = 1;
        public static final int PARAMETER_FIELD_NUMBER = 2;
        public static final int PROTO_FILE_FIELD_NUMBER = 15;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version compilerVersion_;
        private com.google.crypto.tink.shaded.protobuf.LazyStringList fileToGenerate_;
        private byte memoizedIsInitialized;
        private volatile java.lang.Object parameter_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto> protoFile_;
        private static final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest();

        @java.lang.Deprecated
        public static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest>() { // from class: com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.1
            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest(input, extensionRegistry);
            }
        };

        private CodeGeneratorRequest(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CodeGeneratorRequest() {
            this.memoizedIsInitialized = (byte) -1;
            this.fileToGenerate_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
            this.parameter_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.protoFile_ = java.util.Collections.emptyList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private CodeGeneratorRequest(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new java.lang.NullPointerException();
            }
            int mutable_bitField0_ = 0;
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
            boolean done = false;
            while (!done) {
                try {
                    try {
                        int tag = input.readTag();
                        if (tag == 0) {
                            done = true;
                        } else if (tag == 10) {
                            com.google.crypto.tink.shaded.protobuf.ByteString bs = input.readBytes();
                            if ((mutable_bitField0_ & 1) == 0) {
                                this.fileToGenerate_ = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList();
                                mutable_bitField0_ |= 1;
                            }
                            this.fileToGenerate_.add(bs);
                        } else if (tag == 18) {
                            com.google.crypto.tink.shaded.protobuf.ByteString bs2 = input.readBytes();
                            this.bitField0_ |= 1;
                            this.parameter_ = bs2;
                        } else if (tag == 26) {
                            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder subBuilder = (this.bitField0_ & 2) != 0 ? this.compilerVersion_.toBuilder() : null;
                            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version version = (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) input.readMessage(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.PARSER, extensionRegistry);
                            this.compilerVersion_ = version;
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(version);
                                this.compilerVersion_ = subBuilder.buildPartial();
                            }
                            this.bitField0_ |= 2;
                        } else if (tag == 122) {
                            if ((mutable_bitField0_ & 4) == 0) {
                                this.protoFile_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 4;
                            }
                            this.protoFile_.add((com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto) input.readMessage(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.PARSER, extensionRegistry));
                        } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                            done = true;
                        }
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (java.io.IOException e2) {
                        throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((mutable_bitField0_ & 1) != 0) {
                        this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
                    }
                    if ((mutable_bitField0_ & 4) != 0) {
                        this.protoFile_ = java.util.Collections.unmodifiableList(this.protoFile_);
                    }
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder.class);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ProtocolStringList getFileToGenerateList() {
            return this.fileToGenerate_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public int getFileToGenerateCount() {
            return this.fileToGenerate_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public java.lang.String getFileToGenerate(int index) {
            return (java.lang.String) this.fileToGenerate_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getFileToGenerateBytes(int index) {
            return this.fileToGenerate_.getByteString(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public boolean hasParameter() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public java.lang.String getParameter() {
            java.lang.Object ref = this.parameter_;
            if (ref instanceof java.lang.String) {
                return (java.lang.String) ref;
            }
            com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            java.lang.String s = bs.toStringUtf8();
            if (bs.isValidUtf8()) {
                this.parameter_ = s;
            }
            return s;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getParameterBytes() {
            java.lang.Object ref = this.parameter_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.parameter_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto> getProtoFileList() {
            return this.protoFile_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileOrBuilderList() {
            return this.protoFile_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public int getProtoFileCount() {
            return this.protoFile_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto getProtoFile(int index) {
            return this.protoFile_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int index) {
            return this.protoFile_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public boolean hasCompilerVersion() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version getCompilerVersion() {
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version version = this.compilerVersion_;
            return version == null ? com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance() : version;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder getCompilerVersionOrBuilder() {
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version version = this.compilerVersion_;
            return version == null ? com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance() : version;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            for (int i = 0; i < getProtoFileCount(); i++) {
                if (!getProtoFile(i).isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
        public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            for (int i = 0; i < this.fileToGenerate_.size(); i++) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 1, this.fileToGenerate_.getRaw(i));
            }
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 2, this.parameter_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeMessage(3, getCompilerVersion());
            }
            for (int i3 = 0; i3 < this.protoFile_.size(); i3++) {
                output.writeMessage(15, this.protoFile_.get(i3));
            }
            this.unknownFields.writeTo(output);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
        public int getSerializedSize() {
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            int dataSize = 0;
            for (int i = 0; i < this.fileToGenerate_.size(); i++) {
                dataSize += computeStringSizeNoTag(this.fileToGenerate_.getRaw(i));
            }
            int size2 = 0 + dataSize + (getFileToGenerateList().size() * 1);
            int dataSize2 = this.bitField0_;
            if ((dataSize2 & 1) != 0) {
                size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(2, this.parameter_);
            }
            if ((this.bitField0_ & 2) != 0) {
                size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(3, getCompilerVersion());
            }
            for (int i2 = 0; i2 < this.protoFile_.size(); i2++) {
                size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(15, this.protoFile_.get(i2));
            }
            int size3 = size2 + this.unknownFields.getSerializedSize();
            this.memoizedSize = size3;
            return size3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
        public boolean equals(final java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest)) {
                return super.equals(obj);
            }
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest other = (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) obj;
            if (!getFileToGenerateList().equals(other.getFileToGenerateList()) || hasParameter() != other.hasParameter()) {
                return false;
            }
            if ((!hasParameter() || getParameter().equals(other.getParameter())) && getProtoFileList().equals(other.getProtoFileList()) && hasCompilerVersion() == other.hasCompilerVersion()) {
                return (!hasCompilerVersion() || getCompilerVersion().equals(other.getCompilerVersion())) && this.unknownFields.equals(other.unknownFields);
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int hash = (41 * 19) + getDescriptor().hashCode();
            if (getFileToGenerateCount() > 0) {
                hash = (((hash * 37) + 1) * 53) + getFileToGenerateList().hashCode();
            }
            if (hasParameter()) {
                hash = (((hash * 37) + 2) * 53) + getParameter().hashCode();
            }
            if (getProtoFileCount() > 0) {
                hash = (((hash * 37) + 15) * 53) + getProtoFileList().hashCode();
            }
            if (hasCompilerVersion()) {
                hash = (((hash * 37) + 3) * 53) + getCompilerVersion().hashCode();
            }
            int hash2 = (hash * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = hash2;
            return hash2;
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder newBuilderForType() {
            return newBuilder();
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder() : new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder builder = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder(parent);
            return builder;
        }

        public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder> implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder {
            private int bitField0_;
            private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> compilerVersionBuilder_;
            private com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version compilerVersion_;
            private com.google.crypto.tink.shaded.protobuf.LazyStringList fileToGenerate_;
            private java.lang.Object parameter_;
            private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> protoFileBuilder_;
            private java.util.List<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto> protoFile_;

            public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
            protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder.class);
            }

            private Builder() {
                this.fileToGenerate_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
                this.parameter_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.protoFile_ = java.util.Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
                super(parent);
                this.fileToGenerate_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
                this.parameter_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.protoFile_ = java.util.Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.alwaysUseFieldBuilders) {
                    getProtoFileFieldBuilder();
                    getCompilerVersionFieldBuilder();
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clear() {
                super.clear();
                this.fileToGenerate_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
                int i = this.bitField0_ & (-2);
                this.bitField0_ = i;
                this.parameter_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.bitField0_ = i & (-3);
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.protoFile_ = java.util.Collections.emptyList();
                    this.bitField0_ &= -5;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.compilerVersion_ = null;
                } else {
                    singleFieldBuilderV3.clear();
                }
                this.bitField0_ &= -9;
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest getDefaultInstanceForType() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.getDefaultInstance();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest build() {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
                }
                return result;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest buildPartial() {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest result = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest(this);
                int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((this.bitField0_ & 1) != 0) {
                    this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                result.fileToGenerate_ = this.fileToGenerate_;
                if ((from_bitField0_ & 2) != 0) {
                    to_bitField0_ = 0 | 1;
                }
                result.parameter_ = this.parameter_;
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    result.protoFile_ = repeatedFieldBuilderV3.build();
                } else {
                    if ((this.bitField0_ & 4) != 0) {
                        this.protoFile_ = java.util.Collections.unmodifiableList(this.protoFile_);
                        this.bitField0_ &= -5;
                    }
                    result.protoFile_ = this.protoFile_;
                }
                if ((from_bitField0_ & 8) != 0) {
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        result.compilerVersion_ = this.compilerVersion_;
                    } else {
                        result.compilerVersion_ = (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) singleFieldBuilderV3.build();
                    }
                    to_bitField0_ |= 2;
                }
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mo0clone() {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.mo0clone();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.setField(field, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.clearField(field);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.clearOneof(oneof);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.setRepeatedField(field, index, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.addRepeatedField(field, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
                if (other instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) {
                    return mergeFrom((com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest) other);
                }
                super.mergeFrom(other);
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest other) {
                if (other == com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.getDefaultInstance()) {
                    return this;
                }
                if (!other.fileToGenerate_.isEmpty()) {
                    if (this.fileToGenerate_.isEmpty()) {
                        this.fileToGenerate_ = other.fileToGenerate_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureFileToGenerateIsMutable();
                        this.fileToGenerate_.addAll(other.fileToGenerate_);
                    }
                    onChanged();
                }
                if (other.hasParameter()) {
                    this.bitField0_ |= 2;
                    this.parameter_ = other.parameter_;
                    onChanged();
                }
                if (this.protoFileBuilder_ == null) {
                    if (!other.protoFile_.isEmpty()) {
                        if (this.protoFile_.isEmpty()) {
                            this.protoFile_ = other.protoFile_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureProtoFileIsMutable();
                            this.protoFile_.addAll(other.protoFile_);
                        }
                        onChanged();
                    }
                } else if (!other.protoFile_.isEmpty()) {
                    if (!this.protoFileBuilder_.isEmpty()) {
                        this.protoFileBuilder_.addAllMessages(other.protoFile_);
                    } else {
                        this.protoFileBuilder_.dispose();
                        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> protoFileFieldBuilder = null;
                        this.protoFileBuilder_ = null;
                        this.protoFile_ = other.protoFile_;
                        this.bitField0_ &= -5;
                        if (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.alwaysUseFieldBuilders) {
                            protoFileFieldBuilder = getProtoFileFieldBuilder();
                        }
                        this.protoFileBuilder_ = protoFileFieldBuilder;
                    }
                }
                if (other.hasCompilerVersion()) {
                    mergeCompilerVersion(other.getCompilerVersion());
                }
                mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                for (int i = 0; i < getProtoFileCount(); i++) {
                    if (!getProtoFile(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest parsedMessage = null;
                try {
                    try {
                        parsedMessage = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.PARSER.parsePartialFrom(input, extensionRegistry);
                        return this;
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
            }

            private void ensureFileToGenerateIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.fileToGenerate_ = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList(this.fileToGenerate_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ProtocolStringList getFileToGenerateList() {
                return this.fileToGenerate_.getUnmodifiableView();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public int getFileToGenerateCount() {
                return this.fileToGenerate_.size();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public java.lang.String getFileToGenerate(int index) {
                return (java.lang.String) this.fileToGenerate_.get(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getFileToGenerateBytes(int index) {
                return this.fileToGenerate_.getByteString(index);
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setFileToGenerate(int index, java.lang.String value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureFileToGenerateIsMutable();
                this.fileToGenerate_.set(index, value);
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addFileToGenerate(java.lang.String value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureFileToGenerateIsMutable();
                this.fileToGenerate_.add(value);
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addAllFileToGenerate(java.lang.Iterable<java.lang.String> values) {
                ensureFileToGenerateIsMutable();
                com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.fileToGenerate_);
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clearFileToGenerate() {
                this.fileToGenerate_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addFileToGenerateBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureFileToGenerateIsMutable();
                this.fileToGenerate_.add(value);
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public boolean hasParameter() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public java.lang.String getParameter() {
                java.lang.Object ref = this.parameter_;
                if (!(ref instanceof java.lang.String)) {
                    com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                    java.lang.String s = bs.toStringUtf8();
                    if (bs.isValidUtf8()) {
                        this.parameter_ = s;
                    }
                    return s;
                }
                return (java.lang.String) ref;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getParameterBytes() {
                java.lang.Object ref = this.parameter_;
                if (ref instanceof java.lang.String) {
                    com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                    this.parameter_ = b;
                    return b;
                }
                return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setParameter(java.lang.String value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.bitField0_ |= 2;
                this.parameter_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clearParameter() {
                this.bitField0_ &= -3;
                this.parameter_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.getDefaultInstance().getParameter();
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setParameterBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.bitField0_ |= 2;
                this.parameter_ = value;
                onChanged();
                return this;
            }

            private void ensureProtoFileIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.protoFile_ = new java.util.ArrayList(this.protoFile_);
                    this.bitField0_ |= 4;
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public java.util.List<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto> getProtoFileList() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return java.util.Collections.unmodifiableList(this.protoFile_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public int getProtoFileCount() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.protoFile_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto getProtoFile(int index) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.protoFile_.get(index);
                }
                return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto) repeatedFieldBuilderV3.getMessage(index);
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setProtoFile(int index, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto value) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    ensureProtoFileIsMutable();
                    this.protoFile_.set(index, value);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(index, value);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setProtoFile(int index, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureProtoFileIsMutable();
                    this.protoFile_.set(index, builderForValue.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addProtoFile(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto value) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    ensureProtoFileIsMutable();
                    this.protoFile_.add(value);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(value);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addProtoFile(int index, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto value) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    ensureProtoFileIsMutable();
                    this.protoFile_.add(index, value);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(index, value);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addProtoFile(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureProtoFileIsMutable();
                    this.protoFile_.add(builderForValue.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builderForValue.build());
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addProtoFile(int index, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureProtoFileIsMutable();
                    this.protoFile_.add(index, builderForValue.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder addAllProtoFile(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto> values) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureProtoFileIsMutable();
                    com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.protoFile_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(values);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clearProtoFile() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.protoFile_ = java.util.Collections.emptyList();
                    this.bitField0_ &= -5;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder removeProtoFile(int index) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureProtoFileIsMutable();
                    this.protoFile_.remove(index);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(index);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder getProtoFileBuilder(int index) {
                return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder) getProtoFileFieldBuilder().getBuilder(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int index) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.protoFile_.get(index);
                }
                return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileOrBuilderList() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> repeatedFieldBuilderV3 = this.protoFileBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return java.util.Collections.unmodifiableList(this.protoFile_);
            }

            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder() {
                return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder) getProtoFileFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.getDefaultInstance());
            }

            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder(int index) {
                return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder) getProtoFileFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.getDefaultInstance());
            }

            public java.util.List<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder> getProtoFileBuilderList() {
                return getProtoFileFieldBuilder().getBuilderList();
            }

            private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProto.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileFieldBuilder() {
                if (this.protoFileBuilder_ == null) {
                    this.protoFileBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.protoFile_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    this.protoFile_ = null;
                }
                return this.protoFileBuilder_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public boolean hasCompilerVersion() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version getCompilerVersion() {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version version = this.compilerVersion_;
                    return version == null ? com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance() : version;
                }
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version) singleFieldBuilderV3.getMessage();
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setCompilerVersion(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version value) {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.compilerVersion_ = value;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(value);
                }
                this.bitField0_ |= 8;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setCompilerVersion(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.compilerVersion_ = builderForValue.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builderForValue.build());
                }
                this.bitField0_ |= 8;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mergeCompilerVersion(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version value) {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version version;
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 8) != 0 && (version = this.compilerVersion_) != null && version != com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance()) {
                        this.compilerVersion_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.newBuilder(this.compilerVersion_).mergeFrom(value).buildPartial();
                    } else {
                        this.compilerVersion_ = value;
                    }
                    onChanged();
                } else {
                    singleFieldBuilderV3.mergeFrom(value);
                }
                this.bitField0_ |= 8;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder clearCompilerVersion() {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.compilerVersion_ = null;
                    onChanged();
                } else {
                    singleFieldBuilderV3.clear();
                }
                this.bitField0_ &= -9;
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder getCompilerVersionBuilder() {
                this.bitField0_ |= 8;
                onChanged();
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder) getCompilerVersionFieldBuilder().getBuilder();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequestOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder getCompilerVersionOrBuilder() {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> singleFieldBuilderV3 = this.compilerVersionBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version version = this.compilerVersion_;
                if (version != null) {
                    return version;
                }
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.getDefaultInstance();
            }

            private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.Version.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.VersionOrBuilder> getCompilerVersionFieldBuilder() {
                if (this.compilerVersionBuilder_ == null) {
                    this.compilerVersionBuilder_ = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>(getCompilerVersion(), getParentForChildren(), isClean());
                    this.compilerVersion_ = null;
                }
                return this.compilerVersionBuilder_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.setUnknownFields(unknownFields);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest.Builder) super.mergeUnknownFields(unknownFields);
            }
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest> parser() {
            return PARSER;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest> getParserForType() {
            return PARSER;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorRequest getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class CodeGeneratorResponse extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder {
        public static final int ERROR_FIELD_NUMBER = 1;
        public static final int FILE_FIELD_NUMBER = 15;
        public static final int SUPPORTED_FEATURES_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private volatile java.lang.Object error_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> file_;
        private byte memoizedIsInitialized;
        private long supportedFeatures_;
        private static final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse();

        @java.lang.Deprecated
        public static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse>() { // from class: com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.1
            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse(input, extensionRegistry);
            }
        };

        public interface FileOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
            java.lang.String getContent();

            com.google.crypto.tink.shaded.protobuf.ByteString getContentBytes();

            com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo();

            com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder();

            java.lang.String getInsertionPoint();

            com.google.crypto.tink.shaded.protobuf.ByteString getInsertionPointBytes();

            java.lang.String getName();

            com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes();

            boolean hasContent();

            boolean hasGeneratedCodeInfo();

            boolean hasInsertionPoint();

            boolean hasName();
        }

        private CodeGeneratorResponse(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CodeGeneratorResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.error_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.file_ = java.util.Collections.emptyList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
            return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private CodeGeneratorResponse(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new java.lang.NullPointerException();
            }
            int mutable_bitField0_ = 0;
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
            boolean done = false;
            while (!done) {
                try {
                    try {
                        int tag = input.readTag();
                        if (tag == 0) {
                            done = true;
                        } else if (tag == 10) {
                            com.google.crypto.tink.shaded.protobuf.ByteString bs = input.readBytes();
                            this.bitField0_ |= 1;
                            this.error_ = bs;
                        } else if (tag == 16) {
                            this.bitField0_ |= 2;
                            this.supportedFeatures_ = input.readUInt64();
                        } else if (tag == 122) {
                            if ((mutable_bitField0_ & 4) == 0) {
                                this.file_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 4;
                            }
                            this.file_.add((com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) input.readMessage(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.PARSER, extensionRegistry));
                        } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                            done = true;
                        }
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    } catch (java.io.IOException e2) {
                        throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                    }
                } finally {
                    if ((mutable_bitField0_ & 4) != 0) {
                        this.file_ = java.util.Collections.unmodifiableList(this.file_);
                    }
                    this.unknownFields = unknownFields.build();
                    makeExtensionsImmutable();
                }
            }
        }

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder.class);
        }

        public enum Feature implements com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum {
            FEATURE_NONE(0),
            FEATURE_PROTO3_OPTIONAL(1);

            public static final int FEATURE_NONE_VALUE = 0;
            public static final int FEATURE_PROTO3_OPTIONAL_VALUE = 1;
            private final int value;
            private static final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature> internalValueMap = new com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature>() { // from class: com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature.1
                @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature findValueByNumber(int number) {
                    return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature.forNumber(number);
                }
            };
            private static final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature[] VALUES = values();

            @Override // com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum, com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            @java.lang.Deprecated
            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature valueOf(int value) {
                return forNumber(value);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature forNumber(int value) {
                if (value == 0) {
                    return FEATURE_NONE;
                }
                if (value == 1) {
                    return FEATURE_PROTO3_OPTIONAL;
                }
                return null;
            }

            public static com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature> internalGetValueMap() {
                return internalValueMap;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum
            public final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor getValueDescriptor() {
                return getDescriptor().getValues().get(ordinal());
            }

            @Override // com.google.crypto.tink.shaded.protobuf.ProtocolMessageEnum
            public final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor getDescriptorForType() {
                return getDescriptor();
            }

            public static final com.google.crypto.tink.shaded.protobuf.Descriptors.EnumDescriptor getDescriptor() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.getDescriptor().getEnumTypes().get(0);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Feature valueOf(com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor desc) {
                if (desc.getType() != getDescriptor()) {
                    throw new java.lang.IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                return VALUES[desc.getIndex()];
            }

            Feature(int value) {
                this.value = value;
            }
        }

        public static final class File extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder {
            public static final int CONTENT_FIELD_NUMBER = 15;
            public static final int GENERATED_CODE_INFO_FIELD_NUMBER = 16;
            public static final int INSERTION_POINT_FIELD_NUMBER = 2;
            public static final int NAME_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int bitField0_;
            private volatile java.lang.Object content_;
            private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
            private volatile java.lang.Object insertionPoint_;
            private byte memoizedIsInitialized;
            private volatile java.lang.Object name_;
            private static final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File();

            @java.lang.Deprecated
            public static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File>() { // from class: com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.1
                @Override // com.google.crypto.tink.shaded.protobuf.Parser
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                    return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File(input, extensionRegistry);
                }
            };

            private File(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            private File() {
                this.memoizedIsInitialized = (byte) -1;
                this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.insertionPoint_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.content_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
            protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
                return new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            private File(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                this();
                if (extensionRegistry == null) {
                    throw new java.lang.NullPointerException();
                }
                com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
                boolean done = false;
                while (!done) {
                    try {
                        try {
                            int tag = input.readTag();
                            if (tag == 0) {
                                done = true;
                            } else if (tag == 10) {
                                com.google.crypto.tink.shaded.protobuf.ByteString bs = input.readBytes();
                                this.bitField0_ |= 1;
                                this.name_ = bs;
                            } else if (tag == 18) {
                                com.google.crypto.tink.shaded.protobuf.ByteString bs2 = input.readBytes();
                                this.bitField0_ |= 2;
                                this.insertionPoint_ = bs2;
                            } else if (tag == 122) {
                                com.google.crypto.tink.shaded.protobuf.ByteString bs3 = input.readBytes();
                                this.bitField0_ |= 4;
                                this.content_ = bs3;
                            } else if (tag == 130) {
                                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder subBuilder = (this.bitField0_ & 8) != 0 ? this.generatedCodeInfo_.toBuilder() : null;
                                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo) input.readMessage(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.PARSER, extensionRegistry);
                                this.generatedCodeInfo_ = generatedCodeInfo;
                                if (subBuilder != null) {
                                    subBuilder.mergeFrom(generatedCodeInfo);
                                    this.generatedCodeInfo_ = subBuilder.buildPartial();
                                }
                                this.bitField0_ |= 8;
                            } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                            throw e.setUnfinishedMessage(this);
                        } catch (java.io.IOException e2) {
                            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                        }
                    } finally {
                        this.unknownFields = unknownFields.build();
                        makeExtensionsImmutable();
                    }
                }
            }

            public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
            protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder.class);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public boolean hasName() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public java.lang.String getName() {
                java.lang.Object ref = this.name_;
                if (ref instanceof java.lang.String) {
                    return (java.lang.String) ref;
                }
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                if (bs.isValidUtf8()) {
                    this.name_ = s;
                }
                return s;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
                java.lang.Object ref = this.name_;
                if (ref instanceof java.lang.String) {
                    com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                    this.name_ = b;
                    return b;
                }
                return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public boolean hasInsertionPoint() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public java.lang.String getInsertionPoint() {
                java.lang.Object ref = this.insertionPoint_;
                if (ref instanceof java.lang.String) {
                    return (java.lang.String) ref;
                }
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                if (bs.isValidUtf8()) {
                    this.insertionPoint_ = s;
                }
                return s;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getInsertionPointBytes() {
                java.lang.Object ref = this.insertionPoint_;
                if (ref instanceof java.lang.String) {
                    com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                    this.insertionPoint_ = b;
                    return b;
                }
                return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public boolean hasContent() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public java.lang.String getContent() {
                java.lang.Object ref = this.content_;
                if (ref instanceof java.lang.String) {
                    return (java.lang.String) ref;
                }
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                if (bs.isValidUtf8()) {
                    this.content_ = s;
                }
                return s;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getContentBytes() {
                java.lang.Object ref = this.content_;
                if (ref instanceof java.lang.String) {
                    com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                    this.content_ = b;
                    return b;
                }
                return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public boolean hasGeneratedCodeInfo() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo() {
                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.generatedCodeInfo_;
                return generatedCodeInfo == null ? com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
            public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder() {
                com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.generatedCodeInfo_;
                return generatedCodeInfo == null ? com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                byte isInitialized = this.memoizedIsInitialized;
                if (isInitialized == 1) {
                    return true;
                }
                if (isInitialized == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
            public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
                if ((this.bitField0_ & 1) != 0) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 1, this.name_);
                }
                if ((this.bitField0_ & 2) != 0) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 2, this.insertionPoint_);
                }
                if ((this.bitField0_ & 4) != 0) {
                    com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 15, this.content_);
                }
                if ((this.bitField0_ & 8) != 0) {
                    output.writeMessage(16, getGeneratedCodeInfo());
                }
                this.unknownFields.writeTo(output);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
            public int getSerializedSize() {
                int size = this.memoizedSize;
                if (size != -1) {
                    return size;
                }
                int size2 = (this.bitField0_ & 1) != 0 ? 0 + com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
                if ((this.bitField0_ & 2) != 0) {
                    size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(2, this.insertionPoint_);
                }
                if ((this.bitField0_ & 4) != 0) {
                    size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(15, this.content_);
                }
                if ((this.bitField0_ & 8) != 0) {
                    size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(16, getGeneratedCodeInfo());
                }
                int size3 = size2 + this.unknownFields.getSerializedSize();
                this.memoizedSize = size3;
                return size3;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
            public boolean equals(final java.lang.Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File)) {
                    return super.equals(obj);
                }
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File other = (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) obj;
                if (hasName() != other.hasName()) {
                    return false;
                }
                if ((hasName() && !getName().equals(other.getName())) || hasInsertionPoint() != other.hasInsertionPoint()) {
                    return false;
                }
                if ((hasInsertionPoint() && !getInsertionPoint().equals(other.getInsertionPoint())) || hasContent() != other.hasContent()) {
                    return false;
                }
                if ((!hasContent() || getContent().equals(other.getContent())) && hasGeneratedCodeInfo() == other.hasGeneratedCodeInfo()) {
                    return (!hasGeneratedCodeInfo() || getGeneratedCodeInfo().equals(other.getGeneratedCodeInfo())) && this.unknownFields.equals(other.unknownFields);
                }
                return false;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
            public int hashCode() {
                if (this.memoizedHashCode != 0) {
                    return this.memoizedHashCode;
                }
                int hash = (41 * 19) + getDescriptor().hashCode();
                if (hasName()) {
                    hash = (((hash * 37) + 1) * 53) + getName().hashCode();
                }
                if (hasInsertionPoint()) {
                    hash = (((hash * 37) + 2) * 53) + getInsertionPoint().hashCode();
                }
                if (hasContent()) {
                    hash = (((hash * 37) + 15) * 53) + getContent().hashCode();
                }
                if (hasGeneratedCodeInfo()) {
                    hash = (((hash * 37) + 16) * 53) + getGeneratedCodeInfo().hashCode();
                }
                int hash2 = (hash * 29) + this.unknownFields.hashCode();
                this.memoizedHashCode = hash2;
                return hash2;
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return PARSER.parseFrom(data);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return PARSER.parseFrom(data, extensionRegistry);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return PARSER.parseFrom(data);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return PARSER.parseFrom(data, extensionRegistry);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return PARSER.parseFrom(data);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return PARSER.parseFrom(data, extensionRegistry);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(java.io.InputStream input) throws java.io.IOException {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilderForType() {
                return newBuilder();
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File prototype) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder() : new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder builder = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder(parent);
                return builder;
            }

            public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder> implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder {
                private int bitField0_;
                private java.lang.Object content_;
                private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> generatedCodeInfoBuilder_;
                private com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
                private java.lang.Object insertionPoint_;
                private java.lang.Object name_;

                public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
                    return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
                protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder.class);
                }

                private Builder() {
                    this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    this.insertionPoint_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    this.content_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    maybeForceBuilderInitialization();
                }

                private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
                    super(parent);
                    this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    this.insertionPoint_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    this.content_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    maybeForceBuilderInitialization();
                }

                private void maybeForceBuilderInitialization() {
                    if (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.alwaysUseFieldBuilders) {
                        getGeneratedCodeInfoFieldBuilder();
                    }
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clear() {
                    super.clear();
                    this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    int i = this.bitField0_ & (-2);
                    this.bitField0_ = i;
                    this.insertionPoint_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    int i2 = i & (-3);
                    this.bitField0_ = i2;
                    this.content_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                    this.bitField0_ = i2 & (-5);
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.generatedCodeInfo_ = null;
                    } else {
                        singleFieldBuilderV3.clear();
                    }
                    this.bitField0_ &= -9;
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
                public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
                    return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File getDefaultInstanceForType() {
                    return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File build() {
                    com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File result = buildPartial();
                    if (!result.isInitialized()) {
                        throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
                    }
                    return result;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File buildPartial() {
                    com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File result = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File(this);
                    int from_bitField0_ = this.bitField0_;
                    int to_bitField0_ = 0;
                    if ((from_bitField0_ & 1) != 0) {
                        to_bitField0_ = 0 | 1;
                    }
                    result.name_ = this.name_;
                    if ((from_bitField0_ & 2) != 0) {
                        to_bitField0_ |= 2;
                    }
                    result.insertionPoint_ = this.insertionPoint_;
                    if ((from_bitField0_ & 4) != 0) {
                        to_bitField0_ |= 4;
                    }
                    result.content_ = this.content_;
                    if ((from_bitField0_ & 8) != 0) {
                        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                        if (singleFieldBuilderV3 == null) {
                            result.generatedCodeInfo_ = this.generatedCodeInfo_;
                        } else {
                            result.generatedCodeInfo_ = (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo) singleFieldBuilderV3.build();
                        }
                        to_bitField0_ |= 8;
                    }
                    result.bitField0_ = to_bitField0_;
                    onBuilt();
                    return result;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
                /* renamed from: clone */
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mo0clone() {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.mo0clone();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.setField(field, value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.clearField(field);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.clearOneof(oneof);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.setRepeatedField(field, index, value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.addRepeatedField(field, value);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
                    if (other instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) {
                        return mergeFrom((com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) other);
                    }
                    super.mergeFrom(other);
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File other) {
                    if (other == com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance()) {
                        return this;
                    }
                    if (other.hasName()) {
                        this.bitField0_ |= 1;
                        this.name_ = other.name_;
                        onChanged();
                    }
                    if (other.hasInsertionPoint()) {
                        this.bitField0_ |= 2;
                        this.insertionPoint_ = other.insertionPoint_;
                        onChanged();
                    }
                    if (other.hasContent()) {
                        this.bitField0_ |= 4;
                        this.content_ = other.content_;
                        onChanged();
                    }
                    if (other.hasGeneratedCodeInfo()) {
                        mergeGeneratedCodeInfo(other.getGeneratedCodeInfo());
                    }
                    mergeUnknownFields(other.unknownFields);
                    onChanged();
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                    com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File parsedMessage = null;
                    try {
                        try {
                            parsedMessage = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.PARSER.parsePartialFrom(input, extensionRegistry);
                            return this;
                        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } finally {
                        if (parsedMessage != null) {
                            mergeFrom(parsedMessage);
                        }
                    }
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public boolean hasName() {
                    return (this.bitField0_ & 1) != 0;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public java.lang.String getName() {
                    java.lang.Object ref = this.name_;
                    if (!(ref instanceof java.lang.String)) {
                        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                        java.lang.String s = bs.toStringUtf8();
                        if (bs.isValidUtf8()) {
                            this.name_ = s;
                        }
                        return s;
                    }
                    return (java.lang.String) ref;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
                    java.lang.Object ref = this.name_;
                    if (ref instanceof java.lang.String) {
                        com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                        this.name_ = b;
                        return b;
                    }
                    return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setName(java.lang.String value) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.bitField0_ |= 1;
                    this.name_ = value;
                    onChanged();
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearName() {
                    this.bitField0_ &= -2;
                    this.name_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance().getName();
                    onChanged();
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.bitField0_ |= 1;
                    this.name_ = value;
                    onChanged();
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public boolean hasInsertionPoint() {
                    return (this.bitField0_ & 2) != 0;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public java.lang.String getInsertionPoint() {
                    java.lang.Object ref = this.insertionPoint_;
                    if (!(ref instanceof java.lang.String)) {
                        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                        java.lang.String s = bs.toStringUtf8();
                        if (bs.isValidUtf8()) {
                            this.insertionPoint_ = s;
                        }
                        return s;
                    }
                    return (java.lang.String) ref;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public com.google.crypto.tink.shaded.protobuf.ByteString getInsertionPointBytes() {
                    java.lang.Object ref = this.insertionPoint_;
                    if (ref instanceof java.lang.String) {
                        com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                        this.insertionPoint_ = b;
                        return b;
                    }
                    return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setInsertionPoint(java.lang.String value) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.bitField0_ |= 2;
                    this.insertionPoint_ = value;
                    onChanged();
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearInsertionPoint() {
                    this.bitField0_ &= -3;
                    this.insertionPoint_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance().getInsertionPoint();
                    onChanged();
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setInsertionPointBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.bitField0_ |= 2;
                    this.insertionPoint_ = value;
                    onChanged();
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public boolean hasContent() {
                    return (this.bitField0_ & 4) != 0;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public java.lang.String getContent() {
                    java.lang.Object ref = this.content_;
                    if (!(ref instanceof java.lang.String)) {
                        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                        java.lang.String s = bs.toStringUtf8();
                        if (bs.isValidUtf8()) {
                            this.content_ = s;
                        }
                        return s;
                    }
                    return (java.lang.String) ref;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public com.google.crypto.tink.shaded.protobuf.ByteString getContentBytes() {
                    java.lang.Object ref = this.content_;
                    if (ref instanceof java.lang.String) {
                        com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                        this.content_ = b;
                        return b;
                    }
                    return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setContent(java.lang.String value) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.bitField0_ |= 4;
                    this.content_ = value;
                    onChanged();
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearContent() {
                    this.bitField0_ &= -5;
                    this.content_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance().getContent();
                    onChanged();
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setContentBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    this.bitField0_ |= 4;
                    this.content_ = value;
                    onChanged();
                    return this;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public boolean hasGeneratedCodeInfo() {
                    return (this.bitField0_ & 8) != 0;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo() {
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.generatedCodeInfo_;
                        return generatedCodeInfo == null ? com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance() : generatedCodeInfo;
                    }
                    return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo) singleFieldBuilderV3.getMessage();
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setGeneratedCodeInfo(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo value) {
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if (value == null) {
                            throw new java.lang.NullPointerException();
                        }
                        this.generatedCodeInfo_ = value;
                        onChanged();
                    } else {
                        singleFieldBuilderV3.setMessage(value);
                    }
                    this.bitField0_ |= 8;
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setGeneratedCodeInfo(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder builderForValue) {
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.generatedCodeInfo_ = builderForValue.build();
                        onChanged();
                    } else {
                        singleFieldBuilderV3.setMessage(builderForValue.build());
                    }
                    this.bitField0_ |= 8;
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeGeneratedCodeInfo(com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo value) {
                    com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo;
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        if ((this.bitField0_ & 8) != 0 && (generatedCodeInfo = this.generatedCodeInfo_) != null && generatedCodeInfo != com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance()) {
                            this.generatedCodeInfo_ = com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.newBuilder(this.generatedCodeInfo_).mergeFrom(value).buildPartial();
                        } else {
                            this.generatedCodeInfo_ = value;
                        }
                        onChanged();
                    } else {
                        singleFieldBuilderV3.mergeFrom(value);
                    }
                    this.bitField0_ |= 8;
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder clearGeneratedCodeInfo() {
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        this.generatedCodeInfo_ = null;
                        onChanged();
                    } else {
                        singleFieldBuilderV3.clear();
                    }
                    this.bitField0_ &= -9;
                    return this;
                }

                public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder getGeneratedCodeInfoBuilder() {
                    this.bitField0_ |= 8;
                    onChanged();
                    return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder) getGeneratedCodeInfoFieldBuilder().getBuilder();
                }

                @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder
                public com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder() {
                    com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> singleFieldBuilderV3 = this.generatedCodeInfoBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo generatedCodeInfo = this.generatedCodeInfo_;
                    if (generatedCodeInfo != null) {
                        return generatedCodeInfo;
                    }
                    return com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
                }

                private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfo.Builder, com.google.crypto.tink.shaded.protobuf.DescriptorProtos.GeneratedCodeInfoOrBuilder> getGeneratedCodeInfoFieldBuilder() {
                    if (this.generatedCodeInfoBuilder_ == null) {
                        this.generatedCodeInfoBuilder_ = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>(getGeneratedCodeInfo(), getParentForChildren(), isClean());
                        this.generatedCodeInfo_ = null;
                    }
                    return this.generatedCodeInfoBuilder_;
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.setUnknownFields(unknownFields);
                }

                @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
                public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                    return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) super.mergeUnknownFields(unknownFields);
                }
            }

            public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> parser() {
                return PARSER;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
            public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> getParserForType() {
                return PARSER;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public boolean hasError() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public java.lang.String getError() {
            java.lang.Object ref = this.error_;
            if (ref instanceof java.lang.String) {
                return (java.lang.String) ref;
            }
            com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            java.lang.String s = bs.toStringUtf8();
            if (bs.isValidUtf8()) {
                this.error_ = s;
            }
            return s;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getErrorBytes() {
            java.lang.Object ref = this.error_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.error_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public boolean hasSupportedFeatures() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public long getSupportedFeatures() {
            return this.supportedFeatures_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> getFileList() {
            return this.file_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> getFileOrBuilderList() {
            return this.file_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public int getFileCount() {
            return this.file_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File getFile(int index) {
            return this.file_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder getFileOrBuilder(int index) {
            return this.file_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte isInitialized = this.memoizedIsInitialized;
            if (isInitialized == 1) {
                return true;
            }
            if (isInitialized == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
        public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            if ((this.bitField0_ & 1) != 0) {
                com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 1, this.error_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeUInt64(2, this.supportedFeatures_);
            }
            for (int i = 0; i < this.file_.size(); i++) {
                output.writeMessage(15, this.file_.get(i));
            }
            this.unknownFields.writeTo(output);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
        public int getSerializedSize() {
            int size = this.memoizedSize;
            if (size != -1) {
                return size;
            }
            int size2 = (this.bitField0_ & 1) != 0 ? 0 + com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(1, this.error_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeUInt64Size(2, this.supportedFeatures_);
            }
            for (int i = 0; i < this.file_.size(); i++) {
                size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(15, this.file_.get(i));
            }
            int size3 = size2 + this.unknownFields.getSerializedSize();
            this.memoizedSize = size3;
            return size3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
        public boolean equals(final java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse)) {
                return super.equals(obj);
            }
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse other = (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) obj;
            if (hasError() != other.hasError()) {
                return false;
            }
            if ((!hasError() || getError().equals(other.getError())) && hasSupportedFeatures() == other.hasSupportedFeatures()) {
                return (!hasSupportedFeatures() || getSupportedFeatures() == other.getSupportedFeatures()) && getFileList().equals(other.getFileList()) && this.unknownFields.equals(other.unknownFields);
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
        public int hashCode() {
            if (this.memoizedHashCode != 0) {
                return this.memoizedHashCode;
            }
            int hash = (41 * 19) + getDescriptor().hashCode();
            if (hasError()) {
                hash = (((hash * 37) + 1) * 53) + getError().hashCode();
            }
            if (hasSupportedFeatures()) {
                hash = (((hash * 37) + 2) * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(getSupportedFeatures());
            }
            if (getFileCount() > 0) {
                hash = (((hash * 37) + 15) * 53) + getFileList().hashCode();
            }
            int hash2 = (hash * 29) + this.unknownFields.hashCode();
            this.memoizedHashCode = hash2;
            return hash2;
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilderForType() {
            return newBuilder();
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder() : new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder builder = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder(parent);
            return builder;
        }

        public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder> implements com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder {
            private int bitField0_;
            private java.lang.Object error_;
            private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> fileBuilder_;
            private java.util.List<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> file_;
            private long supportedFeatures_;

            public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
            protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.class, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder.class);
            }

            private Builder() {
                this.error_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.file_ = java.util.Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
                super(parent);
                this.error_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                this.file_ = java.util.Collections.emptyList();
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.alwaysUseFieldBuilders) {
                    getFileFieldBuilder();
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clear() {
                super.clear();
                this.error_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                int i = this.bitField0_ & (-2);
                this.bitField0_ = i;
                this.supportedFeatures_ = 0L;
                this.bitField0_ = i & (-3);
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.file_ = java.util.Collections.emptyList();
                    this.bitField0_ &= -5;
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse getDefaultInstanceForType() {
                return com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.getDefaultInstance();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse build() {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
                }
                return result;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse buildPartial() {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse result = new com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse(this);
                int from_bitField0_ = this.bitField0_;
                int to_bitField0_ = 0;
                if ((from_bitField0_ & 1) != 0) {
                    to_bitField0_ = 0 | 1;
                }
                result.error_ = this.error_;
                if ((from_bitField0_ & 2) != 0) {
                    result.supportedFeatures_ = this.supportedFeatures_;
                    to_bitField0_ |= 2;
                }
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    result.file_ = repeatedFieldBuilderV3.build();
                } else {
                    if ((this.bitField0_ & 4) != 0) {
                        this.file_ = java.util.Collections.unmodifiableList(this.file_);
                        this.bitField0_ &= -5;
                    }
                    result.file_ = this.file_;
                }
                result.bitField0_ = to_bitField0_;
                onBuilt();
                return result;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            /* renamed from: clone */
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mo0clone() {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.mo0clone();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.setField(field, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.clearField(field);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.clearOneof(oneof);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.setRepeatedField(field, index, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.addRepeatedField(field, value);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
                if (other instanceof com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) {
                    return mergeFrom((com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse) other);
                }
                super.mergeFrom(other);
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse other) {
                if (other == com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.getDefaultInstance()) {
                    return this;
                }
                if (other.hasError()) {
                    this.bitField0_ |= 1;
                    this.error_ = other.error_;
                    onChanged();
                }
                if (other.hasSupportedFeatures()) {
                    setSupportedFeatures(other.getSupportedFeatures());
                }
                if (this.fileBuilder_ == null) {
                    if (!other.file_.isEmpty()) {
                        if (this.file_.isEmpty()) {
                            this.file_ = other.file_;
                            this.bitField0_ &= -5;
                        } else {
                            ensureFileIsMutable();
                            this.file_.addAll(other.file_);
                        }
                        onChanged();
                    }
                } else if (!other.file_.isEmpty()) {
                    if (!this.fileBuilder_.isEmpty()) {
                        this.fileBuilder_.addAllMessages(other.file_);
                    } else {
                        this.fileBuilder_.dispose();
                        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> fileFieldBuilder = null;
                        this.fileBuilder_ = null;
                        this.file_ = other.file_;
                        this.bitField0_ &= -5;
                        if (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.alwaysUseFieldBuilders) {
                            fileFieldBuilder = getFileFieldBuilder();
                        }
                        this.fileBuilder_ = fileFieldBuilder;
                    }
                }
                mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse parsedMessage = null;
                try {
                    try {
                        parsedMessage = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.PARSER.parsePartialFrom(input, extensionRegistry);
                        return this;
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public boolean hasError() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public java.lang.String getError() {
                java.lang.Object ref = this.error_;
                if (!(ref instanceof java.lang.String)) {
                    com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                    java.lang.String s = bs.toStringUtf8();
                    if (bs.isValidUtf8()) {
                        this.error_ = s;
                    }
                    return s;
                }
                return (java.lang.String) ref;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getErrorBytes() {
                java.lang.Object ref = this.error_;
                if (ref instanceof java.lang.String) {
                    com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                    this.error_ = b;
                    return b;
                }
                return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setError(java.lang.String value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.bitField0_ |= 1;
                this.error_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearError() {
                this.bitField0_ &= -2;
                this.error_ = com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.getDefaultInstance().getError();
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setErrorBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.bitField0_ |= 1;
                this.error_ = value;
                onChanged();
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public boolean hasSupportedFeatures() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public long getSupportedFeatures() {
                return this.supportedFeatures_;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setSupportedFeatures(long value) {
                this.bitField0_ |= 2;
                this.supportedFeatures_ = value;
                onChanged();
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearSupportedFeatures() {
                this.bitField0_ &= -3;
                this.supportedFeatures_ = 0L;
                onChanged();
                return this;
            }

            private void ensureFileIsMutable() {
                if ((this.bitField0_ & 4) == 0) {
                    this.file_ = new java.util.ArrayList(this.file_);
                    this.bitField0_ |= 4;
                }
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public java.util.List<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> getFileList() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return java.util.Collections.unmodifiableList(this.file_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public int getFileCount() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.file_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File getFile(int index) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.file_.get(index);
                }
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File) repeatedFieldBuilderV3.getMessage(index);
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setFile(int index, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File value) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    ensureFileIsMutable();
                    this.file_.set(index, value);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(index, value);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setFile(int index, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFileIsMutable();
                    this.file_.set(index, builderForValue.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File value) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    ensureFileIsMutable();
                    this.file_.add(value);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(value);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(int index, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File value) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    if (value == null) {
                        throw new java.lang.NullPointerException();
                    }
                    ensureFileIsMutable();
                    this.file_.add(index, value);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(index, value);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFileIsMutable();
                    this.file_.add(builderForValue.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(builderForValue.build());
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addFile(int index, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder builderForValue) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFileIsMutable();
                    this.file_.add(index, builderForValue.build());
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder addAllFile(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File> values) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFileIsMutable();
                    com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.file_);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.addAllMessages(values);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder clearFile() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.file_ = java.util.Collections.emptyList();
                    this.bitField0_ &= -5;
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.clear();
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder removeFile(int index) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFileIsMutable();
                    this.file_.remove(index);
                    onChanged();
                } else {
                    repeatedFieldBuilderV3.remove(index);
                }
                return this;
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder getFileBuilder(int index) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) getFileFieldBuilder().getBuilder(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder getFileOrBuilder(int index) {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.file_.get(index);
                }
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponseOrBuilder
            public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> getFileOrBuilderList() {
                com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> repeatedFieldBuilderV3 = this.fileBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return java.util.Collections.unmodifiableList(this.file_);
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder addFileBuilder() {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) getFileFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance());
            }

            public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder addFileBuilder(int index) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder) getFileFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.getDefaultInstance());
            }

            public java.util.List<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder> getFileBuilderList() {
                return getFileFieldBuilder().getBuilderList();
            }

            private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.File.Builder, com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.FileOrBuilder> getFileFieldBuilder() {
                if (this.fileBuilder_ == null) {
                    this.fileBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.file_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                    this.file_ = null;
                }
                return this.fileBuilder_;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.setUnknownFields(unknownFields);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
            public final com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
                return (com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse.Builder) super.mergeUnknownFields(unknownFields);
            }
        }

        public static com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse> parser() {
            return PARSER;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
        public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.compiler.PluginProtos.CodeGeneratorResponse getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        java.lang.String[] descriptorData = {"\n%google/protobuf/compiler/plugin.proto\u0012\u0018google.protobuf.compiler\u001a google/protobuf/descriptor.proto\"c\n\u0007Version\u0012\u0014\n\u0005major\u0018\u0001 \u0001(\u0005R\u0005major\u0012\u0014\n\u0005minor\u0018\u0002 \u0001(\u0005R\u0005minor\u0012\u0014\n\u0005patch\u0018\u0003 \u0001(\u0005R\u0005patch\u0012\u0016\n\u0006suffix\u0018\u0004 \u0001(\tR\u0006suffix\"ñ\u0001\n\u0014CodeGeneratorRequest\u0012(\n\u0010file_to_generate\u0018\u0001 \u0003(\tR\u000efileToGenerate\u0012\u001c\n\tparameter\u0018\u0002 \u0001(\tR\tparameter\u0012C\n\nproto_file\u0018\u000f \u0003(\u000b2$.google.protobuf.FileDescriptorProtoR\tprotoFile\u0012L\n\u0010compiler_version\u0018\u0003 \u0001(\u000b2!.google.protobuf.compiler.VersionR\u000fcompilerVersion\"\u0094\u0003\n\u0015CodeGeneratorResponse\u0012\u0014\n\u0005error\u0018\u0001 \u0001(\tR\u0005error\u0012-\n\u0012supported_features\u0018\u0002 \u0001(\u0004R\u0011supportedFeatures\u0012H\n\u0004file\u0018\u000f \u0003(\u000b24.google.protobuf.compiler.CodeGeneratorResponse.FileR\u0004file\u001a±\u0001\n\u0004File\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012'\n\u000finsertion_point\u0018\u0002 \u0001(\tR\u000einsertionPoint\u0012\u0018\n\u0007content\u0018\u000f \u0001(\tR\u0007content\u0012R\n\u0013generated_code_info\u0018\u0010 \u0001(\u000b2\".google.protobuf.GeneratedCodeInfoR\u0011generatedCodeInfo\"8\n\u0007Feature\u0012\u0010\n\fFEATURE_NONE\u0010\u0000\u0012\u001b\n\u0017FEATURE_PROTO3_OPTIONAL\u0010\u0001BW\n\u001ccom.google.protobuf.compilerB\fPluginProtosZ)google.golang.org/protobuf/types/pluginpb"};
        descriptor = com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[]{com.google.crypto.tink.shaded.protobuf.DescriptorProtos.getDescriptor()});
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_compiler_Version_descriptor = descriptor2;
        internal_static_google_protobuf_compiler_Version_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor2, new java.lang.String[]{"Major", "Minor", "Patch", "Suffix"});
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor3 = getDescriptor().getMessageTypes().get(1);
        internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor = descriptor3;
        internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor3, new java.lang.String[]{"FileToGenerate", "Parameter", "ProtoFile", "CompilerVersion"});
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor4 = getDescriptor().getMessageTypes().get(2);
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor = descriptor4;
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor4, new java.lang.String[]{"Error", "SupportedFeatures", "File"});
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor5 = descriptor4.getNestedTypes().get(0);
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor = descriptor5;
        internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor5, new java.lang.String[]{"Name", "InsertionPoint", "Content", "GeneratedCodeInfo"});
        com.google.crypto.tink.shaded.protobuf.DescriptorProtos.getDescriptor();
    }
}
