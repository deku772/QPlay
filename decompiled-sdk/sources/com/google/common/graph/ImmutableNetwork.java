package com.google.common.graph;

@com.google.errorprone.annotations.Immutable(containerOf = {"N", "E"})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ImmutableNetwork<N, E> extends com.google.common.graph.StandardNetwork<N, E> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set adjacentNodes(java.lang.Object obj) {
        return super.adjacentNodes(obj);
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ boolean allowsParallelEdges() {
        return super.allowsParallelEdges();
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ com.google.common.graph.ElementOrder edgeOrder() {
        return super.edgeOrder();
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set edges() {
        return super.edges();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.AbstractNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set edgesConnecting(java.lang.Object obj, java.lang.Object obj2) {
        return super.edgesConnecting(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set inEdges(java.lang.Object obj) {
        return super.inEdges(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set incidentEdges(java.lang.Object obj) {
        return super.incidentEdges(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ com.google.common.graph.EndpointPair incidentNodes(java.lang.Object obj) {
        return super.incidentNodes(obj);
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ com.google.common.graph.ElementOrder nodeOrder() {
        return super.nodeOrder();
    }

    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set nodes() {
        return super.nodes();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network
    public /* bridge */ /* synthetic */ java.util.Set outEdges(java.lang.Object obj) {
        return super.outEdges(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network, com.google.common.graph.PredecessorsFunction
    public /* bridge */ /* synthetic */ java.util.Set predecessors(java.lang.Object obj) {
        return super.predecessors((com.google.common.graph.ImmutableNetwork<N, E>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.StandardNetwork, com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction
    public /* bridge */ /* synthetic */ java.util.Set successors(java.lang.Object obj) {
        return super.successors((com.google.common.graph.ImmutableNetwork<N, E>) obj);
    }

    private ImmutableNetwork(com.google.common.graph.Network<N, E> network) {
        super(com.google.common.graph.NetworkBuilder.from(network), getNodeConnections(network), getEdgeToReferenceNode(network));
    }

    public static <N, E> com.google.common.graph.ImmutableNetwork<N, E> copyOf(com.google.common.graph.Network<N, E> network) {
        if (network instanceof com.google.common.graph.ImmutableNetwork) {
            return (com.google.common.graph.ImmutableNetwork) network;
        }
        return new com.google.common.graph.ImmutableNetwork<>(network);
    }

    @java.lang.Deprecated
    public static <N, E> com.google.common.graph.ImmutableNetwork<N, E> copyOf(com.google.common.graph.ImmutableNetwork<N, E> network) {
        return (com.google.common.graph.ImmutableNetwork) com.google.common.base.Preconditions.checkNotNull(network);
    }

    @Override // com.google.common.graph.AbstractNetwork, com.google.common.graph.Network
    public com.google.common.graph.ImmutableGraph<N> asGraph() {
        return new com.google.common.graph.ImmutableGraph<>(super.asGraph());
    }

    private static <N, E> java.util.Map<N, com.google.common.graph.NetworkConnections<N, E>> getNodeConnections(com.google.common.graph.Network<N, E> network) {
        com.google.common.collect.ImmutableMap.Builder<N, com.google.common.graph.NetworkConnections<N, E>> nodeConnections = com.google.common.collect.ImmutableMap.builder();
        for (N node : network.nodes()) {
            nodeConnections.put(node, connectionsOf(network, node));
        }
        return nodeConnections.build();
    }

    private static <N, E> java.util.Map<E, N> getEdgeToReferenceNode(com.google.common.graph.Network<N, E> network) {
        com.google.common.collect.ImmutableMap.Builder<E, N> edgeToReferenceNode = com.google.common.collect.ImmutableMap.builder();
        for (E edge : network.edges()) {
            edgeToReferenceNode.put(edge, network.incidentNodes(edge).nodeU());
        }
        return edgeToReferenceNode.build();
    }

    private static <N, E> com.google.common.graph.NetworkConnections<N, E> connectionsOf(com.google.common.graph.Network<N, E> network, N node) {
        if (network.isDirected()) {
            java.util.Map<E, N> inEdgeMap = com.google.common.collect.Maps.asMap(network.inEdges(node), sourceNodeFn(network));
            java.util.Map<E, N> outEdgeMap = com.google.common.collect.Maps.asMap(network.outEdges(node), targetNodeFn(network));
            int selfLoopCount = network.edgesConnecting(node, node).size();
            if (network.allowsParallelEdges()) {
                return com.google.common.graph.DirectedMultiNetworkConnections.ofImmutable(inEdgeMap, outEdgeMap, selfLoopCount);
            }
            return com.google.common.graph.DirectedNetworkConnections.ofImmutable(inEdgeMap, outEdgeMap, selfLoopCount);
        }
        java.util.Map<E, N> incidentEdgeMap = com.google.common.collect.Maps.asMap(network.incidentEdges(node), adjacentNodeFn(network, node));
        if (network.allowsParallelEdges()) {
            return com.google.common.graph.UndirectedMultiNetworkConnections.ofImmutable(incidentEdgeMap);
        }
        return com.google.common.graph.UndirectedNetworkConnections.ofImmutable(incidentEdgeMap);
    }

    private static <N, E> com.google.common.base.Function<E, N> sourceNodeFn(final com.google.common.graph.Network<N, E> network) {
        return new com.google.common.base.Function<E, N>() { // from class: com.google.common.graph.ImmutableNetwork.1
            @Override // com.google.common.base.Function
            public N apply(E edge) {
                return network.incidentNodes(edge).source();
            }
        };
    }

    private static <N, E> com.google.common.base.Function<E, N> targetNodeFn(final com.google.common.graph.Network<N, E> network) {
        return new com.google.common.base.Function<E, N>() { // from class: com.google.common.graph.ImmutableNetwork.2
            @Override // com.google.common.base.Function
            public N apply(E edge) {
                return network.incidentNodes(edge).target();
            }
        };
    }

    private static <N, E> com.google.common.base.Function<E, N> adjacentNodeFn(final com.google.common.graph.Network<N, E> network, final N node) {
        return new com.google.common.base.Function<E, N>() { // from class: com.google.common.graph.ImmutableNetwork.3
            @Override // com.google.common.base.Function
            public N apply(E edge) {
                return network.incidentNodes(edge).adjacentNode(node);
            }
        };
    }

    public static class Builder<N, E> {
        private final com.google.common.graph.MutableNetwork<N, E> mutableNetwork;

        Builder(com.google.common.graph.NetworkBuilder<N, E> networkBuilder) {
            this.mutableNetwork = (com.google.common.graph.MutableNetwork<N, E>) networkBuilder.build();
        }

        public com.google.common.graph.ImmutableNetwork.Builder<N, E> addNode(N node) {
            this.mutableNetwork.addNode(node);
            return this;
        }

        public com.google.common.graph.ImmutableNetwork.Builder<N, E> addEdge(N nodeU, N nodeV, E edge) {
            this.mutableNetwork.addEdge(nodeU, nodeV, edge);
            return this;
        }

        public com.google.common.graph.ImmutableNetwork.Builder<N, E> addEdge(com.google.common.graph.EndpointPair<N> endpoints, E edge) {
            this.mutableNetwork.addEdge(endpoints, edge);
            return this;
        }

        public com.google.common.graph.ImmutableNetwork<N, E> build() {
            return com.google.common.graph.ImmutableNetwork.copyOf(this.mutableNetwork);
        }
    }
}
