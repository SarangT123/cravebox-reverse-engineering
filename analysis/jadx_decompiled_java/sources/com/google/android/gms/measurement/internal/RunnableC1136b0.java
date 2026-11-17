package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1136b0 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ long f12730m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0 f12731n;

    RunnableC1136b0(C0 c02, long j6) {
        this.f12730m = j6;
        Objects.requireNonNull(c02);
        this.f12731n = c02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12731n.n(this.f12730m);
    }
}
