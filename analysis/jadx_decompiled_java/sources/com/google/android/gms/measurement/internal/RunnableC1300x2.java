package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.x2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1300x2 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f13375m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1307y2 f13376n;

    RunnableC1300x2(C1307y2 c1307y2, boolean z6) {
        this.f13375m = z6;
        Objects.requireNonNull(c1307y2);
        this.f13376n = c1307y2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13376n.c().s0(this.f13375m);
    }
}
