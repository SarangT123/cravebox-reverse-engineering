package H5;

import T4.AbstractC0390o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    private static final C0350i[] f2280e;

    /* renamed from: f, reason: collision with root package name */
    private static final C0350i[] f2281f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f2282g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f2283h;

    /* renamed from: i, reason: collision with root package name */
    public static final l f2284i;

    /* renamed from: j, reason: collision with root package name */
    public static final l f2285j;

    /* renamed from: k, reason: collision with root package name */
    public static final b f2286k = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2287a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2288b;

    /* renamed from: c, reason: collision with root package name */
    private final String[] f2289c;

    /* renamed from: d, reason: collision with root package name */
    private final String[] f2290d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f2291a;

        /* renamed from: b, reason: collision with root package name */
        private String[] f2292b;

        /* renamed from: c, reason: collision with root package name */
        private String[] f2293c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2294d;

        public a(boolean z6) {
            this.f2291a = z6;
        }

        public final l a() {
            return new l(this.f2291a, this.f2294d, this.f2292b, this.f2293c);
        }

        public final a b(C0350i... cipherSuites) {
            kotlin.jvm.internal.m.f(cipherSuites, "cipherSuites");
            if (!this.f2291a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (C0350i c0350i : cipherSuites) {
                arrayList.add(c0350i.c());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            return c((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a c(String... cipherSuites) throws CloneNotSupportedException {
            kotlin.jvm.internal.m.f(cipherSuites, "cipherSuites");
            if (!this.f2291a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            Object objClone = cipherSuites.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f2292b = (String[]) objClone;
            return this;
        }

        public final a d(boolean z6) {
            if (!this.f2291a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f2294d = z6;
            return this;
        }

        public final a e(G... tlsVersions) {
            kotlin.jvm.internal.m.f(tlsVersions, "tlsVersions");
            if (!this.f2291a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (G g6 : tlsVersions) {
                arrayList.add(g6.e());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            return f((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        public final a f(String... tlsVersions) throws CloneNotSupportedException {
            kotlin.jvm.internal.m.f(tlsVersions, "tlsVersions");
            if (!this.f2291a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            Object objClone = tlsVersions.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            this.f2293c = (String[]) objClone;
            return this;
        }

        public a(l connectionSpec) {
            kotlin.jvm.internal.m.f(connectionSpec, "connectionSpec");
            this.f2291a = connectionSpec.f();
            this.f2292b = connectionSpec.f2289c;
            this.f2293c = connectionSpec.f2290d;
            this.f2294d = connectionSpec.h();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0350i c0350i = C0350i.f2248n1;
        C0350i c0350i2 = C0350i.f2251o1;
        C0350i c0350i3 = C0350i.f2254p1;
        C0350i c0350i4 = C0350i.f2207Z0;
        C0350i c0350i5 = C0350i.f2218d1;
        C0350i c0350i6 = C0350i.f2209a1;
        C0350i c0350i7 = C0350i.f2221e1;
        C0350i c0350i8 = C0350i.f2239k1;
        C0350i c0350i9 = C0350i.f2236j1;
        C0350i[] c0350iArr = {c0350i, c0350i2, c0350i3, c0350i4, c0350i5, c0350i6, c0350i7, c0350i8, c0350i9};
        f2280e = c0350iArr;
        C0350i[] c0350iArr2 = {c0350i, c0350i2, c0350i3, c0350i4, c0350i5, c0350i6, c0350i7, c0350i8, c0350i9, C0350i.f2177K0, C0350i.f2179L0, C0350i.f2232i0, C0350i.f2235j0, C0350i.f2168G, C0350i.f2176K, C0350i.f2237k};
        f2281f = c0350iArr2;
        a aVarB = new a(true).b((C0350i[]) Arrays.copyOf(c0350iArr, c0350iArr.length));
        G g6 = G.TLS_1_3;
        G g7 = G.TLS_1_2;
        f2282g = aVarB.e(g6, g7).d(true).a();
        f2283h = new a(true).b((C0350i[]) Arrays.copyOf(c0350iArr2, c0350iArr2.length)).e(g6, g7).d(true).a();
        f2284i = new a(true).b((C0350i[]) Arrays.copyOf(c0350iArr2, c0350iArr2.length)).e(g6, g7, G.TLS_1_1, G.TLS_1_0).d(true).a();
        f2285j = new a(false).a();
    }

    public l(boolean z6, boolean z7, String[] strArr, String[] strArr2) {
        this.f2287a = z6;
        this.f2288b = z7;
        this.f2289c = strArr;
        this.f2290d = strArr2;
    }

    private final l g(SSLSocket sSLSocket, boolean z6) throws CloneNotSupportedException {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f2289c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            kotlin.jvm.internal.m.e(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = I5.c.B(enabledCipherSuites, this.f2289c, C0350i.f2263s1.c());
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f2290d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            kotlin.jvm.internal.m.e(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = I5.c.B(enabledProtocols, this.f2290d, W4.a.b());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        kotlin.jvm.internal.m.e(supportedCipherSuites, "supportedCipherSuites");
        int iU = I5.c.u(supportedCipherSuites, "TLS_FALLBACK_SCSV", C0350i.f2263s1.c());
        if (z6 && iU != -1) {
            kotlin.jvm.internal.m.e(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iU];
            kotlin.jvm.internal.m.e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = I5.c.l(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        kotlin.jvm.internal.m.e(cipherSuitesIntersection, "cipherSuitesIntersection");
        a aVarC = aVar.c((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        kotlin.jvm.internal.m.e(tlsVersionsIntersection, "tlsVersionsIntersection");
        return aVarC.f((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length)).a();
    }

    public final void c(SSLSocket sslSocket, boolean z6) throws CloneNotSupportedException {
        kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
        l lVarG = g(sslSocket, z6);
        if (lVarG.i() != null) {
            sslSocket.setEnabledProtocols(lVarG.f2290d);
        }
        if (lVarG.d() != null) {
            sslSocket.setEnabledCipherSuites(lVarG.f2289c);
        }
    }

    public final List d() {
        String[] strArr = this.f2289c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C0350i.f2263s1.b(str));
        }
        return AbstractC0390o.f0(arrayList);
    }

    public final boolean e(SSLSocket socket) {
        kotlin.jvm.internal.m.f(socket, "socket");
        if (!this.f2287a) {
            return false;
        }
        String[] strArr = this.f2290d;
        if (strArr != null && !I5.c.r(strArr, socket.getEnabledProtocols(), W4.a.b())) {
            return false;
        }
        String[] strArr2 = this.f2289c;
        return strArr2 == null || I5.c.r(strArr2, socket.getEnabledCipherSuites(), C0350i.f2263s1.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z6 = this.f2287a;
        l lVar = (l) obj;
        if (z6 != lVar.f2287a) {
            return false;
        }
        return !z6 || (Arrays.equals(this.f2289c, lVar.f2289c) && Arrays.equals(this.f2290d, lVar.f2290d) && this.f2288b == lVar.f2288b);
    }

    public final boolean f() {
        return this.f2287a;
    }

    public final boolean h() {
        return this.f2288b;
    }

    public int hashCode() {
        if (!this.f2287a) {
            return 17;
        }
        String[] strArr = this.f2289c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f2290d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f2288b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.f2290d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(G.f2074t.a(str));
        }
        return AbstractC0390o.f0(arrayList);
    }

    public String toString() {
        if (!this.f2287a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(d(), "[all enabled]") + ", tlsVersions=" + Objects.toString(i(), "[all enabled]") + ", supportsTlsExtensions=" + this.f2288b + ')';
    }
}
