package H4;

import java.util.concurrent.atomic.AtomicReference;
import u4.w;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1977m;

    /* renamed from: n, reason: collision with root package name */
    final u4.r f1978n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.u, InterfaceC2005c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1979m;

        /* renamed from: n, reason: collision with root package name */
        final u4.r f1980n;

        /* renamed from: o, reason: collision with root package name */
        Object f1981o;

        /* renamed from: p, reason: collision with root package name */
        Throwable f1982p;

        a(u4.u uVar, u4.r rVar) {
            this.f1979m = uVar;
            this.f1980n = rVar;
        }

        @Override // u4.u
        public void a(Object obj) {
            this.f1981o = obj;
            EnumC2134c.m(this, this.f1980n.c(this));
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c)) {
                this.f1979m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f1982p = th;
            EnumC2134c.m(this, this.f1980n.c(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f1982p;
            if (th != null) {
                this.f1979m.onError(th);
            } else {
                this.f1979m.a(this.f1981o);
            }
        }
    }

    public q(w wVar, u4.r rVar) {
        this.f1977m = wVar;
        this.f1978n = rVar;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1977m.d(new a(uVar, this.f1978n));
    }
}
