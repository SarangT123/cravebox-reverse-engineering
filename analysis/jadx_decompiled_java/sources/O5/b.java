package O5;

import H5.B;
import H5.D;
import H5.n;
import H5.t;
import H5.u;
import H5.z;
import N5.k;
import W5.C;
import W5.C0432h;
import W5.E;
import W5.F;
import W5.i;
import W5.j;
import W5.o;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements N5.d {

    /* renamed from: h, reason: collision with root package name */
    public static final d f3577h = new d(null);

    /* renamed from: a, reason: collision with root package name */
    private int f3578a;

    /* renamed from: b, reason: collision with root package name */
    private final O5.a f3579b;

    /* renamed from: c, reason: collision with root package name */
    private t f3580c;

    /* renamed from: d, reason: collision with root package name */
    private final z f3581d;

    /* renamed from: e, reason: collision with root package name */
    private final M5.f f3582e;

    /* renamed from: f, reason: collision with root package name */
    private final j f3583f;

    /* renamed from: g, reason: collision with root package name */
    private final i f3584g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private abstract class a implements E {

        /* renamed from: m, reason: collision with root package name */
        private final o f3585m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f3586n;

        public a() {
            this.f3585m = new o(b.this.f3583f.timeout());
        }

        protected final boolean f() {
            return this.f3586n;
        }

        public final void h() {
            if (b.this.f3578a == 6) {
                return;
            }
            if (b.this.f3578a == 5) {
                b.this.r(this.f3585m);
                b.this.f3578a = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f3578a);
            }
        }

        protected final void i(boolean z6) {
            this.f3586n = z6;
        }

        @Override // W5.E
        public long read(C0432h sink, long j6) throws IOException {
            m.f(sink, "sink");
            try {
                return b.this.f3583f.read(sink, j6);
            } catch (IOException e6) {
                b.this.g().z();
                h();
                throw e6;
            }
        }

        @Override // W5.E
        public F timeout() {
            return this.f3585m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: O5.b$b, reason: collision with other inner class name */
    private final class C0074b implements C {

        /* renamed from: m, reason: collision with root package name */
        private final o f3588m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f3589n;

        public C0074b() {
            this.f3588m = new o(b.this.f3584g.timeout());
        }

        @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f3589n) {
                return;
            }
            this.f3589n = true;
            b.this.f3584g.H("0\r\n\r\n");
            b.this.r(this.f3588m);
            b.this.f3578a = 3;
        }

        @Override // W5.C, java.io.Flushable
        public synchronized void flush() {
            if (this.f3589n) {
                return;
            }
            b.this.f3584g.flush();
        }

        @Override // W5.C
        public void r(C0432h source, long j6) {
            m.f(source, "source");
            if (this.f3589n) {
                throw new IllegalStateException("closed");
            }
            if (j6 == 0) {
                return;
            }
            b.this.f3584g.O(j6);
            b.this.f3584g.H("\r\n");
            b.this.f3584g.r(source, j6);
            b.this.f3584g.H("\r\n");
        }

        @Override // W5.C
        public F timeout() {
            return this.f3588m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class c extends a {

        /* renamed from: p, reason: collision with root package name */
        private long f3591p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f3592q;

        /* renamed from: r, reason: collision with root package name */
        private final u f3593r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ b f3594s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, u url) {
            super();
            m.f(url, "url");
            this.f3594s = bVar;
            this.f3593r = url;
            this.f3591p = -1L;
            this.f3592q = true;
        }

        private final void k() throws ProtocolException {
            if (this.f3591p != -1) {
                this.f3594s.f3583f.U();
            }
            try {
                this.f3591p = this.f3594s.f3583f.t0();
                String strU = this.f3594s.f3583f.U();
                if (strU == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = AbstractC1715h.J0(strU).toString();
                if (this.f3591p < 0 || (string.length() > 0 && !AbstractC1715h.H(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f3591p + string + '\"');
                }
                if (this.f3591p == 0) {
                    this.f3592q = false;
                    b bVar = this.f3594s;
                    bVar.f3580c = bVar.f3579b.a();
                    z zVar = this.f3594s.f3581d;
                    m.c(zVar);
                    n nVarR = zVar.r();
                    u uVar = this.f3593r;
                    t tVar = this.f3594s.f3580c;
                    m.c(tVar);
                    N5.e.f(nVarR, uVar, tVar);
                    h();
                }
            } catch (NumberFormatException e6) {
                throw new ProtocolException(e6.getMessage());
            }
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (f()) {
                return;
            }
            if (this.f3592q && !I5.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f3594s.g().z();
                h();
            }
            i(true);
        }

        @Override // O5.b.a, W5.E
        public long read(C0432h sink, long j6) throws IOException {
            m.f(sink, "sink");
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            if (f()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f3592q) {
                return -1L;
            }
            long j7 = this.f3591p;
            if (j7 == 0 || j7 == -1) {
                k();
                if (!this.f3592q) {
                    return -1L;
                }
            }
            long j8 = super.read(sink, Math.min(j6, this.f3591p));
            if (j8 != -1) {
                this.f3591p -= j8;
                return j8;
            }
            this.f3594s.g().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            h();
            throw protocolException;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class e extends a {

        /* renamed from: p, reason: collision with root package name */
        private long f3595p;

        public e(long j6) {
            super();
            this.f3595p = j6;
            if (j6 == 0) {
                h();
            }
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (f()) {
                return;
            }
            if (this.f3595p != 0 && !I5.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.g().z();
                h();
            }
            i(true);
        }

        @Override // O5.b.a, W5.E
        public long read(C0432h sink, long j6) throws IOException {
            m.f(sink, "sink");
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            if (f()) {
                throw new IllegalStateException("closed");
            }
            long j7 = this.f3595p;
            if (j7 == 0) {
                return -1L;
            }
            long j8 = super.read(sink, Math.min(j7, j6));
            if (j8 == -1) {
                b.this.g().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                h();
                throw protocolException;
            }
            long j9 = this.f3595p - j8;
            this.f3595p = j9;
            if (j9 == 0) {
                h();
            }
            return j8;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class f implements C {

        /* renamed from: m, reason: collision with root package name */
        private final o f3597m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f3598n;

        public f() {
            this.f3597m = new o(b.this.f3584g.timeout());
        }

        @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f3598n) {
                return;
            }
            this.f3598n = true;
            b.this.r(this.f3597m);
            b.this.f3578a = 3;
        }

        @Override // W5.C, java.io.Flushable
        public void flush() {
            if (this.f3598n) {
                return;
            }
            b.this.f3584g.flush();
        }

        @Override // W5.C
        public void r(C0432h source, long j6) {
            m.f(source, "source");
            if (this.f3598n) {
                throw new IllegalStateException("closed");
            }
            I5.c.i(source.size(), 0L, j6);
            b.this.f3584g.r(source, j6);
        }

        @Override // W5.C
        public F timeout() {
            return this.f3597m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class g extends a {

        /* renamed from: p, reason: collision with root package name */
        private boolean f3600p;

        public g() {
            super();
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (f()) {
                return;
            }
            if (!this.f3600p) {
                h();
            }
            i(true);
        }

        @Override // O5.b.a, W5.E
        public long read(C0432h sink, long j6) throws IOException {
            m.f(sink, "sink");
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            if (f()) {
                throw new IllegalStateException("closed");
            }
            if (this.f3600p) {
                return -1L;
            }
            long j7 = super.read(sink, j6);
            if (j7 != -1) {
                return j7;
            }
            this.f3600p = true;
            h();
            return -1L;
        }
    }

    public b(z zVar, M5.f connection, j source, i sink) {
        m.f(connection, "connection");
        m.f(source, "source");
        m.f(sink, "sink");
        this.f3581d = zVar;
        this.f3582e = connection;
        this.f3583f = source;
        this.f3584g = sink;
        this.f3579b = new O5.a(source);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(o oVar) {
        F fI = oVar.i();
        oVar.j(F.f5268e);
        fI.a();
        fI.b();
    }

    private final boolean s(B b6) {
        return AbstractC1715h.w("chunked", b6.h("Transfer-Encoding"), true);
    }

    private final boolean t(D d6) {
        return AbstractC1715h.w("chunked", D.W(d6, "Transfer-Encoding", null, 2, null), true);
    }

    private final C u() {
        if (this.f3578a == 1) {
            this.f3578a = 2;
            return new C0074b();
        }
        throw new IllegalStateException(("state: " + this.f3578a).toString());
    }

    private final E v(u uVar) {
        if (this.f3578a == 4) {
            this.f3578a = 5;
            return new c(this, uVar);
        }
        throw new IllegalStateException(("state: " + this.f3578a).toString());
    }

    private final E w(long j6) {
        if (this.f3578a == 4) {
            this.f3578a = 5;
            return new e(j6);
        }
        throw new IllegalStateException(("state: " + this.f3578a).toString());
    }

    private final C x() {
        if (this.f3578a == 1) {
            this.f3578a = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f3578a).toString());
    }

    private final E y() {
        if (this.f3578a == 4) {
            this.f3578a = 5;
            g().z();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f3578a).toString());
    }

    public final void A(t headers, String requestLine) {
        m.f(headers, "headers");
        m.f(requestLine, "requestLine");
        if (!(this.f3578a == 0)) {
            throw new IllegalStateException(("state: " + this.f3578a).toString());
        }
        this.f3584g.H(requestLine).H("\r\n");
        int size = headers.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.f3584g.H(headers.e(i6)).H(": ").H(headers.l(i6)).H("\r\n");
        }
        this.f3584g.H("\r\n");
        this.f3578a = 1;
    }

    @Override // N5.d
    public void a(B request) {
        m.f(request, "request");
        N5.i iVar = N5.i.f3456a;
        Proxy.Type type = g().A().b().type();
        m.e(type, "connection.route().proxy.type()");
        A(request.i(), iVar.a(request, type));
    }

    @Override // N5.d
    public void b() {
        this.f3584g.flush();
    }

    @Override // N5.d
    public long c(D response) {
        m.f(response, "response");
        if (!N5.e.b(response)) {
            return 0L;
        }
        if (t(response)) {
            return -1L;
        }
        return I5.c.s(response);
    }

    @Override // N5.d
    public void cancel() {
        g().d();
    }

    @Override // N5.d
    public C d(B request, long j6) throws ProtocolException {
        m.f(request, "request");
        if (request.e() != null && request.e().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(request)) {
            return u();
        }
        if (j6 != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // N5.d
    public E e(D response) {
        m.f(response, "response");
        if (!N5.e.b(response)) {
            return w(0L);
        }
        if (t(response)) {
            return v(response.p0().p());
        }
        long jS = I5.c.s(response);
        return jS != -1 ? w(jS) : y();
    }

    @Override // N5.d
    public D.a f(boolean z6) {
        int i6 = this.f3578a;
        boolean z7 = true;
        if (i6 != 1 && i6 != 3) {
            z7 = false;
        }
        if (!z7) {
            throw new IllegalStateException(("state: " + this.f3578a).toString());
        }
        try {
            k kVarA = k.f3459d.a(this.f3579b.b());
            D.a aVarK = new D.a().p(kVarA.f3460a).g(kVarA.f3461b).m(kVarA.f3462c).k(this.f3579b.a());
            if (z6 && kVarA.f3461b == 100) {
                return null;
            }
            if (kVarA.f3461b == 100) {
                this.f3578a = 3;
                return aVarK;
            }
            this.f3578a = 4;
            return aVarK;
        } catch (EOFException e6) {
            throw new IOException("unexpected end of stream on " + g().A().a().l().n(), e6);
        }
    }

    @Override // N5.d
    public M5.f g() {
        return this.f3582e;
    }

    @Override // N5.d
    public void h() {
        this.f3584g.flush();
    }

    public final void z(D response) {
        m.f(response, "response");
        long jS = I5.c.s(response);
        if (jS == -1) {
            return;
        }
        E eW = w(jS);
        I5.c.J(eW, ViewDefaults.NUMBER_OF_LINES, TimeUnit.MILLISECONDS);
        eW.close();
    }
}
