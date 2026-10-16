package com.ucar.vehiclesdk.player;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AudioQueueManager {
    private static final int BUFFER_COUNTER_STEP = 5;
    private static final int BUFFER_QUEUE_CAPACITY = 512;
    private static final int FRAME_COUNTER_STEP = 100;
    private static final int MAX_AUDIO_BYTE_BUFFER_POOL_SIZE = 30;
    private static final int MAX_AUDIO_BYTE_BUFFER_SIZE = 8192;
    private final java.lang.String mTag;
    private final java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> mBufferQueue = new java.util.concurrent.LinkedBlockingQueue(BUFFER_QUEUE_CAPACITY);
    private long mBufferCounter = 0;
    private final java.util.Deque<java.nio.ByteBuffer> mBufferPool = new java.util.LinkedList();
    private final java.util.concurrent.atomic.AtomicInteger mTotalRemaining = new java.util.concurrent.atomic.AtomicInteger(0);
    private final java.lang.Object mDataWaiter = new java.lang.Object();

    public AudioQueueManager(java.lang.String tag) {
        this.mTag = "AudioQueueManager-" + tag;
    }

    public synchronized void putData(java.nio.ByteBuffer data) {
        java.nio.ByteBuffer buffer;
        long j = this.mBufferCounter;
        this.mBufferCounter = 1 + j;
        if (j < 0) {
            this.mBufferCounter = 0L;
        }
        try {
            if (this.mBufferCounter % 100 == 0 || (this.mBufferQueue.size() > 0 && this.mBufferQueue.size() % 5 == 0)) {
                com.easy.logger.EasyLog.v(this.mTag, "buffer queue size: " + this.mBufferQueue.size() + ", total: " + this.mBufferCounter);
            }
            int dataLen = data.remaining();
            if (this.mBufferPool.isEmpty()) {
                buffer = java.nio.ByteBuffer.allocate(tableSizeFor(dataLen));
                com.easy.logger.EasyLog.d(this.mTag, "allocate new buffer: " + dataLen);
            } else {
                buffer = this.mBufferPool.pop();
                if (buffer.capacity() < dataLen) {
                    int allocSize = java.lang.Math.max(java.lang.Math.min(tableSizeFor(dataLen), MAX_AUDIO_BYTE_BUFFER_SIZE), dataLen);
                    com.easy.logger.EasyLog.d(this.mTag, "allocate new buffer: " + buffer.capacity() + " < " + dataLen + ", alloc " + allocSize);
                    buffer = java.nio.ByteBuffer.allocate(allocSize);
                }
            }
            buffer.clear();
            buffer.limit(dataLen);
            buffer.put(data);
            buffer.flip();
            this.mBufferQueue.put(buffer);
            if (this.mBufferQueue.size() > 511) {
                java.nio.ByteBuffer first = this.mBufferQueue.poll();
                if (first != null) {
                    this.mTotalRemaining.addAndGet(-first.remaining());
                }
                com.easy.logger.EasyLog.e(this.mTag, "something wrong, the queue have too many buffer");
            }
            this.mTotalRemaining.addAndGet(dataLen);
            synchronized (this.mDataWaiter) {
                this.mDataWaiter.notifyAll();
            }
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(this.mTag, "Put data to buffer queue error.", e);
        }
    }

    private int tableSizeFor(int cap) {
        int n = cap - 1;
        int n2 = n | (n >>> 1);
        int n3 = n2 | (n2 >>> 2);
        int n4 = n3 | (n3 >>> 4);
        int n5 = n4 | (n4 >>> 8);
        int n6 = n5 | (n5 >>> 16);
        if (n6 < 0) {
            return 1;
        }
        return n6 + 1;
    }

    public java.nio.ByteBuffer getData() throws java.lang.InterruptedException {
        try {
            java.nio.ByteBuffer buffer = this.mBufferQueue.take();
            this.mTotalRemaining.getAndAdd(-buffer.remaining());
            return buffer;
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(this.mTag, "Get data from buffer queue error.", e);
            return null;
        }
    }

    public int getDataSize() {
        return this.mBufferQueue.size();
    }

    public void waitDataComing() {
        synchronized (this.mDataWaiter) {
            try {
                this.mDataWaiter.wait(100L);
            } catch (java.lang.InterruptedException e) {
            }
        }
    }

    public int getDataRemaining() {
        return this.mTotalRemaining.get();
    }

    public boolean isEmpty() {
        return this.mBufferQueue.isEmpty();
    }

    public void clearData() {
        this.mBufferQueue.clear();
        this.mBufferCounter = 0L;
        this.mTotalRemaining.set(0);
    }

    public synchronized void release(java.nio.ByteBuffer data) {
        if (data.capacity() <= MAX_AUDIO_BYTE_BUFFER_SIZE && this.mBufferPool.size() < 30) {
            this.mBufferPool.push(data);
        }
    }
}
