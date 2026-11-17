package Q2;

import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class y implements InterfaceC1868b, InterfaceC1867a {

    /* renamed from: c, reason: collision with root package name */
    private static final InterfaceC1867a.InterfaceC0255a f4069c = new InterfaceC1867a.InterfaceC0255a() { // from class: Q2.v
        @Override // r3.InterfaceC1867a.InterfaceC0255a
        public final void a(InterfaceC1868b interfaceC1868b) {
            y.d(interfaceC1868b);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final InterfaceC1868b f4070d = new InterfaceC1868b() { // from class: Q2.w
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return y.b();
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC1867a.InterfaceC0255a f4071a;

    /* renamed from: b, reason: collision with root package name */
    private volatile InterfaceC1868b f4072b;

    private y(InterfaceC1867a.InterfaceC0255a interfaceC0255a, InterfaceC1868b interfaceC1868b) {
        this.f4071a = interfaceC0255a;
        this.f4072b = interfaceC1868b;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(InterfaceC1867a.InterfaceC0255a interfaceC0255a, InterfaceC1867a.InterfaceC0255a interfaceC0255a2, InterfaceC1868b interfaceC1868b) {
        interfaceC0255a.a(interfaceC1868b);
        interfaceC0255a2.a(interfaceC1868b);
    }

    static y e() {
        return new y(f4069c, f4070d);
    }

    static y f(InterfaceC1868b interfaceC1868b) {
        return new y(null, interfaceC1868b);
    }

    @Override // r3.InterfaceC1867a
    public void a(final InterfaceC1867a.InterfaceC0255a interfaceC0255a) {
        InterfaceC1868b interfaceC1868b;
        InterfaceC1868b interfaceC1868b2;
        InterfaceC1868b interfaceC1868b3 = this.f4072b;
        InterfaceC1868b interfaceC1868b4 = f4070d;
        if (interfaceC1868b3 != interfaceC1868b4) {
            interfaceC0255a.a(interfaceC1868b3);
            return;
        }
        synchronized (this) {
            interfaceC1868b = this.f4072b;
            if (interfaceC1868b != interfaceC1868b4) {
                interfaceC1868b2 = interfaceC1868b;
            } else {
                final InterfaceC1867a.InterfaceC0255a interfaceC0255a2 = this.f4071a;
                this.f4071a = new InterfaceC1867a.InterfaceC0255a() { // from class: Q2.x
                    @Override // r3.InterfaceC1867a.InterfaceC0255a
                    public final void a(InterfaceC1868b interfaceC1868b5) {
                        y.c(interfaceC0255a2, interfaceC0255a, interfaceC1868b5);
                    }
                };
                interfaceC1868b2 = null;
            }
        }
        if (interfaceC1868b2 != null) {
            interfaceC0255a.a(interfaceC1868b);
        }
    }

    void g(InterfaceC1868b interfaceC1868b) {
        InterfaceC1867a.InterfaceC0255a interfaceC0255a;
        if (this.f4072b != f4070d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0255a = this.f4071a;
            this.f4071a = null;
            this.f4072b = interfaceC1868b;
        }
        interfaceC0255a.a(interfaceC1868b);
    }

    @Override // r3.InterfaceC1868b
    public Object get() {
        return this.f4072b.get();
    }

    public static /* synthetic */ void d(InterfaceC1868b interfaceC1868b) {
    }
}
