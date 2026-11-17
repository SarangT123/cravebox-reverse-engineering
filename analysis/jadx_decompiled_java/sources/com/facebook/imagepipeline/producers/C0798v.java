package com.facebook.imagepipeline.producers;

import Z0.InterfaceC0439c;
import com.facebook.imagepipeline.producers.DiskCacheDecision;
import com.facebook.imagepipeline.request.b;
import e1.C1435j;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0798v implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1828n f10586a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10587b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10588c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.v$a */
    private static class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final d0 f10589c;

        /* renamed from: d, reason: collision with root package name */
        private final InterfaceC1828n f10590d;

        /* renamed from: e, reason: collision with root package name */
        private final X0.k f10591e;

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            this.f10589c.V().e(this.f10589c, "DiskCacheWriteProducer");
            if (AbstractC0780c.f(i6) || c1435j == null || AbstractC0780c.m(i6, 10) || c1435j.F() == U0.c.f4639d) {
                this.f10589c.V().j(this.f10589c, "DiskCacheWriteProducer", null);
                p().e(c1435j, i6);
                return;
            }
            com.facebook.imagepipeline.request.b bVarI = this.f10589c.i();
            k0.d dVarD = this.f10591e.d(bVarI, this.f10589c.f());
            InterfaceC0439c interfaceC0439c = (InterfaceC0439c) this.f10590d.get();
            X0.j jVarA = DiskCacheDecision.a(bVarI, interfaceC0439c.b(), interfaceC0439c.c(), interfaceC0439c.a());
            if (jVarA != null) {
                jVarA.p(dVarD, c1435j);
                this.f10589c.V().j(this.f10589c, "DiskCacheWriteProducer", null);
                p().e(c1435j, i6);
                return;
            }
            this.f10589c.V().k(this.f10589c, "DiskCacheWriteProducer", new DiskCacheDecision.DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarI.getCacheChoice().ordinal()).toString()), null);
            p().e(c1435j, i6);
        }

        private a(InterfaceC0791n interfaceC0791n, d0 d0Var, InterfaceC1828n interfaceC1828n, X0.k kVar) {
            super(interfaceC0791n);
            this.f10589c = d0Var;
            this.f10590d = interfaceC1828n;
            this.f10591e = kVar;
        }
    }

    public C0798v(InterfaceC1828n interfaceC1828n, X0.k kVar, c0 c0Var) {
        this.f10586a = interfaceC1828n;
        this.f10587b = kVar;
        this.f10588c = c0Var;
    }

    private void c(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        d0 d0Var2;
        if (d0Var.Y().i() >= b.c.DISK_CACHE.i()) {
            d0Var.x("disk", "nil-result_write");
            interfaceC0791n.e(null, 1);
            return;
        }
        if (d0Var.i().isCacheEnabled(32)) {
            d0Var2 = d0Var;
            interfaceC0791n = new a(interfaceC0791n, d0Var2, this.f10586a, this.f10587b);
        } else {
            d0Var2 = d0Var;
        }
        this.f10588c.a(interfaceC0791n, d0Var2);
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        c(interfaceC0791n, d0Var);
    }
}
