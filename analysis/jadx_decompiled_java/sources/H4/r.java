package H4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import u4.w;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1983m;

    /* renamed from: n, reason: collision with root package name */
    final long f1984n;

    /* renamed from: o, reason: collision with root package name */
    final TimeUnit f1985o;

    /* renamed from: p, reason: collision with root package name */
    final u4.r f1986p;

    /* renamed from: q, reason: collision with root package name */
    final w f1987q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.u, Runnable, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1988m;

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1989n = new AtomicReference();

        /* renamed from: o, reason: collision with root package name */
        final C0044a f1990o;

        /* renamed from: p, reason: collision with root package name */
        w f1991p;

        /* renamed from: q, reason: collision with root package name */
        final long f1992q;

        /* renamed from: r, reason: collision with root package name */
        final TimeUnit f1993r;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H4.r$a$a, reason: collision with other inner class name */
        static final class C0044a extends AtomicReference implements u4.u {

            /* renamed from: m, reason: collision with root package name */
            final u4.u f1994m;

            C0044a(u4.u uVar) {
                this.f1994m = uVar;
            }

            @Override // u4.u
            public void a(Object obj) {
                this.f1994m.a(obj);
            }

            @Override // u4.u
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.p(this, interfaceC2005c);
            }

            @Override // u4.u
            public void onError(Throwable th) {
                this.f1994m.onError(th);
            }
        }

        a(u4.u uVar, w wVar, long j6, TimeUnit timeUnit) {
            this.f1988m = uVar;
            this.f1991p = wVar;
            this.f1992q = j6;
            this.f1993r = timeUnit;
            if (wVar != null) {
                this.f1990o = new C0044a(uVar);
            } else {
                this.f1990o = null;
            }
        }

        @Override // u4.u
        public void a(Object obj) {
            InterfaceC2005c interfaceC2005c = (InterfaceC2005c) get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (interfaceC2005c == enumC2134c || !compareAndSet(interfaceC2005c, enumC2134c)) {
                return;
            }
            EnumC2134c.i(this.f1989n);
            this.f1988m.a(obj);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this, interfaceC2005c);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
            EnumC2134c.i(this.f1989n);
            C0044a c0044a = this.f1990o;
            if (c0044a != null) {
                EnumC2134c.i(c0044a);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.u
        public void onError(Throwable th) {
            InterfaceC2005c interfaceC2005c = (InterfaceC2005c) get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (interfaceC2005c == enumC2134c || !compareAndSet(interfaceC2005c, enumC2134c)) {
                P4.a.q(th);
            } else {
                EnumC2134c.i(this.f1989n);
                this.f1988m.onError(th);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC2005c interfaceC2005c = (InterfaceC2005c) get();
            EnumC2134c enumC2134c = EnumC2134c.DISPOSED;
            if (interfaceC2005c == enumC2134c || !compareAndSet(interfaceC2005c, enumC2134c)) {
                return;
            }
            if (interfaceC2005c != null) {
                interfaceC2005c.dispose();
            }
            w wVar = this.f1991p;
            if (wVar == null) {
                this.f1988m.onError(new TimeoutException(M4.f.d(this.f1992q, this.f1993r)));
            } else {
                this.f1991p = null;
                wVar.d(this.f1990o);
            }
        }
    }

    public r(w wVar, long j6, TimeUnit timeUnit, u4.r rVar, w wVar2) {
        this.f1983m = wVar;
        this.f1984n = j6;
        this.f1985o = timeUnit;
        this.f1986p = rVar;
        this.f1987q = wVar2;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        a aVar = new a(uVar, this.f1987q, this.f1984n, this.f1985o);
        uVar.c(aVar);
        EnumC2134c.m(aVar.f1989n, this.f1986p.d(aVar, this.f1984n, this.f1985o));
        this.f1983m.d(aVar);
    }
}
