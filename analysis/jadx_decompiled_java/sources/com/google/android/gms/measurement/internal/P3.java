package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class P3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ long f12540m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12541n;

    P3(C1302x4 c1302x4, long j6) {
        this.f12540m = j6;
        Objects.requireNonNull(c1302x4);
        this.f12541n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        X2 x22 = this.f12541n.f12243a;
        B2 b22 = x22.x().f12355l;
        long j6 = this.f12540m;
        b22.b(j6);
        x22.a().v().b("Session timeout duration set", Long.valueOf(j6));
    }
}
