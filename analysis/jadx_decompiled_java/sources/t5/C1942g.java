package t5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.AbstractC1750B;
import o5.AbstractC1758d0;
import o5.C1777n;
import o5.InterfaceC1773l;
import o5.N0;
import o5.O;
import o5.X;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1942g extends X implements kotlin.coroutines.jvm.internal.e, X4.e {

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17390t = AtomicReferenceFieldUpdater.newUpdater(C1942g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: p, reason: collision with root package name */
    public final o5.H f17391p;

    /* renamed from: q, reason: collision with root package name */
    public final X4.e f17392q;

    /* renamed from: r, reason: collision with root package name */
    public Object f17393r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f17394s;

    public C1942g(o5.H h6, X4.e eVar) {
        super(-1);
        this.f17391p = h6;
        this.f17392q = eVar;
        this.f17393r = AbstractC1943h.f17395a;
        this.f17394s = J.g(getContext());
    }

    private final C1777n n() {
        Object obj = f17390t.get(this);
        if (obj instanceof C1777n) {
            return (C1777n) obj;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        X4.e eVar = this.f17392q;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // X4.e
    public X4.i getContext() {
        return this.f17392q.getContext();
    }

    @Override // o5.X
    public Object h() {
        Object obj = this.f17393r;
        this.f17393r = AbstractC1943h.f17395a;
        return obj;
    }

    public final void i() {
        while (f17390t.get(this) == AbstractC1943h.f17396b) {
        }
    }

    public final C1777n k() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17390t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f17390t.set(this, AbstractC1943h.f17396b);
                return null;
            }
            if (obj instanceof C1777n) {
                if (androidx.concurrent.futures.b.a(f17390t, this, obj, AbstractC1943h.f17396b)) {
                    return (C1777n) obj;
                }
            } else if (obj != AbstractC1943h.f17396b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean r() {
        return f17390t.get(this) != null;
    }

    @Override // X4.e
    public void resumeWith(Object obj) {
        Object objB = AbstractC1750B.b(obj);
        if (this.f17391p.x0(getContext())) {
            this.f17393r = objB;
            this.f16776o = 0;
            this.f17391p.w0(getContext(), this);
            return;
        }
        AbstractC1758d0 abstractC1758d0B = N0.f16765a.b();
        if (abstractC1758d0B.H0()) {
            this.f17393r = objB;
            this.f16776o = 0;
            abstractC1758d0B.D0(this);
            return;
        }
        abstractC1758d0B.F0(true);
        try {
            X4.i context = getContext();
            Object objI = J.i(context, this.f17394s);
            try {
                this.f17392q.resumeWith(obj);
                S4.v vVar = S4.v.f4429a;
                while (abstractC1758d0B.K0()) {
                }
            } finally {
                J.f(context, objI);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final boolean s(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17390t;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C c6 = AbstractC1943h.f17396b;
            if (kotlin.jvm.internal.m.b(obj, c6)) {
                if (androidx.concurrent.futures.b.a(f17390t, this, c6, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f17390t, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void t() {
        i();
        C1777n c1777nN = n();
        if (c1777nN != null) {
            c1777nN.t();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f17391p + ", " + O.c(this.f17392q) + ']';
    }

    public final Throwable u(InterfaceC1773l interfaceC1773l) {
        C c6;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17390t;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c6 = AbstractC1943h.f17396b;
            if (obj != c6) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f17390t, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f17390t, this, c6, interfaceC1773l));
        return null;
    }

    @Override // o5.X
    public X4.e c() {
        return this;
    }
}
