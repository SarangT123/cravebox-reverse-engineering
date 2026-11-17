package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class F5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ long f12393m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ N5 f12394n;

    F5(N5 n52, long j6) {
        this.f12393m = j6;
        Objects.requireNonNull(n52);
        this.f12394n = n52;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12394n.s(this.f12393m);
    }
}
