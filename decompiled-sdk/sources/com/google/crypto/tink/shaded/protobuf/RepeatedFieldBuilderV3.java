package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class RepeatedFieldBuilderV3<MType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage, BType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, IType extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder> implements com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent {
    private java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> builders;
    private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.BuilderExternalList<MType, BType, IType> externalBuilderList;
    private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.MessageExternalList<MType, BType, IType> externalMessageList;
    private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.MessageOrBuilderExternalList<MType, BType, IType> externalMessageOrBuilderList;
    private boolean isClean;
    private boolean isMessagesListMutable;
    private java.util.List<MType> messages;
    private com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent parent;

    public RepeatedFieldBuilderV3(java.util.List<MType> messages, boolean isMessagesListMutable, com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent parent, boolean isClean) {
        this.messages = messages;
        this.isMessagesListMutable = isMessagesListMutable;
        this.parent = parent;
        this.isClean = isClean;
    }

    public void dispose() {
        this.parent = null;
    }

    private void ensureMutableMessageList() {
        if (!this.isMessagesListMutable) {
            this.messages = new java.util.ArrayList(this.messages);
            this.isMessagesListMutable = true;
        }
    }

    private void ensureBuilders() {
        if (this.builders == null) {
            this.builders = new java.util.ArrayList(this.messages.size());
            for (int i = 0; i < this.messages.size(); i++) {
                this.builders.add(null);
            }
        }
    }

    public int getCount() {
        return this.messages.size();
    }

    public boolean isEmpty() {
        return this.messages.isEmpty();
    }

    public MType getMessage(int i) {
        return (MType) getMessage(i, false);
    }

    private MType getMessage(int i, boolean z) {
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list == null) {
            return this.messages.get(i);
        }
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> singleFieldBuilderV3 = list.get(i);
        if (singleFieldBuilderV3 == null) {
            return this.messages.get(i);
        }
        return z ? (MType) singleFieldBuilderV3.build() : (MType) singleFieldBuilderV3.getMessage();
    }

    public BType getBuilder(int i) {
        ensureBuilders();
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> singleFieldBuilderV3 = this.builders.get(i);
        if (singleFieldBuilderV3 == null) {
            singleFieldBuilderV3 = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>(this.messages.get(i), this, this.isClean);
            this.builders.set(i, singleFieldBuilderV3);
        }
        return (BType) singleFieldBuilderV3.getBuilder();
    }

    public IType getMessageOrBuilder(int i) {
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list == null) {
            return this.messages.get(i);
        }
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> singleFieldBuilderV3 = list.get(i);
        if (singleFieldBuilderV3 == null) {
            return this.messages.get(i);
        }
        return (IType) singleFieldBuilderV3.getMessageOrBuilder();
    }

    public com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> setMessage(int index, MType message) {
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> entry;
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(message);
        ensureMutableMessageList();
        this.messages.set(index, message);
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list != null && (entry = list.set(index, null)) != null) {
            entry.dispose();
        }
        onChanged();
        incrementModCounts();
        return this;
    }

    public com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> addMessage(MType message) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(message);
        ensureMutableMessageList();
        this.messages.add(message);
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list != null) {
            list.add(null);
        }
        onChanged();
        incrementModCounts();
        return this;
    }

    public com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> addMessage(int index, MType message) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(message);
        ensureMutableMessageList();
        this.messages.add(index, message);
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list != null) {
            list.add(index, null);
        }
        onChanged();
        incrementModCounts();
        return this;
    }

    public com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> addAllMessages(java.lang.Iterable<? extends MType> values) {
        for (MType value : values) {
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(value);
        }
        int size = -1;
        if (values instanceof java.util.Collection) {
            java.util.Collection<?> collection = (java.util.Collection) values;
            if (collection.isEmpty()) {
                return this;
            }
            size = collection.size();
        }
        ensureMutableMessageList();
        if (size >= 0) {
            java.util.List<MType> list = this.messages;
            if (list instanceof java.util.ArrayList) {
                ((java.util.ArrayList) list).ensureCapacity(list.size() + size);
            }
        }
        for (MType value2 : values) {
            addMessage(value2);
        }
        onChanged();
        incrementModCounts();
        return this;
    }

    public BType addBuilder(MType mtype) {
        ensureMutableMessageList();
        ensureBuilders();
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> singleFieldBuilderV3 = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>(mtype, this, this.isClean);
        this.messages.add(null);
        this.builders.add(singleFieldBuilderV3);
        onChanged();
        incrementModCounts();
        return (BType) singleFieldBuilderV3.getBuilder();
    }

    public BType addBuilder(int i, MType mtype) {
        ensureMutableMessageList();
        ensureBuilders();
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> singleFieldBuilderV3 = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>(mtype, this, this.isClean);
        this.messages.add(i, null);
        this.builders.add(i, singleFieldBuilderV3);
        onChanged();
        incrementModCounts();
        return (BType) singleFieldBuilderV3.getBuilder();
    }

    public void remove(int index) {
        com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> entry;
        ensureMutableMessageList();
        this.messages.remove(index);
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list != null && (entry = list.remove(index)) != null) {
            entry.dispose();
        }
        onChanged();
        incrementModCounts();
    }

    public void clear() {
        this.messages = java.util.Collections.emptyList();
        this.isMessagesListMutable = false;
        java.util.List<com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType>> list = this.builders;
        if (list != null) {
            for (com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> entry : list) {
                if (entry != null) {
                    entry.dispose();
                }
            }
            this.builders = null;
        }
        onChanged();
        incrementModCounts();
    }

    public java.util.List<MType> build() {
        this.isClean = true;
        boolean z = this.isMessagesListMutable;
        if (!z && this.builders == null) {
            return this.messages;
        }
        boolean z2 = true;
        if (!z) {
            int i = 0;
            while (true) {
                if (i >= this.messages.size()) {
                    break;
                }
                MType mtype = this.messages.get(i);
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<MType, BType, IType> singleFieldBuilderV3 = this.builders.get(i);
                if (singleFieldBuilderV3 == null || singleFieldBuilderV3.build() == mtype) {
                    i++;
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                return this.messages;
            }
        }
        ensureMutableMessageList();
        for (int i2 = 0; i2 < this.messages.size(); i2++) {
            this.messages.set(i2, getMessage(i2, true));
        }
        java.util.List<MType> listUnmodifiableList = java.util.Collections.unmodifiableList(this.messages);
        this.messages = listUnmodifiableList;
        this.isMessagesListMutable = false;
        return listUnmodifiableList;
    }

    public java.util.List<MType> getMessageList() {
        if (this.externalMessageList == null) {
            this.externalMessageList = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.MessageExternalList<>(this);
        }
        return this.externalMessageList;
    }

    public java.util.List<BType> getBuilderList() {
        if (this.externalBuilderList == null) {
            this.externalBuilderList = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.BuilderExternalList<>(this);
        }
        return this.externalBuilderList;
    }

    public java.util.List<IType> getMessageOrBuilderList() {
        if (this.externalMessageOrBuilderList == null) {
            this.externalMessageOrBuilderList = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.MessageOrBuilderExternalList<>(this);
        }
        return this.externalMessageOrBuilderList;
    }

    private void onChanged() {
        com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent builderParent;
        if (this.isClean && (builderParent = this.parent) != null) {
            builderParent.markDirty();
            this.isClean = false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent
    public void markDirty() {
        onChanged();
    }

    private void incrementModCounts() {
        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.MessageExternalList<MType, BType, IType> messageExternalList = this.externalMessageList;
        if (messageExternalList != null) {
            messageExternalList.incrementModCount();
        }
        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.BuilderExternalList<MType, BType, IType> builderExternalList = this.externalBuilderList;
        if (builderExternalList != null) {
            builderExternalList.incrementModCount();
        }
        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3.MessageOrBuilderExternalList<MType, BType, IType> messageOrBuilderExternalList = this.externalMessageOrBuilderList;
        if (messageOrBuilderExternalList != null) {
            messageOrBuilderExternalList.incrementModCount();
        }
    }

    private static class MessageExternalList<MType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage, BType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, IType extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder> extends java.util.AbstractList<MType> implements java.util.List<MType> {
        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> builder;

        MessageExternalList(com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> builder) {
            this.builder = builder;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.builder.getCount();
        }

        @Override // java.util.AbstractList, java.util.List
        public MType get(int i) {
            return (MType) this.builder.getMessage(i);
        }

        void incrementModCount() {
            this.modCount++;
        }
    }

    private static class BuilderExternalList<MType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage, BType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, IType extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder> extends java.util.AbstractList<BType> implements java.util.List<BType> {
        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> builder;

        BuilderExternalList(com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> builder) {
            this.builder = builder;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.builder.getCount();
        }

        @Override // java.util.AbstractList, java.util.List
        public BType get(int i) {
            return (BType) this.builder.getBuilder(i);
        }

        void incrementModCount() {
            this.modCount++;
        }
    }

    private static class MessageOrBuilderExternalList<MType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage, BType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, IType extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder> extends java.util.AbstractList<IType> implements java.util.List<IType> {
        com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> builder;

        MessageOrBuilderExternalList(com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<MType, BType, IType> builder) {
            this.builder = builder;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.builder.getCount();
        }

        @Override // java.util.AbstractList, java.util.List
        public IType get(int i) {
            return (IType) this.builder.getMessageOrBuilder(i);
        }

        void incrementModCount() {
            this.modCount++;
        }
    }
}
