package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class RopeByteString extends com.google.crypto.tink.shaded.protobuf.ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final com.google.crypto.tink.shaded.protobuf.ByteString left;
    private final int leftLength;
    private final com.google.crypto.tink.shaded.protobuf.ByteString right;
    private final int totalLength;
    private final int treeDepth;

    private RopeByteString(com.google.crypto.tink.shaded.protobuf.ByteString left, com.google.crypto.tink.shaded.protobuf.ByteString right) {
        this.left = left;
        this.right = right;
        int size = left.size();
        this.leftLength = size;
        this.totalLength = size + right.size();
        this.treeDepth = java.lang.Math.max(left.getTreeDepth(), right.getTreeDepth()) + 1;
    }

    static com.google.crypto.tink.shaded.protobuf.ByteString concatenate(com.google.crypto.tink.shaded.protobuf.ByteString left, com.google.crypto.tink.shaded.protobuf.ByteString right) {
        if (right.size() == 0) {
            return left;
        }
        if (left.size() == 0) {
            return right;
        }
        int newLength = left.size() + right.size();
        if (newLength < 128) {
            return concatenateBytes(left, right);
        }
        if (left instanceof com.google.crypto.tink.shaded.protobuf.RopeByteString) {
            com.google.crypto.tink.shaded.protobuf.RopeByteString leftRope = (com.google.crypto.tink.shaded.protobuf.RopeByteString) left;
            if (leftRope.right.size() + right.size() < 128) {
                com.google.crypto.tink.shaded.protobuf.ByteString newRight = concatenateBytes(leftRope.right, right);
                return new com.google.crypto.tink.shaded.protobuf.RopeByteString(leftRope.left, newRight);
            }
            com.google.crypto.tink.shaded.protobuf.ByteString newRight2 = leftRope.left;
            if (newRight2.getTreeDepth() > leftRope.right.getTreeDepth() && leftRope.getTreeDepth() > right.getTreeDepth()) {
                com.google.crypto.tink.shaded.protobuf.ByteString newRight3 = new com.google.crypto.tink.shaded.protobuf.RopeByteString(leftRope.right, right);
                return new com.google.crypto.tink.shaded.protobuf.RopeByteString(leftRope.left, newRight3);
            }
        }
        int newDepth = java.lang.Math.max(left.getTreeDepth(), right.getTreeDepth()) + 1;
        if (newLength >= minLength(newDepth)) {
            return new com.google.crypto.tink.shaded.protobuf.RopeByteString(left, right);
        }
        return new com.google.crypto.tink.shaded.protobuf.RopeByteString.Balancer().balance(left, right);
    }

    private static com.google.crypto.tink.shaded.protobuf.ByteString concatenateBytes(com.google.crypto.tink.shaded.protobuf.ByteString left, com.google.crypto.tink.shaded.protobuf.ByteString right) {
        int leftSize = left.size();
        int rightSize = right.size();
        byte[] bytes = new byte[leftSize + rightSize];
        left.copyTo(bytes, 0, 0, leftSize);
        right.copyTo(bytes, 0, leftSize, rightSize);
        return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(bytes);
    }

    static com.google.crypto.tink.shaded.protobuf.RopeByteString newInstanceForTest(com.google.crypto.tink.shaded.protobuf.ByteString left, com.google.crypto.tink.shaded.protobuf.ByteString right) {
        return new com.google.crypto.tink.shaded.protobuf.RopeByteString(left, right);
    }

    static int minLength(int depth) {
        int[] iArr = minLengthByDepth;
        if (depth >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[depth];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte byteAt(int index) {
        checkIndex(index, this.totalLength);
        return internalByteAt(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    byte internalByteAt(int index) {
        int i = this.leftLength;
        if (index < i) {
            return this.left.internalByteAt(index);
        }
        return this.right.internalByteAt(index - i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
    /* renamed from: iterator */
    public java.util.Iterator<java.lang.Byte> iterator2() {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.AbstractByteIterator() { // from class: com.google.crypto.tink.shaded.protobuf.RopeByteString.1
            com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator current = nextPiece();
            final com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator pieces;

            {
                this.pieces = new com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator(com.google.crypto.tink.shaded.protobuf.RopeByteString.this);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.google.crypto.tink.shaded.protobuf.ByteString$ByteIterator] */
            private com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator nextPiece() {
                if (this.pieces.hasNext()) {
                    return this.pieces.next().iterator2();
                }
                return null;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.current != null;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator byteIterator = this.current;
                if (byteIterator == null) {
                    throw new java.util.NoSuchElementException();
                }
                byte b = byteIterator.nextByte();
                if (!this.current.hasNext()) {
                    this.current = nextPiece();
                }
                return b;
            }
        };
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public com.google.crypto.tink.shaded.protobuf.ByteString substring(int beginIndex, int endIndex) {
        int length = checkRange(beginIndex, endIndex, this.totalLength);
        if (length == 0) {
            return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
        }
        if (length == this.totalLength) {
            return this;
        }
        int i = this.leftLength;
        if (endIndex <= i) {
            return this.left.substring(beginIndex, endIndex);
        }
        if (beginIndex >= i) {
            return this.right.substring(beginIndex - i, endIndex - i);
        }
        com.google.crypto.tink.shaded.protobuf.ByteString leftSub = this.left.substring(beginIndex);
        com.google.crypto.tink.shaded.protobuf.ByteString rightSub = this.right.substring(0, endIndex - this.leftLength);
        return new com.google.crypto.tink.shaded.protobuf.RopeByteString(leftSub, rightSub);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected void copyToInternal(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        int i = sourceOffset + numberToCopy;
        int i2 = this.leftLength;
        if (i <= i2) {
            this.left.copyToInternal(target, sourceOffset, targetOffset, numberToCopy);
        } else {
            if (sourceOffset >= i2) {
                this.right.copyToInternal(target, sourceOffset - i2, targetOffset, numberToCopy);
                return;
            }
            int leftLength = i2 - sourceOffset;
            this.left.copyToInternal(target, sourceOffset, targetOffset, leftLength);
            this.right.copyToInternal(target, 0, targetOffset + leftLength, numberToCopy - leftLength);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void copyTo(java.nio.ByteBuffer target) {
        this.left.copyTo(target);
        this.right.copyTo(target);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public java.nio.ByteBuffer asReadOnlyByteBuffer() {
        java.nio.ByteBuffer byteBuffer = java.nio.ByteBuffer.wrap(toByteArray());
        return byteBuffer.asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList() {
        java.util.List<java.nio.ByteBuffer> result = new java.util.ArrayList<>();
        com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator pieces = new com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator(this);
        while (pieces.hasNext()) {
            com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString byteString = pieces.next();
            result.add(byteString.asReadOnlyByteBuffer());
        }
        return result;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void writeToInternal(java.io.OutputStream out, int sourceOffset, int numberToWrite) throws java.io.IOException {
        int i = sourceOffset + numberToWrite;
        int i2 = this.leftLength;
        if (i <= i2) {
            this.left.writeToInternal(out, sourceOffset, numberToWrite);
        } else {
            if (sourceOffset >= i2) {
                this.right.writeToInternal(out, sourceOffset - i2, numberToWrite);
                return;
            }
            int numberToWriteInLeft = i2 - sourceOffset;
            this.left.writeToInternal(out, sourceOffset, numberToWriteInLeft);
            this.right.writeToInternal(out, 0, numberToWrite - numberToWriteInLeft);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void writeTo(com.google.crypto.tink.shaded.protobuf.ByteOutput output) throws java.io.IOException {
        this.left.writeTo(output);
        this.right.writeTo(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void writeToReverse(com.google.crypto.tink.shaded.protobuf.ByteOutput output) throws java.io.IOException {
        this.right.writeToReverse(output);
        this.left.writeToReverse(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected java.lang.String toStringInternal(java.nio.charset.Charset charset) {
        return new java.lang.String(toByteArray(), charset);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean isValidUtf8() {
        int leftPartial = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        com.google.crypto.tink.shaded.protobuf.ByteString byteString = this.right;
        int state = byteString.partialIsValidUtf8(leftPartial, 0, byteString.size());
        return state == 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int partialIsValidUtf8(int state, int offset, int length) {
        int toIndex = offset + length;
        int i = this.leftLength;
        if (toIndex <= i) {
            return this.left.partialIsValidUtf8(state, offset, length);
        }
        if (offset >= i) {
            return this.right.partialIsValidUtf8(state, offset - i, length);
        }
        int leftLength = i - offset;
        int leftPartial = this.left.partialIsValidUtf8(state, offset, leftLength);
        return this.right.partialIsValidUtf8(leftPartial, 0, length - leftLength);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean equals(java.lang.Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof com.google.crypto.tink.shaded.protobuf.ByteString)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString otherByteString = (com.google.crypto.tink.shaded.protobuf.ByteString) other;
        if (this.totalLength != otherByteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int thisHash = peekCachedHashCode();
        int thatHash = otherByteString.peekCachedHashCode();
        if (thisHash == 0 || thatHash == 0 || thisHash == thatHash) {
            return equalsFragments(otherByteString);
        }
        return false;
    }

    private boolean equalsFragments(com.google.crypto.tink.shaded.protobuf.ByteString byteString) {
        boolean zEqualsRange;
        int i = 0;
        com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator pieceIterator = new com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator(this);
        com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString next = pieceIterator.next();
        int i2 = 0;
        com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator pieceIterator2 = new com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator(byteString);
        com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString next2 = pieceIterator2.next();
        int i3 = 0;
        while (true) {
            int size = next.size() - i;
            int size2 = next2.size() - i2;
            int iMin = java.lang.Math.min(size, size2);
            if (i == 0) {
                zEqualsRange = next.equalsRange(next2, i2, iMin);
            } else {
                zEqualsRange = next2.equalsRange(next, i, iMin);
            }
            if (!zEqualsRange) {
                return false;
            }
            i3 += iMin;
            int i4 = this.totalLength;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new java.lang.IllegalStateException();
            }
            if (iMin == size) {
                i = 0;
                next = pieceIterator.next();
            } else {
                i += iMin;
                next = next;
            }
            if (iMin == size2) {
                i2 = 0;
                next2 = pieceIterator2.next();
            } else {
                i2 += iMin;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int partialHash(int h, int offset, int length) {
        int toIndex = offset + length;
        int i = this.leftLength;
        if (toIndex <= i) {
            return this.left.partialHash(h, offset, length);
        }
        if (offset >= i) {
            return this.right.partialHash(h, offset - i, length);
        }
        int leftLength = i - offset;
        int leftPartial = this.left.partialHash(h, offset, leftLength);
        return this.right.partialHash(leftPartial, 0, length - leftLength);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public com.google.crypto.tink.shaded.protobuf.CodedInputStream newCodedInput() {
        return com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(new com.google.crypto.tink.shaded.protobuf.RopeByteString.RopeInputStream());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public java.io.InputStream newInput() {
        return new com.google.crypto.tink.shaded.protobuf.RopeByteString.RopeInputStream();
    }

    private static class Balancer {
        private final java.util.ArrayDeque<com.google.crypto.tink.shaded.protobuf.ByteString> prefixesStack;

        private Balancer() {
            this.prefixesStack = new java.util.ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.ByteString balance(com.google.crypto.tink.shaded.protobuf.ByteString left, com.google.crypto.tink.shaded.protobuf.ByteString right) {
            doBalance(left);
            doBalance(right);
            com.google.crypto.tink.shaded.protobuf.ByteString partialString = this.prefixesStack.pop();
            while (!this.prefixesStack.isEmpty()) {
                com.google.crypto.tink.shaded.protobuf.ByteString newLeft = this.prefixesStack.pop();
                partialString = new com.google.crypto.tink.shaded.protobuf.RopeByteString(newLeft, partialString);
            }
            return partialString;
        }

        private void doBalance(com.google.crypto.tink.shaded.protobuf.ByteString root) {
            if (root.isBalanced()) {
                insert(root);
            } else {
                if (root instanceof com.google.crypto.tink.shaded.protobuf.RopeByteString) {
                    com.google.crypto.tink.shaded.protobuf.RopeByteString rbs = (com.google.crypto.tink.shaded.protobuf.RopeByteString) root;
                    doBalance(rbs.left);
                    doBalance(rbs.right);
                    return;
                }
                throw new java.lang.IllegalArgumentException("Has a new type of ByteString been created? Found " + root.getClass());
            }
        }

        private void insert(com.google.crypto.tink.shaded.protobuf.ByteString byteString) {
            int depthBin = getDepthBinForLength(byteString.size());
            int binEnd = com.google.crypto.tink.shaded.protobuf.RopeByteString.minLength(depthBin + 1);
            if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= binEnd) {
                this.prefixesStack.push(byteString);
                return;
            }
            int binStart = com.google.crypto.tink.shaded.protobuf.RopeByteString.minLength(depthBin);
            com.google.crypto.tink.shaded.protobuf.ByteString newTree = this.prefixesStack.pop();
            while (true) {
                if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= binStart) {
                    break;
                }
                com.google.crypto.tink.shaded.protobuf.ByteString left = this.prefixesStack.pop();
                newTree = new com.google.crypto.tink.shaded.protobuf.RopeByteString(left, newTree);
            }
            com.google.crypto.tink.shaded.protobuf.ByteString newTree2 = new com.google.crypto.tink.shaded.protobuf.RopeByteString(newTree, byteString);
            while (!this.prefixesStack.isEmpty()) {
                int binEnd2 = com.google.crypto.tink.shaded.protobuf.RopeByteString.minLength(getDepthBinForLength(newTree2.size()) + 1);
                if (this.prefixesStack.peek().size() >= binEnd2) {
                    break;
                }
                com.google.crypto.tink.shaded.protobuf.ByteString left2 = this.prefixesStack.pop();
                newTree2 = new com.google.crypto.tink.shaded.protobuf.RopeByteString(left2, newTree2);
            }
            this.prefixesStack.push(newTree2);
        }

        private int getDepthBinForLength(int length) {
            int depth = java.util.Arrays.binarySearch(com.google.crypto.tink.shaded.protobuf.RopeByteString.minLengthByDepth, length);
            if (depth < 0) {
                int insertionPoint = -(depth + 1);
                return insertionPoint - 1;
            }
            return depth;
        }
    }

    private static final class PieceIterator implements java.util.Iterator<com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString> {
        private final java.util.ArrayDeque<com.google.crypto.tink.shaded.protobuf.RopeByteString> breadCrumbs;
        private com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString next;

        private PieceIterator(com.google.crypto.tink.shaded.protobuf.ByteString root) {
            if (root instanceof com.google.crypto.tink.shaded.protobuf.RopeByteString) {
                com.google.crypto.tink.shaded.protobuf.RopeByteString rbs = (com.google.crypto.tink.shaded.protobuf.RopeByteString) root;
                java.util.ArrayDeque<com.google.crypto.tink.shaded.protobuf.RopeByteString> arrayDeque = new java.util.ArrayDeque<>(rbs.getTreeDepth());
                this.breadCrumbs = arrayDeque;
                arrayDeque.push(rbs);
                this.next = getLeafByLeft(rbs.left);
                return;
            }
            this.breadCrumbs = null;
            this.next = (com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString) root;
        }

        private com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString getLeafByLeft(com.google.crypto.tink.shaded.protobuf.ByteString root) {
            com.google.crypto.tink.shaded.protobuf.ByteString pos = root;
            while (pos instanceof com.google.crypto.tink.shaded.protobuf.RopeByteString) {
                com.google.crypto.tink.shaded.protobuf.RopeByteString rbs = (com.google.crypto.tink.shaded.protobuf.RopeByteString) pos;
                this.breadCrumbs.push(rbs);
                pos = rbs.left;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString) pos;
        }

        private com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString getNextNonEmptyLeaf() {
            com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString result;
            do {
                java.util.ArrayDeque<com.google.crypto.tink.shaded.protobuf.RopeByteString> arrayDeque = this.breadCrumbs;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    result = getLeafByLeft(this.breadCrumbs.pop().right);
                } else {
                    return null;
                }
            } while (result.isEmpty());
            return result;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString next() {
            if (this.next == null) {
                throw new java.util.NoSuchElementException();
            }
            com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString result = this.next;
            this.next = getNextNonEmptyLeaf();
            return result;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    java.lang.Object writeReplace() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(toByteArray());
    }

    private void readObject(java.io.ObjectInputStream in) throws java.io.IOException {
        throw new java.io.InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    private class RopeInputStream extends java.io.InputStream {
        private com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator pieceIterator;

        public RopeInputStream() {
            initialize();
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int offset, int length) {
            if (b == null) {
                throw new java.lang.NullPointerException();
            }
            if (offset < 0 || length < 0 || length > b.length - offset) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            int bytesRead = readSkipInternal(b, offset, length);
            if (bytesRead == 0 && (length > 0 || availableInternal() == 0)) {
                return -1;
            }
            return bytesRead;
        }

        @Override // java.io.InputStream
        public long skip(long length) {
            if (length < 0) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            if (length > 2147483647L) {
                length = 2147483647L;
            }
            return readSkipInternal(null, 0, (int) length);
        }

        private int readSkipInternal(byte[] b, int offset, int length) {
            int bytesRemaining = length;
            while (bytesRemaining > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.currentPiece == null) {
                    break;
                }
                int currentPieceRemaining = this.currentPieceSize - this.currentPieceIndex;
                int count = java.lang.Math.min(currentPieceRemaining, bytesRemaining);
                if (b != null) {
                    this.currentPiece.copyTo(b, this.currentPieceIndex, offset, count);
                    offset += count;
                }
                this.currentPieceIndex += count;
                bytesRemaining -= count;
            }
            return length - bytesRemaining;
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            advanceIfCurrentPieceFullyRead();
            com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString leafByteString = this.currentPiece;
            if (leafByteString == null) {
                return -1;
            }
            int i = this.currentPieceIndex;
            this.currentPieceIndex = i + 1;
            return leafByteString.byteAt(i) & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        }

        @Override // java.io.InputStream
        public int available() throws java.io.IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public void mark(int readAheadLimit) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            initialize();
            readSkipInternal(null, 0, this.mark);
        }

        private void initialize() {
            com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator pieceIterator = new com.google.crypto.tink.shaded.protobuf.RopeByteString.PieceIterator(com.google.crypto.tink.shaded.protobuf.RopeByteString.this);
            this.pieceIterator = pieceIterator;
            com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString next = pieceIterator.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece != null) {
                int i = this.currentPieceIndex;
                int i2 = this.currentPieceSize;
                if (i == i2) {
                    this.currentPieceOffsetInRope += i2;
                    this.currentPieceIndex = 0;
                    if (this.pieceIterator.hasNext()) {
                        com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString next = this.pieceIterator.next();
                        this.currentPiece = next;
                        this.currentPieceSize = next.size();
                    } else {
                        this.currentPiece = null;
                        this.currentPieceSize = 0;
                    }
                }
            }
        }

        private int availableInternal() {
            int bytesRead = this.currentPieceOffsetInRope + this.currentPieceIndex;
            return com.google.crypto.tink.shaded.protobuf.RopeByteString.this.size() - bytesRead;
        }
    }
}
