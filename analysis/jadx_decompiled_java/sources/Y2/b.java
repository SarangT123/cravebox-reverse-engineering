package Y2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends j {

    /* renamed from: b, reason: collision with root package name */
    private final String f5577b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5578c;

    /* renamed from: d, reason: collision with root package name */
    private final String f5579d;

    /* renamed from: e, reason: collision with root package name */
    private final String f5580e;

    /* renamed from: f, reason: collision with root package name */
    private final long f5581f;

    b(String str, String str2, String str3, String str4, long j6) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.f5577b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.f5578c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.f5579d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.f5580e = str4;
        this.f5581f = j6;
    }

    @Override // Y2.j
    public String c() {
        return this.f5578c;
    }

    @Override // Y2.j
    public String d() {
        return this.f5579d;
    }

    @Override // Y2.j
    public String e() {
        return this.f5577b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f5577b.equals(jVar.e()) && this.f5578c.equals(jVar.c()) && this.f5579d.equals(jVar.d()) && this.f5580e.equals(jVar.g()) && this.f5581f == jVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // Y2.j
    public long f() {
        return this.f5581f;
    }

    @Override // Y2.j
    public String g() {
        return this.f5580e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f5577b.hashCode() ^ 1000003) * 1000003) ^ this.f5578c.hashCode()) * 1000003) ^ this.f5579d.hashCode()) * 1000003) ^ this.f5580e.hashCode()) * 1000003;
        long j6 = this.f5581f;
        return iHashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f5577b + ", parameterKey=" + this.f5578c + ", parameterValue=" + this.f5579d + ", variantId=" + this.f5580e + ", templateVersion=" + this.f5581f + "}";
    }
}
