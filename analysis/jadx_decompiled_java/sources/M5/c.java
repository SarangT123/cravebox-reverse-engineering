package M5;

import H5.B;
import H5.D;
import H5.r;
import V5.d;
import W5.C;
import W5.C0432h;
import W5.E;
import W5.m;
import W5.n;
import W5.s;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3250a;

    /* renamed from: b, reason: collision with root package name */
    private final f f3251b;

    /* renamed from: c, reason: collision with root package name */
    private final e f3252c;

    /* renamed from: d, reason: collision with root package name */
    private final r f3253d;

    /* renamed from: e, reason: collision with root package name */
    private final d f3254e;

    /* renamed from: f, reason: collision with root package name */
    private final N5.d f3255f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class a extends m {

        /* renamed from: n, reason: collision with root package name */
        private boolean f3256n;

        /* renamed from: o, reason: collision with root package name */
        private long f3257o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f3258p;

        /* renamed from: q, reason: collision with root package name */
        private final long f3259q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ c f3260r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, C delegate, long j6) {
            super(delegate);
            kotlin.jvm.internal.m.f(delegate, "delegate");
            this.f3260r = cVar;
            this.f3259q = j6;
        }

        private final IOException f(IOException iOException) {
            if (this.f3256n) {
                return iOException;
            }
            this.f3256n = true;
            return this.f3260r.a(this.f3257o, false, true, iOException);
        }

        @Override // W5.m, W5.C, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f3258p) {
                return;
            }
            this.f3258p = true;
            long j6 = this.f3259q;
            if (j6 != -1 && this.f3257o != j6) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                f(null);
            } catch (IOException e6) {
                throw f(e6);
            }
        }

        @Override // W5.m, W5.C, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e6) {
                throw f(e6);
            }
        }

        @Override // W5.m, W5.C
        public void r(C0432h source, long j6) throws IOException {
            kotlin.jvm.internal.m.f(source, "source");
            if (this.f3258p) {
                throw new IllegalStateException("closed");
            }
            long j7 = this.f3259q;
            if (j7 == -1 || this.f3257o + j6 <= j7) {
                try {
                    super.r(source, j6);
                    this.f3257o += j6;
                    return;
                } catch (IOException e6) {
                    throw f(e6);
                }
            }
            throw new ProtocolException("expected " + this.f3259q + " bytes but received " + (this.f3257o + j6));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class b extends n {

        /* renamed from: m, reason: collision with root package name */
        private long f3261m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f3262n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f3263o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f3264p;

        /* renamed from: q, reason: collision with root package name */
        private final long f3265q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ c f3266r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, E delegate, long j6) {
            super(delegate);
            kotlin.jvm.internal.m.f(delegate, "delegate");
            this.f3266r = cVar;
            this.f3265q = j6;
            this.f3262n = true;
            if (j6 == 0) {
                f(null);
            }
        }

        @Override // W5.n, W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f3264p) {
                return;
            }
            this.f3264p = true;
            try {
                super.close();
                f(null);
            } catch (IOException e6) {
                throw f(e6);
            }
        }

        public final IOException f(IOException iOException) {
            if (this.f3263o) {
                return iOException;
            }
            this.f3263o = true;
            if (iOException == null && this.f3262n) {
                this.f3262n = false;
                this.f3266r.i().w(this.f3266r.g());
            }
            return this.f3266r.a(this.f3261m, true, false, iOException);
        }

        @Override // W5.n, W5.E
        public long read(C0432h sink, long j6) throws IOException {
            kotlin.jvm.internal.m.f(sink, "sink");
            if (this.f3264p) {
                throw new IllegalStateException("closed");
            }
            try {
                long j7 = delegate().read(sink, j6);
                if (this.f3262n) {
                    this.f3262n = false;
                    this.f3266r.i().w(this.f3266r.g());
                }
                if (j7 == -1) {
                    f(null);
                    return -1L;
                }
                long j8 = this.f3261m + j7;
                long j9 = this.f3265q;
                if (j9 != -1 && j8 > j9) {
                    throw new ProtocolException("expected " + this.f3265q + " bytes but received " + j8);
                }
                this.f3261m = j8;
                if (j8 == j9) {
                    f(null);
                }
                return j7;
            } catch (IOException e6) {
                throw f(e6);
            }
        }
    }

    public c(e call, r eventListener, d finder, N5.d codec) {
        kotlin.jvm.internal.m.f(call, "call");
        kotlin.jvm.internal.m.f(eventListener, "eventListener");
        kotlin.jvm.internal.m.f(finder, "finder");
        kotlin.jvm.internal.m.f(codec, "codec");
        this.f3252c = call;
        this.f3253d = eventListener;
        this.f3254e = finder;
        this.f3255f = codec;
        this.f3251b = codec.g();
    }

    private final void t(IOException iOException) {
        this.f3254e.h(iOException);
        this.f3255f.g().H(this.f3252c, iOException);
    }

    public final IOException a(long j6, boolean z6, boolean z7, IOException iOException) {
        if (iOException != null) {
            t(iOException);
        }
        if (z7) {
            if (iOException != null) {
                this.f3253d.s(this.f3252c, iOException);
            } else {
                this.f3253d.q(this.f3252c, j6);
            }
        }
        if (z6) {
            if (iOException != null) {
                this.f3253d.x(this.f3252c, iOException);
            } else {
                this.f3253d.v(this.f3252c, j6);
            }
        }
        return this.f3252c.u(this, z7, z6, iOException);
    }

    public final void b() {
        this.f3255f.cancel();
    }

    public final C c(B request, boolean z6) {
        kotlin.jvm.internal.m.f(request, "request");
        this.f3250a = z6;
        H5.C cE = request.e();
        kotlin.jvm.internal.m.c(cE);
        long jContentLength = cE.contentLength();
        this.f3253d.r(this.f3252c);
        return new a(this, this.f3255f.d(request, jContentLength), jContentLength);
    }

    public final void d() {
        this.f3255f.cancel();
        this.f3252c.u(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f3255f.b();
        } catch (IOException e6) {
            this.f3253d.s(this.f3252c, e6);
            t(e6);
            throw e6;
        }
    }

    public final void f() throws IOException {
        try {
            this.f3255f.h();
        } catch (IOException e6) {
            this.f3253d.s(this.f3252c, e6);
            t(e6);
            throw e6;
        }
    }

    public final e g() {
        return this.f3252c;
    }

    public final f h() {
        return this.f3251b;
    }

    public final r i() {
        return this.f3253d;
    }

    public final d j() {
        return this.f3254e;
    }

    public final boolean k() {
        return !kotlin.jvm.internal.m.b(this.f3254e.d().l().h(), this.f3251b.A().a().l().h());
    }

    public final boolean l() {
        return this.f3250a;
    }

    public final d.AbstractC0102d m() {
        this.f3252c.C();
        return this.f3255f.g().x(this);
    }

    public final void n() {
        this.f3255f.g().z();
    }

    public final void o() {
        this.f3252c.u(this, true, false, null);
    }

    public final H5.E p(D response) throws IOException {
        kotlin.jvm.internal.m.f(response, "response");
        try {
            String strW = D.W(response, "Content-Type", null, 2, null);
            long jC = this.f3255f.c(response);
            return new N5.h(strW, jC, s.d(new b(this, this.f3255f.e(response), jC)));
        } catch (IOException e6) {
            this.f3253d.x(this.f3252c, e6);
            t(e6);
            throw e6;
        }
    }

    public final D.a q(boolean z6) throws IOException {
        try {
            D.a aVarF = this.f3255f.f(z6);
            if (aVarF == null) {
                return aVarF;
            }
            aVarF.l(this);
            return aVarF;
        } catch (IOException e6) {
            this.f3253d.x(this.f3252c, e6);
            t(e6);
            throw e6;
        }
    }

    public final void r(D response) {
        kotlin.jvm.internal.m.f(response, "response");
        this.f3253d.y(this.f3252c, response);
    }

    public final void s() {
        this.f3253d.z(this.f3252c);
    }

    public final void u() {
        a(-1L, true, true, null);
    }

    public final void v(B request) throws IOException {
        kotlin.jvm.internal.m.f(request, "request");
        try {
            this.f3253d.u(this.f3252c);
            this.f3255f.a(request);
            this.f3253d.t(this.f3252c, request);
        } catch (IOException e6) {
            this.f3253d.s(this.f3252c, e6);
            t(e6);
            throw e6;
        }
    }
}
