package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class o6 {

    /* renamed from: a, reason: collision with root package name */
    private final q6 f13114a;

    /* renamed from: b, reason: collision with root package name */
    private int f13115b = 1;

    /* renamed from: c, reason: collision with root package name */
    private long f13116c = d();

    public o6(q6 q6Var) {
        this.f13114a = q6Var;
    }

    private final long d() {
        q6 q6Var = this.f13114a;
        AbstractC0733p.l(q6Var);
        long jLongValue = ((Long) AbstractC1154d2.f12879v.b(null)).longValue();
        long jLongValue2 = ((Long) AbstractC1154d2.f12881w.b(null)).longValue();
        for (int i6 = 1; i6 < this.f13115b; i6++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        return q6Var.f().a() + Math.min(jLongValue, jLongValue2);
    }

    public final void a() {
        this.f13115b++;
        this.f13116c = d();
    }

    public final boolean b() {
        return this.f13114a.f().a() >= this.f13116c;
    }

    final /* synthetic */ long c() {
        return this.f13116c;
    }
}
