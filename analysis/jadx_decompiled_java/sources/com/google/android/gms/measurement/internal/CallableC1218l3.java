package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;
import u2.C1964a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.l3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class CallableC1218l3 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f13045m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13046n;

    CallableC1218l3(BinderC1315z3 binderC1315z3, B6 b6) {
        this.f13045m = b6;
        Objects.requireNonNull(binderC1315z3);
        this.f13046n = binderC1315z3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f13046n;
        binderC1315z3.j0().E();
        return new C1964a(binderC1315z3.j0().S0(this.f13045m.f12290m));
    }
}
