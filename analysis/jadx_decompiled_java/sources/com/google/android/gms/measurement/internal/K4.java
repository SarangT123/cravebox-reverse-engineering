package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class K4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f12464m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12465n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12466o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f12467p;

    K4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1112y0 interfaceC1112y0, String str, String str2) {
        this.f12464m = interfaceC1112y0;
        this.f12465n = str;
        this.f12466o = str2;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f12467p = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12467p.f12255a.J().f0(this.f12464m, this.f12465n, this.f12466o);
    }
}
