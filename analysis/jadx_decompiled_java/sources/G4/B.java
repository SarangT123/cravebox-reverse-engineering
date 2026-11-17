package G4;

import u4.AbstractC1983b;
import u4.InterfaceC1984c;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B extends AbstractC1983b implements A4.b {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1408m;

    public B(u4.o oVar) {
        this.f1408m = oVar;
    }

    @Override // A4.b
    public u4.l b() {
        return P4.a.n(new A(this.f1408m));
    }

    @Override // u4.AbstractC1983b
    public void n(InterfaceC1984c interfaceC1984c) {
        this.f1408m.a(new a(interfaceC1984c));
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final InterfaceC1984c f1409m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1410n;

        a(InterfaceC1984c interfaceC1984c) {
            this.f1409m = interfaceC1984c;
        }

        @Override // u4.q
        public void b() {
            this.f1409m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1410n = interfaceC2005c;
            this.f1409m.c(this);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1410n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1410n.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1409m.onError(th);
        }

        @Override // u4.q
        public void d(Object obj) {
        }
    }
}
