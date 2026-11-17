package com.facebook.react.common.futures;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SimpleSettableFuture<T> implements Future<T> {
    private Exception exception;
    private final CountDownLatch readyLatch = new CountDownLatch(1);
    private T result;

    private final void checkNotSet() {
        if (this.readyLatch.getCount() == 0) {
            throw new RuntimeException("Result has already been set!");
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        this.readyLatch.await();
        if (this.exception == null) {
            return this.result;
        }
        throw new ExecutionException(this.exception);
    }

    public final T getOrThrow() {
        try {
            return get();
        } catch (InterruptedException e6) {
            throw new RuntimeException(e6);
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.readyLatch.getCount() == 0;
    }

    public final void set(T t6) {
        checkNotSet();
        this.result = t6;
        this.readyLatch.countDown();
    }

    public final void setException(Exception exception) {
        m.f(exception, "exception");
        checkNotSet();
        this.exception = exception;
        this.readyLatch.countDown();
    }

    public final T getOrThrow(long j6, TimeUnit unit) {
        m.f(unit, "unit");
        try {
            return get(j6, unit);
        } catch (InterruptedException e6) {
            throw new RuntimeException(e6);
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        } catch (TimeoutException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // java.util.concurrent.Future
    public T get(long j6, TimeUnit unit) throws ExecutionException, TimeoutException {
        m.f(unit, "unit");
        if (this.readyLatch.await(j6, unit)) {
            if (this.exception == null) {
                return this.result;
            }
            throw new ExecutionException(this.exception);
        }
        throw new TimeoutException("Timed out waiting for result");
    }
}
