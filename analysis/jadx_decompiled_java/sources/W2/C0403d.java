package W2;

import W2.N;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0403d extends N.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f5149a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5150b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5151c;

    C0403d(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f5149a = str;
        this.f5150b = str2;
        this.f5151c = str3;
    }

    @Override // W2.N.a
    public String c() {
        return this.f5149a;
    }

    @Override // W2.N.a
    public String d() {
        return this.f5151c;
    }

    @Override // W2.N.a
    public String e() {
        return this.f5150b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof N.a) {
            N.a aVar = (N.a) obj;
            if (this.f5149a.equals(aVar.c()) && ((str = this.f5150b) != null ? str.equals(aVar.e()) : aVar.e() == null) && ((str2 = this.f5151c) != null ? str2.equals(aVar.d()) : aVar.d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f5149a.hashCode() ^ 1000003) * 1000003;
        String str = this.f5150b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f5151c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f5149a + ", firebaseInstallationId=" + this.f5150b + ", firebaseAuthenticationToken=" + this.f5151c + "}";
    }
}
