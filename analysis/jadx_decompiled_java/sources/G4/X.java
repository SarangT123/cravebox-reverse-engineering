package G4;

import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2055g;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2055g f1557n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1558m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2055g f1559n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1560o;

        /* renamed from: p, reason: collision with root package name */
        boolean f1561p;

        a(u4.q qVar, InterfaceC2055g interfaceC2055g) {
            this.f1558m = qVar;
            this.f1559n = interfaceC2055g;
        }

        @Override // u4.q
        public void b() {
            if (this.f1561p) {
                return;
            }
            this.f1561p = true;
            this.f1558m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1560o, interfaceC2005c)) {
                this.f1560o = interfaceC2005c;
                this.f1558m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1561p) {
                return;
            }
            try {
                if (this.f1559n.test(obj)) {
                    this.f1558m.d(obj);
                    return;
                }
                this.f1561p = true;
                this.f1560o.dispose();
                this.f1558m.b();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1560o.dispose();
                onError(th);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1560o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1560o.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1561p) {
                P4.a.q(th);
            } else {
                this.f1561p = true;
                this.f1558m.onError(th);
            }
        }
    }

    public X(u4.o oVar, InterfaceC2055g interfaceC2055g) {
        super(oVar);
        this.f1557n = interfaceC2055g;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1557n));
    }
}
