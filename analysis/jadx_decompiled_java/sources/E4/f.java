package E4;

import java.util.concurrent.atomic.AtomicReference;
import u4.j;
import u4.k;
import u4.s;
import u4.u;
import u4.w;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends s {

    /* renamed from: m, reason: collision with root package name */
    final k f884m;

    /* renamed from: n, reason: collision with root package name */
    final w f885n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements j, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u f886m;

        /* renamed from: n, reason: collision with root package name */
        final w f887n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: E4.f$a$a, reason: collision with other inner class name */
        static final class C0022a implements u {

            /* renamed from: m, reason: collision with root package name */
            final u f888m;

            /* renamed from: n, reason: collision with root package name */
            final AtomicReference f889n;

            C0022a(u uVar, AtomicReference atomicReference) {
                this.f888m = uVar;
                this.f889n = atomicReference;
            }

            @Override // u4.u
            public void a(Object obj) {
                this.f888m.a(obj);
            }

            @Override // u4.u
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.p(this.f889n, interfaceC2005c);
            }

            @Override // u4.u
            public void onError(Throwable th) {
                this.f888m.onError(th);
            }
        }

        a(u uVar, w wVar) {
            this.f886m = uVar;
            this.f887n = wVar;
        }

        @Override // u4.j
        public void a(Object obj) {
            this.f886m.a(obj);
        }

        @Override // u4.j
        public void b() {
            InterfaceC2005c interfaceC2005c = (InterfaceC2005c) get();
            if (interfaceC2005c == EnumC2134c.DISPOSED || !compareAndSet(interfaceC2005c, null)) {
                return;
            }
            this.f887n.d(new C0022a(this.f886m, this));
        }

        @Override // u4.j
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c)) {
                this.f886m.c(this);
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

        @Override // u4.j
        public void onError(Throwable th) {
            this.f886m.onError(th);
        }
    }

    public f(k kVar, w wVar) {
        this.f884m = kVar;
        this.f885n = wVar;
    }

    @Override // u4.s
    protected void B(u uVar) {
        this.f884m.a(new a(uVar, this.f885n));
    }
}
