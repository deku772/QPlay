package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class ConsumingQueueIterator<T> extends com.google.common.collect.AbstractIterator<T> {
    private final java.util.Queue<T> queue;

    ConsumingQueueIterator(T... elements) {
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque(elements.length);
        this.queue = arrayDeque;
        java.util.Collections.addAll(arrayDeque, elements);
    }

    ConsumingQueueIterator(java.util.Queue<T> queue) {
        this.queue = (java.util.Queue) com.google.common.base.Preconditions.checkNotNull(queue);
    }

    @Override // com.google.common.collect.AbstractIterator
    public T computeNext() {
        return this.queue.isEmpty() ? endOfData() : this.queue.remove();
    }
}
