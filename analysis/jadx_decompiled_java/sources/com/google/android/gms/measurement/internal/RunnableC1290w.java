package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1290w implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C3 f13307m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ AbstractC1297x f13308n;

    RunnableC1290w(AbstractC1297x abstractC1297x, C3 c32) {
        this.f13307m = c32;
        Objects.requireNonNull(abstractC1297x);
        this.f13308n = abstractC1297x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3 c32 = this.f13307m;
        c32.c();
        if (C1167f.a()) {
            c32.b().t(this);
            return;
        }
        AbstractC1297x abstractC1297x = this.f13308n;
        boolean zC = abstractC1297x.c();
        abstractC1297x.e(0L);
        if (zC) {
            abstractC1297x.a();
        }
    }
}
