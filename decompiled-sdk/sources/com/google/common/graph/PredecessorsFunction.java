package com.google.common.graph;

@com.google.errorprone.annotations.DoNotMock("Implement with a lambda, or use GraphBuilder to build a Graph with the desired edges")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface PredecessorsFunction<N> {
    java.lang.Iterable<? extends N> predecessors(N n);
}
