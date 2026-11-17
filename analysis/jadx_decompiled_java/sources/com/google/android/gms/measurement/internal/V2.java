package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class V2 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ G3 f12626m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ X2 f12627n;

    V2(X2 x22, G3 g32) {
        this.f12626m = g32;
        Objects.requireNonNull(x22);
        this.f12627n = x22;
    }

    @Override // java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        X2 x22 = this.f12627n;
        G3 g32 = this.f12626m;
        x22.p(g32);
        x22.v(g32.f12407d);
    }
}
