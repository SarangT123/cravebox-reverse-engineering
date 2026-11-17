package com.facebook.imagepipeline.producers;

import e1.C1435j;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f10469a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ i0 f10470c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i0 i0Var, InterfaceC0791n consumer) {
            super(consumer);
            kotlin.jvm.internal.m.f(consumer, "consumer");
            this.f10470c = i0Var;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            AbstractC1951a abstractC1951aT = null;
            try {
                if (C1435j.i0(c1435j) && c1435j != null) {
                    abstractC1951aT = c1435j.t();
                }
                p().e(abstractC1951aT, i6);
                AbstractC1951a.T(abstractC1951aT);
            } catch (Throwable th) {
                AbstractC1951a.T(abstractC1951aT);
                throw th;
            }
        }
    }

    public i0(c0 inputProducer) {
        kotlin.jvm.internal.m.f(inputProducer, "inputProducer");
        this.f10469a = inputProducer;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n consumer, d0 context) {
        kotlin.jvm.internal.m.f(consumer, "consumer");
        kotlin.jvm.internal.m.f(context, "context");
        this.f10469a.a(new a(this, consumer), context);
    }
}
