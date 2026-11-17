package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.react.uimanager.ViewDefaults;
import h1.C1502F;
import h1.InterfaceC1503G;
import java.util.Set;
import q0.AbstractC1825k;
import q0.AbstractC1827m;
import q0.p;
import r0.AbstractC1855a;
import t0.f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class BasePool implements f {

    /* renamed from: a, reason: collision with root package name */
    private final Class f10250a;

    /* renamed from: b, reason: collision with root package name */
    final t0.d f10251b;

    /* renamed from: c, reason: collision with root package name */
    final C1502F f10252c;

    /* renamed from: d, reason: collision with root package name */
    final SparseArray f10253d;

    /* renamed from: e, reason: collision with root package name */
    final Set f10254e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f10255f;

    /* renamed from: g, reason: collision with root package name */
    final a f10256g;

    /* renamed from: h, reason: collision with root package name */
    final a f10257h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC1503G f10258i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10259j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class InvalidSizeException extends RuntimeException {
        public InvalidSizeException(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class InvalidValueException extends RuntimeException {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class PoolSizeViolationException extends RuntimeException {
        public PoolSizeViolationException(int i6, int i7, int i8, int i9) {
            super("Pool hard cap violation? Hard cap = " + i6 + " Used size = " + i7 + " Free size = " + i8 + " Request size = " + i9);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class SizeTooLargeException extends InvalidSizeException {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f10260a;

        /* renamed from: b, reason: collision with root package name */
        int f10261b;

        a() {
        }

        public void a(int i6) {
            int i7;
            int i8 = this.f10261b;
            if (i8 < i6 || (i7 = this.f10260a) <= 0) {
                AbstractC1855a.N("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i6), Integer.valueOf(this.f10261b), Integer.valueOf(this.f10260a));
            } else {
                this.f10260a = i7 - 1;
                this.f10261b = i8 - i6;
            }
        }

        public void b(int i6) {
            this.f10260a++;
            this.f10261b += i6;
        }
    }

    public BasePool(t0.d dVar, C1502F c1502f, InterfaceC1503G interfaceC1503G) {
        this.f10250a = getClass();
        this.f10251b = (t0.d) AbstractC1825k.g(dVar);
        C1502F c1502f2 = (C1502F) AbstractC1825k.g(c1502f);
        this.f10252c = c1502f2;
        this.f10258i = (InterfaceC1503G) AbstractC1825k.g(interfaceC1503G);
        this.f10253d = new SparseArray();
        if (c1502f2.f15467f) {
            p();
        } else {
            t(new SparseIntArray(0));
        }
        this.f10254e = AbstractC1827m.b();
        this.f10257h = new a();
        this.f10256g = new a();
    }

    private synchronized void g() {
        try {
            AbstractC1825k.i(!r() || this.f10257h.f10261b == 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void h(SparseIntArray sparseIntArray) {
        this.f10253d.clear();
        for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
            int iKeyAt = sparseIntArray.keyAt(i6);
            this.f10253d.put(iKeyAt, new com.facebook.imagepipeline.memory.a(n(iKeyAt), sparseIntArray.valueAt(i6), 0, this.f10252c.f15467f));
        }
    }

    private synchronized com.facebook.imagepipeline.memory.a k(int i6) {
        return (com.facebook.imagepipeline.memory.a) this.f10253d.get(i6);
    }

    private synchronized void p() {
        try {
            SparseIntArray sparseIntArray = this.f10252c.f15464c;
            if (sparseIntArray != null) {
                h(sparseIntArray);
                this.f10255f = false;
            } else {
                this.f10255f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void t(SparseIntArray sparseIntArray) {
        try {
            AbstractC1825k.g(sparseIntArray);
            this.f10253d.clear();
            SparseIntArray sparseIntArray2 = this.f10252c.f15464c;
            if (sparseIntArray2 != null) {
                for (int i6 = 0; i6 < sparseIntArray2.size(); i6++) {
                    int iKeyAt = sparseIntArray2.keyAt(i6);
                    this.f10253d.put(iKeyAt, new com.facebook.imagepipeline.memory.a(n(iKeyAt), sparseIntArray2.valueAt(i6), sparseIntArray.get(iKeyAt, 0), this.f10252c.f15467f));
                }
                this.f10255f = false;
            } else {
                this.f10255f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void u() {
        if (AbstractC1855a.w(2)) {
            AbstractC1855a.B(this.f10250a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f10256g.f10260a), Integer.valueOf(this.f10256g.f10261b), Integer.valueOf(this.f10257h.f10260a), Integer.valueOf(this.f10257h.f10261b));
        }
    }

    protected abstract Object e(int i6);

    synchronized boolean f(int i6) {
        if (this.f10259j) {
            return true;
        }
        C1502F c1502f = this.f10252c;
        int i7 = c1502f.f15462a;
        int i8 = this.f10256g.f10261b;
        if (i6 > i7 - i8) {
            this.f10258i.f();
            return false;
        }
        int i9 = c1502f.f15463b;
        if (i6 > i9 - (i8 + this.f10257h.f10261b)) {
            w(i9 - i6);
        }
        if (i6 <= i7 - (this.f10256g.f10261b + this.f10257h.f10261b)) {
            return true;
        }
        this.f10258i.f();
        return false;
    }

    @Override // t0.f
    public Object get(int i6) throws Throwable {
        Object objE;
        Object objO;
        g();
        int iL = l(i6);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.a aVarJ = j(iL);
                if (aVarJ != null && (objO = o(aVarJ)) != null) {
                    AbstractC1825k.i(this.f10254e.add(objO));
                    int iM = m(objO);
                    int iN = n(iM);
                    this.f10256g.b(iN);
                    this.f10257h.a(iN);
                    this.f10258i.b(iN);
                    u();
                    if (AbstractC1855a.w(2)) {
                        AbstractC1855a.z(this.f10250a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objO)), Integer.valueOf(iM));
                    }
                    return objO;
                }
                int iN2 = n(iL);
                if (!f(iN2)) {
                    throw new PoolSizeViolationException(this.f10252c.f15462a, this.f10256g.f10261b, this.f10257h.f10261b, iN2);
                }
                this.f10256g.b(iN2);
                if (aVarJ != null) {
                    aVarJ.e();
                }
                try {
                    objE = e(iL);
                } catch (Throwable th) {
                    synchronized (this) {
                        try {
                            this.f10256g.a(iN2);
                            com.facebook.imagepipeline.memory.a aVarJ2 = j(iL);
                            if (aVarJ2 != null) {
                                aVarJ2.b();
                            }
                            p.c(th);
                            objE = null;
                        } finally {
                        }
                    }
                }
                synchronized (this) {
                    try {
                        AbstractC1825k.i(this.f10254e.add(objE));
                        x();
                        this.f10258i.a(iN2);
                        u();
                        if (AbstractC1855a.w(2)) {
                            AbstractC1855a.z(this.f10250a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objE)), Integer.valueOf(iL));
                        }
                    } finally {
                    }
                }
                return objE;
            } finally {
            }
        }
    }

    protected abstract void i(Object obj);

    synchronized com.facebook.imagepipeline.memory.a j(int i6) {
        try {
            com.facebook.imagepipeline.memory.a aVar = (com.facebook.imagepipeline.memory.a) this.f10253d.get(i6);
            if (aVar == null && this.f10255f) {
                if (AbstractC1855a.w(2)) {
                    AbstractC1855a.y(this.f10250a, "creating new bucket %s", Integer.valueOf(i6));
                }
                com.facebook.imagepipeline.memory.a aVarV = v(i6);
                this.f10253d.put(i6, aVarV);
                return aVarV;
            }
            return aVar;
        } finally {
        }
    }

    protected abstract int l(int i6);

    protected abstract int m(Object obj);

    protected abstract int n(int i6);

    protected synchronized Object o(com.facebook.imagepipeline.memory.a aVar) {
        return aVar.c();
    }

    protected void q() {
        this.f10251b.a(this);
        this.f10258i.c(this);
    }

    synchronized boolean r() {
        boolean z6;
        z6 = this.f10256g.f10261b + this.f10257h.f10261b > this.f10252c.f15463b;
        if (z6) {
            this.f10258i.d();
        }
        return z6;
    }

    @Override // t0.f, u0.g
    public void release(Object obj) {
        AbstractC1825k.g(obj);
        int iM = m(obj);
        int iN = n(iM);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.a aVarK = k(iM);
                if (!this.f10254e.remove(obj)) {
                    AbstractC1855a.k(this.f10250a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iM));
                    i(obj);
                    this.f10258i.e(iN);
                } else if (aVarK == null || aVarK.f() || r() || !s(obj)) {
                    if (aVarK != null) {
                        aVarK.b();
                    }
                    if (AbstractC1855a.w(2)) {
                        AbstractC1855a.z(this.f10250a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iM));
                    }
                    i(obj);
                    this.f10256g.a(iN);
                    this.f10258i.e(iN);
                } else {
                    aVarK.h(obj);
                    this.f10257h.b(iN);
                    this.f10256g.a(iN);
                    this.f10258i.g(iN);
                    if (AbstractC1855a.w(2)) {
                        AbstractC1855a.z(this.f10250a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iM));
                    }
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected boolean s(Object obj) {
        AbstractC1825k.g(obj);
        return true;
    }

    com.facebook.imagepipeline.memory.a v(int i6) {
        return new com.facebook.imagepipeline.memory.a(n(i6), ViewDefaults.NUMBER_OF_LINES, 0, this.f10252c.f15467f);
    }

    synchronized void w(int i6) {
        try {
            int i7 = this.f10256g.f10261b;
            int i8 = this.f10257h.f10261b;
            int iMin = Math.min((i7 + i8) - i6, i8);
            if (iMin <= 0) {
                return;
            }
            if (AbstractC1855a.w(2)) {
                AbstractC1855a.A(this.f10250a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i6), Integer.valueOf(this.f10256g.f10261b + this.f10257h.f10261b), Integer.valueOf(iMin));
            }
            u();
            for (int i9 = 0; i9 < this.f10253d.size() && iMin > 0; i9++) {
                com.facebook.imagepipeline.memory.a aVar = (com.facebook.imagepipeline.memory.a) AbstractC1825k.g((com.facebook.imagepipeline.memory.a) this.f10253d.valueAt(i9));
                while (iMin > 0) {
                    Object objG = aVar.g();
                    if (objG == null) {
                        break;
                    }
                    i(objG);
                    int i10 = aVar.f10268a;
                    iMin -= i10;
                    this.f10257h.a(i10);
                }
            }
            u();
            if (AbstractC1855a.w(2)) {
                AbstractC1855a.z(this.f10250a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i6), Integer.valueOf(this.f10256g.f10261b + this.f10257h.f10261b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void x() {
        if (r()) {
            w(this.f10252c.f15463b);
        }
    }

    public BasePool(t0.d dVar, C1502F c1502f, InterfaceC1503G interfaceC1503G, boolean z6) {
        this(dVar, c1502f, interfaceC1503G);
        this.f10259j = z6;
    }
}
