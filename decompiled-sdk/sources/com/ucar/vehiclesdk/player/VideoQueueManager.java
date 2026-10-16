package com.ucar.vehiclesdk.player;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class VideoQueueManager {
    private static final int BUFFER_COUNTER_STEP = 5;
    private static final int BUFFER_QUEUE_CAPACITY = 512;
    private static final int BUFFER_SIZE_THRESHOLD = 50;
    private static final int FRAME_COUNTER_STEP = 100;
    private static final int MAX_VIDEO_BYTE_BUFFER_POOL_SIZE = 15;
    private static final int MAX_VIDEO_BYTE_BUFFER_SIZE = 524288;
    private static final java.lang.String TAG = "VideoQueueManager";
    private java.lang.String mMimeType;
    private final java.util.concurrent.BlockingQueue<com.ucar.vehiclesdk.player.VideoBufferUnit> mBufferQueue = new java.util.concurrent.LinkedBlockingQueue(BUFFER_QUEUE_CAPACITY);
    private long mBufferCounter = 0;
    private final java.util.Deque<com.ucar.vehiclesdk.player.VideoBufferUnit> mBufferPool = new java.util.LinkedList();
    private final java.util.concurrent.atomic.AtomicBoolean mIsFirstKeyFrameQueued = new java.util.concurrent.atomic.AtomicBoolean(false);

    public void setMimeType(java.lang.String mimeType) {
        this.mMimeType = mimeType;
    }

    public synchronized void putData(java.nio.ByteBuffer data, long presentationTimeUs) {
        com.ucar.vehiclesdk.player.VideoBufferUnit buffer;
        long j = this.mBufferCounter;
        this.mBufferCounter = 1 + j;
        if (j < 0) {
            this.mBufferCounter = 0L;
        }
        try {
            if (this.mBufferCounter % 100 == 0 || (this.mBufferQueue.size() > 0 && this.mBufferQueue.size() % 5 == 0)) {
                com.easy.logger.EasyLog.v(TAG, "buffer queue size: " + this.mBufferQueue.size() + ", total: " + this.mBufferCounter);
            }
            boolean isKeyFrame = isKeyFrame(data);
            if (isKeyFrame && this.mIsFirstKeyFrameQueued.get() && this.mBufferQueue.size() >= 50) {
                com.easy.logger.EasyLog.w(TAG, "we need clear queue while first key frame was in the decode queue and the buffer queue is too large");
                this.mBufferQueue.clear();
            }
            int dataLen = data.remaining();
            if (this.mBufferPool.isEmpty()) {
                buffer = new com.ucar.vehiclesdk.player.VideoBufferUnit(java.nio.ByteBuffer.allocate(tableSizeFor(dataLen)), presentationTimeUs, isKeyFrame);
                com.easy.logger.EasyLog.d(TAG, "allocate new buffer: " + dataLen);
            } else {
                buffer = this.mBufferPool.pop();
                buffer.reuse(presentationTimeUs, isKeyFrame);
                if (buffer.data().capacity() < dataLen) {
                    int allocSize = java.lang.Math.max(java.lang.Math.min(tableSizeFor(dataLen), MAX_VIDEO_BYTE_BUFFER_SIZE), dataLen);
                    com.easy.logger.EasyLog.d(TAG, "allocate new buffer: " + buffer.data().capacity() + " < " + dataLen + ", alloc " + allocSize);
                    buffer.reuse(java.nio.ByteBuffer.allocate(allocSize), presentationTimeUs, isKeyFrame);
                }
            }
            buffer.data().clear();
            buffer.data().limit(dataLen);
            buffer.data().put(data);
            buffer.data().flip();
            this.mBufferQueue.put(buffer);
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(TAG, "Put data to buffer queue error.", e);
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

    public com.ucar.vehiclesdk.player.VideoBufferUnit getData() throws java.lang.InterruptedException {
        try {
            com.ucar.vehiclesdk.player.VideoBufferUnit unit = this.mBufferQueue.take();
            if (unit != null && unit.isKeyFrame()) {
                this.mIsFirstKeyFrameQueued.set(true);
            }
            return unit;
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(TAG, "Get data from buffer queue error.", e);
            return null;
        }
    }

    public int getDataSize() {
        return this.mBufferQueue.size();
    }

    public boolean isEmpty() {
        return this.mBufferQueue.isEmpty();
    }

    public void clearData() {
        this.mBufferQueue.clear();
        this.mIsFirstKeyFrameQueued.set(false);
        this.mBufferCounter = 0L;
    }

    public void clearDataIfNeeded() {
        if (this.mBufferQueue.size() >= 511) {
            this.mIsFirstKeyFrameQueued.set(false);
            this.mBufferQueue.clear();
        }
    }

    public synchronized void release(com.ucar.vehiclesdk.player.VideoBufferUnit data) {
        if (data.data().capacity() <= MAX_VIDEO_BYTE_BUFFER_SIZE && this.mBufferPool.size() < 15) {
            this.mBufferPool.push(data);
        }
    }

    private boolean isKeyFrame(java.nio.ByteBuffer buffer) {
        int naLuType;
        if (buffer == null || buffer.remaining() < 5) {
            return false;
        }
        if ("video/avc".equals(this.mMimeType)) {
            if (buffer.get(0) != 0 || buffer.get(1) != 0) {
                return false;
            }
            if (buffer.get(2) == 1) {
                naLuType = buffer.get(3) & 31;
            } else {
                if (buffer.get(2) != 0 || buffer.get(3) != 1) {
                    return false;
                }
                naLuType = buffer.get(4) & 31;
            }
            return naLuType == 7 || naLuType == 5;
        }
        if (!"video/hevc".equals(this.mMimeType)) {
            return true;
        }
        if (buffer.get(0) != 0 || buffer.get(1) != 0 || buffer.get(2) != 0 || buffer.get(3) != 1) {
            return false;
        }
        int naLuType2 = (buffer.get(4) & 126) >> 1;
        return naLuType2 == 32 || naLuType2 == 33 || (naLuType2 >= 15 && naLuType2 <= 21);
    }
}
