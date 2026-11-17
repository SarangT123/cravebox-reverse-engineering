package H4;

import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1973m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f1974n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.u {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1975m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1976n;

        a(u4.u uVar, InterfaceC2053e interfaceC2053e) {
            this.f1975m = uVar;
            this.f1976n = interfaceC2053e;
        }

        @Override // u4.u
        public void a(Object obj) {
            try {
                this.f1975m.a(AbstractC2161b.e(this.f1976n.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                onError(th);
            }
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1975m.c(interfaceC2005c);
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f1975m.onError(th);
        }
    }

    public p(w wVar, InterfaceC2053e interfaceC2053e) {
        this.f1973m = wVar;
        this.f1974n = interfaceC2053e;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1973m.d(new a(uVar, this.f1974n));
    }
}
