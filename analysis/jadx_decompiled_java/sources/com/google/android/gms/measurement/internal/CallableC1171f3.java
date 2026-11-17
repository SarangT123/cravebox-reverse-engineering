package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.f3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class CallableC1171f3 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12919m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12920n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12921o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12922p;

    CallableC1171f3(BinderC1315z3 binderC1315z3, String str, String str2, String str3) {
        this.f12919m = str;
        this.f12920n = str2;
        this.f12921o = str3;
        Objects.requireNonNull(binderC1315z3);
        this.f12922p = binderC1315z3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f12922p;
        binderC1315z3.j0().E();
        return binderC1315z3.j0().F0().D0(this.f12919m, this.f12920n, this.f12921o);
    }
}
