package L4;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends AtomicInteger implements A4.e {

    /* renamed from: m, reason: collision with root package name */
    final Object f3123m;

    /* renamed from: n, reason: collision with root package name */
    final Z5.b f3124n;

    public e(Z5.b bVar, Object obj) {
        this.f3124n = bVar;
        this.f3123m = obj;
    }

    @Override // Z5.c
    public void cancel() {
        lazySet(2);
    }

    @Override // A4.h
    public void clear() {
        lazySet(1);
    }

    @Override // Z5.c
    public void i(long j6) {
        if (f.p(j6) && compareAndSet(0, 1)) {
            Z5.b bVar = this.f3124n;
            bVar.d(this.f3123m);
            if (get() != 2) {
                bVar.b();
            }
        }
    }

    @Override // A4.h
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // A4.d
    public int j(int i6) {
        return i6 & 1;
    }

    @Override // A4.h
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // A4.h
    public Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f3123m;
    }
}
