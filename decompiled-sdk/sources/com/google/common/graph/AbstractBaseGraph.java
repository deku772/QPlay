package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractBaseGraph<N> implements com.google.common.graph.BaseGraph<N> {
    AbstractBaseGraph() {
    }

    protected long edgeCount() {
        long degreeSum = 0;
        for (N node : nodes()) {
            degreeSum += degree(node);
        }
        com.google.common.base.Preconditions.checkState((1 & degreeSum) == 0);
        return degreeSum >>> 1;
    }

    @Override // com.google.common.graph.BaseGraph
    public java.util.Set<com.google.common.graph.EndpointPair<N>> edges() {
        return new java.util.AbstractSet<com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<com.google.common.graph.EndpointPair<N>> iterator() {
                return com.google.common.graph.EndpointPairIterator.of(com.google.common.graph.AbstractBaseGraph.this);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.primitives.Ints.saturatedCast(com.google.common.graph.AbstractBaseGraph.this.edgeCount());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(java.lang.Object o) {
                throw new java.lang.UnsupportedOperationException();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
                if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                    return false;
                }
                com.google.common.graph.EndpointPair<?> endpointPair = (com.google.common.graph.EndpointPair) obj;
                return com.google.common.graph.AbstractBaseGraph.this.isOrderingCompatible(endpointPair) && com.google.common.graph.AbstractBaseGraph.this.nodes().contains(endpointPair.nodeU()) && com.google.common.graph.AbstractBaseGraph.this.successors((com.google.common.graph.AbstractBaseGraph) endpointPair.nodeU()).contains(endpointPair.nodeV());
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    public com.google.common.graph.ElementOrder<N> incidentEdgeOrder() {
        return com.google.common.graph.ElementOrder.unordered();
    }

    @Override // com.google.common.graph.BaseGraph
    public java.util.Set<com.google.common.graph.EndpointPair<N>> incidentEdges(N node) {
        com.google.common.base.Preconditions.checkNotNull(node);
        com.google.common.base.Preconditions.checkArgument(nodes().contains(node), "Node %s is not an element of this graph.", node);
        return new com.google.common.graph.IncidentEdgeSet<N>(this, this, node) { // from class: com.google.common.graph.AbstractBaseGraph.2
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<com.google.common.graph.EndpointPair<N>> iterator() {
                if (this.graph.isDirected()) {
                    return com.google.common.collect.Iterators.unmodifiableIterator(com.google.common.collect.Iterators.concat(com.google.common.collect.Iterators.transform(this.graph.predecessors((com.google.common.graph.BaseGraph<N>) this.node).iterator(), new com.google.common.base.Function<N, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.2.1
                        @Override // com.google.common.base.Function
                        public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                            return apply((com.google.common.graph.AbstractBaseGraph.AnonymousClass2.AnonymousClass1) obj);
                        }

                        @Override // com.google.common.base.Function
                        public com.google.common.graph.EndpointPair<N> apply(N predecessor) {
                            return com.google.common.graph.EndpointPair.ordered(predecessor, com.google.common.graph.AbstractBaseGraph.AnonymousClass2.this.node);
                        }
                    }), com.google.common.collect.Iterators.transform(com.google.common.collect.Sets.difference(this.graph.successors((com.google.common.graph.BaseGraph<N>) this.node), com.google.common.collect.ImmutableSet.of(this.node)).iterator(), new com.google.common.base.Function<N, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.2.2
                        @Override // com.google.common.base.Function
                        public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                            return apply((com.google.common.graph.AbstractBaseGraph.AnonymousClass2.C00162) obj);
                        }

                        @Override // com.google.common.base.Function
                        public com.google.common.graph.EndpointPair<N> apply(N successor) {
                            return com.google.common.graph.EndpointPair.ordered(com.google.common.graph.AbstractBaseGraph.AnonymousClass2.this.node, successor);
                        }
                    })));
                }
                return com.google.common.collect.Iterators.unmodifiableIterator(com.google.common.collect.Iterators.transform(this.graph.adjacentNodes(this.node).iterator(), new com.google.common.base.Function<N, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.2.3
                    @Override // com.google.common.base.Function
                    public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                        return apply((com.google.common.graph.AbstractBaseGraph.AnonymousClass2.AnonymousClass3) obj);
                    }

                    @Override // com.google.common.base.Function
                    public com.google.common.graph.EndpointPair<N> apply(N adjacentNode) {
                        return com.google.common.graph.EndpointPair.unordered(com.google.common.graph.AbstractBaseGraph.AnonymousClass2.this.node, adjacentNode);
                    }
                }));
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    public int degree(N node) {
        if (isDirected()) {
            return com.google.common.math.IntMath.saturatedAdd(predecessors((com.google.common.graph.AbstractBaseGraph<N>) node).size(), successors((com.google.common.graph.AbstractBaseGraph<N>) node).size());
        }
        java.util.Set<N> neighbors = adjacentNodes(node);
        int selfLoopCount = (allowsSelfLoops() && neighbors.contains(node)) ? 1 : 0;
        return com.google.common.math.IntMath.saturatedAdd(neighbors.size(), selfLoopCount);
    }

    @Override // com.google.common.graph.BaseGraph
    public int inDegree(N node) {
        return isDirected() ? predecessors((com.google.common.graph.AbstractBaseGraph<N>) node).size() : degree(node);
    }

    @Override // com.google.common.graph.BaseGraph
    public int outDegree(N node) {
        return isDirected() ? successors((com.google.common.graph.AbstractBaseGraph<N>) node).size() : degree(node);
    }

    @Override // com.google.common.graph.BaseGraph
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        com.google.common.base.Preconditions.checkNotNull(nodeU);
        com.google.common.base.Preconditions.checkNotNull(nodeV);
        return nodes().contains(nodeU) && successors((com.google.common.graph.AbstractBaseGraph<N>) nodeU).contains(nodeV);
    }

    @Override // com.google.common.graph.BaseGraph
    public boolean hasEdgeConnecting(com.google.common.graph.EndpointPair<N> endpoints) {
        com.google.common.base.Preconditions.checkNotNull(endpoints);
        if (!isOrderingCompatible(endpoints)) {
            return false;
        }
        N nodeU = endpoints.nodeU();
        N nodeV = endpoints.nodeV();
        return nodes().contains(nodeU) && successors((com.google.common.graph.AbstractBaseGraph<N>) nodeU).contains(nodeV);
    }

    protected final void validateEndpoints(com.google.common.graph.EndpointPair<?> endpoints) {
        com.google.common.base.Preconditions.checkNotNull(endpoints);
        com.google.common.base.Preconditions.checkArgument(isOrderingCompatible(endpoints), "Mismatch: unordered endpoints cannot be used with directed graphs");
    }

    protected final boolean isOrderingCompatible(com.google.common.graph.EndpointPair<?> endpoints) {
        return endpoints.isOrdered() || !isDirected();
    }
}
