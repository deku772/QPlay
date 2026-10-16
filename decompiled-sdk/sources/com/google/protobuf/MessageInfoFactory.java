package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
interface MessageInfoFactory {
    boolean isSupported(java.lang.Class<?> cls);

    com.google.protobuf.MessageInfo messageInfoFor(java.lang.Class<?> cls);
}
