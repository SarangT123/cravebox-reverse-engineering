package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1213k5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f13035m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f13036n;

    RunnableC1213k5(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1112y0 interfaceC1112y0) {
        this.f13035m = interfaceC1112y0;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f13036n = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppMeasurementDynamiteService appMeasurementDynamiteService = this.f13036n;
        appMeasurementDynamiteService.f12255a.C().e0(this.f13035m, appMeasurementDynamiteService.f12255a.d());
    }
}
