package H4;

import java.util.concurrent.atomic.AtomicInteger;
import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2049a;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1939m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2049a f1940n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicInteger implements u4.u, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1941m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2049a f1942n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1943o;

        a(u4.u uVar, InterfaceC2049a interfaceC2049a) {
            this.f1941m = uVar;
            this.f1942n = interfaceC2049a;
        }

        @Override // u4.u
        public void a(Object obj) {
            this.f1941m.a(obj);
            b();
        }

        void b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f1942n.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    P4.a.q(th);
                }
            }
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1943o, interfaceC2005c)) {
                this.f1943o = interfaceC2005c;
                this.f1941m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1943o.dispose();
            b();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1943o.e();
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f1941m.onError(th);
            b();
        }
    }

    public e(w wVar, InterfaceC2049a interfaceC2049a) {
        this.f1939m = wVar;
        this.f1940n = interfaceC2049a;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1939m.d(new a(uVar, this.f1940n));
    }
}
