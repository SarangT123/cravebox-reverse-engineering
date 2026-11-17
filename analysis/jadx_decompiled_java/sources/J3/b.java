package J3;

import J3.a;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import u4.q;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: r, reason: collision with root package name */
    private static final Object[] f2646r = new Object[0];

    /* renamed from: s, reason: collision with root package name */
    static final a[] f2647s = new a[0];

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f2648m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f2649n;

    /* renamed from: o, reason: collision with root package name */
    final Lock f2650o;

    /* renamed from: p, reason: collision with root package name */
    final Lock f2651p;

    /* renamed from: q, reason: collision with root package name */
    long f2652q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements InterfaceC2005c, a.InterfaceC0058a {

        /* renamed from: m, reason: collision with root package name */
        final q f2653m;

        /* renamed from: n, reason: collision with root package name */
        final b f2654n;

        /* renamed from: o, reason: collision with root package name */
        boolean f2655o;

        /* renamed from: p, reason: collision with root package name */
        boolean f2656p;

        /* renamed from: q, reason: collision with root package name */
        J3.a f2657q;

        /* renamed from: r, reason: collision with root package name */
        boolean f2658r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f2659s;

        /* renamed from: t, reason: collision with root package name */
        long f2660t;

        a(q qVar, b bVar) {
            this.f2653m = qVar;
            this.f2654n = bVar;
        }

        void a() {
            if (this.f2659s) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f2659s) {
                        return;
                    }
                    if (this.f2655o) {
                        return;
                    }
                    b bVar = this.f2654n;
                    Lock lock = bVar.f2650o;
                    lock.lock();
                    this.f2660t = bVar.f2652q;
                    Object obj = bVar.f2648m.get();
                    lock.unlock();
                    this.f2656p = obj != null;
                    this.f2655o = true;
                    if (obj != null) {
                        test(obj);
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b() {
            J3.a aVar;
            while (!this.f2659s) {
                synchronized (this) {
                    try {
                        aVar = this.f2657q;
                        if (aVar == null) {
                            this.f2656p = false;
                            return;
                        }
                        this.f2657q = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar.c(this);
            }
        }

        void c(Object obj, long j6) {
            if (this.f2659s) {
                return;
            }
            if (!this.f2658r) {
                synchronized (this) {
                    try {
                        if (this.f2659s) {
                            return;
                        }
                        if (this.f2660t == j6) {
                            return;
                        }
                        if (this.f2656p) {
                            J3.a aVar = this.f2657q;
                            if (aVar == null) {
                                aVar = new J3.a(4);
                                this.f2657q = aVar;
                            }
                            aVar.b(obj);
                            return;
                        }
                        this.f2655o = true;
                        this.f2658r = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f2659s) {
                return;
            }
            this.f2659s = true;
            this.f2654n.M0(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f2659s;
        }

        @Override // J3.a.InterfaceC0058a, x4.InterfaceC2055g
        public boolean test(Object obj) {
            if (this.f2659s) {
                return false;
            }
            this.f2653m.d(obj);
            return false;
        }
    }

    b() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f2650o = reentrantReadWriteLock.readLock();
        this.f2651p = reentrantReadWriteLock.writeLock();
        this.f2649n = new AtomicReference(f2647s);
        this.f2648m = new AtomicReference();
    }

    public static b J0() {
        return new b();
    }

    public static b K0(Object obj) {
        return new b(obj);
    }

    @Override // J3.d
    public boolean G0() {
        return ((a[]) this.f2649n.get()).length != 0;
    }

    void I0(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f2649n.get();
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!com.facebook.jni.a.a(this.f2649n, aVarArr, aVarArr2));
    }

    public Object L0() {
        return this.f2648m.get();
    }

    void M0(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f2649n.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                } else if (aVarArr[i6] == aVar) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f2647s;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i6);
                System.arraycopy(aVarArr, i6 + 1, aVarArr3, i6, (length - i6) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!com.facebook.jni.a.a(this.f2649n, aVarArr, aVarArr2));
    }

    void N0(Object obj) {
        this.f2651p.lock();
        this.f2652q++;
        this.f2648m.lazySet(obj);
        this.f2651p.unlock();
    }

    @Override // J3.d, x4.InterfaceC2052d
    public void accept(Object obj) {
        if (obj == null) {
            throw new NullPointerException("value == null");
        }
        N0(obj);
        for (a aVar : (a[]) this.f2649n.get()) {
            aVar.c(obj, this.f2652q);
        }
    }

    @Override // u4.l
    protected void n0(q qVar) {
        a aVar = new a(qVar, this);
        qVar.c(aVar);
        I0(aVar);
        if (aVar.f2659s) {
            M0(aVar);
        } else {
            aVar.a();
        }
    }

    b(Object obj) {
        this();
        if (obj != null) {
            this.f2648m.lazySet(obj);
            return;
        }
        throw new NullPointerException("defaultValue == null");
    }
}
