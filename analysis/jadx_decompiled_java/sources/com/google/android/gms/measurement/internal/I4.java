package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ long f12432m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ M4 f12433n;

    I4(M4 m42, long j6) {
        this.f12432m = j6;
        Objects.requireNonNull(m42);
        this.f12433n = m42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M4 m42 = this.f12433n;
        m42.f12243a.M().k(this.f12432m);
        m42.f12489e = null;
    }
}
