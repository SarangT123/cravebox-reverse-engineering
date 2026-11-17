package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class G4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ E4 f12411m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ E4 f12412n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ long f12413o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ boolean f12414p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ M4 f12415q;

    G4(M4 m42, E4 e42, E4 e43, long j6, boolean z6) {
        this.f12411m = e42;
        this.f12412n = e43;
        this.f12413o = j6;
        this.f12414p = z6;
        Objects.requireNonNull(m42);
        this.f12415q = m42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12415q.B(this.f12411m, this.f12412n, this.f12413o, this.f12414p, null);
    }
}
