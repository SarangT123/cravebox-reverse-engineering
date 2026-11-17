package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.m3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1225m3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ G f13061m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ B6 f13062n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13063o;

    RunnableC1225m3(BinderC1315z3 binderC1315z3, G g6, B6 b6) {
        this.f13061m = g6;
        this.f13062n = b6;
        Objects.requireNonNull(binderC1315z3);
        this.f13063o = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        G g6 = this.f13061m;
        B6 b6 = this.f13062n;
        BinderC1315z3 binderC1315z3 = this.f13063o;
        binderC1315z3.n0(binderC1315z3.o0(g6, b6), b6);
    }
}
