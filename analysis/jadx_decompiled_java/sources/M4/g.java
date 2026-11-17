package M4;

import java.util.concurrent.atomic.AtomicInteger;
import u4.q;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {
    public static void a(Z5.b bVar, AtomicInteger atomicInteger, b bVar2) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thB = bVar2.b();
            if (thB != null) {
                bVar.onError(thB);
            } else {
                bVar.b();
            }
        }
    }

    public static void b(q qVar, AtomicInteger atomicInteger, b bVar) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thB = bVar.b();
            if (thB != null) {
                qVar.onError(thB);
            } else {
                qVar.b();
            }
        }
    }

    public static void c(Z5.b bVar, Throwable th, AtomicInteger atomicInteger, b bVar2) {
        if (!bVar2.a(th)) {
            P4.a.q(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            bVar.onError(bVar2.b());
        }
    }

    public static void d(q qVar, Throwable th, AtomicInteger atomicInteger, b bVar) {
        if (!bVar.a(th)) {
            P4.a.q(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            qVar.onError(bVar.b());
        }
    }

    public static void e(Z5.b bVar, Object obj, AtomicInteger atomicInteger, b bVar2) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            bVar.d(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thB = bVar2.b();
                if (thB != null) {
                    bVar.onError(thB);
                } else {
                    bVar.b();
                }
            }
        }
    }

    public static void f(q qVar, Object obj, AtomicInteger atomicInteger, b bVar) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            qVar.d(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thB = bVar.b();
                if (thB != null) {
                    qVar.onError(thB);
                } else {
                    qVar.b();
                }
            }
        }
    }
}
