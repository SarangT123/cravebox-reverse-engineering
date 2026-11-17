package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1311z implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f13430m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ long f13431n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ C0 f13432o;

    RunnableC1311z(C0 c02, String str, long j6) {
        this.f13430m = str;
        this.f13431n = j6;
        Objects.requireNonNull(c02);
        this.f13432o = c02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13432o.m(this.f13430m, this.f13431n);
    }
}
