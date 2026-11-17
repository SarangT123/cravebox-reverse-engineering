package V5;

import H5.A;
import H5.B;
import H5.D;
import H5.H;
import H5.I;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import H5.r;
import H5.z;
import S4.v;
import T4.AbstractC0390o;
import V5.g;
import W5.i;
import W5.j;
import W5.k;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.y;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements H, g.a {

    /* renamed from: A, reason: collision with root package name */
    public static final b f4855A = new b(null);

    /* renamed from: z, reason: collision with root package name */
    private static final List f4856z = AbstractC0390o.d(A.HTTP_1_1);

    /* renamed from: a, reason: collision with root package name */
    private final String f4857a;

    /* renamed from: b, reason: collision with root package name */
    private InterfaceC0346e f4858b;

    /* renamed from: c, reason: collision with root package name */
    private L5.a f4859c;

    /* renamed from: d, reason: collision with root package name */
    private V5.g f4860d;

    /* renamed from: e, reason: collision with root package name */
    private V5.h f4861e;

    /* renamed from: f, reason: collision with root package name */
    private L5.d f4862f;

    /* renamed from: g, reason: collision with root package name */
    private String f4863g;

    /* renamed from: h, reason: collision with root package name */
    private AbstractC0102d f4864h;

    /* renamed from: i, reason: collision with root package name */
    private final ArrayDeque f4865i;

    /* renamed from: j, reason: collision with root package name */
    private final ArrayDeque f4866j;

    /* renamed from: k, reason: collision with root package name */
    private long f4867k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4868l;

    /* renamed from: m, reason: collision with root package name */
    private int f4869m;

    /* renamed from: n, reason: collision with root package name */
    private String f4870n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4871o;

    /* renamed from: p, reason: collision with root package name */
    private int f4872p;

    /* renamed from: q, reason: collision with root package name */
    private int f4873q;

    /* renamed from: r, reason: collision with root package name */
    private int f4874r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4875s;

    /* renamed from: t, reason: collision with root package name */
    private final B f4876t;

    /* renamed from: u, reason: collision with root package name */
    private final I f4877u;

    /* renamed from: v, reason: collision with root package name */
    private final Random f4878v;

    /* renamed from: w, reason: collision with root package name */
    private final long f4879w;

    /* renamed from: x, reason: collision with root package name */
    private V5.e f4880x;

    /* renamed from: y, reason: collision with root package name */
    private long f4881y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f4882a;

        /* renamed from: b, reason: collision with root package name */
        private final k f4883b;

        /* renamed from: c, reason: collision with root package name */
        private final long f4884c;

        public a(int i6, k kVar, long j6) {
            this.f4882a = i6;
            this.f4883b = kVar;
            this.f4884c = j6;
        }

        public final long a() {
            return this.f4884c;
        }

        public final int b() {
            return this.f4882a;
        }

        public final k c() {
            return this.f4883b;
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

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final int f4885a;

        /* renamed from: b, reason: collision with root package name */
        private final k f4886b;

        public c(int i6, k data) {
            m.f(data, "data");
            this.f4885a = i6;
            this.f4886b = data;
        }

        public final k a() {
            return this.f4886b;
        }

        public final int b() {
            return this.f4885a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: V5.d$d, reason: collision with other inner class name */
    public static abstract class AbstractC0102d implements Closeable {

        /* renamed from: m, reason: collision with root package name */
        private final boolean f4887m;

        /* renamed from: n, reason: collision with root package name */
        private final j f4888n;

        /* renamed from: o, reason: collision with root package name */
        private final i f4889o;

        public AbstractC0102d(boolean z6, j source, i sink) {
            m.f(source, "source");
            m.f(sink, "sink");
            this.f4887m = z6;
            this.f4888n = source;
            this.f4889o = sink;
        }

        public final boolean f() {
            return this.f4887m;
        }

        public final i h() {
            return this.f4889o;
        }

        public final j i() {
            return this.f4888n;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class e extends L5.a {
        public e() {
            super(d.this.f4863g + " writer", false, 2, null);
        }

        @Override // L5.a
        public long f() throws IOException {
            try {
                return d.this.w() ? 0L : -1L;
            } catch (IOException e6) {
                d.this.p(e6, null);
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class f implements InterfaceC0347f {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ B f4892b;

        f(B b6) {
            this.f4892b = b6;
        }

        @Override // H5.InterfaceC0347f
        public void onFailure(InterfaceC0346e call, IOException e6) throws IOException {
            m.f(call, "call");
            m.f(e6, "e");
            d.this.p(e6, null);
        }

        @Override // H5.InterfaceC0347f
        public void onResponse(InterfaceC0346e call, D response) throws Throwable {
            m.f(call, "call");
            m.f(response, "response");
            M5.c cVarM = response.M();
            try {
                d.this.m(response, cVarM);
                m.c(cVarM);
                AbstractC0102d abstractC0102dM = cVarM.m();
                V5.e eVarA = V5.e.f4910g.a(response.Y());
                d.this.f4880x = eVarA;
                if (!d.this.s(eVarA)) {
                    synchronized (d.this) {
                        d.this.f4866j.clear();
                        d.this.c(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    d.this.r(I5.c.f2533i + " WebSocket " + this.f4892b.p().n(), abstractC0102dM);
                    d.this.q().onOpen(d.this, response);
                    d.this.t();
                } catch (Exception e6) {
                    d.this.p(e6, null);
                }
            } catch (IOException e7) {
                if (cVarM != null) {
                    cVarM.u();
                }
                d.this.p(e7, response);
                I5.c.j(response);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class g extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f4893e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f4894f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f4895g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f4896h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ AbstractC0102d f4897i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ V5.e f4898j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, long j6, d dVar, String str3, AbstractC0102d abstractC0102d, V5.e eVar) {
            super(str2, false, 2, null);
            this.f4893e = str;
            this.f4894f = j6;
            this.f4895g = dVar;
            this.f4896h = str3;
            this.f4897i = abstractC0102d;
            this.f4898j = eVar;
        }

        @Override // L5.a
        public long f() throws IOException {
            this.f4895g.x();
            return this.f4894f;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class h extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f4899e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f4900f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ d f4901g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ V5.h f4902h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ k f4903i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.A f4904j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ y f4905k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.A f4906l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.A f4907m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.A f4908n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.A f4909o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z6, String str2, boolean z7, d dVar, V5.h hVar, k kVar, kotlin.jvm.internal.A a6, y yVar, kotlin.jvm.internal.A a7, kotlin.jvm.internal.A a8, kotlin.jvm.internal.A a9, kotlin.jvm.internal.A a10) {
            super(str2, z7);
            this.f4899e = str;
            this.f4900f = z6;
            this.f4901g = dVar;
            this.f4902h = hVar;
            this.f4903i = kVar;
            this.f4904j = a6;
            this.f4905k = yVar;
            this.f4906l = a7;
            this.f4907m = a8;
            this.f4908n = a9;
            this.f4909o = a10;
        }

        @Override // L5.a
        public long f() {
            this.f4901g.l();
            return -1L;
        }
    }

    public d(L5.e taskRunner, B originalRequest, I listener, Random random, long j6, V5.e eVar, long j7) {
        m.f(taskRunner, "taskRunner");
        m.f(originalRequest, "originalRequest");
        m.f(listener, "listener");
        m.f(random, "random");
        this.f4876t = originalRequest;
        this.f4877u = listener;
        this.f4878v = random;
        this.f4879w = j6;
        this.f4880x = eVar;
        this.f4881y = j7;
        this.f4862f = taskRunner.i();
        this.f4865i = new ArrayDeque();
        this.f4866j = new ArrayDeque();
        this.f4869m = -1;
        if (!m.b("GET", originalRequest.l())) {
            throw new IllegalArgumentException(("Request must be GET: " + originalRequest.l()).toString());
        }
        k.a aVar = k.f5304p;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        v vVar = v.f4429a;
        this.f4857a = k.a.j(aVar, bArr, 0, 0, 3, null).i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s(V5.e eVar) {
        if (eVar.f4916f || eVar.f4912b != null) {
            return false;
        }
        Integer num = eVar.f4914d;
        if (num == null) {
            return true;
        }
        int iIntValue = num.intValue();
        return 8 <= iIntValue && 15 >= iIntValue;
    }

    private final void u() {
        if (!I5.c.f2532h || Thread.holdsLock(this)) {
            L5.a aVar = this.f4859c;
            if (aVar != null) {
                L5.d.j(this.f4862f, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        m.e(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    private final synchronized boolean v(k kVar, int i6) {
        if (!this.f4871o && !this.f4868l) {
            if (this.f4867k + kVar.C() > 16777216) {
                c(1001, null);
                return false;
            }
            this.f4867k += kVar.C();
            this.f4866j.add(new c(i6, kVar));
            u();
            return true;
        }
        return false;
    }

    @Override // V5.g.a
    public void a(String text) {
        m.f(text, "text");
        this.f4877u.onMessage(this, text);
    }

    @Override // V5.g.a
    public synchronized void b(k payload) {
        m.f(payload, "payload");
        this.f4874r++;
        this.f4875s = false;
    }

    @Override // H5.H
    public boolean c(int i6, String str) {
        return n(i6, str, 60000L);
    }

    @Override // V5.g.a
    public void d(k bytes) {
        m.f(bytes, "bytes");
        this.f4877u.onMessage(this, bytes);
    }

    @Override // V5.g.a
    public synchronized void e(k payload) {
        try {
            m.f(payload, "payload");
            if (!this.f4871o && (!this.f4868l || !this.f4866j.isEmpty())) {
                this.f4865i.add(payload);
                u();
                this.f4873q++;
            }
        } finally {
        }
    }

    @Override // H5.H
    public boolean f(k bytes) {
        m.f(bytes, "bytes");
        return v(bytes, 2);
    }

    @Override // V5.g.a
    public void g(int i6, String reason) throws IOException {
        AbstractC0102d abstractC0102d;
        V5.g gVar;
        V5.h hVar;
        m.f(reason, "reason");
        if (!(i6 != -1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            try {
                if (!(this.f4869m == -1)) {
                    throw new IllegalStateException("already closed");
                }
                this.f4869m = i6;
                this.f4870n = reason;
                abstractC0102d = null;
                if (this.f4868l && this.f4866j.isEmpty()) {
                    AbstractC0102d abstractC0102d2 = this.f4864h;
                    this.f4864h = null;
                    gVar = this.f4860d;
                    this.f4860d = null;
                    hVar = this.f4861e;
                    this.f4861e = null;
                    this.f4862f.n();
                    abstractC0102d = abstractC0102d2;
                } else {
                    gVar = null;
                    hVar = null;
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f4877u.onClosing(this, i6, reason);
            if (abstractC0102d != null) {
                this.f4877u.onClosed(this, i6, reason);
            }
        } finally {
            if (abstractC0102d != null) {
                I5.c.j(abstractC0102d);
            }
            if (gVar != null) {
                I5.c.j(gVar);
            }
            if (hVar != null) {
                I5.c.j(hVar);
            }
        }
    }

    public void l() {
        InterfaceC0346e interfaceC0346e = this.f4858b;
        m.c(interfaceC0346e);
        interfaceC0346e.cancel();
    }

    public final void m(D response, M5.c cVar) throws ProtocolException {
        m.f(response, "response");
        if (response.F() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.F() + ' ' + response.e0() + '\'');
        }
        String strW = D.W(response, "Connection", null, 2, null);
        if (!AbstractC1715h.w("Upgrade", strW, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strW + '\'');
        }
        String strW2 = D.W(response, "Upgrade", null, 2, null);
        if (!AbstractC1715h.w("websocket", strW2, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strW2 + '\'');
        }
        String strW3 = D.W(response, "Sec-WebSocket-Accept", null, 2, null);
        String strI = k.f5304p.g(this.f4857a + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").A().i();
        if (m.b(strI, strW3)) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strI + "' but was '" + strW3 + '\'');
    }

    public final synchronized boolean n(int i6, String str, long j6) {
        k kVarG;
        try {
            V5.f.f4917a.c(i6);
            if (str != null) {
                kVarG = k.f5304p.g(str);
                if (!(((long) kVarG.C()) <= 123)) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
                }
            } else {
                kVarG = null;
            }
            if (!this.f4871o && !this.f4868l) {
                this.f4868l = true;
                this.f4866j.add(new a(i6, kVarG, j6));
                u();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final void o(z client) {
        m.f(client, "client");
        if (this.f4876t.h("Sec-WebSocket-Extensions") != null) {
            p(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        z zVarB = client.H().g(r.f2330a).L(f4856z).b();
        B b6 = this.f4876t.m().e("Upgrade", "websocket").e("Connection", "Upgrade").e("Sec-WebSocket-Key", this.f4857a).e("Sec-WebSocket-Version", "13").e("Sec-WebSocket-Extensions", "permessage-deflate").b();
        M5.e eVar = new M5.e(zVarB, b6, true);
        this.f4858b = eVar;
        m.c(eVar);
        eVar.i(new f(b6));
    }

    public final void p(Exception e6, D d6) throws IOException {
        m.f(e6, "e");
        synchronized (this) {
            if (this.f4871o) {
                return;
            }
            this.f4871o = true;
            AbstractC0102d abstractC0102d = this.f4864h;
            this.f4864h = null;
            V5.g gVar = this.f4860d;
            this.f4860d = null;
            V5.h hVar = this.f4861e;
            this.f4861e = null;
            this.f4862f.n();
            v vVar = v.f4429a;
            try {
                this.f4877u.onFailure(this, e6, d6);
            } finally {
                if (abstractC0102d != null) {
                    I5.c.j(abstractC0102d);
                }
                if (gVar != null) {
                    I5.c.j(gVar);
                }
                if (hVar != null) {
                    I5.c.j(hVar);
                }
            }
        }
    }

    public final I q() {
        return this.f4877u;
    }

    public final void r(String name, AbstractC0102d streams) throws Throwable {
        d dVar = this;
        m.f(name, "name");
        m.f(streams, "streams");
        V5.e eVar = dVar.f4880x;
        m.c(eVar);
        synchronized (this) {
            try {
                dVar.f4863g = name;
                dVar.f4864h = streams;
                dVar.f4861e = new V5.h(streams.f(), streams.h(), dVar.f4878v, eVar.f4911a, eVar.a(streams.f()), dVar.f4881y);
                dVar.f4859c = dVar.new e();
                long j6 = dVar.f4879w;
                if (j6 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j6);
                    L5.d dVar2 = dVar.f4862f;
                    String str = name + " ping";
                    try {
                        try {
                            dVar = this;
                            dVar2.i(new g(str, str, nanos, this, name, streams, eVar), nanos);
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (!dVar.f4866j.isEmpty()) {
                    dVar.u();
                }
                v vVar = v.f4429a;
                dVar.f4860d = new V5.g(streams.f(), streams.i(), dVar, eVar.f4911a, eVar.a(!streams.f()));
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // H5.H
    public boolean send(String text) {
        m.f(text, "text");
        return v(k.f5304p.g(text), 1);
    }

    public final void t() {
        while (this.f4869m == -1) {
            V5.g gVar = this.f4860d;
            m.c(gVar);
            gVar.f();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final boolean w() throws IOException {
        kotlin.jvm.internal.A a6 = new kotlin.jvm.internal.A();
        a6.f16152m = null;
        y yVar = new y();
        yVar.f16179m = -1;
        kotlin.jvm.internal.A a7 = new kotlin.jvm.internal.A();
        a7.f16152m = null;
        kotlin.jvm.internal.A a8 = new kotlin.jvm.internal.A();
        a8.f16152m = null;
        kotlin.jvm.internal.A a9 = new kotlin.jvm.internal.A();
        a9.f16152m = null;
        kotlin.jvm.internal.A a10 = new kotlin.jvm.internal.A();
        a10.f16152m = null;
        synchronized (this) {
            try {
                if (this.f4871o) {
                    return false;
                }
                V5.h hVar = this.f4861e;
                k kVar = (k) this.f4865i.poll();
                if (kVar == null) {
                    Object objPoll = this.f4866j.poll();
                    a6.f16152m = objPoll;
                    if (objPoll instanceof a) {
                        int i6 = this.f4869m;
                        yVar.f16179m = i6;
                        a7.f16152m = this.f4870n;
                        if (i6 != -1) {
                            a8.f16152m = this.f4864h;
                            this.f4864h = null;
                            a9.f16152m = this.f4860d;
                            this.f4860d = null;
                            a10.f16152m = this.f4861e;
                            this.f4861e = null;
                            this.f4862f.n();
                        } else {
                            Object obj = a6.f16152m;
                            if (obj == null) {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                            }
                            long jA = ((a) obj).a();
                            L5.d dVar = this.f4862f;
                            String str = this.f4863g + " cancel";
                            dVar.i(new h(str, true, str, true, this, hVar, kVar, a6, yVar, a7, a8, a9, a10), TimeUnit.MILLISECONDS.toNanos(jA));
                        }
                    } else if (objPoll == null) {
                        return false;
                    }
                }
                v vVar = v.f4429a;
                try {
                    if (kVar != null) {
                        m.c(hVar);
                        hVar.t(kVar);
                    } else {
                        Object obj2 = a6.f16152m;
                        if (obj2 instanceof c) {
                            if (obj2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Message");
                            }
                            c cVar = (c) obj2;
                            m.c(hVar);
                            hVar.i(cVar.b(), cVar.a());
                            synchronized (this) {
                                this.f4867k -= cVar.a().C();
                            }
                        } else {
                            if (!(obj2 instanceof a)) {
                                throw new AssertionError();
                            }
                            if (obj2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                            }
                            a aVar = (a) obj2;
                            m.c(hVar);
                            hVar.f(aVar.b(), aVar.c());
                            if (((AbstractC0102d) a8.f16152m) != null) {
                                I i7 = this.f4877u;
                                int i8 = yVar.f16179m;
                                String str2 = (String) a7.f16152m;
                                m.c(str2);
                                i7.onClosed(this, i8, str2);
                            }
                        }
                    }
                    AbstractC0102d abstractC0102d = (AbstractC0102d) a8.f16152m;
                    if (abstractC0102d != null) {
                        I5.c.j(abstractC0102d);
                    }
                    V5.g gVar = (V5.g) a9.f16152m;
                    if (gVar != null) {
                        I5.c.j(gVar);
                    }
                    V5.h hVar2 = (V5.h) a10.f16152m;
                    if (hVar2 != null) {
                        I5.c.j(hVar2);
                    }
                    return true;
                } catch (Throwable th) {
                    AbstractC0102d abstractC0102d2 = (AbstractC0102d) a8.f16152m;
                    if (abstractC0102d2 != null) {
                        I5.c.j(abstractC0102d2);
                    }
                    V5.g gVar2 = (V5.g) a9.f16152m;
                    if (gVar2 != null) {
                        I5.c.j(gVar2);
                    }
                    V5.h hVar3 = (V5.h) a10.f16152m;
                    if (hVar3 != null) {
                        I5.c.j(hVar3);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void x() throws IOException {
        synchronized (this) {
            try {
                if (this.f4871o) {
                    return;
                }
                V5.h hVar = this.f4861e;
                if (hVar != null) {
                    int i6 = this.f4875s ? this.f4872p : -1;
                    this.f4872p++;
                    this.f4875s = true;
                    v vVar = v.f4429a;
                    if (i6 == -1) {
                        try {
                            hVar.k(k.f5305q);
                            return;
                        } catch (IOException e6) {
                            p(e6, null);
                            return;
                        }
                    }
                    p(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f4879w + "ms (after " + (i6 - 1) + " successful ping/pongs)"), null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
