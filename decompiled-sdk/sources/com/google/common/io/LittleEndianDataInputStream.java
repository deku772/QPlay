package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class LittleEndianDataInputStream extends java.io.FilterInputStream implements java.io.DataInput {
    public LittleEndianDataInputStream(java.io.InputStream in) {
        super((java.io.InputStream) com.google.common.base.Preconditions.checkNotNull(in));
    }

    @Override // java.io.DataInput
    public java.lang.String readLine() {
        throw new java.lang.UnsupportedOperationException("readLine is not supported");
    }

    @Override // java.io.DataInput
    public void readFully(byte[] b) throws java.io.IOException {
        com.google.common.io.ByteStreams.readFully(this, b);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] b, int off, int len) throws java.io.IOException {
        com.google.common.io.ByteStreams.readFully(this, b, off, len);
    }

    @Override // java.io.DataInput
    public int skipBytes(int n) throws java.io.IOException {
        return (int) this.in.skip(n);
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws java.io.IOException {
        int b1 = this.in.read();
        if (b1 < 0) {
            throw new java.io.EOFException();
        }
        return b1;
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws java.io.IOException {
        byte b1 = readAndCheckByte();
        byte b2 = readAndCheckByte();
        return com.google.common.primitives.Ints.fromBytes((byte) 0, (byte) 0, b2, b1);
    }

    @Override // java.io.DataInput
    public int readInt() throws java.io.IOException {
        byte b1 = readAndCheckByte();
        byte b2 = readAndCheckByte();
        byte b3 = readAndCheckByte();
        byte b4 = readAndCheckByte();
        return com.google.common.primitives.Ints.fromBytes(b4, b3, b2, b1);
    }

    @Override // java.io.DataInput
    public long readLong() throws java.io.IOException {
        byte b1 = readAndCheckByte();
        byte b2 = readAndCheckByte();
        byte b3 = readAndCheckByte();
        byte b4 = readAndCheckByte();
        byte b5 = readAndCheckByte();
        byte b6 = readAndCheckByte();
        byte b7 = readAndCheckByte();
        byte b8 = readAndCheckByte();
        return com.google.common.primitives.Longs.fromBytes(b8, b7, b6, b5, b4, b3, b2, b1);
    }

    @Override // java.io.DataInput
    public float readFloat() throws java.io.IOException {
        return java.lang.Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public double readDouble() throws java.io.IOException {
        return java.lang.Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public java.lang.String readUTF() throws java.io.IOException {
        return new java.io.DataInputStream(this.in).readUTF();
    }

    @Override // java.io.DataInput
    public short readShort() throws java.io.IOException {
        return (short) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public char readChar() throws java.io.IOException {
        return (char) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public byte readByte() throws java.io.IOException {
        return (byte) readUnsignedByte();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws java.io.IOException {
        return readUnsignedByte() != 0;
    }

    private byte readAndCheckByte() throws java.io.IOException {
        int b1 = this.in.read();
        if (-1 == b1) {
            throw new java.io.EOFException();
        }
        return (byte) b1;
    }
}
