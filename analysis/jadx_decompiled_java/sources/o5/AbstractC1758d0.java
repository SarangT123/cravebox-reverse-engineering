package o5;

import T4.C0383h;
import t5.AbstractC1946k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1758d0 extends H {

    /* renamed from: o, reason: collision with root package name */
    private long f16784o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f16785p;

    /* renamed from: q, reason: collision with root package name */
    private C0383h f16786q;

    public static /* synthetic */ void B0(AbstractC1758d0 abstractC1758d0, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        abstractC1758d0.A0(z6);
    }

    private final long C0(boolean z6) {
        return z6 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void G0(AbstractC1758d0 abstractC1758d0, boolean z6, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        abstractC1758d0.F0(z6);
    }

    public final void A0(boolean z6) {
        long jC0 = this.f16784o - C0(z6);
        this.f16784o = jC0;
        if (jC0 <= 0 && this.f16785p) {
            shutdown();
        }
    }

    public final void D0(X x6) {
        C0383h c0383h = this.f16786q;
        if (c0383h == null) {
            c0383h = new C0383h();
            this.f16786q = c0383h;
        }
        c0383h.addLast(x6);
    }

    protected long E0() {
        C0383h c0383h = this.f16786q;
        return (c0383h == null || c0383h.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void F0(boolean z6) {
        this.f16784o += C0(z6);
        if (z6) {
            return;
        }
        this.f16785p = true;
    }

    public final boolean H0() {
        return this.f16784o >= C0(true);
    }

    public final boolean I0() {
        C0383h c0383h = this.f16786q;
        if (c0383h != null) {
            return c0383h.isEmpty();
        }
        return true;
    }

    public abstract long J0();

    public final boolean K0() {
        X x6;
        C0383h c0383h = this.f16786q;
        if (c0383h == null || (x6 = (X) c0383h.t()) == null) {
            return false;
        }
        x6.run();
        return true;
    }

    public boolean L0() {
        return false;
    }

    public abstract void shutdown();

    @Override // o5.H
    public final H y0(int i6, String str) {
        AbstractC1946k.a(i6);
        return AbstractC1946k.b(this, str);
    }
}
