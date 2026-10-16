package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class EndpointPairIterator<N> extends com.google.common.collect.AbstractIterator<com.google.common.graph.EndpointPair<N>> {
    private final com.google.common.graph.BaseGraph<N> graph;
    protected N node;
    private final java.util.Iterator<N> nodeIterator;
    protected java.util.Iterator<N> successorIterator;

    static <N> com.google.common.graph.EndpointPairIterator<N> of(com.google.common.graph.BaseGraph<N> graph) {
        return graph.isDirected() ? new com.google.common.graph.EndpointPairIterator.Directed(graph) : new com.google.common.graph.EndpointPairIterator.Undirected(graph);
    }

    private EndpointPairIterator(com.google.common.graph.BaseGraph<N> graph) {
        this.node = null;
        this.successorIterator = com.google.common.collect.ImmutableSet.of().iterator();
        this.graph = graph;
        this.nodeIterator = graph.nodes().iterator();
    }

    protected final boolean advance() {
        com.google.common.base.Preconditions.checkState(!this.successorIterator.hasNext());
        if (!this.nodeIterator.hasNext()) {
            return false;
        }
        N next = this.nodeIterator.next();
        this.node = next;
        this.successorIterator = this.graph.successors((com.google.common.graph.BaseGraph<N>) next).iterator();
        return true;
    }

    private static final class Directed<N> extends com.google.common.graph.EndpointPairIterator<N> {
        private Directed(com.google.common.graph.BaseGraph<N> graph) {
            super(graph);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        public com.google.common.graph.EndpointPair<N> computeNext() {
            while (!this.successorIterator.hasNext()) {
                if (!advance()) {
                    return endOfData();
                }
            }
            return com.google.common.graph.EndpointPair.ordered(this.node, this.successorIterator.next());
        }
    }

    private static final class Undirected<N> extends com.google.common.graph.EndpointPairIterator<N> {
        private java.util.Set<N> visitedNodes;

        private Undirected(com.google.common.graph.BaseGraph<N> graph) {
            super(graph);
            this.visitedNodes = com.google.common.collect.Sets.newHashSetWithExpectedSize(graph.nodes().size());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        public com.google.common.graph.EndpointPair<N> computeNext() {
            while (true) {
                if (this.successorIterator.hasNext()) {
                    N otherNode = this.successorIterator.next();
                    if (!this.visitedNodes.contains(otherNode)) {
                        return com.google.common.graph.EndpointPair.unordered(this.node, otherNode);
                    }
                } else {
                    this.visitedNodes.add(this.node);
                    if (!advance()) {
                        this.visitedNodes = null;
                        return endOfData();
                    }
                }
            }
        }
    }
}
