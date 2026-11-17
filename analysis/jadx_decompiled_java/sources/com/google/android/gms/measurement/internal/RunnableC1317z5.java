package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.z5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1317z5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ q6 f13448m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ Runnable f13449n;

    RunnableC1317z5(D5 d52, q6 q6Var, Runnable runnable) {
        this.f13448m = q6Var;
        this.f13449n = runnable;
        Objects.requireNonNull(d52);
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        q6 q6Var = this.f13448m;
        q6Var.E();
        q6Var.D(this.f13449n);
        q6Var.r();
    }
}
