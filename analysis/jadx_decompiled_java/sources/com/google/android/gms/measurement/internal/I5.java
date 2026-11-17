package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I5 {

    /* renamed from: a, reason: collision with root package name */
    private H5 f12434a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ N5 f12435b;

    I5(N5 n52) {
        Objects.requireNonNull(n52);
        this.f12435b = n52;
    }

    final void a() {
        N5 n52 = this.f12435b;
        n52.h();
        H5 h52 = this.f12434a;
        if (h52 != null) {
            n52.t().removeCallbacks(h52);
        }
        X2 x22 = n52.f12243a;
        x22.x().f12363t.b(false);
        n52.o(false);
        if (x22.w().H(null, AbstractC1154d2.f12814U0)) {
            X2 x23 = n52.f12243a;
            if (x23.B().v0()) {
                x22.a().w().a("Retrying trigger URI registration in foreground");
                x23.B().x0();
            }
        }
    }

    final void b(long j6) {
        N5 n52 = this.f12435b;
        this.f12434a = new H5(this, n52.f12243a.f().a(), j6);
        n52.t().postDelayed(this.f12434a, 2000L);
    }
}
