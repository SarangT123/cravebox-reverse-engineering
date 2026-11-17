package H5;

import H5.t;
import T4.AbstractC0390o;
import java.io.Closeable;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private C0345d f2031m;

    /* renamed from: n, reason: collision with root package name */
    private final B f2032n;

    /* renamed from: o, reason: collision with root package name */
    private final A f2033o;

    /* renamed from: p, reason: collision with root package name */
    private final String f2034p;

    /* renamed from: q, reason: collision with root package name */
    private final int f2035q;

    /* renamed from: r, reason: collision with root package name */
    private final s f2036r;

    /* renamed from: s, reason: collision with root package name */
    private final t f2037s;

    /* renamed from: t, reason: collision with root package name */
    private final E f2038t;

    /* renamed from: u, reason: collision with root package name */
    private final D f2039u;

    /* renamed from: v, reason: collision with root package name */
    private final D f2040v;

    /* renamed from: w, reason: collision with root package name */
    private final D f2041w;

    /* renamed from: x, reason: collision with root package name */
    private final long f2042x;

    /* renamed from: y, reason: collision with root package name */
    private final long f2043y;

    /* renamed from: z, reason: collision with root package name */
    private final M5.c f2044z;

    public D(B request, A protocol, String message, int i6, s sVar, t headers, E e6, D d6, D d7, D d8, long j6, long j7, M5.c cVar) {
        kotlin.jvm.internal.m.f(request, "request");
        kotlin.jvm.internal.m.f(protocol, "protocol");
        kotlin.jvm.internal.m.f(message, "message");
        kotlin.jvm.internal.m.f(headers, "headers");
        this.f2032n = request;
        this.f2033o = protocol;
        this.f2034p = message;
        this.f2035q = i6;
        this.f2036r = sVar;
        this.f2037s = headers;
        this.f2038t = e6;
        this.f2039u = d6;
        this.f2040v = d7;
        this.f2041w = d8;
        this.f2042x = j6;
        this.f2043y = j7;
        this.f2044z = cVar;
    }

    public static /* synthetic */ String W(D d6, String str, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = null;
        }
        return d6.V(str, str2);
    }

    public final List D() {
        String str;
        t tVar = this.f2037s;
        int i6 = this.f2035q;
        if (i6 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i6 != 407) {
                return AbstractC0390o.i();
            }
            str = "Proxy-Authenticate";
        }
        return N5.e.a(tVar, str);
    }

    public final int F() {
        return this.f2035q;
    }

    public final M5.c M() {
        return this.f2044z;
    }

    public final s R() {
        return this.f2036r;
    }

    public final String T(String str) {
        return W(this, str, null, 2, null);
    }

    public final String V(String name, String str) {
        kotlin.jvm.internal.m.f(name, "name");
        String strD = this.f2037s.d(name);
        return strD != null ? strD : str;
    }

    public final t Y() {
        return this.f2037s;
    }

    public final boolean Z() {
        int i6 = this.f2035q;
        return 200 <= i6 && 299 >= i6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        E e6 = this.f2038t;
        if (e6 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e6.close();
    }

    public final String e0() {
        return this.f2034p;
    }

    public final E f() {
        return this.f2038t;
    }

    public final D g0() {
        return this.f2039u;
    }

    public final int h() {
        return this.f2035q;
    }

    public final a h0() {
        return new a(this);
    }

    public final t i() {
        return this.f2037s;
    }

    public final D i0() {
        return this.f2041w;
    }

    public final A j0() {
        return this.f2033o;
    }

    public final B k() {
        return this.f2032n;
    }

    public final long n0() {
        return this.f2043y;
    }

    public final B p0() {
        return this.f2032n;
    }

    public final E t() {
        return this.f2038t;
    }

    public String toString() {
        return "Response{protocol=" + this.f2033o + ", code=" + this.f2035q + ", message=" + this.f2034p + ", url=" + this.f2032n.p() + '}';
    }

    public final long w0() {
        return this.f2042x;
    }

    public final C0345d x() {
        C0345d c0345d = this.f2031m;
        if (c0345d != null) {
            return c0345d;
        }
        C0345d c0345dB = C0345d.f2124p.b(this.f2037s);
        this.f2031m = c0345dB;
        return c0345dB;
    }

    public final D y() {
        return this.f2040v;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private B f2045a;

        /* renamed from: b, reason: collision with root package name */
        private A f2046b;

        /* renamed from: c, reason: collision with root package name */
        private int f2047c;

        /* renamed from: d, reason: collision with root package name */
        private String f2048d;

        /* renamed from: e, reason: collision with root package name */
        private s f2049e;

        /* renamed from: f, reason: collision with root package name */
        private t.a f2050f;

        /* renamed from: g, reason: collision with root package name */
        private E f2051g;

        /* renamed from: h, reason: collision with root package name */
        private D f2052h;

        /* renamed from: i, reason: collision with root package name */
        private D f2053i;

        /* renamed from: j, reason: collision with root package name */
        private D f2054j;

        /* renamed from: k, reason: collision with root package name */
        private long f2055k;

        /* renamed from: l, reason: collision with root package name */
        private long f2056l;

        /* renamed from: m, reason: collision with root package name */
        private M5.c f2057m;

        public a() {
            this.f2047c = -1;
            this.f2050f = new t.a();
        }

        private final void e(D d6) {
            if (d6 != null) {
                if (!(d6.t() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null");
                }
            }
        }

        private final void f(String str, D d6) {
            if (d6 != null) {
                if (!(d6.t() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(d6.g0() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(d6.y() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (d6.i0() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            this.f2050f.a(name, value);
            return this;
        }

        public a b(E e6) {
            this.f2051g = e6;
            return this;
        }

        public D c() {
            int i6 = this.f2047c;
            if (!(i6 >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f2047c).toString());
            }
            B b6 = this.f2045a;
            if (b6 == null) {
                throw new IllegalStateException("request == null");
            }
            A a6 = this.f2046b;
            if (a6 == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f2048d;
            if (str != null) {
                return new D(b6, a6, str, i6, this.f2049e, this.f2050f.e(), this.f2051g, this.f2052h, this.f2053i, this.f2054j, this.f2055k, this.f2056l, this.f2057m);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(D d6) {
            f("cacheResponse", d6);
            this.f2053i = d6;
            return this;
        }

        public a g(int i6) {
            this.f2047c = i6;
            return this;
        }

        public final int h() {
            return this.f2047c;
        }

        public a i(s sVar) {
            this.f2049e = sVar;
            return this;
        }

        public a j(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            this.f2050f.i(name, value);
            return this;
        }

        public a k(t headers) {
            kotlin.jvm.internal.m.f(headers, "headers");
            this.f2050f = headers.i();
            return this;
        }

        public final void l(M5.c deferredTrailers) {
            kotlin.jvm.internal.m.f(deferredTrailers, "deferredTrailers");
            this.f2057m = deferredTrailers;
        }

        public a m(String message) {
            kotlin.jvm.internal.m.f(message, "message");
            this.f2048d = message;
            return this;
        }

        public a n(D d6) {
            f("networkResponse", d6);
            this.f2052h = d6;
            return this;
        }

        public a o(D d6) {
            e(d6);
            this.f2054j = d6;
            return this;
        }

        public a p(A protocol) {
            kotlin.jvm.internal.m.f(protocol, "protocol");
            this.f2046b = protocol;
            return this;
        }

        public a q(long j6) {
            this.f2056l = j6;
            return this;
        }

        public a r(B request) {
            kotlin.jvm.internal.m.f(request, "request");
            this.f2045a = request;
            return this;
        }

        public a s(long j6) {
            this.f2055k = j6;
            return this;
        }

        public a(D response) {
            kotlin.jvm.internal.m.f(response, "response");
            this.f2047c = -1;
            this.f2045a = response.p0();
            this.f2046b = response.j0();
            this.f2047c = response.F();
            this.f2048d = response.e0();
            this.f2049e = response.R();
            this.f2050f = response.Y().i();
            this.f2051g = response.t();
            this.f2052h = response.g0();
            this.f2053i = response.y();
            this.f2054j = response.i0();
            this.f2055k = response.w0();
            this.f2056l = response.n0();
            this.f2057m = response.M();
        }
    }
}
