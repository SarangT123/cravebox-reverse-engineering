package t5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17410a = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public o(boolean z6) {
        this._cur$volatile = new p(8, z6);
    }

    public final boolean a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17410a;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            int iA = pVar.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                androidx.concurrent.futures.b.a(f17410a, this, pVar, pVar.l());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17410a;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            if (pVar.d()) {
                return;
            } else {
                androidx.concurrent.futures.b.a(f17410a, this, pVar, pVar.l());
            }
        }
    }

    public final int c() {
        return ((p) f17410a.get(this)).g();
    }

    public final Object e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17410a;
        while (true) {
            p pVar = (p) atomicReferenceFieldUpdater.get(this);
            Object objM = pVar.m();
            if (objM != p.f17414h) {
                return objM;
            }
            androidx.concurrent.futures.b.a(f17410a, this, pVar, pVar.l());
        }
    }
}
