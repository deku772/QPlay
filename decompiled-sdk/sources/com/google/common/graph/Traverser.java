package com.google.common.graph;

@com.google.errorprone.annotations.DoNotMock("Call forGraph or forTree, passing a lambda or a Graph with the desired edges (built with GraphBuilder)")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Traverser<N> {
    private final com.google.common.graph.SuccessorsFunction<N> successorFunction;

    private enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            <T> void insertInto(java.util.Deque<T> deque, T value) {
                deque.addFirst(value);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            <T> void insertInto(java.util.Deque<T> deque, T value) {
                deque.addLast(value);
            }
        };

        abstract <T> void insertInto(java.util.Deque<T> deque, T t);
    }

    abstract com.google.common.graph.Traverser.Traversal<N> newTraversal();

    private Traverser(com.google.common.graph.SuccessorsFunction<N> successorFunction) {
        this.successorFunction = (com.google.common.graph.SuccessorsFunction) com.google.common.base.Preconditions.checkNotNull(successorFunction);
    }

    public static <N> com.google.common.graph.Traverser<N> forGraph(final com.google.common.graph.SuccessorsFunction<N> graph) {
        return new com.google.common.graph.Traverser<N>(graph) { // from class: com.google.common.graph.Traverser.1
            @Override // com.google.common.graph.Traverser
            com.google.common.graph.Traverser.Traversal<N> newTraversal() {
                return com.google.common.graph.Traverser.Traversal.inGraph(graph);
            }
        };
    }

    public static <N> com.google.common.graph.Traverser<N> forTree(final com.google.common.graph.SuccessorsFunction<N> tree) {
        if (tree instanceof com.google.common.graph.BaseGraph) {
            com.google.common.base.Preconditions.checkArgument(((com.google.common.graph.BaseGraph) tree).isDirected(), "Undirected graphs can never be trees.");
        }
        if (tree instanceof com.google.common.graph.Network) {
            com.google.common.base.Preconditions.checkArgument(((com.google.common.graph.Network) tree).isDirected(), "Undirected networks can never be trees.");
        }
        return new com.google.common.graph.Traverser<N>(tree) { // from class: com.google.common.graph.Traverser.2
            @Override // com.google.common.graph.Traverser
            com.google.common.graph.Traverser.Traversal<N> newTraversal() {
                return com.google.common.graph.Traverser.Traversal.inTree(tree);
            }
        };
    }

    public final java.lang.Iterable<N> breadthFirst(N startNode) {
        return breadthFirst((java.lang.Iterable) com.google.common.collect.ImmutableSet.of(startNode));
    }

    public final java.lang.Iterable<N> breadthFirst(java.lang.Iterable<? extends N> startNodes) {
        final com.google.common.collect.ImmutableSet<N> validated = validate(startNodes);
        return new java.lang.Iterable<N>() { // from class: com.google.common.graph.Traverser.3
            @Override // java.lang.Iterable
            public java.util.Iterator<N> iterator() {
                return com.google.common.graph.Traverser.this.newTraversal().breadthFirst(validated.iterator());
            }
        };
    }

    public final java.lang.Iterable<N> depthFirstPreOrder(N startNode) {
        return depthFirstPreOrder((java.lang.Iterable) com.google.common.collect.ImmutableSet.of(startNode));
    }

    public final java.lang.Iterable<N> depthFirstPreOrder(java.lang.Iterable<? extends N> startNodes) {
        final com.google.common.collect.ImmutableSet<N> validated = validate(startNodes);
        return new java.lang.Iterable<N>() { // from class: com.google.common.graph.Traverser.4
            @Override // java.lang.Iterable
            public java.util.Iterator<N> iterator() {
                return com.google.common.graph.Traverser.this.newTraversal().preOrder(validated.iterator());
            }
        };
    }

    public final java.lang.Iterable<N> depthFirstPostOrder(N startNode) {
        return depthFirstPostOrder((java.lang.Iterable) com.google.common.collect.ImmutableSet.of(startNode));
    }

    public final java.lang.Iterable<N> depthFirstPostOrder(java.lang.Iterable<? extends N> startNodes) {
        final com.google.common.collect.ImmutableSet<N> validated = validate(startNodes);
        return new java.lang.Iterable<N>() { // from class: com.google.common.graph.Traverser.5
            @Override // java.lang.Iterable
            public java.util.Iterator<N> iterator() {
                return com.google.common.graph.Traverser.this.newTraversal().postOrder(validated.iterator());
            }
        };
    }

    private com.google.common.collect.ImmutableSet<N> validate(java.lang.Iterable<? extends N> startNodes) {
        com.google.common.collect.ImmutableSet<N> copy = com.google.common.collect.ImmutableSet.copyOf(startNodes);
        com.google.common.collect.UnmodifiableIterator<N> it = copy.iterator();
        while (it.hasNext()) {
            N node = it.next();
            this.successorFunction.successors(node);
        }
        return copy;
    }

    private static abstract class Traversal<N> {
        final com.google.common.graph.SuccessorsFunction<N> successorFunction;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        abstract N visitNext(java.util.Deque<java.util.Iterator<? extends N>> deque);

        Traversal(com.google.common.graph.SuccessorsFunction<N> successorFunction) {
            this.successorFunction = successorFunction;
        }

        static <N> com.google.common.graph.Traverser.Traversal<N> inGraph(com.google.common.graph.SuccessorsFunction<N> graph) {
            final java.util.Set<N> visited = new java.util.HashSet<>();
            return new com.google.common.graph.Traverser.Traversal<N>(graph) { // from class: com.google.common.graph.Traverser.Traversal.1
                @Override // com.google.common.graph.Traverser.Traversal
                N visitNext(java.util.Deque<java.util.Iterator<? extends N>> deque) {
                    java.util.Iterator<? extends N> first = deque.getFirst();
                    while (first.hasNext()) {
                        N n = (N) com.google.common.base.Preconditions.checkNotNull(first.next());
                        if (visited.add(n)) {
                            return n;
                        }
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        static <N> com.google.common.graph.Traverser.Traversal<N> inTree(com.google.common.graph.SuccessorsFunction<N> tree) {
            return new com.google.common.graph.Traverser.Traversal<N>(tree) { // from class: com.google.common.graph.Traverser.Traversal.2
                @Override // com.google.common.graph.Traverser.Traversal
                N visitNext(java.util.Deque<java.util.Iterator<? extends N>> deque) {
                    java.util.Iterator<? extends N> first = deque.getFirst();
                    if (first.hasNext()) {
                        return (N) com.google.common.base.Preconditions.checkNotNull(first.next());
                    }
                    deque.removeFirst();
                    return null;
                }
            };
        }

        final java.util.Iterator<N> breadthFirst(java.util.Iterator<? extends N> startNodes) {
            return topDown(startNodes, com.google.common.graph.Traverser.InsertionOrder.BACK);
        }

        final java.util.Iterator<N> preOrder(java.util.Iterator<? extends N> startNodes) {
            return topDown(startNodes, com.google.common.graph.Traverser.InsertionOrder.FRONT);
        }

        private java.util.Iterator<N> topDown(java.util.Iterator<? extends N> startNodes, final com.google.common.graph.Traverser.InsertionOrder order) {
            final java.util.Deque<java.util.Iterator<? extends N>> horizon = new java.util.ArrayDeque<>();
            horizon.add(startNodes);
            return new com.google.common.collect.AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.3
                @Override // com.google.common.collect.AbstractIterator
                protected N computeNext() {
                    do {
                        N n = (N) com.google.common.graph.Traverser.Traversal.this.visitNext(horizon);
                        if (n != null) {
                            java.util.Iterator<? extends N> it = com.google.common.graph.Traverser.Traversal.this.successorFunction.successors(n).iterator();
                            if (it.hasNext()) {
                                order.insertInto(horizon, it);
                            }
                            return n;
                        }
                    } while (!horizon.isEmpty());
                    return endOfData();
                }
            };
        }

        final java.util.Iterator<N> postOrder(java.util.Iterator<? extends N> startNodes) {
            final java.util.Deque<N> ancestorStack = new java.util.ArrayDeque<>();
            final java.util.Deque<java.util.Iterator<? extends N>> horizon = new java.util.ArrayDeque<>();
            horizon.add(startNodes);
            return new com.google.common.collect.AbstractIterator<N>() { // from class: com.google.common.graph.Traverser.Traversal.4
                @Override // com.google.common.collect.AbstractIterator
                protected N computeNext() {
                    N n = (N) com.google.common.graph.Traverser.Traversal.this.visitNext(horizon);
                    while (n != null) {
                        java.util.Iterator<? extends N> it = com.google.common.graph.Traverser.Traversal.this.successorFunction.successors(n).iterator();
                        if (!it.hasNext()) {
                            return n;
                        }
                        horizon.addFirst(it);
                        ancestorStack.push(n);
                        n = (N) com.google.common.graph.Traverser.Traversal.this.visitNext(horizon);
                    }
                    return ancestorStack.isEmpty() ? endOfData() : (N) ancestorStack.pop();
                }
            };
        }
    }
}
