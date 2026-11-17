package E4;

import u4.i;
import u4.j;
import u4.u;
import u4.w;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2055g;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends i {

    /* renamed from: m, reason: collision with root package name */
    final w f870m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2055g f871n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements u, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final j f872m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2055g f873n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f874o;

        a(j jVar, InterfaceC2055g interfaceC2055g) {
            this.f872m = jVar;
            this.f873n = interfaceC2055g;
        }

        @Override // u4.u
        public void a(Object obj) {
            try {
                if (this.f873n.test(obj)) {
                    this.f872m.a(obj);
                } else {
                    this.f872m.b();
                }
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                this.f872m.onError(th);
            }
        }

        @Override // u4.u
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f874o, interfaceC2005c)) {
                this.f874o = interfaceC2005c;
                this.f872m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            InterfaceC2005c interfaceC2005c = this.f874o;
            this.f874o = EnumC2134c.DISPOSED;
            interfaceC2005c.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f874o.e();
        }

        @Override // u4.u
        public void onError(Throwable th) {
            this.f872m.onError(th);
        }
    }

    public c(w wVar, InterfaceC2055g interfaceC2055g) {
        this.f870m = wVar;
        this.f871n = interfaceC2055g;
    }

    @Override // u4.i
    protected void f(j jVar) {
        this.f870m.d(new a(jVar, this.f871n));
    }
}
