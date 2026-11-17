package C4;

import io.reactivex.exceptions.CompositeException;
import u4.AbstractC1983b;
import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends AbstractC1983b {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC1985d f268m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f269n;

    /* renamed from: o, reason: collision with root package name */
    final InterfaceC2052d f270o;

    /* renamed from: p, reason: collision with root package name */
    final InterfaceC2049a f271p;

    /* renamed from: q, reason: collision with root package name */
    final InterfaceC2049a f272q;

    /* renamed from: r, reason: collision with root package name */
    final InterfaceC2049a f273r;

    /* renamed from: s, reason: collision with root package name */
    final InterfaceC2049a f274s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a implements InterfaceC1984c, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final InterfaceC1984c f275m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f276n;

        a(InterfaceC1984c interfaceC1984c) {
            this.f275m = interfaceC1984c;
        }

        void a() {
            try {
                f.this.f273r.run();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                P4.a.q(th);
            }
        }

        @Override // u4.InterfaceC1984c
        public void b() {
            if (this.f276n == EnumC2134c.DISPOSED) {
                return;
            }
            try {
                f.this.f271p.run();
                f.this.f272q.run();
                this.f275m.b();
                a();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f275m.onError(th);
            }
        }

        @Override // u4.InterfaceC1984c
        public void c(InterfaceC2005c interfaceC2005c) {
            try {
                f.this.f269n.accept(interfaceC2005c);
                if (EnumC2134c.r(this.f276n, interfaceC2005c)) {
                    this.f276n = interfaceC2005c;
                    this.f275m.c(this);
                }
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                interfaceC2005c.dispose();
                this.f276n = EnumC2134c.DISPOSED;
                EnumC2135d.m(th, this.f275m);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            try {
                f.this.f274s.run();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                P4.a.q(th);
            }
            this.f276n.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f276n.e();
        }

        @Override // u4.InterfaceC1984c
        public void onError(Throwable th) {
            if (this.f276n == EnumC2134c.DISPOSED) {
                P4.a.q(th);
                return;
            }
            try {
                f.this.f270o.accept(th);
                f.this.f272q.run();
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                th = new CompositeException(th, th2);
            }
            this.f275m.onError(th);
            a();
        }
    }

    public f(InterfaceC1985d interfaceC1985d, InterfaceC2052d interfaceC2052d, InterfaceC2052d interfaceC2052d2, InterfaceC2049a interfaceC2049a, InterfaceC2049a interfaceC2049a2, InterfaceC2049a interfaceC2049a3, InterfaceC2049a interfaceC2049a4) {
        this.f268m = interfaceC1985d;
        this.f269n = interfaceC2052d;
        this.f270o = interfaceC2052d2;
        this.f271p = interfaceC2049a;
        this.f272q = interfaceC2049a2;
        this.f273r = interfaceC2049a3;
        this.f274s = interfaceC2049a4;
    }

    @Override // u4.AbstractC1983b
    protected void n(InterfaceC1984c interfaceC1984c) {
        this.f268m.a(new a(interfaceC1984c));
    }
}
