package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.v3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1287v3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC1112y0 f13294m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ G f13295n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f13296o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f13297p;

    RunnableC1287v3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC1112y0 interfaceC1112y0, G g6, String str) {
        this.f13294m = interfaceC1112y0;
        this.f13295n = g6;
        this.f13296o = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f13297p = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13297p.f12255a.J().B(this.f13294m, this.f13295n, this.f13296o);
    }
}
