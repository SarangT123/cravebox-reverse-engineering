package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.e6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1166e6 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ r6 f12914m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ q6 f12915n;

    RunnableC1166e6(q6 q6Var, r6 r6Var) {
        this.f12914m = r6Var;
        Objects.requireNonNull(q6Var);
        this.f12915n = q6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q6 q6Var = this.f12915n;
        q6Var.u0(this.f12914m);
        q6Var.A0();
    }
}
