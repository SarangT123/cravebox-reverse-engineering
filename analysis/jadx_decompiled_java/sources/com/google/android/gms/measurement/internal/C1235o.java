package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1235o {

    /* renamed from: a, reason: collision with root package name */
    private final EnumMap f13101a;

    C1235o() {
        this.f13101a = new EnumMap(u2.v.class);
    }

    public static C1235o d(String str) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        if (str.length() >= u2.v.values().length) {
            int i6 = 0;
            if (str.charAt(0) == '1') {
                u2.v[] vVarArrValues = u2.v.values();
                int length = vVarArrValues.length;
                int i7 = 1;
                while (i6 < length) {
                    enumMap.put((EnumMap) vVarArrValues[i6], (u2.v) EnumC1228n.e(str.charAt(i7)));
                    i6++;
                    i7++;
                }
                return new C1235o(enumMap);
            }
        }
        return new C1235o();
    }

    public final EnumC1228n a(u2.v vVar) {
        EnumC1228n enumC1228n = (EnumC1228n) this.f13101a.get(vVar);
        return enumC1228n == null ? EnumC1228n.UNSET : enumC1228n;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(u2.v r3, int r4) {
        /*
            r2 = this;
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.EnumC1228n.UNSET
            r1 = -30
            if (r4 == r1) goto L1e
            r1 = -20
            if (r4 == r1) goto L1b
            r1 = -10
            if (r4 == r1) goto L18
            if (r4 == 0) goto L1b
            r1 = 30
            if (r4 == r1) goto L15
            goto L20
        L15:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.EnumC1228n.INITIALIZATION
            goto L20
        L18:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.EnumC1228n.MANIFEST
            goto L20
        L1b:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.EnumC1228n.API
            goto L20
        L1e:
            com.google.android.gms.measurement.internal.n r0 = com.google.android.gms.measurement.internal.EnumC1228n.TCF
        L20:
            java.util.EnumMap r4 = r2.f13101a
            r4.put(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1235o.b(u2.v, int):void");
    }

    public final void c(u2.v vVar, EnumC1228n enumC1228n) {
        this.f13101a.put((EnumMap) vVar, (u2.v) enumC1228n);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("1");
        for (u2.v vVar : u2.v.values()) {
            EnumC1228n enumC1228n = (EnumC1228n) this.f13101a.get(vVar);
            if (enumC1228n == null) {
                enumC1228n = EnumC1228n.UNSET;
            }
            sb.append(enumC1228n.i());
        }
        return sb.toString();
    }

    private C1235o(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(u2.v.class);
        this.f13101a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
