package com.facebook.imagepipeline.producers;

import X0.C0436d;
import Z0.InterfaceC0439c;
import com.facebook.imagepipeline.request.b;
import e1.C1435j;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0802z implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1828n f10600a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10601b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10602c;

    /* renamed from: d, reason: collision with root package name */
    private final C0436d f10603d;

    /* renamed from: e, reason: collision with root package name */
    private final C0436d f10604e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.z$a */
    private static class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final d0 f10605c;

        /* renamed from: d, reason: collision with root package name */
        private final InterfaceC1828n f10606d;

        /* renamed from: e, reason: collision with root package name */
        private final X0.k f10607e;

        /* renamed from: f, reason: collision with root package name */
        private final C0436d f10608f;

        /* renamed from: g, reason: collision with root package name */
        private final C0436d f10609g;

        public a(InterfaceC0791n interfaceC0791n, d0 d0Var, InterfaceC1828n interfaceC1828n, X0.k kVar, C0436d c0436d, C0436d c0436d2) {
            super(interfaceC0791n);
            this.f10605c = d0Var;
            this.f10606d = interfaceC1828n;
            this.f10607e = kVar;
            this.f10608f = c0436d;
            this.f10609g = c0436d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            try {
                if (k1.b.d()) {
                    k1.b.a("EncodedProbeProducer#onNewResultImpl");
                }
                if (!AbstractC0780c.f(i6) && c1435j != null && !AbstractC0780c.m(i6, 10) && c1435j.F() != U0.c.f4639d) {
                    com.facebook.imagepipeline.request.b bVarI = this.f10605c.i();
                    k0.d dVarD = this.f10607e.d(bVarI, this.f10605c.f());
                    this.f10608f.a(dVarD);
                    if ("memory_encoded".equals(this.f10605c.F("origin"))) {
                        if (!this.f10609g.b(dVarD)) {
                            boolean z6 = bVarI.getCacheChoice() == b.EnumC0208b.SMALL;
                            InterfaceC0439c interfaceC0439c = (InterfaceC0439c) this.f10606d.get();
                            (z6 ? interfaceC0439c.b() : interfaceC0439c.c()).f(dVarD);
                            this.f10609g.a(dVarD);
                        }
                    } else if ("disk".equals(this.f10605c.F("origin"))) {
                        this.f10609g.a(dVarD);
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

    public C0802z(InterfaceC1828n interfaceC1828n, X0.k kVar, C0436d c0436d, C0436d c0436d2, c0 c0Var) {
        this.f10600a = interfaceC1828n;
        this.f10601b = kVar;
        this.f10603d = c0436d;
        this.f10604e = c0436d2;
        this.f10602c = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        try {
            if (k1.b.d()) {
                k1.b.a("EncodedProbeProducer#produceResults");
            }
            f0 f0VarV = d0Var.V();
            f0VarV.e(d0Var, c());
            a aVar = new a(interfaceC0791n, d0Var, this.f10600a, this.f10601b, this.f10603d, this.f10604e);
            f0VarV.j(d0Var, "EncodedProbeProducer", null);
            if (k1.b.d()) {
                k1.b.a("mInputProducer.produceResult");
            }
            this.f10602c.a(aVar, d0Var);
            if (k1.b.d()) {
                k1.b.b();
            }
            if (k1.b.d()) {
                k1.b.b();
            }
        } finally {
        }
    }

    protected String c() {
        return "EncodedProbeProducer";
    }
}
