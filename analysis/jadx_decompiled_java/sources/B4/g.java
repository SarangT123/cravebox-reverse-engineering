package B4;

import u4.q;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements q, InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final q f182m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f183n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2049a f184o;

    /* renamed from: p, reason: collision with root package name */
    InterfaceC2005c f185p;

    public g(q qVar, InterfaceC2052d interfaceC2052d, InterfaceC2049a interfaceC2049a) {
        this.f182m = qVar;
        this.f183n = interfaceC2052d;
        this.f184o = interfaceC2049a;
    }

    @Override // u4.q
    public void b() {
        InterfaceC2005c interfaceC2005c = this.f185p;
        EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
        if (interfaceC2005c != enumC2134c) {
            this.f185p = enumC2134c;
            this.f182m.b();
        }
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        try {
            this.f183n.accept(interfaceC2005c);
            if (EnumC2134c.r(this.f185p, interfaceC2005c)) {
                this.f185p = interfaceC2005c;
                this.f182m.c(this);
            }
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            interfaceC2005c.dispose();
            this.f185p = EnumC2134c.DISPOSED;
            EnumC2135d.n(th, this.f182m);
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        this.f182m.d(obj);
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        InterfaceC2005c interfaceC2005c = this.f185p;
        EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
        if (interfaceC2005c != enumC2134c) {
            this.f185p = enumC2134c;
            try {
                this.f184o.run();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                P4.a.q(th);
            }
            interfaceC2005c.dispose();
        }
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f185p.e();
    }

    @Override // u4.q
    public void onError(Throwable th) {
        InterfaceC2005c interfaceC2005c = this.f185p;
        EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
        if (interfaceC2005c == enumC2134c) {
            P4.a.q(th);
        } else {
            this.f185p = enumC2134c;
            this.f182m.onError(th);
        }
    }
}
