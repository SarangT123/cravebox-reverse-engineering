package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Z3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12707m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12708n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12709o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ boolean f12710p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12711q;

    Z3(C1302x4 c1302x4, AtomicReference atomicReference, String str, String str2, String str3, boolean z6) {
        this.f12707m = atomicReference;
        this.f12708n = str2;
        this.f12709o = str3;
        this.f12710p = z6;
        Objects.requireNonNull(c1302x4);
        this.f12711q = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12711q.f12243a.J().g0(this.f12707m, null, this.f12708n, this.f12709o, this.f12710p);
    }
}
