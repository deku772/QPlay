package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
interface GraphConnections<N, V> {
    void addPredecessor(N n, V v);

    V addSuccessor(N n, V v);

    java.util.Set<N> adjacentNodes();

    java.util.Iterator<com.google.common.graph.EndpointPair<N>> incidentEdgeIterator(N n);

    java.util.Set<N> predecessors();

    void removePredecessor(N n);

    V removeSuccessor(N n);

    java.util.Set<N> successors();

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V value(N n);
}
