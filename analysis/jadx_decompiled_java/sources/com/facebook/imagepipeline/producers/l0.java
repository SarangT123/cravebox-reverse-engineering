package com.facebook.imagepipeline.producers;

import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l0 extends o0.f {

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC0791n f10509n;

    /* renamed from: o, reason: collision with root package name */
    private final f0 f10510o;

    /* renamed from: p, reason: collision with root package name */
    private final d0 f10511p;

    /* renamed from: q, reason: collision with root package name */
    private final String f10512q;

    public l0(InterfaceC0791n consumer, f0 producerListener, d0 producerContext, String producerName) {
        kotlin.jvm.internal.m.f(consumer, "consumer");
        kotlin.jvm.internal.m.f(producerListener, "producerListener");
        kotlin.jvm.internal.m.f(producerContext, "producerContext");
        kotlin.jvm.internal.m.f(producerName, "producerName");
        this.f10509n = consumer;
        this.f10510o = producerListener;
        this.f10511p = producerContext;
        this.f10512q = producerName;
        producerListener.e(producerContext, producerName);
    }

    @Override // o0.f
    protected void d() {
        f0 f0Var = this.f10510o;
        d0 d0Var = this.f10511p;
        String str = this.f10512q;
        f0Var.d(d0Var, str, f0Var.g(d0Var, str) ? g() : null);
        this.f10509n.c();
    }

    @Override // o0.f
    protected void e(Exception e6) {
        kotlin.jvm.internal.m.f(e6, "e");
        f0 f0Var = this.f10510o;
        d0 d0Var = this.f10511p;
        String str = this.f10512q;
        f0Var.k(d0Var, str, e6, f0Var.g(d0Var, str) ? h(e6) : null);
        this.f10509n.b(e6);
    }

    @Override // o0.f
    protected void f(Object obj) {
        f0 f0Var = this.f10510o;
        d0 d0Var = this.f10511p;
        String str = this.f10512q;
        f0Var.j(d0Var, str, f0Var.g(d0Var, str) ? i(obj) : null);
        this.f10509n.e(obj, 1);
    }

    protected Map g() {
        return null;
    }

    protected Map h(Exception exc) {
        return null;
    }

    protected Map i(Object obj) {
        return null;
    }
}
