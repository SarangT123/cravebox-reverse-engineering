package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.i4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1196i4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ E3 f13001m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ long f13002n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ boolean f13003o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1302x4 f13004p;

    RunnableC1196i4(C1302x4 c1302x4, E3 e32, long j6, boolean z6) {
        this.f13001m = e32;
        this.f13002n = j6;
        this.f13003o = z6;
        Objects.requireNonNull(c1302x4);
        this.f13004p = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1302x4 c1302x4 = this.f13004p;
        E3 e32 = this.f13001m;
        c1302x4.o(e32);
        c1302x4.X(e32, this.f13002n, true, this.f13003o);
    }
}
