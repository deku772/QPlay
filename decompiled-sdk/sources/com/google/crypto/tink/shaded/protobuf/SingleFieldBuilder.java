package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SingleFieldBuilder<MType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage, BType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage.Builder, IType extends com.google.crypto.tink.shaded.protobuf.MessageOrBuilder> implements com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent {
    private BType builder;
    private boolean isClean;
    private MType message;
    private com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent parent;

    public SingleFieldBuilder(MType message, com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent parent, boolean isClean) {
        this.message = (MType) com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(message);
        this.parent = parent;
        this.isClean = isClean;
    }

    public void dispose() {
        this.parent = null;
    }

    public MType getMessage() {
        if (this.message == null) {
            this.message = (MType) this.builder.buildPartial();
        }
        return this.message;
    }

    public MType build() {
        this.isClean = true;
        return (MType) getMessage();
    }

    public BType getBuilder() {
        if (this.builder == null) {
            BType btype = (BType) this.message.newBuilderForType(this);
            this.builder = btype;
            btype.mergeFrom(this.message);
            this.builder.markClean();
        }
        return this.builder;
    }

    public IType getMessageOrBuilder() {
        BType btype = this.builder;
        if (btype != null) {
            return btype;
        }
        return this.message;
    }

    public com.google.crypto.tink.shaded.protobuf.SingleFieldBuilder<MType, BType, IType> setMessage(MType message) {
        this.message = (MType) com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(message);
        BType btype = this.builder;
        if (btype != null) {
            btype.dispose();
            this.builder = null;
        }
        onChanged();
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.crypto.tink.shaded.protobuf.SingleFieldBuilder<MType, BType, IType> mergeFrom(MType r3) {
        /*
            r2 = this;
            BType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage$Builder r0 = r2.builder
            if (r0 != 0) goto Lf
            MType extends com.google.crypto.tink.shaded.protobuf.GeneratedMessage r0 = r2.message
            com.google.crypto.tink.shaded.protobuf.Message r1 = r0.getDefaultInstanceForType()
            if (r0 != r1) goto Lf
            r2.message = r3
            goto L16
        Lf:
            com.google.crypto.tink.shaded.protobuf.GeneratedMessage$Builder r0 = r2.getBuilder()
            r0.mergeFrom(r3)
        L16:
            r2.onChanged()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.SingleFieldBuilder.mergeFrom(com.google.crypto.tink.shaded.protobuf.GeneratedMessage):com.google.crypto.tink.shaded.protobuf.SingleFieldBuilder");
    }

    public com.google.crypto.tink.shaded.protobuf.SingleFieldBuilder<MType, BType, IType> clear() {
        com.google.crypto.tink.shaded.protobuf.Message defaultInstanceForType;
        MType mtype = this.message;
        if (mtype != null) {
            defaultInstanceForType = mtype.getDefaultInstanceForType();
        } else {
            defaultInstanceForType = this.builder.getDefaultInstanceForType();
        }
        this.message = (MType) defaultInstanceForType;
        BType btype = this.builder;
        if (btype != null) {
            btype.dispose();
            this.builder = null;
        }
        onChanged();
        return this;
    }

    private void onChanged() {
        com.google.crypto.tink.shaded.protobuf.GeneratedMessage.BuilderParent builderParent;
        if (this.builder != null) {
            this.message = null;
        }
        if (this.isClean && (builderParent = this.parent) != null) {
            builderParent.markDirty();
            this.isClean = false;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent
    public void markDirty() {
        onChanged();
    }
}
