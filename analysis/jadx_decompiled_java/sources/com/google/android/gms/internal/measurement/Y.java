package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Y extends AbstractC0956f0 {

    /* renamed from: c, reason: collision with root package name */
    private final String f11795c;

    /* renamed from: d, reason: collision with root package name */
    private final int f11796d;

    /* renamed from: e, reason: collision with root package name */
    private final int f11797e;

    /* synthetic */ Y(String str, boolean z6, int i6, V v6, W w6, int i7, byte[] bArr) {
        this.f11795c = str;
        this.f11796d = i6;
        this.f11797e = i7;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0956f0
    public final String a() {
        return this.f11795c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0956f0
    public final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0956f0
    public final V c() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0956f0
    public final W d() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0956f0
    public final int e() {
        return this.f11796d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0956f0) {
            AbstractC0956f0 abstractC0956f0 = (AbstractC0956f0) obj;
            if (this.f11795c.equals(abstractC0956f0.a())) {
                abstractC0956f0.b();
                int i6 = this.f11796d;
                int iE = abstractC0956f0.e();
                if (i6 == 0) {
                    throw null;
                }
                if (i6 == iE) {
                    abstractC0956f0.c();
                    abstractC0956f0.d();
                    int i7 = this.f11797e;
                    int iF = abstractC0956f0.f();
                    if (i7 == 0) {
                        throw null;
                    }
                    if (iF == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0956f0
    public final int f() {
        return this.f11797e;
    }

    public final int hashCode() {
        int iHashCode = this.f11795c.hashCode() ^ 1000003;
        int i6 = this.f11796d;
        if (i6 == 0) {
            throw null;
        }
        int i7 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i6;
        if (this.f11797e != 0) {
            return (i7 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i6 = this.f11796d;
        String str = i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        String str2 = this.f11797e == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f11795c;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 73 + str.length() + 91 + str2.length() + 1);
        sb.append("FileComplianceOptions{fileOwner=");
        sb.append(str3);
        sb.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb.append(str);
        sb.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }
}
