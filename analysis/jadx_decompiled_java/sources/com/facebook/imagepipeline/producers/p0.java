package com.facebook.imagepipeline.producers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p0 implements o0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10551a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f10552b;

    /* renamed from: c, reason: collision with root package name */
    private final Deque f10553c;

    public p0(Executor executor) {
        kotlin.jvm.internal.m.f(executor, "executor");
        this.f10551a = executor;
        this.f10553c = new ArrayDeque();
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public synchronized void a(Runnable runnable) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
        this.f10553c.remove(runnable);
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public synchronized void b(Runnable runnable) {
        try {
            kotlin.jvm.internal.m.f(runnable, "runnable");
            if (this.f10552b) {
                this.f10553c.add(runnable);
            } else {
                this.f10551a.execute(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
