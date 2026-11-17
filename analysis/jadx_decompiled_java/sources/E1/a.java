package E1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f620a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f621b;

    /* renamed from: c, reason: collision with root package name */
    private final f f622c;

    /* renamed from: d, reason: collision with root package name */
    private final g f623d;

    a(Integer num, Object obj, f fVar, g gVar, e eVar) {
        this.f620a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f621b = obj;
        if (fVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f622c = fVar;
        this.f623d = gVar;
    }

    @Override // E1.d
    public Integer a() {
        return this.f620a;
    }

    @Override // E1.d
    public e b() {
        return null;
    }

    @Override // E1.d
    public Object c() {
        return this.f621b;
    }

    @Override // E1.d
    public f d() {
        return this.f622c;
    }

    @Override // E1.d
    public g e() {
        return this.f623d;
    }

    public boolean equals(Object obj) {
        g gVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f620a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f621b.equals(dVar.c()) && this.f622c.equals(dVar.d()) && ((gVar = this.f623d) != null ? gVar.equals(dVar.e()) : dVar.e() == null)) {
                    dVar.b();
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f620a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f621b.hashCode()) * 1000003) ^ this.f622c.hashCode()) * 1000003;
        g gVar = this.f623d;
        return (iHashCode ^ (gVar != null ? gVar.hashCode() : 0)) * 1000003;
    }

    public String toString() {
        return "Event{code=" + this.f620a + ", payload=" + this.f621b + ", priority=" + this.f622c + ", productData=" + this.f623d + ", eventContext=" + ((Object) null) + "}";
    }
}
