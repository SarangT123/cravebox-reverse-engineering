package H4;

import u4.AbstractC1988g;
import u4.w;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class t extends AbstractC1988g {

    /* renamed from: n, reason: collision with root package name */
    final w f1999n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends L4.c implements u4.u {

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f2000o;

        a(Z5.b bVar) {
            super(bVar);
        }

        @Override // u4.u
        public void a(Object obj) {
            e(obj);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f2000o, interfaceC2005c)) {
                this.f2000o = interfaceC2005c;
                this.f3119m.f(this);
            }
        }

        @Override // L4.c, Z5.c
        public void cancel() {
            super.cancel();
            this.f2000o.dispose();
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f3119m.onError(th);
        }
    }

    public t(w wVar) {
        this.f1999n = wVar;
    }

    @Override // u4.AbstractC1988g
    public void u(Z5.b bVar) {
        this.f1999n.d(new a(bVar));
    }
}
