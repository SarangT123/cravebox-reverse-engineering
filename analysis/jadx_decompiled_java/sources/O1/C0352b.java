package O1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: O1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0352b extends AbstractC0361k {

    /* renamed from: a, reason: collision with root package name */
    private final long f3533a;

    /* renamed from: b, reason: collision with root package name */
    private final G1.p f3534b;

    /* renamed from: c, reason: collision with root package name */
    private final G1.i f3535c;

    C0352b(long j6, G1.p pVar, G1.i iVar) {
        this.f3533a = j6;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f3534b = pVar;
        if (iVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f3535c = iVar;
    }

    @Override // O1.AbstractC0361k
    public G1.i b() {
        return this.f3535c;
    }

    @Override // O1.AbstractC0361k
    public long c() {
        return this.f3533a;
    }

    @Override // O1.AbstractC0361k
    public G1.p d() {
        return this.f3534b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0361k) {
            AbstractC0361k abstractC0361k = (AbstractC0361k) obj;
            if (this.f3533a == abstractC0361k.c() && this.f3534b.equals(abstractC0361k.d()) && this.f3535c.equals(abstractC0361k.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f3533a;
        return ((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f3534b.hashCode()) * 1000003) ^ this.f3535c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f3533a + ", transportContext=" + this.f3534b + ", event=" + this.f3535c + "}";
    }
}
