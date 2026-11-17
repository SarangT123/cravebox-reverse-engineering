package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class L5 {

    /* renamed from: a, reason: collision with root package name */
    protected long f12477a;

    /* renamed from: b, reason: collision with root package name */
    protected long f12478b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1297x f12479c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ N5 f12480d;

    public L5(N5 n52) {
        Objects.requireNonNull(n52);
        this.f12480d = n52;
        this.f12479c = new J5(this, n52.f12243a);
        long jC = n52.f12243a.f().c();
        this.f12477a = jC;
        this.f12478b = jC;
    }

    final void a(long j6) {
        this.f12480d.h();
        this.f12479c.d();
        this.f12477a = j6;
        this.f12478b = j6;
    }

    final void b(long j6) {
        this.f12479c.d();
    }

    final void c() {
        this.f12479c.d();
        long jC = this.f12480d.f12243a.f().c();
        this.f12477a = jC;
        this.f12478b = jC;
    }

    public final boolean d(boolean z6, boolean z7, long j6) {
        N5 n52 = this.f12480d;
        n52.h();
        n52.j();
        if (n52.f12243a.g()) {
            X2 x22 = n52.f12243a;
            x22.x().f12360q.b(x22.f().a());
        }
        long j7 = j6 - this.f12477a;
        if (!z6 && j7 < 1000) {
            n52.f12243a.a().w().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j7));
            return false;
        }
        if (!z7) {
            j7 = j6 - this.f12478b;
            this.f12478b = j6;
        }
        X2 x23 = n52.f12243a;
        x23.a().w().b("Recording user engagement, ms", Long.valueOf(j7));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j7);
        boolean z8 = !x23.w().N();
        X2 x24 = n52.f12243a;
        z6.k0(x24.I().q(z8), bundle, true);
        if (!z7) {
            x24.B().t("auto", "_e", bundle);
        }
        this.f12477a = j6;
        AbstractC1297x abstractC1297x = this.f12479c;
        abstractC1297x.d();
        abstractC1297x.b(((Long) AbstractC1154d2.f12872r0.b(null)).longValue());
        return true;
    }
}
