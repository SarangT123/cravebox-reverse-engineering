package L4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c extends a {

    /* renamed from: m, reason: collision with root package name */
    protected final Z5.b f3119m;

    /* renamed from: n, reason: collision with root package name */
    protected Object f3120n;

    public c(Z5.b bVar) {
        this.f3119m = bVar;
    }

    public void cancel() {
        set(4);
        this.f3120n = null;
    }

    @Override // A4.h
    public final void clear() {
        lazySet(32);
        this.f3120n = null;
    }

    public final void e(Object obj) {
        int i6 = get();
        while (i6 != 8) {
            if ((i6 & (-3)) != 0) {
                return;
            }
            if (i6 == 2) {
                lazySet(3);
                Z5.b bVar = this.f3119m;
                bVar.d(obj);
                if (get() != 4) {
                    bVar.b();
                    return;
                }
                return;
            }
            this.f3120n = obj;
            if (compareAndSet(0, 1)) {
                return;
            }
            i6 = get();
            if (i6 == 4) {
                this.f3120n = null;
                return;
            }
        }
        this.f3120n = obj;
        lazySet(16);
        Z5.b bVar2 = this.f3119m;
        bVar2.d(obj);
        if (get() != 4) {
            bVar2.b();
        }
    }

    @Override // Z5.c
    public final void i(long j6) {
        Object obj;
        if (f.p(j6)) {
            do {
                int i6 = get();
                if ((i6 & (-2)) != 0) {
                    return;
                }
                if (i6 == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.f3120n) == null) {
                        return;
                    }
                    this.f3120n = null;
                    Z5.b bVar = this.f3119m;
                    bVar.d(obj);
                    if (get() != 4) {
                        bVar.b();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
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
        lazySet(32);
        Object obj = this.f3120n;
        this.f3120n = null;
        return obj;
    }
}
