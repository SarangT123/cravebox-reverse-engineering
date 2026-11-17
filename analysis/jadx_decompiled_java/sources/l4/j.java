package l4;

import f4.p;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class j implements i {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f16332a = new AtomicBoolean(false);

    j() {
    }

    @Override // l4.i
    public synchronized void a() {
        if (this.f16332a.compareAndSet(false, true)) {
            notify();
        }
    }

    public synchronized void b() {
        while (!this.f16332a.get()) {
            try {
                wait();
            } catch (InterruptedException e6) {
                if (!this.f16332a.get()) {
                    p.s(e6, "Queue's awaitRelease() has been interrupted abruptly while it wasn't released by the release() method.", new Object[0]);
                }
            }
        }
    }
}
