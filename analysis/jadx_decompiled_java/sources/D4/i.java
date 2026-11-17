package D4;

import u4.AbstractC1988g;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i extends AbstractC1988g {

    /* renamed from: n, reason: collision with root package name */
    private final u4.l f458n;

    public i(u4.l lVar) {
        this.f458n = lVar;
    }

    @Override // u4.AbstractC1988g
    protected void u(Z5.b bVar) {
        this.f458n.a(new a(bVar));
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.q, Z5.c {

        /* renamed from: m, reason: collision with root package name */
        final Z5.b f459m;

        /* renamed from: n, reason: collision with root package name */
        InterfaceC2005c f460n;

        a(Z5.b bVar) {
            this.f459m = bVar;
        }

        @Override // u4.q
        public void b() {
            this.f459m.b();
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f460n = interfaceC2005c;
            this.f459m.f(this);
        }

        @Override // Z5.c
        public void cancel() {
            this.f460n.dispose();
        }

        @Override // u4.q
        public void d(Object obj) {
            this.f459m.d(obj);
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f459m.onError(th);
        }

        @Override // Z5.c
        public void i(long j6) {
        }
    }
}
