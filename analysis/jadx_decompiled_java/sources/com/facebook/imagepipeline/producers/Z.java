package com.facebook.imagepipeline.producers;

import q0.C1821g;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class Z implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final X0.x f10419a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10420b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10421c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final k0.d f10422c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f10423d;

        /* renamed from: e, reason: collision with root package name */
        private final X0.x f10424e;

        /* renamed from: f, reason: collision with root package name */
        private final boolean f10425f;

        public a(InterfaceC0791n interfaceC0791n, k0.d dVar, boolean z6, X0.x xVar, boolean z7) {
            super(interfaceC0791n);
            this.f10422c = dVar;
            this.f10423d = z6;
            this.f10424e = xVar;
            this.f10425f = z7;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(AbstractC1951a abstractC1951a, int i6) {
            if (abstractC1951a == null) {
                if (AbstractC0780c.a(i6)) {
                    p().e(null, i6);
                }
            } else if (!AbstractC0780c.f(i6) || this.f10423d) {
                AbstractC1951a abstractC1951aD = this.f10425f ? this.f10424e.d(this.f10422c, abstractC1951a) : null;
                try {
                    p().d(1.0f);
                    InterfaceC0791n interfaceC0791nP = p();
                    if (abstractC1951aD != null) {
                        abstractC1951a = abstractC1951aD;
                    }
                    interfaceC0791nP.e(abstractC1951a, i6);
                } finally {
                    AbstractC1951a.T(abstractC1951aD);
                }
            }
        }
    }

    public Z(X0.x xVar, X0.k kVar, c0 c0Var) {
        this.f10419a = xVar;
        this.f10420b = kVar;
        this.f10421c = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        f0 f0VarV = d0Var.V();
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        Object objF = d0Var.f();
        com.facebook.imagepipeline.request.c postprocessor = bVarI.getPostprocessor();
        if (postprocessor == null || postprocessor.getPostprocessorCacheKey() == null) {
            this.f10421c.a(interfaceC0791n, d0Var);
            return;
        }
        f0VarV.e(d0Var, c());
        k0.d dVarC = this.f10420b.c(bVarI, objF);
        AbstractC1951a abstractC1951a = d0Var.i().isCacheEnabled(1) ? this.f10419a.get(dVarC) : null;
        if (abstractC1951a == null) {
            a aVar = new a(interfaceC0791n, dVarC, false, this.f10419a, d0Var.i().isCacheEnabled(2));
            f0VarV.j(d0Var, c(), f0VarV.g(d0Var, c()) ? C1821g.of("cached_value_found", "false") : null);
            this.f10421c.a(aVar, d0Var);
        } else {
            f0VarV.j(d0Var, c(), f0VarV.g(d0Var, c()) ? C1821g.of("cached_value_found", "true") : null);
            f0VarV.c(d0Var, "PostprocessedBitmapMemoryCacheProducer", true);
            d0Var.x("memory_bitmap", "postprocessed");
            interfaceC0791n.d(1.0f);
            interfaceC0791n.e(abstractC1951a, 1);
            abstractC1951a.close();
        }
    }

    protected String c() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
