package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Files {
    private static final com.google.common.graph.SuccessorsFunction<java.io.File> FILE_TREE = new com.google.common.graph.SuccessorsFunction<java.io.File>() { // from class: com.google.common.io.Files.2
        @Override // com.google.common.graph.SuccessorsFunction
        public java.lang.Iterable<java.io.File> successors(java.io.File file) {
            java.io.File[] files;
            if (file.isDirectory() && (files = file.listFiles()) != null) {
                return java.util.Collections.unmodifiableList(java.util.Arrays.asList(files));
            }
            return com.google.common.collect.ImmutableList.of();
        }
    };
    private static final int TEMP_DIR_ATTEMPTS = 10000;

    private enum FilePredicate implements com.google.common.base.Predicate<java.io.File> {
        IS_DIRECTORY { // from class: com.google.common.io.Files.FilePredicate.1
            @Override // com.google.common.base.Predicate
            public boolean apply(java.io.File file) {
                return file.isDirectory();
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Files.isDirectory()";
            }
        },
        IS_FILE { // from class: com.google.common.io.Files.FilePredicate.2
            @Override // com.google.common.base.Predicate
            public boolean apply(java.io.File file) {
                return file.isFile();
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Files.isFile()";
            }
        }
    }

    private Files() {
    }

    public static java.io.BufferedReader newReader(java.io.File file, java.nio.charset.Charset charset) throws java.io.FileNotFoundException {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(charset);
        return new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(file), charset));
    }

    public static java.io.BufferedWriter newWriter(java.io.File file, java.nio.charset.Charset charset) throws java.io.FileNotFoundException {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(charset);
        return new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(file), charset));
    }

    public static com.google.common.io.ByteSource asByteSource(java.io.File file) {
        return new com.google.common.io.Files.FileByteSource(file);
    }

    private static final class FileByteSource extends com.google.common.io.ByteSource {
        private final java.io.File file;

        private FileByteSource(java.io.File file) {
            this.file = (java.io.File) com.google.common.base.Preconditions.checkNotNull(file);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.FileInputStream openStream() throws java.io.IOException {
            return new java.io.FileInputStream(this.file);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            if (this.file.isFile()) {
                return com.google.common.base.Optional.of(java.lang.Long.valueOf(this.file.length()));
            }
            return com.google.common.base.Optional.absent();
        }

        @Override // com.google.common.io.ByteSource
        public long size() throws java.io.IOException {
            if (!this.file.isFile()) {
                throw new java.io.FileNotFoundException(this.file.toString());
            }
            return this.file.length();
        }

        @Override // com.google.common.io.ByteSource
        public byte[] read() throws java.lang.Throwable {
            com.google.common.io.Closer closer = com.google.common.io.Closer.create();
            try {
                java.io.FileInputStream in = (java.io.FileInputStream) closer.register(openStream());
                return com.google.common.io.ByteStreams.toByteArray(in, in.getChannel().size());
            } finally {
            }
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.file);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20).append("Files.asByteSource(").append(strValueOf).append(")").toString();
        }
    }

    public static com.google.common.io.ByteSink asByteSink(java.io.File file, com.google.common.io.FileWriteMode... modes) {
        return new com.google.common.io.Files.FileByteSink(file, modes);
    }

    private static final class FileByteSink extends com.google.common.io.ByteSink {
        private final java.io.File file;
        private final com.google.common.collect.ImmutableSet<com.google.common.io.FileWriteMode> modes;

        private FileByteSink(java.io.File file, com.google.common.io.FileWriteMode... modes) {
            this.file = (java.io.File) com.google.common.base.Preconditions.checkNotNull(file);
            this.modes = com.google.common.collect.ImmutableSet.copyOf(modes);
        }

        @Override // com.google.common.io.ByteSink
        public java.io.FileOutputStream openStream() throws java.io.IOException {
            return new java.io.FileOutputStream(this.file, this.modes.contains(com.google.common.io.FileWriteMode.APPEND));
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.file);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.modes);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20 + java.lang.String.valueOf(strValueOf2).length()).append("Files.asByteSink(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    public static com.google.common.io.CharSource asCharSource(java.io.File file, java.nio.charset.Charset charset) {
        return asByteSource(file).asCharSource(charset);
    }

    public static com.google.common.io.CharSink asCharSink(java.io.File file, java.nio.charset.Charset charset, com.google.common.io.FileWriteMode... modes) {
        return asByteSink(file, modes).asCharSink(charset);
    }

    public static byte[] toByteArray(java.io.File file) throws java.io.IOException {
        return asByteSource(file).read();
    }

    @java.lang.Deprecated
    public static java.lang.String toString(java.io.File file, java.nio.charset.Charset charset) throws java.io.IOException {
        return asCharSource(file, charset).read();
    }

    public static void write(byte[] from, java.io.File to) throws java.lang.Throwable {
        asByteSink(to, new com.google.common.io.FileWriteMode[0]).write(from);
    }

    @java.lang.Deprecated
    public static void write(java.lang.CharSequence from, java.io.File to, java.nio.charset.Charset charset) throws java.lang.Throwable {
        asCharSink(to, charset, new com.google.common.io.FileWriteMode[0]).write(from);
    }

    public static void copy(java.io.File from, java.io.OutputStream to) throws java.lang.Throwable {
        asByteSource(from).copyTo(to);
    }

    public static void copy(java.io.File from, java.io.File to) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        asByteSource(from).copyTo(asByteSink(to, new com.google.common.io.FileWriteMode[0]));
    }

    @java.lang.Deprecated
    public static void copy(java.io.File from, java.nio.charset.Charset charset, java.lang.Appendable to) throws java.lang.Throwable {
        asCharSource(from, charset).copyTo(to);
    }

    @java.lang.Deprecated
    public static void append(java.lang.CharSequence from, java.io.File to, java.nio.charset.Charset charset) throws java.lang.Throwable {
        asCharSink(to, charset, com.google.common.io.FileWriteMode.APPEND).write(from);
    }

    public static boolean equal(java.io.File file1, java.io.File file2) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file1);
        com.google.common.base.Preconditions.checkNotNull(file2);
        if (file1 == file2 || file1.equals(file2)) {
            return true;
        }
        long len1 = file1.length();
        long len2 = file2.length();
        if (len1 != 0 && len2 != 0 && len1 != len2) {
            return false;
        }
        return asByteSource(file1).contentEquals(asByteSource(file2));
    }

    @java.lang.Deprecated
    public static java.io.File createTempDir() {
        java.io.File baseDir = new java.io.File(java.lang.System.getProperty("java.io.tmpdir"));
        java.lang.String baseName = new java.lang.StringBuilder(21).append(java.lang.System.currentTimeMillis()).append("-").toString();
        for (int counter = 0; counter < TEMP_DIR_ATTEMPTS; counter++) {
            java.io.File tempDir = new java.io.File(baseDir, new java.lang.StringBuilder(java.lang.String.valueOf(baseName).length() + 11).append(baseName).append(counter).toString());
            if (tempDir.mkdir()) {
                return tempDir;
            }
        }
        throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(baseName).length() + 66 + java.lang.String.valueOf(baseName).length()).append("Failed to create directory within 10000 attempts (tried ").append(baseName).append("0 to ").append(baseName).append(9999).append(')').toString());
    }

    public static void touch(java.io.File file) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        if (!file.createNewFile() && !file.setLastModified(java.lang.System.currentTimeMillis())) {
            java.lang.String strValueOf = java.lang.String.valueOf(file);
            throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 38).append("Unable to update modification time of ").append(strValueOf).toString());
        }
    }

    public static void createParentDirs(java.io.File file) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        java.io.File parent = file.getCanonicalFile().getParentFile();
        if (parent == null) {
            return;
        }
        parent.mkdirs();
        if (!parent.isDirectory()) {
            java.lang.String strValueOf = java.lang.String.valueOf(file);
            throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 39).append("Unable to create parent directories of ").append(strValueOf).toString());
        }
    }

    public static void move(java.io.File from, java.io.File to) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(from);
        com.google.common.base.Preconditions.checkNotNull(to);
        com.google.common.base.Preconditions.checkArgument(!from.equals(to), "Source %s and destination %s must be different", from, to);
        if (!from.renameTo(to)) {
            copy(from, to);
            if (!from.delete()) {
                if (!to.delete()) {
                    java.lang.String strValueOf = java.lang.String.valueOf(to);
                    throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 17).append("Unable to delete ").append(strValueOf).toString());
                }
                java.lang.String strValueOf2 = java.lang.String.valueOf(from);
                throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 17).append("Unable to delete ").append(strValueOf2).toString());
            }
        }
    }

    @java.lang.Deprecated
    public static java.lang.String readFirstLine(java.io.File file, java.nio.charset.Charset charset) throws java.io.IOException {
        return asCharSource(file, charset).readFirstLine();
    }

    public static java.util.List<java.lang.String> readLines(java.io.File file, java.nio.charset.Charset charset) throws java.io.IOException {
        return (java.util.List) asCharSource(file, charset).readLines(new com.google.common.io.LineProcessor<java.util.List<java.lang.String>>() { // from class: com.google.common.io.Files.1
            final java.util.List<java.lang.String> result = com.google.common.collect.Lists.newArrayList();

            @Override // com.google.common.io.LineProcessor
            public boolean processLine(java.lang.String line) {
                this.result.add(line);
                return true;
            }

            @Override // com.google.common.io.LineProcessor
            public java.util.List<java.lang.String> getResult() {
                return this.result;
            }
        });
    }

    @java.lang.Deprecated
    public static <T> T readLines(java.io.File file, java.nio.charset.Charset charset, com.google.common.io.LineProcessor<T> lineProcessor) throws java.io.IOException {
        return (T) asCharSource(file, charset).readLines(lineProcessor);
    }

    @java.lang.Deprecated
    public static <T> T readBytes(java.io.File file, com.google.common.io.ByteProcessor<T> byteProcessor) throws java.io.IOException {
        return (T) asByteSource(file).read(byteProcessor);
    }

    @java.lang.Deprecated
    public static com.google.common.hash.HashCode hash(java.io.File file, com.google.common.hash.HashFunction hashFunction) throws java.io.IOException {
        return asByteSource(file).hash(hashFunction);
    }

    public static java.nio.MappedByteBuffer map(java.io.File file) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(file);
        return map(file, java.nio.channels.FileChannel.MapMode.READ_ONLY);
    }

    public static java.nio.MappedByteBuffer map(java.io.File file, java.nio.channels.FileChannel.MapMode mode) throws java.io.IOException {
        return mapInternal(file, mode, -1L);
    }

    public static java.nio.MappedByteBuffer map(java.io.File file, java.nio.channels.FileChannel.MapMode mode, long size) throws java.io.IOException {
        com.google.common.base.Preconditions.checkArgument(size >= 0, "size (%s) may not be negative", size);
        return mapInternal(file, mode, size);
    }

    private static java.nio.MappedByteBuffer mapInternal(java.io.File file, java.nio.channels.FileChannel.MapMode mode, long size) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(file);
        com.google.common.base.Preconditions.checkNotNull(mode);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.RandomAccessFile raf = (java.io.RandomAccessFile) closer.register(new java.io.RandomAccessFile(file, mode == java.nio.channels.FileChannel.MapMode.READ_ONLY ? "r" : "rw"));
            java.nio.channels.FileChannel channel = (java.nio.channels.FileChannel) closer.register(raf.getChannel());
            return channel.map(mode, 0L, size == -1 ? channel.size() : size);
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String simplifyPath(java.lang.String r12) {
        /*
            com.google.common.base.Preconditions.checkNotNull(r12)
            int r0 = r12.length()
            java.lang.String r1 = "."
            if (r0 != 0) goto Lc
            return r1
        Lc:
            r0 = 47
            com.google.common.base.Splitter r2 = com.google.common.base.Splitter.on(r0)
            com.google.common.base.Splitter r2 = r2.omitEmptyStrings()
            java.lang.Iterable r2 = r2.split(r12)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r2.iterator()
        L23:
            boolean r5 = r4.hasNext()
            r6 = 0
            if (r5 == 0) goto L7f
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            r7 = -1
            int r8 = r5.hashCode()
            r9 = 46
            java.lang.String r10 = ".."
            r11 = 1
            if (r8 == r9) goto L49
            r6 = 1472(0x5c0, float:2.063E-42)
            if (r8 == r6) goto L41
        L40:
            goto L50
        L41:
            boolean r6 = r5.equals(r10)
            if (r6 == 0) goto L40
            r6 = r11
            goto L51
        L49:
            boolean r8 = r5.equals(r1)
            if (r8 == 0) goto L40
            goto L51
        L50:
            r6 = r7
        L51:
            if (r6 == 0) goto L7e
            if (r6 == r11) goto L59
            r3.add(r5)
            goto L7d
        L59:
            int r6 = r3.size()
            if (r6 <= 0) goto L79
            int r6 = r3.size()
            int r6 = r6 - r11
            java.lang.Object r6 = r3.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r6.equals(r10)
            if (r6 != 0) goto L79
            int r6 = r3.size()
            int r6 = r6 - r11
            r3.remove(r6)
            goto L7d
        L79:
            r3.add(r10)
        L7d:
            goto L23
        L7e:
            goto L23
        L7f:
            com.google.common.base.Joiner r1 = com.google.common.base.Joiner.on(r0)
            java.lang.String r1 = r1.join(r3)
            char r4 = r12.charAt(r6)
            if (r4 != r0) goto La5
            java.lang.String r0 = "/"
            java.lang.String r4 = java.lang.String.valueOf(r1)
            int r5 = r4.length()
            if (r5 == 0) goto L9e
            java.lang.String r0 = r0.concat(r4)
            goto La4
        L9e:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r0)
            r0 = r4
        La4:
            r1 = r0
        La5:
            java.lang.String r0 = "/../"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto Lb3
            r0 = 3
            java.lang.String r1 = r1.substring(r0)
            goto La5
        Lb3:
            java.lang.String r0 = "/.."
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lbe
            java.lang.String r1 = "/"
            goto Lc8
        Lbe:
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc8
            java.lang.String r1 = "."
        Lc8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.io.Files.simplifyPath(java.lang.String):java.lang.String");
    }

    public static java.lang.String getFileExtension(java.lang.String fullName) {
        com.google.common.base.Preconditions.checkNotNull(fullName);
        java.lang.String fileName = new java.io.File(fullName).getName();
        int dotIndex = fileName.lastIndexOf(46);
        return dotIndex == -1 ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : fileName.substring(dotIndex + 1);
    }

    public static java.lang.String getNameWithoutExtension(java.lang.String file) {
        com.google.common.base.Preconditions.checkNotNull(file);
        java.lang.String fileName = new java.io.File(file).getName();
        int dotIndex = fileName.lastIndexOf(46);
        return dotIndex == -1 ? fileName : fileName.substring(0, dotIndex);
    }

    public static com.google.common.graph.Traverser<java.io.File> fileTraverser() {
        return com.google.common.graph.Traverser.forTree(FILE_TREE);
    }

    public static com.google.common.base.Predicate<java.io.File> isDirectory() {
        return com.google.common.io.Files.FilePredicate.IS_DIRECTORY;
    }

    public static com.google.common.base.Predicate<java.io.File> isFile() {
        return com.google.common.io.Files.FilePredicate.IS_FILE;
    }
}
