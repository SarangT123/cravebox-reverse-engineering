package H5;

import H5.B;
import H5.D;
import H5.t;
import K5.d;
import R5.j;
import T4.AbstractC0390o;
import T4.L;
import W5.C0432h;
import W5.k;
import com.facebook.react.uimanager.ViewDefaults;
import d5.AbstractC1418b;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: H5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0344c implements Closeable, Flushable {

    /* renamed from: s, reason: collision with root package name */
    public static final b f2090s = new b(null);

    /* renamed from: m, reason: collision with root package name */
    private final K5.d f2091m;

    /* renamed from: n, reason: collision with root package name */
    private int f2092n;

    /* renamed from: o, reason: collision with root package name */
    private int f2093o;

    /* renamed from: p, reason: collision with root package name */
    private int f2094p;

    /* renamed from: q, reason: collision with root package name */
    private int f2095q;

    /* renamed from: r, reason: collision with root package name */
    private int f2096r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.c$a */
    private static final class a extends E {

        /* renamed from: m, reason: collision with root package name */
        private final W5.j f2097m;

        /* renamed from: n, reason: collision with root package name */
        private final d.C0063d f2098n;

        /* renamed from: o, reason: collision with root package name */
        private final String f2099o;

        /* renamed from: p, reason: collision with root package name */
        private final String f2100p;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.c$a$a, reason: collision with other inner class name */
        public static final class C0047a extends W5.n {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ W5.E f2102n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0047a(W5.E e6, W5.E e7) {
                super(e7);
                this.f2102n = e6;
            }

            @Override // W5.n, W5.E, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                a.this.h().close();
                super.close();
            }
        }

        public a(d.C0063d snapshot, String str, String str2) {
            kotlin.jvm.internal.m.f(snapshot, "snapshot");
            this.f2098n = snapshot;
            this.f2099o = str;
            this.f2100p = str2;
            W5.E eH = snapshot.h(1);
            this.f2097m = W5.s.d(new C0047a(eH, eH));
        }

        @Override // H5.E
        public long contentLength() {
            String str = this.f2100p;
            if (str != null) {
                return I5.c.T(str, -1L);
            }
            return -1L;
        }

        @Override // H5.E
        public x contentType() {
            String str = this.f2099o;
            if (str != null) {
                return x.f2367g.c(str);
            }
            return null;
        }

        public final d.C0063d h() {
            return this.f2098n;
        }

        @Override // H5.E
        public W5.j source() {
            return this.f2097m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.c$b */
    public static final class b {
        private b() {
        }

        private final Set d(t tVar) {
            int size = tVar.size();
            TreeSet treeSet = null;
            for (int i6 = 0; i6 < size; i6++) {
                if (AbstractC1715h.w("Vary", tVar.e(i6), true)) {
                    String strL = tVar.l(i6);
                    if (treeSet == null) {
                        treeSet = new TreeSet(AbstractC1715h.x(kotlin.jvm.internal.D.f16155a));
                    }
                    for (String str : AbstractC1715h.y0(strL, new char[]{','}, false, 0, 6, null)) {
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        treeSet.add(AbstractC1715h.J0(str).toString());
                    }
                }
            }
            return treeSet != null ? treeSet : L.b();
        }

        private final t e(t tVar, t tVar2) {
            Set setD = d(tVar2);
            if (setD.isEmpty()) {
                return I5.c.f2526b;
            }
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                String strE = tVar.e(i6);
                if (setD.contains(strE)) {
                    aVar.a(strE, tVar.l(i6));
                }
            }
            return aVar.e();
        }

        public final boolean a(D hasVaryAll) {
            kotlin.jvm.internal.m.f(hasVaryAll, "$this$hasVaryAll");
            return d(hasVaryAll.Y()).contains("*");
        }

        public final String b(u url) {
            kotlin.jvm.internal.m.f(url, "url");
            return W5.k.f5304p.g(url.toString()).v().s();
        }

        public final int c(W5.j source) throws IOException {
            kotlin.jvm.internal.m.f(source, "source");
            try {
                long jW = source.w();
                String strU = source.U();
                if (jW >= 0 && jW <= ViewDefaults.NUMBER_OF_LINES && strU.length() <= 0) {
                    return (int) jW;
                }
                throw new IOException("expected an int but was \"" + jW + strU + '\"');
            } catch (NumberFormatException e6) {
                throw new IOException(e6.getMessage());
            }
        }

        public final t f(D varyHeaders) {
            kotlin.jvm.internal.m.f(varyHeaders, "$this$varyHeaders");
            D dG0 = varyHeaders.g0();
            kotlin.jvm.internal.m.c(dG0);
            return e(dG0.p0().i(), varyHeaders.Y());
        }

        public final boolean g(D cachedResponse, t cachedRequest, B newRequest) {
            kotlin.jvm.internal.m.f(cachedResponse, "cachedResponse");
            kotlin.jvm.internal.m.f(cachedRequest, "cachedRequest");
            kotlin.jvm.internal.m.f(newRequest, "newRequest");
            Set<String> setD = d(cachedResponse.Y());
            if (setD != null && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!kotlin.jvm.internal.m.b(cachedRequest.m(str), newRequest.j(str))) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.c$d */
    private final class d implements K5.b {

        /* renamed from: a, reason: collision with root package name */
        private final W5.C f2116a;

        /* renamed from: b, reason: collision with root package name */
        private final W5.C f2117b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2118c;

        /* renamed from: d, reason: collision with root package name */
        private final d.b f2119d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ C0344c f2120e;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.c$d$a */
        public static final class a extends W5.m {
            a(W5.C c6) {
                super(c6);
            }

            @Override // W5.m, W5.C, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (d.this.f2120e) {
                    if (d.this.d()) {
                        return;
                    }
                    d.this.e(true);
                    C0344c c0344c = d.this.f2120e;
                    c0344c.D(c0344c.k() + 1);
                    super.close();
                    d.this.f2119d.b();
                }
            }
        }

        public d(C0344c c0344c, d.b editor) {
            kotlin.jvm.internal.m.f(editor, "editor");
            this.f2120e = c0344c;
            this.f2119d = editor;
            W5.C cF = editor.f(1);
            this.f2116a = cF;
            this.f2117b = new a(cF);
        }

        @Override // K5.b
        public void a() throws IOException {
            synchronized (this.f2120e) {
                if (this.f2118c) {
                    return;
                }
                this.f2118c = true;
                C0344c c0344c = this.f2120e;
                c0344c.y(c0344c.i() + 1);
                I5.c.j(this.f2116a);
                try {
                    this.f2119d.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // K5.b
        public W5.C b() {
            return this.f2117b;
        }

        public final boolean d() {
            return this.f2118c;
        }

        public final void e(boolean z6) {
            this.f2118c = z6;
        }
    }

    public C0344c(File directory, long j6, Q5.a fileSystem) {
        kotlin.jvm.internal.m.f(directory, "directory");
        kotlin.jvm.internal.m.f(fileSystem, "fileSystem");
        this.f2091m = new K5.d(fileSystem, directory, 201105, 2, j6, L5.e.f3140h);
    }

    private final void f(d.b bVar) {
        if (bVar != null) {
            try {
                bVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public final void D(int i6) {
        this.f2092n = i6;
    }

    public final synchronized void F() {
        this.f2095q++;
    }

    public final synchronized void M(K5.c cacheStrategy) {
        try {
            kotlin.jvm.internal.m.f(cacheStrategy, "cacheStrategy");
            this.f2096r++;
            if (cacheStrategy.b() != null) {
                this.f2094p++;
            } else if (cacheStrategy.a() != null) {
                this.f2095q++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void R(D cached, D network) {
        d.b bVarF;
        kotlin.jvm.internal.m.f(cached, "cached");
        kotlin.jvm.internal.m.f(network, "network");
        C0048c c0048c = new C0048c(network);
        E eT = cached.t();
        if (eT == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
        try {
            bVarF = ((a) eT).h().f();
            if (bVarF != null) {
                try {
                    c0048c.f(bVarF);
                    bVarF.b();
                } catch (IOException unused) {
                    f(bVarF);
                }
            }
        } catch (IOException unused2) {
            bVarF = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2091m.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f2091m.flush();
    }

    public final D h(B request) throws IOException {
        kotlin.jvm.internal.m.f(request, "request");
        try {
            d.C0063d c0063dW = this.f2091m.W(f2090s.b(request.p()));
            if (c0063dW != null) {
                try {
                    C0048c c0048c = new C0048c(c0063dW.h(0));
                    D d6 = c0048c.d(c0063dW);
                    if (c0048c.b(request, d6)) {
                        return d6;
                    }
                    E eT = d6.t();
                    if (eT != null) {
                        I5.c.j(eT);
                    }
                    return null;
                } catch (IOException unused) {
                    I5.c.j(c0063dW);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    public final int i() {
        return this.f2093o;
    }

    public final int k() {
        return this.f2092n;
    }

    public final K5.b t(D response) {
        d.b bVarV;
        kotlin.jvm.internal.m.f(response, "response");
        String strL = response.p0().l();
        if (N5.f.f3443a.a(response.p0().l())) {
            try {
                x(response.p0());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!kotlin.jvm.internal.m.b(strL, "GET")) {
            return null;
        }
        b bVar = f2090s;
        if (bVar.a(response)) {
            return null;
        }
        C0048c c0048c = new C0048c(response);
        try {
            bVarV = K5.d.V(this.f2091m, bVar.b(response.p0().p()), 0L, 2, null);
            if (bVarV == null) {
                return null;
            }
            try {
                c0048c.f(bVarV);
                return new d(this, bVarV);
            } catch (IOException unused2) {
                f(bVarV);
                return null;
            }
        } catch (IOException unused3) {
            bVarV = null;
        }
    }

    public final void x(B request) {
        kotlin.jvm.internal.m.f(request, "request");
        this.f2091m.y0(f2090s.b(request.p()));
    }

    public final void y(int i6) {
        this.f2093o = i6;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0344c(File directory, long j6) {
        this(directory, j6, Q5.a.f4158a);
        kotlin.jvm.internal.m.f(directory, "directory");
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.c$c, reason: collision with other inner class name */
    private static final class C0048c {

        /* renamed from: k, reason: collision with root package name */
        private static final String f2103k;

        /* renamed from: l, reason: collision with root package name */
        private static final String f2104l;

        /* renamed from: m, reason: collision with root package name */
        public static final a f2105m = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final String f2106a;

        /* renamed from: b, reason: collision with root package name */
        private final t f2107b;

        /* renamed from: c, reason: collision with root package name */
        private final String f2108c;

        /* renamed from: d, reason: collision with root package name */
        private final A f2109d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2110e;

        /* renamed from: f, reason: collision with root package name */
        private final String f2111f;

        /* renamed from: g, reason: collision with root package name */
        private final t f2112g;

        /* renamed from: h, reason: collision with root package name */
        private final s f2113h;

        /* renamed from: i, reason: collision with root package name */
        private final long f2114i;

        /* renamed from: j, reason: collision with root package name */
        private final long f2115j;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.c$c$a */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            StringBuilder sb = new StringBuilder();
            j.a aVar = R5.j.f4344c;
            sb.append(aVar.g().g());
            sb.append("-Sent-Millis");
            f2103k = sb.toString();
            f2104l = aVar.g().g() + "-Received-Millis";
        }

        public C0048c(W5.E rawSource) {
            kotlin.jvm.internal.m.f(rawSource, "rawSource");
            try {
                W5.j jVarD = W5.s.d(rawSource);
                this.f2106a = jVarD.U();
                this.f2108c = jVarD.U();
                t.a aVar = new t.a();
                int iC = C0344c.f2090s.c(jVarD);
                for (int i6 = 0; i6 < iC; i6++) {
                    aVar.b(jVarD.U());
                }
                this.f2107b = aVar.e();
                N5.k kVarA = N5.k.f3459d.a(jVarD.U());
                this.f2109d = kVarA.f3460a;
                this.f2110e = kVarA.f3461b;
                this.f2111f = kVarA.f3462c;
                t.a aVar2 = new t.a();
                int iC2 = C0344c.f2090s.c(jVarD);
                for (int i7 = 0; i7 < iC2; i7++) {
                    aVar2.b(jVarD.U());
                }
                String str = f2103k;
                String strF = aVar2.f(str);
                String str2 = f2104l;
                String strF2 = aVar2.f(str2);
                aVar2.h(str);
                aVar2.h(str2);
                this.f2114i = strF != null ? Long.parseLong(strF) : 0L;
                this.f2115j = strF2 != null ? Long.parseLong(strF2) : 0L;
                this.f2112g = aVar2.e();
                if (a()) {
                    String strU = jVarD.U();
                    if (strU.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strU + '\"');
                    }
                    this.f2113h = s.f2332e.a(!jVarD.p() ? G.f2074t.a(jVarD.U()) : G.SSL_3_0, C0350i.f2263s1.b(jVarD.U()), c(jVarD), c(jVarD));
                } else {
                    this.f2113h = null;
                }
                rawSource.close();
            } catch (Throwable th) {
                rawSource.close();
                throw th;
            }
        }

        private final boolean a() {
            return AbstractC1715h.H(this.f2106a, "https://", false, 2, null);
        }

        private final List c(W5.j jVar) throws IOException, CertificateException {
            int iC = C0344c.f2090s.c(jVar);
            if (iC == -1) {
                return AbstractC0390o.i();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                for (int i6 = 0; i6 < iC; i6++) {
                    String strU = jVar.U();
                    C0432h c0432h = new C0432h();
                    W5.k kVarD = W5.k.f5304p.d(strU);
                    kotlin.jvm.internal.m.c(kVarD);
                    c0432h.E(kVarD);
                    arrayList.add(certificateFactory.generateCertificate(c0432h.u0()));
                }
                return arrayList;
            } catch (CertificateException e6) {
                throw new IOException(e6.getMessage());
            }
        }

        private final void e(W5.i iVar, List list) throws IOException, CertificateEncodingException {
            try {
                iVar.q0(list.size()).writeByte(10);
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    byte[] bytes = ((Certificate) list.get(i6)).getEncoded();
                    k.a aVar = W5.k.f5304p;
                    kotlin.jvm.internal.m.e(bytes, "bytes");
                    iVar.H(k.a.j(aVar, bytes, 0, 0, 3, null).i()).writeByte(10);
                }
            } catch (CertificateEncodingException e6) {
                throw new IOException(e6.getMessage());
            }
        }

        public final boolean b(B request, D response) {
            kotlin.jvm.internal.m.f(request, "request");
            kotlin.jvm.internal.m.f(response, "response");
            return kotlin.jvm.internal.m.b(this.f2106a, request.p().toString()) && kotlin.jvm.internal.m.b(this.f2108c, request.l()) && C0344c.f2090s.g(response, this.f2107b, request);
        }

        public final D d(d.C0063d snapshot) {
            kotlin.jvm.internal.m.f(snapshot, "snapshot");
            String strD = this.f2112g.d("Content-Type");
            String strD2 = this.f2112g.d("Content-Length");
            return new D.a().r(new B.a().m(this.f2106a).g(this.f2108c, null).f(this.f2107b).b()).p(this.f2109d).g(this.f2110e).m(this.f2111f).k(this.f2112g).b(new a(snapshot, strD, strD2)).i(this.f2113h).s(this.f2114i).q(this.f2115j).c();
        }

        public final void f(d.b editor) throws IOException {
            kotlin.jvm.internal.m.f(editor, "editor");
            W5.i iVarC = W5.s.c(editor.f(0));
            try {
                iVarC.H(this.f2106a).writeByte(10);
                iVarC.H(this.f2108c).writeByte(10);
                iVarC.q0(this.f2107b.size()).writeByte(10);
                int size = this.f2107b.size();
                for (int i6 = 0; i6 < size; i6++) {
                    iVarC.H(this.f2107b.e(i6)).H(": ").H(this.f2107b.l(i6)).writeByte(10);
                }
                iVarC.H(new N5.k(this.f2109d, this.f2110e, this.f2111f).toString()).writeByte(10);
                iVarC.q0(this.f2112g.size() + 2).writeByte(10);
                int size2 = this.f2112g.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    iVarC.H(this.f2112g.e(i7)).H(": ").H(this.f2112g.l(i7)).writeByte(10);
                }
                iVarC.H(f2103k).H(": ").q0(this.f2114i).writeByte(10);
                iVarC.H(f2104l).H(": ").q0(this.f2115j).writeByte(10);
                if (a()) {
                    iVarC.writeByte(10);
                    s sVar = this.f2113h;
                    kotlin.jvm.internal.m.c(sVar);
                    iVarC.H(sVar.a().c()).writeByte(10);
                    e(iVarC, this.f2113h.d());
                    e(iVarC, this.f2113h.c());
                    iVarC.H(this.f2113h.e().e()).writeByte(10);
                }
                S4.v vVar = S4.v.f4429a;
                AbstractC1418b.a(iVarC, null);
            } finally {
            }
        }

        public C0048c(D response) {
            kotlin.jvm.internal.m.f(response, "response");
            this.f2106a = response.p0().p().toString();
            this.f2107b = C0344c.f2090s.f(response);
            this.f2108c = response.p0().l();
            this.f2109d = response.j0();
            this.f2110e = response.F();
            this.f2111f = response.e0();
            this.f2112g = response.Y();
            this.f2113h = response.R();
            this.f2114i = response.w0();
            this.f2115j = response.n0();
        }
    }
}
