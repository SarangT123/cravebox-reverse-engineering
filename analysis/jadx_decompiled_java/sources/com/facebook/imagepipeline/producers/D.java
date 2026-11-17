package com.facebook.imagepipeline.producers;

import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class D implements f0 {

    /* renamed from: a, reason: collision with root package name */
    private final g0 f10309a;

    /* renamed from: b, reason: collision with root package name */
    private final f0 f10310b;

    public D(g0 g0Var, f0 f0Var) {
        this.f10309a = g0Var;
        this.f10310b = f0Var;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void a(d0 context, String str, String str2) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        if (g0Var != null) {
            g0Var.onProducerEvent(context.getId(), str, str2);
        }
        f0 f0Var = this.f10310b;
        if (f0Var != null) {
            f0Var.a(context, str, str2);
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void c(d0 context, String str, boolean z6) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        if (g0Var != null) {
            g0Var.onUltimateProducerReached(context.getId(), str, z6);
        }
        f0 f0Var = this.f10310b;
        if (f0Var != null) {
            f0Var.c(context, str, z6);
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void d(d0 context, String str, Map map) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        if (g0Var != null) {
            g0Var.onProducerFinishWithCancellation(context.getId(), str, map);
        }
        f0 f0Var = this.f10310b;
        if (f0Var != null) {
            f0Var.d(context, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void e(d0 context, String str) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        if (g0Var != null) {
            g0Var.onProducerStart(context.getId(), str);
        }
        f0 f0Var = this.f10310b;
        if (f0Var != null) {
            f0Var.e(context, str);
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public boolean g(d0 context, String str) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        Boolean boolValueOf = g0Var != null ? Boolean.valueOf(g0Var.requiresExtraMap(context.getId())) : null;
        if (!kotlin.jvm.internal.m.b(boolValueOf, Boolean.TRUE)) {
            f0 f0Var = this.f10310b;
            boolValueOf = f0Var != null ? Boolean.valueOf(f0Var.g(context, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void j(d0 context, String str, Map map) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        if (g0Var != null) {
            g0Var.onProducerFinishWithSuccess(context.getId(), str, map);
        }
        f0 f0Var = this.f10310b;
        if (f0Var != null) {
            f0Var.j(context, str, map);
        }
    }

    @Override // com.facebook.imagepipeline.producers.f0
    public void k(d0 context, String str, Throwable th, Map map) {
        kotlin.jvm.internal.m.f(context, "context");
        g0 g0Var = this.f10309a;
        if (g0Var != null) {
            g0Var.onProducerFinishWithFailure(context.getId(), str, th, map);
        }
        f0 f0Var = this.f10310b;
        if (f0Var != null) {
            f0Var.k(context, str, th, map);
        }
    }
}
