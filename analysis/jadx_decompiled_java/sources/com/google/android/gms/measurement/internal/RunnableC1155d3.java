package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.d3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1155d3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C1191i f12889m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12890n;

    RunnableC1155d3(BinderC1315z3 binderC1315z3, C1191i c1191i) {
        this.f12889m = c1191i;
        Objects.requireNonNull(binderC1315z3);
        this.f12890n = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f12890n;
        binderC1315z3.j0().E();
        C1191i c1191i = this.f12889m;
        if (c1191i.f12985o.d() == null) {
            binderC1315z3.j0().l0(c1191i);
        } else {
            binderC1315z3.j0().j0(c1191i);
        }
    }
}
