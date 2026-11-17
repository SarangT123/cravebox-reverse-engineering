package O4;

import M4.h;
import u4.q;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements q, InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final q f3568m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f3569n;

    /* renamed from: o, reason: collision with root package name */
    InterfaceC2005c f3570o;

    /* renamed from: p, reason: collision with root package name */
    boolean f3571p;

    /* renamed from: q, reason: collision with root package name */
    M4.a f3572q;

    /* renamed from: r, reason: collision with root package name */
    volatile boolean f3573r;

    public c(q qVar) {
        this(qVar, false);
    }

    void a() {
        M4.a aVar;
        do {
            synchronized (this) {
                try {
                    aVar = this.f3572q;
                    if (aVar == null) {
                        this.f3571p = false;
                        return;
                    }
                    this.f3572q = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!aVar.a(this.f3568m));
    }

    @Override // u4.q
    public void b() {
        if (this.f3573r) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f3573r) {
                    return;
                }
                if (!this.f3571p) {
                    this.f3573r = true;
                    this.f3571p = true;
                    this.f3568m.b();
                } else {
                    M4.a aVar = this.f3572q;
                    if (aVar == null) {
                        aVar = new M4.a(4);
                        this.f3572q = aVar;
                    }
                    aVar.b(h.j());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        if (EnumC2134c.r(this.f3570o, interfaceC2005c)) {
            this.f3570o = interfaceC2005c;
            this.f3568m.c(this);
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        if (this.f3573r) {
            return;
        }
        if (obj == null) {
            this.f3570o.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f3573r) {
                    return;
                }
                if (!this.f3571p) {
                    this.f3571p = true;
                    this.f3568m.d(obj);
                    a();
                } else {
                    M4.a aVar = this.f3572q;
                    if (aVar == null) {
                        aVar = new M4.a(4);
                        this.f3572q = aVar;
                    }
                    aVar.b(h.o(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        this.f3570o.dispose();
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f3570o.e();
    }

    @Override // u4.q
    public void onError(Throwable th) {
        if (this.f3573r) {
            P4.a.q(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z6 = true;
                if (!this.f3573r) {
                    if (this.f3571p) {
                        this.f3573r = true;
                        M4.a aVar = this.f3572q;
                        if (aVar == null) {
                            aVar = new M4.a(4);
                            this.f3572q = aVar;
                        }
                        Object objN = h.n(th);
                        if (this.f3569n) {
                            aVar.b(objN);
                        } else {
                            aVar.d(objN);
                        }
                        return;
                    }
                    this.f3573r = true;
                    this.f3571p = true;
                    z6 = false;
                }
                if (z6) {
                    P4.a.q(th);
                } else {
                    this.f3568m.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public c(q qVar, boolean z6) {
        this.f3568m = qVar;
        this.f3569n = z6;
    }
}
