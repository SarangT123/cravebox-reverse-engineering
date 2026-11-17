package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import com.facebook.imagepipeline.producers.W;
import e1.C1435j;
import java.io.InputStream;
import java.util.Map;
import t0.InterfaceC1925a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class V implements c0 {

    /* renamed from: a, reason: collision with root package name */
    protected final t0.h f10396a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1925a f10397b;

    /* renamed from: c, reason: collision with root package name */
    private final W f10398c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements W.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ B f10399a;

        a(B b6) {
            this.f10399a = b6;
        }

        @Override // com.facebook.imagepipeline.producers.W.a
        public void a(InputStream inputStream, int i6) throws Throwable {
            if (k1.b.d()) {
                k1.b.a("NetworkFetcher->onResponse");
            }
            V.this.m(this.f10399a, inputStream, i6);
            if (k1.b.d()) {
                k1.b.b();
            }
        }

        @Override // com.facebook.imagepipeline.producers.W.a
        public void b(Throwable th) {
            V.this.l(this.f10399a, th);
        }

        @Override // com.facebook.imagepipeline.producers.W.a
        public void c() {
            V.this.k(this.f10399a);
        }
    }

    public V(t0.h hVar, InterfaceC1925a interfaceC1925a, W w6) {
        this.f10396a = hVar;
        this.f10397b = interfaceC1925a;
        this.f10398c = w6;
    }

    protected static float e(int i6, int i7) {
        return i7 > 0 ? i6 / i7 : 1.0f - ((float) Math.exp((-i6) / 50000.0d));
    }

    private Map f(B b6, int i6) {
        if (b6.d().g(b6.b(), "NetworkFetchProducer")) {
            return this.f10398c.getExtraMap(b6, i6);
        }
        return null;
    }

    protected static void j(t0.j jVar, int i6, Y0.b bVar, InterfaceC0791n interfaceC0791n, d0 d0Var) throws Throwable {
        C1435j c1435j;
        AbstractC1951a abstractC1951aE0 = AbstractC1951a.e0(jVar.f());
        C1435j c1435j2 = null;
        try {
            c1435j = new C1435j(abstractC1951aE0);
        } catch (Throwable th) {
            th = th;
        }
        try {
            c1435j.x0(bVar);
            c1435j.j0();
            interfaceC0791n.e(c1435j, i6);
            C1435j.i(c1435j);
            AbstractC1951a.T(abstractC1951aE0);
        } catch (Throwable th2) {
            th = th2;
            c1435j2 = c1435j;
            C1435j.i(c1435j2);
            AbstractC1951a.T(abstractC1951aE0);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(B b6) {
        b6.d().d(b6.b(), "NetworkFetchProducer", null);
        b6.a().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(B b6, Throwable th) {
        b6.d().k(b6.b(), "NetworkFetchProducer", th, null);
        b6.d().c(b6.b(), "NetworkFetchProducer", false);
        b6.b().T("network");
        b6.a().b(th);
    }

    private boolean n(B b6, d0 d0Var) {
        c1.d dVarP = d0Var.t().p();
        if (dVarP != null && dVarP.c() && b6.b().W()) {
            return this.f10398c.shouldPropagate(b6);
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        d0Var.V().e(d0Var, "NetworkFetchProducer");
        B bCreateFetchState = this.f10398c.createFetchState(interfaceC0791n, d0Var);
        this.f10398c.fetch(bCreateFetchState, new a(bCreateFetchState));
    }

    protected long g() {
        return SystemClock.uptimeMillis();
    }

    protected void h(t0.j jVar, B b6) throws Throwable {
        Map mapF = f(b6, jVar.size());
        f0 f0VarD = b6.d();
        f0VarD.j(b6.b(), "NetworkFetchProducer", mapF);
        f0VarD.c(b6.b(), "NetworkFetchProducer", true);
        b6.b().T("network");
        j(jVar, b6.e() | 1, b6.f(), b6.a(), b6.b());
    }

    protected void i(t0.j jVar, B b6) throws Throwable {
        if (n(b6, b6.b())) {
            long jG = g();
            if (jG - b6.c() >= 100) {
                b6.h(jG);
                b6.d().a(b6.b(), "NetworkFetchProducer", "intermediate_result");
                j(jVar, b6.e(), b6.f(), b6.a(), b6.b());
            }
        }
    }

    protected void m(B b6, InputStream inputStream, int i6) throws Throwable {
        t0.j jVarE = i6 > 0 ? this.f10396a.e(i6) : this.f10396a.a();
        byte[] bArr = (byte[]) this.f10397b.get(16384);
        while (true) {
            try {
                int i7 = inputStream.read(bArr);
                if (i7 < 0) {
                    this.f10398c.onFetchCompletion(b6, jVarE.size());
                    h(jVarE, b6);
                    this.f10397b.release(bArr);
                    jVarE.close();
                    return;
                }
                if (i7 > 0) {
                    jVarE.write(bArr, 0, i7);
                    i(jVarE, b6);
                    b6.a().d(e(jVarE.size(), i6));
                }
            } catch (Throwable th) {
                this.f10397b.release(bArr);
                jVarE.close();
                throw th;
            }
        }
    }
}
