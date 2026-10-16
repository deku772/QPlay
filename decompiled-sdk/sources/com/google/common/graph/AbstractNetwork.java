package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractNetwork<N, E> implements com.google.common.graph.Network<N, E> {

    /* renamed from: com.google.common.graph.AbstractNetwork$1, reason: invalid class name */
    class AnonymousClass1 extends com.google.common.graph.AbstractGraph<N> {
        AnonymousClass1() {
        }

        @Override // com.google.common.graph.PredecessorsFunction
        public /* bridge */ /* synthetic */ java.lang.Iterable predecessors(java.lang.Object obj) {
            return predecessors((com.google.common.graph.AbstractNetwork.AnonymousClass1) obj);
        }

        @Override // com.google.common.graph.SuccessorsFunction
        public /* bridge */ /* synthetic */ java.lang.Iterable successors(java.lang.Object obj) {
            return successors((com.google.common.graph.AbstractNetwork.AnonymousClass1) obj);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public java.util.Set<N> nodes() {
            return com.google.common.graph.AbstractNetwork.this.nodes();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public java.util.Set<com.google.common.graph.EndpointPair<N>> edges() {
            if (com.google.common.graph.AbstractNetwork.this.allowsParallelEdges()) {
                return super.edges();
            }
            return new java.util.AbstractSet<com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.1.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<com.google.common.graph.EndpointPair<N>> iterator() {
                    return com.google.common.collect.Iterators.transform(com.google.common.graph.AbstractNetwork.this.edges().iterator(), new com.google.common.base.Function<E, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.1.1.1
                        @Override // com.google.common.base.Function
                        public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                            return apply((com.google.common.graph.AbstractNetwork.AnonymousClass1.C00171.C00181) obj);
                        }

                        @Override // com.google.common.base.Function
                        public com.google.common.graph.EndpointPair<N> apply(E edge) {
                            return com.google.common.graph.AbstractNetwork.this.incidentNodes(edge);
                        }
                    });
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return com.google.common.graph.AbstractNetwork.this.edges().size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
                    if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                        return false;
                    }
                    com.google.common.graph.EndpointPair<?> endpointPair = (com.google.common.graph.EndpointPair) obj;
                    return com.google.common.graph.AbstractNetwork.AnonymousClass1.this.isOrderingCompatible(endpointPair) && com.google.common.graph.AbstractNetwork.AnonymousClass1.this.nodes().contains(endpointPair.nodeU()) && com.google.common.graph.AbstractNetwork.AnonymousClass1.this.successors((com.google.common.graph.AbstractNetwork.AnonymousClass1) endpointPair.nodeU()).contains(endpointPair.nodeV());
                }
            };
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public com.google.common.graph.ElementOrder<N> nodeOrder() {
            return com.google.common.graph.AbstractNetwork.this.nodeOrder();
        }

        @Override // com.google.common.graph.AbstractGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        public com.google.common.graph.ElementOrder<N> incidentEdgeOrder() {
            return com.google.common.graph.ElementOrder.unordered();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean isDirected() {
            return com.google.common.graph.AbstractNetwork.this.isDirected();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public boolean allowsSelfLoops() {
            return com.google.common.graph.AbstractNetwork.this.allowsSelfLoops();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        public java.util.Set<N> adjacentNodes(N node) {
            return com.google.common.graph.AbstractNetwork.this.adjacentNodes(node);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.PredecessorsFunction
        public java.util.Set<N> predecessors(N node) {
            return com.google.common.graph.AbstractNetwork.this.predecessors((com.google.common.graph.AbstractNetwork) node);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction
        public java.util.Set<N> successors(N node) {
            return com.google.common.graph.AbstractNetwork.this.successors((com.google.common.graph.AbstractNetwork) node);
        }
    }

    @Override // com.google.common.graph.Network
    public com.google.common.graph.Graph<N> asGraph() {
        return new com.google.common.graph.AbstractNetwork.AnonymousClass1();
    }

    @Override // com.google.common.graph.Network
    public int degree(N node) {
        if (isDirected()) {
            return com.google.common.math.IntMath.saturatedAdd(inEdges(node).size(), outEdges(node).size());
        }
        return com.google.common.math.IntMath.saturatedAdd(incidentEdges(node).size(), edgesConnecting(node, node).size());
    }

    @Override // com.google.common.graph.Network
    public int inDegree(N node) {
        return isDirected() ? inEdges(node).size() : degree(node);
    }

    @Override // com.google.common.graph.Network
    public int outDegree(N node) {
        return isDirected() ? outEdges(node).size() : degree(node);
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> adjacentEdges(E edge) {
        com.google.common.graph.EndpointPair<N> endpointPair = incidentNodes(edge);
        java.util.Set<E> endpointPairIncidentEdges = com.google.common.collect.Sets.union(incidentEdges(endpointPair.nodeU()), incidentEdges(endpointPair.nodeV()));
        return com.google.common.collect.Sets.difference(endpointPairIncidentEdges, com.google.common.collect.ImmutableSet.of((java.lang.Object) edge));
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> edgesConnecting(N nodeU, N nodeV) {
        java.util.Set<E> outEdgesU = outEdges(nodeU);
        java.util.Set<E> inEdgesV = inEdges(nodeV);
        if (outEdgesU.size() <= inEdgesV.size()) {
            return java.util.Collections.unmodifiableSet(com.google.common.collect.Sets.filter(outEdgesU, connectedPredicate(nodeU, nodeV)));
        }
        return java.util.Collections.unmodifiableSet(com.google.common.collect.Sets.filter(inEdgesV, connectedPredicate(nodeV, nodeU)));
    }

    @Override // com.google.common.graph.Network
    public java.util.Set<E> edgesConnecting(com.google.common.graph.EndpointPair<N> endpoints) {
        validateEndpoints(endpoints);
        return edgesConnecting(endpoints.nodeU(), endpoints.nodeV());
    }

    private com.google.common.base.Predicate<E> connectedPredicate(final N nodePresent, final N nodeToCheck) {
        return new com.google.common.base.Predicate<E>() { // from class: com.google.common.graph.AbstractNetwork.2
            @Override // com.google.common.base.Predicate
            public boolean apply(E edge) {
                return com.google.common.graph.AbstractNetwork.this.incidentNodes(edge).adjacentNode(nodePresent).equals(nodeToCheck);
            }
        };
    }

    @Override // com.google.common.graph.Network
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public E edgeConnectingOrNull(N nodeU, N nodeV) {
        java.util.Set<E> edgesConnecting = edgesConnecting(nodeU, nodeV);
        int size = edgesConnecting.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return edgesConnecting.iterator().next();
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", nodeU, nodeV));
    }

    @Override // com.google.common.graph.Network
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public E edgeConnectingOrNull(com.google.common.graph.EndpointPair<N> endpoints) {
        validateEndpoints(endpoints);
        return edgeConnectingOrNull(endpoints.nodeU(), endpoints.nodeV());
    }

    @Override // com.google.common.graph.Network
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        com.google.common.base.Preconditions.checkNotNull(nodeU);
        com.google.common.base.Preconditions.checkNotNull(nodeV);
        return nodes().contains(nodeU) && successors((com.google.common.graph.AbstractNetwork<N, E>) nodeU).contains(nodeV);
    }

    @Override // com.google.common.graph.Network
    public boolean hasEdgeConnecting(com.google.common.graph.EndpointPair<N> endpoints) {
        com.google.common.base.Preconditions.checkNotNull(endpoints);
        if (!isOrderingCompatible(endpoints)) {
            return false;
        }
        return hasEdgeConnecting(endpoints.nodeU(), endpoints.nodeV());
    }

    protected final void validateEndpoints(com.google.common.graph.EndpointPair<?> endpoints) {
        com.google.common.base.Preconditions.checkNotNull(endpoints);
        com.google.common.base.Preconditions.checkArgument(isOrderingCompatible(endpoints), "Mismatch: unordered endpoints cannot be used with directed graphs");
    }

    protected final boolean isOrderingCompatible(com.google.common.graph.EndpointPair<?> endpoints) {
        return endpoints.isOrdered() || !isDirected();
    }

    @Override // com.google.common.graph.Network
    public final boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.graph.Network)) {
            return false;
        }
        com.google.common.graph.Network<?, ?> other = (com.google.common.graph.Network) obj;
        return isDirected() == other.isDirected() && nodes().equals(other.nodes()) && edgeIncidentNodesMap(this).equals(edgeIncidentNodesMap(other));
    }

    @Override // com.google.common.graph.Network
    public final int hashCode() {
        return edgeIncidentNodesMap(this).hashCode();
    }

    public java.lang.String toString() {
        boolean zIsDirected = isDirected();
        boolean zAllowsParallelEdges = allowsParallelEdges();
        boolean zAllowsSelfLoops = allowsSelfLoops();
        java.lang.String strValueOf = java.lang.String.valueOf(nodes());
        java.lang.String strValueOf2 = java.lang.String.valueOf(edgeIncidentNodesMap(this));
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 87 + java.lang.String.valueOf(strValueOf2).length()).append("isDirected: ").append(zIsDirected).append(", allowsParallelEdges: ").append(zAllowsParallelEdges).append(", allowsSelfLoops: ").append(zAllowsSelfLoops).append(", nodes: ").append(strValueOf).append(", edges: ").append(strValueOf2).toString();
    }

    private static <N, E> java.util.Map<E, com.google.common.graph.EndpointPair<N>> edgeIncidentNodesMap(final com.google.common.graph.Network<N, E> network) {
        com.google.common.base.Function<E, com.google.common.graph.EndpointPair<N>> edgeToIncidentNodesFn = new com.google.common.base.Function<E, com.google.common.graph.EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.3
            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                return apply((com.google.common.graph.AbstractNetwork.AnonymousClass3) obj);
            }

            @Override // com.google.common.base.Function
            public com.google.common.graph.EndpointPair<N> apply(E edge) {
                return network.incidentNodes(edge);
            }
        };
        return com.google.common.collect.Maps.asMap(network.edges(), edgeToIncidentNodesFn);
    }
}
