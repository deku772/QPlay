package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Splitter {
    private final int limit;
    private final boolean omitEmptyStrings;
    private final com.google.common.base.Splitter.Strategy strategy;
    private final com.google.common.base.CharMatcher trimmer;

    private interface Strategy {
        java.util.Iterator<java.lang.String> iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence charSequence);
    }

    private Splitter(com.google.common.base.Splitter.Strategy strategy) {
        this(strategy, false, com.google.common.base.CharMatcher.none(), Integer.MAX_VALUE);
    }

    private Splitter(com.google.common.base.Splitter.Strategy strategy, boolean omitEmptyStrings, com.google.common.base.CharMatcher trimmer, int limit) {
        this.strategy = strategy;
        this.omitEmptyStrings = omitEmptyStrings;
        this.trimmer = trimmer;
        this.limit = limit;
    }

    public static com.google.common.base.Splitter on(char separator) {
        return on(com.google.common.base.CharMatcher.is(separator));
    }

    public static com.google.common.base.Splitter on(final com.google.common.base.CharMatcher separatorMatcher) {
        com.google.common.base.Preconditions.checkNotNull(separatorMatcher);
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence toSplit) {
                return new com.google.common.base.Splitter.SplittingIterator(splitter, toSplit) { // from class: com.google.common.base.Splitter.1.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    int separatorStart(int start) {
                        return separatorMatcher.indexIn(this.toSplit, start);
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    int separatorEnd(int separatorPosition) {
                        return separatorPosition + 1;
                    }
                };
            }
        });
    }

    public static com.google.common.base.Splitter on(final java.lang.String separator) {
        com.google.common.base.Preconditions.checkArgument(separator.length() != 0, "The separator may not be the empty string.");
        if (separator.length() == 1) {
            return on(separator.charAt(0));
        }
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence toSplit) {
                return new com.google.common.base.Splitter.SplittingIterator(splitter, toSplit) { // from class: com.google.common.base.Splitter.2.1
                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
                    
                        r1 = r1 + 1;
                     */
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public int separatorStart(int r7) {
                        /*
                            r6 = this;
                            com.google.common.base.Splitter$2 r0 = com.google.common.base.Splitter.AnonymousClass2.this
                            java.lang.String r0 = r1
                            int r0 = r0.length()
                            r1 = r7
                            java.lang.CharSequence r2 = r6.toSplit
                            int r2 = r2.length()
                            int r2 = r2 - r0
                        L10:
                            if (r1 > r2) goto L2f
                            r3 = 0
                        L13:
                            if (r3 >= r0) goto L2e
                            java.lang.CharSequence r4 = r6.toSplit
                            int r5 = r3 + r1
                            char r4 = r4.charAt(r5)
                            com.google.common.base.Splitter$2 r5 = com.google.common.base.Splitter.AnonymousClass2.this
                            java.lang.String r5 = r1
                            char r5 = r5.charAt(r3)
                            if (r4 == r5) goto L2b
                        L28:
                            int r1 = r1 + 1
                            goto L10
                        L2b:
                            int r3 = r3 + 1
                            goto L13
                        L2e:
                            return r1
                        L2f:
                            r1 = -1
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.Splitter.AnonymousClass2.AnonymousClass1.separatorStart(int):int");
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int separatorPosition) {
                        return separator.length() + separatorPosition;
                    }
                };
            }
        });
    }

    public static com.google.common.base.Splitter on(java.util.regex.Pattern separatorPattern) {
        return on(new com.google.common.base.JdkPattern(separatorPattern));
    }

    private static com.google.common.base.Splitter on(final com.google.common.base.CommonPattern separatorPattern) {
        com.google.common.base.Preconditions.checkArgument(!separatorPattern.matcher(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE).matches(), "The pattern may not match the empty string: %s", separatorPattern);
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.3
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence toSplit) {
                final com.google.common.base.CommonMatcher matcher = separatorPattern.matcher(toSplit);
                return new com.google.common.base.Splitter.SplittingIterator(this, splitter, toSplit) { // from class: com.google.common.base.Splitter.3.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorStart(int start) {
                        if (matcher.find(start)) {
                            return matcher.start();
                        }
                        return -1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int separatorPosition) {
                        return matcher.end();
                    }
                };
            }
        });
    }

    public static com.google.common.base.Splitter onPattern(java.lang.String separatorPattern) {
        return on(com.google.common.base.Platform.compilePattern(separatorPattern));
    }

    public static com.google.common.base.Splitter fixedLength(final int length) {
        com.google.common.base.Preconditions.checkArgument(length > 0, "The length may not be less than 1");
        return new com.google.common.base.Splitter(new com.google.common.base.Splitter.Strategy() { // from class: com.google.common.base.Splitter.4
            @Override // com.google.common.base.Splitter.Strategy
            public com.google.common.base.Splitter.SplittingIterator iterator(com.google.common.base.Splitter splitter, java.lang.CharSequence toSplit) {
                return new com.google.common.base.Splitter.SplittingIterator(splitter, toSplit) { // from class: com.google.common.base.Splitter.4.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorStart(int start) {
                        int nextChunkStart = length + start;
                        if (nextChunkStart < this.toSplit.length()) {
                            return nextChunkStart;
                        }
                        return -1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int separatorPosition) {
                        return separatorPosition;
                    }
                };
            }
        });
    }

    public com.google.common.base.Splitter omitEmptyStrings() {
        return new com.google.common.base.Splitter(this.strategy, true, this.trimmer, this.limit);
    }

    public com.google.common.base.Splitter limit(int maxItems) {
        com.google.common.base.Preconditions.checkArgument(maxItems > 0, "must be greater than zero: %s", maxItems);
        return new com.google.common.base.Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, maxItems);
    }

    public com.google.common.base.Splitter trimResults() {
        return trimResults(com.google.common.base.CharMatcher.whitespace());
    }

    public com.google.common.base.Splitter trimResults(com.google.common.base.CharMatcher trimmer) {
        com.google.common.base.Preconditions.checkNotNull(trimmer);
        return new com.google.common.base.Splitter(this.strategy, this.omitEmptyStrings, trimmer, this.limit);
    }

    public java.lang.Iterable<java.lang.String> split(final java.lang.CharSequence sequence) {
        com.google.common.base.Preconditions.checkNotNull(sequence);
        return new java.lang.Iterable<java.lang.String>() { // from class: com.google.common.base.Splitter.5
            @Override // java.lang.Iterable
            public java.util.Iterator<java.lang.String> iterator() {
                return com.google.common.base.Splitter.this.splittingIterator(sequence);
            }

            public java.lang.String toString() {
                return com.google.common.base.Joiner.on(", ").appendTo(new java.lang.StringBuilder().append('['), (java.lang.Iterable<?>) this).append(']').toString();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.util.Iterator<java.lang.String> splittingIterator(java.lang.CharSequence sequence) {
        return this.strategy.iterator(this, sequence);
    }

    public java.util.List<java.lang.String> splitToList(java.lang.CharSequence sequence) {
        com.google.common.base.Preconditions.checkNotNull(sequence);
        java.util.Iterator<java.lang.String> iterator = splittingIterator(sequence);
        java.util.List<java.lang.String> result = new java.util.ArrayList<>();
        while (iterator.hasNext()) {
            result.add(iterator.next());
        }
        return java.util.Collections.unmodifiableList(result);
    }

    public com.google.common.base.Splitter.MapSplitter withKeyValueSeparator(java.lang.String separator) {
        return withKeyValueSeparator(on(separator));
    }

    public com.google.common.base.Splitter.MapSplitter withKeyValueSeparator(char separator) {
        return withKeyValueSeparator(on(separator));
    }

    public com.google.common.base.Splitter.MapSplitter withKeyValueSeparator(com.google.common.base.Splitter keyValueSplitter) {
        return new com.google.common.base.Splitter.MapSplitter(keyValueSplitter);
    }

    public static final class MapSplitter {
        private static final java.lang.String INVALID_ENTRY_MESSAGE = "Chunk [%s] is not a valid entry";
        private final com.google.common.base.Splitter entrySplitter;
        private final com.google.common.base.Splitter outerSplitter;

        private MapSplitter(com.google.common.base.Splitter outerSplitter, com.google.common.base.Splitter entrySplitter) {
            this.outerSplitter = outerSplitter;
            this.entrySplitter = (com.google.common.base.Splitter) com.google.common.base.Preconditions.checkNotNull(entrySplitter);
        }

        public java.util.Map<java.lang.String, java.lang.String> split(java.lang.CharSequence sequence) {
            java.util.Map<java.lang.String, java.lang.String> map = new java.util.LinkedHashMap<>();
            for (java.lang.String entry : this.outerSplitter.split(sequence)) {
                java.util.Iterator<java.lang.String> entryFields = this.entrySplitter.splittingIterator(entry);
                com.google.common.base.Preconditions.checkArgument(entryFields.hasNext(), INVALID_ENTRY_MESSAGE, entry);
                java.lang.String key = entryFields.next();
                com.google.common.base.Preconditions.checkArgument(!map.containsKey(key), "Duplicate key [%s] found.", key);
                com.google.common.base.Preconditions.checkArgument(entryFields.hasNext(), INVALID_ENTRY_MESSAGE, entry);
                java.lang.String value = entryFields.next();
                map.put(key, value);
                com.google.common.base.Preconditions.checkArgument(!entryFields.hasNext(), INVALID_ENTRY_MESSAGE, entry);
            }
            return java.util.Collections.unmodifiableMap(map);
        }
    }

    private static abstract class SplittingIterator extends com.google.common.base.AbstractIterator<java.lang.String> {
        int limit;
        int offset = 0;
        final boolean omitEmptyStrings;
        final java.lang.CharSequence toSplit;
        final com.google.common.base.CharMatcher trimmer;

        abstract int separatorEnd(int i);

        abstract int separatorStart(int i);

        protected SplittingIterator(com.google.common.base.Splitter splitter, java.lang.CharSequence toSplit) {
            this.trimmer = splitter.trimmer;
            this.omitEmptyStrings = splitter.omitEmptyStrings;
            this.limit = splitter.limit;
            this.toSplit = toSplit;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        public java.lang.String computeNext() {
            int start;
            int end;
            int nextStart = this.offset;
            while (true) {
                int i = this.offset;
                if (i != -1) {
                    start = nextStart;
                    int separatorPosition = separatorStart(i);
                    if (separatorPosition == -1) {
                        end = this.toSplit.length();
                        this.offset = -1;
                    } else {
                        end = separatorPosition;
                        this.offset = separatorEnd(separatorPosition);
                    }
                    int i2 = this.offset;
                    if (i2 == nextStart) {
                        int i3 = i2 + 1;
                        this.offset = i3;
                        if (i3 > this.toSplit.length()) {
                            this.offset = -1;
                        }
                    } else {
                        while (start < end && this.trimmer.matches(this.toSplit.charAt(start))) {
                            start++;
                        }
                        while (end > start && this.trimmer.matches(this.toSplit.charAt(end - 1))) {
                            end--;
                        }
                        if (!this.omitEmptyStrings || start != end) {
                            break;
                        }
                        nextStart = this.offset;
                    }
                } else {
                    return endOfData();
                }
            }
            int i4 = this.limit;
            if (i4 == 1) {
                end = this.toSplit.length();
                this.offset = -1;
                while (end > start && this.trimmer.matches(this.toSplit.charAt(end - 1))) {
                    end--;
                }
            } else {
                this.limit = i4 - 1;
            }
            return this.toSplit.subSequence(start, end).toString();
        }
    }
}
