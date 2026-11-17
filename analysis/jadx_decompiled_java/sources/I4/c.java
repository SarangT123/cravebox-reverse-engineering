package I4;

import A4.g;
import M4.j;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements g {

    /* renamed from: u, reason: collision with root package name */
    static final int f2515u = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: v, reason: collision with root package name */
    private static final Object f2516v = new Object();

    /* renamed from: n, reason: collision with root package name */
    int f2518n;

    /* renamed from: o, reason: collision with root package name */
    long f2519o;

    /* renamed from: p, reason: collision with root package name */
    final int f2520p;

    /* renamed from: q, reason: collision with root package name */
    AtomicReferenceArray f2521q;

    /* renamed from: r, reason: collision with root package name */
    final int f2522r;

    /* renamed from: s, reason: collision with root package name */
    AtomicReferenceArray f2523s;

    /* renamed from: m, reason: collision with root package name */
    final AtomicLong f2517m = new AtomicLong();

    /* renamed from: t, reason: collision with root package name */
    final AtomicLong f2524t = new AtomicLong();

    public c(int i6) {
        int iA = j.a(Math.max(8, i6));
        int i7 = iA - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iA + 1);
        this.f2521q = atomicReferenceArray;
        this.f2520p = i7;
        a(iA);
        this.f2523s = atomicReferenceArray;
        this.f2522r = i7;
        this.f2519o = iA - 2;
        p(0L);
    }

    private void a(int i6) {
        this.f2518n = Math.min(i6 / 4, f2515u);
    }

    private static int c(long j6, int i6) {
        return b(((int) j6) & i6);
    }

    private long d() {
        return this.f2524t.get();
    }

    private long e() {
        return this.f2517m.get();
    }

    private long f() {
        return this.f2524t.get();
    }

    private static Object g(AtomicReferenceArray atomicReferenceArray, int i6) {
        return atomicReferenceArray.get(i6);
    }

    private AtomicReferenceArray h(AtomicReferenceArray atomicReferenceArray, int i6) {
        int iB = b(i6);
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, iB);
        n(atomicReferenceArray, iB, null);
        return atomicReferenceArray2;
    }

    private long i() {
        return this.f2517m.get();
    }

    private Object k(AtomicReferenceArray atomicReferenceArray, long j6, int i6) {
        this.f2523s = atomicReferenceArray;
        int iC = c(j6, i6);
        Object objG = g(atomicReferenceArray, iC);
        if (objG != null) {
            n(atomicReferenceArray, iC, null);
            m(j6 + 1);
        }
        return objG;
    }

    private void l(AtomicReferenceArray atomicReferenceArray, long j6, int i6, Object obj, long j7) {
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f2521q = atomicReferenceArray2;
        this.f2519o = (j7 + j6) - 1;
        n(atomicReferenceArray2, i6, obj);
        o(atomicReferenceArray, atomicReferenceArray2);
        n(atomicReferenceArray, i6, f2516v);
        p(j6 + 1);
    }

    private void m(long j6) {
        this.f2524t.lazySet(j6);
    }

    private static void n(AtomicReferenceArray atomicReferenceArray, int i6, Object obj) {
        atomicReferenceArray.lazySet(i6, obj);
    }

    private void o(AtomicReferenceArray atomicReferenceArray, AtomicReferenceArray atomicReferenceArray2) {
        n(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void p(long j6) {
        this.f2517m.lazySet(j6);
    }

    private boolean q(AtomicReferenceArray atomicReferenceArray, Object obj, long j6, int i6) {
        n(atomicReferenceArray, i6, obj);
        p(j6 + 1);
        return true;
    }

    @Override // A4.h
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // A4.h
    public boolean isEmpty() {
        return i() == f();
    }

    @Override // A4.h
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f2521q;
        long jE = e();
        int i6 = this.f2520p;
        int iC = c(jE, i6);
        if (jE < this.f2519o) {
            return q(atomicReferenceArray, obj, jE, iC);
        }
        long j6 = this.f2518n + jE;
        if (g(atomicReferenceArray, c(j6, i6)) == null) {
            this.f2519o = j6 - 1;
            return q(atomicReferenceArray, obj, jE, iC);
        }
        if (g(atomicReferenceArray, c(jE + 1, i6)) == null) {
            return q(atomicReferenceArray, obj, jE, iC);
        }
        l(atomicReferenceArray, jE, iC, obj, i6);
        return true;
    }

    @Override // A4.g, A4.h
    public Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f2523s;
        long jD = d();
        int i6 = this.f2522r;
        int iC = c(jD, i6);
        Object objG = g(atomicReferenceArray, iC);
        boolean z6 = objG == f2516v;
        if (objG == null || z6) {
            if (z6) {
                return k(h(atomicReferenceArray, i6 + 1), jD, i6);
            }
            return null;
        }
        n(atomicReferenceArray, iC, null);
        m(jD + 1);
        return objG;
    }

    private static int b(int i6) {
        return i6;
    }
}
