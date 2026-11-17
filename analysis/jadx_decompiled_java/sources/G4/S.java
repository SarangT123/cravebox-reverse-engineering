package G4;

import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final u4.r f1517n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1518m;

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1519n = new AtomicReference();

        a(u4.q qVar) {
            this.f1518m = qVar;
        }

        void a(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this, interfaceC2005c);
        }

        @Override // u4.q
        public void b() {
            this.f1518m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1519n, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1518m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this.f1519n);
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1518m.onError(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final a f1520m;

        b(a aVar) {
            this.f1520m = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            S.this.f1579m.a(this.f1520m);
        }
    }

    public S(u4.o oVar, u4.r rVar) {
        super(oVar);
        this.f1517n = rVar;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        a aVar = new a(qVar);
        qVar.c(aVar);
        aVar.a(this.f1517n.c(new b(aVar)));
    }
}
