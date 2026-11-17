package H5;

import H5.InterfaceC0346e;
import H5.r;
import R5.j;
import T4.AbstractC0390o;
import U5.c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class z implements Cloneable, InterfaceC0346e.a {

    /* renamed from: A, reason: collision with root package name */
    private final InterfaceC0343b f2395A;

    /* renamed from: B, reason: collision with root package name */
    private final SocketFactory f2396B;

    /* renamed from: C, reason: collision with root package name */
    private final SSLSocketFactory f2397C;

    /* renamed from: D, reason: collision with root package name */
    private final X509TrustManager f2398D;

    /* renamed from: E, reason: collision with root package name */
    private final List f2399E;

    /* renamed from: F, reason: collision with root package name */
    private final List f2400F;

    /* renamed from: G, reason: collision with root package name */
    private final HostnameVerifier f2401G;

    /* renamed from: H, reason: collision with root package name */
    private final C0348g f2402H;

    /* renamed from: I, reason: collision with root package name */
    private final U5.c f2403I;

    /* renamed from: J, reason: collision with root package name */
    private final int f2404J;

    /* renamed from: K, reason: collision with root package name */
    private final int f2405K;

    /* renamed from: L, reason: collision with root package name */
    private final int f2406L;

    /* renamed from: M, reason: collision with root package name */
    private final int f2407M;

    /* renamed from: N, reason: collision with root package name */
    private final int f2408N;

    /* renamed from: O, reason: collision with root package name */
    private final long f2409O;

    /* renamed from: P, reason: collision with root package name */
    private final M5.i f2410P;

    /* renamed from: m, reason: collision with root package name */
    private final p f2411m;

    /* renamed from: n, reason: collision with root package name */
    private final k f2412n;

    /* renamed from: o, reason: collision with root package name */
    private final List f2413o;

    /* renamed from: p, reason: collision with root package name */
    private final List f2414p;

    /* renamed from: q, reason: collision with root package name */
    private final r.c f2415q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f2416r;

    /* renamed from: s, reason: collision with root package name */
    private final InterfaceC0343b f2417s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f2418t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f2419u;

    /* renamed from: v, reason: collision with root package name */
    private final n f2420v;

    /* renamed from: w, reason: collision with root package name */
    private final C0344c f2421w;

    /* renamed from: x, reason: collision with root package name */
    private final q f2422x;

    /* renamed from: y, reason: collision with root package name */
    private final Proxy f2423y;

    /* renamed from: z, reason: collision with root package name */
    private final ProxySelector f2424z;

    /* renamed from: S, reason: collision with root package name */
    public static final b f2394S = new b(null);

    /* renamed from: Q, reason: collision with root package name */
    private static final List f2392Q = I5.c.t(A.HTTP_2, A.HTTP_1_1);

    /* renamed from: R, reason: collision with root package name */
    private static final List f2393R = I5.c.t(l.f2283h, l.f2285j);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final List a() {
            return z.f2393R;
        }

        public final List b() {
            return z.f2392Q;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public z(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorD;
        kotlin.jvm.internal.m.f(builder, "builder");
        this.f2411m = builder.q();
        this.f2412n = builder.n();
        this.f2413o = I5.c.R(builder.w());
        this.f2414p = I5.c.R(builder.y());
        this.f2415q = builder.s();
        this.f2416r = builder.F();
        this.f2417s = builder.h();
        this.f2418t = builder.t();
        this.f2419u = builder.u();
        this.f2420v = builder.p();
        this.f2421w = builder.i();
        this.f2422x = builder.r();
        this.f2423y = builder.B();
        if (builder.B() != null) {
            proxySelectorD = T5.a.f4601a;
        } else {
            proxySelectorD = builder.D();
            proxySelectorD = proxySelectorD == null ? ProxySelector.getDefault() : proxySelectorD;
            if (proxySelectorD == null) {
                proxySelectorD = T5.a.f4601a;
            }
        }
        this.f2424z = proxySelectorD;
        this.f2395A = builder.C();
        this.f2396B = builder.H();
        List listO = builder.o();
        this.f2399E = listO;
        this.f2400F = builder.A();
        this.f2401G = builder.v();
        this.f2404J = builder.j();
        this.f2405K = builder.m();
        this.f2406L = builder.E();
        this.f2407M = builder.J();
        this.f2408N = builder.z();
        this.f2409O = builder.x();
        M5.i iVarG = builder.G();
        this.f2410P = iVarG == null ? new M5.i() : iVarG;
        if (listO == null || !listO.isEmpty()) {
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (builder.I() != null) {
                        this.f2397C = builder.I();
                        U5.c cVarK = builder.k();
                        kotlin.jvm.internal.m.c(cVarK);
                        this.f2403I = cVarK;
                        X509TrustManager x509TrustManagerK = builder.K();
                        kotlin.jvm.internal.m.c(x509TrustManagerK);
                        this.f2398D = x509TrustManagerK;
                        C0348g c0348gL = builder.l();
                        kotlin.jvm.internal.m.c(cVarK);
                        this.f2402H = c0348gL.e(cVarK);
                    } else {
                        j.a aVar = R5.j.f4344c;
                        X509TrustManager x509TrustManagerP = aVar.g().p();
                        this.f2398D = x509TrustManagerP;
                        R5.j jVarG = aVar.g();
                        kotlin.jvm.internal.m.c(x509TrustManagerP);
                        this.f2397C = jVarG.o(x509TrustManagerP);
                        c.a aVar2 = U5.c.f4832a;
                        kotlin.jvm.internal.m.c(x509TrustManagerP);
                        U5.c cVarA = aVar2.a(x509TrustManagerP);
                        this.f2403I = cVarA;
                        C0348g c0348gL2 = builder.l();
                        kotlin.jvm.internal.m.c(cVarA);
                        this.f2402H = c0348gL2.e(cVarA);
                    }
                }
            }
            this.f2397C = null;
            this.f2403I = null;
            this.f2398D = null;
            this.f2402H = C0348g.f2146c;
        } else {
            this.f2397C = null;
            this.f2403I = null;
            this.f2398D = null;
            this.f2402H = C0348g.f2146c;
        }
        S();
    }

    private final void S() {
        List list = this.f2413o;
        if (list == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f2413o).toString());
        }
        List list2 = this.f2414p;
        if (list2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f2414p).toString());
        }
        List list3 = this.f2399E;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).f()) {
                    if (this.f2397C == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f2403I == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f2398D == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (!(this.f2397C == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(this.f2403I == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(this.f2398D == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.m.b(this.f2402H, C0348g.f2146c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final M5.i A() {
        return this.f2410P;
    }

    public final HostnameVerifier B() {
        return this.f2401G;
    }

    public final List C() {
        return this.f2413o;
    }

    public final long E() {
        return this.f2409O;
    }

    public final List G() {
        return this.f2414p;
    }

    public a H() {
        return new a(this);
    }

    public H I(B request, I listener) {
        kotlin.jvm.internal.m.f(request, "request");
        kotlin.jvm.internal.m.f(listener, "listener");
        V5.d dVar = new V5.d(L5.e.f3140h, request, listener, new Random(), this.f2408N, null, this.f2409O);
        dVar.o(this);
        return dVar;
    }

    public final int J() {
        return this.f2408N;
    }

    public final List K() {
        return this.f2400F;
    }

    public final Proxy L() {
        return this.f2423y;
    }

    public final InterfaceC0343b M() {
        return this.f2395A;
    }

    public final ProxySelector N() {
        return this.f2424z;
    }

    public final int O() {
        return this.f2406L;
    }

    public final boolean P() {
        return this.f2416r;
    }

    public final SocketFactory Q() {
        return this.f2396B;
    }

    public final SSLSocketFactory R() {
        SSLSocketFactory sSLSocketFactory = this.f2397C;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int T() {
        return this.f2407M;
    }

    public final X509TrustManager U() {
        return this.f2398D;
    }

    @Override // H5.InterfaceC0346e.a
    public InterfaceC0346e a(B request) {
        kotlin.jvm.internal.m.f(request, "request");
        return new M5.e(this, request, false);
    }

    public final int b() {
        return this.f2404J;
    }

    public final n c() {
        return this.f2420v;
    }

    public Object clone() {
        return super.clone();
    }

    public final p d() {
        return this.f2411m;
    }

    public final InterfaceC0343b j() {
        return this.f2417s;
    }

    public final C0344c k() {
        return this.f2421w;
    }

    public final int l() {
        return this.f2404J;
    }

    public final U5.c m() {
        return this.f2403I;
    }

    public final C0348g n() {
        return this.f2402H;
    }

    public final int o() {
        return this.f2405K;
    }

    public final k p() {
        return this.f2412n;
    }

    public final List q() {
        return this.f2399E;
    }

    public final n r() {
        return this.f2420v;
    }

    public final p s() {
        return this.f2411m;
    }

    public final q u() {
        return this.f2422x;
    }

    public final r.c v() {
        return this.f2415q;
    }

    public final boolean w() {
        return this.f2418t;
    }

    public final boolean z() {
        return this.f2419u;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: A, reason: collision with root package name */
        private int f2425A;

        /* renamed from: B, reason: collision with root package name */
        private int f2426B;

        /* renamed from: C, reason: collision with root package name */
        private long f2427C;

        /* renamed from: D, reason: collision with root package name */
        private M5.i f2428D;

        /* renamed from: a, reason: collision with root package name */
        private p f2429a;

        /* renamed from: b, reason: collision with root package name */
        private k f2430b;

        /* renamed from: c, reason: collision with root package name */
        private final List f2431c;

        /* renamed from: d, reason: collision with root package name */
        private final List f2432d;

        /* renamed from: e, reason: collision with root package name */
        private r.c f2433e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f2434f;

        /* renamed from: g, reason: collision with root package name */
        private InterfaceC0343b f2435g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f2436h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f2437i;

        /* renamed from: j, reason: collision with root package name */
        private n f2438j;

        /* renamed from: k, reason: collision with root package name */
        private C0344c f2439k;

        /* renamed from: l, reason: collision with root package name */
        private q f2440l;

        /* renamed from: m, reason: collision with root package name */
        private Proxy f2441m;

        /* renamed from: n, reason: collision with root package name */
        private ProxySelector f2442n;

        /* renamed from: o, reason: collision with root package name */
        private InterfaceC0343b f2443o;

        /* renamed from: p, reason: collision with root package name */
        private SocketFactory f2444p;

        /* renamed from: q, reason: collision with root package name */
        private SSLSocketFactory f2445q;

        /* renamed from: r, reason: collision with root package name */
        private X509TrustManager f2446r;

        /* renamed from: s, reason: collision with root package name */
        private List f2447s;

        /* renamed from: t, reason: collision with root package name */
        private List f2448t;

        /* renamed from: u, reason: collision with root package name */
        private HostnameVerifier f2449u;

        /* renamed from: v, reason: collision with root package name */
        private C0348g f2450v;

        /* renamed from: w, reason: collision with root package name */
        private U5.c f2451w;

        /* renamed from: x, reason: collision with root package name */
        private int f2452x;

        /* renamed from: y, reason: collision with root package name */
        private int f2453y;

        /* renamed from: z, reason: collision with root package name */
        private int f2454z;

        public a() {
            this.f2429a = new p();
            this.f2430b = new k();
            this.f2431c = new ArrayList();
            this.f2432d = new ArrayList();
            this.f2433e = I5.c.e(r.f2330a);
            this.f2434f = true;
            InterfaceC0343b interfaceC0343b = InterfaceC0343b.f2087a;
            this.f2435g = interfaceC0343b;
            this.f2436h = true;
            this.f2437i = true;
            this.f2438j = n.f2318a;
            this.f2440l = q.f2328a;
            this.f2443o = interfaceC0343b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.m.e(socketFactory, "SocketFactory.getDefault()");
            this.f2444p = socketFactory;
            b bVar = z.f2394S;
            this.f2447s = bVar.a();
            this.f2448t = bVar.b();
            this.f2449u = U5.d.f4833a;
            this.f2450v = C0348g.f2146c;
            this.f2453y = 10000;
            this.f2454z = 10000;
            this.f2425A = 10000;
            this.f2427C = 1024L;
        }

        public final List A() {
            return this.f2448t;
        }

        public final Proxy B() {
            return this.f2441m;
        }

        public final InterfaceC0343b C() {
            return this.f2443o;
        }

        public final ProxySelector D() {
            return this.f2442n;
        }

        public final int E() {
            return this.f2454z;
        }

        public final boolean F() {
            return this.f2434f;
        }

        public final M5.i G() {
            return this.f2428D;
        }

        public final SocketFactory H() {
            return this.f2444p;
        }

        public final SSLSocketFactory I() {
            return this.f2445q;
        }

        public final int J() {
            return this.f2425A;
        }

        public final X509TrustManager K() {
            return this.f2446r;
        }

        public final a L(List protocols) {
            kotlin.jvm.internal.m.f(protocols, "protocols");
            List listH0 = AbstractC0390o.h0(protocols);
            A a6 = A.H2_PRIOR_KNOWLEDGE;
            if (!(listH0.contains(a6) || listH0.contains(A.HTTP_1_1))) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listH0).toString());
            }
            if (!(!listH0.contains(a6) || listH0.size() <= 1)) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listH0).toString());
            }
            if (listH0.contains(A.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listH0).toString());
            }
            if (listH0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            listH0.remove(A.SPDY_3);
            if (!kotlin.jvm.internal.m.b(listH0, this.f2448t)) {
                this.f2428D = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(listH0);
            kotlin.jvm.internal.m.e(listUnmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
            this.f2448t = listUnmodifiableList;
            return this;
        }

        public final a M(long j6, TimeUnit unit) {
            kotlin.jvm.internal.m.f(unit, "unit");
            this.f2454z = I5.c.h("timeout", j6, unit);
            return this;
        }

        public final a N(long j6, TimeUnit unit) {
            kotlin.jvm.internal.m.f(unit, "unit");
            this.f2425A = I5.c.h("timeout", j6, unit);
            return this;
        }

        public final a a(v interceptor) {
            kotlin.jvm.internal.m.f(interceptor, "interceptor");
            this.f2432d.add(interceptor);
            return this;
        }

        public final z b() {
            return new z(this);
        }

        public final a c(C0344c c0344c) {
            this.f2439k = c0344c;
            return this;
        }

        public final a d(long j6, TimeUnit unit) {
            kotlin.jvm.internal.m.f(unit, "unit");
            this.f2452x = I5.c.h("timeout", j6, unit);
            return this;
        }

        public final a e(long j6, TimeUnit unit) {
            kotlin.jvm.internal.m.f(unit, "unit");
            this.f2453y = I5.c.h("timeout", j6, unit);
            return this;
        }

        public final a f(n cookieJar) {
            kotlin.jvm.internal.m.f(cookieJar, "cookieJar");
            this.f2438j = cookieJar;
            return this;
        }

        public final a g(r eventListener) {
            kotlin.jvm.internal.m.f(eventListener, "eventListener");
            this.f2433e = I5.c.e(eventListener);
            return this;
        }

        public final InterfaceC0343b h() {
            return this.f2435g;
        }

        public final C0344c i() {
            return this.f2439k;
        }

        public final int j() {
            return this.f2452x;
        }

        public final U5.c k() {
            return this.f2451w;
        }

        public final C0348g l() {
            return this.f2450v;
        }

        public final int m() {
            return this.f2453y;
        }

        public final k n() {
            return this.f2430b;
        }

        public final List o() {
            return this.f2447s;
        }

        public final n p() {
            return this.f2438j;
        }

        public final p q() {
            return this.f2429a;
        }

        public final q r() {
            return this.f2440l;
        }

        public final r.c s() {
            return this.f2433e;
        }

        public final boolean t() {
            return this.f2436h;
        }

        public final boolean u() {
            return this.f2437i;
        }

        public final HostnameVerifier v() {
            return this.f2449u;
        }

        public final List w() {
            return this.f2431c;
        }

        public final long x() {
            return this.f2427C;
        }

        public final List y() {
            return this.f2432d;
        }

        public final int z() {
            return this.f2426B;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(z okHttpClient) {
            this();
            kotlin.jvm.internal.m.f(okHttpClient, "okHttpClient");
            this.f2429a = okHttpClient.s();
            this.f2430b = okHttpClient.p();
            AbstractC0390o.t(this.f2431c, okHttpClient.C());
            AbstractC0390o.t(this.f2432d, okHttpClient.G());
            this.f2433e = okHttpClient.v();
            this.f2434f = okHttpClient.P();
            this.f2435g = okHttpClient.j();
            this.f2436h = okHttpClient.w();
            this.f2437i = okHttpClient.z();
            this.f2438j = okHttpClient.r();
            this.f2439k = okHttpClient.k();
            this.f2440l = okHttpClient.u();
            this.f2441m = okHttpClient.L();
            this.f2442n = okHttpClient.N();
            this.f2443o = okHttpClient.M();
            this.f2444p = okHttpClient.Q();
            this.f2445q = okHttpClient.f2397C;
            this.f2446r = okHttpClient.U();
            this.f2447s = okHttpClient.q();
            this.f2448t = okHttpClient.K();
            this.f2449u = okHttpClient.B();
            this.f2450v = okHttpClient.n();
            this.f2451w = okHttpClient.m();
            this.f2452x = okHttpClient.l();
            this.f2453y = okHttpClient.o();
            this.f2454z = okHttpClient.O();
            this.f2425A = okHttpClient.T();
            this.f2426B = okHttpClient.J();
            this.f2427C = okHttpClient.E();
            this.f2428D = okHttpClient.A();
        }
    }

    public z() {
        this(new a());
    }
}
