package com.facebook.react.common;

import kotlin.jvm.internal.m;
import r.d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ClearableSynchronizedPool<T> implements d {
    private final Object[] pool;
    private int size;

    public ClearableSynchronizedPool(int i6) {
        this.pool = new Object[i6];
    }

    @Override // r.d
    public synchronized T acquire() {
        int i6 = this.size;
        if (i6 == 0) {
            return null;
        }
        int i7 = i6 - 1;
        this.size = i7;
        T t6 = (T) this.pool[i7];
        m.d(t6, "null cannot be cast to non-null type T of com.facebook.react.common.ClearableSynchronizedPool");
        this.pool[i7] = null;
        return t6;
    }

    public final synchronized void clear() {
        try {
            int i6 = this.size;
            for (int i7 = 0; i7 < i6; i7++) {
                this.pool[i7] = null;
            }
            this.size = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r.d
    public synchronized boolean release(T instance) {
        m.f(instance, "instance");
        int i6 = this.size;
        Object[] objArr = this.pool;
        if (i6 == objArr.length) {
            return false;
        }
        objArr[i6] = instance;
        this.size = i6 + 1;
        return true;
    }
}
