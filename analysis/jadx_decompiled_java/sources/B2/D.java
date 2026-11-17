package B2;

import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class D extends A {

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C2125k f125n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ A f126o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C0287f f127p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D(C0287f c0287f, C2125k c2125k, C2125k c2125k2, A a6) {
        super(c2125k);
        this.f125n = c2125k2;
        this.f126o = a6;
        this.f127p = c0287f;
    }

    @Override // B2.A
    public final void b() {
        synchronized (this.f127p.f141f) {
            try {
                C0287f.o(this.f127p, this.f125n);
                if (this.f127p.f147l.getAndIncrement() > 0) {
                    this.f127p.f137b.c("Already connected to the service.", new Object[0]);
                }
                C0287f.q(this.f127p, this.f126o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
