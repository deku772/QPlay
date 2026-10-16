package com.google.crypto.tink.tinkkey;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface TinkKey {
    com.google.crypto.tink.KeyTemplate getKeyTemplate();

    boolean hasSecret();
}
