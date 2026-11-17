package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.n4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1233n4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C1206j6 f13096m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f13097n;

    RunnableC1233n4(AppMeasurementDynamiteService appMeasurementDynamiteService, C1206j6 c1206j6) {
        this.f13096m = c1206j6;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f13097n = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13097n.f12255a.B().I(this.f13096m);
    }
}
