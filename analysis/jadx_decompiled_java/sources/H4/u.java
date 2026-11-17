package H4;

import u4.w;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final w f2001m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends B4.f implements u4.u {

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f2002o;

        a(u4.q qVar) {
            super(qVar);
        }

        @Override // u4.u
        public void a(Object obj) {
            g(obj);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f2002o, interfaceC2005c)) {
                this.f2002o = interfaceC2005c;
                this.f180m.c(this);
            }
        }

        @Override // B4.f, v4.InterfaceC2005c
        public void dispose() {
            super.dispose();
            this.f2002o.dispose();
        }

        @Override // u4.u
        public void onError(Throwable th) {
            h(th);
        }
    }

    public u(w wVar) {
        this.f2001m = wVar;
    }

    public static u4.u G0(u4.q qVar) {
        return new a(qVar);
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        this.f2001m.d(G0(qVar));
    }
}
