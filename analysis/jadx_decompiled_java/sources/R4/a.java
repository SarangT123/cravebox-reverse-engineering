package R4;

import M4.a;
import M4.f;
import M4.h;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import u4.q;
import v4.InterfaceC2005c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: t, reason: collision with root package name */
    private static final Object[] f4273t = new Object[0];

    /* renamed from: u, reason: collision with root package name */
    static final C0086a[] f4274u = new C0086a[0];

    /* renamed from: v, reason: collision with root package name */
    static final C0086a[] f4275v = new C0086a[0];

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f4276m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f4277n;

    /* renamed from: o, reason: collision with root package name */
    final ReadWriteLock f4278o;

    /* renamed from: p, reason: collision with root package name */
    final Lock f4279p;

    /* renamed from: q, reason: collision with root package name */
    final Lock f4280q;

    /* renamed from: r, reason: collision with root package name */
    final AtomicReference f4281r;

    /* renamed from: s, reason: collision with root package name */
    long f4282s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: R4.a$a, reason: collision with other inner class name */
    static final class C0086a implements InterfaceC2005c, a.InterfaceC0068a {

        /* renamed from: m, reason: collision with root package name */
        final q f4283m;

        /* renamed from: n, reason: collision with root package name */
        final a f4284n;

        /* renamed from: o, reason: collision with root package name */
        boolean f4285o;

        /* renamed from: p, reason: collision with root package name */
        boolean f4286p;

        /* renamed from: q, reason: collision with root package name */
        M4.a f4287q;

        /* renamed from: r, reason: collision with root package name */
        boolean f4288r;

        /* renamed from: s, reason: collision with root package name */
        volatile boolean f4289s;

        /* renamed from: t, reason: collision with root package name */
        long f4290t;

        C0086a(q qVar, a aVar) {
            this.f4283m = qVar;
            this.f4284n = aVar;
        }

        void a() {
            if (this.f4289s) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f4289s) {
                        return;
                    }
                    if (this.f4285o) {
                        return;
                    }
                    a aVar = this.f4284n;
                    Lock lock = aVar.f4279p;
                    lock.lock();
                    this.f4290t = aVar.f4282s;
                    Object obj = aVar.f4276m.get();
                    lock.unlock();
                    this.f4286p = obj != null;
                    this.f4285o = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b() {
            M4.a aVar;
            while (!this.f4289s) {
                synchronized (this) {
                    try {
                        aVar = this.f4287q;
                        if (aVar == null) {
                            this.f4286p = false;
                            return;
                        }
                        this.f4287q = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                aVar.c(this);
            }
        }

        void c(Object obj, long j6) {
            if (this.f4289s) {
                return;
            }
            if (!this.f4288r) {
                synchronized (this) {
                    try {
                        if (this.f4289s) {
                            return;
                        }
                        if (this.f4290t == j6) {
                            return;
                        }
                        if (this.f4286p) {
                            M4.a aVar = this.f4287q;
                            if (aVar == null) {
                                aVar = new M4.a(4);
                                this.f4287q = aVar;
                            }
                            aVar.b(obj);
                            return;
                        }
                        this.f4285o = true;
                        this.f4288r = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f4289s) {
                return;
            }
            this.f4289s = true;
            this.f4284n.J0(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f4289s;
        }

        @Override // M4.a.InterfaceC0068a, x4.InterfaceC2055g
        public boolean test(Object obj) {
            return this.f4289s || h.e(obj, this.f4283m);
        }
    }

    a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f4278o = reentrantReadWriteLock;
        this.f4279p = reentrantReadWriteLock.readLock();
        this.f4280q = reentrantReadWriteLock.writeLock();
        this.f4277n = new AtomicReference(f4274u);
        this.f4276m = new AtomicReference();
        this.f4281r = new AtomicReference();
    }

    public static a I0() {
        return new a();
    }

    boolean H0(C0086a c0086a) {
        C0086a[] c0086aArr;
        C0086a[] c0086aArr2;
        do {
            c0086aArr = (C0086a[]) this.f4277n.get();
            if (c0086aArr == f4275v) {
                return false;
            }
            int length = c0086aArr.length;
            c0086aArr2 = new C0086a[length + 1];
            System.arraycopy(c0086aArr, 0, c0086aArr2, 0, length);
            c0086aArr2[length] = c0086a;
        } while (!com.facebook.jni.a.a(this.f4277n, c0086aArr, c0086aArr2));
        return true;
    }

    void J0(C0086a c0086a) {
        C0086a[] c0086aArr;
        C0086a[] c0086aArr2;
        do {
            c0086aArr = (C0086a[]) this.f4277n.get();
            int length = c0086aArr.length;
            if (length == 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                } else if (c0086aArr[i6] == c0086a) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 < 0) {
                return;
            }
            if (length == 1) {
                c0086aArr2 = f4274u;
            } else {
                C0086a[] c0086aArr3 = new C0086a[length - 1];
                System.arraycopy(c0086aArr, 0, c0086aArr3, 0, i6);
                System.arraycopy(c0086aArr, i6 + 1, c0086aArr3, i6, (length - i6) - 1);
                c0086aArr2 = c0086aArr3;
            }
        } while (!com.facebook.jni.a.a(this.f4277n, c0086aArr, c0086aArr2));
    }

    void K0(Object obj) {
        this.f4280q.lock();
        this.f4282s++;
        this.f4276m.lazySet(obj);
        this.f4280q.unlock();
    }

    C0086a[] L0(Object obj) {
        AtomicReference atomicReference = this.f4277n;
        C0086a[] c0086aArr = f4275v;
        C0086a[] c0086aArr2 = (C0086a[]) atomicReference.getAndSet(c0086aArr);
        if (c0086aArr2 != c0086aArr) {
            K0(obj);
        }
        return c0086aArr2;
    }

    @Override // u4.q
    public void b() {
        if (com.facebook.jni.a.a(this.f4281r, null, f.f3235a)) {
            Object objJ = h.j();
            for (C0086a c0086a : L0(objJ)) {
                c0086a.c(objJ, this.f4282s);
            }
        }
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        if (this.f4281r.get() != null) {
            interfaceC2005c.dispose();
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        AbstractC2161b.e(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f4281r.get() != null) {
            return;
        }
        Object objO = h.o(obj);
        K0(objO);
        for (C0086a c0086a : (C0086a[]) this.f4277n.get()) {
            c0086a.c(objO, this.f4282s);
        }
    }

    @Override // u4.l
    protected void n0(q qVar) {
        C0086a c0086a = new C0086a(qVar, this);
        qVar.c(c0086a);
        if (H0(c0086a)) {
            if (c0086a.f4289s) {
                J0(c0086a);
                return;
            } else {
                c0086a.a();
                return;
            }
        }
        Throwable th = (Throwable) this.f4281r.get();
        if (th == f.f3235a) {
            qVar.b();
        } else {
            qVar.onError(th);
        }
    }

    @Override // u4.q
    public void onError(Throwable th) {
        AbstractC2161b.e(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!com.facebook.jni.a.a(this.f4281r, null, th)) {
            P4.a.q(th);
            return;
        }
        Object objN = h.n(th);
        for (C0086a c0086a : L0(objN)) {
            c0086a.c(objN, this.f4282s);
        }
    }
}
