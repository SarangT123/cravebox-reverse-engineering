package K5;

import H5.A;
import H5.B;
import H5.C0344c;
import H5.D;
import H5.InterfaceC0346e;
import H5.r;
import H5.t;
import H5.v;
import K5.c;
import N5.f;
import N5.h;
import W5.C;
import W5.C0432h;
import W5.E;
import W5.F;
import W5.i;
import W5.j;
import W5.s;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements v {

    /* renamed from: b, reason: collision with root package name */
    public static final C0062a f2837b = new C0062a(null);

    /* renamed from: a, reason: collision with root package name */
    private final C0344c f2838a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: K5.a$a, reason: collision with other inner class name */
    public static final class C0062a {
        private C0062a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final t c(t tVar, t tVar2) {
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                String strE = tVar.e(i6);
                String strL = tVar.l(i6);
                if ((!AbstractC1715h.w("Warning", strE, true) || !AbstractC1715h.H(strL, "1", false, 2, null)) && (d(strE) || !e(strE) || tVar2.d(strE) == null)) {
                    aVar.c(strE, strL);
                }
            }
            int size2 = tVar2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String strE2 = tVar2.e(i7);
                if (!d(strE2) && e(strE2)) {
                    aVar.c(strE2, tVar2.l(i7));
                }
            }
            return aVar.e();
        }

        private final boolean d(String str) {
            return AbstractC1715h.w("Content-Length", str, true) || AbstractC1715h.w("Content-Encoding", str, true) || AbstractC1715h.w("Content-Type", str, true);
        }

        private final boolean e(String str) {
            return (AbstractC1715h.w("Connection", str, true) || AbstractC1715h.w("Keep-Alive", str, true) || AbstractC1715h.w("Proxy-Authenticate", str, true) || AbstractC1715h.w("Proxy-Authorization", str, true) || AbstractC1715h.w("TE", str, true) || AbstractC1715h.w("Trailers", str, true) || AbstractC1715h.w("Transfer-Encoding", str, true) || AbstractC1715h.w("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final D f(D d6) {
            return (d6 != null ? d6.t() : null) != null ? d6.h0().b(null).c() : d6;
        }

        public /* synthetic */ C0062a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements E {

        /* renamed from: m, reason: collision with root package name */
        private boolean f2839m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ j f2840n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ K5.b f2841o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ i f2842p;

        b(j jVar, K5.b bVar, i iVar) {
            this.f2840n = jVar;
            this.f2841o = bVar;
            this.f2842p = iVar;
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f2839m && !I5.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f2839m = true;
                this.f2841o.a();
            }
            this.f2840n.close();
        }

        @Override // W5.E
        public long read(C0432h sink, long j6) throws IOException {
            m.f(sink, "sink");
            try {
                long j7 = this.f2840n.read(sink, j6);
                if (j7 != -1) {
                    sink.V(this.f2842p.c(), sink.size() - j7, j7);
                    this.f2842p.u();
                    return j7;
                }
                if (!this.f2839m) {
                    this.f2839m = true;
                    this.f2842p.close();
                }
                return -1L;
            } catch (IOException e6) {
                if (this.f2839m) {
                    throw e6;
                }
                this.f2839m = true;
                this.f2841o.a();
                throw e6;
            }
        }

        @Override // W5.E
        public F timeout() {
            return this.f2840n.timeout();
        }
    }

    public a(C0344c c0344c) {
        this.f2838a = c0344c;
    }

    private final D a(K5.b bVar, D d6) {
        if (bVar == null) {
            return d6;
        }
        C cB = bVar.b();
        H5.E eT = d6.t();
        m.c(eT);
        b bVar2 = new b(eT.source(), bVar, s.c(cB));
        return d6.h0().b(new h(D.W(d6, "Content-Type", null, 2, null), d6.t().contentLength(), s.d(bVar2))).c();
    }

    @Override // H5.v
    public D intercept(v.a chain) throws IOException {
        r rVarN;
        H5.E eT;
        H5.E eT2;
        m.f(chain, "chain");
        InterfaceC0346e interfaceC0346eCall = chain.call();
        C0344c c0344c = this.f2838a;
        D dH = c0344c != null ? c0344c.h(chain.f()) : null;
        c cVarB = new c.b(System.currentTimeMillis(), chain.f(), dH).b();
        B b6 = cVarB.b();
        D dA = cVarB.a();
        C0344c c0344c2 = this.f2838a;
        if (c0344c2 != null) {
            c0344c2.M(cVarB);
        }
        M5.e eVar = (M5.e) (interfaceC0346eCall instanceof M5.e ? interfaceC0346eCall : null);
        if (eVar == null || (rVarN = eVar.n()) == null) {
            rVarN = r.f2330a;
        }
        if (dH != null && dA == null && (eT2 = dH.t()) != null) {
            I5.c.j(eT2);
        }
        if (b6 == null && dA == null) {
            D dC = new D.a().r(chain.f()).p(A.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(I5.c.f2527c).s(-1L).q(System.currentTimeMillis()).c();
            rVarN.A(interfaceC0346eCall, dC);
            return dC;
        }
        if (b6 == null) {
            m.c(dA);
            D dC2 = dA.h0().d(f2837b.f(dA)).c();
            rVarN.b(interfaceC0346eCall, dC2);
            return dC2;
        }
        if (dA != null) {
            rVarN.a(interfaceC0346eCall, dA);
        } else if (this.f2838a != null) {
            rVarN.c(interfaceC0346eCall);
        }
        try {
            D dA2 = chain.a(b6);
            if (dA2 == null && dH != null && eT != null) {
            }
            if (dA != null) {
                if (dA2 != null && dA2.F() == 304) {
                    D.a aVarH0 = dA.h0();
                    C0062a c0062a = f2837b;
                    D dC3 = aVarH0.k(c0062a.c(dA.Y(), dA2.Y())).s(dA2.w0()).q(dA2.n0()).d(c0062a.f(dA)).n(c0062a.f(dA2)).c();
                    H5.E eT3 = dA2.t();
                    m.c(eT3);
                    eT3.close();
                    C0344c c0344c3 = this.f2838a;
                    m.c(c0344c3);
                    c0344c3.F();
                    this.f2838a.R(dA, dC3);
                    rVarN.b(interfaceC0346eCall, dC3);
                    return dC3;
                }
                H5.E eT4 = dA.t();
                if (eT4 != null) {
                    I5.c.j(eT4);
                }
            }
            m.c(dA2);
            D.a aVarH02 = dA2.h0();
            C0062a c0062a2 = f2837b;
            D dC4 = aVarH02.d(c0062a2.f(dA)).n(c0062a2.f(dA2)).c();
            if (this.f2838a != null) {
                if (N5.e.b(dC4) && c.f2843c.a(dC4, b6)) {
                    D dA3 = a(this.f2838a.t(dC4), dC4);
                    if (dA != null) {
                        rVarN.c(interfaceC0346eCall);
                    }
                    return dA3;
                }
                if (f.f3443a.a(b6.l())) {
                    try {
                        this.f2838a.x(b6);
                    } catch (IOException unused) {
                    }
                }
            }
            return dC4;
        } finally {
            if (dH != null && (eT = dH.t()) != null) {
                I5.c.j(eT);
            }
        }
    }
}
