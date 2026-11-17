package k4;

import java.util.concurrent.TimeUnit;
import m4.AbstractC1692D;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1627A {

    /* renamed from: a, reason: collision with root package name */
    final u4.r f16042a;

    /* renamed from: b, reason: collision with root package name */
    final u4.p f16043b;

    /* renamed from: c, reason: collision with root package name */
    final u4.p f16044c = new e();

    /* renamed from: d, reason: collision with root package name */
    private final u4.p f16045d = new g();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$a */
    class a implements u4.p {

        /* renamed from: b, reason: collision with root package name */
        final u4.l f16047b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ u4.r f16050e;

        /* renamed from: a, reason: collision with root package name */
        final InterfaceC2053e f16046a = C1627A.g();

        /* renamed from: c, reason: collision with root package name */
        final InterfaceC2053e f16048c = new C0242a();

        /* renamed from: d, reason: collision with root package name */
        final InterfaceC2053e f16049d = new b();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$a$a, reason: collision with other inner class name */
        class C0242a implements InterfaceC2053e {
            C0242a() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public u4.l apply(q qVar) {
                return a.this.f16047b;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$a$b */
        class b implements InterfaceC2053e {
            b() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public u4.l apply(u4.l lVar) {
                return lVar.s0(1L);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$a$c */
        class c implements InterfaceC2053e {
            c() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public u4.o apply(u4.l lVar) {
                return lVar.D0(lVar.q0(a.this.f16048c)).J(a.this.f16049d).U(a.this.f16046a);
            }
        }

        a(u4.r rVar) {
            this.f16050e = rVar;
            this.f16047b = u4.l.A0(10L, TimeUnit.SECONDS, rVar);
        }

        @Override // u4.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.l a(u4.l lVar) {
            return lVar.b0(new c());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$b */
    class b implements u4.p {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f16055a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f16056b;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$b$a */
        class a implements InterfaceC2053e {
            a() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public u4.o apply(u4.l lVar) {
                b bVar = b.this;
                return lVar.q(bVar.f16056b, TimeUnit.MILLISECONDS, C1627A.this.f16042a);
            }
        }

        b(int i6, long j6) {
            this.f16055a = i6;
            this.f16056b = j6;
        }

        @Override // u4.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.l a(u4.l lVar) {
            return lVar.t0(this.f16055a, TimeUnit.MILLISECONDS, C1627A.this.f16042a).c0(new a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$c */
    class c implements u4.p {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u4.p f16059a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$c$a */
        class a implements InterfaceC2053e {
            a() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public u4.l apply(N4.b bVar) {
                return bVar.k(c.this.f16059a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$c$b */
        class b implements InterfaceC2053e {
            b() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String apply(q qVar) {
                return qVar.d().getAddress();
            }
        }

        c(u4.p pVar) {
            this.f16059a = pVar;
        }

        @Override // u4.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.l a(u4.l lVar) {
            return lVar.P(new b()).J(new a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$d */
    class d implements InterfaceC2053e {
        d() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public q apply(q qVar) {
            return new q(qVar.d(), qVar.e(), qVar.g(), qVar.c(), n4.c.CALLBACK_TYPE_FIRST_MATCH, qVar.h());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$e */
    class e implements u4.p {
        e() {
        }

        @Override // u4.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.l a(u4.l lVar) {
            return lVar.o(10L, TimeUnit.SECONDS, C1627A.this.f16042a).U(C1627A.h());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$f */
    class f implements InterfaceC2053e {
        f() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public q apply(q qVar) {
            return new q(qVar.d(), qVar.e(), qVar.g(), qVar.c(), n4.c.CALLBACK_TYPE_MATCH_LOST, qVar.h());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k4.A$g */
    class g implements u4.p {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: k4.A$g$a */
        class a implements InterfaceC2053e {
            a() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public u4.l apply(u4.l lVar) {
                return u4.l.V(lVar.k(C1627A.this.f16043b), lVar.k(C1627A.this.f16044c));
            }
        }

        g() {
        }

        @Override // u4.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.l a(u4.l lVar) {
            return lVar.b0(new a());
        }
    }

    public C1627A(u4.r rVar) {
        this.f16042a = rVar;
        this.f16043b = new a(rVar);
    }

    private u4.p c(int i6) {
        return new b(i6, Math.max(TimeUnit.SECONDS.toMillis(5L) - i6, 0L));
    }

    private u4.p d() {
        return c(2500);
    }

    private u4.p e() {
        return c(500);
    }

    private static u4.p f(u4.p pVar) {
        return new c(pVar);
    }

    static InterfaceC2053e g() {
        return new d();
    }

    static InterfaceC2053e h() {
        return new f();
    }

    u4.p a(int i6) {
        return i6 != 2 ? i6 != 4 ? i6 != 6 ? AbstractC1692D.a() : f(this.f16045d) : f(this.f16044c) : f(this.f16043b);
    }

    u4.p b(int i6) {
        if (i6 == -1) {
            f4.p.r("Cannot emulate opportunistic scan mode since it is OS dependent - fallthrough to low power", new Object[0]);
        } else if (i6 != 0) {
            return i6 != 1 ? AbstractC1692D.a() : d();
        }
        return e();
    }
}
