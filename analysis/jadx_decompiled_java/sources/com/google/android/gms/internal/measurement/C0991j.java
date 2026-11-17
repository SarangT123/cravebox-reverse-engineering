package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0991j implements InterfaceC1048q {

    /* renamed from: m, reason: collision with root package name */
    private final Double f11970m;

    public C0991j(Double d6) {
        if (d6 == null) {
            this.f11970m = Double.valueOf(Double.NaN);
        } else {
            this.f11970m = d6;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() throws NumberFormatException {
        Double d6 = this.f11970m;
        if (Double.isNaN(d6.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d6.doubleValue())) {
            return d6.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalA = AbstractC0982i.a(BigDecimal.valueOf(d6.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalA.scale() > 0 ? bigDecimalA.precision() : bigDecimalA.scale()) - 1);
        String str = decimalFormat.format(bigDecimalA);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i6 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i6 >= 0 || i6 <= -7) && (i6 < 0 || i6 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalA.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        return this.f11970m;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        Double d6 = this.f11970m;
        boolean z6 = false;
        if (!Double.isNaN(d6.doubleValue()) && d6.doubleValue() != 0.0d) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0991j) {
            return this.f11970m.equals(((C0991j) obj).f11970m);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        return this.f11970m.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        return new C0991j(this.f11970m);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        if ("toString".equals(str)) {
            return new C1079u(c());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", c(), str));
    }

    public final String toString() {
        return c();
    }
}
