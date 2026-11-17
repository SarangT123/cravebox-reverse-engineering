package G4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class T extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1522n;

    /* renamed from: o, reason: collision with root package name */
    final int f1523o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f1524p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final b f1525m;

        /* renamed from: n, reason: collision with root package name */
        final long f1526n;

        /* renamed from: o, reason: collision with root package name */
        final int f1527o;

        /* renamed from: p, reason: collision with root package name */
        volatile A4.h f1528p;

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f1529q;

        a(b bVar, long j6, int i6) {
            this.f1525m = bVar;
            this.f1526n = j6;
            this.f1527o = i6;
        }

        public void a() {
            EnumC2134c.i(this);
        }

        @Override // u4.q
        public void b() {
            if (this.f1526n == this.f1525m.f1540v) {
                this.f1529q = true;
                this.f1525m.f();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c)) {
                if (interfaceC2005c instanceof A4.c) {
                    A4.c cVar = (A4.c) interfaceC2005c;
                    int iJ = cVar.j(7);
                    if (iJ == 1) {
                        this.f1528p = cVar;
                        this.f1529q = true;
                        this.f1525m.f();
                        return;
                    } else if (iJ == 2) {
                        this.f1528p = cVar;
                        return;
                    }
                }
                this.f1528p = new I4.c(this.f1527o);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1526n == this.f1525m.f1540v) {
                if (obj != null) {
                    this.f1528p.offer(obj);
                }
                this.f1525m.f();
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1525m.g(this, th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicInteger implements u4.q, InterfaceC2005c {

        /* renamed from: w, reason: collision with root package name */
        static final a f1530w;

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1531m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1532n;

        /* renamed from: o, reason: collision with root package name */
        final int f1533o;

        /* renamed from: p, reason: collision with root package name */
        final boolean f1534p;

        /* renamed from: r, reason: collision with root package name */
        volatile boolean f1536r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f1537s;

        /* renamed from: t, reason: collision with root package name */
        InterfaceC2005c f1538t;

        /* renamed from: v, reason: collision with root package name */
        volatile long f1540v;

        /* renamed from: u, reason: collision with root package name */
        final AtomicReference f1539u = new AtomicReference();

        /* renamed from: q, reason: collision with root package name */
        final M4.b f1535q = new M4.b();

        static {
            a aVar = new a(null, -1L, 1);
            f1530w = aVar;
            aVar.a();
        }

        b(u4.q qVar, InterfaceC2053e interfaceC2053e, int i6, boolean z6) {
            this.f1531m = qVar;
            this.f1532n = interfaceC2053e;
            this.f1533o = i6;
            this.f1534p = z6;
        }

        void a() {
            a aVar;
            a aVar2 = (a) this.f1539u.get();
            a aVar3 = f1530w;
            if (aVar2 == aVar3 || (aVar = (a) this.f1539u.getAndSet(aVar3)) == aVar3 || aVar == null) {
                return;
            }
            aVar.a();
        }

        @Override // u4.q
        public void b() {
            if (this.f1536r) {
                return;
            }
            this.f1536r = true;
            f();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1538t, interfaceC2005c)) {
                this.f1538t = interfaceC2005c;
                this.f1531m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            a aVar;
            long j6 = this.f1540v + 1;
            this.f1540v = j6;
            a aVar2 = (a) this.f1539u.get();
            if (aVar2 != null) {
                aVar2.a();
            }
            try {
                u4.o oVar = (u4.o) AbstractC2161b.e(this.f1532n.apply(obj), "The ObservableSource returned is null");
                a aVar3 = new a(this, j6, this.f1533o);
                do {
                    aVar = (a) this.f1539u.get();
                    if (aVar == f1530w) {
                        return;
                    }
                } while (!com.facebook.jni.a.a(this.f1539u, aVar, aVar3));
                oVar.a(aVar3);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1538t.dispose();
                onError(th);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f1537s) {
                return;
            }
            this.f1537s = true;
            this.f1538t.dispose();
            a();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1537s;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x0010 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:94:0x00ee A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void f() {
            /*
                Method dump skipped, instructions count: 246
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: G4.T.b.f():void");
        }

        void g(a aVar, Throwable th) {
            if (aVar.f1526n != this.f1540v || !this.f1535q.a(th)) {
                P4.a.q(th);
                return;
            }
            if (!this.f1534p) {
                this.f1538t.dispose();
                this.f1536r = true;
            }
            aVar.f1529q = true;
            f();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1536r || !this.f1535q.a(th)) {
                P4.a.q(th);
                return;
            }
            if (!this.f1534p) {
                a();
            }
            this.f1536r = true;
            f();
        }
    }

    public T(u4.o oVar, InterfaceC2053e interfaceC2053e, int i6, boolean z6) {
        super(oVar);
        this.f1522n = interfaceC2053e;
        this.f1523o = i6;
        this.f1524p = z6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        if (P.b(this.f1579m, qVar, this.f1522n)) {
            return;
        }
        this.f1579m.a(new b(qVar, this.f1522n, this.f1523o, this.f1524p));
    }
}
