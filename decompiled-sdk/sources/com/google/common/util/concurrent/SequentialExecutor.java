package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class SequentialExecutor implements java.util.concurrent.Executor {
    private static final java.util.logging.Logger log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.SequentialExecutor.class.getName());
    private final java.util.concurrent.Executor executor;
    private final java.util.Deque<java.lang.Runnable> queue = new java.util.ArrayDeque();
    private com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE;
    private long workerRunCount = 0;
    private final com.google.common.util.concurrent.SequentialExecutor.QueueWorker worker = new com.google.common.util.concurrent.SequentialExecutor.QueueWorker();

    enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    static /* synthetic */ long access$308(com.google.common.util.concurrent.SequentialExecutor x0) {
        long j = x0.workerRunCount;
        x0.workerRunCount = 1 + j;
        return j;
    }

    SequentialExecutor(java.util.concurrent.Executor executor) {
        this.executor = (java.util.concurrent.Executor) com.google.common.base.Preconditions.checkNotNull(executor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(final java.lang.Runnable task) {
        com.google.common.base.Preconditions.checkNotNull(task);
        synchronized (this.queue) {
            if (this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING && this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUED) {
                long oldRunCount = this.workerRunCount;
                java.lang.Runnable submittedTask = new java.lang.Runnable(this) { // from class: com.google.common.util.concurrent.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        task.run();
                    }

                    public java.lang.String toString() {
                        return task.toString();
                    }
                };
                this.queue.add(submittedTask);
                this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING;
                try {
                    this.executor.execute(this.worker);
                    removed = this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING;
                    boolean alreadyMarkedQueued = removed;
                    if (alreadyMarkedQueued) {
                        return;
                    }
                    synchronized (this.queue) {
                        if (this.workerRunCount == oldRunCount && this.workerRunningState == com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING) {
                            this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUED;
                        }
                    }
                    return;
                } catch (java.lang.Error | java.lang.RuntimeException t) {
                    synchronized (this.queue) {
                        if ((this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE && this.workerRunningState != com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.QUEUING) || !this.queue.removeLastOccurrence(submittedTask)) {
                            removed = false;
                        }
                        if (!(t instanceof java.util.concurrent.RejectedExecutionException) || removed) {
                            throw t;
                        }
                        return;
                    }
                }
            }
            this.queue.add(task);
        }
    }

    private final class QueueWorker implements java.lang.Runnable {
        java.lang.Runnable task;

        private QueueWorker() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                workOnQueue();
            } catch (java.lang.Error e) {
                synchronized (com.google.common.util.concurrent.SequentialExecutor.this.queue) {
                    com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
        
            r0 = r0 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
        
            r9.task.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0060, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
        
            r4 = com.google.common.util.concurrent.SequentialExecutor.log;
            r5 = java.util.logging.Level.SEVERE;
            r6 = java.lang.String.valueOf(r9.task);
            r4.log(r5, new java.lang.StringBuilder(java.lang.String.valueOf(r6).length() + 35).append("Exception while executing runnable ").append(r6).toString(), (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
        
            r9.task = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
        
            r9.task = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
        
            throw r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void workOnQueue() {
            /*
                r9 = this;
                r0 = 0
                r1 = 0
            L2:
                com.google.common.util.concurrent.SequentialExecutor r2 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: java.lang.Throwable -> L97
                java.util.Deque r2 = com.google.common.util.concurrent.SequentialExecutor.access$100(r2)     // Catch: java.lang.Throwable -> L97
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L97
                if (r1 != 0) goto L2d
                com.google.common.util.concurrent.SequentialExecutor r3 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r3 = com.google.common.util.concurrent.SequentialExecutor.access$200(r3)     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r4 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L94
                if (r3 != r4) goto L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L94
                if (r0 == 0) goto L1f
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                r2.interrupt()
            L1f:
                return
            L20:
                com.google.common.util.concurrent.SequentialExecutor r3 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor.access$308(r3)     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor r3 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r4 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor.access$202(r3, r4)     // Catch: java.lang.Throwable -> L94
                r1 = 1
            L2d:
                com.google.common.util.concurrent.SequentialExecutor r3 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: java.lang.Throwable -> L94
                java.util.Deque r3 = com.google.common.util.concurrent.SequentialExecutor.access$100(r3)     // Catch: java.lang.Throwable -> L94
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L94
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L94
                r9.task = r3     // Catch: java.lang.Throwable -> L94
                if (r3 != 0) goto L4f
                com.google.common.util.concurrent.SequentialExecutor r3 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r4 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE     // Catch: java.lang.Throwable -> L94
                com.google.common.util.concurrent.SequentialExecutor.access$202(r3, r4)     // Catch: java.lang.Throwable -> L94
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L94
                if (r0 == 0) goto L4e
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                r2.interrupt()
            L4e:
                return
            L4f:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L94
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L97
                r0 = r0 | r2
                r2 = 0
                java.lang.Runnable r3 = r9.task     // Catch: java.lang.Throwable -> L5e java.lang.RuntimeException -> L60
                r3.run()     // Catch: java.lang.Throwable -> L5e java.lang.RuntimeException -> L60
                r9.task = r2     // Catch: java.lang.Throwable -> L97
            L5d:
                goto L2
            L5e:
                r3 = move-exception
                goto L90
            L60:
                r3 = move-exception
                java.util.logging.Logger r4 = com.google.common.util.concurrent.SequentialExecutor.access$400()     // Catch: java.lang.Throwable -> L5e
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5e
                java.lang.Runnable r6 = r9.task     // Catch: java.lang.Throwable -> L5e
                java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L5e
                java.lang.String r7 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L5e
                int r7 = r7.length()     // Catch: java.lang.Throwable -> L5e
                int r7 = r7 + 35
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5e
                r8.<init>(r7)     // Catch: java.lang.Throwable -> L5e
                java.lang.String r7 = "Exception while executing runnable "
                java.lang.StringBuilder r7 = r8.append(r7)     // Catch: java.lang.Throwable -> L5e
                java.lang.StringBuilder r6 = r7.append(r6)     // Catch: java.lang.Throwable -> L5e
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5e
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5e
                r9.task = r2     // Catch: java.lang.Throwable -> L97
                goto L5d
            L90:
                r9.task = r2     // Catch: java.lang.Throwable -> L97
                throw r3     // Catch: java.lang.Throwable -> L97
            L94:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L94
                throw r3     // Catch: java.lang.Throwable -> L97
            L97:
                r2 = move-exception
                if (r0 == 0) goto La1
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                r3.interrupt()
            La1:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.SequentialExecutor.QueueWorker.workOnQueue():void");
        }

        public java.lang.String toString() {
            java.lang.Runnable currentlyRunning = this.task;
            if (currentlyRunning == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.util.concurrent.SequentialExecutor.this.workerRunningState);
                return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("SequentialExecutorWorker{state=").append(strValueOf).append("}").toString();
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(currentlyRunning);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 34).append("SequentialExecutorWorker{running=").append(strValueOf2).append("}").toString();
        }
    }

    public java.lang.String toString() {
        int iIdentityHashCode = java.lang.System.identityHashCode(this);
        java.lang.String strValueOf = java.lang.String.valueOf(this.executor);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("SequentialExecutor@").append(iIdentityHashCode).append("{").append(strValueOf).append("}").toString();
    }
}
