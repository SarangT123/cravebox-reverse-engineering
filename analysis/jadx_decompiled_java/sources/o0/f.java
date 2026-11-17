package o0;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    protected final AtomicInteger f16730m = new AtomicInteger(0);

    public void a() {
        if (this.f16730m.compareAndSet(0, 2)) {
            d();
        }
    }

    protected abstract void b(Object obj);

    protected abstract Object c();

    protected abstract void d();

    protected abstract void e(Exception exc);

    protected abstract void f(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f16730m.compareAndSet(0, 1)) {
            try {
                Object objC = c();
                this.f16730m.set(3);
                try {
                    f(objC);
                } finally {
                    b(objC);
                }
            } catch (Exception e6) {
                this.f16730m.set(4);
                e(e6);
            }
        }
    }
}
