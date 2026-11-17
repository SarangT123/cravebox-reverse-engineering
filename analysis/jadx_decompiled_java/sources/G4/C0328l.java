package G4;

import x4.InterfaceC2050b;
import x4.InterfaceC2053e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0328l extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1693n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2050b f1694o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.l$a */
    static final class a extends B4.a {

        /* renamed from: r, reason: collision with root package name */
        final InterfaceC2053e f1695r;

        /* renamed from: s, reason: collision with root package name */
        final InterfaceC2050b f1696s;

        /* renamed from: t, reason: collision with root package name */
        Object f1697t;

        /* renamed from: u, reason: collision with root package name */
        boolean f1698u;

        a(u4.q qVar, InterfaceC2053e interfaceC2053e, InterfaceC2050b interfaceC2050b) {
            super(qVar);
            this.f1695r = interfaceC2053e;
            this.f1696s = interfaceC2050b;
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f174p) {
                return;
            }
            if (this.f175q != 0) {
                this.f171m.d(obj);
                return;
            }
            try {
                Object objApply = this.f1695r.apply(obj);
                if (this.f1698u) {
                    boolean zTest = this.f1696s.test(this.f1697t, objApply);
                    this.f1697t = objApply;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.f1698u = true;
                    this.f1697t = objApply;
                }
                this.f171m.d(obj);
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
            while (true) {
                Object objPoll = this.f173o.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.f1695r.apply(objPoll);
                if (!this.f1698u) {
                    this.f1698u = true;
                    this.f1697t = objApply;
                    return objPoll;
                }
                if (!this.f1696s.test(this.f1697t, objApply)) {
                    this.f1697t = objApply;
                    return objPoll;
                }
                this.f1697t = objApply;
            }
        }
    }

    public C0328l(u4.o oVar, InterfaceC2053e interfaceC2053e, InterfaceC2050b interfaceC2050b) {
        super(oVar);
        this.f1693n = interfaceC2053e;
        this.f1694o = interfaceC2050b;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1693n, this.f1694o));
    }
}
