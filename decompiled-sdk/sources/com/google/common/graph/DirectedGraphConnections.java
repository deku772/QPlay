package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class DirectedGraphConnections<N, V> implements com.google.common.graph.GraphConnections<N, V> {
    private static final java.lang.Object PRED = new java.lang.Object();
    private final java.util.Map<N, java.lang.Object> adjacentNodeValues;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private final java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> orderedNodeConnections;
    private int predecessorCount;
    private int successorCount;

    private static final class PredAndSucc {
        private final java.lang.Object successorValue;

        PredAndSucc(java.lang.Object successorValue) {
            this.successorValue = successorValue;
        }
    }

    private static abstract class NodeConnection<N> {
        final N node;

        NodeConnection(N n) {
            this.node = (N) com.google.common.base.Preconditions.checkNotNull(n);
        }

        static final class Pred<N> extends com.google.common.graph.DirectedGraphConnections.NodeConnection<N> {
            Pred(N node) {
                super(node);
            }

            public boolean equals(java.lang.Object that) {
                if (that instanceof com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred) {
                    return this.node.equals(((com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred) that).node);
                }
                return false;
            }

            public int hashCode() {
                return com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred.class.hashCode() + this.node.hashCode();
            }
        }

        static final class Succ<N> extends com.google.common.graph.DirectedGraphConnections.NodeConnection<N> {
            Succ(N node) {
                super(node);
            }

            public boolean equals(java.lang.Object that) {
                if (that instanceof com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ) {
                    return this.node.equals(((com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ) that).node);
                }
                return false;
            }

            public int hashCode() {
                return com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ.class.hashCode() + this.node.hashCode();
            }
        }
    }

    private DirectedGraphConnections(java.util.Map<N, java.lang.Object> adjacentNodeValues, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> orderedNodeConnections, int predecessorCount, int successorCount) {
        this.adjacentNodeValues = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(adjacentNodeValues);
        this.orderedNodeConnections = orderedNodeConnections;
        this.predecessorCount = com.google.common.graph.Graphs.checkNonNegative(predecessorCount);
        this.successorCount = com.google.common.graph.Graphs.checkNonNegative(successorCount);
        com.google.common.base.Preconditions.checkState(predecessorCount <= adjacentNodeValues.size() && successorCount <= adjacentNodeValues.size());
    }

    static <N, V> com.google.common.graph.DirectedGraphConnections<N, V> of(com.google.common.graph.ElementOrder<N> incidentEdgeOrder) {
        java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> orderedNodeConnections;
        int i = com.google.common.graph.DirectedGraphConnections.AnonymousClass8.$SwitchMap$com$google$common$graph$ElementOrder$Type[incidentEdgeOrder.type().ordinal()];
        if (i == 1) {
            orderedNodeConnections = null;
        } else if (i == 2) {
            orderedNodeConnections = new java.util.ArrayList<>();
        } else {
            throw new java.lang.AssertionError(incidentEdgeOrder.type());
        }
        return new com.google.common.graph.DirectedGraphConnections<>(new java.util.HashMap(4, 1.0f), orderedNodeConnections, 0, 0);
    }

    /* renamed from: com.google.common.graph.DirectedGraphConnections$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$graph$ElementOrder$Type;

        static {
            int[] iArr = new int[com.google.common.graph.ElementOrder.Type.values().length];
            $SwitchMap$com$google$common$graph$ElementOrder$Type = iArr;
            try {
                iArr[com.google.common.graph.ElementOrder.Type.UNORDERED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$common$graph$ElementOrder$Type[com.google.common.graph.ElementOrder.Type.STABLE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    static <N, V> com.google.common.graph.DirectedGraphConnections<N, V> ofImmutable(N thisNode, java.lang.Iterable<com.google.common.graph.EndpointPair<N>> incidentEdges, com.google.common.base.Function<N, V> successorNodeToValueFn) {
        com.google.common.base.Preconditions.checkNotNull(thisNode);
        com.google.common.base.Preconditions.checkNotNull(successorNodeToValueFn);
        java.util.Map<N, java.lang.Object> adjacentNodeValues = new java.util.HashMap<>();
        com.google.common.collect.ImmutableList.Builder<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> orderedNodeConnectionsBuilder = com.google.common.collect.ImmutableList.builder();
        int predecessorCount = 0;
        int successorCount = 0;
        for (com.google.common.graph.EndpointPair<N> incidentEdge : incidentEdges) {
            if (incidentEdge.nodeU().equals(thisNode) && incidentEdge.nodeV().equals(thisNode)) {
                adjacentNodeValues.put(thisNode, new com.google.common.graph.DirectedGraphConnections.PredAndSucc(successorNodeToValueFn.apply(thisNode)));
                orderedNodeConnectionsBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>>) new com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred<>(thisNode));
                orderedNodeConnectionsBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>>) new com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ<>(thisNode));
                predecessorCount++;
                successorCount++;
            } else if (incidentEdge.nodeV().equals(thisNode)) {
                N predecessor = incidentEdge.nodeU();
                java.lang.Object existingValue = adjacentNodeValues.put(predecessor, PRED);
                if (existingValue != null) {
                    adjacentNodeValues.put(predecessor, new com.google.common.graph.DirectedGraphConnections.PredAndSucc(existingValue));
                }
                orderedNodeConnectionsBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>>) new com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred<>(predecessor));
                predecessorCount++;
            } else {
                com.google.common.base.Preconditions.checkArgument(incidentEdge.nodeU().equals(thisNode));
                N successor = incidentEdge.nodeV();
                V value = successorNodeToValueFn.apply(successor);
                java.lang.Object existingValue2 = adjacentNodeValues.put(successor, value);
                if (existingValue2 != null) {
                    com.google.common.base.Preconditions.checkArgument(existingValue2 == PRED);
                    adjacentNodeValues.put(successor, new com.google.common.graph.DirectedGraphConnections.PredAndSucc(value));
                }
                orderedNodeConnectionsBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>>) new com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ<>(successor));
                successorCount++;
            }
        }
        return new com.google.common.graph.DirectedGraphConnections<>(adjacentNodeValues, orderedNodeConnectionsBuilder.build(), predecessorCount, successorCount);
    }

    @Override // com.google.common.graph.GraphConnections
    public java.util.Set<N> adjacentNodes() {
        if (this.orderedNodeConnections == null) {
            return java.util.Collections.unmodifiableSet(this.adjacentNodeValues.keySet());
        }
        return new java.util.AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<N> iterator() {
                final java.util.Iterator<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> nodeConnections = com.google.common.graph.DirectedGraphConnections.this.orderedNodeConnections.iterator();
                final java.util.Set<N> seenNodes = new java.util.HashSet<>();
                return new com.google.common.collect.AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.1.1
                    @Override // com.google.common.collect.AbstractIterator
                    protected N computeNext() {
                        while (nodeConnections.hasNext()) {
                            com.google.common.graph.DirectedGraphConnections.NodeConnection<N> nodeConnection = (com.google.common.graph.DirectedGraphConnections.NodeConnection) nodeConnections.next();
                            boolean added = seenNodes.add(nodeConnection.node);
                            if (added) {
                                return nodeConnection.node;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.graph.DirectedGraphConnections.this.adjacentNodeValues.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
                return com.google.common.graph.DirectedGraphConnections.this.adjacentNodeValues.containsKey(obj);
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    public java.util.Set<N> predecessors() {
        return new java.util.AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.2
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<N> iterator() {
                if (com.google.common.graph.DirectedGraphConnections.this.orderedNodeConnections == null) {
                    final java.util.Iterator<java.util.Map.Entry<N, java.lang.Object>> entries = com.google.common.graph.DirectedGraphConnections.this.adjacentNodeValues.entrySet().iterator();
                    return new com.google.common.collect.AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.2.1
                        @Override // com.google.common.collect.AbstractIterator
                        protected N computeNext() {
                            while (entries.hasNext()) {
                                java.util.Map.Entry<N, java.lang.Object> entry = (java.util.Map.Entry) entries.next();
                                if (com.google.common.graph.DirectedGraphConnections.isPredecessor(entry.getValue())) {
                                    return entry.getKey();
                                }
                            }
                            return endOfData();
                        }
                    };
                }
                final java.util.Iterator<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> nodeConnections = com.google.common.graph.DirectedGraphConnections.this.orderedNodeConnections.iterator();
                return new com.google.common.collect.AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.2.2
                    @Override // com.google.common.collect.AbstractIterator
                    protected N computeNext() {
                        while (nodeConnections.hasNext()) {
                            com.google.common.graph.DirectedGraphConnections.NodeConnection<N> nodeConnection = (com.google.common.graph.DirectedGraphConnections.NodeConnection) nodeConnections.next();
                            if (nodeConnection instanceof com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred) {
                                return nodeConnection.node;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.graph.DirectedGraphConnections.this.predecessorCount;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
                return com.google.common.graph.DirectedGraphConnections.isPredecessor(com.google.common.graph.DirectedGraphConnections.this.adjacentNodeValues.get(obj));
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    public java.util.Set<N> successors() {
        return new java.util.AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<N> iterator() {
                if (com.google.common.graph.DirectedGraphConnections.this.orderedNodeConnections == null) {
                    final java.util.Iterator<java.util.Map.Entry<N, java.lang.Object>> entries = com.google.common.graph.DirectedGraphConnections.this.adjacentNodeValues.entrySet().iterator();
                    return new com.google.common.collect.AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.3.1
                        @Override // com.google.common.collect.AbstractIterator
                        protected N computeNext() {
                            while (entries.hasNext()) {
                                java.util.Map.Entry<N, java.lang.Object> entry = (java.util.Map.Entry) entries.next();
                                if (com.google.common.graph.DirectedGraphConnections.isSuccessor(entry.getValue())) {
                                    return entry.getKey();
                                }
                            }
                            return endOfData();
                        }
                    };
                }
                final java.util.Iterator<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> nodeConnections = com.google.common.graph.DirectedGraphConnections.this.orderedNodeConnections.iterator();
                return new com.google.common.collect.AbstractIterator<N>(this) { // from class: com.google.common.graph.DirectedGraphConnections.3.2
                    @Override // com.google.common.collect.AbstractIterator
                    protected N computeNext() {
                        while (nodeConnections.hasNext()) {
                            com.google.common.graph.DirectedGraphConnections.NodeConnection<N> nodeConnection = (com.google.common.graph.DirectedGraphConnections.NodeConnection) nodeConnections.next();
                            if (nodeConnection instanceof com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ) {
                                return nodeConnection.node;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.graph.DirectedGraphConnections.this.successorCount;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
                return com.google.common.graph.DirectedGraphConnections.isSuccessor(com.google.common.graph.DirectedGraphConnections.this.adjacentNodeValues.get(obj));
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    public java.util.Iterator<com.google.common.graph.EndpointPair<N>> incidentEdgeIterator(final N thisNode) {
        final java.util.Iterator<com.google.common.graph.EndpointPair<N>> resultWithDoubleSelfLoop;
        com.google.common.base.Preconditions.checkNotNull(thisNode);
        java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> list = this.orderedNodeConnections;
        if (list == null) {
            resultWithDoubleSelfLoop = com.google.common.collect.Iterators.concat(com.google.common.collect.Iterators.transform(predecessors().iterator(), new com.google.common.base.Function<N, com.google.common.graph.EndpointPair<N>>(this) { // from class: com.google.common.graph.DirectedGraphConnections.4
                @Override // com.google.common.base.Function
                public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                    return apply((com.google.common.graph.DirectedGraphConnections.AnonymousClass4) obj);
                }

                @Override // com.google.common.base.Function
                public com.google.common.graph.EndpointPair<N> apply(N predecessor) {
                    return com.google.common.graph.EndpointPair.ordered(predecessor, thisNode);
                }
            }), com.google.common.collect.Iterators.transform(successors().iterator(), new com.google.common.base.Function<N, com.google.common.graph.EndpointPair<N>>(this) { // from class: com.google.common.graph.DirectedGraphConnections.5
                @Override // com.google.common.base.Function
                public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                    return apply((com.google.common.graph.DirectedGraphConnections.AnonymousClass5) obj);
                }

                @Override // com.google.common.base.Function
                public com.google.common.graph.EndpointPair<N> apply(N successor) {
                    return com.google.common.graph.EndpointPair.ordered(thisNode, successor);
                }
            }));
        } else {
            resultWithDoubleSelfLoop = com.google.common.collect.Iterators.transform(list.iterator(), new com.google.common.base.Function<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>, com.google.common.graph.EndpointPair<N>>(this) { // from class: com.google.common.graph.DirectedGraphConnections.6
                @Override // com.google.common.base.Function
                public com.google.common.graph.EndpointPair<N> apply(com.google.common.graph.DirectedGraphConnections.NodeConnection<N> connection) {
                    if (connection instanceof com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ) {
                        return com.google.common.graph.EndpointPair.ordered(thisNode, connection.node);
                    }
                    return com.google.common.graph.EndpointPair.ordered(connection.node, thisNode);
                }
            });
        }
        final java.util.concurrent.atomic.AtomicBoolean alreadySeenSelfLoop = new java.util.concurrent.atomic.AtomicBoolean(false);
        return new com.google.common.collect.AbstractIterator<com.google.common.graph.EndpointPair<N>>(this) { // from class: com.google.common.graph.DirectedGraphConnections.7
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            public com.google.common.graph.EndpointPair<N> computeNext() {
                while (resultWithDoubleSelfLoop.hasNext()) {
                    com.google.common.graph.EndpointPair<N> edge = (com.google.common.graph.EndpointPair) resultWithDoubleSelfLoop.next();
                    if (edge.nodeU().equals(edge.nodeV())) {
                        if (!alreadySeenSelfLoop.getAndSet(true)) {
                            return edge;
                        }
                    } else {
                        return edge;
                    }
                }
                return endOfData();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.GraphConnections
    public V value(N n) {
        com.google.common.base.Preconditions.checkNotNull(n);
        V v = (V) this.adjacentNodeValues.get(n);
        if (v == PRED) {
            return null;
        }
        if (v instanceof com.google.common.graph.DirectedGraphConnections.PredAndSucc) {
            return (V) ((com.google.common.graph.DirectedGraphConnections.PredAndSucc) v).successorValue;
        }
        return v;
    }

    @Override // com.google.common.graph.GraphConnections
    public void removePredecessor(N node) {
        boolean removedPredecessor;
        com.google.common.base.Preconditions.checkNotNull(node);
        java.lang.Object previousValue = this.adjacentNodeValues.get(node);
        if (previousValue == PRED) {
            this.adjacentNodeValues.remove(node);
            removedPredecessor = true;
        } else {
            boolean removedPredecessor2 = previousValue instanceof com.google.common.graph.DirectedGraphConnections.PredAndSucc;
            if (removedPredecessor2) {
                this.adjacentNodeValues.put(node, ((com.google.common.graph.DirectedGraphConnections.PredAndSucc) previousValue).successorValue);
                removedPredecessor = true;
            } else {
                removedPredecessor = false;
            }
        }
        if (removedPredecessor) {
            int i = this.predecessorCount - 1;
            this.predecessorCount = i;
            com.google.common.graph.Graphs.checkNonNegative(i);
            java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> list = this.orderedNodeConnections;
            if (list != null) {
                list.remove(new com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred(node));
            }
        }
    }

    @Override // com.google.common.graph.GraphConnections
    public V removeSuccessor(java.lang.Object obj) {
        V v;
        java.lang.Object obj2;
        com.google.common.base.Preconditions.checkNotNull(obj);
        java.lang.Object obj3 = this.adjacentNodeValues.get(obj);
        if (obj3 == null || obj3 == (obj2 = PRED)) {
            v = null;
        } else if (obj3 instanceof com.google.common.graph.DirectedGraphConnections.PredAndSucc) {
            this.adjacentNodeValues.put(obj, obj2);
            v = (V) ((com.google.common.graph.DirectedGraphConnections.PredAndSucc) obj3).successorValue;
        } else {
            this.adjacentNodeValues.remove(obj);
            v = (V) obj3;
        }
        if (v != null) {
            int i = this.successorCount - 1;
            this.successorCount = i;
            com.google.common.graph.Graphs.checkNonNegative(i);
            java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> list = this.orderedNodeConnections;
            if (list != null) {
                list.remove(new com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ(obj));
            }
        }
        return v;
    }

    @Override // com.google.common.graph.GraphConnections
    public void addPredecessor(N node, V unused) {
        boolean addedPredecessor;
        java.util.Map<N, java.lang.Object> map = this.adjacentNodeValues;
        java.lang.Object obj = PRED;
        java.lang.Object previousValue = map.put(node, obj);
        if (previousValue == null) {
            addedPredecessor = true;
        } else if (previousValue instanceof com.google.common.graph.DirectedGraphConnections.PredAndSucc) {
            this.adjacentNodeValues.put(node, previousValue);
            addedPredecessor = false;
        } else if (previousValue != obj) {
            this.adjacentNodeValues.put(node, new com.google.common.graph.DirectedGraphConnections.PredAndSucc(previousValue));
            addedPredecessor = true;
        } else {
            addedPredecessor = false;
        }
        if (addedPredecessor) {
            int i = this.predecessorCount + 1;
            this.predecessorCount = i;
            com.google.common.graph.Graphs.checkPositive(i);
            java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> list = this.orderedNodeConnections;
            if (list != null) {
                list.add(new com.google.common.graph.DirectedGraphConnections.NodeConnection.Pred(node));
            }
        }
    }

    @Override // com.google.common.graph.GraphConnections
    public V addSuccessor(N n, V v) {
        V v2;
        java.lang.Object objPut = this.adjacentNodeValues.put(n, v);
        if (objPut == null) {
            v2 = null;
        } else if (objPut instanceof com.google.common.graph.DirectedGraphConnections.PredAndSucc) {
            this.adjacentNodeValues.put(n, new com.google.common.graph.DirectedGraphConnections.PredAndSucc(v));
            v2 = (V) ((com.google.common.graph.DirectedGraphConnections.PredAndSucc) objPut).successorValue;
        } else if (objPut == PRED) {
            this.adjacentNodeValues.put(n, new com.google.common.graph.DirectedGraphConnections.PredAndSucc(v));
            v2 = null;
        } else {
            v2 = (V) objPut;
        }
        if (v2 == null) {
            int i = this.successorCount + 1;
            this.successorCount = i;
            com.google.common.graph.Graphs.checkPositive(i);
            java.util.List<com.google.common.graph.DirectedGraphConnections.NodeConnection<N>> list = this.orderedNodeConnections;
            if (list != null) {
                list.add(new com.google.common.graph.DirectedGraphConnections.NodeConnection.Succ(n));
            }
        }
        return v2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPredecessor(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return value == PRED || (value instanceof com.google.common.graph.DirectedGraphConnections.PredAndSucc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSuccessor(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return (value == PRED || value == null) ? false : true;
    }
}
