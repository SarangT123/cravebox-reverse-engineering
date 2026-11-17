package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.p3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1246p3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ v6 f13123m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ B6 f13124n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13125o;

    RunnableC1246p3(BinderC1315z3 binderC1315z3, v6 v6Var, B6 b6) {
        this.f13123m = v6Var;
        this.f13124n = b6;
        Objects.requireNonNull(binderC1315z3);
        this.f13125o = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f13125o;
        binderC1315z3.j0().E();
        v6 v6Var = this.f13123m;
        if (v6Var.d() != null) {
            binderC1315z3.j0().c0(v6Var, this.f13124n);
        } else {
            B6 b6 = this.f13124n;
            binderC1315z3.j0().d0(v6Var.f13301n, b6);
        }
    }
}
