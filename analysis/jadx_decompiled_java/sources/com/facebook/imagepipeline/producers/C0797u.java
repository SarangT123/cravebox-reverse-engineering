package com.facebook.imagepipeline.producers;

import Z0.InterfaceC0439c;
import a0.C0493e;
import a0.InterfaceC0492d;
import com.facebook.imagepipeline.producers.DiskCacheDecision;
import com.facebook.imagepipeline.request.b;
import e1.C1435j;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import q0.C1821g;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0797u implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1828n f10576a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10577b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10578c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.u$a */
    class a implements InterfaceC0492d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f10579a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f10580b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC0791n f10581c;

        a(f0 f0Var, d0 d0Var, InterfaceC0791n interfaceC0791n) {
            this.f10579a = f0Var;
            this.f10580b = d0Var;
            this.f10581c = interfaceC0791n;
        }

        @Override // a0.InterfaceC0492d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(C0493e c0493e) {
            if (C0797u.f(c0493e)) {
                this.f10579a.d(this.f10580b, "DiskCacheProducer", null);
                this.f10581c.c();
            } else if (c0493e.n()) {
                this.f10579a.k(this.f10580b, "DiskCacheProducer", c0493e.i(), null);
                C0797u.this.f10578c.a(this.f10581c, this.f10580b);
            } else {
                C1435j c1435j = (C1435j) c0493e.j();
                if (c1435j != null) {
                    f0 f0Var = this.f10579a;
                    d0 d0Var = this.f10580b;
                    f0Var.j(d0Var, "DiskCacheProducer", C0797u.e(f0Var, d0Var, true, c1435j.V()));
                    this.f10579a.c(this.f10580b, "DiskCacheProducer", true);
                    this.f10580b.T("disk");
                    this.f10581c.d(1.0f);
                    this.f10581c.e(c1435j, 1);
                    c1435j.close();
                } else {
                    f0 f0Var2 = this.f10579a;
                    d0 d0Var2 = this.f10580b;
                    f0Var2.j(d0Var2, "DiskCacheProducer", C0797u.e(f0Var2, d0Var2, false, 0));
                    C0797u.this.f10578c.a(this.f10581c, this.f10580b);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.u$b */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f10583a;

        b(AtomicBoolean atomicBoolean) {
            this.f10583a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10583a.set(true);
        }
    }

    public C0797u(InterfaceC1828n interfaceC1828n, X0.k kVar, c0 c0Var) {
        this.f10576a = interfaceC1828n;
        this.f10577b = kVar;
        this.f10578c = c0Var;
    }

    static Map e(f0 f0Var, d0 d0Var, boolean z6, int i6) {
        if (f0Var.g(d0Var, "DiskCacheProducer")) {
            return z6 ? C1821g.of("cached_value_found", String.valueOf(z6), "encodedImageSize", String.valueOf(i6)) : C1821g.of("cached_value_found", String.valueOf(z6));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(C0493e c0493e) {
        if (c0493e.l()) {
            return true;
        }
        return c0493e.n() && (c0493e.i() instanceof CancellationException);
    }

    private void g(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        if (d0Var.Y().i() < b.c.DISK_CACHE.i()) {
            this.f10578c.a(interfaceC0791n, d0Var);
        } else {
            d0Var.x("disk", "nil-result_read");
            interfaceC0791n.e(null, 1);
        }
    }

    private InterfaceC0492d h(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        return new a(d0Var.V(), d0Var, interfaceC0791n);
    }

    private void i(AtomicBoolean atomicBoolean, d0 d0Var) {
        d0Var.k(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        if (!d0Var.i().isCacheEnabled(16)) {
            g(interfaceC0791n, d0Var);
            return;
        }
        d0Var.V().e(d0Var, "DiskCacheProducer");
        k0.d dVarD = this.f10577b.d(bVarI, d0Var.f());
        InterfaceC0439c interfaceC0439c = (InterfaceC0439c) this.f10576a.get();
        X0.j jVarA = DiskCacheDecision.a(bVarI, interfaceC0439c.b(), interfaceC0439c.c(), interfaceC0439c.a());
        if (jVarA != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            jVarA.m(dVarD, atomicBoolean).e(h(interfaceC0791n, d0Var));
            i(atomicBoolean, d0Var);
        } else {
            d0Var.V().k(d0Var, "DiskCacheProducer", new DiskCacheDecision.DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarI.getCacheChoice().ordinal()).toString()), null);
            g(interfaceC0791n, d0Var);
        }
    }
}
