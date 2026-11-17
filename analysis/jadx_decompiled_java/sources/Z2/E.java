package Z2;

import Z2.G;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class E extends G.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f6077a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6078b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6079c;

    E(String str, String str2, boolean z6) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f6077a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f6078b = str2;
        this.f6079c = z6;
    }

    @Override // Z2.G.c
    public boolean b() {
        return this.f6079c;
    }

    @Override // Z2.G.c
    public String c() {
        return this.f6078b;
    }

    @Override // Z2.G.c
    public String d() {
        return this.f6077a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G.c) {
            G.c cVar = (G.c) obj;
            if (this.f6077a.equals(cVar.d()) && this.f6078b.equals(cVar.c()) && this.f6079c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6077a.hashCode() ^ 1000003) * 1000003) ^ this.f6078b.hashCode()) * 1000003) ^ (this.f6079c ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f6077a + ", osCodeName=" + this.f6078b + ", isRooted=" + this.f6079c + "}";
    }
}
