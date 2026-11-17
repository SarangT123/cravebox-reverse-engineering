package B4;

import u4.q;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f extends b {

    /* renamed from: m, reason: collision with root package name */
    protected final q f180m;

    /* renamed from: n, reason: collision with root package name */
    protected Object f181n;

    public f(q qVar) {
        this.f180m = qVar;
    }

    @Override // A4.h
    public final void clear() {
        lazySet(32);
        this.f181n = null;
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        set(4);
        this.f181n = null;
    }

    @Override // v4.InterfaceC2005c
    public final boolean e() {
        return get() == 4;
    }

    public final void f() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.f180m.b();
    }

    public final void g(Object obj) {
        int i6 = get();
        if ((i6 & 54) != 0) {
            return;
        }
        q qVar = this.f180m;
        if (i6 == 8) {
            this.f181n = obj;
            lazySet(16);
            qVar.d(null);
        } else {
            lazySet(2);
            qVar.d(obj);
        }
        if (get() != 4) {
            qVar.b();
        }
    }

    public final void h(Throwable th) {
        if ((get() & 54) != 0) {
            P4.a.q(th);
        } else {
            lazySet(2);
            this.f180m.onError(th);
        }
    }

    @Override // A4.h
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // A4.d
    public final int j(int i6) {
        if ((i6 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    @Override // A4.h
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.f181n;
        this.f181n = null;
        lazySet(32);
        return obj;
    }
}
