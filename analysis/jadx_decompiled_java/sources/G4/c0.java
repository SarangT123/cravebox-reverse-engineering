package G4;

import java.util.concurrent.atomic.AtomicBoolean;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c0 extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final u4.r f1597n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicBoolean implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1598m;

        /* renamed from: n, reason: collision with root package name */
        final u4.r f1599n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f1600o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: G4.c0$a$a, reason: collision with other inner class name */
        final class RunnableC0035a implements Runnable {
            RunnableC0035a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f1600o.dispose();
            }
        }

        a(u4.q qVar, u4.r rVar) {
            this.f1598m = qVar;
            this.f1599n = rVar;
        }

        @Override // u4.q
        public void b() {
            if (get()) {
                return;
            }
            this.f1598m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1600o, interfaceC2005c)) {
                this.f1600o = interfaceC2005c;
                this.f1598m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            if (get()) {
                return;
            }
            this.f1598m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f1599n.c(new RunnableC0035a());
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (get()) {
                P4.a.q(th);
            } else {
                this.f1598m.onError(th);
            }
        }
    }

    public c0(u4.o oVar, u4.r rVar) {
        super(oVar);
        this.f1597n = rVar;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f1579m.a(new a(qVar, this.f1597n));
    }
}
