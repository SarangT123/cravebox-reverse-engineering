package com.facebook.imagepipeline.producers;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0796t extends AbstractC0780c {

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0791n f10575b;

    public AbstractC0796t(InterfaceC0791n consumer) {
        kotlin.jvm.internal.m.f(consumer, "consumer");
        this.f10575b = consumer;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC0780c
    protected void g() {
        this.f10575b.c();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC0780c
    protected void h(Throwable t6) {
        kotlin.jvm.internal.m.f(t6, "t");
        this.f10575b.b(t6);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC0780c
    protected void j(float f6) {
        this.f10575b.d(f6);
    }

    public final InterfaceC0791n p() {
        return this.f10575b;
    }
}
