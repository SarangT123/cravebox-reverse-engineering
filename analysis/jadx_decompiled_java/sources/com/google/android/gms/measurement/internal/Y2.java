package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Y2 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12691m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12692n;

    Y2(BinderC1315z3 binderC1315z3, String str) {
        this.f12691m = str;
        Objects.requireNonNull(binderC1315z3);
        this.f12692n = binderC1315z3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f12692n;
        binderC1315z3.j0().E();
        return binderC1315z3.j0().F0().C0(this.f12691m);
    }
}
