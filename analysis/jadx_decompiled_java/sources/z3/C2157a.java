package z3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2157a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final String f18197a;

    /* renamed from: b, reason: collision with root package name */
    private final String f18198b;

    C2157a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f18197a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f18198b = str2;
    }

    @Override // z3.f
    public String b() {
        return this.f18197a;
    }

    @Override // z3.f
    public String c() {
        return this.f18198b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f18197a.equals(fVar.b()) && this.f18198b.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f18197a.hashCode() ^ 1000003) * 1000003) ^ this.f18198b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f18197a + ", version=" + this.f18198b + "}";
    }
}
