package J3;

import u4.q;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e extends d {

    /* renamed from: m, reason: collision with root package name */
    private final d f2665m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f2666n;

    /* renamed from: o, reason: collision with root package name */
    private a f2667o;

    e(d dVar) {
        this.f2665m = dVar;
    }

    private void I0() {
        a aVar;
        while (true) {
            synchronized (this) {
                try {
                    aVar = this.f2667o;
                    if (aVar == null) {
                        this.f2666n = false;
                        return;
                    }
                    this.f2667o = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            aVar.a(this.f2665m);
        }
    }

    @Override // J3.d
    public boolean G0() {
        return this.f2665m.G0();
    }

    @Override // J3.d, x4.InterfaceC2052d
    public void accept(Object obj) {
        synchronized (this) {
            try {
                if (!this.f2666n) {
                    this.f2666n = true;
                    this.f2665m.accept(obj);
                    I0();
                } else {
                    a aVar = this.f2667o;
                    if (aVar == null) {
                        aVar = new a(4);
                        this.f2667o = aVar;
                    }
                    aVar.b(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // u4.l
    protected void n0(q qVar) {
        this.f2665m.a(qVar);
    }
}
