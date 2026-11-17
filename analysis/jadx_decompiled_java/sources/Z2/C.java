package Z2;

import Z2.G;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class C extends G.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f6062a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6063b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6064c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6065d;

    /* renamed from: e, reason: collision with root package name */
    private final int f6066e;

    /* renamed from: f, reason: collision with root package name */
    private final T2.f f6067f;

    C(String str, String str2, String str3, String str4, int i6, T2.f fVar) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f6062a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f6063b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f6064c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f6065d = str4;
        this.f6066e = i6;
        if (fVar == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f6067f = fVar;
    }

    @Override // Z2.G.a
    public String a() {
        return this.f6062a;
    }

    @Override // Z2.G.a
    public int c() {
        return this.f6066e;
    }

    @Override // Z2.G.a
    public T2.f d() {
        return this.f6067f;
    }

    @Override // Z2.G.a
    public String e() {
        return this.f6065d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G.a) {
            G.a aVar = (G.a) obj;
            if (this.f6062a.equals(aVar.a()) && this.f6063b.equals(aVar.f()) && this.f6064c.equals(aVar.g()) && this.f6065d.equals(aVar.e()) && this.f6066e == aVar.c() && this.f6067f.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.G.a
    public String f() {
        return this.f6063b;
    }

    @Override // Z2.G.a
    public String g() {
        return this.f6064c;
    }

    public int hashCode() {
        return ((((((((((this.f6062a.hashCode() ^ 1000003) * 1000003) ^ this.f6063b.hashCode()) * 1000003) ^ this.f6064c.hashCode()) * 1000003) ^ this.f6065d.hashCode()) * 1000003) ^ this.f6066e) * 1000003) ^ this.f6067f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f6062a + ", versionCode=" + this.f6063b + ", versionName=" + this.f6064c + ", installUuid=" + this.f6065d + ", deliveryMechanism=" + this.f6066e + ", developmentPlatformProvider=" + this.f6067f + "}";
    }
}
