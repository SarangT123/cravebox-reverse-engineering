package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1079u implements Iterable, InterfaceC1048q {

    /* renamed from: m, reason: collision with root package name */
    private final String f12185m;

    public C1079u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f12185m = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        return this.f12185m;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        String str = this.f12185m;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        return Boolean.valueOf(!this.f12185m.isEmpty());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1079u) {
            return this.f12185m.equals(((C1079u) obj).f12185m);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return new C1063s(this);
    }

    public final int hashCode() {
        return this.f12185m.hashCode();
    }

    final /* synthetic */ String i() {
        return this.f12185m;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1071t(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        return new C1079u(this.f12185m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d8 A[PHI: r10
      0x02d8: PHI (r10v6 boolean) = (r10v12 boolean), (r10v13 boolean), (r10v16 boolean) binds: [B:100:0x02c4, B:101:0x02c6, B:103:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e2 A[LOOP:0: B:108:0x02e0->B:109:0x02e2, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.InterfaceC1048q o(java.lang.String r26, com.google.android.gms.internal.measurement.S1 r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 1608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1079u.o(java.lang.String, com.google.android.gms.internal.measurement.S1, java.util.List):com.google.android.gms.internal.measurement.q");
    }

    public final String toString() {
        String str = this.f12185m;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return sb.toString();
    }
}
