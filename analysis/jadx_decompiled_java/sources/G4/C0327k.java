package G4;

import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0327k extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1686m;

    /* renamed from: n, reason: collision with root package name */
    final u4.o f1687n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.k$a */
    final class a implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final y4.g f1688m;

        /* renamed from: n, reason: collision with root package name */
        final u4.q f1689n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1690o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.k$a$a, reason: collision with other inner class name */
        final class C0038a implements u4.q {
            C0038a() {
            }

            @Override // u4.q
            public void b() {
                a.this.f1689n.b();
            }

            @Override // u4.q
            public void c(InterfaceC2005c interfaceC2005c) {
                a.this.f1688m.b(interfaceC2005c);
            }

            @Override // u4.q
            public void d(Object obj) {
                a.this.f1689n.d(obj);
            }

            @Override // u4.q
            public void onError(Throwable th) {
                a.this.f1689n.onError(th);
            }
        }

        a(y4.g gVar, u4.q qVar) {
            this.f1688m = gVar;
            this.f1689n = qVar;
        }

        @Override // u4.q
        public void b() {
            if (this.f1690o) {
                return;
            }
            this.f1690o = true;
            C0327k.this.f1686m.a(new C0038a());
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1688m.b(interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            b();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1690o) {
                P4.a.q(th);
            } else {
                this.f1690o = true;
                this.f1689n.onError(th);
            }
        }
    }

    public C0327k(u4.o oVar, u4.o oVar2) {
        this.f1686m = oVar;
        this.f1687n = oVar2;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        y4.g gVar = new y4.g();
        qVar.c(gVar);
        this.f1687n.a(new a(gVar, qVar));
    }
}
