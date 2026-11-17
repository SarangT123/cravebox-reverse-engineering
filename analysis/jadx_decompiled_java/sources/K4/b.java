package K4;

import A4.e;
import L4.f;
import u4.h;
import w4.AbstractC2033a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b implements h, e {

    /* renamed from: m, reason: collision with root package name */
    protected final Z5.b f2822m;

    /* renamed from: n, reason: collision with root package name */
    protected Z5.c f2823n;

    /* renamed from: o, reason: collision with root package name */
    protected e f2824o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f2825p;

    /* renamed from: q, reason: collision with root package name */
    protected int f2826q;

    public b(Z5.b bVar) {
        this.f2822m = bVar;
    }

    protected boolean c() {
        return true;
    }

    @Override // Z5.c
    public void cancel() {
        this.f2823n.cancel();
    }

    @Override // A4.h
    public void clear() {
        this.f2824o.clear();
    }

    protected final void e(Throwable th) {
        AbstractC2033a.a(th);
        this.f2823n.cancel();
        onError(th);
    }

    @Override // u4.h, Z5.b
    public final void f(Z5.c cVar) {
        if (f.q(this.f2823n, cVar)) {
            this.f2823n = cVar;
            if (cVar instanceof e) {
                this.f2824o = (e) cVar;
            }
            if (c()) {
                this.f2822m.f(this);
                a();
            }
        }
    }

    protected final int h(int i6) {
        e eVar = this.f2824o;
        if (eVar == null || (i6 & 4) != 0) {
            return 0;
        }
        int iJ = eVar.j(i6);
        if (iJ != 0) {
            this.f2826q = iJ;
        }
        return iJ;
    }

    @Override // Z5.c
    public void i(long j6) {
        this.f2823n.i(j6);
    }

    @Override // A4.h
    public boolean isEmpty() {
        return this.f2824o.isEmpty();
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
