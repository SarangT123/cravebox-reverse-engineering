package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class H5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final long f12423m;

    /* renamed from: n, reason: collision with root package name */
    final long f12424n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ I5 f12425o;

    H5(I5 i52, long j6, long j7) {
        Objects.requireNonNull(i52);
        this.f12425o = i52;
        this.f12423m = j6;
        this.f12424n = j7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12425o.f12435b.f12243a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.G5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                H5 h52 = this.f12416m;
                N5 n52 = h52.f12425o.f12435b;
                n52.h();
                X2 x22 = n52.f12243a;
                x22.a().v().a("Application going to the background");
                x22.x().f12363t.b(true);
                n52.o(true);
                if (!x22.w().N()) {
                    long j6 = h52.f12424n;
                    L5 l52 = n52.f12512f;
                    l52.d(false, false, j6);
                    l52.b(j6);
                }
                x22.a().u().b("Application backgrounded at: timestamp_millis", Long.valueOf(h52.f12423m));
                X2 x23 = n52.f12243a;
                C1302x4 c1302x4B = x23.B();
                c1302x4B.h();
                X2 x24 = c1302x4B.f12243a;
                c1302x4B.j();
                C1296w5 c1296w5J = x24.J();
                c1296w5J.h();
                c1296w5J.j();
                if (!c1296w5J.y() || c1296w5J.f12243a.C().W() >= 242600) {
                    x24.J().t();
                }
                if (x22.w().H(null, AbstractC1154d2.f12802O0)) {
                    long jD = x22.C().P(x22.e().getPackageName(), x22.w().R()) ? 1000L : x22.w().D(x22.e().getPackageName(), AbstractC1154d2.f12781E);
                    x22.a().w().b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jD));
                    x23.N().o(jD);
                }
            }
        });
    }
}
