package J4;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import v4.InterfaceC2005c;
import y4.InterfaceC2133b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l extends AtomicReferenceArray implements Runnable, Callable, InterfaceC2005c {

    /* renamed from: n, reason: collision with root package name */
    static final Object f2739n = new Object();

    /* renamed from: o, reason: collision with root package name */
    static final Object f2740o = new Object();

    /* renamed from: p, reason: collision with root package name */
    static final Object f2741p = new Object();

    /* renamed from: q, reason: collision with root package name */
    static final Object f2742q = new Object();

    /* renamed from: m, reason: collision with root package name */
    final Runnable f2743m;

    public l(Runnable runnable, InterfaceC2133b interfaceC2133b) {
        super(3);
        this.f2743m = runnable;
        lazySet(0, interfaceC2133b);
    }

    public void a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f2742q) {
                return;
            }
            if (obj == f2740o) {
                future.cancel(false);
                return;
            } else if (obj == f2741p) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f2742q || obj5 == (obj3 = f2740o) || obj5 == (obj4 = f2741p)) {
                break;
            }
            boolean z6 = get(2) != Thread.currentThread();
            if (z6) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z6);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f2742q || obj == (obj2 = f2739n) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((InterfaceC2133b) obj).a(this);
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        Object obj = get(0);
        return obj == f2739n || obj == f2742q;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zCompareAndSet;
        Object obj4;
        Object obj5;
        lazySet(2, Thread.currentThread());
        try {
            this.f2743m.run();
        } finally {
            try {
                lazySet(2, null);
                obj4 = get(0);
                if (obj4 != f2739n) {
                    ((InterfaceC2133b) obj4).a(this);
                }
                do {
                    obj5 = get(1);
                    if (obj5 != f2740o) {
                        return;
                    } else {
                        return;
                    }
                } while (!compareAndSet(1, obj5, f2742q));
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        obj4 = get(0);
        if (obj4 != f2739n && compareAndSet(0, obj4, f2742q) && obj4 != null) {
            ((InterfaceC2133b) obj4).a(this);
        }
        do {
            obj5 = get(1);
            if (obj5 != f2740o || obj5 == f2741p) {
                return;
            }
        } while (!compareAndSet(1, obj5, f2742q));
    }
}
