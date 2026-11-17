package K4;

import A4.e;
import L4.f;
import w4.AbstractC2033a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements A4.a, e {

    /* renamed from: m, reason: collision with root package name */
    protected final A4.a f2817m;

    /* renamed from: n, reason: collision with root package name */
    protected Z5.c f2818n;

    /* renamed from: o, reason: collision with root package name */
    protected e f2819o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f2820p;

    /* renamed from: q, reason: collision with root package name */
    protected int f2821q;

    public a(A4.a aVar) {
        this.f2817m = aVar;
    }

    protected boolean c() {
        return true;
    }

    @Override // Z5.c
    public void cancel() {
        this.f2818n.cancel();
    }

    @Override // A4.h
    public void clear() {
        this.f2819o.clear();
    }

    protected final void e(Throwable th) {
        AbstractC2033a.a(th);
        this.f2818n.cancel();
        onError(th);
    }

    @Override // u4.h, Z5.b
    public final void f(Z5.c cVar) {
        if (f.q(this.f2818n, cVar)) {
            this.f2818n = cVar;
            if (cVar instanceof e) {
                this.f2819o = (e) cVar;
            }
            if (c()) {
                this.f2817m.f(this);
                a();
            }
        }
    }

    protected final int h(int i6) {
        e eVar = this.f2819o;
        if (eVar == null || (i6 & 4) != 0) {
            return 0;
        }
        int iJ = eVar.j(i6);
        if (iJ != 0) {
            this.f2821q = iJ;
        }
        return iJ;
    }

    @Override // Z5.c
    public void i(long j6) {
        this.f2818n.i(j6);
    }

    @Override // A4.h
    public boolean isEmpty() {
        return this.f2819o.isEmpty();
    }

    @Override // A4.h
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Z5.b
    public abstract void onError(Throwable th);

    protected void a() {
    }
}
