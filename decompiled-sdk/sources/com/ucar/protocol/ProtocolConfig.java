package com.ucar.protocol;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.$$Lambda$ProtocolConfig$SCg2SP2alw0iOBEN912cNu5AdVc.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ProtocolConfig {
    public static final int MAX_POOLED_DATA_SIZE = 131072;
    private static final int MESSAGE_HANDLE_THREAD_CORE_SIZE = 3;
    private static final int MESSAGE_HANDLE_THREAD_KEEP_ALIVE_TIME_SECONDS = 5;
    private static final int MESSAGE_HANDLE_THREAD_MAX_SIZE = 5;
    private static final int MESSAGE_HANDLE_THREAD_QUEUE_SIZE = 100;
    private static final int REQUEST_THREAD_CORE_SIZE = 5;
    private static final int REQUEST_THREAD_KEEP_ALIVE_TIME_SECONDS = 5;
    private static final int REQUEST_THREAD_MAX_SIZE = 10;
    private static final int REQUEST_THREAD_QUEUE_SIZE = 5;
    private static final java.lang.String TAG = "ProtocolConfig";
    private static com.ucar.protocol.log.ProtocolLogger sLogger = new com.ucar.protocol.log.DefaultProtocolLogger();
    private static final java.util.concurrent.ConcurrentHashMap<com.ucar.protocol.channel.ChannelType, java.util.concurrent.ExecutorService> sAllExecutorsMap = new java.util.concurrent.ConcurrentHashMap<>();
    private static final java.util.concurrent.ExecutorService REQUEST_EXECUTOR = new java.util.concurrent.ThreadPoolExecutor(5, 10, 5, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.ArrayBlockingQueue(5), new java.util.concurrent.ThreadFactory() { // from class: com.ucar.protocol.ProtocolConfig.1
        final java.util.concurrent.atomic.AtomicInteger id = new java.util.concurrent.atomic.AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable r) {
            java.lang.Thread thread = new java.lang.Thread(r, "proto-req-" + this.id.getAndIncrement());
            thread.setDaemon(true);
            return thread;
        }
    }, new java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy());

    public static void setSourceDevice(com.ucar.protocol.SourceDevice sourceDevice) {
        com.ucar.protocol.UCarProtocol.setSourceDevice(sourceDevice);
    }

    public static com.ucar.protocol.SourceDevice getSourceDevice() {
        return com.ucar.protocol.UCarProtocol.getSourceDevice();
    }

    public static com.ucar.protocol.log.ProtocolLogger getLogger() {
        if (sLogger == null) {
            sLogger = new com.ucar.protocol.log.DefaultProtocolLogger();
        }
        return sLogger;
    }

    public static void setLogger(com.ucar.protocol.log.ProtocolLogger logger) {
        if (logger == null) {
            getLogger().e(TAG, "Set logger error, logger is null.");
        } else {
            sLogger = logger;
            getLogger().i(TAG, "Set logger to: " + logger.getClass().getCanonicalName());
        }
    }

    public static void setLoggerLevel(int level) {
        getLogger().setLevel(level);
    }

    public static void enableDebugLog(boolean debug) {
        getLogger().setDebug(debug);
    }

    public static java.util.concurrent.ExecutorService getMessageHandleExecutor(final com.ucar.protocol.channel.ChannelType channelType) {
        java.util.concurrent.ConcurrentHashMap<com.ucar.protocol.channel.ChannelType, java.util.concurrent.ExecutorService> concurrentHashMap = sAllExecutorsMap;
        if (!concurrentHashMap.containsKey(channelType)) {
            concurrentHashMap.put(channelType, java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.ucar.protocol.-$$Lambda$ProtocolConfig$SCg2SP2alw0iOBEN912cNu5AdVc
                @Override // java.util.concurrent.ThreadFactory
                public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                    return com.ucar.protocol.ProtocolConfig.lambda$getMessageHandleExecutor$0(channelType, runnable);
                }
            }));
            return concurrentHashMap.get(channelType);
        }
        return concurrentHashMap.get(channelType);
    }

    static /* synthetic */ java.lang.Thread lambda$getMessageHandleExecutor$0(com.ucar.protocol.channel.ChannelType channelType, java.lang.Runnable r) {
        java.lang.Thread thread = new java.lang.Thread(r);
        thread.setName("proto-msg-" + channelType);
        thread.setDaemon(true);
        return thread;
    }

    public static java.util.concurrent.ExecutorService getRequestExecutor() {
        return REQUEST_EXECUTOR;
    }
}
