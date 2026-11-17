package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.i6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class CallableC1198i6 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f13007m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ q6 f13008n;

    CallableC1198i6(q6 q6Var, B6 b6) {
        this.f13007m = b6;
        Objects.requireNonNull(q6Var);
        this.f13008n = q6Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        B6 b6 = this.f13007m;
        String str = (String) AbstractC0733p.l(b6.f12290m);
        q6 q6Var = this.f13008n;
        E3 e3G = q6Var.g(str);
        u2.v vVar = u2.v.ANALYTICS_STORAGE;
        if (e3G.o(vVar) && E3.f(b6.f12277E, 100).o(vVar)) {
            return q6Var.o0(b6).p0();
        }
        q6Var.a().w().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
