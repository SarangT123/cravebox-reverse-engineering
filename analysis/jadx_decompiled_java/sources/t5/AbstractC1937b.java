package t5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1937b {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17386a = AtomicReferenceFieldUpdater.newUpdater(AbstractC1937b.class, Object.class, "_next$volatile");

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17387b = AtomicReferenceFieldUpdater.newUpdater(AbstractC1937b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC1937b(AbstractC1937b abstractC1937b) {
        this._prev$volatile = abstractC1937b;
    }

    private final AbstractC1937b d() {
        AbstractC1937b abstractC1937bH = h();
        while (abstractC1937bH != null && abstractC1937bH.k()) {
            abstractC1937bH = (AbstractC1937b) f17387b.get(abstractC1937bH);
        }
        return abstractC1937bH;
    }

    private final AbstractC1937b e() {
        AbstractC1937b abstractC1937bF;
        AbstractC1937b abstractC1937bF2 = f();
        kotlin.jvm.internal.m.c(abstractC1937bF2);
        while (abstractC1937bF2.k() && (abstractC1937bF = abstractC1937bF2.f()) != null) {
            abstractC1937bF2 = abstractC1937bF;
        }
        return abstractC1937bF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return f17386a.get(this);
    }

    public final void c() {
        f17387b.set(this, null);
    }

    public final AbstractC1937b f() {
        Object objG = g();
        if (objG == AbstractC1936a.f17385a) {
            return null;
        }
        return (AbstractC1937b) objG;
    }

    public final AbstractC1937b h() {
        return (AbstractC1937b) f17387b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return androidx.concurrent.futures.b.a(f17386a, this, null, AbstractC1936a.f17385a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            AbstractC1937b abstractC1937bD = d();
            AbstractC1937b abstractC1937bE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17387b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC1937bE);
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, abstractC1937bE, obj, ((AbstractC1937b) obj) == null ? null : abstractC1937bD));
            if (abstractC1937bD != null) {
                f17386a.set(abstractC1937bD, abstractC1937bE);
            }
            if (!abstractC1937bE.k() || abstractC1937bE.l()) {
                if (abstractC1937bD == null || !abstractC1937bD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(AbstractC1937b abstractC1937b) {
        return androidx.concurrent.futures.b.a(f17386a, this, null, abstractC1937b);
    }
}
