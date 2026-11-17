package G4;

import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class K extends AbstractC0317a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1449n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final R4.b f1450m;

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1451n;

        a(R4.b bVar, AtomicReference atomicReference) {
            this.f1450m = bVar;
            this.f1451n = atomicReference;
        }

        @Override // u4.q
        public void b() {
            this.f1450m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1451n, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1450m.d(obj);
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1450m.onError(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicReference implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1452m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f1453n;

        b(u4.q qVar) {
            this.f1452m = qVar;
        }

        @Override // u4.q
        public void b() {
            EnumC2134c.i(this);
            this.f1452m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f1453n, interfaceC2005c)) {
                this.f1453n = interfaceC2005c;
                this.f1452m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f1452m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1453n.dispose();
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1453n.e();
        }

        @Override // u4.q
        public void onError(Throwable th) {
            EnumC2134c.i(this);
            this.f1452m.onError(th);
        }
    }

    public K(u4.o oVar, InterfaceC2053e interfaceC2053e) {
        super(oVar);
        this.f1449n = interfaceC2053e;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        R4.b bVarI0 = R4.b.I0();
        try {
            u4.o oVar = (u4.o) AbstractC2161b.e(this.f1449n.apply(bVarI0), "The selector returned a null ObservableSource");
            b bVar = new b(qVar);
            oVar.a(bVar);
            this.f1579m.a(new a(bVarI0, bVar));
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            EnumC2135d.n(th, qVar);
        }
    }
}
