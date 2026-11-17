package B2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class s extends t {

    /* renamed from: a, reason: collision with root package name */
    private final int f155a;

    /* renamed from: b, reason: collision with root package name */
    private final long f156b;

    s(int i6, long j6) {
        this.f155a = i6;
        this.f156b = j6;
    }

    @Override // B2.t
    public final int a() {
        return this.f155a;
    }

    @Override // B2.t
    public final long b() {
        return this.f156b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f155a == tVar.a() && this.f156b == tVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j6 = this.f156b;
        return ((int) (j6 ^ (j6 >>> 32))) ^ ((this.f155a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f155a + ", eventTimestamp=" + this.f156b + "}";
    }
}
