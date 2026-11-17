package com.facebook.imagepipeline.producers;

import g1.InterfaceC1479d;
import g1.InterfaceC1480e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E extends D implements InterfaceC1479d {

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1480e f10312c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1479d f10313d;

    public E(InterfaceC1480e interfaceC1480e, InterfaceC1479d interfaceC1479d) {
        super(interfaceC1480e, interfaceC1479d);
        this.f10312c = interfaceC1480e;
        this.f10313d = interfaceC1479d;
    }

    @Override // g1.InterfaceC1479d
    public void b(d0 producerContext) {
        kotlin.jvm.internal.m.f(producerContext, "producerContext");
        InterfaceC1480e interfaceC1480e = this.f10312c;
        if (interfaceC1480e != null) {
            interfaceC1480e.onRequestStart(producerContext.i(), producerContext.f(), producerContext.getId(), producerContext.D());
        }
        InterfaceC1479d interfaceC1479d = this.f10313d;
        if (interfaceC1479d != null) {
            interfaceC1479d.b(producerContext);
        }
    }

    @Override // g1.InterfaceC1479d
    public void f(d0 producerContext) {
        kotlin.jvm.internal.m.f(producerContext, "producerContext");
        InterfaceC1480e interfaceC1480e = this.f10312c;
        if (interfaceC1480e != null) {
            interfaceC1480e.onRequestSuccess(producerContext.i(), producerContext.getId(), producerContext.D());
        }
        InterfaceC1479d interfaceC1479d = this.f10313d;
        if (interfaceC1479d != null) {
            interfaceC1479d.f(producerContext);
        }
    }

    @Override // g1.InterfaceC1479d
    public void h(d0 producerContext, Throwable th) {
        kotlin.jvm.internal.m.f(producerContext, "producerContext");
        InterfaceC1480e interfaceC1480e = this.f10312c;
        if (interfaceC1480e != null) {
            interfaceC1480e.onRequestFailure(producerContext.i(), producerContext.getId(), th, producerContext.D());
        }
        InterfaceC1479d interfaceC1479d = this.f10313d;
        if (interfaceC1479d != null) {
            interfaceC1479d.h(producerContext, th);
        }
    }

    @Override // g1.InterfaceC1479d
    public void i(d0 producerContext) {
        kotlin.jvm.internal.m.f(producerContext, "producerContext");
        InterfaceC1480e interfaceC1480e = this.f10312c;
        if (interfaceC1480e != null) {
            interfaceC1480e.onRequestCancellation(producerContext.getId());
        }
        InterfaceC1479d interfaceC1479d = this.f10313d;
        if (interfaceC1479d != null) {
            interfaceC1479d.i(producerContext);
        }
    }
}
