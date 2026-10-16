package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class StandardMutableNetwork<N, E> extends com.google.common.graph.StandardNetwork<N, E> implements com.google.common.graph.MutableNetwork<N, E> {
    StandardMutableNetwork(com.google.common.graph.NetworkBuilder<? super N, ? super E> builder) {
        super(builder);
    }

    @Override // com.google.common.graph.MutableNetwork
    public boolean addNode(N node) {
        com.google.common.base.Preconditions.checkNotNull(node, "node");
        if (containsNode(node)) {
            return false;
        }
        addNodeInternal(node);
        return true;
    }

    private com.google.common.graph.NetworkConnections<N, E> addNodeInternal(N node) {
        com.google.common.graph.NetworkConnections<N, E> connections = newConnections();
        com.google.common.base.Preconditions.checkState(this.nodeConnections.put(node, connections) == null);
        return connections;
    }

    @Override // com.google.common.graph.MutableNetwork
    public boolean addEdge(N nodeU, N nodeV, E edge) {
        com.google.common.base.Preconditions.checkNotNull(nodeU, "nodeU");
        com.google.common.base.Preconditions.checkNotNull(nodeV, "nodeV");
        com.google.common.base.Preconditions.checkNotNull(edge, "edge");
        if (containsEdge(edge)) {
            com.google.common.graph.EndpointPair<N> existingIncidentNodes = incidentNodes(edge);
            com.google.common.graph.EndpointPair<N> newIncidentNodes = com.google.common.graph.EndpointPair.of(this, nodeU, nodeV);
            com.google.common.base.Preconditions.checkArgument(existingIncidentNodes.equals(newIncidentNodes), "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.", edge, existingIncidentNodes, newIncidentNodes);
            return false;
        }
        com.google.common.graph.NetworkConnections<N, E> connectionsU = this.nodeConnections.get(nodeU);
        if (!allowsParallelEdges()) {
            com.google.common.base.Preconditions.checkArgument(connectionsU == null || !connectionsU.successors().contains(nodeV), "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.", nodeU, nodeV);
        }
        boolean isSelfLoop = nodeU.equals(nodeV);
        if (!allowsSelfLoops()) {
            com.google.common.base.Preconditions.checkArgument(!isSelfLoop, "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", nodeU);
        }
        if (connectionsU == null) {
            connectionsU = addNodeInternal(nodeU);
        }
        connectionsU.addOutEdge(edge, nodeV);
        com.google.common.graph.NetworkConnections<N, E> connectionsV = this.nodeConnections.get(nodeV);
        if (connectionsV == null) {
            connectionsV = addNodeInternal(nodeV);
        }
        connectionsV.addInEdge(edge, nodeU, isSelfLoop);
        this.edgeToReferenceNode.put(edge, nodeU);
        return true;
    }

    @Override // com.google.common.graph.MutableNetwork
    public boolean addEdge(com.google.common.graph.EndpointPair<N> endpoints, E edge) {
        validateEndpoints(endpoints);
        return addEdge(endpoints.nodeU(), endpoints.nodeV(), edge);
    }

    @Override // com.google.common.graph.MutableNetwork
    public boolean removeNode(N node) {
        com.google.common.base.Preconditions.checkNotNull(node, "node");
        com.google.common.graph.NetworkConnections<N, E> connections = this.nodeConnections.get(node);
        if (connections == null) {
            return false;
        }
        com.google.common.collect.UnmodifiableIterator<E> it = com.google.common.collect.ImmutableList.copyOf((java.util.Collection) connections.incidentEdges()).iterator();
        while (it.hasNext()) {
            E edge = it.next();
            removeEdge(edge);
        }
        this.nodeConnections.remove(node);
        return true;
    }

    @Override // com.google.common.graph.MutableNetwork
    public boolean removeEdge(E edge) {
        com.google.common.base.Preconditions.checkNotNull(edge, "edge");
        N nodeU = this.edgeToReferenceNode.get(edge);
        boolean z = false;
        if (nodeU == null) {
            return false;
        }
        com.google.common.graph.NetworkConnections<N, E> connectionsU = this.nodeConnections.get(nodeU);
        N nodeV = connectionsU.adjacentNode(edge);
        com.google.common.graph.NetworkConnections<N, E> connectionsV = this.nodeConnections.get(nodeV);
        connectionsU.removeOutEdge(edge);
        if (allowsSelfLoops() && nodeU.equals(nodeV)) {
            z = true;
        }
        connectionsV.removeInEdge(edge, z);
        this.edgeToReferenceNode.remove(edge);
        return true;
    }

    private com.google.common.graph.NetworkConnections<N, E> newConnections() {
        if (isDirected()) {
            if (allowsParallelEdges()) {
                return com.google.common.graph.DirectedMultiNetworkConnections.of();
            }
            return com.google.common.graph.DirectedNetworkConnections.of();
        }
        if (allowsParallelEdges()) {
            return com.google.common.graph.UndirectedMultiNetworkConnections.of();
        }
        return com.google.common.graph.UndirectedNetworkConnections.of();
    }
}
