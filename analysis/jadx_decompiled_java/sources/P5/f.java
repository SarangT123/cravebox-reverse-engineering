package P5;

import H5.A;
import H5.B;
import H5.D;
import H5.t;
import H5.z;
import W5.C;
import W5.E;
import W5.F;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f implements N5.d {

    /* renamed from: a, reason: collision with root package name */
    private volatile h f3805a;

    /* renamed from: b, reason: collision with root package name */
    private final A f3806b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f3807c;

    /* renamed from: d, reason: collision with root package name */
    private final M5.f f3808d;

    /* renamed from: e, reason: collision with root package name */
    private final N5.g f3809e;

    /* renamed from: f, reason: collision with root package name */
    private final e f3810f;

    /* renamed from: i, reason: collision with root package name */
    public static final a f3804i = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final List f3802g = I5.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h, reason: collision with root package name */
    private static final List f3803h = I5.c.t("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public final List a(B request) {
            m.f(request, "request");
            t tVarI = request.i();
            ArrayList arrayList = new ArrayList(tVarI.size() + 4);
            arrayList.add(new b(b.f3660f, request.l()));
            arrayList.add(new b(b.f3661g, N5.i.f3456a.c(request.p())));
            String strH = request.h("Host");
            if (strH != null) {
                arrayList.add(new b(b.f3663i, strH));
            }
            arrayList.add(new b(b.f3662h, request.p().p()));
            int size = tVarI.size();
            for (int i6 = 0; i6 < size; i6++) {
                String strE = tVarI.e(i6);
                Locale locale = Locale.US;
                m.e(locale, "Locale.US");
                if (strE == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strE.toLowerCase(locale);
                m.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!f.f3802g.contains(lowerCase) || (m.b(lowerCase, "te") && m.b(tVarI.l(i6), "trailers"))) {
                    arrayList.add(new b(lowerCase, tVarI.l(i6)));
                }
            }
            return arrayList;
        }

        public final D.a b(t headerBlock, A protocol) throws ProtocolException, NumberFormatException {
            m.f(headerBlock, "headerBlock");
            m.f(protocol, "protocol");
            t.a aVar = new t.a();
            int size = headerBlock.size();
            N5.k kVarA = null;
            for (int i6 = 0; i6 < size; i6++) {
                String strE = headerBlock.e(i6);
                String strL = headerBlock.l(i6);
                if (m.b(strE, ":status")) {
                    kVarA = N5.k.f3459d.a("HTTP/1.1 " + strL);
                } else if (!f.f3803h.contains(strE)) {
                    aVar.c(strE, strL);
                }
            }
            if (kVarA != null) {
                return new D.a().p(protocol).g(kVarA.f3461b).m(kVarA.f3462c).k(aVar.e());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public f(z client, M5.f connection, N5.g chain, e http2Connection) {
        m.f(client, "client");
        m.f(connection, "connection");
        m.f(chain, "chain");
        m.f(http2Connection, "http2Connection");
        this.f3808d = connection;
        this.f3809e = chain;
        this.f3810f = http2Connection;
        List listK = client.K();
        A a6 = A.H2_PRIOR_KNOWLEDGE;
        this.f3806b = listK.contains(a6) ? a6 : A.HTTP_2;
    }

    @Override // N5.d
    public void a(B request) throws IOException {
        m.f(request, "request");
        if (this.f3805a != null) {
            return;
        }
        this.f3805a = this.f3810f.G0(f3804i.a(request), request.e() != null);
        if (this.f3807c) {
            h hVar = this.f3805a;
            m.c(hVar);
            hVar.f(P5.a.CANCEL);
            throw new IOException("Canceled");
        }
        h hVar2 = this.f3805a;
        m.c(hVar2);
        F fV = hVar2.v();
        long jH = this.f3809e.h();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fV.g(jH, timeUnit);
        h hVar3 = this.f3805a;
        m.c(hVar3);
        hVar3.E().g(this.f3809e.j(), timeUnit);
    }

    @Override // N5.d
    public void b() {
        h hVar = this.f3805a;
        m.c(hVar);
        hVar.n().close();
    }

    @Override // N5.d
    public long c(D response) {
        m.f(response, "response");
        if (N5.e.b(response)) {
            return I5.c.s(response);
        }
        return 0L;
    }

    @Override // N5.d
    public void cancel() {
        this.f3807c = true;
        h hVar = this.f3805a;
        if (hVar != null) {
            hVar.f(P5.a.CANCEL);
        }
    }

    @Override // N5.d
    public C d(B request, long j6) {
        m.f(request, "request");
        h hVar = this.f3805a;
        m.c(hVar);
        return hVar.n();
    }

    @Override // N5.d
    public E e(D response) {
        m.f(response, "response");
        h hVar = this.f3805a;
        m.c(hVar);
        return hVar.p();
    }

    @Override // N5.d
    public D.a f(boolean z6) throws ProtocolException, NumberFormatException {
        h hVar = this.f3805a;
        m.c(hVar);
        D.a aVarB = f3804i.b(hVar.C(), this.f3806b);
        if (z6 && aVarB.h() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // N5.d
    public M5.f g() {
        return this.f3808d;
    }

    @Override // N5.d
    public void h() {
        this.f3810f.flush();
    }
}
