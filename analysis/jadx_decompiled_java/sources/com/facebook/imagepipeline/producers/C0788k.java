package com.facebook.imagepipeline.producers;

import X0.C0436d;
import Z0.InterfaceC0439c;
import com.facebook.imagepipeline.request.b;
import q0.InterfaceC1828n;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0788k implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final X0.x f10493a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1828n f10494b;

    /* renamed from: c, reason: collision with root package name */
    private final X0.k f10495c;

    /* renamed from: d, reason: collision with root package name */
    private final c0 f10496d;

    /* renamed from: e, reason: collision with root package name */
    private final C0436d f10497e;

    /* renamed from: f, reason: collision with root package name */
    private final C0436d f10498f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.k$a */
    private static class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final d0 f10499c;

        /* renamed from: d, reason: collision with root package name */
        private final X0.x f10500d;

        /* renamed from: e, reason: collision with root package name */
        private final InterfaceC1828n f10501e;

        /* renamed from: f, reason: collision with root package name */
        private final X0.k f10502f;

        /* renamed from: g, reason: collision with root package name */
        private final C0436d f10503g;

        /* renamed from: h, reason: collision with root package name */
        private final C0436d f10504h;

        public a(InterfaceC0791n interfaceC0791n, d0 d0Var, X0.x xVar, InterfaceC1828n interfaceC1828n, X0.k kVar, C0436d c0436d, C0436d c0436d2) {
            super(interfaceC0791n);
            this.f10499c = d0Var;
            this.f10500d = xVar;
            this.f10501e = interfaceC1828n;
            this.f10502f = kVar;
            this.f10503g = c0436d;
            this.f10504h = c0436d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(AbstractC1951a abstractC1951a, int i6) {
            try {
                if (k1.b.d()) {
                    k1.b.a("BitmapProbeProducer#onNewResultImpl");
                }
                if (!AbstractC0780c.f(i6) && abstractC1951a != null && !AbstractC0780c.m(i6, 8)) {
                    com.facebook.imagepipeline.request.b bVarI = this.f10499c.i();
                    k0.d dVarD = this.f10502f.d(bVarI, this.f10499c.f());
                    String str = (String) this.f10499c.F("origin");
                    if (str != null && str.equals("memory_bitmap")) {
                        if (this.f10499c.t().F().D() && !this.f10503g.b(dVarD)) {
                            this.f10500d.a(dVarD);
                            this.f10503g.a(dVarD);
                        }
                        if (this.f10499c.t().F().B() && !this.f10504h.b(dVarD)) {
                            boolean z6 = bVarI.getCacheChoice() == b.EnumC0208b.SMALL;
                            InterfaceC0439c interfaceC0439c = (InterfaceC0439c) this.f10501e.get();
                            (z6 ? interfaceC0439c.b() : interfaceC0439c.c()).f(dVarD);
                            this.f10504h.a(dVarD);
                        }
                    }
                    p().e(abstractC1951a, i6);
                    if (k1.b.d()) {
                        k1.b.b();
                        return;
                    }
                    return;
                }
                p().e(abstractC1951a, i6);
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

    public C0788k(X0.x xVar, InterfaceC1828n interfaceC1828n, X0.k kVar, C0436d c0436d, C0436d c0436d2, c0 c0Var) {
        this.f10493a = xVar;
        this.f10494b = interfaceC1828n;
        this.f10495c = kVar;
        this.f10497e = c0436d;
        this.f10498f = c0436d2;
        this.f10496d = c0Var;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        try {
            if (k1.b.d()) {
                k1.b.a("BitmapProbeProducer#produceResults");
            }
            f0 f0VarV = d0Var.V();
            f0VarV.e(d0Var, c());
            a aVar = new a(interfaceC0791n, d0Var, this.f10493a, this.f10494b, this.f10495c, this.f10497e, this.f10498f);
            f0VarV.j(d0Var, "BitmapProbeProducer", null);
            if (k1.b.d()) {
                k1.b.a("mInputProducer.produceResult");
            }
            this.f10496d.a(aVar, d0Var);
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
        return "BitmapProbeProducer";
    }
}
