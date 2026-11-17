package M5;

import H5.B;
import H5.C0342a;
import H5.C0348g;
import H5.D;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import H5.p;
import H5.r;
import H5.u;
import H5.z;
import S4.v;
import T4.AbstractC0390o;
import W5.C0430f;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements InterfaceC0346e {

    /* renamed from: A, reason: collision with root package name */
    private volatile f f3277A;

    /* renamed from: B, reason: collision with root package name */
    private final z f3278B;

    /* renamed from: C, reason: collision with root package name */
    private final B f3279C;

    /* renamed from: D, reason: collision with root package name */
    private final boolean f3280D;

    /* renamed from: m, reason: collision with root package name */
    private final h f3281m;

    /* renamed from: n, reason: collision with root package name */
    private final r f3282n;

    /* renamed from: o, reason: collision with root package name */
    private final c f3283o;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicBoolean f3284p;

    /* renamed from: q, reason: collision with root package name */
    private Object f3285q;

    /* renamed from: r, reason: collision with root package name */
    private d f3286r;

    /* renamed from: s, reason: collision with root package name */
    private f f3287s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3288t;

    /* renamed from: u, reason: collision with root package name */
    private M5.c f3289u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f3290v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f3291w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f3292x;

    /* renamed from: y, reason: collision with root package name */
    private volatile boolean f3293y;

    /* renamed from: z, reason: collision with root package name */
    private volatile M5.c f3294z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private volatile AtomicInteger f3295m;

        /* renamed from: n, reason: collision with root package name */
        private final InterfaceC0347f f3296n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ e f3297o;

        public a(e eVar, InterfaceC0347f responseCallback) {
            m.f(responseCallback, "responseCallback");
            this.f3297o = eVar;
            this.f3296n = responseCallback;
            this.f3295m = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            m.f(executorService, "executorService");
            p pVarS = this.f3297o.l().s();
            if (I5.c.f2532h && Thread.holdsLock(pVarS)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                m.e(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(pVarS);
                throw new AssertionError(sb.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e6) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e6);
                    this.f3297o.v(interruptedIOException);
                    this.f3296n.onFailure(this.f3297o, interruptedIOException);
                    this.f3297o.l().s().g(this);
                }
            } catch (Throwable th) {
                this.f3297o.l().s().g(this);
                throw th;
            }
        }

        public final e b() {
            return this.f3297o;
        }

        public final AtomicInteger c() {
            return this.f3295m;
        }

        public final String d() {
            return this.f3297o.q().p().h();
        }

        public final void e(a other) {
            m.f(other, "other");
            this.f3295m = other.f3295m;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z6;
            Throwable th;
            IOException e6;
            z zVarL;
            String str = "OkHttp " + this.f3297o.w();
            Thread currentThread = Thread.currentThread();
            m.e(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName(str);
            try {
                this.f3297o.f3283o.v();
                try {
                    try {
                        z6 = true;
                        try {
                            this.f3296n.onResponse(this.f3297o, this.f3297o.r());
                            zVarL = this.f3297o.l();
                        } catch (IOException e7) {
                            e6 = e7;
                            if (z6) {
                                R5.j.f4344c.g().k("Callback failure for " + this.f3297o.G(), 4, e6);
                            } else {
                                this.f3296n.onFailure(this.f3297o, e6);
                            }
                            zVarL = this.f3297o.l();
                            zVarL.s().g(this);
                        } catch (Throwable th2) {
                            th = th2;
                            this.f3297o.cancel();
                            if (!z6) {
                                IOException iOException = new IOException("canceled due to " + th);
                                S4.a.a(iOException, th);
                                this.f3296n.onFailure(this.f3297o, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        this.f3297o.l().s().g(this);
                        throw th3;
                    }
                } catch (IOException e8) {
                    z6 = false;
                    e6 = e8;
                } catch (Throwable th4) {
                    z6 = false;
                    th = th4;
                }
                zVarL.s().g(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends WeakReference {

        /* renamed from: a, reason: collision with root package name */
        private final Object f3298a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            m.f(referent, "referent");
            this.f3298a = obj;
        }

        public final Object a() {
            return this.f3298a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends C0430f {
        c() {
        }

        @Override // W5.C0430f
        protected void B() {
            e.this.cancel();
        }
    }

    public e(z client, B originalRequest, boolean z6) {
        m.f(client, "client");
        m.f(originalRequest, "originalRequest");
        this.f3278B = client;
        this.f3279C = originalRequest;
        this.f3280D = z6;
        this.f3281m = client.p().a();
        this.f3282n = client.v().a(this);
        c cVar = new c();
        cVar.g(client.l(), TimeUnit.MILLISECONDS);
        v vVar = v.f4429a;
        this.f3283o = cVar;
        this.f3284p = new AtomicBoolean();
        this.f3292x = true;
    }

    private final IOException E(IOException iOException) {
        if (this.f3288t || !this.f3283o.w()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String G() {
        StringBuilder sb = new StringBuilder();
        sb.append(t() ? "canceled " : PointerEventHelper.POINTER_TYPE_UNKNOWN);
        sb.append(this.f3280D ? "web socket" : "call");
        sb.append(" to ");
        sb.append(w());
        return sb.toString();
    }

    private final IOException d(IOException iOException) throws IOException {
        Socket socketZ;
        boolean z6 = I5.c.f2532h;
        if (z6 && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        f fVar = this.f3287s;
        if (fVar != null) {
            if (z6 && Thread.holdsLock(fVar)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread2 = Thread.currentThread();
                m.e(threadCurrentThread2, "Thread.currentThread()");
                sb2.append(threadCurrentThread2.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(fVar);
                throw new AssertionError(sb2.toString());
            }
            synchronized (fVar) {
                socketZ = z();
            }
            if (this.f3287s == null) {
                if (socketZ != null) {
                    I5.c.k(socketZ);
                }
                this.f3282n.l(this, fVar);
            } else {
                if (!(socketZ == null)) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
        IOException iOExceptionE = E(iOException);
        if (iOException == null) {
            this.f3282n.d(this);
            return iOExceptionE;
        }
        r rVar = this.f3282n;
        m.c(iOExceptionE);
        rVar.e(this, iOExceptionE);
        return iOExceptionE;
    }

    private final void e() {
        this.f3285q = R5.j.f4344c.g().i("response.body().close()");
        this.f3282n.f(this);
    }

    private final C0342a h(u uVar) {
        SSLSocketFactory sSLSocketFactoryR;
        HostnameVerifier hostnameVerifierB;
        C0348g c0348gN;
        if (uVar.i()) {
            sSLSocketFactoryR = this.f3278B.R();
            hostnameVerifierB = this.f3278B.B();
            c0348gN = this.f3278B.n();
        } else {
            sSLSocketFactoryR = null;
            hostnameVerifierB = null;
            c0348gN = null;
        }
        return new C0342a(uVar.h(), uVar.l(), this.f3278B.u(), this.f3278B.Q(), sSLSocketFactoryR, hostnameVerifierB, c0348gN, this.f3278B.M(), this.f3278B.L(), this.f3278B.K(), this.f3278B.q(), this.f3278B.N());
    }

    public final boolean A() {
        d dVar = this.f3286r;
        m.c(dVar);
        return dVar.e();
    }

    public final void B(f fVar) {
        this.f3277A = fVar;
    }

    public final void C() {
        if (this.f3288t) {
            throw new IllegalStateException("Check failed.");
        }
        this.f3288t = true;
        this.f3283o.w();
    }

    public final void c(f connection) {
        m.f(connection, "connection");
        if (!I5.c.f2532h || Thread.holdsLock(connection)) {
            if (!(this.f3287s == null)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f3287s = connection;
            connection.n().add(new b(this, this.f3285q));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        m.e(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(connection);
        throw new AssertionError(sb.toString());
    }

    @Override // H5.InterfaceC0346e
    public void cancel() {
        if (this.f3293y) {
            return;
        }
        this.f3293y = true;
        M5.c cVar = this.f3294z;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.f3277A;
        if (fVar != null) {
            fVar.d();
        }
        this.f3282n.g(this);
    }

    @Override // H5.InterfaceC0346e
    public D execute() {
        if (!this.f3284p.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f3283o.v();
        e();
        try {
            this.f3278B.s().c(this);
            return r();
        } finally {
            this.f3278B.s().h(this);
        }
    }

    @Override // H5.InterfaceC0346e
    public B f() {
        return this.f3279C;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f3278B, this.f3279C, this.f3280D);
    }

    @Override // H5.InterfaceC0346e
    public void i(InterfaceC0347f responseCallback) {
        m.f(responseCallback, "responseCallback");
        if (!this.f3284p.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        e();
        this.f3278B.s().b(new a(this, responseCallback));
    }

    public final void j(B request, boolean z6) {
        m.f(request, "request");
        if (!(this.f3289u == null)) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f3291w) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f3290v) {
                throw new IllegalStateException("Check failed.");
            }
            v vVar = v.f4429a;
        }
        if (z6) {
            this.f3286r = new d(this.f3281m, h(request.p()), this, this.f3282n);
        }
    }

    public final void k(boolean z6) {
        M5.c cVar;
        synchronized (this) {
            if (!this.f3292x) {
                throw new IllegalStateException("released");
            }
            v vVar = v.f4429a;
        }
        if (z6 && (cVar = this.f3294z) != null) {
            cVar.d();
        }
        this.f3289u = null;
    }

    public final z l() {
        return this.f3278B;
    }

    public final f m() {
        return this.f3287s;
    }

    public final r n() {
        return this.f3282n;
    }

    public final boolean o() {
        return this.f3280D;
    }

    public final M5.c p() {
        return this.f3289u;
    }

    public final B q() {
        return this.f3279C;
    }

    public final D r() {
        ArrayList arrayList = new ArrayList();
        AbstractC0390o.t(arrayList, this.f3278B.C());
        arrayList.add(new N5.j(this.f3278B));
        arrayList.add(new N5.a(this.f3278B.r()));
        arrayList.add(new K5.a(this.f3278B.k()));
        arrayList.add(M5.a.f3245a);
        if (!this.f3280D) {
            AbstractC0390o.t(arrayList, this.f3278B.G());
        }
        arrayList.add(new N5.b(this.f3280D));
        try {
            try {
                D dA = new N5.g(this, arrayList, 0, null, this.f3279C, this.f3278B.o(), this.f3278B.O(), this.f3278B.T()).a(this.f3279C);
                if (t()) {
                    I5.c.j(dA);
                    throw new IOException("Canceled");
                }
                v(null);
                return dA;
            } catch (IOException e6) {
                IOException iOExceptionV = v(e6);
                if (iOExceptionV == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionV;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                v(null);
            }
            throw th;
        }
    }

    public final M5.c s(N5.g chain) throws IOException {
        m.f(chain, "chain");
        synchronized (this) {
            if (!this.f3292x) {
                throw new IllegalStateException("released");
            }
            if (this.f3291w) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f3290v) {
                throw new IllegalStateException("Check failed.");
            }
            v vVar = v.f4429a;
        }
        d dVar = this.f3286r;
        m.c(dVar);
        M5.c cVar = new M5.c(this, this.f3282n, dVar, dVar.a(this.f3278B, chain));
        this.f3289u = cVar;
        this.f3294z = cVar;
        synchronized (this) {
            this.f3290v = true;
            this.f3291w = true;
        }
        if (this.f3293y) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    @Override // H5.InterfaceC0346e
    public boolean t() {
        return this.f3293y;
    }

    public final IOException u(M5.c exchange, boolean z6, boolean z7, IOException iOException) {
        boolean z8;
        boolean z9;
        m.f(exchange, "exchange");
        if (m.b(exchange, this.f3294z)) {
            synchronized (this) {
                z8 = false;
                if (z6) {
                    try {
                        if (!this.f3290v) {
                            if (z7 || !this.f3291w) {
                                z9 = false;
                            }
                            v vVar = v.f4429a;
                        }
                        if (z6) {
                            this.f3290v = false;
                        }
                        if (z7) {
                            this.f3291w = false;
                        }
                        boolean z10 = this.f3290v;
                        boolean z11 = (z10 || this.f3291w) ? false : true;
                        if (!z10 && !this.f3291w && !this.f3292x) {
                            z8 = true;
                        }
                        z9 = z8;
                        z8 = z11;
                        v vVar2 = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z7) {
                    }
                    z9 = false;
                    v vVar22 = v.f4429a;
                }
            }
            if (z8) {
                this.f3294z = null;
                f fVar = this.f3287s;
                if (fVar != null) {
                    fVar.s();
                }
            }
            if (z9) {
                return d(iOException);
            }
        }
        return iOException;
    }

    public final IOException v(IOException iOException) {
        boolean z6;
        synchronized (this) {
            try {
                z6 = false;
                if (this.f3292x) {
                    this.f3292x = false;
                    if (!this.f3290v && !this.f3291w) {
                        z6 = true;
                    }
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6 ? d(iOException) : iOException;
    }

    public final String w() {
        return this.f3279C.p().n();
    }

    public final Socket z() {
        f fVar = this.f3287s;
        m.c(fVar);
        if (I5.c.f2532h && !Thread.holdsLock(fVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(fVar);
            throw new AssertionError(sb.toString());
        }
        List listN = fVar.n();
        Iterator it = listN.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            }
            if (m.b((e) ((Reference) it.next()).get(), this)) {
                break;
            }
            i6++;
        }
        if (!(i6 != -1)) {
            throw new IllegalStateException("Check failed.");
        }
        listN.remove(i6);
        this.f3287s = null;
        if (listN.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.f3281m.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }
}
