package C4;

import io.reactivex.exceptions.CompositeException;
import u4.AbstractC1983b;
import u4.InterfaceC1984c;
import u4.InterfaceC1985d;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends AbstractC1983b {

    /* renamed from: m, reason: collision with root package name */
    final InterfaceC1985d f264m;

    /* renamed from: n, reason: collision with root package name */
    final InterfaceC2055g f265n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a implements InterfaceC1984c {

        /* renamed from: m, reason: collision with root package name */
        private final InterfaceC1984c f266m;

        a(InterfaceC1984c interfaceC1984c) {
            this.f266m = interfaceC1984c;
        }

        @Override // u4.InterfaceC1984c
        public void b() {
            this.f266m.b();
        }

        @Override // u4.InterfaceC1984c
        public void c(InterfaceC2005c interfaceC2005c) {
            this.f266m.c(interfaceC2005c);
        }

        @Override // u4.InterfaceC1984c
        public void onError(Throwable th) {
            try {
                if (e.this.f265n.test(th)) {
                    this.f266m.b();
                } else {
                    this.f266m.onError(th);
                }
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                this.f266m.onError(new CompositeException(th, th2));
            }
        }
    }

    public e(InterfaceC1985d interfaceC1985d, InterfaceC2055g interfaceC2055g) {
        this.f264m = interfaceC1985d;
        this.f265n = interfaceC2055g;
    }

    @Override // u4.AbstractC1983b
    protected void n(InterfaceC1984c interfaceC1984c) {
        this.f264m.a(new a(interfaceC1984c));
    }
}
