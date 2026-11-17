package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A implements o0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10289a;

    public A(Executor executor) {
        if (executor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f10289a = executor;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void a(Runnable runnable) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void b(Runnable runnable) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
        this.f10289a.execute(runnable);
    }
}
