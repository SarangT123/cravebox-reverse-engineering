package G4;

import io.reactivex.exceptions.CompositeException;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0330n extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f1705n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2052d f1706o;

    /* renamed from: p, reason: collision with root package name */
    final InterfaceC2049a f1707p;

    /* renamed from: q, reason: collision with root package name */
    final InterfaceC2049a f1708q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.n$a */
    static final class a implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1709m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2052d f1710n;

        /* renamed from: o, reason: collision with root package name */
        final InterfaceC2052d f1711o;

        /* renamed from: p, reason: collision with root package name */
        final InterfaceC2049a f1712p;

        /* renamed from: q, reason: collision with root package name */
        final InterfaceC2049a f1713q;

        /* renamed from: r, reason: collision with root package name */
        InterfaceC2005c f1714r;

        /* renamed from: s, reason: collision with root package name */
        boolean f1715s;

        a(u4.q qVar, InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
            this.f1709m = qVar;
            this.f1710n = interfaceC2052d;
            this.f1711o = interfaceC2052d2;
            this.f1712p = interfaceC2049a;
            this.f1713q = interfaceC2049a2;
        }

        @Override // u4.q
        public void b() {
            if (this.f1715s) {
                return;
            }
            try {
                this.f1712p.run();
                this.f1715s = true;
                this.f1709m.b();
                try {
                    this.f1713q.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                onError(th2);
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1714r, interfaceC2005c)) {
                this.f1714r = interfaceC2005c;
                this.f1709m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1715s) {
                return;
            }
            try {
                this.f1710n.accept(obj);
                this.f1709m.d(obj);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1714r.dispose();
                onError(th);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1714r.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1714r.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1715s) {
                P4.a.q(th);
                return;
            }
            this.f1715s = true;
            try {
                this.f1711o.accept(th);
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                th = new CompositeException(th, th2);
            }
            this.f1709m.onError(th);
            try {
                this.f1713q.run();
            } catch (Throwable th3) {
                AbstractC2033a.a(th3);
                P4.a.q(th3);
            }
        }
    }

    public C0330n(u4.o oVar, InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2) {
        super(oVar);
        this.f1705n = interfaceC2052d;
        this.f1706o = interfaceC2052d2;
        this.f1707p = interfaceC2049a;
        this.f1708q = interfaceC2049a2;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1705n, this.f1706o, this.f1707p, this.f1708q));
    }
}
