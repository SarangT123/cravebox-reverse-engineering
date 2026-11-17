package B2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class E extends A {

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0287f f128n;

    E(C0287f c0287f) {
        this.f128n = c0287f;
    }

    @Override // B2.A
    public final void b() {
        synchronized (this.f128n.f141f) {
            try {
                if (this.f128n.f147l.get() > 0 && this.f128n.f147l.decrementAndGet() > 0) {
                    this.f128n.f137b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                C0287f c0287f = this.f128n;
                if (c0287f.f149n != null) {
                    c0287f.f137b.c("Unbind from service.", new Object[0]);
                    C0287f c0287f2 = this.f128n;
                    c0287f2.f136a.unbindService(c0287f2.f148m);
                    this.f128n.f142g = false;
                    this.f128n.f149n = null;
                    this.f128n.f148m = null;
                }
                this.f128n.x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
