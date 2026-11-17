package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class N3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12502m;

    N3(C1302x4 c1302x4) {
        Objects.requireNonNull(c1302x4);
        this.f12502m = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12502m.f13396r.a();
    }
}
