package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1127a implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12717m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ long f12718n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ C0 f12719o;

    RunnableC1127a(C0 c02, String str, long j6) {
        this.f12717m = str;
        this.f12718n = j6;
        Objects.requireNonNull(c02);
        this.f12719o = c02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12719o.l(this.f12717m, this.f12718n);
    }
}
