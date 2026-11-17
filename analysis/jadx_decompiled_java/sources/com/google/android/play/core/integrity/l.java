package com.google.android.play.core.integrity;

import z2.AbstractC2149g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l extends a {

    /* renamed from: a, reason: collision with root package name */
    private final String f13488a;

    /* renamed from: b, reason: collision with root package name */
    private final Long f13489b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f13490c = null;

    /* synthetic */ l(String str, Long l6, Object obj, AbstractC2149g abstractC2149g) {
        this.f13488a = str;
        this.f13489b = l6;
    }

    private static boolean d() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.a
    public final Long b() {
        return this.f13489b;
    }

    @Override // com.google.android.play.core.integrity.a
    public final String c() {
        return this.f13488a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.google.android.play.core.integrity.a
            r2 = 0
            if (r1 == 0) goto L24
            r1 = r6
            com.google.android.play.core.integrity.a r1 = (com.google.android.play.core.integrity.a) r1
            java.lang.String r3 = r5.f13488a
            java.lang.String r4 = r1.c()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            java.lang.Long r3 = r5.f13489b
            if (r3 != 0) goto L26
            java.lang.Long r1 = r1.b()
            if (r1 != 0) goto L24
        L22:
            r1 = r0
            goto L31
        L24:
            r1 = r2
            goto L31
        L26:
            java.lang.Long r1 = r1.b()
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L24
            goto L22
        L31:
            boolean r6 = r6 instanceof com.google.android.play.core.integrity.l
            if (r6 == 0) goto L3f
            boolean r6 = d()
            if (r6 == 0) goto L3f
            if (r1 == 0) goto L3e
            return r0
        L3e:
            return r2
        L3f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.core.integrity.l.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int iHashCode = this.f13488a.hashCode() ^ 1000003;
        Long l6 = this.f13489b;
        int iHashCode2 = (iHashCode * 1000003) ^ (l6 == null ? 0 : l6.hashCode());
        return d() ? iHashCode2 * 1000003 : iHashCode2;
    }

    public final String toString() {
        String strConcat = "IntegrityTokenRequest{nonce=" + this.f13488a + ", cloudProjectNumber=" + this.f13489b;
        if (d()) {
            strConcat = strConcat.concat(", network=null");
        }
        return strConcat.concat("}");
    }
}
