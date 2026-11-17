package H4;

import java.util.concurrent.atomic.AtomicReference;
import u4.w;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final w f1934m;

    /* renamed from: n, reason: collision with root package name */
    final u4.o f1935n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements u4.q, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1936m;

        /* renamed from: n, reason: collision with root package name */
        final w f1937n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1938o;

        a(u4.u uVar, w wVar) {
            this.f1936m = uVar;
            this.f1937n = wVar;
        }

        @Override // u4.q
        public void b() {
            if (this.f1938o) {
                return;
            }
            this.f1938o = true;
            this.f1937n.d(new B4.i(this, this.f1936m));
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.o(this, interfaceC2005c)) {
                this.f1936m.c(this);
            }
        }

        @Override // u4.q
        public void d(Object obj) {
            ((InterfaceC2005c) get()).dispose();
            b();
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1938o) {
                P4.a.q(th);
            } else {
                this.f1938o = true;
                this.f1936m.onError(th);
            }
        }
    }

    public d(w wVar, u4.o oVar) {
        this.f1934m = wVar;
        this.f1935n = oVar;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        this.f1935n.a(new a(uVar, this.f1934m));
    }
}
