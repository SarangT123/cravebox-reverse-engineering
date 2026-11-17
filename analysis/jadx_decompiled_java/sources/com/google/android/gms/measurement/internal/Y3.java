package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Y3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12693m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12694n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12695o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12696p;

    Y3(C1302x4 c1302x4, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f12693m = atomicReference;
        this.f12694n = str2;
        this.f12695o = str3;
        Objects.requireNonNull(c1302x4);
        this.f12696p = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12696p.f12243a.J().e0(this.f12693m, null, this.f12694n, this.f12695o);
    }
}
