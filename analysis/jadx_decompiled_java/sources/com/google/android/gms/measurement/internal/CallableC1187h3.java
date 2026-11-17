package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.h3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class CallableC1187h3 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12970m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12971n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12972o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12973p;

    CallableC1187h3(BinderC1315z3 binderC1315z3, String str, String str2, String str3) {
        this.f12970m = str;
        this.f12971n = str2;
        this.f12972o = str3;
        Objects.requireNonNull(binderC1315z3);
        this.f12973p = binderC1315z3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f12973p;
        binderC1315z3.j0().E();
        return binderC1315z3.j0().F0().H0(this.f12970m, this.f12971n, this.f12972o);
    }
}
