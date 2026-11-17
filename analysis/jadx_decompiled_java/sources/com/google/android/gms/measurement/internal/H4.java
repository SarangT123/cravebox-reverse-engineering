package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class H4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ M4 f12422m;

    H4(M4 m42) {
        Objects.requireNonNull(m42);
        this.f12422m = m42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M4 m42 = this.f12422m;
        m42.f12489e = m42.D();
    }
}
