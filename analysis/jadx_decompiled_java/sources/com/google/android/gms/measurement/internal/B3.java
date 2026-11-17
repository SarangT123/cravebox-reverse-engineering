package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class B3 extends A3 {

    /* renamed from: b, reason: collision with root package name */
    private boolean f12270b;

    B3(X2 x22) {
        super(x22);
        this.f12243a.k();
    }

    protected abstract boolean i();

    final boolean k() {
        return this.f12270b;
    }

    protected final void l() {
        if (!k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void m() {
        if (this.f12270b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (i()) {
            return;
        }
        this.f12243a.l();
        this.f12270b = true;
    }

    public final void n() {
        if (this.f12270b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        j();
        this.f12243a.l();
        this.f12270b = true;
    }

    protected void j() {
    }
}
