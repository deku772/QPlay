package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class ListFieldSchema {
    private static final com.google.crypto.tink.shaded.protobuf.ListFieldSchema FULL_INSTANCE;
    private static final com.google.crypto.tink.shaded.protobuf.ListFieldSchema LITE_INSTANCE;

    abstract void makeImmutableListAt(java.lang.Object msg, long offset);

    abstract <L> void mergeListsAt(java.lang.Object msg, java.lang.Object otherMsg, long offset);

    abstract <L> java.util.List<L> mutableListAt(java.lang.Object msg, long offset);

    private ListFieldSchema() {
    }

    static {
        FULL_INSTANCE = new com.google.crypto.tink.shaded.protobuf.ListFieldSchema.ListFieldSchemaFull();
        LITE_INSTANCE = new com.google.crypto.tink.shaded.protobuf.ListFieldSchema.ListFieldSchemaLite();
    }

    static com.google.crypto.tink.shaded.protobuf.ListFieldSchema full() {
        return FULL_INSTANCE;
    }

    static com.google.crypto.tink.shaded.protobuf.ListFieldSchema lite() {
        return LITE_INSTANCE;
    }

    private static final class ListFieldSchemaFull extends com.google.crypto.tink.shaded.protobuf.ListFieldSchema {
        private static final java.lang.Class<?> UNMODIFIABLE_LIST_CLASS = java.util.Collections.unmodifiableList(java.util.Collections.emptyList()).getClass();

        private ListFieldSchemaFull() {
            super();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        <L> java.util.List<L> mutableListAt(java.lang.Object message, long offset) {
            return mutableListAt(message, offset, 10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        void makeImmutableListAt(java.lang.Object message, long offset) {
            java.lang.Object immutable;
            java.util.List<?> list = (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
            if (list instanceof com.google.crypto.tink.shaded.protobuf.LazyStringList) {
                immutable = ((com.google.crypto.tink.shaded.protobuf.LazyStringList) list).getUnmodifiableView();
            } else {
                if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection) && (list instanceof com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList)) {
                    if (((com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) list).isModifiable()) {
                        ((com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) list).makeImmutable();
                        return;
                    }
                    return;
                }
                immutable = java.util.Collections.unmodifiableList(list);
            }
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, immutable);
        }

        private static <L> java.util.List<L> mutableListAt(java.lang.Object message, long offset, int additionalCapacity) {
            java.util.List<L> list;
            java.util.List<L> list2 = getList(message, offset);
            if (list2.isEmpty()) {
                if (list2 instanceof com.google.crypto.tink.shaded.protobuf.LazyStringList) {
                    list = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList(additionalCapacity);
                } else if ((list2 instanceof com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection) && (list2 instanceof com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList)) {
                    list = ((com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) list2).mutableCopyWithCapacity2(additionalCapacity);
                } else {
                    list = new java.util.ArrayList(additionalCapacity);
                }
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, list);
                return list;
            }
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list2.getClass())) {
                java.util.ArrayList<L> newList = new java.util.ArrayList<>(list2.size() + additionalCapacity);
                newList.addAll(list2);
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, newList);
                return newList;
            }
            if (list2 instanceof com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList) {
                com.google.crypto.tink.shaded.protobuf.LazyStringArrayList newList2 = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList(list2.size() + additionalCapacity);
                newList2.addAll((com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList) list2);
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, newList2);
                return newList2;
            }
            if ((list2 instanceof com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection) && (list2 instanceof com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) && !((com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) list2).isModifiable()) {
                java.util.List<L> list3 = ((com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) list2).mutableCopyWithCapacity2(list2.size() + additionalCapacity);
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, list3);
                return list3;
            }
            return list2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        <E> void mergeListsAt(java.lang.Object msg, java.lang.Object otherMsg, long offset) {
            java.util.List<E> other = getList(otherMsg, offset);
            java.util.List<E> mine = mutableListAt(msg, offset, other.size());
            int size = mine.size();
            int otherSize = other.size();
            if (size > 0 && otherSize > 0) {
                mine.addAll(other);
            }
            java.util.List<E> merged = size > 0 ? mine : other;
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(msg, offset, merged);
        }

        static <E> java.util.List<E> getList(java.lang.Object message, long offset) {
            return (java.util.List) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
        }
    }

    private static final class ListFieldSchemaLite extends com.google.crypto.tink.shaded.protobuf.ListFieldSchema {
        private ListFieldSchemaLite() {
            super();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        <L> java.util.List<L> mutableListAt(java.lang.Object message, long offset) {
            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<L> list = getProtobufList(message, offset);
            if (!list.isModifiable()) {
                int size = list.size();
                com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<L> list2 = list.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(message, offset, list2);
                return list2;
            }
            return list;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        void makeImmutableListAt(java.lang.Object message, long offset) {
            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<?> list = getProtobufList(message, offset);
            list.makeImmutable();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        <E> void mergeListsAt(java.lang.Object msg, java.lang.Object otherMsg, long offset) {
            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> mine = getProtobufList(msg, offset);
            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> other = getProtobufList(otherMsg, offset);
            int size = mine.size();
            int otherSize = other.size();
            if (size > 0 && otherSize > 0) {
                if (!mine.isModifiable()) {
                    mine = mine.mutableCopyWithCapacity2(size + otherSize);
                }
                mine.addAll(other);
            }
            com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> merged = size > 0 ? mine : other;
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putObject(msg, offset, merged);
        }

        static <E> com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> getProtobufList(java.lang.Object message, long offset) {
            return (com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(message, offset);
        }
    }
}
