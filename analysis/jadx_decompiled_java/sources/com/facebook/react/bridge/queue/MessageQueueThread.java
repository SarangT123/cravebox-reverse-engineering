package com.facebook.react.bridge.queue;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface MessageQueueThread {
    void assertIsOnThread();

    void assertIsOnThread(String str);

    <T> Future<T> callOnQueue(Callable<T> callable);

    default MessageQueueThreadPerfStats getPerfStats() {
        return null;
    }

    boolean isIdle();

    boolean isOnThread();

    void quitSynchronous();

    boolean runOnQueue(Runnable runnable);

    default void resetPerfStats() {
    }
}
