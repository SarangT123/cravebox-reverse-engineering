package x5;

import S4.v;
import g5.o;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import o5.InterfaceC1773l;
import o5.R0;
import q5.l;
import t5.AbstractC1935A;
import t5.AbstractC1936a;
import t5.z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17757c = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "head$volatile");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17758d = AtomicLongFieldUpdater.newUpdater(i.class, "deqIdx$volatile");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17759e = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "tail$volatile");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17760f = AtomicLongFieldUpdater.newUpdater(i.class, "enqIdx$volatile");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f17761g = AtomicIntegerFieldUpdater.newUpdater(i.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    private final int f17762a;

    /* renamed from: b, reason: collision with root package name */
    private final o f17763b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class a extends kotlin.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        public static final a f17764m = new a();

        a() {
            super(2, j.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final k e(long j6, k kVar) {
            return j.h(j6, kVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return e(((Number) obj).longValue(), (k) obj2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class b extends kotlin.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        public static final b f17765m = new b();

        b() {
            super(2, j.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final k e(long j6, k kVar) {
            return j.h(j6, kVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return e(((Number) obj).longValue(), (k) obj2);
        }
    }

    public i(int i6, int i7) {
        this.f17762a = i6;
        if (i6 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i6).toString());
        }
        if (i7 < 0 || i7 > i6) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i6).toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = i6 - i7;
        this.f17763b = new o() { // from class: x5.h
            @Override // g5.o
            public final Object c(Object obj, Object obj2, Object obj3) {
                return i.p(this.f17756m, (Throwable) obj, (v) obj2, (X4.i) obj3);
            }
        };
    }

    private final boolean g(R0 r02) {
        Object objC;
        k kVar = (k) f17759e.get(this);
        long andIncrement = f17760f.getAndIncrement(this);
        a aVar = a.f17764m;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17759e;
        long j6 = andIncrement / j.f17771f;
        loop0: while (true) {
            objC = AbstractC1936a.c(kVar, j6, aVar);
            if (!AbstractC1935A.c(objC)) {
                z zVarB = AbstractC1935A.b(objC);
                while (true) {
                    z zVar = (z) atomicReferenceFieldUpdater.get(this);
                    if (zVar.f17428c >= zVarB.f17428c) {
                        break loop0;
                    }
                    if (!zVarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, zVar, zVarB)) {
                        if (zVar.p()) {
                            zVar.n();
                        }
                    } else if (zVarB.p()) {
                        zVarB.n();
                    }
                }
            } else {
                break;
            }
        }
        k kVar2 = (k) AbstractC1935A.b(objC);
        int i6 = (int) (andIncrement % j.f17771f);
        if (l.a(kVar2.v(), i6, null, r02)) {
            r02.b(kVar2, i6);
            return true;
        }
        if (!l.a(kVar2.v(), i6, j.f17767b, j.f17768c)) {
            return false;
        }
        if (r02 instanceof InterfaceC1773l) {
            m.d(r02, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC1773l) r02).j(v.f4429a, this.f17763b);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + r02).toString());
    }

    private final void h() {
        int i6;
        do {
            i6 = f17761g.get(this);
            if (i6 <= this.f17762a) {
                return;
            }
        } while (!f17761g.compareAndSet(this, i6, this.f17762a));
    }

    private final int i() {
        int andDecrement;
        do {
            andDecrement = f17761g.getAndDecrement(this);
        } while (andDecrement > this.f17762a);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v p(i iVar, Throwable th, v vVar, X4.i iVar2) {
        iVar.q();
        return v.f4429a;
    }

    private final boolean s(Object obj) {
        if (!(obj instanceof InterfaceC1773l)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC1773l interfaceC1773l = (InterfaceC1773l) obj;
        Object objL = interfaceC1773l.l(v.f4429a, null, this.f17763b);
        if (objL == null) {
            return false;
        }
        interfaceC1773l.q(objL);
        return true;
    }

    private final boolean t() {
        Object objC;
        k kVar = (k) f17757c.get(this);
        long andIncrement = f17758d.getAndIncrement(this);
        long j6 = andIncrement / j.f17771f;
        b bVar = b.f17765m;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17757c;
        loop0: while (true) {
            objC = AbstractC1936a.c(kVar, j6, bVar);
            if (AbstractC1935A.c(objC)) {
                break;
            }
            z zVarB = AbstractC1935A.b(objC);
            while (true) {
                z zVar = (z) atomicReferenceFieldUpdater.get(this);
                if (zVar.f17428c >= zVarB.f17428c) {
                    break loop0;
                }
                if (!zVarB.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, zVar, zVarB)) {
                    if (zVar.p()) {
                        zVar.n();
                    }
                } else if (zVarB.p()) {
                    zVarB.n();
                }
            }
        }
        k kVar2 = (k) AbstractC1935A.b(objC);
        kVar2.c();
        if (kVar2.f17428c > j6) {
            return false;
        }
        int i6 = (int) (andIncrement % j.f17771f);
        Object andSet = kVar2.v().getAndSet(i6, j.f17767b);
        if (andSet != null) {
            if (andSet == j.f17770e) {
                return false;
            }
            return s(andSet);
        }
        int i7 = j.f17766a;
        for (int i8 = 0; i8 < i7; i8++) {
            if (kVar2.v().get(i6) == j.f17768c) {
                return true;
            }
        }
        return !l.a(kVar2.v(), i6, j.f17767b, j.f17769d);
    }

    protected final void f(InterfaceC1773l interfaceC1773l) {
        while (i() <= 0) {
            m.d(interfaceC1773l, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (g((R0) interfaceC1773l)) {
                return;
            }
        }
        interfaceC1773l.j(v.f4429a, this.f17763b);
    }

    public final int j() {
        return Math.max(f17761g.get(this), 0);
    }

    public final void q() {
        do {
            int andIncrement = f17761g.getAndIncrement(this);
            if (andIncrement >= this.f17762a) {
                h();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f17762a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!t());
    }

    public final boolean r() {
        while (true) {
            int i6 = f17761g.get(this);
            if (i6 > this.f17762a) {
                h();
            } else {
                if (i6 <= 0) {
                    return false;
                }
                if (f17761g.compareAndSet(this, i6, i6 - 1)) {
                    return true;
                }
            }
        }
    }
}
