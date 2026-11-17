package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class m6 {

    /* renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.measurement.Y2 f13068a;

    /* renamed from: b, reason: collision with root package name */
    List f13069b;

    /* renamed from: c, reason: collision with root package name */
    List f13070c;

    /* renamed from: d, reason: collision with root package name */
    long f13071d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ q6 f13072e;

    /* synthetic */ m6(q6 q6Var, byte[] bArr) {
        Objects.requireNonNull(q6Var);
        this.f13072e = q6Var;
    }

    private static final long b(com.google.android.gms.internal.measurement.M2 m22) {
        return ((m22.K() / 1000) / 60) / 60;
    }

    public final boolean a(long j6, com.google.android.gms.internal.measurement.M2 m22) {
        AbstractC0733p.l(m22);
        if (this.f13070c == null) {
            this.f13070c = new ArrayList();
        }
        if (this.f13069b == null) {
            this.f13069b = new ArrayList();
        }
        if (!this.f13070c.isEmpty() && b((com.google.android.gms.internal.measurement.M2) this.f13070c.get(0)) != b(m22)) {
            return false;
        }
        long jA = this.f13071d + m22.a();
        q6 q6Var = this.f13072e;
        if (!q6Var.B0().H(null, AbstractC1154d2.f12839e1)) {
            q6Var.B0();
            if (jA >= C1221m.o()) {
                return false;
            }
        } else if (!this.f13070c.isEmpty()) {
            q6Var.B0();
            if (jA >= C1221m.o()) {
                return false;
            }
        }
        this.f13071d = jA;
        this.f13070c.add(m22);
        this.f13069b.add(Long.valueOf(j6));
        int size = this.f13070c.size();
        q6Var.B0();
        return size < Math.max(1, ((Integer) AbstractC1154d2.f12855k.b(null)).intValue());
    }
}
