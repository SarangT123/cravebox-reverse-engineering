package H4;

import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1952m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2052d f1953n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u4.u {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1954m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2052d f1955n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1956o;

        a(u4.u uVar, InterfaceC2052d interfaceC2052d) {
            this.f1954m = uVar;
            this.f1955n = interfaceC2052d;
        }

        @Override // u4.u
        public void a(Object obj) {
            if (this.f1956o) {
                return;
            }
            this.f1954m.a(obj);
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            try {
                this.f1955n.accept(interfaceC2005c);
                this.f1954m.c(interfaceC2005c);
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f1956o = true;
                interfaceC2005c.dispose();
                EnumC2135d.o(th, this.f1954m);
            }
        }

        @Override // u4.u
        public void onError(Throwable th) {
            if (this.f1956o) {
                P4.a.q(th);
            } else {
                this.f1954m.onError(th);
            }
        }
    }

    public h(w wVar, InterfaceC2052d interfaceC2052d) {
        this.f1952m = wVar;
        this.f1953n = interfaceC2052d;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1952m.d(new a(uVar, this.f1953n));
    }
}
