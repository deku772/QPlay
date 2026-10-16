package com.google.common.graph;

@com.google.errorprone.annotations.DoNotMock
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class GraphBuilder<N> extends com.google.common.graph.AbstractGraphBuilder<N> {
    private GraphBuilder(boolean directed) {
        super(directed);
    }

    public static com.google.common.graph.GraphBuilder<java.lang.Object> directed() {
        return new com.google.common.graph.GraphBuilder<>(true);
    }

    public static com.google.common.graph.GraphBuilder<java.lang.Object> undirected() {
        return new com.google.common.graph.GraphBuilder<>(false);
    }

    public static <N> com.google.common.graph.GraphBuilder<N> from(com.google.common.graph.Graph<N> graph) {
        return new com.google.common.graph.GraphBuilder(graph.isDirected()).allowsSelfLoops(graph.allowsSelfLoops()).nodeOrder(graph.nodeOrder()).incidentEdgeOrder(graph.incidentEdgeOrder());
    }

    public <N1 extends N> com.google.common.graph.ImmutableGraph.Builder<N1> immutable() {
        com.google.common.graph.GraphBuilder<N1> castBuilder = cast();
        return new com.google.common.graph.ImmutableGraph.Builder<>(castBuilder);
    }

    public com.google.common.graph.GraphBuilder<N> allowsSelfLoops(boolean allowsSelfLoops) {
        this.allowsSelfLoops = allowsSelfLoops;
        return this;
    }

    public com.google.common.graph.GraphBuilder<N> expectedNodeCount(int expectedNodeCount) {
        this.expectedNodeCount = com.google.common.base.Optional.of(java.lang.Integer.valueOf(com.google.common.graph.Graphs.checkNonNegative(expectedNodeCount)));
        return this;
    }

    public <N1 extends N> com.google.common.graph.GraphBuilder<N1> nodeOrder(com.google.common.graph.ElementOrder<N1> nodeOrder) {
        com.google.common.graph.GraphBuilder<N1> newBuilder = cast();
        newBuilder.nodeOrder = (com.google.common.graph.ElementOrder) com.google.common.base.Preconditions.checkNotNull(nodeOrder);
        return newBuilder;
    }

    public <N1 extends N> com.google.common.graph.GraphBuilder<N1> incidentEdgeOrder(com.google.common.graph.ElementOrder<N1> incidentEdgeOrder) {
        com.google.common.base.Preconditions.checkArgument(incidentEdgeOrder.type() == com.google.common.graph.ElementOrder.Type.UNORDERED || incidentEdgeOrder.type() == com.google.common.graph.ElementOrder.Type.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", incidentEdgeOrder);
        com.google.common.graph.GraphBuilder<N1> newBuilder = cast();
        newBuilder.incidentEdgeOrder = (com.google.common.graph.ElementOrder) com.google.common.base.Preconditions.checkNotNull(incidentEdgeOrder);
        return newBuilder;
    }

    public <N1 extends N> com.google.common.graph.MutableGraph<N1> build() {
        return new com.google.common.graph.StandardMutableGraph(this);
    }

    com.google.common.graph.GraphBuilder<N> copy() {
        com.google.common.graph.GraphBuilder<N> newBuilder = new com.google.common.graph.GraphBuilder<>(this.directed);
        newBuilder.allowsSelfLoops = this.allowsSelfLoops;
        newBuilder.nodeOrder = this.nodeOrder;
        newBuilder.expectedNodeCount = this.expectedNodeCount;
        newBuilder.incidentEdgeOrder = this.incidentEdgeOrder;
        return newBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N> com.google.common.graph.GraphBuilder<N1> cast() {
        return this;
    }
}
