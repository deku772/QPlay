package com.google.common.graph;

@com.google.errorprone.annotations.Immutable(containerOf = {"N"})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class EndpointPair<N> implements java.lang.Iterable<N> {
    private final N nodeU;
    private final N nodeV;

    public abstract boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    public abstract int hashCode();

    public abstract boolean isOrdered();

    public abstract N source();

    public abstract N target();

    private EndpointPair(N n, N n2) {
        this.nodeU = (N) com.google.common.base.Preconditions.checkNotNull(n);
        this.nodeV = (N) com.google.common.base.Preconditions.checkNotNull(n2);
    }

    public static <N> com.google.common.graph.EndpointPair<N> ordered(N source, N target) {
        return new com.google.common.graph.EndpointPair.Ordered(source, target);
    }

    public static <N> com.google.common.graph.EndpointPair<N> unordered(N nodeU, N nodeV) {
        return new com.google.common.graph.EndpointPair.Unordered(nodeV, nodeU);
    }

    static <N> com.google.common.graph.EndpointPair<N> of(com.google.common.graph.Graph<?> graph, N nodeU, N nodeV) {
        return graph.isDirected() ? ordered(nodeU, nodeV) : unordered(nodeU, nodeV);
    }

    static <N> com.google.common.graph.EndpointPair<N> of(com.google.common.graph.Network<?, ?> network, N nodeU, N nodeV) {
        return network.isDirected() ? ordered(nodeU, nodeV) : unordered(nodeU, nodeV);
    }

    public final N nodeU() {
        return this.nodeU;
    }

    public final N nodeV() {
        return this.nodeV;
    }

    public final N adjacentNode(java.lang.Object node) {
        if (node.equals(this.nodeU)) {
            return this.nodeV;
        }
        if (node.equals(this.nodeV)) {
            return this.nodeU;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(this);
        java.lang.String strValueOf2 = java.lang.String.valueOf(node);
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 36 + java.lang.String.valueOf(strValueOf2).length()).append("EndpointPair ").append(strValueOf).append(" does not contain node ").append(strValueOf2).toString());
    }

    @Override // java.lang.Iterable
    public final com.google.common.collect.UnmodifiableIterator<N> iterator() {
        return com.google.common.collect.Iterators.forArray(this.nodeU, this.nodeV);
    }

    private static final class Ordered<N> extends com.google.common.graph.EndpointPair<N> {
        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.iterator();
        }

        private Ordered(N source, N target) {
            super(source, target);
        }

        @Override // com.google.common.graph.EndpointPair
        public N source() {
            return nodeU();
        }

        @Override // com.google.common.graph.EndpointPair
        public N target() {
            return nodeV();
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean isOrdered() {
            return true;
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                return false;
            }
            com.google.common.graph.EndpointPair<?> other = (com.google.common.graph.EndpointPair) obj;
            if (isOrdered() != other.isOrdered()) {
                return false;
            }
            return source().equals(other.source()) && target().equals(other.target());
        }

        @Override // com.google.common.graph.EndpointPair
        public int hashCode() {
            return com.google.common.base.Objects.hashCode(source(), target());
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(source());
            java.lang.String strValueOf2 = java.lang.String.valueOf(target());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 6 + java.lang.String.valueOf(strValueOf2).length()).append("<").append(strValueOf).append(" -> ").append(strValueOf2).append(">").toString();
        }
    }

    private static final class Unordered<N> extends com.google.common.graph.EndpointPair<N> {
        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            return super.iterator();
        }

        private Unordered(N nodeU, N nodeV) {
            super(nodeU, nodeV);
        }

        @Override // com.google.common.graph.EndpointPair
        public N source() {
            throw new java.lang.UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public N target() {
            throw new java.lang.UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean isOrdered() {
            return false;
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.common.graph.EndpointPair)) {
                return false;
            }
            com.google.common.graph.EndpointPair<?> other = (com.google.common.graph.EndpointPair) obj;
            if (isOrdered() != other.isOrdered()) {
                return false;
            }
            if (nodeU().equals(other.nodeU())) {
                return nodeV().equals(other.nodeV());
            }
            return nodeU().equals(other.nodeV()) && nodeV().equals(other.nodeU());
        }

        @Override // com.google.common.graph.EndpointPair
        public int hashCode() {
            return nodeU().hashCode() + nodeV().hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(nodeU());
            java.lang.String strValueOf2 = java.lang.String.valueOf(nodeV());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 4 + java.lang.String.valueOf(strValueOf2).length()).append("[").append(strValueOf).append(", ").append(strValueOf2).append("]").toString();
        }
    }
}
