package C4;

import java.util.concurrent.atomic.AtomicReference;
import u4.AbstractC1983b;
import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends AbstractC1983b {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC1985d f255m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC1985d f256n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: C4.a$a, reason: collision with other inner class name */
    static final class C0008a implements InterfaceC1984c {

        /* renamed from: m, reason: collision with root package name */
        final AtomicReference f257m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC1984c f258n;

        C0008a(AtomicReference atomicReference, InterfaceC1984c interfaceC1984c) {
            this.f257m = atomicReference;
            this.f258n = interfaceC1984c;
        }

        @Override // u4.InterfaceC1984c
        public void b() {
            this.f258n.b();
        }

        @Override // u4.InterfaceC1984c
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.m(this.f257m, interfaceC2005c);
        }

        @Override // u4.InterfaceC1984c
        public void onError(Throwable th) {
            this.f258n.onError(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicReference implements InterfaceC1984c, InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final InterfaceC1984c f259m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC1985d f260n;

        b(InterfaceC1984c interfaceC1984c, InterfaceC1985d interfaceC1985d) {
            this.f259m = interfaceC1984c;
            this.f260n = interfaceC1985d;
        }

        @Override // u4.InterfaceC1984c
        public void b() {
            this.f260n.a(new C0008a(this, this.f259m));
        }

        @Override // u4.InterfaceC1984c
        public void c(InterfaceC2005c interfaceC2005c) {
            if (EnumC2134c.p(this, interfaceC2005c)) {
                this.f259m.c(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            EnumC2134c.i(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return EnumC2134c.j((InterfaceC2005c) get());
        }

        @Override // u4.InterfaceC1984c
        public void onError(Throwable th) {
            this.f259m.onError(th);
        }
    }

    public a(InterfaceC1985d interfaceC1985d, InterfaceC1985d interfaceC1985d2) {
        this.f255m = interfaceC1985d;
        this.f256n = interfaceC1985d2;
    }

    @Override // u4.AbstractC1983b
    protected void n(InterfaceC1984c interfaceC1984c) {
        this.f255m.a(new b(interfaceC1984c, this.f256n));
    }
}
