package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.b3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1139b3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12734m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12735n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f12736o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ long f12737p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f12738q;

    RunnableC1139b3(BinderC1315z3 binderC1315z3, String str, String str2, String str3, long j6) {
        this.f12734m = str;
        this.f12735n = str2;
        this.f12736o = str3;
        this.f12737p = j6;
        Objects.requireNonNull(binderC1315z3);
        this.f12738q = binderC1315z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f12734m;
        if (str == null) {
            BinderC1315z3 binderC1315z3 = this.f12738q;
            binderC1315z3.j0().t0(this.f12735n, null);
        } else {
            E4 e42 = new E4(this.f12736o, str, this.f12737p);
            BinderC1315z3 binderC1315z32 = this.f12738q;
            binderC1315z32.j0().t0(this.f12735n, e42);
        }
    }
}
