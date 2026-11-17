package t5;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: e, reason: collision with root package name */
    public static final a f17411e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17412f = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_next$volatile");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17413g = AtomicLongFieldUpdater.newUpdater(p.class, "_state$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final C f17414h = new C("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    private final int f17415a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f17416b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17417c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f17418d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(long j6) {
            return (j6 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j6, int i6) {
            return d(j6, 1073741823L) | i6;
        }

        public final long c(long j6, int i6) {
            return d(j6, 1152921503533105152L) | (i6 << 30);
        }

        public final long d(long j6, long j7) {
            return j6 & (~j7);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f17419a;

        public b(int i6) {
            this.f17419a = i6;
        }
    }

    public p(int i6, boolean z6) {
        this.f17415a = i6;
        this.f17416b = z6;
        int i7 = i6 - 1;
        this.f17417c = i7;
        this.f17418d = new AtomicReferenceArray(i6);
        if (i7 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i6 & i7) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final p b(long j6) {
        p pVar = new p(this.f17415a * 2, this.f17416b);
        int i6 = (int) (1073741823 & j6);
        int i7 = (int) ((1152921503533105152L & j6) >> 30);
        while (true) {
            int i8 = this.f17417c;
            if ((i6 & i8) == (i8 & i7)) {
                f17413g.set(pVar, f17411e.d(j6, 1152921504606846976L));
                return pVar;
            }
            Object bVar = f().get(this.f17417c & i6);
            if (bVar == null) {
                bVar = new b(i6);
            }
            pVar.f().set(pVar.f17417c & i6, bVar);
            i6++;
        }
    }

    private final p c(long j6) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17412f;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            if (pVar != null) {
                return pVar;
            }
            androidx.concurrent.futures.b.a(f17412f, this, null, b(j6));
        }
    }

    private final p e(int i6, Object obj) {
        Object obj2 = f().get(this.f17417c & i6);
        if (!(obj2 instanceof b) || ((b) obj2).f17419a != i6) {
            return null;
        }
        f().set(i6 & this.f17417c, obj);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f17418d;
    }

    private final long k() {
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17413g;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            if ((j6 & 1152921504606846976L) != 0) {
                return j6;
            }
            j7 = 1152921504606846976L | j6;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, j7));
        return j7;
    }

    private final p n(int i6, int i7) {
        long j6;
        int i8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17413g;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            i8 = (int) (1073741823 & j6);
            if ((1152921504606846976L & j6) != 0) {
                return l();
            }
        } while (!f17413g.compareAndSet(this, j6, f17411e.b(j6, i7)));
        f().set(this.f17417c & i8, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.Object r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = i()
        L4:
            long r3 = r0.get(r12)
            r1 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r1 = r1 & r3
            r7 = 0
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L18
            t5.p$a r13 = t5.p.f17411e
            int r13 = r13.a(r3)
            return r13
        L18:
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            int r1 = (int) r1
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r3
            r2 = 30
            long r5 = r5 >> r2
            int r9 = (int) r5
            int r10 = r12.f17417c
            int r2 = r9 + 2
            r2 = r2 & r10
            r5 = r1 & r10
            r6 = 1
            if (r2 != r5) goto L32
            return r6
        L32:
            boolean r2 = r12.f17416b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r2 != 0) goto L53
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r12.f()
            r11 = r9 & r10
            java.lang.Object r2 = r2.get(r11)
            if (r2 == 0) goto L53
            int r2 = r12.f17415a
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L52
            int r9 = r9 - r1
            r1 = r9 & r5
            int r2 = r2 >> 1
            if (r1 <= r2) goto L4
        L52:
            return r6
        L53:
            int r1 = r9 + 1
            r1 = r1 & r5
            r2 = r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = i()
            t5.p$a r5 = t5.p.f17411e
            long r5 = r5.c(r3, r2)
            r2 = r12
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L4
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.f()
            r1 = r9 & r10
            r0.set(r1, r13)
            r0 = r12
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = i()
            long r1 = r1.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L8b
            t5.p r0 = r0.l()
            t5.p r0 = r0.e(r9, r13)
            if (r0 != 0) goto L72
        L8b:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: t5.p.a(java.lang.Object):int");
    }

    public final boolean d() {
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17413g;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            if ((j6 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j6) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, 2305843009213693952L | j6));
        return true;
    }

    public final int g() {
        long j6 = f17413g.get(this);
        return (((int) ((j6 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j6))) & 1073741823;
    }

    public final boolean j() {
        long j6 = f17413g.get(this);
        return ((int) (1073741823 & j6)) == ((int) ((j6 & 1152921503533105152L) >> 30));
    }

    public final p l() {
        return c(k());
    }

    public final Object m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17413g;
        while (true) {
            long j6 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j6) != 0) {
                return f17414h;
            }
            int i6 = (int) (1073741823 & j6);
            int i7 = this.f17417c;
            if ((((int) ((1152921503533105152L & j6) >> 30)) & i7) == (i7 & i6)) {
                return null;
            }
            Object obj = f().get(this.f17417c & i6);
            if (obj == null) {
                if (this.f17416b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i8 = (i6 + 1) & 1073741823;
                if (f17413g.compareAndSet(this, j6, f17411e.b(j6, i8))) {
                    f().set(this.f17417c & i6, null);
                    return obj;
                }
                if (this.f17416b) {
                    p pVarN = this;
                    do {
                        pVarN = pVarN.n(i6, i8);
                    } while (pVarN != null);
                    return obj;
                }
            }
        }
    }
}
