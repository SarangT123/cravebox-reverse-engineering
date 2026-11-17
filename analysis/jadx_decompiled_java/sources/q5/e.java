package q5;

import S4.k;
import androidx.appcompat.app.y;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k5.InterfaceC1645e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import o5.AbstractC1781p;
import o5.C1777n;
import o5.InterfaceC1773l;
import o5.R0;
import t5.AbstractC1935A;
import t5.AbstractC1936a;
import t5.AbstractC1937b;
import t5.AbstractC1944i;
import t5.B;
import t5.z;
import w5.InterfaceC2034a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e implements g {

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17020p = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17021q = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17022r = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17023s = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17024t = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17025u = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17026v = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17027w = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17028x = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* renamed from: m, reason: collision with root package name */
    private final int f17029m;

    /* renamed from: n, reason: collision with root package name */
    public final Function1 f17030n;

    /* renamed from: o, reason: collision with root package name */
    private final g5.o f17031o;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class a implements i, R0 {

        /* renamed from: m, reason: collision with root package name */
        private Object f17032m = f.f17050p;

        /* renamed from: n, reason: collision with root package name */
        private C1777n f17033n;

        public a() {
        }

        private final Object f(m mVar, int i6, long j6, X4.e eVar) throws Throwable {
            Boolean boolA;
            Function1 function1;
            m mVarP;
            e eVar2 = e.this;
            C1777n c1777nB = AbstractC1781p.b(Y4.b.c(eVar));
            try {
                this.f17033n = c1777nB;
                try {
                    Object objW0 = eVar2.W0(mVar, i6, j6, this);
                    if (objW0 == f.f17047m) {
                        eVar2.G0(this, mVar, i6);
                    } else {
                        g5.o oVarB = null;
                        if (objW0 == f.f17049o) {
                            if (j6 < eVar2.e0()) {
                                mVar.c();
                            }
                            m mVar2 = (m) e.Y().get(eVar2);
                            while (true) {
                                if (eVar2.m0()) {
                                    h();
                                    break;
                                }
                                long andIncrement = e.Z().getAndIncrement(eVar2);
                                int i7 = f.f17036b;
                                long j7 = andIncrement / i7;
                                int i8 = (int) (andIncrement % i7);
                                if (mVar2.f17428c != j7) {
                                    mVarP = eVar2.P(j7, mVar2);
                                    if (mVarP == null) {
                                    }
                                } else {
                                    mVarP = mVar2;
                                }
                                objW0 = eVar2.W0(mVarP, i8, andIncrement, this);
                                if (objW0 == f.f17047m) {
                                    eVar2.G0(this, mVarP, i8);
                                    break;
                                }
                                if (objW0 == f.f17049o) {
                                    if (andIncrement < eVar2.e0()) {
                                        mVarP.c();
                                    }
                                    mVar2 = mVarP;
                                } else {
                                    if (objW0 == f.f17048n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVarP.c();
                                    this.f17032m = objW0;
                                    this.f17033n = null;
                                    boolA = kotlin.coroutines.jvm.internal.b.a(true);
                                    function1 = eVar2.f17030n;
                                    if (function1 != null) {
                                    }
                                }
                            }
                            c1777nB.j(boolA, oVarB);
                        } else {
                            mVar.c();
                            this.f17032m = objW0;
                            this.f17033n = null;
                            boolA = kotlin.coroutines.jvm.internal.b.a(true);
                            function1 = eVar2.f17030n;
                            if (function1 != null) {
                                oVarB = eVar2.B(function1, objW0);
                            }
                            c1777nB.j(boolA, oVarB);
                        }
                    }
                    Object objY = c1777nB.y();
                    if (objY == Y4.b.e()) {
                        kotlin.coroutines.jvm.internal.h.c(eVar);
                    }
                    return objY;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c1777nB.N();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private final boolean g() throws Throwable {
            this.f17032m = f.z();
            Throwable thU = e.this.U();
            if (thU == null) {
                return false;
            }
            throw B.a(thU);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            C1777n c1777n = this.f17033n;
            kotlin.jvm.internal.m.c(c1777n);
            this.f17033n = null;
            this.f17032m = f.z();
            Throwable thU = e.this.U();
            if (thU == null) {
                k.a aVar = S4.k.f4417m;
                c1777n.resumeWith(S4.k.a(Boolean.FALSE));
            } else {
                k.a aVar2 = S4.k.f4417m;
                c1777n.resumeWith(S4.k.a(S4.l.a(thU)));
            }
        }

        @Override // q5.i
        public Object a(X4.e eVar) throws Throwable {
            m mVarP;
            boolean zG = true;
            if (this.f17032m == f.f17050p || this.f17032m == f.z()) {
                e eVar2 = e.this;
                m mVar = (m) e.Y().get(eVar2);
                while (!eVar2.m0()) {
                    long andIncrement = e.Z().getAndIncrement(eVar2);
                    int i6 = f.f17036b;
                    long j6 = andIncrement / i6;
                    int i7 = (int) (andIncrement % i6);
                    if (mVar.f17428c != j6) {
                        mVarP = eVar2.P(j6, mVar);
                        if (mVarP == null) {
                            continue;
                        }
                    } else {
                        mVarP = mVar;
                    }
                    Object objW0 = eVar2.W0(mVarP, i7, andIncrement, null);
                    if (objW0 == f.f17047m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objW0 == f.f17049o) {
                        if (andIncrement < eVar2.e0()) {
                            mVarP.c();
                        }
                        mVar = mVarP;
                    } else {
                        if (objW0 == f.f17048n) {
                            return f(mVarP, i7, andIncrement, eVar);
                        }
                        mVarP.c();
                        this.f17032m = objW0;
                    }
                }
                zG = g();
            }
            return kotlin.coroutines.jvm.internal.b.a(zG);
        }

        @Override // o5.R0
        public void b(z zVar, int i6) {
            C1777n c1777n = this.f17033n;
            if (c1777n != null) {
                c1777n.b(zVar, i6);
            }
        }

        public final boolean i(Object obj) {
            C1777n c1777n = this.f17033n;
            kotlin.jvm.internal.m.c(c1777n);
            this.f17033n = null;
            this.f17032m = obj;
            Boolean bool = Boolean.TRUE;
            e eVar = e.this;
            Function1 function1 = eVar.f17030n;
            return f.B(c1777n, bool, function1 != null ? eVar.B(function1, obj) : null);
        }

        public final void j() {
            C1777n c1777n = this.f17033n;
            kotlin.jvm.internal.m.c(c1777n);
            this.f17033n = null;
            this.f17032m = f.z();
            Throwable thU = e.this.U();
            if (thU == null) {
                k.a aVar = S4.k.f4417m;
                c1777n.resumeWith(S4.k.a(Boolean.FALSE));
            } else {
                k.a aVar2 = S4.k.f4417m;
                c1777n.resumeWith(S4.k.a(S4.l.a(thU)));
            }
        }

        @Override // q5.i
        public Object next() throws Throwable {
            Object obj = this.f17032m;
            if (obj == f.f17050p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f17032m = f.f17050p;
            if (obj != f.z()) {
                return obj;
            }
            throw B.a(e.this.X());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class b extends kotlin.jvm.internal.k implements g5.o {
        b(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // g5.o
        public /* bridge */ /* synthetic */ Object c(Object obj, Object obj2, Object obj3) {
            e((Throwable) obj, obj2, (X4.i) obj3);
            return S4.v.f4429a;
        }

        public final void e(Throwable th, Object obj, X4.i iVar) {
            ((e) this.receiver).x0(th, obj, iVar);
        }
    }

    public e(int i6, Function1 function1) {
        this.f17029m = i6;
        this.f17030n = function1;
        if (i6 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i6 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = f.A(i6);
        this.completedExpandBuffersAndPauseFlag$volatile = S();
        m mVar = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar;
        this.receiveSegment$volatile = mVar;
        if (r0()) {
            mVar = f.f17035a;
            kotlin.jvm.internal.m.d(mVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar;
        this.f17031o = function1 != null ? new g5.o() { // from class: q5.b
            @Override // g5.o
            public final Object c(Object obj, Object obj2, Object obj3) {
                e eVar = this.f17015m;
                y.a(obj);
                return e.E0(eVar, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = f.f17053s;
    }

    private final Object A0(Object obj, X4.e eVar) {
        UndeliveredElementException undeliveredElementExceptionC;
        C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
        c1777n.E();
        Function1 function1 = this.f17030n;
        if (function1 == null || (undeliveredElementExceptionC = t5.v.c(function1, obj, null, 2, null)) == null) {
            Throwable thB0 = b0();
            k.a aVar = S4.k.f4417m;
            c1777n.resumeWith(S4.k.a(S4.l.a(thB0)));
        } else {
            S4.a.a(undeliveredElementExceptionC, b0());
            k.a aVar2 = S4.k.f4417m;
            c1777n.resumeWith(S4.k.a(S4.l.a(undeliveredElementExceptionC)));
        }
        Object objY = c1777n.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Y4.b.e() ? objY : S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g5.o B(final Function1 function1, final Object obj) {
        return new g5.o() { // from class: q5.c
            @Override // g5.o
            public final Object c(Object obj2, Object obj3, Object obj4) {
                return e.D(function1, obj, (Throwable) obj2, obj3, (X4.i) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(Object obj, InterfaceC1773l interfaceC1773l) {
        Function1 function1 = this.f17030n;
        if (function1 != null) {
            t5.v.a(function1, obj, interfaceC1773l.getContext());
        }
        Throwable thB0 = b0();
        k.a aVar = S4.k.f4417m;
        interfaceC1773l.resumeWith(S4.k.a(S4.l.a(thB0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC1645e C(Function1 function1) {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v D(Function1 function1, Object obj, Throwable th, Object obj2, X4.i iVar) {
        t5.v.a(function1, obj, iVar);
        return S4.v.f4429a;
    }

    private final boolean E(long j6) {
        return j6 < S() || j6 < a0() + ((long) this.f17029m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g5.o E0(final e eVar, final InterfaceC2034a interfaceC2034a, Object obj, final Object obj2) {
        return new g5.o(obj2, eVar, interfaceC2034a) { // from class: q5.d

            /* renamed from: m, reason: collision with root package name */
            public final /* synthetic */ Object f17018m;

            /* renamed from: n, reason: collision with root package name */
            public final /* synthetic */ e f17019n;

            @Override // g5.o
            public final Object c(Object obj3, Object obj4, Object obj5) {
                return e.F0(this.f17018m, this.f17019n, null, (Throwable) obj3, obj4, (X4.i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.v F0(Object obj, e eVar, InterfaceC2034a interfaceC2034a, Throwable th, Object obj2, X4.i iVar) {
        if (obj != f.z()) {
            t5.v.a(eVar.f17030n, obj, interfaceC2034a.getContext());
        }
        return S4.v.f4429a;
    }

    private final void G(m mVar, long j6) {
        Object objB = AbstractC1944i.b(null, 1, null);
        loop0: while (mVar != null) {
            for (int i6 = f.f17036b - 1; -1 < i6; i6--) {
                if ((mVar.f17428c * f.f17036b) + i6 < j6) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = mVar.B(i6);
                    if (objB2 != null && objB2 != f.f17039e) {
                        if (!(objB2 instanceof w)) {
                            if (!(objB2 instanceof R0)) {
                                break;
                            }
                            if (mVar.v(i6, objB2, f.z())) {
                                objB = AbstractC1944i.c(objB, objB2);
                                mVar.C(i6, true);
                                break;
                            }
                        } else {
                            if (mVar.v(i6, objB2, f.z())) {
                                objB = AbstractC1944i.c(objB, ((w) objB2).f17076a);
                                mVar.C(i6, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar.v(i6, objB2, f.z())) {
                            mVar.t();
                            break;
                        }
                    }
                }
            }
            mVar = (m) mVar.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                L0((R0) objB);
                return;
            }
            kotlin.jvm.internal.m.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                L0((R0) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G0(R0 r02, m mVar, int i6) {
        D0();
        r02.b(mVar, i6);
    }

    private final m H() {
        Object obj = f17026v.get(this);
        m mVar = (m) f17024t.get(this);
        if (mVar.f17428c > ((m) obj).f17428c) {
            obj = mVar;
        }
        m mVar2 = (m) f17025u.get(this);
        if (mVar2.f17428c > ((m) obj).f17428c) {
            obj = mVar2;
        }
        return (m) AbstractC1936a.b((AbstractC1937b) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H0(R0 r02, m mVar, int i6) {
        r02.b(mVar, i6 + f.f17036b);
    }

    static /* synthetic */ Object I0(e eVar, X4.e eVar2) throws Throwable {
        m mVar;
        m mVar2 = (m) Y().get(eVar);
        while (!eVar.m0()) {
            long andIncrement = Z().getAndIncrement(eVar);
            int i6 = f.f17036b;
            long j6 = andIncrement / i6;
            int i7 = (int) (andIncrement % i6);
            if (mVar2.f17428c != j6) {
                m mVarP = eVar.P(j6, mVar2);
                if (mVarP == null) {
                    continue;
                } else {
                    mVar = mVarP;
                }
            } else {
                mVar = mVar2;
            }
            e eVar3 = eVar;
            Object objW0 = eVar3.W0(mVar, i7, andIncrement, null);
            if (objW0 == f.f17047m) {
                throw new IllegalStateException("unexpected");
            }
            if (objW0 != f.f17049o) {
                if (objW0 == f.f17048n) {
                    return eVar3.J0(mVar, i7, andIncrement, eVar2);
                }
                mVar.c();
                return objW0;
            }
            if (andIncrement < eVar3.e0()) {
                mVar.c();
            }
            eVar = eVar3;
            mVar2 = mVar;
        }
        throw B.a(eVar.X());
    }

    private final void J(long j6) {
        K0(K(j6));
    }

    private final Object J0(m mVar, int i6, long j6, X4.e eVar) {
        m mVar2;
        C1777n c1777nB = AbstractC1781p.b(Y4.b.c(eVar));
        try {
            Object objW0 = W0(mVar, i6, j6, c1777nB);
            if (objW0 == f.f17047m) {
                G0(c1777nB, mVar, i6);
            } else {
                InterfaceC1645e interfaceC1645eC = null;
                interfaceC1645eC = null;
                if (objW0 == f.f17049o) {
                    if (j6 < e0()) {
                        mVar.c();
                    }
                    m mVar3 = (m) Y().get(this);
                    while (true) {
                        if (m0()) {
                            z0(c1777nB);
                            break;
                        }
                        long andIncrement = Z().getAndIncrement(this);
                        int i7 = f.f17036b;
                        long j7 = andIncrement / i7;
                        int i8 = (int) (andIncrement % i7);
                        if (mVar3.f17428c != j7) {
                            m mVarP = P(j7, mVar3);
                            if (mVarP != null) {
                                mVar2 = mVarP;
                            }
                        } else {
                            mVar2 = mVar3;
                        }
                        objW0 = W0(mVar2, i8, andIncrement, c1777nB);
                        m mVar4 = mVar2;
                        if (objW0 == f.f17047m) {
                            C1777n c1777n = c1777nB != null ? c1777nB : null;
                            if (c1777n != null) {
                                G0(c1777n, mVar4, i8);
                            }
                        } else if (objW0 == f.f17049o) {
                            if (andIncrement < e0()) {
                                mVar4.c();
                            }
                            mVar3 = mVar4;
                        } else {
                            if (objW0 == f.f17048n) {
                                throw new IllegalStateException("unexpected");
                            }
                            mVar4.c();
                            Function1 function1 = this.f17030n;
                            if (function1 != null) {
                                interfaceC1645eC = C(function1);
                            }
                        }
                    }
                } else {
                    mVar.c();
                    Function1 function12 = this.f17030n;
                    if (function12 != null) {
                        interfaceC1645eC = C(function12);
                    }
                }
                c1777nB.j(objW0, (g5.o) interfaceC1645eC);
            }
            Object objY = c1777nB.y();
            if (objY == Y4.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            return objY;
        } catch (Throwable th) {
            c1777nB.N();
            throw th;
        }
    }

    private final m K(long j6) {
        m mVarH = H();
        if (q0()) {
            long jS0 = s0(mVarH);
            if (jS0 != -1) {
                M(jS0);
            }
        }
        G(mVarH, j6);
        return mVarH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r12 = (q5.m) r12.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void K0(q5.m r12) {
        /*
            r11 = this;
            kotlin.jvm.functions.Function1 r0 = r11.f17030n
            r1 = 0
            r2 = 1
            java.lang.Object r3 = t5.AbstractC1944i.b(r1, r2, r1)
        L8:
            int r4 = q5.f.f17036b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb3
            long r6 = r12.f17428c
            int r8 = q5.f.f17036b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L16:
            java.lang.Object r8 = r12.B(r4)
            t5.C r9 = q5.f.f()
            if (r8 == r9) goto Lbb
            t5.C r9 = q5.f.f17038d
            if (r8 != r9) goto L48
            long r9 = r11.a0()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            t5.C r9 = q5.f.z()
            boolean r8 = r12.v(r4, r8, r9)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L40
            java.lang.Object r5 = r12.A(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = t5.v.b(r0, r5, r1)
        L40:
            r12.w(r4)
            r12.t()
            goto Laf
        L48:
            t5.C r9 = q5.f.k()
            if (r8 == r9) goto La2
            if (r8 != 0) goto L51
            goto La2
        L51:
            boolean r9 = r8 instanceof o5.R0
            if (r9 != 0) goto L6e
            boolean r9 = r8 instanceof q5.w
            if (r9 == 0) goto L5a
            goto L6e
        L5a:
            t5.C r9 = q5.f.p()
            if (r8 == r9) goto Lbb
            t5.C r9 = q5.f.q()
            if (r8 != r9) goto L67
            goto Lbb
        L67:
            t5.C r9 = q5.f.p()
            if (r8 == r9) goto L16
            goto Laf
        L6e:
            long r9 = r11.a0()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            boolean r9 = r8 instanceof q5.w
            if (r9 == 0) goto L80
            r9 = r8
            q5.w r9 = (q5.w) r9
            o5.R0 r9 = r9.f17076a
            goto L83
        L80:
            r9 = r8
            o5.R0 r9 = (o5.R0) r9
        L83:
            t5.C r10 = q5.f.z()
            boolean r8 = r12.v(r4, r8, r10)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L97
            java.lang.Object r5 = r12.A(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = t5.v.b(r0, r5, r1)
        L97:
            java.lang.Object r3 = t5.AbstractC1944i.c(r3, r9)
            r12.w(r4)
            r12.t()
            goto Laf
        La2:
            t5.C r9 = q5.f.z()
            boolean r8 = r12.v(r4, r8, r9)
            if (r8 == 0) goto L16
            r12.t()
        Laf:
            int r4 = r4 + (-1)
            goto Lb
        Lb3:
            t5.b r12 = r12.h()
            q5.m r12 = (q5.m) r12
            if (r12 != 0) goto L8
        Lbb:
            if (r3 == 0) goto Le1
            boolean r12 = r3 instanceof java.util.ArrayList
            if (r12 != 0) goto Lc7
            o5.R0 r3 = (o5.R0) r3
            r11.M0(r3)
            goto Le1
        Lc7:
            java.lang.String r12 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>"
            kotlin.jvm.internal.m.d(r3, r12)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r12 = r3.size()
            int r12 = r12 - r2
        Ld3:
            if (r5 >= r12) goto Le1
            java.lang.Object r0 = r3.get(r12)
            o5.R0 r0 = (o5.R0) r0
            r11.M0(r0)
            int r12 = r12 + (-1)
            goto Ld3
        Le1:
            if (r1 != 0) goto Le4
            return
        Le4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.K0(q5.m):void");
    }

    private final void L() {
        o0();
    }

    private final void L0(R0 r02) {
        N0(r02, true);
    }

    private final void M0(R0 r02) {
        N0(r02, false);
    }

    private final void N() {
        if (r0()) {
            return;
        }
        m mVar = (m) f17026v.get(this);
        while (true) {
            long andIncrement = f17022r.getAndIncrement(this);
            int i6 = f.f17036b;
            long j6 = andIncrement / i6;
            if (e0() <= andIncrement) {
                if (mVar.f17428c < j6 && mVar.f() != null) {
                    w0(j6, mVar);
                }
                i0(this, 0L, 1, null);
                return;
            }
            if (mVar.f17428c != j6) {
                m mVarO = O(j6, mVar, andIncrement);
                if (mVarO == null) {
                    continue;
                } else {
                    mVar = mVarO;
                }
            }
            if (U0(mVar, (int) (andIncrement % i6), andIncrement)) {
                i0(this, 0L, 1, null);
                return;
            }
            i0(this, 0L, 1, null);
        }
    }

    private final void N0(R0 r02, boolean z6) {
        if (r02 instanceof InterfaceC1773l) {
            X4.e eVar = (X4.e) r02;
            k.a aVar = S4.k.f4417m;
            eVar.resumeWith(S4.k.a(S4.l.a(z6 ? X() : b0())));
        } else {
            if (r02 instanceof a) {
                ((a) r02).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + r02).toString());
        }
    }

    private final m O(long j6, m mVar, long j7) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17026v;
        Function2 function2 = (Function2) f.y();
        loop0: while (true) {
            objC = AbstractC1936a.c(mVar, j6, function2);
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
        if (AbstractC1935A.c(objC)) {
            L();
            w0(j6, mVar);
            i0(this, 0L, 1, null);
            return null;
        }
        m mVar2 = (m) AbstractC1935A.b(objC);
        if (mVar2.f17428c <= j6) {
            return mVar2;
        }
        long j8 = mVar2.f17428c;
        int i6 = f.f17036b;
        if (f17022r.compareAndSet(this, j7 + 1, j8 * i6)) {
            h0((mVar2.f17428c * i6) - j7);
        } else {
            i0(this, 0L, 1, null);
        }
        return null;
    }

    static /* synthetic */ Object O0(e eVar, Object obj, X4.e eVar2) {
        m mVar;
        m mVar2 = (m) c0().get(eVar);
        while (true) {
            long andIncrement = d0().getAndIncrement(eVar);
            long j6 = andIncrement & 1152921504606846975L;
            boolean zP0 = eVar.p0(andIncrement);
            int i6 = f.f17036b;
            long j7 = j6 / i6;
            int i7 = (int) (j6 % i6);
            if (mVar2.f17428c != j7) {
                m mVarQ = eVar.Q(j7, mVar2);
                if (mVarQ != null) {
                    mVar = mVarQ;
                } else if (zP0) {
                    Object objA0 = eVar.A0(obj, eVar2);
                    if (objA0 == Y4.b.e()) {
                        return objA0;
                    }
                }
            } else {
                mVar = mVar2;
            }
            e eVar3 = eVar;
            Object obj2 = obj;
            int iY0 = eVar3.Y0(mVar, i7, obj2, j6, null, zP0);
            if (iY0 == 0) {
                mVar.c();
                break;
            }
            if (iY0 == 1) {
                break;
            }
            if (iY0 != 2) {
                if (iY0 == 3) {
                    Object objP0 = eVar3.P0(mVar, i7, obj2, j6, eVar2);
                    if (objP0 == Y4.b.e()) {
                        return objP0;
                    }
                } else if (iY0 != 4) {
                    if (iY0 == 5) {
                        mVar.c();
                    }
                    eVar = eVar3;
                    mVar2 = mVar;
                    obj = obj2;
                } else {
                    if (j6 < eVar3.a0()) {
                        mVar.c();
                    }
                    Object objA02 = eVar3.A0(obj2, eVar2);
                    if (objA02 == Y4.b.e()) {
                        return objA02;
                    }
                }
            } else if (zP0) {
                mVar.t();
                Object objA03 = eVar3.A0(obj2, eVar2);
                if (objA03 == Y4.b.e()) {
                    return objA03;
                }
            }
        }
        return S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m P(long j6, m mVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17025u;
        Function2 function2 = (Function2) f.y();
        loop0: while (true) {
            objC = AbstractC1936a.c(mVar, j6, function2);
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
        if (AbstractC1935A.c(objC)) {
            L();
            if (mVar.f17428c * f.f17036b < e0()) {
                mVar.c();
            }
            return null;
        }
        m mVar2 = (m) AbstractC1935A.b(objC);
        if (!r0() && j6 <= S() / f.f17036b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f17026v;
            while (true) {
                z zVar2 = (z) atomicReferenceFieldUpdater2.get(this);
                if (zVar2.f17428c >= mVar2.f17428c || !mVar2.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, zVar2, mVar2)) {
                    if (zVar2.p()) {
                        zVar2.n();
                    }
                } else if (mVar2.p()) {
                    mVar2.n();
                }
            }
        }
        long j7 = mVar2.f17428c;
        if (j7 <= j6) {
            return mVar2;
        }
        int i6 = f.f17036b;
        a1(j7 * i6);
        if (mVar2.f17428c * i6 < e0()) {
            mVar2.c();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object P0(q5.m r17, int r18, java.lang.Object r19, long r20, X4.e r22) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.P0(q5.m, int, java.lang.Object, long, X4.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m Q(long j6, m mVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17024t;
        Function2 function2 = (Function2) f.y();
        loop0: while (true) {
            objC = AbstractC1936a.c(mVar, j6, function2);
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
        if (AbstractC1935A.c(objC)) {
            L();
            if (mVar.f17428c * f.f17036b < a0()) {
                mVar.c();
            }
            return null;
        }
        m mVar2 = (m) AbstractC1935A.b(objC);
        long j7 = mVar2.f17428c;
        if (j7 <= j6) {
            return mVar2;
        }
        int i6 = f.f17036b;
        b1(j7 * i6);
        if (mVar2.f17428c * i6 < a0()) {
            mVar2.c();
        }
        return null;
    }

    private final boolean Q0(long j6) {
        if (p0(j6)) {
            return false;
        }
        return !E(j6 & 1152921504606846975L);
    }

    private final boolean R0(Object obj, Object obj2) {
        if (obj instanceof a) {
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (obj instanceof InterfaceC1773l) {
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC1773l interfaceC1773l = (InterfaceC1773l) obj;
            Function1 function1 = this.f17030n;
            return f.B(interfaceC1773l, obj2, (g5.o) (function1 != null ? C(function1) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final long S() {
        return f17022r.get(this);
    }

    private final boolean S0(Object obj, m mVar, int i6) {
        if (obj instanceof InterfaceC1773l) {
            kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return f.C((InterfaceC1773l) obj, S4.v.f4429a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean U0(m mVar, int i6, long j6) {
        Object objB = mVar.B(i6);
        if (!(objB instanceof R0) || j6 < f17021q.get(this) || !mVar.v(i6, objB, f.f17041g)) {
            return V0(mVar, i6, j6);
        }
        if (S0(objB, mVar, i6)) {
            mVar.F(i6, f.f17038d);
            return true;
        }
        mVar.F(i6, f.f17044j);
        mVar.C(i6, false);
        return false;
    }

    private final boolean V0(m mVar, int i6, long j6) {
        while (true) {
            Object objB = mVar.B(i6);
            if (objB instanceof R0) {
                if (j6 < f17021q.get(this)) {
                    if (mVar.v(i6, objB, new w((R0) objB))) {
                        return true;
                    }
                } else if (mVar.v(i6, objB, f.f17041g)) {
                    if (S0(objB, mVar, i6)) {
                        mVar.F(i6, f.f17038d);
                        return true;
                    }
                    mVar.F(i6, f.f17044j);
                    mVar.C(i6, false);
                    return false;
                }
            } else {
                if (objB == f.f17044j) {
                    return false;
                }
                if (objB == null) {
                    if (mVar.v(i6, objB, f.f17039e)) {
                        return true;
                    }
                } else {
                    if (objB == f.f17038d || objB == f.f17042h || objB == f.f17043i || objB == f.f17045k || objB == f.z()) {
                        return true;
                    }
                    if (objB != f.f17040f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object W0(m mVar, int i6, long j6, Object obj) {
        Object objB = mVar.B(i6);
        if (objB == null) {
            if (j6 >= (f17020p.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return f.f17048n;
                }
                if (mVar.v(i6, objB, obj)) {
                    N();
                    return f.f17047m;
                }
            }
        } else if (objB == f.f17038d && mVar.v(i6, objB, f.f17043i)) {
            N();
            return mVar.D(i6);
        }
        return X0(mVar, i6, j6, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable X() {
        Throwable thU = U();
        return thU == null ? new ClosedReceiveChannelException("Channel was closed") : thU;
    }

    private final Object X0(m mVar, int i6, long j6, Object obj) {
        while (true) {
            Object objB = mVar.B(i6);
            if (objB == null || objB == f.f17039e) {
                if (j6 < (f17020p.get(this) & 1152921504606846975L)) {
                    if (mVar.v(i6, objB, f.f17042h)) {
                        N();
                        return f.f17049o;
                    }
                } else {
                    if (obj == null) {
                        return f.f17048n;
                    }
                    if (mVar.v(i6, objB, obj)) {
                        N();
                        return f.f17047m;
                    }
                }
            } else {
                if (objB != f.f17038d) {
                    if (objB != f.f17044j && objB != f.f17042h) {
                        if (objB == f.z()) {
                            N();
                            return f.f17049o;
                        }
                        if (objB != f.f17041g && mVar.v(i6, objB, f.f17040f)) {
                            boolean z6 = objB instanceof w;
                            if (z6) {
                                objB = ((w) objB).f17076a;
                            }
                            if (S0(objB, mVar, i6)) {
                                mVar.F(i6, f.f17043i);
                                N();
                                return mVar.D(i6);
                            }
                            mVar.F(i6, f.f17044j);
                            mVar.C(i6, false);
                            if (z6) {
                                N();
                            }
                            return f.f17049o;
                        }
                    }
                    return f.f17049o;
                }
                if (mVar.v(i6, objB, f.f17043i)) {
                    N();
                    return mVar.D(i6);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y() {
        return f17025u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Y0(m mVar, int i6, Object obj, long j6, Object obj2, boolean z6) {
        mVar.G(i6, obj);
        if (z6) {
            return Z0(mVar, i6, obj, j6, obj2, z6);
        }
        Object objB = mVar.B(i6);
        if (objB == null) {
            if (E(j6)) {
                if (mVar.v(i6, null, f.f17038d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.v(i6, null, obj2)) {
                    return 2;
                }
            }
        } else if (objB instanceof R0) {
            mVar.w(i6);
            if (R0(objB, obj)) {
                mVar.F(i6, f.f17043i);
                C0();
                return 0;
            }
            if (mVar.x(i6, f.f17045k) == f.f17045k) {
                return 5;
            }
            mVar.C(i6, true);
            return 5;
        }
        return Z0(mVar, i6, obj, j6, obj2, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater Z() {
        return f17021q;
    }

    private final int Z0(m mVar, int i6, Object obj, long j6, Object obj2, boolean z6) {
        while (true) {
            Object objB = mVar.B(i6);
            if (objB == null) {
                if (!E(j6) || z6) {
                    if (z6) {
                        if (mVar.v(i6, null, f.f17044j)) {
                            mVar.C(i6, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (mVar.v(i6, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (mVar.v(i6, null, f.f17038d)) {
                    return 1;
                }
            } else {
                if (objB != f.f17039e) {
                    if (objB == f.f17045k) {
                        mVar.w(i6);
                        return 5;
                    }
                    if (objB == f.f17042h) {
                        mVar.w(i6);
                        return 5;
                    }
                    if (objB == f.z()) {
                        mVar.w(i6);
                        L();
                        return 4;
                    }
                    mVar.w(i6);
                    if (objB instanceof w) {
                        objB = ((w) objB).f17076a;
                    }
                    if (R0(objB, obj)) {
                        mVar.F(i6, f.f17043i);
                        C0();
                        return 0;
                    }
                    if (mVar.x(i6, f.f17045k) != f.f17045k) {
                        mVar.C(i6, true);
                    }
                    return 5;
                }
                if (mVar.v(i6, objB, f.f17038d)) {
                    return 1;
                }
            }
        }
    }

    private final void a1(long j6) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17021q;
        while (true) {
            long j7 = atomicLongFieldUpdater.get(this);
            if (j7 >= j6) {
                return;
            }
            long j8 = j6;
            if (f17021q.compareAndSet(this, j7, j8)) {
                return;
            } else {
                j6 = j8;
            }
        }
    }

    private final void b1(long j6) {
        long j7;
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17020p;
        do {
            j7 = atomicLongFieldUpdater.get(this);
            j8 = 1152921504606846975L & j7;
            if (j8 >= j6) {
                return;
            }
        } while (!f17020p.compareAndSet(this, j7, f.w(j8, (int) (j7 >> 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater c0() {
        return f17024t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater d0() {
        return f17020p;
    }

    private final void h0(long j6) {
        if ((f17023s.addAndGet(this, j6) & 4611686018427387904L) != 0) {
            while ((f17023s.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void i0(e eVar, long j6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i6 & 1) != 0) {
            j6 = 1;
        }
        eVar.h0(j6);
    }

    private final void j0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17028x;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? f.f17051q : f.f17052r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).d(U());
    }

    private final boolean k0(m mVar, int i6, long j6) {
        Object objB;
        do {
            objB = mVar.B(i6);
            if (objB != null && objB != f.f17039e) {
                if (objB == f.f17038d) {
                    return true;
                }
                if (objB == f.f17044j || objB == f.z() || objB == f.f17043i || objB == f.f17042h) {
                    return false;
                }
                if (objB == f.f17041g) {
                    return true;
                }
                return objB != f.f17040f && j6 == a0();
            }
        } while (!mVar.v(i6, objB, f.f17042h));
        N();
        return false;
    }

    private final boolean l0(long j6, boolean z6) {
        int i6 = (int) (j6 >> 60);
        if (i6 == 0 || i6 == 1) {
            return false;
        }
        if (i6 == 2) {
            K(j6 & 1152921504606846975L);
            return (z6 && g0()) ? false : true;
        }
        if (i6 == 3) {
            J(j6 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i6).toString());
    }

    private final boolean n0(long j6) {
        return l0(j6, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p0(long j6) {
        return l0(j6, false);
    }

    private final boolean r0() {
        long jS = S();
        return jS == 0 || jS == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r8 = (q5.m) r8.h();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long s0(q5.m r8) {
        /*
            r7 = this;
        L0:
            int r0 = q5.f.f17036b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.f17428c
            int r5 = q5.f.f17036b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.a0()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.B(r0)
            if (r1 == 0) goto L2c
            t5.C r2 = q5.f.k()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            t5.C r2 = q5.f.f17038d
            if (r1 != r2) goto L39
            return r3
        L2c:
            t5.C r2 = q5.f.z()
            boolean r1 = r8.v(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.t()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            t5.b r8 = r8.h()
            q5.m r8 = (q5.m) r8
            if (r8 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.s0(q5.m):long");
    }

    private final void t0() {
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17020p;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            if (((int) (j6 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, f.w(1152921504606846975L & j6, 1)));
    }

    private final void u0() {
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17020p;
        do {
            j6 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, f.w(1152921504606846975L & j6, 3)));
    }

    private final void v0() {
        long j6;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17020p;
        do {
            j6 = atomicLongFieldUpdater.get(this);
            int i6 = (int) (j6 >> 60);
            if (i6 == 0) {
                jW = f.w(1152921504606846975L & j6, 2);
            } else if (i6 != 1) {
                return;
            } else {
                jW = f.w(1152921504606846975L & j6, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j6, jW));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void w0(long r5, q5.m r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f17428c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            t5.b r0 = r7.f()
            q5.m r0 = (q5.m) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.k()
            if (r5 == 0) goto L22
            t5.b r5 = r7.f()
            q5.m r5 = (q5.m) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = T()
        L26:
            java.lang.Object r6 = r5.get(r4)
            t5.z r6 = (t5.z) r6
            long r0 = r6.f17428c
            long r2 = r7.f17428c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            return
        L35:
            boolean r0 = r7.u()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = androidx.concurrent.futures.b.a(r5, r4, r6, r7)
            if (r0 == 0) goto L4c
            boolean r5 = r6.p()
            if (r5 == 0) goto L4b
            r6.n()
        L4b:
            return
        L4c:
            boolean r6 = r7.p()
            if (r6 == 0) goto L26
            r7.n()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.w0(long, q5.m):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(Throwable th, Object obj, X4.i iVar) {
        Function1 function1 = this.f17030n;
        kotlin.jvm.internal.m.c(function1);
        t5.v.a(function1, obj, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(InterfaceC1773l interfaceC1773l) {
        k.a aVar = S4.k.f4417m;
        interfaceC1773l.resumeWith(S4.k.a(S4.l.a(X())));
    }

    public boolean F(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return I(th, true);
    }

    protected boolean I(Throwable th, boolean z6) {
        if (z6) {
            t0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f17027w, this, f.f17053s, th);
        if (z6) {
            u0();
        } else {
            v0();
        }
        L();
        y0();
        if (zA) {
            j0();
        }
        return zA;
    }

    protected final void M(long j6) {
        m mVarP;
        UndeliveredElementException undeliveredElementExceptionC;
        m mVar = (m) f17025u.get(this);
        while (true) {
            long j7 = f17021q.get(this);
            if (j6 < Math.max(this.f17029m + j7, S())) {
                return;
            }
            if (f17021q.compareAndSet(this, j7, 1 + j7)) {
                int i6 = f.f17036b;
                long j8 = j7 / i6;
                int i7 = (int) (j7 % i6);
                if (mVar.f17428c != j8) {
                    mVarP = P(j8, mVar);
                    if (mVarP == null) {
                        continue;
                    }
                } else {
                    mVarP = mVar;
                }
                Object objW0 = W0(mVarP, i7, j7, null);
                if (objW0 != f.f17049o) {
                    mVarP.c();
                    Function1 function1 = this.f17030n;
                    if (function1 != null && (undeliveredElementExceptionC = t5.v.c(function1, objW0, null, 2, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (j7 < e0()) {
                    mVarP.c();
                }
                mVar = mVarP;
            }
        }
    }

    protected final Object T0(Object obj) {
        m mVarQ;
        int i6;
        e eVar;
        Object obj2 = f.f17038d;
        m mVar = (m) c0().get(this);
        while (true) {
            long andIncrement = d0().getAndIncrement(this);
            long j6 = andIncrement & 1152921504606846975L;
            boolean zP0 = p0(andIncrement);
            int i7 = f.f17036b;
            long j7 = j6 / i7;
            int i8 = (int) (j6 % i7);
            if (mVar.f17428c != j7) {
                mVarQ = Q(j7, mVar);
                if (mVarQ != null) {
                    eVar = this;
                    i6 = i8;
                } else if (zP0) {
                    return k.f17059b.a(b0());
                }
            } else {
                mVarQ = mVar;
                i6 = i8;
                eVar = this;
            }
            Object obj3 = obj;
            int iY0 = eVar.Y0(mVarQ, i6, obj3, j6, obj2, zP0);
            mVar = mVarQ;
            if (iY0 == 0) {
                mVar.c();
                return k.f17059b.c(S4.v.f4429a);
            }
            if (iY0 == 1) {
                return k.f17059b.c(S4.v.f4429a);
            }
            if (iY0 == 2) {
                if (zP0) {
                    mVar.t();
                    return k.f17059b.a(b0());
                }
                R0 r02 = obj2 instanceof R0 ? (R0) obj2 : null;
                if (r02 != null) {
                    H0(r02, mVar, i6);
                }
                M((mVar.f17428c * i7) + i6);
                return k.f17059b.c(S4.v.f4429a);
            }
            if (iY0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iY0 == 4) {
                if (j6 < a0()) {
                    mVar.c();
                }
                return k.f17059b.a(b0());
            }
            if (iY0 == 5) {
                mVar.c();
            }
            obj = obj3;
        }
    }

    protected final Throwable U() {
        return (Throwable) f17027w.get(this);
    }

    @Override // q5.v
    public Object a(Object obj, X4.e eVar) {
        return O0(this, obj, eVar);
    }

    public final long a0() {
        return f17021q.get(this);
    }

    @Override // q5.u
    public Object b(X4.e eVar) {
        return I0(this, eVar);
    }

    protected final Throwable b0() {
        Throwable thU = U();
        return thU == null ? new ClosedSendChannelException("Channel was closed") : thU;
    }

    @Override // q5.u
    public Object c() {
        m mVarP;
        long j6 = f17021q.get(this);
        long j7 = f17020p.get(this);
        if (n0(j7)) {
            return k.f17059b.a(U());
        }
        if (j6 >= (j7 & 1152921504606846975L)) {
            return k.f17059b.b();
        }
        Object obj = f.f17045k;
        m mVar = (m) Y().get(this);
        while (!m0()) {
            long andIncrement = Z().getAndIncrement(this);
            int i6 = f.f17036b;
            long j8 = andIncrement / i6;
            int i7 = (int) (andIncrement % i6);
            if (mVar.f17428c != j8) {
                mVarP = P(j8, mVar);
                if (mVarP == null) {
                    continue;
                }
            } else {
                mVarP = mVar;
            }
            Object objW0 = W0(mVarP, i7, andIncrement, obj);
            if (objW0 == f.f17047m) {
                R0 r02 = obj instanceof R0 ? (R0) obj : null;
                if (r02 != null) {
                    G0(r02, mVarP, i7);
                }
                c1(andIncrement);
                mVarP.t();
                return k.f17059b.b();
            }
            if (objW0 != f.f17049o) {
                if (objW0 == f.f17048n) {
                    throw new IllegalStateException("unexpected");
                }
                mVarP.c();
                return k.f17059b.c(objW0);
            }
            if (andIncrement < e0()) {
                mVarP.c();
            }
            mVar = mVarP;
        }
        return k.f17059b.a(U());
    }

    public final void c1(long j6) {
        e eVar = this;
        if (eVar.r0()) {
            return;
        }
        while (eVar.S() <= j6) {
            eVar = this;
        }
        int i6 = f.f17037c;
        for (int i7 = 0; i7 < i6; i7++) {
            long jS = eVar.S();
            if (jS == (4611686018427387903L & f17023s.get(eVar)) && jS == eVar.S()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17023s;
        while (true) {
            long j7 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j7, f.v(j7 & 4611686018427387903L, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jS2 = eVar.S();
            long j8 = f17023s.get(eVar);
            long j9 = j8 & 4611686018427387903L;
            boolean z6 = (4611686018427387904L & j8) != 0;
            if (jS2 == j9 && jS2 == eVar.S()) {
                break;
            }
            if (z6) {
                eVar = this;
            } else {
                eVar = this;
                f17023s.compareAndSet(eVar, j8, f.v(j9, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f17023s;
        while (true) {
            long j10 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j10, f.v(j10 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    @Override // q5.v
    public boolean d(Throwable th) {
        return I(th, false);
    }

    public final long e0() {
        return f17020p.get(this) & 1152921504606846975L;
    }

    public final boolean g0() {
        while (true) {
            m mVarP = (m) f17025u.get(this);
            long jA0 = a0();
            if (e0() <= jA0) {
                return false;
            }
            int i6 = f.f17036b;
            long j6 = jA0 / i6;
            if (mVarP.f17428c == j6 || (mVarP = P(j6, mVarP)) != null) {
                mVarP.c();
                if (k0(mVarP, (int) (jA0 % i6), jA0)) {
                    return true;
                }
                f17021q.compareAndSet(this, jA0, 1 + jA0);
            } else if (((m) f17025u.get(this)).f17428c < j6) {
                return false;
            }
        }
    }

    @Override // q5.u
    public final void i(CancellationException cancellationException) {
        F(cancellationException);
    }

    @Override // q5.u
    public i iterator() {
        return new a();
    }

    public boolean m0() {
        return n0(f17020p.get(this));
    }

    @Override // q5.v
    public void n(Function1 function1) {
        if (androidx.concurrent.futures.b.a(f17028x, this, null, function1)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17028x;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != f.f17051q) {
                if (obj == f.f17052r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f17028x, this, f.f17051q, f.f17052r));
        function1.d(U());
    }

    public boolean o0() {
        return p0(f17020p.get(this));
    }

    @Override // q5.v
    public Object p(Object obj) {
        Object obj2;
        int i6;
        m mVar;
        e eVar;
        if (Q0(f17020p.get(this))) {
            return k.f17059b.b();
        }
        Object obj3 = f.f17044j;
        m mVar2 = (m) c0().get(this);
        while (true) {
            long andIncrement = d0().getAndIncrement(this);
            long j6 = andIncrement & 1152921504606846975L;
            boolean zP0 = p0(andIncrement);
            int i7 = f.f17036b;
            long j7 = j6 / i7;
            int i8 = (int) (j6 % i7);
            if (mVar2.f17428c != j7) {
                m mVarQ = Q(j7, mVar2);
                if (mVarQ != null) {
                    i6 = i8;
                    mVar = mVarQ;
                    eVar = this;
                    obj2 = obj;
                } else if (zP0) {
                    return k.f17059b.a(b0());
                }
            } else {
                obj2 = obj;
                i6 = i8;
                mVar = mVar2;
                eVar = this;
            }
            int iY0 = eVar.Y0(mVar, i6, obj2, j6, obj3, zP0);
            mVar2 = mVar;
            if (iY0 == 0) {
                mVar2.c();
                return k.f17059b.c(S4.v.f4429a);
            }
            if (iY0 == 1) {
                return k.f17059b.c(S4.v.f4429a);
            }
            if (iY0 == 2) {
                if (zP0) {
                    mVar2.t();
                    return k.f17059b.a(b0());
                }
                R0 r02 = obj3 instanceof R0 ? (R0) obj3 : null;
                if (r02 != null) {
                    H0(r02, mVar2, i6);
                }
                mVar2.t();
                return k.f17059b.b();
            }
            if (iY0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iY0 == 4) {
                if (j6 < a0()) {
                    mVar2.c();
                }
                return k.f17059b.a(b0());
            }
            if (iY0 == 5) {
                mVar2.c();
            }
            obj = obj2;
        }
    }

    protected boolean q0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b3, code lost:
    
        r16 = r7;
        r3 = (q5.m) r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01bc, code lost:
    
        if (r3 != null) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.e.toString():java.lang.String");
    }

    protected void C0() {
    }

    protected void D0() {
    }

    protected void y0() {
    }
}
