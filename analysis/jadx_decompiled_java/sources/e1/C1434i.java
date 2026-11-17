package e1;

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1434i extends AbstractC1432g implements InterfaceC1431f {

    /* renamed from: p, reason: collision with root package name */
    private Drawable f15261p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f15262q;

    public C1434i(Drawable drawable) {
        this.f15261p = drawable;
    }

    @Override // e1.InterfaceC1431f
    public Drawable G() {
        Drawable.ConstantState constantState;
        Drawable drawable = this.f15261p;
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    @Override // e1.InterfaceC1429d, e1.l
    public int b() {
        Drawable drawable = this.f15261p;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicHeight());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // e1.InterfaceC1429d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f15261p = null;
        this.f15262q = true;
    }

    @Override // e1.InterfaceC1429d, e1.l
    public int e() {
        Drawable drawable = this.f15261p;
        if (drawable == null) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // e1.InterfaceC1429d
    public boolean isClosed() {
        return this.f15262q;
    }

    @Override // e1.InterfaceC1429d
    public int l0() {
        return e() * b() * 4;
    }
}
