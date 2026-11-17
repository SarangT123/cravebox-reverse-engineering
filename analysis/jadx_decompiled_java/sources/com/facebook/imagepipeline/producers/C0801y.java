package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.b;
import e1.C1435j;
import q0.C1821g;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0801y implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final X0.x f10593a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10594b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10595c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.y$a */
    private static class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final X0.x f10596c;

        /* renamed from: d, reason: collision with root package name */
        private final k0.d f10597d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f10598e;

        /* renamed from: f, reason: collision with root package name */
        private final boolean f10599f;

        public a(InterfaceC0791n interfaceC0791n, X0.x xVar, k0.d dVar, boolean z6, boolean z7) {
            super(interfaceC0791n);
            this.f10596c = xVar;
            this.f10597d = dVar;
            this.f10598e = z6;
            this.f10599f = z7;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            try {
                if (k1.b.d()) {
                    k1.b.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!AbstractC0780c.f(i6) && c1435j != null && !AbstractC0780c.m(i6, 10) && c1435j.F() != U0.c.f4639d) {
                    AbstractC1951a abstractC1951aT = c1435j.t();
                    if (abstractC1951aT != null) {
                        try {
                            AbstractC1951a abstractC1951aD = (this.f10599f && this.f10598e) ? this.f10596c.d(this.f10597d, abstractC1951aT) : null;
                            if (abstractC1951aD != null) {
                                try {
                                    C1435j c1435j2 = new C1435j(abstractC1951aD);
                                    c1435j2.k(c1435j);
                                    try {
                                        p().d(1.0f);
                                        p().e(c1435j2, i6);
                                        if (k1.b.d()) {
                                            k1.b.b();
                                            return;
                                        }
                                        return;
                                    } finally {
                                        C1435j.i(c1435j2);
                                    }
                                } finally {
                                    AbstractC1951a.T(abstractC1951aD);
                                }
                            }
                        } finally {
                            AbstractC1951a.T(abstractC1951aT);
                        }
                    }
                    p().e(c1435j, i6);
                    if (k1.b.d()) {
                        k1.b.b();
                        return;
                    }
                    return;
                }
                p().e(c1435j, i6);
                if (k1.b.d()) {
                    k1.b.b();
                }
            } catch (Throwable th) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                throw th;
            }
        }
    }

    public C0801y(X0.x xVar, X0.k kVar, c0 c0Var) {
        this.f10593a = xVar;
        this.f10594b = kVar;
        this.f10595c = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        try {
            if (k1.b.d()) {
                k1.b.a("EncodedMemoryCacheProducer#produceResults");
            }
            f0 f0VarV = d0Var.V();
            f0VarV.e(d0Var, "EncodedMemoryCacheProducer");
            k0.d dVarD = this.f10594b.d(d0Var.i(), d0Var.f());
            AbstractC1951a abstractC1951a = d0Var.i().isCacheEnabled(4) ? this.f10593a.get(dVarD) : null;
            try {
                if (abstractC1951a != null) {
                    C1435j c1435j = new C1435j(abstractC1951a);
                    try {
                        f0VarV.j(d0Var, "EncodedMemoryCacheProducer", f0VarV.g(d0Var, "EncodedMemoryCacheProducer") ? C1821g.of("cached_value_found", "true") : null);
                        f0VarV.c(d0Var, "EncodedMemoryCacheProducer", true);
                        d0Var.T("memory_encoded");
                        interfaceC0791n.d(1.0f);
                        interfaceC0791n.e(c1435j, 1);
                        C1435j.i(c1435j);
                        AbstractC1951a.T(abstractC1951a);
                        if (k1.b.d()) {
                            k1.b.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C1435j.i(c1435j);
                        throw th;
                    }
                }
                if (d0Var.Y().i() < b.c.ENCODED_MEMORY_CACHE.i()) {
                    a aVar = new a(interfaceC0791n, this.f10593a, dVarD, d0Var.i().isCacheEnabled(8), d0Var.t().F().C());
                    f0VarV.j(d0Var, "EncodedMemoryCacheProducer", f0VarV.g(d0Var, "EncodedMemoryCacheProducer") ? C1821g.of("cached_value_found", "false") : null);
                    this.f10595c.a(aVar, d0Var);
                    AbstractC1951a.T(abstractC1951a);
                    if (k1.b.d()) {
                        k1.b.b();
                        return;
                    }
                    return;
                }
                f0VarV.j(d0Var, "EncodedMemoryCacheProducer", f0VarV.g(d0Var, "EncodedMemoryCacheProducer") ? C1821g.of("cached_value_found", "false") : null);
                f0VarV.c(d0Var, "EncodedMemoryCacheProducer", false);
                d0Var.x("memory_encoded", "nil-result");
                interfaceC0791n.e(null, 1);
                AbstractC1951a.T(abstractC1951a);
                if (k1.b.d()) {
                    k1.b.b();
                }
            } catch (Throwable th2) {
                AbstractC1951a.T(abstractC1951a);
                throw th2;
            }
        } finally {
        }
    }
}
