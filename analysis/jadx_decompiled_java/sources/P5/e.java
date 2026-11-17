package P5;

import P5.g;
import S4.v;
import W5.C0432h;
import com.facebook.react.uimanager.events.PointerEventHelper;
import g5.InterfaceC1490a;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.z;
import okhttp3.internal.http2.ConnectionShutdownException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements Closeable {

    /* renamed from: O, reason: collision with root package name */
    private static final P5.l f3694O;

    /* renamed from: P, reason: collision with root package name */
    public static final c f3695P = new c(null);

    /* renamed from: A, reason: collision with root package name */
    private long f3696A;

    /* renamed from: B, reason: collision with root package name */
    private long f3697B;

    /* renamed from: C, reason: collision with root package name */
    private long f3698C;

    /* renamed from: D, reason: collision with root package name */
    private long f3699D;

    /* renamed from: E, reason: collision with root package name */
    private final P5.l f3700E;

    /* renamed from: F, reason: collision with root package name */
    private P5.l f3701F;

    /* renamed from: G, reason: collision with root package name */
    private long f3702G;

    /* renamed from: H, reason: collision with root package name */
    private long f3703H;

    /* renamed from: I, reason: collision with root package name */
    private long f3704I;

    /* renamed from: J, reason: collision with root package name */
    private long f3705J;

    /* renamed from: K, reason: collision with root package name */
    private final Socket f3706K;

    /* renamed from: L, reason: collision with root package name */
    private final P5.i f3707L;

    /* renamed from: M, reason: collision with root package name */
    private final C0077e f3708M;

    /* renamed from: N, reason: collision with root package name */
    private final Set f3709N;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f3710m;

    /* renamed from: n, reason: collision with root package name */
    private final d f3711n;

    /* renamed from: o, reason: collision with root package name */
    private final Map f3712o;

    /* renamed from: p, reason: collision with root package name */
    private final String f3713p;

    /* renamed from: q, reason: collision with root package name */
    private int f3714q;

    /* renamed from: r, reason: collision with root package name */
    private int f3715r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f3716s;

    /* renamed from: t, reason: collision with root package name */
    private final L5.e f3717t;

    /* renamed from: u, reason: collision with root package name */
    private final L5.d f3718u;

    /* renamed from: v, reason: collision with root package name */
    private final L5.d f3719v;

    /* renamed from: w, reason: collision with root package name */
    private final L5.d f3720w;

    /* renamed from: x, reason: collision with root package name */
    private final P5.k f3721x;

    /* renamed from: y, reason: collision with root package name */
    private long f3722y;

    /* renamed from: z, reason: collision with root package name */
    private long f3723z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3724e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ e f3725f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f3726g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, e eVar, long j6) {
            super(str2, false, 2, null);
            this.f3724e = str;
            this.f3725f = eVar;
            this.f3726g = j6;
        }

        @Override // L5.a
        public long f() throws IOException {
            boolean z6;
            synchronized (this.f3725f) {
                if (this.f3725f.f3723z < this.f3725f.f3722y) {
                    z6 = true;
                } else {
                    this.f3725f.f3722y++;
                    z6 = false;
                }
            }
            if (z6) {
                this.f3725f.i0(null);
                return -1L;
            }
            this.f3725f.W0(false, 1, 0);
            return this.f3726g;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public Socket f3727a;

        /* renamed from: b, reason: collision with root package name */
        public String f3728b;

        /* renamed from: c, reason: collision with root package name */
        public W5.j f3729c;

        /* renamed from: d, reason: collision with root package name */
        public W5.i f3730d;

        /* renamed from: e, reason: collision with root package name */
        private d f3731e;

        /* renamed from: f, reason: collision with root package name */
        private P5.k f3732f;

        /* renamed from: g, reason: collision with root package name */
        private int f3733g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f3734h;

        /* renamed from: i, reason: collision with root package name */
        private final L5.e f3735i;

        public b(boolean z6, L5.e taskRunner) {
            m.f(taskRunner, "taskRunner");
            this.f3734h = z6;
            this.f3735i = taskRunner;
            this.f3731e = d.f3736a;
            this.f3732f = P5.k.f3866a;
        }

        public final e a() {
            return new e(this);
        }

        public final boolean b() {
            return this.f3734h;
        }

        public final String c() {
            String str = this.f3728b;
            if (str == null) {
                m.t("connectionName");
            }
            return str;
        }

        public final d d() {
            return this.f3731e;
        }

        public final int e() {
            return this.f3733g;
        }

        public final P5.k f() {
            return this.f3732f;
        }

        public final W5.i g() {
            W5.i iVar = this.f3730d;
            if (iVar == null) {
                m.t("sink");
            }
            return iVar;
        }

        public final Socket h() {
            Socket socket = this.f3727a;
            if (socket == null) {
                m.t("socket");
            }
            return socket;
        }

        public final W5.j i() {
            W5.j jVar = this.f3729c;
            if (jVar == null) {
                m.t("source");
            }
            return jVar;
        }

        public final L5.e j() {
            return this.f3735i;
        }

        public final b k(d listener) {
            m.f(listener, "listener");
            this.f3731e = listener;
            return this;
        }

        public final b l(int i6) {
            this.f3733g = i6;
            return this;
        }

        public final b m(Socket socket, String peerName, W5.j source, W5.i sink) {
            String str;
            m.f(socket, "socket");
            m.f(peerName, "peerName");
            m.f(source, "source");
            m.f(sink, "sink");
            this.f3727a = socket;
            if (this.f3734h) {
                str = I5.c.f2533i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            this.f3728b = str;
            this.f3729c = source;
            this.f3730d = sink;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c {
        private c() {
        }

        public final P5.l a() {
            return e.f3694O;
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class d {

        /* renamed from: b, reason: collision with root package name */
        public static final b f3737b = new b(null);

        /* renamed from: a, reason: collision with root package name */
        public static final d f3736a = new a();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a extends d {
            a() {
            }

            @Override // P5.e.d
            public void b(P5.h stream) {
                m.f(stream, "stream");
                stream.d(P5.a.REFUSED_STREAM, null);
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

        public void a(e connection, P5.l settings) {
            m.f(connection, "connection");
            m.f(settings, "settings");
        }

        public abstract void b(P5.h hVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class f extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3766e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3767f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3768g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f3769h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ C0432h f3770i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ int f3771j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f3772k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z6, String str2, boolean z7, e eVar, int i6, C0432h c0432h, int i7, boolean z8) {
            super(str2, z7);
            this.f3766e = str;
            this.f3767f = z6;
            this.f3768g = eVar;
            this.f3769h = i6;
            this.f3770i = c0432h;
            this.f3771j = i7;
            this.f3772k = z8;
        }

        @Override // L5.a
        public long f() {
            try {
                boolean zB = this.f3768g.f3721x.b(this.f3769h, this.f3770i, this.f3771j, this.f3772k);
                if (zB) {
                    this.f3768g.D0().R(this.f3769h, P5.a.CANCEL);
                }
                if (!zB && !this.f3772k) {
                    return -1L;
                }
                synchronized (this.f3768g) {
                    this.f3768g.f3709N.remove(Integer.valueOf(this.f3769h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class g extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3773e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3774f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3775g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f3776h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f3777i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f3778j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z6, String str2, boolean z7, e eVar, int i6, List list, boolean z8) {
            super(str2, z7);
            this.f3773e = str;
            this.f3774f = z6;
            this.f3775g = eVar;
            this.f3776h = i6;
            this.f3777i = list;
            this.f3778j = z8;
        }

        @Override // L5.a
        public long f() {
            boolean zD = this.f3775g.f3721x.d(this.f3776h, this.f3777i, this.f3778j);
            if (zD) {
                try {
                    this.f3775g.D0().R(this.f3776h, P5.a.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zD && !this.f3778j) {
                return -1L;
            }
            synchronized (this.f3775g) {
                this.f3775g.f3709N.remove(Integer.valueOf(this.f3776h));
            }
            return -1L;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class h extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3779e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3780f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3781g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f3782h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ List f3783i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z6, String str2, boolean z7, e eVar, int i6, List list) {
            super(str2, z7);
            this.f3779e = str;
            this.f3780f = z6;
            this.f3781g = eVar;
            this.f3782h = i6;
            this.f3783i = list;
        }

        @Override // L5.a
        public long f() {
            if (!this.f3781g.f3721x.c(this.f3782h, this.f3783i)) {
                return -1L;
            }
            try {
                this.f3781g.D0().R(this.f3782h, P5.a.CANCEL);
                synchronized (this.f3781g) {
                    this.f3781g.f3709N.remove(Integer.valueOf(this.f3782h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class i extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3784e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3785f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3786g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f3787h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ P5.a f3788i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z6, String str2, boolean z7, e eVar, int i6, P5.a aVar) {
            super(str2, z7);
            this.f3784e = str;
            this.f3785f = z6;
            this.f3786g = eVar;
            this.f3787h = i6;
            this.f3788i = aVar;
        }

        @Override // L5.a
        public long f() {
            this.f3786g.f3721x.a(this.f3787h, this.f3788i);
            synchronized (this.f3786g) {
                this.f3786g.f3709N.remove(Integer.valueOf(this.f3787h));
                v vVar = v.f4429a;
            }
            return -1L;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class j extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3789e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3790f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3791g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z6, String str2, boolean z7, e eVar) {
            super(str2, z7);
            this.f3789e = str;
            this.f3790f = z6;
            this.f3791g = eVar;
        }

        @Override // L5.a
        public long f() throws IOException {
            this.f3791g.W0(false, 2, 0);
            return -1L;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class k extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3792e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3793f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3794g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f3795h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ P5.a f3796i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z6, String str2, boolean z7, e eVar, int i6, P5.a aVar) {
            super(str2, z7);
            this.f3792e = str;
            this.f3793f = z6;
            this.f3794g = eVar;
            this.f3795h = i6;
            this.f3796i = aVar;
        }

        @Override // L5.a
        public long f() throws IOException {
            try {
                this.f3794g.X0(this.f3795h, this.f3796i);
                return -1L;
            } catch (IOException e6) {
                this.f3794g.i0(e6);
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class l extends L5.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f3797e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f3798f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e f3799g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f3800h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f3801i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z6, String str2, boolean z7, e eVar, int i6, long j6) {
            super(str2, z7);
            this.f3797e = str;
            this.f3798f = z6;
            this.f3799g = eVar;
            this.f3800h = i6;
            this.f3801i = j6;
        }

        @Override // L5.a
        public long f() throws IOException {
            try {
                this.f3799g.D0().V(this.f3800h, this.f3801i);
                return -1L;
            } catch (IOException e6) {
                this.f3799g.i0(e6);
                return -1L;
            }
        }
    }

    static {
        P5.l lVar = new P5.l();
        lVar.h(7, 65535);
        lVar.h(5, 16384);
        f3694O = lVar;
    }

    public e(b builder) {
        m.f(builder, "builder");
        boolean zB = builder.b();
        this.f3710m = zB;
        this.f3711n = builder.d();
        this.f3712o = new LinkedHashMap();
        String strC = builder.c();
        this.f3713p = strC;
        this.f3715r = builder.b() ? 3 : 2;
        L5.e eVarJ = builder.j();
        this.f3717t = eVarJ;
        L5.d dVarI = eVarJ.i();
        this.f3718u = dVarI;
        this.f3719v = eVarJ.i();
        this.f3720w = eVarJ.i();
        this.f3721x = builder.f();
        P5.l lVar = new P5.l();
        if (builder.b()) {
            lVar.h(7, PointerEventHelper.X_FLAG_SUPPORTS_HOVER);
        }
        v vVar = v.f4429a;
        this.f3700E = lVar;
        this.f3701F = f3694O;
        this.f3705J = r2.c();
        this.f3706K = builder.h();
        this.f3707L = new P5.i(builder.g(), zB);
        this.f3708M = new C0077e(this, new P5.g(builder.i(), zB));
        this.f3709N = new LinkedHashSet();
        if (builder.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.e());
            String str = strC + " ping";
            dVarI.i(new a(str, str, this, nanos), nanos);
        }
    }

    private final P5.h F0(int i6, List list, boolean z6) throws Throwable {
        Throwable th;
        boolean z7 = !z6;
        synchronized (this.f3707L) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.f3715r > 1073741823) {
                                try {
                                    Q0(P5.a.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            try {
                                if (this.f3716s) {
                                    throw new ConnectionShutdownException();
                                }
                                int i7 = this.f3715r;
                                this.f3715r = i7 + 2;
                                P5.h hVar = new P5.h(i7, this, z7, false, null);
                                boolean z8 = !z6 || this.f3704I >= this.f3705J || hVar.r() >= hVar.q();
                                if (hVar.u()) {
                                    this.f3712o.put(Integer.valueOf(i7), hVar);
                                }
                                v vVar = v.f4429a;
                                if (i6 == 0) {
                                    this.f3707L.y(z7, i7, list);
                                } else {
                                    if (this.f3710m) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.f3707L.M(i6, i7, list);
                                }
                                if (z8) {
                                    this.f3707L.flush();
                                }
                                return hVar;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public static /* synthetic */ void S0(e eVar, boolean z6, L5.e eVar2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            eVar2 = L5.e.f3140h;
        }
        eVar.R0(z6, eVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(IOException iOException) throws IOException {
        P5.a aVar = P5.a.PROTOCOL_ERROR;
        h0(aVar, aVar, iOException);
    }

    public final synchronized P5.h A0(int i6) {
        return (P5.h) this.f3712o.get(Integer.valueOf(i6));
    }

    public final Map B0() {
        return this.f3712o;
    }

    public final long C0() {
        return this.f3705J;
    }

    public final P5.i D0() {
        return this.f3707L;
    }

    public final synchronized boolean E0(long j6) {
        if (this.f3716s) {
            return false;
        }
        if (this.f3697B < this.f3696A) {
            if (j6 >= this.f3699D) {
                return false;
            }
        }
        return true;
    }

    public final P5.h G0(List requestHeaders, boolean z6) {
        m.f(requestHeaders, "requestHeaders");
        return F0(0, requestHeaders, z6);
    }

    public final void H0(int i6, W5.j source, int i7, boolean z6) {
        m.f(source, "source");
        C0432h c0432h = new C0432h();
        long j6 = i7;
        source.o0(j6);
        source.read(c0432h, j6);
        L5.d dVar = this.f3719v;
        String str = this.f3713p + '[' + i6 + "] onData";
        dVar.i(new f(str, true, str, true, this, i6, c0432h, i7, z6), 0L);
    }

    public final void I0(int i6, List requestHeaders, boolean z6) {
        m.f(requestHeaders, "requestHeaders");
        L5.d dVar = this.f3719v;
        String str = this.f3713p + '[' + i6 + "] onHeaders";
        dVar.i(new g(str, true, str, true, this, i6, requestHeaders, z6), 0L);
    }

    public final void J0(int i6, List requestHeaders) throws Throwable {
        Throwable th;
        m.f(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (this.f3709N.contains(Integer.valueOf(i6))) {
                    try {
                        Y0(i6, P5.a.PROTOCOL_ERROR);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                this.f3709N.add(Integer.valueOf(i6));
                L5.d dVar = this.f3719v;
                String str = this.f3713p + '[' + i6 + "] onRequest";
                dVar.i(new h(str, true, str, true, this, i6, requestHeaders), 0L);
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void K0(int i6, P5.a errorCode) {
        m.f(errorCode, "errorCode");
        L5.d dVar = this.f3719v;
        String str = this.f3713p + '[' + i6 + "] onReset";
        dVar.i(new i(str, true, str, true, this, i6, errorCode), 0L);
    }

    public final boolean L0(int i6) {
        return i6 != 0 && (i6 & 1) == 0;
    }

    public final synchronized P5.h M0(int i6) {
        P5.h hVar;
        hVar = (P5.h) this.f3712o.remove(Integer.valueOf(i6));
        notifyAll();
        return hVar;
    }

    public final void N0() {
        synchronized (this) {
            long j6 = this.f3697B;
            long j7 = this.f3696A;
            if (j6 < j7) {
                return;
            }
            this.f3696A = j7 + 1;
            this.f3699D = System.nanoTime() + 1000000000;
            v vVar = v.f4429a;
            L5.d dVar = this.f3718u;
            String str = this.f3713p + " ping";
            dVar.i(new j(str, true, str, true, this), 0L);
        }
    }

    public final void O0(int i6) {
        this.f3714q = i6;
    }

    public final void P0(P5.l lVar) {
        m.f(lVar, "<set-?>");
        this.f3701F = lVar;
    }

    public final void Q0(P5.a statusCode) {
        m.f(statusCode, "statusCode");
        synchronized (this.f3707L) {
            synchronized (this) {
                if (this.f3716s) {
                    return;
                }
                this.f3716s = true;
                int i6 = this.f3714q;
                v vVar = v.f4429a;
                this.f3707L.x(i6, statusCode, I5.c.f2525a);
            }
        }
    }

    public final void R0(boolean z6, L5.e taskRunner) {
        m.f(taskRunner, "taskRunner");
        if (z6) {
            this.f3707L.h();
            this.f3707L.T(this.f3700E);
            if (this.f3700E.c() != 65535) {
                this.f3707L.V(0, r7 - 65535);
            }
        }
        L5.d dVarI = taskRunner.i();
        String str = this.f3713p;
        dVarI.i(new L5.c(this.f3708M, str, true, str, true), 0L);
    }

    public final synchronized void T0(long j6) {
        long j7 = this.f3702G + j6;
        this.f3702G = j7;
        long j8 = j7 - this.f3703H;
        if (j8 >= this.f3700E.c() / 2) {
            Z0(0, j8);
            this.f3703H += j8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f3707L.D());
        r6 = r2;
        r8.f3704I += r6;
        r4 = S4.v.f4429a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U0(int r9, boolean r10, W5.C0432h r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            P5.i r12 = r8.f3707L
            r12.i(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L6c
            monitor-enter(r8)
        L12:
            long r4 = r8.f3704I     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            long r6 = r8.f3705J     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.Map r2 = r8.f3712o     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            goto L12
        L2a:
            r9 = move-exception
            goto L6a
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L5d
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            P5.i r4 = r8.f3707L     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.D()     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.f3704I     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.f3704I = r4     // Catch: java.lang.Throwable -> L2a
            S4.v r4 = S4.v.f4429a     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            P5.i r4 = r8.f3707L
            if (r10 == 0) goto L58
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L58
            r5 = 1
            goto L59
        L58:
            r5 = r3
        L59:
            r4.i(r5, r9, r11, r2)
            goto Ld
        L5d:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L6a:
            monitor-exit(r8)
            throw r9
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: P5.e.U0(int, boolean, W5.h, long):void");
    }

    public final void V0(int i6, boolean z6, List alternating) {
        m.f(alternating, "alternating");
        this.f3707L.y(z6, i6, alternating);
    }

    public final void W0(boolean z6, int i6, int i7) throws IOException {
        try {
            this.f3707L.F(z6, i6, i7);
        } catch (IOException e6) {
            i0(e6);
        }
    }

    public final void X0(int i6, P5.a statusCode) {
        m.f(statusCode, "statusCode");
        this.f3707L.R(i6, statusCode);
    }

    public final void Y0(int i6, P5.a errorCode) {
        m.f(errorCode, "errorCode");
        L5.d dVar = this.f3718u;
        String str = this.f3713p + '[' + i6 + "] writeSynReset";
        dVar.i(new k(str, true, str, true, this, i6, errorCode), 0L);
    }

    public final void Z0(int i6, long j6) {
        L5.d dVar = this.f3718u;
        String str = this.f3713p + '[' + i6 + "] windowUpdate";
        dVar.i(new l(str, true, str, true, this, i6, j6), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        h0(P5.a.NO_ERROR, P5.a.CANCEL, null);
    }

    public final void flush() {
        this.f3707L.flush();
    }

    public final void h0(P5.a connectionCode, P5.a streamCode, IOException iOException) throws IOException {
        int i6;
        P5.h[] hVarArr;
        m.f(connectionCode, "connectionCode");
        m.f(streamCode, "streamCode");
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
        try {
            Q0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f3712o.isEmpty()) {
                    hVarArr = null;
                } else {
                    Object[] array = this.f3712o.values().toArray(new P5.h[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    hVarArr = (P5.h[]) array;
                    this.f3712o.clear();
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hVarArr != null) {
            for (P5.h hVar : hVarArr) {
                try {
                    hVar.d(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f3707L.close();
        } catch (IOException unused3) {
        }
        try {
            this.f3706K.close();
        } catch (IOException unused4) {
        }
        this.f3718u.n();
        this.f3719v.n();
        this.f3720w.n();
    }

    public final boolean j0() {
        return this.f3710m;
    }

    public final String n0() {
        return this.f3713p;
    }

    public final int p0() {
        return this.f3714q;
    }

    public final d w0() {
        return this.f3711n;
    }

    public final int x0() {
        return this.f3715r;
    }

    public final P5.l y0() {
        return this.f3700E;
    }

    public final P5.l z0() {
        return this.f3701F;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: P5.e$e, reason: collision with other inner class name */
    public final class C0077e implements g.c, InterfaceC1490a {

        /* renamed from: m, reason: collision with root package name */
        private final P5.g f3738m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ e f3739n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: P5.e$e$a */
        public static final class a extends L5.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f3740e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f3741f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ C0077e f3742g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ A f3743h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ boolean f3744i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ P5.l f3745j;

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ z f3746k;

            /* renamed from: l, reason: collision with root package name */
            final /* synthetic */ A f3747l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z6, String str2, boolean z7, C0077e c0077e, A a6, boolean z8, P5.l lVar, z zVar, A a7) {
                super(str2, z7);
                this.f3740e = str;
                this.f3741f = z6;
                this.f3742g = c0077e;
                this.f3743h = a6;
                this.f3744i = z8;
                this.f3745j = lVar;
                this.f3746k = zVar;
                this.f3747l = a7;
            }

            @Override // L5.a
            public long f() {
                this.f3742g.f3739n.w0().a(this.f3742g.f3739n, (P5.l) this.f3743h.f16152m);
                return -1L;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: P5.e$e$b */
        public static final class b extends L5.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f3748e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f3749f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ P5.h f3750g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ C0077e f3751h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ P5.h f3752i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f3753j;

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ List f3754k;

            /* renamed from: l, reason: collision with root package name */
            final /* synthetic */ boolean f3755l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z6, String str2, boolean z7, P5.h hVar, C0077e c0077e, P5.h hVar2, int i6, List list, boolean z8) {
                super(str2, z7);
                this.f3748e = str;
                this.f3749f = z6;
                this.f3750g = hVar;
                this.f3751h = c0077e;
                this.f3752i = hVar2;
                this.f3753j = i6;
                this.f3754k = list;
                this.f3755l = z8;
            }

            @Override // L5.a
            public long f() {
                try {
                    this.f3751h.f3739n.w0().b(this.f3750g);
                    return -1L;
                } catch (IOException e6) {
                    R5.j.f4344c.g().k("Http2Connection.Listener failure for " + this.f3751h.f3739n.n0(), 4, e6);
                    try {
                        this.f3750g.d(P5.a.PROTOCOL_ERROR, e6);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: P5.e$e$c */
        public static final class c extends L5.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f3756e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f3757f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ C0077e f3758g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f3759h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f3760i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z6, String str2, boolean z7, C0077e c0077e, int i6, int i7) {
                super(str2, z7);
                this.f3756e = str;
                this.f3757f = z6;
                this.f3758g = c0077e;
                this.f3759h = i6;
                this.f3760i = i7;
            }

            @Override // L5.a
            public long f() throws IOException {
                this.f3758g.f3739n.W0(true, this.f3759h, this.f3760i);
                return -1L;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: P5.e$e$d */
        public static final class d extends L5.a {

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f3761e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f3762f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ C0077e f3763g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ boolean f3764h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ P5.l f3765i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, boolean z6, String str2, boolean z7, C0077e c0077e, boolean z8, P5.l lVar) {
                super(str2, z7);
                this.f3761e = str;
                this.f3762f = z6;
                this.f3763g = c0077e;
                this.f3764h = z8;
                this.f3765i = lVar;
            }

            @Override // L5.a
            public long f() {
                this.f3763g.o(this.f3764h, this.f3765i);
                return -1L;
            }
        }

        public C0077e(e eVar, P5.g reader) {
            m.f(reader, "reader");
            this.f3739n = eVar;
            this.f3738m = reader;
        }

        @Override // P5.g.c
        public void e(boolean z6, int i6, int i7, List headerBlock) {
            m.f(headerBlock, "headerBlock");
            if (this.f3739n.L0(i6)) {
                this.f3739n.I0(i6, headerBlock, z6);
                return;
            }
            synchronized (this.f3739n) {
                P5.h hVarA0 = this.f3739n.A0(i6);
                if (hVarA0 != null) {
                    v vVar = v.f4429a;
                    hVarA0.x(I5.c.M(headerBlock), z6);
                    return;
                }
                if (this.f3739n.f3716s) {
                    return;
                }
                if (i6 <= this.f3739n.p0()) {
                    return;
                }
                if (i6 % 2 == this.f3739n.x0() % 2) {
                    return;
                }
                P5.h hVar = new P5.h(i6, this.f3739n, false, z6, I5.c.M(headerBlock));
                this.f3739n.O0(i6);
                this.f3739n.B0().put(Integer.valueOf(i6), hVar);
                L5.d dVarI = this.f3739n.f3717t.i();
                String str = this.f3739n.n0() + '[' + i6 + "] onStream";
                dVarI.i(new b(str, true, str, true, hVar, this, hVarA0, i6, headerBlock, z6), 0L);
            }
        }

        @Override // P5.g.c
        public void f(boolean z6, P5.l settings) {
            m.f(settings, "settings");
            L5.d dVar = this.f3739n.f3718u;
            String str = this.f3739n.n0() + " applyAndAckSettings";
            dVar.i(new d(str, true, str, true, this, z6, settings), 0L);
        }

        @Override // P5.g.c
        public void g(int i6, long j6) {
            if (i6 != 0) {
                P5.h hVarA0 = this.f3739n.A0(i6);
                if (hVarA0 != null) {
                    synchronized (hVarA0) {
                        hVarA0.a(j6);
                        v vVar = v.f4429a;
                    }
                    return;
                }
                return;
            }
            synchronized (this.f3739n) {
                e eVar = this.f3739n;
                eVar.f3705J = eVar.C0() + j6;
                e eVar2 = this.f3739n;
                if (eVar2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                eVar2.notifyAll();
                v vVar2 = v.f4429a;
            }
        }

        @Override // P5.g.c
        public void h(int i6, P5.a errorCode) {
            m.f(errorCode, "errorCode");
            if (this.f3739n.L0(i6)) {
                this.f3739n.K0(i6, errorCode);
                return;
            }
            P5.h hVarM0 = this.f3739n.M0(i6);
            if (hVarM0 != null) {
                hVarM0.y(errorCode);
            }
        }

        @Override // P5.g.c
        public void i(int i6, P5.a errorCode, W5.k debugData) {
            int i7;
            P5.h[] hVarArr;
            m.f(errorCode, "errorCode");
            m.f(debugData, "debugData");
            debugData.C();
            synchronized (this.f3739n) {
                Object[] array = this.f3739n.B0().values().toArray(new P5.h[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                hVarArr = (P5.h[]) array;
                this.f3739n.f3716s = true;
                v vVar = v.f4429a;
            }
            for (P5.h hVar : hVarArr) {
                if (hVar.j() > i6 && hVar.t()) {
                    hVar.y(P5.a.REFUSED_STREAM);
                    this.f3739n.M0(hVar.j());
                }
            }
        }

        @Override // g5.InterfaceC1490a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            p();
            return v.f4429a;
        }

        @Override // P5.g.c
        public void j(boolean z6, int i6, int i7) {
            if (!z6) {
                L5.d dVar = this.f3739n.f3718u;
                String str = this.f3739n.n0() + " ping";
                dVar.i(new c(str, true, str, true, this, i6, i7), 0L);
                return;
            }
            synchronized (this.f3739n) {
                try {
                    if (i6 == 1) {
                        this.f3739n.f3723z++;
                    } else if (i6 != 2) {
                        if (i6 == 3) {
                            this.f3739n.f3698C++;
                            e eVar = this.f3739n;
                            if (eVar == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                            eVar.notifyAll();
                        }
                        v vVar = v.f4429a;
                    } else {
                        this.f3739n.f3697B++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // P5.g.c
        public void l(int i6, int i7, List requestHeaders) throws Throwable {
            m.f(requestHeaders, "requestHeaders");
            this.f3739n.J0(i7, requestHeaders);
        }

        @Override // P5.g.c
        public void m(boolean z6, int i6, W5.j source, int i7) {
            m.f(source, "source");
            if (this.f3739n.L0(i6)) {
                this.f3739n.H0(i6, source, i7, z6);
                return;
            }
            P5.h hVarA0 = this.f3739n.A0(i6);
            if (hVarA0 == null) {
                this.f3739n.Y0(i6, P5.a.PROTOCOL_ERROR);
                long j6 = i7;
                this.f3739n.T0(j6);
                source.skip(j6);
                return;
            }
            hVarA0.w(source, i7);
            if (z6) {
                hVarA0.x(I5.c.f2526b, true);
            }
        }

        public final void o(boolean z6, P5.l settings) {
            P5.l lVar;
            P5.h[] hVarArr;
            m.f(settings, "settings");
            z zVar = new z();
            A a6 = new A();
            A a7 = new A();
            synchronized (this.f3739n.D0()) {
                synchronized (this.f3739n) {
                    try {
                        P5.l lVarZ0 = this.f3739n.z0();
                        if (z6) {
                            lVar = settings;
                        } else {
                            lVar = new P5.l();
                            lVar.g(lVarZ0);
                            lVar.g(settings);
                            v vVar = v.f4429a;
                        }
                        a7.f16152m = lVar;
                        long jC = lVar.c() - lVarZ0.c();
                        zVar.f16180m = jC;
                        if (jC == 0 || this.f3739n.B0().isEmpty()) {
                            hVarArr = null;
                        } else {
                            Object[] array = this.f3739n.B0().values().toArray(new P5.h[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            hVarArr = (P5.h[]) array;
                        }
                        a6.f16152m = hVarArr;
                        this.f3739n.P0((P5.l) a7.f16152m);
                        L5.d dVar = this.f3739n.f3720w;
                        String str = this.f3739n.n0() + " onSettings";
                        dVar.i(new a(str, true, str, true, this, a7, z6, settings, zVar, a6), 0L);
                        v vVar2 = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    this.f3739n.D0().f((P5.l) a7.f16152m);
                } catch (IOException e6) {
                    this.f3739n.i0(e6);
                }
                v vVar3 = v.f4429a;
            }
            Object obj = a6.f16152m;
            if (((P5.h[]) obj) != null) {
                P5.h[] hVarArr2 = (P5.h[]) obj;
                m.c(hVarArr2);
                for (P5.h hVar : hVarArr2) {
                    synchronized (hVar) {
                        hVar.a(zVar.f16180m);
                        v vVar4 = v.f4429a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [P5.a] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [P5.g, java.io.Closeable] */
        public void p() throws Throwable {
            P5.a aVar;
            P5.a aVar2 = P5.a.INTERNAL_ERROR;
            IOException e6 = null;
            try {
                try {
                    this.f3738m.i(this);
                    while (this.f3738m.h(false, this)) {
                    }
                    P5.a aVar3 = P5.a.NO_ERROR;
                    try {
                        this.f3739n.h0(aVar3, P5.a.CANCEL, null);
                        aVar = aVar3;
                    } catch (IOException e7) {
                        e6 = e7;
                        P5.a aVar4 = P5.a.PROTOCOL_ERROR;
                        e eVar = this.f3739n;
                        eVar.h0(aVar4, aVar4, e6);
                        aVar = eVar;
                        aVar2 = this.f3738m;
                        I5.c.j(aVar2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f3739n.h0(aVar, aVar2, e6);
                    I5.c.j(this.f3738m);
                    throw th;
                }
            } catch (IOException e8) {
                e6 = e8;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVar2;
                this.f3739n.h0(aVar, aVar2, e6);
                I5.c.j(this.f3738m);
                throw th;
            }
            aVar2 = this.f3738m;
            I5.c.j(aVar2);
        }

        @Override // P5.g.c
        public void b() {
        }

        @Override // P5.g.c
        public void k(int i6, int i7, int i8, boolean z6) {
        }
    }
}
