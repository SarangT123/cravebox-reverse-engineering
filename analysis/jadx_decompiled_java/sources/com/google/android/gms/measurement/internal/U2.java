package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class U2 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12617m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f12618n;

    U2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1112y0 interfaceC1112y0) {
        this.f12617m = interfaceC1112y0;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f12618n = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12618n.f12255a.J().r(this.f12617m);
    }
}
