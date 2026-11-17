package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class x extends F.e.d.AbstractC0128e.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f6462a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6463b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.AbstractC0128e.b.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6464a;

        /* renamed from: b, reason: collision with root package name */
        private String f6465b;

        b() {
        }

        @Override // Z2.F.e.d.AbstractC0128e.b.a
        public F.e.d.AbstractC0128e.b a() {
            String str;
            String str2 = this.f6464a;
            if (str2 != null && (str = this.f6465b) != null) {
                return new x(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6464a == null) {
                sb.append(" rolloutId");
            }
            if (this.f6465b == null) {
                sb.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.AbstractC0128e.b.a
        public F.e.d.AbstractC0128e.b.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f6464a = str;
            return this;
        }

        @Override // Z2.F.e.d.AbstractC0128e.b.a
        public F.e.d.AbstractC0128e.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f6465b = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.AbstractC0128e.b
    public String b() {
        return this.f6462a;
    }

    @Override // Z2.F.e.d.AbstractC0128e.b
    public String c() {
        return this.f6463b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.AbstractC0128e.b) {
            F.e.d.AbstractC0128e.b bVar = (F.e.d.AbstractC0128e.b) obj;
            if (this.f6462a.equals(bVar.b()) && this.f6463b.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f6462a.hashCode() ^ 1000003) * 1000003) ^ this.f6463b.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f6462a + ", variantId=" + this.f6463b + "}";
    }

    private x(String str, String str2) {
        this.f6462a = str;
        this.f6463b = str2;
    }
}
