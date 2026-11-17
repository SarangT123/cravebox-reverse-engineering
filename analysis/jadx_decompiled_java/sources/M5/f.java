package M5;

import H5.A;
import H5.B;
import H5.C0342a;
import H5.C0348g;
import H5.D;
import H5.F;
import H5.InterfaceC0346e;
import H5.l;
import H5.r;
import H5.s;
import H5.u;
import H5.z;
import P5.e;
import T4.AbstractC0390o;
import V5.d;
import com.facebook.react.uimanager.ViewProps;
import g5.InterfaceC1490a;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import m5.AbstractC1715h;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends e.d implements H5.j {

    /* renamed from: t, reason: collision with root package name */
    public static final a f3300t = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private Socket f3301c;

    /* renamed from: d, reason: collision with root package name */
    private Socket f3302d;

    /* renamed from: e, reason: collision with root package name */
    private s f3303e;

    /* renamed from: f, reason: collision with root package name */
    private A f3304f;

    /* renamed from: g, reason: collision with root package name */
    private P5.e f3305g;

    /* renamed from: h, reason: collision with root package name */
    private W5.j f3306h;

    /* renamed from: i, reason: collision with root package name */
    private W5.i f3307i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3308j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3309k;

    /* renamed from: l, reason: collision with root package name */
    private int f3310l;

    /* renamed from: m, reason: collision with root package name */
    private int f3311m;

    /* renamed from: n, reason: collision with root package name */
    private int f3312n;

    /* renamed from: o, reason: collision with root package name */
    private int f3313o;

    /* renamed from: p, reason: collision with root package name */
    private final List f3314p;

    /* renamed from: q, reason: collision with root package name */
    private long f3315q;

    /* renamed from: r, reason: collision with root package name */
    private final h f3316r;

    /* renamed from: s, reason: collision with root package name */
    private final F f3317s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends n implements InterfaceC1490a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ C0348g f3318n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ s f3319o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ C0342a f3320p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C0348g c0348g, s sVar, C0342a c0342a) {
            super(0);
            this.f3318n = c0348g;
            this.f3319o = sVar;
            this.f3320p = c0342a;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            U5.c cVarD = this.f3318n.d();
            m.c(cVarD);
            return cVarD.a(this.f3319o.d(), this.f3320p.l().h());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends n implements InterfaceC1490a {
        c() {
            super(0);
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            s sVar = f.this.f3303e;
            m.c(sVar);
            List<Certificate> listD = sVar.d();
            ArrayList arrayList = new ArrayList(AbstractC0390o.q(listD, 10));
            for (Certificate certificate : listD) {
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d extends d.AbstractC0102d {

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ M5.c f3322p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ W5.j f3323q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ W5.i f3324r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(M5.c cVar, W5.j jVar, W5.i iVar, boolean z6, W5.j jVar2, W5.i iVar2) {
            super(z6, jVar2, iVar2);
            this.f3322p = cVar;
            this.f3323q = jVar;
            this.f3324r = iVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f3322p.a(-1L, true, true, null);
        }
    }

    public f(h connectionPool, F route) {
        m.f(connectionPool, "connectionPool");
        m.f(route, "route");
        this.f3316r = connectionPool;
        this.f3317s = route;
        this.f3313o = 1;
        this.f3314p = new ArrayList();
        this.f3315q = Long.MAX_VALUE;
    }

    private final boolean B(List list) {
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F f6 = (F) it.next();
            Proxy.Type type = f6.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f3317s.b().type() == type2 && m.b(this.f3317s.d(), f6.d())) {
                return true;
            }
        }
        return false;
    }

    private final void F(int i6) throws SocketException {
        Socket socket = this.f3302d;
        m.c(socket);
        W5.j jVar = this.f3306h;
        m.c(jVar);
        W5.i iVar = this.f3307i;
        m.c(iVar);
        socket.setSoTimeout(0);
        P5.e eVarA = new e.b(true, L5.e.f3140h).m(socket, this.f3317s.a().l().h(), jVar, iVar).k(this).l(i6).a();
        this.f3305g = eVarA;
        this.f3313o = P5.e.f3695P.a().d();
        P5.e.S0(eVarA, false, null, 3, null);
    }

    private final boolean G(u uVar) {
        s sVar;
        if (I5.c.f2532h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        u uVarL = this.f3317s.a().l();
        if (uVar.l() != uVarL.l()) {
            return false;
        }
        if (m.b(uVar.h(), uVarL.h())) {
            return true;
        }
        if (!this.f3309k && (sVar = this.f3303e) != null) {
            m.c(sVar);
            if (e(uVar, sVar)) {
                return true;
            }
        }
        return false;
    }

    private final boolean e(u uVar, s sVar) {
        List listD = sVar.d();
        if (!listD.isEmpty()) {
            U5.d dVar = U5.d.f4833a;
            String strH = uVar.h();
            Object obj = listD.get(0);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            if (dVar.e(strH, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    private final void h(int i6, int i7, InterfaceC0346e interfaceC0346e, r rVar) throws IOException {
        Socket socket;
        int i8;
        Proxy proxyB = this.f3317s.b();
        C0342a c0342aA = this.f3317s.a();
        Proxy.Type type = proxyB.type();
        if (type != null && ((i8 = g.f3325a[type.ordinal()]) == 1 || i8 == 2)) {
            socket = c0342aA.j().createSocket();
            m.c(socket);
        } else {
            socket = new Socket(proxyB);
        }
        this.f3301c = socket;
        rVar.j(interfaceC0346e, this.f3317s.d(), proxyB);
        socket.setSoTimeout(i7);
        try {
            R5.j.f4344c.g().f(socket, this.f3317s.d(), i6);
            try {
                this.f3306h = W5.s.d(W5.s.l(socket));
                this.f3307i = W5.s.c(W5.s.h(socket));
            } catch (NullPointerException e6) {
                if (m.b(e6.getMessage(), "throw with null exception")) {
                    throw new IOException(e6);
                }
            }
        } catch (ConnectException e7) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f3317s.d());
            connectException.initCause(e7);
            throw connectException;
        }
    }

    private final void i(M5.b bVar) throws Throwable {
        C0342a c0342aA = this.f3317s.a();
        SSLSocketFactory sSLSocketFactoryK = c0342aA.k();
        SSLSocket sSLSocket = null;
        try {
            m.c(sSLSocketFactoryK);
            Socket socketCreateSocket = sSLSocketFactoryK.createSocket(this.f3301c, c0342aA.l().h(), c0342aA.l().l(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                l lVarA = bVar.a(sSLSocket2);
                if (lVarA.h()) {
                    R5.j.f4344c.g().e(sSLSocket2, c0342aA.l().h(), c0342aA.f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                s.a aVar = s.f2332e;
                m.e(sslSocketSession, "sslSocketSession");
                s sVarB = aVar.b(sslSocketSession);
                HostnameVerifier hostnameVerifierE = c0342aA.e();
                m.c(hostnameVerifierE);
                if (hostnameVerifierE.verify(c0342aA.l().h(), sslSocketSession)) {
                    C0348g c0348gA = c0342aA.a();
                    m.c(c0348gA);
                    this.f3303e = new s(sVarB.e(), sVarB.a(), sVarB.c(), new b(c0348gA, sVarB, c0342aA));
                    c0348gA.b(c0342aA.l().h(), new c());
                    String strH = lVarA.h() ? R5.j.f4344c.g().h(sSLSocket2) : null;
                    this.f3302d = sSLSocket2;
                    this.f3306h = W5.s.d(W5.s.l(sSLSocket2));
                    this.f3307i = W5.s.c(W5.s.h(sSLSocket2));
                    this.f3304f = strH != null ? A.f2010u.a(strH) : A.HTTP_1_1;
                    R5.j.f4344c.g().b(sSLSocket2);
                    return;
                }
                List listD = sVarB.d();
                if (listD.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c0342aA.l().h() + " not verified (no certificates)");
                }
                Object obj = listD.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder();
                sb.append("\n              |Hostname ");
                sb.append(c0342aA.l().h());
                sb.append(" not verified:\n              |    certificate: ");
                sb.append(C0348g.f2147d.a(x509Certificate));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                m.e(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(U5.d.f4833a.a(x509Certificate));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(AbstractC1715h.l(sb.toString(), null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    R5.j.f4344c.g().b(sSLSocket);
                }
                if (sSLSocket != null) {
                    I5.c.k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void j(int i6, int i7, int i8, InterfaceC0346e interfaceC0346e, r rVar) throws IOException {
        B bL = l();
        u uVarP = bL.p();
        for (int i9 = 0; i9 < 21; i9++) {
            h(i6, i7, interfaceC0346e, rVar);
            bL = k(i7, i8, bL, uVarP);
            if (bL == null) {
                return;
            }
            Socket socket = this.f3301c;
            if (socket != null) {
                I5.c.k(socket);
            }
            this.f3301c = null;
            this.f3307i = null;
            this.f3306h = null;
            rVar.h(interfaceC0346e, this.f3317s.d(), this.f3317s.b(), null);
        }
    }

    private final B k(int i6, int i7, B b6, u uVar) throws IOException {
        String str = "CONNECT " + I5.c.P(uVar, true) + " HTTP/1.1";
        while (true) {
            W5.j jVar = this.f3306h;
            m.c(jVar);
            W5.i iVar = this.f3307i;
            m.c(iVar);
            O5.b bVar = new O5.b(null, this, jVar, iVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVar.timeout().g(i6, timeUnit);
            iVar.timeout().g(i7, timeUnit);
            bVar.A(b6.i(), str);
            bVar.b();
            D.a aVarF = bVar.f(false);
            m.c(aVarF);
            D dC = aVarF.r(b6).c();
            bVar.z(dC);
            int iF = dC.F();
            if (iF == 200) {
                if (jVar.c().p() && iVar.c().p()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iF != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + dC.F());
            }
            B bA = this.f3317s.a().h().a(this.f3317s, dC);
            if (bA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (AbstractC1715h.w("close", D.W(dC, "Connection", null, 2, null), true)) {
                return bA;
            }
            b6 = bA;
        }
    }

    private final B l() {
        B b6 = new B.a().l(this.f3317s.a().l()).g("CONNECT", null).e("Host", I5.c.P(this.f3317s.a().l(), true)).e("Proxy-Connection", "Keep-Alive").e("User-Agent", "okhttp/4.9.2").b();
        B bA = this.f3317s.a().h().a(this.f3317s, new D.a().r(b6).p(A.HTTP_1_1).g(407).m("Preemptive Authenticate").b(I5.c.f2527c).s(-1L).q(-1L).j("Proxy-Authenticate", "OkHttp-Preemptive").c());
        return bA != null ? bA : b6;
    }

    private final void m(M5.b bVar, int i6, InterfaceC0346e interfaceC0346e, r rVar) throws Throwable {
        if (this.f3317s.a().k() != null) {
            rVar.C(interfaceC0346e);
            i(bVar);
            rVar.B(interfaceC0346e, this.f3303e);
            if (this.f3304f == A.HTTP_2) {
                F(i6);
                return;
            }
            return;
        }
        List listF = this.f3317s.a().f();
        A a6 = A.H2_PRIOR_KNOWLEDGE;
        if (!listF.contains(a6)) {
            this.f3302d = this.f3301c;
            this.f3304f = A.HTTP_1_1;
        } else {
            this.f3302d = this.f3301c;
            this.f3304f = a6;
            F(i6);
        }
    }

    public F A() {
        return this.f3317s;
    }

    public final void C(long j6) {
        this.f3315q = j6;
    }

    public final void D(boolean z6) {
        this.f3308j = z6;
    }

    public Socket E() {
        Socket socket = this.f3302d;
        m.c(socket);
        return socket;
    }

    public final synchronized void H(e call, IOException iOException) {
        try {
            m.f(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).f16849m == P5.a.REFUSED_STREAM) {
                    int i6 = this.f3312n + 1;
                    this.f3312n = i6;
                    if (i6 > 1) {
                        this.f3308j = true;
                        this.f3310l++;
                    }
                } else if (((StreamResetException) iOException).f16849m != P5.a.CANCEL || !call.t()) {
                    this.f3308j = true;
                    this.f3310l++;
                }
            } else if (!v() || (iOException instanceof ConnectionShutdownException)) {
                this.f3308j = true;
                if (this.f3311m == 0) {
                    if (iOException != null) {
                        g(call.l(), this.f3317s, iOException);
                    }
                    this.f3310l++;
                }
            }
        } finally {
        }
    }

    @Override // P5.e.d
    public synchronized void a(P5.e connection, P5.l settings) {
        m.f(connection, "connection");
        m.f(settings, "settings");
        this.f3313o = settings.d();
    }

    @Override // P5.e.d
    public void b(P5.h stream) {
        m.f(stream, "stream");
        stream.d(P5.a.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.f3301c;
        if (socket != null) {
            I5.c.k(socket);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(int r15, int r16, int r17, int r18, boolean r19, H5.InterfaceC0346e r20, H5.r r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M5.f.f(int, int, int, int, boolean, H5.e, H5.r):void");
    }

    public final void g(z client, F failedRoute, IOException failure) {
        m.f(client, "client");
        m.f(failedRoute, "failedRoute");
        m.f(failure, "failure");
        if (failedRoute.b().type() != Proxy.Type.DIRECT) {
            C0342a c0342aA = failedRoute.a();
            c0342aA.i().connectFailed(c0342aA.l().q(), failedRoute.b().address(), failure);
        }
        client.A().b(failedRoute);
    }

    public final List n() {
        return this.f3314p;
    }

    public final long o() {
        return this.f3315q;
    }

    public final boolean p() {
        return this.f3308j;
    }

    public final int q() {
        return this.f3310l;
    }

    public s r() {
        return this.f3303e;
    }

    public final synchronized void s() {
        this.f3311m++;
    }

    public final boolean t(C0342a address, List list) {
        m.f(address, "address");
        if (I5.c.f2532h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.f3314p.size() >= this.f3313o || this.f3308j || !this.f3317s.a().d(address)) {
            return false;
        }
        if (m.b(address.l().h(), A().a().l().h())) {
            return true;
        }
        if (this.f3305g == null || list == null || !B(list) || address.e() != U5.d.f4833a || !G(address.l())) {
            return false;
        }
        try {
            C0348g c0348gA = address.a();
            m.c(c0348gA);
            String strH = address.l().h();
            s sVarR = r();
            m.c(sVarR);
            c0348gA.a(strH, sVarR.d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public String toString() {
        Object objA;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.f3317s.a().l().h());
        sb.append(':');
        sb.append(this.f3317s.a().l().l());
        sb.append(',');
        sb.append(" proxy=");
        sb.append(this.f3317s.b());
        sb.append(" hostAddress=");
        sb.append(this.f3317s.d());
        sb.append(" cipherSuite=");
        s sVar = this.f3303e;
        if (sVar == null || (objA = sVar.a()) == null) {
            objA = ViewProps.NONE;
        }
        sb.append(objA);
        sb.append(" protocol=");
        sb.append(this.f3304f);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u(boolean z6) {
        long j6;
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
        long jNanoTime = System.nanoTime();
        Socket socket = this.f3301c;
        m.c(socket);
        Socket socket2 = this.f3302d;
        m.c(socket2);
        W5.j jVar = this.f3306h;
        m.c(jVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        P5.e eVar = this.f3305g;
        if (eVar != null) {
            return eVar.E0(jNanoTime);
        }
        synchronized (this) {
            j6 = jNanoTime - this.f3315q;
        }
        if (j6 < 10000000000L || !z6) {
            return true;
        }
        return I5.c.D(socket2, jVar);
    }

    public final boolean v() {
        return this.f3305g != null;
    }

    public final N5.d w(z client, N5.g chain) throws SocketException {
        m.f(client, "client");
        m.f(chain, "chain");
        Socket socket = this.f3302d;
        m.c(socket);
        W5.j jVar = this.f3306h;
        m.c(jVar);
        W5.i iVar = this.f3307i;
        m.c(iVar);
        P5.e eVar = this.f3305g;
        if (eVar != null) {
            return new P5.f(client, this, chain, eVar);
        }
        socket.setSoTimeout(chain.k());
        W5.F fTimeout = jVar.timeout();
        long jH = chain.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fTimeout.g(jH, timeUnit);
        iVar.timeout().g(chain.j(), timeUnit);
        return new O5.b(client, this, jVar, iVar);
    }

    public final d.AbstractC0102d x(M5.c exchange) throws SocketException {
        m.f(exchange, "exchange");
        Socket socket = this.f3302d;
        m.c(socket);
        W5.j jVar = this.f3306h;
        m.c(jVar);
        W5.i iVar = this.f3307i;
        m.c(iVar);
        socket.setSoTimeout(0);
        z();
        return new d(exchange, jVar, iVar, true, jVar, iVar);
    }

    public final synchronized void y() {
        this.f3309k = true;
    }

    public final synchronized void z() {
        this.f3308j = true;
    }
}
