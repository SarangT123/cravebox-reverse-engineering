package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class J4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ E4 f12449m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ long f12450n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ M4 f12451o;

    J4(M4 m42, E4 e42, long j6) {
        this.f12449m = e42;
        this.f12450n = j6;
        Objects.requireNonNull(m42);
        this.f12451o = m42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M4 m42 = this.f12451o;
        m42.C(this.f12449m, false, this.f12450n);
        m42.f12489e = null;
        m42.f12243a.J().u(null);
    }
}
