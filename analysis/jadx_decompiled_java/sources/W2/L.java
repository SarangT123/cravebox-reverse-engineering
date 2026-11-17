package W2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    private final String f5125a;

    /* renamed from: b, reason: collision with root package name */
    private final String f5126b;

    public L(String str, String str2) {
        this.f5125a = str;
        this.f5126b = str2;
    }

    public final String a() {
        return this.f5126b;
    }

    public final String b() {
        return this.f5125a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l6 = (L) obj;
        return kotlin.jvm.internal.m.b(this.f5125a, l6.f5125a) && kotlin.jvm.internal.m.b(this.f5126b, l6.f5126b);
    }

    public int hashCode() {
        String str = this.f5125a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f5126b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FirebaseInstallationId(fid=" + this.f5125a + ", authToken=" + this.f5126b + ')';
    }
}
