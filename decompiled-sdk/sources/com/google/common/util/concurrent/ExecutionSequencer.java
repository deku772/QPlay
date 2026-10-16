package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ExecutionSequencer {
    private final java.util.concurrent.atomic.AtomicReference<com.google.common.util.concurrent.ListenableFuture<java.lang.Void>> ref = new java.util.concurrent.atomic.AtomicReference<>(com.google.common.util.concurrent.Futures.immediateVoidFuture());
    private com.google.common.util.concurrent.ExecutionSequencer.ThreadConfinedTaskQueue latestTaskQueue = new com.google.common.util.concurrent.ExecutionSequencer.ThreadConfinedTaskQueue();

    enum RunningState {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    private ExecutionSequencer() {
    }

    public static com.google.common.util.concurrent.ExecutionSequencer create() {
        return new com.google.common.util.concurrent.ExecutionSequencer();
    }

    private static final class ThreadConfinedTaskQueue {
        java.util.concurrent.Executor nextExecutor;
        java.lang.Runnable nextTask;
        java.lang.Thread thread;

        private ThreadConfinedTaskQueue() {
        }
    }

    public <T> com.google.common.util.concurrent.ListenableFuture<T> submit(final java.util.concurrent.Callable<T> callable, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(callable);
        com.google.common.base.Preconditions.checkNotNull(executor);
        return submitAsync(new com.google.common.util.concurrent.AsyncCallable<T>(this) { // from class: com.google.common.util.concurrent.ExecutionSequencer.1
            @Override // com.google.common.util.concurrent.AsyncCallable
            public com.google.common.util.concurrent.ListenableFuture<T> call() throws java.lang.Exception {
                return com.google.common.util.concurrent.Futures.immediateFuture(callable.call());
            }

            public java.lang.String toString() {
                return callable.toString();
            }
        }, executor);
    }

    public <T> com.google.common.util.concurrent.ListenableFuture<T> submitAsync(final com.google.common.util.concurrent.AsyncCallable<T> callable, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(callable);
        com.google.common.base.Preconditions.checkNotNull(executor);
        final com.google.common.util.concurrent.ExecutionSequencer.TaskNonReentrantExecutor taskExecutor = new com.google.common.util.concurrent.ExecutionSequencer.TaskNonReentrantExecutor(executor, this);
        com.google.common.util.concurrent.AsyncCallable<T> task = new com.google.common.util.concurrent.AsyncCallable<T>(this) { // from class: com.google.common.util.concurrent.ExecutionSequencer.2
            @Override // com.google.common.util.concurrent.AsyncCallable
            public com.google.common.util.concurrent.ListenableFuture<T> call() throws java.lang.Exception {
                if (!taskExecutor.trySetStarted()) {
                    return com.google.common.util.concurrent.Futures.immediateCancelledFuture();
                }
                return callable.call();
            }

            public java.lang.String toString() {
                return callable.toString();
            }
        };
        final com.google.common.util.concurrent.SettableFuture<java.lang.Void> newFuture = com.google.common.util.concurrent.SettableFuture.create();
        final com.google.common.util.concurrent.ListenableFuture<java.lang.Void> oldFuture = this.ref.getAndSet(newFuture);
        final com.google.common.util.concurrent.TrustedListenableFutureTask<T> taskFuture = com.google.common.util.concurrent.TrustedListenableFutureTask.create(task);
        oldFuture.addListener(taskFuture, taskExecutor);
        final com.google.common.util.concurrent.ListenableFuture<T> outputFuture = com.google.common.util.concurrent.Futures.nonCancellationPropagating(taskFuture);
        java.lang.Runnable listener = new java.lang.Runnable(this) { // from class: com.google.common.util.concurrent.ExecutionSequencer.3
            @Override // java.lang.Runnable
            public void run() {
                if (taskFuture.isDone()) {
                    newFuture.setFuture(oldFuture);
                } else if (outputFuture.isCancelled() && taskExecutor.trySetCancelled()) {
                    taskFuture.cancel(false);
                }
            }
        };
        outputFuture.addListener(listener, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        taskFuture.addListener(listener, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return outputFuture;
    }

    private static final class TaskNonReentrantExecutor extends java.util.concurrent.atomic.AtomicReference<com.google.common.util.concurrent.ExecutionSequencer.RunningState> implements java.util.concurrent.Executor, java.lang.Runnable {
        java.util.concurrent.Executor delegate;
        com.google.common.util.concurrent.ExecutionSequencer sequencer;
        java.lang.Thread submitting;
        java.lang.Runnable task;

        private TaskNonReentrantExecutor(java.util.concurrent.Executor delegate, com.google.common.util.concurrent.ExecutionSequencer sequencer) {
            super(com.google.common.util.concurrent.ExecutionSequencer.RunningState.NOT_RUN);
            this.delegate = delegate;
            this.sequencer = sequencer;
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable task) {
            if (get() == com.google.common.util.concurrent.ExecutionSequencer.RunningState.CANCELLED) {
                this.delegate = null;
                this.sequencer = null;
                return;
            }
            this.submitting = java.lang.Thread.currentThread();
            try {
                com.google.common.util.concurrent.ExecutionSequencer.ThreadConfinedTaskQueue submittingTaskQueue = this.sequencer.latestTaskQueue;
                if (submittingTaskQueue.thread == this.submitting) {
                    this.sequencer = null;
                    com.google.common.base.Preconditions.checkState(submittingTaskQueue.nextTask == null);
                    submittingTaskQueue.nextTask = task;
                    submittingTaskQueue.nextExecutor = this.delegate;
                    this.delegate = null;
                } else {
                    java.util.concurrent.Executor localDelegate = this.delegate;
                    this.delegate = null;
                    this.task = task;
                    localDelegate.execute(this);
                }
            } finally {
                this.submitting = null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            java.lang.Thread threadCurrentThread = java.lang.Thread.currentThread();
            java.lang.Thread thread = null;
            java.lang.Object[] objArr = 0;
            if (threadCurrentThread != this.submitting) {
                java.lang.Runnable runnable = this.task;
                this.task = null;
                runnable.run();
                return;
            }
            com.google.common.util.concurrent.ExecutionSequencer.ThreadConfinedTaskQueue threadConfinedTaskQueue = new com.google.common.util.concurrent.ExecutionSequencer.ThreadConfinedTaskQueue();
            threadConfinedTaskQueue.thread = threadCurrentThread;
            this.sequencer.latestTaskQueue = threadConfinedTaskQueue;
            this.sequencer = null;
            try {
                java.lang.Runnable runnable2 = this.task;
                this.task = null;
                runnable2.run();
                while (true) {
                    java.lang.Runnable runnable3 = threadConfinedTaskQueue.nextTask;
                    boolean z = true;
                    boolean z2 = runnable3 != null;
                    java.util.concurrent.Executor executor = threadConfinedTaskQueue.nextExecutor;
                    if (executor == null) {
                        z = false;
                    }
                    if (z2 & z) {
                        threadConfinedTaskQueue.nextTask = null;
                        threadConfinedTaskQueue.nextExecutor = null;
                        executor.execute(runnable3);
                    } else {
                        return;
                    }
                }
            } finally {
                threadConfinedTaskQueue.thread = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean trySetStarted() {
            return compareAndSet(com.google.common.util.concurrent.ExecutionSequencer.RunningState.NOT_RUN, com.google.common.util.concurrent.ExecutionSequencer.RunningState.STARTED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean trySetCancelled() {
            return compareAndSet(com.google.common.util.concurrent.ExecutionSequencer.RunningState.NOT_RUN, com.google.common.util.concurrent.ExecutionSequencer.RunningState.CANCELLED);
        }
    }
}
