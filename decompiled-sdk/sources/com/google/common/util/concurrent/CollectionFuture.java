package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class CollectionFuture<V, C> extends com.google.common.util.concurrent.AggregateFuture<V, C> {
    private java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> values;

    abstract C combine(java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> list);

    CollectionFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> futures, boolean allMustSucceed) {
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> listNewArrayListWithCapacity;
        super(futures, allMustSucceed, true);
        if (futures.isEmpty()) {
            listNewArrayListWithCapacity = com.google.common.collect.ImmutableList.of();
        } else {
            listNewArrayListWithCapacity = com.google.common.collect.Lists.newArrayListWithCapacity(futures.size());
        }
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> values = listNewArrayListWithCapacity;
        for (int i = 0; i < futures.size(); i++) {
            values.add(null);
        }
        this.values = values;
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void collectOneValue(int index, @org.checkerframework.checker.nullness.compatqual.NullableDecl V returnValue) {
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> localValues = this.values;
        if (localValues != null) {
            localValues.set(index, new com.google.common.util.concurrent.CollectionFuture.Present<>(returnValue));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void handleAllCompleted() {
        java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> localValues = this.values;
        if (localValues != null) {
            set(combine(localValues));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void releaseResources(com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason reason) {
        super.releaseResources(reason);
        this.values = null;
    }

    static final class ListFuture<V> extends com.google.common.util.concurrent.CollectionFuture<V, java.util.List<V>> {
        ListFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> futures, boolean allMustSucceed) {
            super(futures, allMustSucceed);
            init();
        }

        @Override // com.google.common.util.concurrent.CollectionFuture
        public java.util.List<V> combine(java.util.List<com.google.common.util.concurrent.CollectionFuture.Present<V>> values) {
            java.util.List<V> result = com.google.common.collect.Lists.newArrayListWithCapacity(values.size());
            java.util.Iterator<com.google.common.util.concurrent.CollectionFuture.Present<V>> it = values.iterator();
            while (it.hasNext()) {
                com.google.common.util.concurrent.CollectionFuture.Present<V> element = it.next();
                result.add(element != null ? element.value : null);
            }
            return java.util.Collections.unmodifiableList(result);
        }
    }

    private static final class Present<V> {
        V value;

        Present(V value) {
            this.value = value;
        }
    }
}
