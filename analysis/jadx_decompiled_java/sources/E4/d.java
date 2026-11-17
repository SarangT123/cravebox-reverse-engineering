package E4;

import java.util.concurrent.atomic.AtomicReference;
import u4.j;
import u4.k;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2134c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends E4.a {

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2053e f875n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements j, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final j f876m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f877n;

        /* renamed from: o, reason: collision with root package name */
        InterfaceC2005c f878o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: E4.d$a$a, reason: collision with other inner class name */
        final class C0021a implements j {
            C0021a() {
            }

            @Override // u4.j
            public void a(Object obj) {
                a.this.f876m.a(obj);
            }

            @Override // u4.j
            public void b() {
                a.this.f876m.b();
            }

            @Override // u4.j
            public void c(InterfaceC2005c interfaceC2005c) {
                EnumC2134c.p(a.this, interfaceC2005c);
            }

            @Override // u4.j
            public void onError(Throwable th) {
                a.this.f876m.onError(th);
            }
        }

        a(j jVar, InterfaceC2053e interfaceC2053e) {
            this.f876m = jVar;
            this.f877n = interfaceC2053e;
        }

        @Override // u4.j
        public void a(Object obj) {
            try {
                k kVar = (k) AbstractC2161b.e(this.f877n.apply(obj), "The mapper returned a null MaybeSource");
                if (e()) {
                    return;
                }
                kVar.a(new C0021a());
            } catch (Exception e6) {
                AbstractC2033a.a(e6);
                this.f876m.onError(e6);
            }
        }

        @Override // u4.j
        public void b() {
            this.f876m.b();
        }

        @Override // u4.j
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.r(this.f878o, interfaceC2005c)) {
                this.f878o = interfaceC2005c;
                this.f876m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
            this.f878o.dispose();
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.j
        public void onError(Throwable th) {
            this.f876m.onError(th);
        }
    }

    public d(k kVar, InterfaceC2053e interfaceC2053e) {
        super(kVar);
        this.f875n = interfaceC2053e;
    }

    @Override // u4.i
    protected void f(j jVar) {
        this.f868m.a(new a(jVar, this.f875n));
    }
}
