package I4;

import A4.g;
import M4.j;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends AtomicReferenceArray implements g {

    /* renamed from: r, reason: collision with root package name */
    private static final Integer f2509r = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: m, reason: collision with root package name */
    final int f2510m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicLong f2511n;

    /* renamed from: o, reason: collision with root package name */
    long f2512o;

    /* renamed from: p, reason: collision with root package name */
    final AtomicLong f2513p;

    /* renamed from: q, reason: collision with root package name */
    final int f2514q;

    public b(int i6) {
        super(j.a(i6));
        this.f2510m = length() - 1;
        this.f2511n = new AtomicLong();
        this.f2513p = new AtomicLong();
        this.f2514q = Math.min(i6 / 4, f2509r.intValue());
    }

    int a(long j6) {
        return ((int) j6) & this.f2510m;
    }

    int b(long j6, int i6) {
        return ((int) j6) & i6;
    }

    Object c(int i6) {
        return get(i6);
    }

    @Override // A4.h
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    void d(long j6) {
        this.f2513p.lazySet(j6);
    }

    void e(int i6, Object obj) {
        lazySet(i6, obj);
    }

    void f(long j6) {
        this.f2511n.lazySet(j6);
    }

    @Override // A4.h
    public boolean isEmpty() {
        return this.f2511n.get() == this.f2513p.get();
    }

    @Override // A4.h
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i6 = this.f2510m;
        long j6 = this.f2511n.get();
        int iB = b(j6, i6);
        if (j6 >= this.f2512o) {
            long j7 = this.f2514q + j6;
            if (c(b(j7, i6)) == null) {
                this.f2512o = j7;
            } else if (c(iB) != null) {
                return false;
            }
        }
        e(iB, obj);
        f(j6 + 1);
        return true;
    }

    @Override // A4.g, A4.h
    public Object poll() {
        long j6 = this.f2513p.get();
        int iA = a(j6);
        Object objC = c(iA);
        if (objC == null) {
            return null;
        }
        d(j6 + 1);
        e(iA, null);
        return objC;
    }
}
