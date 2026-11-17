package H4;

import java.util.concurrent.atomic.AtomicReference;
import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1962m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1963n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.u, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1964m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1965n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H4.k$a$a, reason: collision with other inner class name */
        static final class C0043a implements u4.u {

            /* renamed from: m, reason: collision with root package name */
            final AtomicReference f1966m;

            /* renamed from: n, reason: collision with root package name */
            final u4.u f1967n;

            C0043a(AtomicReference atomicReference, u4.u uVar) {
                this.f1966m = atomicReference;
                this.f1967n = uVar;
            }

            @Override // u4.u
            public void a(Object obj) {
                this.f1967n.a(obj);
            }

            @Override // u4.u
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.m(this.f1966m, interfaceC2005c);
            }

            @Override // u4.u
            public void onError(Throwable th) {
                this.f1967n.onError(th);
            }
        }

        a(u4.u uVar, InterfaceC2053e interfaceC2053e) {
            this.f1964m = uVar;
            this.f1965n = interfaceC2053e;
        }

        @Override // u4.u
        public void a(Object obj) {
            try {
                w wVar = (w) AbstractC2161b.e(this.f1965n.apply(obj), "The single returned by the mapper is null");
                if (e()) {
                    return;
                }
                wVar.d(new C0043a(this, this.f1964m));
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1964m.onError(th);
            }
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c)) {
                this.f1964m.c(this);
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
            this.f1964m.onError(th);
        }
    }

    public k(w wVar, InterfaceC2053e interfaceC2053e) {
        this.f1963n = interfaceC2053e;
        this.f1962m = wVar;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1962m.d(new a(uVar, this.f1963n));
    }
}
