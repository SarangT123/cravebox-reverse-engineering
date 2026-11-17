package G4;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import w4.AbstractC2033a;
import x4.InterfaceC2053e;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class P {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends AtomicInteger implements A4.c, Runnable {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1509m;

        /* renamed from: n, reason: collision with root package name */
        final Object f1510n;

        public a(u4.q qVar, Object obj) {
            this.f1509m = qVar;
            this.f1510n = obj;
        }

        @Override // A4.h
        public void clear() {
            lazySet(3);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            set(3);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == 3;
        }

        @Override // A4.h
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // A4.d
        public int j(int i6) {
            if ((i6 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // A4.h
        public boolean offer(Object obj) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // A4.h
        public Object poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f1510n;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f1509m.d(this.f1510n);
                if (get() == 2) {
                    lazySet(3);
                    this.f1509m.b();
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends u4.l {

        /* renamed from: m, reason: collision with root package name */
        final Object f1511m;

        /* renamed from: n, reason: collision with root package name */
        final InterfaceC2053e f1512n;

        b(Object obj, InterfaceC2053e interfaceC2053e) {
            this.f1511m = obj;
            this.f1512n = interfaceC2053e;
        }

        @Override // u4.l
        public void n0(u4.q qVar) {
            try {
                u4.o oVar = (u4.o) AbstractC2161b.e(this.f1512n.apply(this.f1511m), "The mapper returned a null ObservableSource");
                if (!(oVar instanceof Callable)) {
                    oVar.a(qVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) oVar).call();
                    if (objCall == null) {
                        EnumC2135d.i(qVar);
                        return;
                    }
                    a aVar = new a(qVar, objCall);
                    qVar.c(aVar);
                    aVar.run();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    EnumC2135d.n(th, qVar);
                }
            } catch (Throwable th2) {
                EnumC2135d.n(th2, qVar);
            }
        }
    }

    public static u4.l a(Object obj, InterfaceC2053e interfaceC2053e) {
        return P4.a.n(new b(obj, interfaceC2053e));
    }

    public static boolean b(u4.o oVar, u4.q qVar, InterfaceC2053e interfaceC2053e) {
        if (!(oVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) oVar).call();
            if (objCall == null) {
                EnumC2135d.i(qVar);
                return true;
            }
            try {
                u4.o oVar2 = (u4.o) AbstractC2161b.e(interfaceC2053e.apply(objCall), "The mapper returned a null ObservableSource");
                if (oVar2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) oVar2).call();
                        if (objCall2 == null) {
                            EnumC2135d.i(qVar);
                            return true;
                        }
                        a aVar = new a(qVar, objCall2);
                        qVar.c(aVar);
                        aVar.run();
                    } catch (Throwable th) {
                        AbstractC2033a.a(th);
                        EnumC2135d.n(th, qVar);
                        return true;
                    }
                } else {
                    oVar2.a(qVar);
                }
                return true;
            } catch (Throwable th2) {
                AbstractC2033a.a(th2);
                EnumC2135d.n(th2, qVar);
                return true;
            }
        } catch (Throwable th3) {
            AbstractC2033a.a(th3);
            EnumC2135d.n(th3, qVar);
            return true;
        }
    }
}
