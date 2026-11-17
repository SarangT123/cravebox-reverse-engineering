package J4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j extends a implements Runnable {
    public j(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f2671n = Thread.currentThread();
        try {
            this.f2670m.run();
            this.f2671n = null;
        } catch (Throwable th) {
            this.f2671n = null;
            lazySet(a.f2668o);
            P4.a.q(th);
        }
    }
}
