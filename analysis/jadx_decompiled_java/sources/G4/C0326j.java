package G4;

import java.util.concurrent.TimeUnit;
import u4.r;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0326j extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final long f1671n;

    /* renamed from: o, reason: collision with root package name */
    final TimeUnit f1672o;

    /* renamed from: p, reason: collision with root package name */
    final u4.r f1673p;

    /* renamed from: q, reason: collision with root package name */
    final boolean f1674q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.j$a */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1675m;

        /* renamed from: n, reason: collision with root package name */
        final long f1676n;

        /* renamed from: o, reason: collision with root package name */
        final TimeUnit f1677o;

        /* renamed from: p, reason: collision with root package name */
        final r.c f1678p;

        /* renamed from: q, reason: collision with root package name */
        final boolean f1679q;

        /* renamed from: r, reason: collision with root package name */
        InterfaceC2005c f1680r;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.j$a$a, reason: collision with other inner class name */
        final class RunnableC0037a implements Runnable {
            RunnableC0037a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f1675m.b();
                } finally {
                    a.this.f1678p.dispose();
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.j$a$b */
        final class b implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            private final Throwable f1682m;

            b(Throwable th) {
                this.f1682m = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f1675m.onError(this.f1682m);
                } finally {
                    a.this.f1678p.dispose();
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.j$a$c */
        final class c implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            private final Object f1684m;

            c(Object obj) {
                this.f1684m = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1675m.d(this.f1684m);
            }
        }

        a(u4.q qVar, long j6, TimeUnit timeUnit, r.c cVar, boolean z6) {
            this.f1675m = qVar;
            this.f1676n = j6;
            this.f1677o = timeUnit;
            this.f1678p = cVar;
            this.f1679q = z6;
        }

        @Override // u4.q
        public void b() {
            this.f1678p.c(new RunnableC0037a(), this.f1676n, this.f1677o);
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1680r, interfaceC2005c)) {
                this.f1680r = interfaceC2005c;
                this.f1675m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1678p.c(new c(obj), this.f1676n, this.f1677o);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1680r.dispose();
            this.f1678p.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1678p.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1678p.c(new b(th), this.f1679q ? this.f1676n : 0L, this.f1677o);
        }
    }

    public C0326j(u4.o oVar, long j6, TimeUnit timeUnit, u4.r rVar, boolean z6) {
        super(oVar);
        this.f1671n = j6;
        this.f1672o = timeUnit;
        this.f1673p = rVar;
        this.f1674q = z6;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(this.f1674q ? qVar : new O4.c(qVar), this.f1671n, this.f1672o, this.f1673p.a(), this.f1674q));
    }
}
