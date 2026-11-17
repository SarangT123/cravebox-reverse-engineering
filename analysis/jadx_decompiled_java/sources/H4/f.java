package H4;

import java.util.concurrent.atomic.AtomicReference;
import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1944m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2049a f1945n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.u, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1946m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1947n;

        a(u4.u uVar, InterfaceC2049a interfaceC2049a) {
            this.f1946m = uVar;
            lazySet(interfaceC2049a);
        }

        @Override // u4.u
        public void a(Object obj) {
            this.f1946m.a(obj);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1947n, interfaceC2005c)) {
                this.f1947n = interfaceC2005c;
                this.f1946m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            InterfaceC2049a interfaceC2049a = (InterfaceC2049a) getAndSet(null);
            if (interfaceC2049a != null) {
                try {
                    interfaceC2049a.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
                this.f1947n.dispose();
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1947n.e();
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f1946m.onError(th);
        }
    }

    public f(w wVar, InterfaceC2049a interfaceC2049a) {
        this.f1944m = wVar;
        this.f1945n = interfaceC2049a;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1944m.d(new a(uVar, this.f1945n));
    }
}
