package G4;

import x4.InterfaceC2053e;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1418n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends B4.a {

        /* renamed from: r, reason: collision with root package name */
        final InterfaceC2053e f1419r;

        a(u4.q qVar, InterfaceC2053e interfaceC2053e) {
            super(qVar);
            this.f1419r = interfaceC2053e;
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f174p) {
                return;
            }
            if (this.f175q != 0) {
                this.f171m.d(null);
                return;
            }
            try {
                this.f171m.d(AbstractC2161b.e(this.f1419r.apply(obj), "The mapper function returned a null value."));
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
            Object objPoll = this.f173o.poll();
            if (objPoll != null) {
                return AbstractC2161b.e(this.f1419r.apply(objPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    public E(u4.o oVar, InterfaceC2053e interfaceC2053e) {
        super(oVar);
        this.f1418n = interfaceC2053e;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1418n));
    }
}
