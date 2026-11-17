package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C1044p3;
import com.google.android.gms.internal.measurement.C1121z1;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1151d extends AbstractC1143c {

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.internal.measurement.F1 f12769g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ C1159e f12770h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1151d(C1159e c1159e, String str, int i6, com.google.android.gms.internal.measurement.F1 f12) {
        super(str, i6);
        Objects.requireNonNull(c1159e);
        this.f12770h = c1159e;
        this.f12769g = f12;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1143c
    final int a() {
        return this.f12769g.G();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1143c
    final boolean b() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1143c
    final boolean c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean k(Long l6, Long l7, C1044p3 c1044p3, boolean z6) {
        com.google.android.gms.internal.measurement.B6.a();
        X2 x22 = this.f12770h.f12243a;
        boolean zH = x22.w().H(this.f12743a, AbstractC1154d2.f12782E0);
        com.google.android.gms.internal.measurement.F1 f12 = this.f12769g;
        boolean zJ = f12.J();
        boolean zK = f12.K();
        boolean zM = f12.M();
        Object[] objArr = zJ || zK || zM;
        Boolean boolE = null;
        boolE = null;
        boolE = null;
        boolE = null;
        boolE = null;
        if (z6 && objArr != true) {
            x22.a().w().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f12744b), f12.E() ? Integer.valueOf(f12.G()) : null);
            return true;
        }
        C1121z1 c1121z1I = f12.I();
        boolean zK2 = c1121z1I.K();
        if (c1044p3.K()) {
            if (c1121z1I.H()) {
                boolE = AbstractC1143c.e(AbstractC1143c.g(c1044p3.L(), c1121z1I.I()), zK2);
            } else {
                x22.a().r().b("No number filter for long property. property", x22.D().c(c1044p3.H()));
            }
        } else if (c1044p3.O()) {
            if (c1121z1I.H()) {
                boolE = AbstractC1143c.e(AbstractC1143c.h(c1044p3.P(), c1121z1I.I()), zK2);
            } else {
                x22.a().r().b("No number filter for double property. property", x22.D().c(c1044p3.H()));
            }
        } else if (!c1044p3.I()) {
            x22.a().r().b("User property has no value, property", x22.D().c(c1044p3.H()));
        } else if (c1121z1I.E()) {
            boolE = AbstractC1143c.e(AbstractC1143c.f(c1044p3.J(), c1121z1I.G(), x22.a()), zK2);
        } else if (!c1121z1I.H()) {
            x22.a().r().b("No string or number filter defined. property", x22.D().c(c1044p3.H()));
        } else if (u6.O(c1044p3.J())) {
            boolE = AbstractC1143c.e(AbstractC1143c.i(c1044p3.J(), c1121z1I.I()), zK2);
        } else {
            x22.a().r().c("Invalid user property value for Numeric number filter. property, value", x22.D().c(c1044p3.H()), c1044p3.J());
        }
        x22.a().w().b("Property filter result", boolE == null ? "null" : boolE);
        if (boolE == null) {
            return false;
        }
        this.f12745c = Boolean.TRUE;
        if (zM && !boolE.booleanValue()) {
            return true;
        }
        if (!z6 || f12.J()) {
            this.f12746d = boolE;
        }
        if (boolE.booleanValue() && objArr != false && c1044p3.E()) {
            long jG = c1044p3.G();
            if (l6 != null) {
                jG = l6.longValue();
            }
            if (zH && f12.J() && !f12.K() && l7 != null) {
                jG = l7.longValue();
            }
            if (f12.K()) {
                this.f12748f = Long.valueOf(jG);
            } else {
                this.f12747e = Long.valueOf(jG);
            }
        }
        return true;
    }
}
