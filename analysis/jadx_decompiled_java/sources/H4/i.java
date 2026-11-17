package H4;

import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1957m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f1958n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a implements u4.u {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1959m;

        a(u4.u uVar) {
            this.f1959m = uVar;
        }

        @Override // u4.u
        public void a(Object obj) {
            try {
                i.this.f1958n.accept(obj);
                this.f1959m.a(obj);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1959m.onError(th);
            }
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f1959m.c(interfaceC2005c);
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f1959m.onError(th);
        }
    }

    public i(w wVar, InterfaceC2052d interfaceC2052d) {
        this.f1957m = wVar;
        this.f1958n = interfaceC2052d;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1957m.d(new a(uVar));
    }
}
