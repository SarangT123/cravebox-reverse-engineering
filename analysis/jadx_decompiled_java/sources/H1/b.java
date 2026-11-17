package H1;

import H1.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends g {

    /* renamed from: a, reason: collision with root package name */
    private final g.a f1827a;

    /* renamed from: b, reason: collision with root package name */
    private final long f1828b;

    b(g.a aVar, long j6) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f1827a = aVar;
        this.f1828b = j6;
    }

    @Override // H1.g
    public long b() {
        return this.f1828b;
    }

    @Override // H1.g
    public g.a c() {
        return this.f1827a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f1827a.equals(gVar.c()) && this.f1828b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f1827a.hashCode() ^ 1000003) * 1000003;
        long j6 = this.f1828b;
        return iHashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f1827a + ", nextRequestWaitMillis=" + this.f1828b + "}";
    }
}
