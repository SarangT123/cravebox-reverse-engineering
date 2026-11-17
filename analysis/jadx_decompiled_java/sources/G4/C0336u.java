package G4;

import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0336u extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2055g f1746n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.u$a */
    static final class a extends B4.a {

        /* renamed from: r, reason: collision with root package name */
        final InterfaceC2055g f1747r;

        a(u4.q qVar, InterfaceC2055g interfaceC2055g) {
            super(qVar);
            this.f1747r = interfaceC2055g;
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f175q != 0) {
                this.f171m.d(null);
                return;
            }
            try {
                if (this.f1747r.test(obj)) {
                    this.f171m.d(obj);
                }
            } catch (Throwable th) {
                g(th);
            }
        }

        @Override // A4.d
        public int j(int i6) {
            return h(i6);
        }

        @Override // A4.h
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.f173o.poll();
                if (objPoll == null) {
                    break;
                }
            } while (!this.f1747r.test(objPoll));
            return objPoll;
        }
    }

    public C0336u(u4.o oVar, InterfaceC2055g interfaceC2055g) {
        super(oVar);
        this.f1746n = interfaceC2055g;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1746n));
    }
}
