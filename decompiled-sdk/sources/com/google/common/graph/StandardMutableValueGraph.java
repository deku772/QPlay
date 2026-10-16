package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class StandardMutableValueGraph<N, V> extends com.google.common.graph.StandardValueGraph<N, V> implements com.google.common.graph.MutableValueGraph<N, V> {
    private final com.google.common.graph.ElementOrder<N> incidentEdgeOrder;

    StandardMutableValueGraph(com.google.common.graph.AbstractGraphBuilder<? super N> abstractGraphBuilder) {
        super(abstractGraphBuilder);
        this.incidentEdgeOrder = (com.google.common.graph.ElementOrder<N>) abstractGraphBuilder.incidentEdgeOrder.cast();
    }

    @Override // com.google.common.graph.AbstractValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    public com.google.common.graph.ElementOrder<N> incidentEdgeOrder() {
        return this.incidentEdgeOrder;
    }

    @Override // com.google.common.graph.MutableValueGraph
    public boolean addNode(N node) {
        com.google.common.base.Preconditions.checkNotNull(node, "node");
        if (containsNode(node)) {
            return false;
        }
        addNodeInternal(node);
        return true;
    }

    private com.google.common.graph.GraphConnections<N, V> addNodeInternal(N node) {
        com.google.common.graph.GraphConnections<N, V> connections = newConnections();
        com.google.common.base.Preconditions.checkState(this.nodeConnections.put(node, connections) == null);
        return connections;
    }

    @Override // com.google.common.graph.MutableValueGraph
    public V putEdgeValue(N nodeU, N nodeV, V value) {
        com.google.common.base.Preconditions.checkNotNull(nodeU, "nodeU");
        com.google.common.base.Preconditions.checkNotNull(nodeV, "nodeV");
        com.google.common.base.Preconditions.checkNotNull(value, "value");
        if (!allowsSelfLoops()) {
            com.google.common.base.Preconditions.checkArgument(!nodeU.equals(nodeV), "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", nodeU);
        }
        com.google.common.graph.GraphConnections<N, V> connectionsU = this.nodeConnections.get(nodeU);
        if (connectionsU == null) {
            connectionsU = addNodeInternal(nodeU);
        }
        V previousValue = connectionsU.addSuccessor(nodeV, value);
        com.google.common.graph.GraphConnections<N, V> connectionsV = this.nodeConnections.get(nodeV);
        if (connectionsV == null) {
            connectionsV = addNodeInternal(nodeV);
        }
        connectionsV.addPredecessor(nodeU, value);
        if (previousValue == null) {
            long j = this.edgeCount + 1;
            this.edgeCount = j;
            com.google.common.graph.Graphs.checkPositive(j);
        }
        return previousValue;
    }

    @Override // com.google.common.graph.MutableValueGraph
    public V putEdgeValue(com.google.common.graph.EndpointPair<N> endpoints, V value) {
        validateEndpoints(endpoints);
        return putEdgeValue(endpoints.nodeU(), endpoints.nodeV(), value);
    }

    @Override // com.google.common.graph.MutableValueGraph
    public boolean removeNode(N node) {
        com.google.common.base.Preconditions.checkNotNull(node, "node");
        com.google.common.graph.GraphConnections<N, V> connections = this.nodeConnections.get(node);
        if (connections == null) {
            return false;
        }
        if (allowsSelfLoops() && connections.removeSuccessor(node) != null) {
            connections.removePredecessor(node);
            this.edgeCount--;
        }
        for (N successor : connections.successors()) {
            this.nodeConnections.getWithoutCaching(successor).removePredecessor(node);
            this.edgeCount--;
        }
        if (isDirected()) {
            for (N predecessor : connections.predecessors()) {
                com.google.common.base.Preconditions.checkState(this.nodeConnections.getWithoutCaching(predecessor).removeSuccessor(node) != null);
                this.edgeCount--;
            }
        }
        this.nodeConnections.remove(node);
        com.google.common.graph.Graphs.checkNonNegative(this.edgeCount);
        return true;
    }

    @Override // com.google.common.graph.MutableValueGraph
    public V removeEdge(N nodeU, N nodeV) {
        com.google.common.base.Preconditions.checkNotNull(nodeU, "nodeU");
        com.google.common.base.Preconditions.checkNotNull(nodeV, "nodeV");
        com.google.common.graph.GraphConnections<N, V> connectionsU = this.nodeConnections.get(nodeU);
        com.google.common.graph.GraphConnections<N, V> connectionsV = this.nodeConnections.get(nodeV);
        if (connectionsU == null || connectionsV == null) {
            return null;
        }
        V previousValue = connectionsU.removeSuccessor(nodeV);
        if (previousValue != null) {
            connectionsV.removePredecessor(nodeU);
            long j = this.edgeCount - 1;
            this.edgeCount = j;
            com.google.common.graph.Graphs.checkNonNegative(j);
        }
        return previousValue;
    }

    @Override // com.google.common.graph.MutableValueGraph
    public V removeEdge(com.google.common.graph.EndpointPair<N> endpoints) {
        validateEndpoints(endpoints);
        return removeEdge(endpoints.nodeU(), endpoints.nodeV());
    }

    private com.google.common.graph.GraphConnections<N, V> newConnections() {
        if (isDirected()) {
            return com.google.common.graph.DirectedGraphConnections.of(this.incidentEdgeOrder);
        }
        return com.google.common.graph.UndirectedGraphConnections.of(this.incidentEdgeOrder);
    }
}
