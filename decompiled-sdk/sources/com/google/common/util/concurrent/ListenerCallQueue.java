package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ListenerCallQueue<L> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ListenerCallQueue.class.getName());
    private final java.util.List<com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue<L>> listeners = java.util.Collections.synchronizedList(new java.util.ArrayList());

    interface Event<L> {
        void call(L l);
    }

    ListenerCallQueue() {
    }

    public void addListener(L listener, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(listener, "listener");
        com.google.common.base.Preconditions.checkNotNull(executor, "executor");
        this.listeners.add(new com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue<>(listener, executor));
    }

    public void enqueue(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event) {
        enqueueHelper(event, event);
    }

    public void enqueue(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event, java.lang.String label) {
        enqueueHelper(event, label);
    }

    private void enqueueHelper(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event, java.lang.Object label) {
        com.google.common.base.Preconditions.checkNotNull(event, "event");
        com.google.common.base.Preconditions.checkNotNull(label, "label");
        synchronized (this.listeners) {
            for (com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue<L> queue : this.listeners) {
                queue.add(event, label);
            }
        }
    }

    public void dispatch() {
        for (int i = 0; i < this.listeners.size(); i++) {
            this.listeners.get(i).dispatch();
        }
    }

    private static final class PerListenerQueue<L> implements java.lang.Runnable {
        final java.util.concurrent.Executor executor;
        boolean isThreadScheduled;
        final L listener;
        final java.util.Queue<com.google.common.util.concurrent.ListenerCallQueue.Event<L>> waitQueue = com.google.common.collect.Queues.newArrayDeque();
        final java.util.Queue<java.lang.Object> labelQueue = com.google.common.collect.Queues.newArrayDeque();

        PerListenerQueue(L l, java.util.concurrent.Executor executor) {
            this.listener = (L) com.google.common.base.Preconditions.checkNotNull(l);
            this.executor = (java.util.concurrent.Executor) com.google.common.base.Preconditions.checkNotNull(executor);
        }

        synchronized void add(com.google.common.util.concurrent.ListenerCallQueue.Event<L> event, java.lang.Object label) {
            this.waitQueue.add(event);
            this.labelQueue.add(label);
        }

        void dispatch() {
            boolean scheduleEventRunner = false;
            synchronized (this) {
                if (!this.isThreadScheduled) {
                    this.isThreadScheduled = true;
                    scheduleEventRunner = true;
                }
            }
            if (scheduleEventRunner) {
                try {
                    this.executor.execute(this);
                } catch (java.lang.RuntimeException e) {
                    synchronized (this) {
                        this.isThreadScheduled = false;
                        java.util.logging.Logger logger = com.google.common.util.concurrent.ListenerCallQueue.logger;
                        java.util.logging.Level level = java.util.logging.Level.SEVERE;
                        java.lang.String strValueOf = java.lang.String.valueOf(this.listener);
                        java.lang.String strValueOf2 = java.lang.String.valueOf(this.executor);
                        logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 42 + java.lang.String.valueOf(strValueOf2).length()).append("Exception while running callbacks for ").append(strValueOf).append(" on ").append(strValueOf2).toString(), (java.lang.Throwable) e);
                        throw e;
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0028, code lost:
        
            r2.call(r11.listener);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x002e, code lost:
        
            r4 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x002f, code lost:
        
            r5 = com.google.common.util.concurrent.ListenerCallQueue.logger;
            r6 = java.util.logging.Level.SEVERE;
            r7 = java.lang.String.valueOf(r11.listener);
            r8 = java.lang.String.valueOf(r3);
            r5.log(r6, new java.lang.StringBuilder((java.lang.String.valueOf(r7).length() + 37) + java.lang.String.valueOf(r8).length()).append("Exception while executing callback: ").append(r7).append(" ").append(r8).toString(), (java.lang.Throwable) r4);
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[ORIG_RETURN, RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r11 = this;
                r0 = 1
            L1:
                r1 = 0
                monitor-enter(r11)     // Catch: java.lang.Throwable -> L76
                boolean r2 = r11.isThreadScheduled     // Catch: java.lang.Throwable -> L73
                com.google.common.base.Preconditions.checkState(r2)     // Catch: java.lang.Throwable -> L73
                java.util.Queue<com.google.common.util.concurrent.ListenerCallQueue$Event<L>> r2 = r11.waitQueue     // Catch: java.lang.Throwable -> L73
                java.lang.Object r2 = r2.poll()     // Catch: java.lang.Throwable -> L73
                com.google.common.util.concurrent.ListenerCallQueue$Event r2 = (com.google.common.util.concurrent.ListenerCallQueue.Event) r2     // Catch: java.lang.Throwable -> L73
                java.util.Queue<java.lang.Object> r3 = r11.labelQueue     // Catch: java.lang.Throwable -> L73
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L73
                if (r2 != 0) goto L27
                r11.isThreadScheduled = r1     // Catch: java.lang.Throwable -> L73
                r0 = 0
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L73
                if (r0 == 0) goto L26
                monitor-enter(r11)
                r11.isThreadScheduled = r1     // Catch: java.lang.Throwable -> L23
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L23
                goto L26
            L23:
                r1 = move-exception
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L23
                throw r1
            L26:
                return
            L27:
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L73
                L r4 = r11.listener     // Catch: java.lang.RuntimeException -> L2e java.lang.Throwable -> L76
                r2.call(r4)     // Catch: java.lang.RuntimeException -> L2e java.lang.Throwable -> L76
                goto L72
            L2e:
                r4 = move-exception
                java.util.logging.Logger r5 = com.google.common.util.concurrent.ListenerCallQueue.access$000()     // Catch: java.lang.Throwable -> L76
                java.util.logging.Level r6 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L76
                L r7 = r11.listener     // Catch: java.lang.Throwable -> L76
                java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L76
                java.lang.String r8 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L76
                java.lang.String r9 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L76
                int r9 = r9.length()     // Catch: java.lang.Throwable -> L76
                int r9 = r9 + 37
                java.lang.String r10 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L76
                int r10 = r10.length()     // Catch: java.lang.Throwable -> L76
                int r9 = r9 + r10
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
                r10.<init>(r9)     // Catch: java.lang.Throwable -> L76
                java.lang.String r9 = "Exception while executing callback: "
                java.lang.StringBuilder r9 = r10.append(r9)     // Catch: java.lang.Throwable -> L76
                java.lang.StringBuilder r7 = r9.append(r7)     // Catch: java.lang.Throwable -> L76
                java.lang.String r9 = " "
                java.lang.StringBuilder r7 = r7.append(r9)     // Catch: java.lang.Throwable -> L76
                java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> L76
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L76
                r5.log(r6, r7, r4)     // Catch: java.lang.Throwable -> L76
            L72:
                goto L1
            L73:
                r2 = move-exception
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L73
                throw r2     // Catch: java.lang.Throwable -> L76
            L76:
                r2 = move-exception
                if (r0 == 0) goto L81
                monitor-enter(r11)
                r11.isThreadScheduled = r1     // Catch: java.lang.Throwable -> L7e
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L7e
                goto L81
            L7e:
                r1 = move-exception
                monitor-exit(r11)     // Catch: java.lang.Throwable -> L7e
                throw r1
            L81:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.ListenerCallQueue.PerListenerQueue.run():void");
        }
    }
}
