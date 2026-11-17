package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.a3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1131a3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12723m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12724n;

    RunnableC1131a3(BinderC1315z3 binderC1315z3, B6 b6) {
        this.f12723m = b6;
        Objects.requireNonNull(binderC1315z3);
        this.f12724n = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BinderC1315z3 binderC1315z3 = this.f12724n;
        binderC1315z3.j0().E();
        binderC1315z3.j0().i0(this.f12723m);
    }
}
