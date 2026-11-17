package t5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.O;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1949n {

    /* renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17407m = AtomicReferenceFieldUpdater.newUpdater(C1949n.class, Object.class, "_next$volatile");

    /* renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17408n = AtomicReferenceFieldUpdater.newUpdater(C1949n.class, Object.class, "_prev$volatile");

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17409o = AtomicReferenceFieldUpdater.newUpdater(C1949n.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (androidx.concurrent.futures.b.a(t5.C1949n.f17407m, r3, r2, ((t5.w) r4).f17425a) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final t5.C1949n f() {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = o()
            java.lang.Object r0 = r0.get(r7)
            t5.n r0 = (t5.C1949n) r0
            r1 = 0
            r2 = r0
        Lc:
            r3 = r1
        Ld:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = n()
            java.lang.Object r4 = r4.get(r2)
            if (r4 != r7) goto L26
            if (r0 != r2) goto L1a
            goto L25
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = o()
            boolean r0 = androidx.concurrent.futures.b.a(r1, r7, r0, r2)
            if (r0 != 0) goto L25
            goto L0
        L25:
            return r2
        L26:
            boolean r5 = r7.q()
            if (r5 == 0) goto L2d
            return r1
        L2d:
            boolean r5 = r4 instanceof t5.w
            if (r5 == 0) goto L4f
            if (r3 == 0) goto L44
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = n()
            t5.w r4 = (t5.w) r4
            t5.n r4 = r4.f17425a
            boolean r2 = androidx.concurrent.futures.b.a(r5, r3, r2, r4)
            if (r2 != 0) goto L42
            goto L0
        L42:
            r2 = r3
            goto Lc
        L44:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = o()
            java.lang.Object r2 = r4.get(r2)
            t5.n r2 = (t5.C1949n) r2
            goto Ld
        L4f:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.m.d(r4, r3)
            r3 = r4
            t5.n r3 = (t5.C1949n) r3
            r6 = r3
            r3 = r2
            r2 = r6
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: t5.C1949n.f():t5.n");
    }

    private final C1949n g(C1949n c1949n) {
        while (c1949n.q()) {
            c1949n = (C1949n) f17408n.get(c1949n);
        }
        return c1949n;
    }

    private final void j(C1949n c1949n) {
        C1949n c1949n2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17408n;
        do {
            c1949n2 = (C1949n) atomicReferenceFieldUpdater.get(c1949n);
            if (k() != c1949n) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f17408n, c1949n, c1949n2, this));
        if (q()) {
            c1949n.f();
        }
    }

    private final w t() {
        w wVar = (w) f17409o.get(this);
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(this);
        f17409o.set(this, wVar2);
        return wVar2;
    }

    public final boolean a(C1949n c1949n, int i6) {
        C1949n c1949nM;
        do {
            c1949nM = m();
            if (c1949nM instanceof C1947l) {
                return (((C1947l) c1949nM).f17406p & i6) == 0 && c1949nM.a(c1949n, i6);
            }
        } while (!c1949nM.b(c1949n, this));
        return true;
    }

    public final boolean b(C1949n c1949n, C1949n c1949n2) {
        f17408n.set(c1949n, this);
        f17407m.set(c1949n, c1949n2);
        if (!androidx.concurrent.futures.b.a(f17407m, this, c1949n2, c1949n)) {
            return false;
        }
        c1949n.j(c1949n2);
        return true;
    }

    public final boolean c(C1949n c1949n) {
        f17408n.set(c1949n, this);
        f17407m.set(c1949n, this);
        while (k() == this) {
            if (androidx.concurrent.futures.b.a(f17407m, this, this, c1949n)) {
                c1949n.j(this);
                return true;
            }
        }
        return false;
    }

    public final void d(int i6) {
        a(new C1947l(i6), i6);
    }

    public final Object k() {
        return f17407m.get(this);
    }

    public final C1949n l() {
        C1949n c1949n;
        Object objK = k();
        w wVar = objK instanceof w ? (w) objK : null;
        if (wVar != null && (c1949n = wVar.f17425a) != null) {
            return c1949n;
        }
        kotlin.jvm.internal.m.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C1949n) objK;
    }

    public final C1949n m() {
        C1949n c1949nF = f();
        return c1949nF == null ? g((C1949n) f17408n.get(this)) : c1949nF;
    }

    public boolean q() {
        return k() instanceof w;
    }

    public boolean r() {
        return s() == null;
    }

    public final C1949n s() {
        Object objK;
        C1949n c1949n;
        do {
            objK = k();
            if (objK instanceof w) {
                return ((w) objK).f17425a;
            }
            if (objK == this) {
                return (C1949n) objK;
            }
            kotlin.jvm.internal.m.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            c1949n = (C1949n) objK;
        } while (!androidx.concurrent.futures.b.a(f17407m, this, objK, c1949n.t()));
        c1949n.f();
        return null;
    }

    public String toString() {
        return new kotlin.jvm.internal.t(this) { // from class: t5.n.a
            @Override // k5.g
            public Object get() {
                return O.a(this.receiver);
            }
        } + '@' + O.b(this);
    }
}
