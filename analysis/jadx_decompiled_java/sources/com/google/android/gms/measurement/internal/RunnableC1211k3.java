package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.k3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1211k3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f13028m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13029n;

    RunnableC1211k3(BinderC1315z3 binderC1315z3, B6 b6) {
        this.f13028m = b6;
        Objects.requireNonNull(binderC1315z3);
        this.f13029n = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException, NumberFormatException {
        BinderC1315z3 binderC1315z3 = this.f13029n;
        binderC1315z3.j0().E();
        q6 q6VarJ0 = binderC1315z3.j0();
        q6VarJ0.b().h();
        q6VarJ0.O0();
        B6 b6 = this.f13028m;
        AbstractC0733p.f(b6.f12290m);
        q6VarJ0.P0(b6);
        q6VarJ0.Q0(b6);
    }
}
