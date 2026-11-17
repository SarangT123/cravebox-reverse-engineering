package J4;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k extends a implements Callable {
    public k(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f2671n = Thread.currentThread();
        try {
            this.f2670m.run();
            return null;
        } finally {
            lazySet(a.f2668o);
            this.f2671n = null;
        }
    }
}
