package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class M3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f12485m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12486n;

    M3(C1302x4 c1302x4, boolean z6) {
        this.f12485m = z6;
        Objects.requireNonNull(c1302x4);
        this.f12486n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1302x4 c1302x4 = this.f12486n;
        X2 x22 = c1302x4.f12243a;
        boolean zG = x22.g();
        boolean zD = x22.d();
        boolean z6 = this.f12485m;
        x22.P(z6);
        if (zD == z6) {
            x22.a().w().b("Default data collection state already set to", Boolean.valueOf(z6));
        }
        if (x22.g() == zG || x22.g() != x22.d()) {
            x22.a().t().c("Default data collection is different than actual status", Boolean.valueOf(z6), Boolean.valueOf(zG));
        }
        c1302x4.Y();
    }
}
