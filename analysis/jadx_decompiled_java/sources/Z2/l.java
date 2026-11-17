package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l extends F.e.d {

    /* renamed from: a, reason: collision with root package name */
    private final long f6346a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6347b;

    /* renamed from: c, reason: collision with root package name */
    private final F.e.d.a f6348c;

    /* renamed from: d, reason: collision with root package name */
    private final F.e.d.c f6349d;

    /* renamed from: e, reason: collision with root package name */
    private final F.e.d.AbstractC0127d f6350e;

    /* renamed from: f, reason: collision with root package name */
    private final F.e.d.f f6351f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.b {

        /* renamed from: a, reason: collision with root package name */
        private long f6352a;

        /* renamed from: b, reason: collision with root package name */
        private String f6353b;

        /* renamed from: c, reason: collision with root package name */
        private F.e.d.a f6354c;

        /* renamed from: d, reason: collision with root package name */
        private F.e.d.c f6355d;

        /* renamed from: e, reason: collision with root package name */
        private F.e.d.AbstractC0127d f6356e;

        /* renamed from: f, reason: collision with root package name */
        private F.e.d.f f6357f;

        /* renamed from: g, reason: collision with root package name */
        private byte f6358g;

        @Override // Z2.F.e.d.b
        public F.e.d a() {
            String str;
            F.e.d.a aVar;
            F.e.d.c cVar;
            if (this.f6358g == 1 && (str = this.f6353b) != null && (aVar = this.f6354c) != null && (cVar = this.f6355d) != null) {
                return new l(this.f6352a, str, aVar, cVar, this.f6356e, this.f6357f);
            }
            StringBuilder sb = new StringBuilder();
            if ((1 & this.f6358g) == 0) {
                sb.append(" timestamp");
            }
            if (this.f6353b == null) {
                sb.append(" type");
            }
            if (this.f6354c == null) {
                sb.append(" app");
            }
            if (this.f6355d == null) {
                sb.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.b
        public F.e.d.b b(F.e.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f6354c = aVar;
            return this;
        }

        @Override // Z2.F.e.d.b
        public F.e.d.b c(F.e.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.f6355d = cVar;
            return this;
        }

        @Override // Z2.F.e.d.b
        public F.e.d.b d(F.e.d.AbstractC0127d abstractC0127d) {
            this.f6356e = abstractC0127d;
            return this;
        }

        @Override // Z2.F.e.d.b
        public F.e.d.b e(F.e.d.f fVar) {
            this.f6357f = fVar;
            return this;
        }

        @Override // Z2.F.e.d.b
        public F.e.d.b f(long j6) {
            this.f6352a = j6;
            this.f6358g = (byte) (this.f6358g | 1);
            return this;
        }

        @Override // Z2.F.e.d.b
        public F.e.d.b g(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f6353b = str;
            return this;
        }

        b() {
        }

        private b(F.e.d dVar) {
            this.f6352a = dVar.f();
            this.f6353b = dVar.g();
            this.f6354c = dVar.b();
            this.f6355d = dVar.c();
            this.f6356e = dVar.d();
            this.f6357f = dVar.e();
            this.f6358g = (byte) 1;
        }
    }

    @Override // Z2.F.e.d
    public F.e.d.a b() {
        return this.f6348c;
    }

    @Override // Z2.F.e.d
    public F.e.d.c c() {
        return this.f6349d;
    }

    @Override // Z2.F.e.d
    public F.e.d.AbstractC0127d d() {
        return this.f6350e;
    }

    @Override // Z2.F.e.d
    public F.e.d.f e() {
        return this.f6351f;
    }

    public boolean equals(Object obj) {
        F.e.d.AbstractC0127d abstractC0127d;
        F.e.d.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d) {
            F.e.d dVar = (F.e.d) obj;
            if (this.f6346a == dVar.f() && this.f6347b.equals(dVar.g()) && this.f6348c.equals(dVar.b()) && this.f6349d.equals(dVar.c()) && ((abstractC0127d = this.f6350e) != null ? abstractC0127d.equals(dVar.d()) : dVar.d() == null) && ((fVar = this.f6351f) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.e.d
    public long f() {
        return this.f6346a;
    }

    @Override // Z2.F.e.d
    public String g() {
        return this.f6347b;
    }

    @Override // Z2.F.e.d
    public F.e.d.b h() {
        return new b(this);
    }

    public int hashCode() {
        long j6 = this.f6346a;
        int iHashCode = (((((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f6347b.hashCode()) * 1000003) ^ this.f6348c.hashCode()) * 1000003) ^ this.f6349d.hashCode()) * 1000003;
        F.e.d.AbstractC0127d abstractC0127d = this.f6350e;
        int iHashCode2 = (iHashCode ^ (abstractC0127d == null ? 0 : abstractC0127d.hashCode())) * 1000003;
        F.e.d.f fVar = this.f6351f;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{timestamp=" + this.f6346a + ", type=" + this.f6347b + ", app=" + this.f6348c + ", device=" + this.f6349d + ", log=" + this.f6350e + ", rollouts=" + this.f6351f + "}";
    }

    private l(long j6, String str, F.e.d.a aVar, F.e.d.c cVar, F.e.d.AbstractC0127d abstractC0127d, F.e.d.f fVar) {
        this.f6346a = j6;
        this.f6347b = str;
        this.f6348c = aVar;
        this.f6349d = cVar;
        this.f6350e = abstractC0127d;
        this.f6351f = fVar;
    }
}
