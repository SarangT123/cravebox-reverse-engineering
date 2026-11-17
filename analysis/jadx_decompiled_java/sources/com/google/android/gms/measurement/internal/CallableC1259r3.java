package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.r3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class CallableC1259r3 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f13206m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ Bundle f13207n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13208o;

    CallableC1259r3(BinderC1315z3 binderC1315z3, B6 b6, Bundle bundle) {
        this.f13206m = b6;
        this.f13207n = bundle;
        Objects.requireNonNull(binderC1315z3);
        this.f13208o = binderC1315z3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f13208o;
        binderC1315z3.j0().E();
        return binderC1315z3.j0().q0(this.f13206m, this.f13207n);
    }
}
