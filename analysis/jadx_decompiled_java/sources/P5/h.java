package P5;

import H5.t;
import S4.v;
import W5.C;
import W5.C0430f;
import W5.C0432h;
import W5.E;
import W5.F;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import okhttp3.internal.http2.StreamResetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: o, reason: collision with root package name */
    public static final a f3823o = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private long f3824a;

    /* renamed from: b, reason: collision with root package name */
    private long f3825b;

    /* renamed from: c, reason: collision with root package name */
    private long f3826c;

    /* renamed from: d, reason: collision with root package name */
    private long f3827d;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f3828e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3829f;

    /* renamed from: g, reason: collision with root package name */
    private final c f3830g;

    /* renamed from: h, reason: collision with root package name */
    private final b f3831h;

    /* renamed from: i, reason: collision with root package name */
    private final d f3832i;

    /* renamed from: j, reason: collision with root package name */
    private final d f3833j;

    /* renamed from: k, reason: collision with root package name */
    private P5.a f3834k;

    /* renamed from: l, reason: collision with root package name */
    private IOException f3835l;

    /* renamed from: m, reason: collision with root package name */
    private final int f3836m;

    /* renamed from: n, reason: collision with root package name */
    private final e f3837n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class b implements C {

        /* renamed from: m, reason: collision with root package name */
        private final C0432h f3838m = new C0432h();

        /* renamed from: n, reason: collision with root package name */
        private t f3839n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f3840o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f3841p;

        public b(boolean z6) {
            this.f3841p = z6;
        }

        /* JADX WARN: Finally extract failed */
        private final void f(boolean z6) throws IOException {
            long jMin;
            boolean z7;
            synchronized (h.this) {
                try {
                    h.this.s().v();
                    while (h.this.r() >= h.this.q() && !this.f3841p && !this.f3840o && h.this.h() == null) {
                        try {
                            h.this.D();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    h.this.s().C();
                    h.this.c();
                    jMin = Math.min(h.this.q() - h.this.r(), this.f3838m.size());
                    h hVar = h.this;
                    hVar.B(hVar.r() + jMin);
                    z7 = z6 && jMin == this.f3838m.size() && h.this.h() == null;
                    v vVar = v.f4429a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            h.this.s().v();
            try {
                h.this.g().U0(h.this.j(), z7, this.f3838m, jMin);
            } finally {
                h.this.s().C();
            }
        }

        @Override // W5.C, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            h hVar = h.this;
            if (I5.c.f2532h && Thread.holdsLock(hVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                m.e(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(hVar);
                throw new AssertionError(sb.toString());
            }
            synchronized (h.this) {
                if (this.f3840o) {
                    return;
                }
                boolean z6 = h.this.h() == null;
                v vVar = v.f4429a;
                if (!h.this.o().f3841p) {
                    boolean z7 = this.f3838m.size() > 0;
                    if (this.f3839n != null) {
                        while (this.f3838m.size() > 0) {
                            f(false);
                        }
                        e eVarG = h.this.g();
                        int iJ = h.this.j();
                        t tVar = this.f3839n;
                        m.c(tVar);
                        eVarG.V0(iJ, z6, I5.c.L(tVar));
                    } else if (z7) {
                        while (this.f3838m.size() > 0) {
                            f(true);
                        }
                    } else if (z6) {
                        h.this.g().U0(h.this.j(), true, null, 0L);
                    }
                }
                synchronized (h.this) {
                    this.f3840o = true;
                    v vVar2 = v.f4429a;
                }
                h.this.g().flush();
                h.this.b();
            }
        }

        @Override // W5.C, java.io.Flushable
        public void flush() throws IOException {
            h hVar = h.this;
            if (I5.c.f2532h && Thread.holdsLock(hVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                m.e(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(hVar);
                throw new AssertionError(sb.toString());
            }
            synchronized (h.this) {
                h.this.c();
                v vVar = v.f4429a;
            }
            while (this.f3838m.size() > 0) {
                f(false);
                h.this.g().flush();
            }
        }

        public final boolean h() {
            return this.f3840o;
        }

        public final boolean i() {
            return this.f3841p;
        }

        @Override // W5.C
        public void r(C0432h source, long j6) throws IOException {
            m.f(source, "source");
            h hVar = h.this;
            if (!I5.c.f2532h || !Thread.holdsLock(hVar)) {
                this.f3838m.r(source, j6);
                while (this.f3838m.size() >= 16384) {
                    f(false);
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(hVar);
            throw new AssertionError(sb.toString());
        }

        @Override // W5.C
        public F timeout() {
            return h.this.s();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class c implements E {

        /* renamed from: m, reason: collision with root package name */
        private final C0432h f3843m = new C0432h();

        /* renamed from: n, reason: collision with root package name */
        private final C0432h f3844n = new C0432h();

        /* renamed from: o, reason: collision with root package name */
        private t f3845o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f3846p;

        /* renamed from: q, reason: collision with root package name */
        private final long f3847q;

        /* renamed from: r, reason: collision with root package name */
        private boolean f3848r;

        public c(long j6, boolean z6) {
            this.f3847q = j6;
            this.f3848r = z6;
        }

        private final void x(long j6) {
            h hVar = h.this;
            if (!I5.c.f2532h || !Thread.holdsLock(hVar)) {
                h.this.g().T0(j6);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(hVar);
            throw new AssertionError(sb.toString());
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            synchronized (h.this) {
                this.f3846p = true;
                size = this.f3844n.size();
                this.f3844n.k();
                h hVar = h.this;
                if (hVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                hVar.notifyAll();
                v vVar = v.f4429a;
            }
            if (size > 0) {
                x(size);
            }
            h.this.b();
        }

        public final boolean f() {
            return this.f3846p;
        }

        public final boolean h() {
            return this.f3848r;
        }

        public final void i(W5.j source, long j6) throws EOFException {
            boolean z6;
            boolean z7;
            long size;
            m.f(source, "source");
            h hVar = h.this;
            if (I5.c.f2532h && Thread.holdsLock(hVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                m.e(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(hVar);
                throw new AssertionError(sb.toString());
            }
            while (j6 > 0) {
                synchronized (h.this) {
                    z6 = this.f3848r;
                    z7 = this.f3844n.size() + j6 > this.f3847q;
                    v vVar = v.f4429a;
                }
                if (z7) {
                    source.skip(j6);
                    h.this.f(P5.a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z6) {
                    source.skip(j6);
                    return;
                }
                long j7 = source.read(this.f3843m, j6);
                if (j7 == -1) {
                    throw new EOFException();
                }
                j6 -= j7;
                synchronized (h.this) {
                    try {
                        if (this.f3846p) {
                            size = this.f3843m.size();
                            this.f3843m.k();
                        } else {
                            boolean z8 = this.f3844n.size() == 0;
                            this.f3844n.C(this.f3843m);
                            if (z8) {
                                h hVar2 = h.this;
                                if (hVar2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                hVar2.notifyAll();
                            }
                            size = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    x(size);
                }
            }
        }

        public final void k(boolean z6) {
            this.f3848r = z6;
        }

        /* JADX WARN: Finally extract failed */
        @Override // W5.E
        public long read(C0432h sink, long j6) throws IOException {
            IOException iOExceptionI;
            long j7;
            boolean z6;
            m.f(sink, "sink");
            long j8 = 0;
            if (!(j6 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            while (true) {
                synchronized (h.this) {
                    h.this.m().v();
                    try {
                        if (h.this.h() != null) {
                            iOExceptionI = h.this.i();
                            if (iOExceptionI == null) {
                                P5.a aVarH = h.this.h();
                                m.c(aVarH);
                                iOExceptionI = new StreamResetException(aVarH);
                            }
                        } else {
                            iOExceptionI = null;
                        }
                        if (this.f3846p) {
                            throw new IOException("stream closed");
                        }
                        if (this.f3844n.size() > j8) {
                            C0432h c0432h = this.f3844n;
                            j7 = c0432h.read(sink, Math.min(j6, c0432h.size()));
                            h hVar = h.this;
                            hVar.A(hVar.l() + j7);
                            long jL = h.this.l() - h.this.k();
                            if (iOExceptionI == null && jL >= h.this.g().y0().c() / 2) {
                                h.this.g().Z0(h.this.j(), jL);
                                h hVar2 = h.this;
                                hVar2.z(hVar2.l());
                            }
                        } else if (this.f3848r || iOExceptionI != null) {
                            j7 = -1;
                        } else {
                            h.this.D();
                            j7 = -1;
                            z6 = true;
                            h.this.m().C();
                            v vVar = v.f4429a;
                        }
                        z6 = false;
                        h.this.m().C();
                        v vVar2 = v.f4429a;
                    } catch (Throwable th) {
                        h.this.m().C();
                        throw th;
                    }
                }
                if (!z6) {
                    if (j7 != -1) {
                        x(j7);
                        return j7;
                    }
                    if (iOExceptionI == null) {
                        return -1L;
                    }
                    m.c(iOExceptionI);
                    throw iOExceptionI;
                }
                j8 = 0;
            }
        }

        public final void t(t tVar) {
            this.f3845o = tVar;
        }

        @Override // W5.E
        public F timeout() {
            return h.this.m();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class d extends C0430f {
        public d() {
        }

        @Override // W5.C0430f
        protected void B() {
            h.this.f(P5.a.CANCEL);
            h.this.g().N0();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // W5.C0430f
        protected IOException x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public h(int i6, e connection, boolean z6, boolean z7, t tVar) {
        m.f(connection, "connection");
        this.f3836m = i6;
        this.f3837n = connection;
        this.f3827d = connection.z0().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f3828e = arrayDeque;
        this.f3830g = new c(connection.y0().c(), z7);
        this.f3831h = new b(z6);
        this.f3832i = new d();
        this.f3833j = new d();
        if (tVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(tVar);
        }
    }

    private final boolean e(P5.a aVar, IOException iOException) {
        if (I5.c.f2532h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            if (this.f3834k != null) {
                return false;
            }
            if (this.f3830g.h() && this.f3831h.i()) {
                return false;
            }
            this.f3834k = aVar;
            this.f3835l = iOException;
            notifyAll();
            v vVar = v.f4429a;
            this.f3837n.M0(this.f3836m);
            return true;
        }
    }

    public final void A(long j6) {
        this.f3824a = j6;
    }

    public final void B(long j6) {
        this.f3826c = j6;
    }

    public final synchronized t C() {
        Object objRemoveFirst;
        this.f3832i.v();
        while (this.f3828e.isEmpty() && this.f3834k == null) {
            try {
                D();
            } catch (Throwable th) {
                this.f3832i.C();
                throw th;
            }
        }
        this.f3832i.C();
        if (this.f3828e.isEmpty()) {
            IOException iOException = this.f3835l;
            if (iOException != null) {
                throw iOException;
            }
            P5.a aVar = this.f3834k;
            m.c(aVar);
            throw new StreamResetException(aVar);
        }
        objRemoveFirst = this.f3828e.removeFirst();
        m.e(objRemoveFirst, "headersQueue.removeFirst()");
        return (t) objRemoveFirst;
    }

    public final void D() throws InterruptedException, InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final F E() {
        return this.f3833j;
    }

    public final void a(long j6) {
        this.f3827d += j6;
        if (j6 > 0) {
            notifyAll();
        }
    }

    public final void b() {
        boolean z6;
        boolean zU;
        if (I5.c.f2532h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            try {
                z6 = !this.f3830g.h() && this.f3830g.f() && (this.f3831h.i() || this.f3831h.h());
                zU = u();
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            d(P5.a.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.f3837n.M0(this.f3836m);
        }
    }

    public final void c() throws IOException {
        if (this.f3831h.h()) {
            throw new IOException("stream closed");
        }
        if (this.f3831h.i()) {
            throw new IOException("stream finished");
        }
        if (this.f3834k != null) {
            IOException iOException = this.f3835l;
            if (iOException != null) {
                throw iOException;
            }
            P5.a aVar = this.f3834k;
            m.c(aVar);
            throw new StreamResetException(aVar);
        }
    }

    public final void d(P5.a rstStatusCode, IOException iOException) {
        m.f(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, iOException)) {
            this.f3837n.X0(this.f3836m, rstStatusCode);
        }
    }

    public final void f(P5.a errorCode) {
        m.f(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.f3837n.Y0(this.f3836m, errorCode);
        }
    }

    public final e g() {
        return this.f3837n;
    }

    public final synchronized P5.a h() {
        return this.f3834k;
    }

    public final IOException i() {
        return this.f3835l;
    }

    public final int j() {
        return this.f3836m;
    }

    public final long k() {
        return this.f3825b;
    }

    public final long l() {
        return this.f3824a;
    }

    public final d m() {
        return this.f3832i;
    }

    public final C n() {
        synchronized (this) {
            try {
                if (!(this.f3829f || t())) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                v vVar = v.f4429a;
            } finally {
            }
        }
        return this.f3831h;
    }

    public final b o() {
        return this.f3831h;
    }

    public final c p() {
        return this.f3830g;
    }

    public final long q() {
        return this.f3827d;
    }

    public final long r() {
        return this.f3826c;
    }

    public final d s() {
        return this.f3833j;
    }

    public final boolean t() {
        return this.f3837n.j0() == ((this.f3836m & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.f3834k != null) {
                return false;
            }
            if (this.f3830g.h() || this.f3830g.f()) {
                if (this.f3831h.i() || this.f3831h.h()) {
                    if (this.f3829f) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final F v() {
        return this.f3832i;
    }

    public final void w(W5.j source, int i6) {
        m.f(source, "source");
        if (!I5.c.f2532h || !Thread.holdsLock(this)) {
            this.f3830g.i(source, i6);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        m.e(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final void x(t headers, boolean z6) {
        boolean zU;
        m.f(headers, "headers");
        if (I5.c.f2532h && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        synchronized (this) {
            try {
                if (this.f3829f && z6) {
                    this.f3830g.t(headers);
                } else {
                    this.f3829f = true;
                    this.f3828e.add(headers);
                }
                if (z6) {
                    this.f3830g.k(true);
                }
                zU = u();
                notifyAll();
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.f3837n.M0(this.f3836m);
    }

    public final synchronized void y(P5.a errorCode) {
        m.f(errorCode, "errorCode");
        if (this.f3834k == null) {
            this.f3834k = errorCode;
            notifyAll();
        }
    }

    public final void z(long j6) {
        this.f3825b = j6;
    }
}
