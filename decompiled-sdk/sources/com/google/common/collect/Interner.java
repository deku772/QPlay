package com.google.common.collect;

@com.google.errorprone.annotations.DoNotMock("Use Interners.new*Interner")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Interner<E> {
    E intern(E e);
}
