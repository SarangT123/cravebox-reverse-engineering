package B4;

import u4.q;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements q, A4.c {

    /* renamed from: m, reason: collision with root package name */
    protected final q f171m;

    /* renamed from: n, reason: collision with root package name */
    protected InterfaceC2005c f172n;

    /* renamed from: o, reason: collision with root package name */
    protected A4.c f173o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f174p;

    /* renamed from: q, reason: collision with root package name */
    protected int f175q;

    public a(q qVar) {
        this.f171m = qVar;
    }

    @Override // u4.q
    public void b() {
        if (this.f174p) {
            return;
        }
        this.f174p = true;
        this.f171m.b();
    }

    @Override // u4.q
    public final void c(InterfaceC2005c interfaceC2005c) {
        if (EnumC2134c.r(this.f172n, interfaceC2005c)) {
            this.f172n = interfaceC2005c;
            if (interfaceC2005c instanceof A4.c) {
                this.f173o = (A4.c) interfaceC2005c;
            }
            if (f()) {
                this.f171m.c(this);
                a();
            }
        }
    }

    @Override // A4.h
    public void clear() {
        this.f173o.clear();
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        this.f172n.dispose();
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f172n.e();
    }

    protected boolean f() {
        return true;
    }

    protected final void g(Throwable th) {
        AbstractC2033a.a(th);
        this.f172n.dispose();
        onError(th);
    }

    protected final int h(int i6) {
        A4.c cVar = this.f173o;
        if (cVar == null || (i6 & 4) != 0) {
            return 0;
        }
        int iJ = cVar.j(i6);
        if (iJ != 0) {
            this.f175q = iJ;
        }
        return iJ;
    }

    @Override // A4.h
    public boolean isEmpty() {
        return this.f173o.isEmpty();
    }

    @Override // A4.h
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // u4.q
    public void onError(Throwable th) {
        if (this.f174p) {
            P4.a.q(th);
        } else {
            this.f174p = true;
            this.f171m.onError(th);
        }
    }

    protected void a() {
    }
}
