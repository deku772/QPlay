package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractMessageLite<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder<MessageType, BuilderType>> implements com.google.crypto.tink.shaded.protobuf.MessageLite {
    protected int memoizedHashCode = 0;

    protected interface InternalOneOfEnum {
        int getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public com.google.crypto.tink.shaded.protobuf.ByteString toByteString() {
        try {
            com.google.crypto.tink.shaded.protobuf.ByteString.CodedBuilder out = com.google.crypto.tink.shaded.protobuf.ByteString.newCodedBuilder(getSerializedSize());
            writeTo(out.getCodedOutput());
            return out.build();
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public byte[] toByteArray() {
        try {
            byte[] result = new byte[getSerializedSize()];
            com.google.crypto.tink.shaded.protobuf.CodedOutputStream output = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(result);
            writeTo(output);
            output.checkNoSpaceLeft();
            return result;
        } catch (java.io.IOException e) {
            throw new java.lang.RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(final java.io.OutputStream output) throws java.io.IOException {
        int bufferSize = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computePreferredBufferSize(getSerializedSize());
        com.google.crypto.tink.shaded.protobuf.CodedOutputStream codedOutput = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(output, bufferSize);
        writeTo(codedOutput);
        codedOutput.flush();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeDelimitedTo(final java.io.OutputStream output) throws java.io.IOException {
        int serialized = getSerializedSize();
        int bufferSize = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computePreferredBufferSize(com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeRawVarint32Size(serialized) + serialized);
        com.google.crypto.tink.shaded.protobuf.CodedOutputStream codedOutput = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(output, bufferSize);
        codedOutput.writeRawVarint32(serialized);
        writeTo(codedOutput);
        codedOutput.flush();
    }

    int getMemoizedSerializedSize() {
        throw new java.lang.UnsupportedOperationException();
    }

    void setMemoizedSerializedSize(int size) {
        throw new java.lang.UnsupportedOperationException();
    }

    int getSerializedSize(com.google.crypto.tink.shaded.protobuf.Schema schema) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize == -1) {
            int memoizedSerializedSize2 = schema.getSerializedSize(this);
            setMemoizedSerializedSize(memoizedSerializedSize2);
            return memoizedSerializedSize2;
        }
        return memoizedSerializedSize;
    }

    com.google.crypto.tink.shaded.protobuf.UninitializedMessageException newUninitializedMessageException() {
        return new com.google.crypto.tink.shaded.protobuf.UninitializedMessageException(this);
    }

    private java.lang.String getSerializingExceptionMessage(java.lang.String target) {
        return "Serializing " + getClass().getName() + " to a " + target + " threw an IOException (should never happen).";
    }

    protected static void checkByteStringIsUtf8(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws java.lang.IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new java.lang.IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    @java.lang.Deprecated
    protected static <T> void addAll(final java.lang.Iterable<T> values, final java.util.Collection<? super T> list) {
        com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) list);
    }

    protected static <T> void addAll(final java.lang.Iterable<T> values, final java.util.List<? super T> list) {
        com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) list);
    }

    public static abstract class Builder<MessageType extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite<MessageType, BuilderType>, BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder<MessageType, BuilderType>> implements com.google.crypto.tink.shaded.protobuf.MessageLite.Builder {
        @Override // 
        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType mo0clone();

        protected abstract BuilderType internalMergeFrom(MessageType message);

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public abstract BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream) throws java.io.IOException {
            return (BuilderType) mergeFrom(codedInputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = data.newCodedInput();
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.ByteString data, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = data.newCodedInput();
                mergeFrom(input, extensionRegistry);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException(getReadingExceptionMessage("ByteString"), e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(byte[] bArr) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) mergeFrom(bArr, 0, bArr.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final byte[] data, final int off, final int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(data, off, len);
                mergeFrom(input);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(byte[] bArr, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLite) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) mergeFrom(bArr, 0, bArr.length, extensionRegistryLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final byte[] data, final int off, final int len, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            try {
                com.google.crypto.tink.shaded.protobuf.CodedInputStream input = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(data, off, len);
                mergeFrom(input, extensionRegistry);
                input.checkLastTagWas(0);
                return this;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw e;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException(getReadingExceptionMessage("byte array"), e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final java.io.InputStream input) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInput = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(input);
            mergeFrom(codedInput);
            codedInput.checkLastTagWas(0);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final java.io.InputStream input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInput = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(input);
            mergeFrom(codedInput, extensionRegistry);
            codedInput.checkLastTagWas(0);
            return this;
        }

        static final class LimitedInputStream extends java.io.FilterInputStream {
            private int limit;

            LimitedInputStream(java.io.InputStream in, int limit) {
                super(in);
                this.limit = limit;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws java.io.IOException {
                return java.lang.Math.min(super.available(), this.limit);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws java.io.IOException {
                if (this.limit <= 0) {
                    return -1;
                }
                int result = super.read();
                if (result >= 0) {
                    this.limit--;
                }
                return result;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(final byte[] b, final int off, int len) throws java.io.IOException {
                int i = this.limit;
                if (i <= 0) {
                    return -1;
                }
                int result = super.read(b, off, java.lang.Math.min(len, i));
                if (result >= 0) {
                    this.limit -= result;
                }
                return result;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(final long n) throws java.io.IOException {
                long result = super.skip(java.lang.Math.min(n, this.limit));
                if (result >= 0) {
                    this.limit = (int) (this.limit - result);
                }
                return result;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(final java.io.InputStream input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int firstByte = input.read();
            if (firstByte == -1) {
                return false;
            }
            int size = com.google.crypto.tink.shaded.protobuf.CodedInputStream.readRawVarint32(firstByte, input);
            java.io.InputStream limitedInput = new com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.LimitedInputStream(input, size);
            mergeFrom(limitedInput, extensionRegistry);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(final java.io.InputStream input) throws java.io.IOException {
            return mergeDelimitedFrom(input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public BuilderType mergeFrom(com.google.crypto.tink.shaded.protobuf.MessageLite messageLite) {
            if (!getDefaultInstanceForType().getClass().isInstance(messageLite)) {
                throw new java.lang.IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            return (BuilderType) internalMergeFrom((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) messageLite);
        }

        private java.lang.String getReadingExceptionMessage(java.lang.String target) {
            return "Reading " + getClass().getName() + " from a " + target + " threw an IOException (should never happen).";
        }

        private static <T> void addAllCheckingNulls(java.lang.Iterable<T> values, java.util.List<? super T> list) {
            if ((list instanceof java.util.ArrayList) && (values instanceof java.util.Collection)) {
                ((java.util.ArrayList) list).ensureCapacity(list.size() + ((java.util.Collection) values).size());
            }
            int begin = list.size();
            for (T value : values) {
                if (value == null) {
                    java.lang.String message = "Element at index " + (list.size() - begin) + " is null.";
                    for (int i = list.size() - 1; i >= begin; i--) {
                        list.remove(i);
                    }
                    throw new java.lang.NullPointerException(message);
                }
                list.add(value);
            }
        }

        protected static com.google.crypto.tink.shaded.protobuf.UninitializedMessageException newUninitializedMessageException(com.google.crypto.tink.shaded.protobuf.MessageLite message) {
            return new com.google.crypto.tink.shaded.protobuf.UninitializedMessageException(message);
        }

        @java.lang.Deprecated
        protected static <T> void addAll(final java.lang.Iterable<T> values, final java.util.Collection<? super T> list) {
            addAll((java.lang.Iterable) values, (java.util.List) list);
        }

        protected static <T> void addAll(final java.lang.Iterable<T> values, final java.util.List<? super T> list) {
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(values);
            if (values instanceof com.google.crypto.tink.shaded.protobuf.LazyStringList) {
                java.util.List<?> lazyValues = ((com.google.crypto.tink.shaded.protobuf.LazyStringList) values).getUnderlyingElements();
                com.google.crypto.tink.shaded.protobuf.LazyStringList lazyList = (com.google.crypto.tink.shaded.protobuf.LazyStringList) list;
                int begin = list.size();
                for (java.lang.Object value : lazyValues) {
                    if (value == null) {
                        java.lang.String message = "Element at index " + (lazyList.size() - begin) + " is null.";
                        for (int i = lazyList.size() - 1; i >= begin; i--) {
                            lazyList.remove(i);
                        }
                        throw new java.lang.NullPointerException(message);
                    }
                    if (value instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
                        lazyList.add((com.google.crypto.tink.shaded.protobuf.ByteString) value);
                    } else {
                        lazyList.add((java.lang.String) value);
                    }
                }
                return;
            }
            if (values instanceof com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection) {
                list.addAll((java.util.Collection) values);
            } else {
                addAllCheckingNulls(values, list);
            }
        }
    }
}
