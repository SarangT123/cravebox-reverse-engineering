package E4;

import u4.j;
import u4.k;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends E4.a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f880n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements j, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final j f881m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f882n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f883o;

        a(j jVar, InterfaceC2053e interfaceC2053e) {
            this.f881m = jVar;
            this.f882n = interfaceC2053e;
        }

        @Override // u4.j
        public void a(Object obj) {
            try {
                this.f881m.a(AbstractC2161b.e(this.f882n.apply(obj), "The mapper returned a null item"));
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f881m.onError(th);
            }
        }

        @Override // u4.j
        public void b() {
            this.f881m.b();
        }

        @Override // u4.j
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f883o, interfaceC2005c)) {
                this.f883o = interfaceC2005c;
                this.f881m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            InterfaceC2005c interfaceC2005c = this.f883o;
            this.f883o = EnumC2134c.DISPOSED;
            interfaceC2005c.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f883o.e();
        }

        @Override // u4.j
        public void onError(Throwable th) {
            this.f881m.onError(th);
        }
    }

    public e(k kVar, InterfaceC2053e interfaceC2053e) {
        super(kVar);
        this.f880n = interfaceC2053e;
    }

    @Override // u4.i
    protected void f(j jVar) {
        this.f868m.a(new a(jVar, this.f880n));
    }
}
