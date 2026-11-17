package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.f2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1170f2 extends E1 {

    /* renamed from: b, reason: collision with root package name */
    private boolean f12918b;

    AbstractC1170f2(X2 x22) {
        super(x22);
        this.f12243a.k();
    }

    final boolean i() {
        return this.f12918b;
    }

    protected final void j() {
        if (!i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void k() {
        if (this.f12918b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (m()) {
            return;
        }
        this.f12243a.l();
        this.f12918b = true;
    }

    public final void l() {
        if (this.f12918b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        n();
        this.f12243a.l();
        this.f12918b = true;
    }

    protected abstract boolean m();

    protected void n() {
    }
}
