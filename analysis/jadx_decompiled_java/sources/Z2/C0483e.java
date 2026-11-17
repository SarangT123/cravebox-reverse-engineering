package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0483e extends F.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f6278a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6279b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z2.e$b */
    static final class b extends F.c.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6280a;

        /* renamed from: b, reason: collision with root package name */
        private String f6281b;

        b() {
        }

        @Override // Z2.F.c.a
        public F.c a() {
            String str;
            String str2 = this.f6280a;
            if (str2 != null && (str = this.f6281b) != null) {
                return new C0483e(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6280a == null) {
                sb.append(" key");
            }
            if (this.f6281b == null) {
                sb.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.c.a
        public F.c.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f6280a = str;
            return this;
        }

        @Override // Z2.F.c.a
        public F.c.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f6281b = str;
            return this;
        }
    }

    @Override // Z2.F.c
    public String b() {
        return this.f6278a;
    }

    @Override // Z2.F.c
    public String c() {
        return this.f6279b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.c) {
            F.c cVar = (F.c) obj;
            if (this.f6278a.equals(cVar.b()) && this.f6279b.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f6278a.hashCode() ^ 1000003) * 1000003) ^ this.f6279b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f6278a + ", value=" + this.f6279b + "}";
    }

    private C0483e(String str, String str2) {
        this.f6278a = str;
        this.f6279b = str2;
    }
}
