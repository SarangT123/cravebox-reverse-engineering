package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class V3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ long f12628m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12629n;

    V3(C1302x4 c1302x4, long j6) {
        this.f12628m = j6;
        Objects.requireNonNull(c1302x4);
        this.f12629n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1302x4 c1302x4 = this.f12629n;
        c1302x4.h();
        c1302x4.j();
        X2 x22 = c1302x4.f12243a;
        x22.a().v().a("Resetting analytics data (FE)");
        X2 x23 = c1302x4.f12243a;
        N5 n5Z = x23.z();
        n5Z.h();
        n5Z.f12512f.c();
        x23.L().p();
        boolean z6 = !c1302x4.f12243a.g();
        E2 e2X = x22.x();
        e2X.f12349f.b(this.f12628m);
        X2 x24 = e2X.f12243a;
        if (!TextUtils.isEmpty(x24.x().f12366w.a())) {
            e2X.f12366w.b(null);
        }
        e2X.f12360q.b(0L);
        e2X.f12361r.b(0L);
        if (!x24.w().L()) {
            e2X.y(z6);
        }
        e2X.f12367x.b(null);
        e2X.f12368y.b(0L);
        e2X.f12369z.b(null);
        x23.J().p();
        x23.z().f12511e.a();
        c1302x4.f13397s = z6;
        x23.J().q(new AtomicReference());
    }
}
