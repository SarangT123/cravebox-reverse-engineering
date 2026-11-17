package Z2;

import Z2.G;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class B extends G {

    /* renamed from: a, reason: collision with root package name */
    private final G.a f6059a;

    /* renamed from: b, reason: collision with root package name */
    private final G.c f6060b;

    /* renamed from: c, reason: collision with root package name */
    private final G.b f6061c;

    B(G.a aVar, G.c cVar, G.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.f6059a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.f6060b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f6061c = bVar;
    }

    @Override // Z2.G
    public G.a a() {
        return this.f6059a;
    }

    @Override // Z2.G
    public G.b c() {
        return this.f6061c;
    }

    @Override // Z2.G
    public G.c d() {
        return this.f6060b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof G) {
            G g6 = (G) obj;
            if (this.f6059a.equals(g6.a()) && this.f6060b.equals(g6.d()) && this.f6061c.equals(g6.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6059a.hashCode() ^ 1000003) * 1000003) ^ this.f6060b.hashCode()) * 1000003) ^ this.f6061c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f6059a + ", osData=" + this.f6060b + ", deviceData=" + this.f6061c + "}";
    }
}
