package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Uninterruptibles {
    public static void awaitUninterruptibly(java.util.concurrent.CountDownLatch latch) {
        boolean interrupted = false;
        while (true) {
            try {
                latch.await();
                break;
            } catch (java.lang.InterruptedException e) {
                interrupted = true;
            } catch (java.lang.Throwable th) {
                if (interrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!interrupted) {
            return;
        }
        java.lang.Thread.currentThread().interrupt();
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.CountDownLatch latch, long timeout, java.util.concurrent.TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
            return latch.await(remainingNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static boolean awaitUninterruptibly(java.util.concurrent.locks.Condition condition, long timeout, java.util.concurrent.TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
            return condition.await(remainingNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static void joinUninterruptibly(java.lang.Thread toJoin) {
        boolean interrupted = false;
        while (true) {
            try {
                toJoin.join();
                break;
            } catch (java.lang.InterruptedException e) {
                interrupted = true;
            } catch (java.lang.Throwable th) {
                if (interrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!interrupted) {
            return;
        }
        java.lang.Thread.currentThread().interrupt();
    }

    public static void joinUninterruptibly(java.lang.Thread toJoin, long timeout, java.util.concurrent.TimeUnit unit) {
        com.google.common.base.Preconditions.checkNotNull(toJoin);
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    java.util.concurrent.TimeUnit.NANOSECONDS.timedJoin(toJoin, remainingNanos);
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static <V> V getUninterruptibly(java.util.concurrent.Future<V> future) throws java.util.concurrent.ExecutionException {
        V v;
        boolean interrupted = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (java.lang.InterruptedException e) {
                interrupted = true;
            } catch (java.lang.Throwable th) {
                if (interrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (interrupted) {
            java.lang.Thread.currentThread().interrupt();
        }
        return v;
    }

    public static <V> V getUninterruptibly(java.util.concurrent.Future<V> future, long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
            return future.get(remainingNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static <E> E takeUninterruptibly(java.util.concurrent.BlockingQueue<E> queue) {
        E eTake;
        boolean interrupted = false;
        while (true) {
            try {
                eTake = queue.take();
                break;
            } catch (java.lang.InterruptedException e) {
                interrupted = true;
            } catch (java.lang.Throwable th) {
                if (interrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (interrupted) {
            java.lang.Thread.currentThread().interrupt();
        }
        return eTake;
    }

    public static <E> void putUninterruptibly(java.util.concurrent.BlockingQueue<E> queue, E element) {
        boolean interrupted = false;
        while (true) {
            try {
                queue.put(element);
                break;
            } catch (java.lang.InterruptedException e) {
                interrupted = true;
            } catch (java.lang.Throwable th) {
                if (interrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!interrupted) {
            return;
        }
        java.lang.Thread.currentThread().interrupt();
    }

    public static void sleepUninterruptibly(long sleepFor, java.util.concurrent.TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(sleepFor);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    java.util.concurrent.TimeUnit.NANOSECONDS.sleep(remainingNanos);
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static boolean tryAcquireUninterruptibly(java.util.concurrent.Semaphore semaphore, long timeout, java.util.concurrent.TimeUnit unit) {
        return tryAcquireUninterruptibly(semaphore, 1, timeout, unit);
    }

    public static boolean tryAcquireUninterruptibly(java.util.concurrent.Semaphore semaphore, int permits, long timeout, java.util.concurrent.TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
            return semaphore.tryAcquire(permits, remainingNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static boolean tryLockUninterruptibly(java.util.concurrent.locks.Lock lock, long timeout, java.util.concurrent.TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
            return lock.tryLock(remainingNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    public static void awaitTerminationUninterruptibly(java.util.concurrent.ExecutorService executor) {
        com.google.common.base.Verify.verify(awaitTerminationUninterruptibly(executor, Long.MAX_VALUE, java.util.concurrent.TimeUnit.NANOSECONDS));
    }

    public static boolean awaitTerminationUninterruptibly(java.util.concurrent.ExecutorService executor, long timeout, java.util.concurrent.TimeUnit unit) {
        boolean interrupted = false;
        try {
            long remainingNanos = unit.toNanos(timeout);
            long end = java.lang.System.nanoTime() + remainingNanos;
            while (true) {
                try {
                    break;
                } catch (java.lang.InterruptedException e) {
                    interrupted = true;
                    remainingNanos = end - java.lang.System.nanoTime();
                }
            }
            return executor.awaitTermination(remainingNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
        } finally {
            if (interrupted) {
                java.lang.Thread.currentThread().interrupt();
            }
        }
    }

    private Uninterruptibles() {
    }
}
