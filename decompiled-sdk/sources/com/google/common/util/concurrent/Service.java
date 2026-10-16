package com.google.common.util.concurrent;

@com.google.errorprone.annotations.DoNotMock("Create an AbstractIdleService")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Service {

    public enum State {
        NEW { // from class: com.google.common.util.concurrent.Service.State.1
            @Override // com.google.common.util.concurrent.Service.State
            boolean isTerminal() {
                return false;
            }
        },
        STARTING { // from class: com.google.common.util.concurrent.Service.State.2
            @Override // com.google.common.util.concurrent.Service.State
            boolean isTerminal() {
                return false;
            }
        },
        RUNNING { // from class: com.google.common.util.concurrent.Service.State.3
            @Override // com.google.common.util.concurrent.Service.State
            boolean isTerminal() {
                return false;
            }
        },
        STOPPING { // from class: com.google.common.util.concurrent.Service.State.4
            @Override // com.google.common.util.concurrent.Service.State
            boolean isTerminal() {
                return false;
            }
        },
        TERMINATED { // from class: com.google.common.util.concurrent.Service.State.5
            @Override // com.google.common.util.concurrent.Service.State
            boolean isTerminal() {
                return true;
            }
        },
        FAILED { // from class: com.google.common.util.concurrent.Service.State.6
            @Override // com.google.common.util.concurrent.Service.State
            boolean isTerminal() {
                return true;
            }
        };

        abstract boolean isTerminal();
    }

    void addListener(com.google.common.util.concurrent.Service.Listener listener, java.util.concurrent.Executor executor);

    void awaitRunning();

    void awaitRunning(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.TimeoutException;

    void awaitTerminated();

    void awaitTerminated(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.TimeoutException;

    java.lang.Throwable failureCause();

    boolean isRunning();

    com.google.common.util.concurrent.Service startAsync();

    com.google.common.util.concurrent.Service.State state();

    com.google.common.util.concurrent.Service stopAsync();

    public static abstract class Listener {
        public void starting() {
        }

        public void running() {
        }

        public void stopping(com.google.common.util.concurrent.Service.State from) {
        }

        public void terminated(com.google.common.util.concurrent.Service.State from) {
        }

        public void failed(com.google.common.util.concurrent.Service.State from, java.lang.Throwable failure) {
        }
    }
}
