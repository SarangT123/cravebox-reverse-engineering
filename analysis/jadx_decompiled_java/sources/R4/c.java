package R4;

import M4.a;
import M4.h;
import u4.q;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c extends d implements a.InterfaceC0068a {

    /* renamed from: m, reason: collision with root package name */
    final d f4297m;

    /* renamed from: n, reason: collision with root package name */
    boolean f4298n;

    /* renamed from: o, reason: collision with root package name */
    M4.a f4299o;

    /* renamed from: p, reason: collision with root package name */
    volatile boolean f4300p;

    c(d dVar) {
        this.f4297m = dVar;
    }

    void H0() {
        M4.a aVar;
        while (true) {
            synchronized (this) {
                try {
                    aVar = this.f4299o;
                    if (aVar == null) {
                        this.f4298n = false;
                        return;
                    }
                    this.f4299o = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aVar.c(this);
        }
    }

    @Override // u4.q
    public void b() {
        if (this.f4300p) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f4300p) {
                    return;
                }
                this.f4300p = true;
                if (!this.f4298n) {
                    this.f4298n = true;
                    this.f4297m.b();
                    return;
                }
                M4.a aVar = this.f4299o;
                if (aVar == null) {
                    aVar = new M4.a(4);
                    this.f4299o = aVar;
                }
                aVar.b(h.j());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        boolean z6 = true;
        if (!this.f4300p) {
            synchronized (this) {
                try {
                    if (!this.f4300p) {
                        if (this.f4298n) {
                            M4.a aVar = this.f4299o;
                            if (aVar == null) {
                                aVar = new M4.a(4);
                                this.f4299o = aVar;
                            }
                            aVar.b(h.m(interfaceC2005c));
                            return;
                        }
                        this.f4298n = true;
                        z6 = false;
                    }
                } finally {
                }
            }
        }
        if (z6) {
            interfaceC2005c.dispose();
        } else {
            this.f4297m.c(interfaceC2005c);
            H0();
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        if (this.f4300p) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f4300p) {
                    return;
                }
                if (!this.f4298n) {
                    this.f4298n = true;
                    this.f4297m.d(obj);
                    H0();
                } else {
                    M4.a aVar = this.f4299o;
                    if (aVar == null) {
                        aVar = new M4.a(4);
                        this.f4299o = aVar;
                    }
                    aVar.b(h.o(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u4.l
    protected void n0(q qVar) {
        this.f4297m.a(qVar);
    }

    @Override // u4.q
    public void onError(Throwable th) {
        if (this.f4300p) {
            P4.a.q(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z6 = true;
                if (!this.f4300p) {
                    this.f4300p = true;
                    if (this.f4298n) {
                        M4.a aVar = this.f4299o;
                        if (aVar == null) {
                            aVar = new M4.a(4);
                            this.f4299o = aVar;
                        }
                        aVar.d(h.n(th));
                        return;
                    }
                    this.f4298n = true;
                    z6 = false;
                }
                if (z6) {
                    P4.a.q(th);
                } else {
                    this.f4297m.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // M4.a.InterfaceC0068a, x4.InterfaceC2055g
    public boolean test(Object obj) {
        return h.i(obj, this.f4297m);
    }
}
