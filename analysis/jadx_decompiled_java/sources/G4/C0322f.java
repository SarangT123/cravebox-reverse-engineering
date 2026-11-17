package G4;

import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0322f extends u4.s implements A4.b {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1649m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.f$a */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1650m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1651n;

        /* renamed from: o, reason: collision with root package name */
        long f1652o;

        a(u4.u uVar) {
            this.f1650m = uVar;
        }

        @Override // u4.q
        public void b() {
            this.f1651n = EnumC2134c.DISPOSED;
            this.f1650m.a(Long.valueOf(this.f1652o));
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1651n, interfaceC2005c)) {
                this.f1651n = interfaceC2005c;
                this.f1650m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1652o++;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1651n.dispose();
            this.f1651n = EnumC2134c.DISPOSED;
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1651n.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1651n = EnumC2134c.DISPOSED;
            this.f1650m.onError(th);
        }
    }

    public C0322f(u4.o oVar) {
        this.f1649m = oVar;
    }

    @Override // u4.s
    public void B(u4.u uVar) {
        this.f1649m.a(new a(uVar));
    }

    @Override // A4.b
    public u4.l b() {
        return P4.a.n(new C0321e(this.f1649m));
    }
}
