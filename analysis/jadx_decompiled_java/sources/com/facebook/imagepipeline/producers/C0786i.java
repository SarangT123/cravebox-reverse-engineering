package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.request.b;
import e1.InterfaceC1429d;
import e1.InterfaceC1436k;
import q0.C1821g;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0786i implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final X0.x f10463a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10464b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10465c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.imagepipeline.producers.i$a */
    class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k0.d f10466c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f10467d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0791n interfaceC0791n, k0.d dVar, boolean z6) {
            super(interfaceC0791n);
            this.f10466c = dVar;
            this.f10467d = z6;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(AbstractC1951a abstractC1951a, int i6) {
            AbstractC1951a abstractC1951a2;
            try {
                if (k1.b.d()) {
                    k1.b.a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zA = AbstractC0780c.a(i6);
                if (abstractC1951a == null) {
                    if (zA) {
                        p().e(null, i6);
                    }
                    if (k1.b.d()) {
                        k1.b.b();
                        return;
                    }
                    return;
                }
                if (!((InterfaceC1429d) abstractC1951a.V()).s0() && !AbstractC0780c.n(i6, 8)) {
                    if (!zA && (abstractC1951a2 = C0786i.this.f10463a.get(this.f10466c)) != null) {
                        try {
                            e1.o oVarL = ((InterfaceC1429d) abstractC1951a.V()).L();
                            e1.o oVarL2 = ((InterfaceC1429d) abstractC1951a2.V()).L();
                            if (oVarL2.a() || oVarL2.c() >= oVarL.c()) {
                                p().e(abstractC1951a2, i6);
                                if (k1.b.d()) {
                                    k1.b.b();
                                    return;
                                }
                                return;
                            }
                        } finally {
                            AbstractC1951a.T(abstractC1951a2);
                        }
                    }
                    AbstractC1951a abstractC1951aD = this.f10467d ? C0786i.this.f10463a.d(this.f10466c, abstractC1951a) : null;
                    if (zA) {
                        try {
                            p().d(1.0f);
                        } catch (Throwable th) {
                            AbstractC1951a.T(abstractC1951aD);
                            throw th;
                        }
                    }
                    InterfaceC0791n interfaceC0791nP = p();
                    if (abstractC1951aD != null) {
                        abstractC1951a = abstractC1951aD;
                    }
                    interfaceC0791nP.e(abstractC1951a, i6);
                    AbstractC1951a.T(abstractC1951aD);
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
            } catch (Throwable th2) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                throw th2;
            }
        }
    }

    public C0786i(X0.x xVar, X0.k kVar, c0 c0Var) {
        this.f10463a = xVar;
        this.f10464b = kVar;
        this.f10465c = c0Var;
    }

    private static void f(InterfaceC1436k interfaceC1436k, d0 d0Var) {
        d0Var.y(interfaceC1436k.getExtras());
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        try {
            if (k1.b.d()) {
                k1.b.a("BitmapMemoryCacheProducer#produceResults");
            }
            f0 f0VarV = d0Var.V();
            f0VarV.e(d0Var, e());
            k0.d dVarA = this.f10464b.a(d0Var.i(), d0Var.f());
            AbstractC1951a abstractC1951a = d0Var.i().isCacheEnabled(1) ? this.f10463a.get(dVarA) : null;
            if (abstractC1951a != null) {
                f((InterfaceC1436k) abstractC1951a.V(), d0Var);
                boolean zA = ((InterfaceC1429d) abstractC1951a.V()).L().a();
                if (zA) {
                    f0VarV.j(d0Var, e(), f0VarV.g(d0Var, e()) ? C1821g.of("cached_value_found", "true") : null);
                    f0VarV.c(d0Var, e(), true);
                    d0Var.x("memory_bitmap", d());
                    interfaceC0791n.d(1.0f);
                }
                interfaceC0791n.e(abstractC1951a, AbstractC0780c.l(zA));
                abstractC1951a.close();
                if (zA) {
                    if (k1.b.d()) {
                        k1.b.b();
                        return;
                    }
                    return;
                }
            }
            if (d0Var.Y().i() >= b.c.BITMAP_MEMORY_CACHE.i()) {
                f0VarV.j(d0Var, e(), f0VarV.g(d0Var, e()) ? C1821g.of("cached_value_found", "false") : null);
                f0VarV.c(d0Var, e(), false);
                d0Var.x("memory_bitmap", d());
                interfaceC0791n.e(null, 1);
                if (k1.b.d()) {
                    k1.b.b();
                    return;
                }
                return;
            }
            InterfaceC0791n interfaceC0791nG = g(interfaceC0791n, dVarA, d0Var.i().isCacheEnabled(2));
            f0VarV.j(d0Var, e(), f0VarV.g(d0Var, e()) ? C1821g.of("cached_value_found", "false") : null);
            if (k1.b.d()) {
                k1.b.a("mInputProducer.produceResult");
            }
            this.f10465c.a(interfaceC0791nG, d0Var);
            if (k1.b.d()) {
                k1.b.b();
            }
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

    protected String d() {
        return "pipe_bg";
    }

    protected String e() {
        return "BitmapMemoryCacheProducer";
    }

    protected InterfaceC0791n g(InterfaceC0791n interfaceC0791n, k0.d dVar, boolean z6) {
        return new a(interfaceC0791n, dVar, z6);
    }
}
