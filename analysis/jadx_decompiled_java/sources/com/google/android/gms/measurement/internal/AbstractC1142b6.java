package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.b6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1142b6 extends W5 {

    /* renamed from: c, reason: collision with root package name */
    private boolean f12742c;

    AbstractC1142b6(q6 q6Var) {
        super(q6Var);
        this.f12642b.e0();
    }

    final boolean i() {
        return this.f12742c;
    }

    protected final void j() {
        if (!i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void k() {
        if (this.f12742c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.f12642b.f0();
        this.f12742c = true;
    }

    protected abstract boolean l();
}
