package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1147c3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C1191i f12758m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ B6 f12759n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12760o;

    RunnableC1147c3(BinderC1315z3 binderC1315z3, C1191i c1191i, B6 b6) {
        this.f12758m = c1191i;
        this.f12759n = b6;
        Objects.requireNonNull(binderC1315z3);
        this.f12760o = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        BinderC1315z3 binderC1315z3 = this.f12760o;
        binderC1315z3.j0().E();
        C1191i c1191i = this.f12758m;
        if (c1191i.f12985o.d() == null) {
            binderC1315z3.j0().m0(c1191i, this.f12759n);
        } else {
            binderC1315z3.j0().k0(c1191i, this.f12759n);
        }
    }
}
