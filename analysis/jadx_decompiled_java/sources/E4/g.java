package E4;

import u4.j;
import u4.k;
import u4.l;
import u4.q;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends l {

    /* renamed from: m, reason: collision with root package name */
    final k f890m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends B4.f implements j {

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f891o;

        a(q qVar) {
            super(qVar);
        }

        @Override // u4.j
        public void a(Object obj) {
            g(obj);
        }

        @Override // u4.j
        public void b() {
            f();
        }

        @Override // u4.j
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f891o, interfaceC2005c)) {
                this.f891o = interfaceC2005c;
                this.f180m.c(this);
            }
        }

        @Override // B4.f, v4.InterfaceC2005c
        public void dispose() {
            super.dispose();
            this.f891o.dispose();
        }

        @Override // u4.j
        public void onError(Throwable th) {
            h(th);
        }
    }

    public g(k kVar) {
        this.f890m = kVar;
    }

    public static j G0(q qVar) {
        return new a(qVar);
    }

    @Override // u4.l
    protected void n0(q qVar) {
        this.f890m.a(G0(qVar));
    }
}
