package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.n3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1232n3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ G f13093m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f13094n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13095o;

    RunnableC1232n3(BinderC1315z3 binderC1315z3, G g6, String str) {
        this.f13093m = g6;
        this.f13094n = str;
        Objects.requireNonNull(binderC1315z3);
        this.f13095o = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f13095o;
        binderC1315z3.j0().E();
        binderC1315z3.j0().i(this.f13093m, this.f13094n);
    }
}
