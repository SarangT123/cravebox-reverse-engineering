package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class A extends F.e.f {

    /* renamed from: a, reason: collision with root package name */
    private final String f6057a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.f.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6058a;

        b() {
        }

        @Override // Z2.F.e.f.a
        public F.e.f a() {
            String str = this.f6058a;
            if (str != null) {
                return new A(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // Z2.F.e.f.a
        public F.e.f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f6058a = str;
            return this;
        }
    }

    @Override // Z2.F.e.f
    public String b() {
        return this.f6057a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.f) {
            return this.f6057a.equals(((F.e.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f6057a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f6057a + "}";
    }

    private A(String str) {
        this.f6057a = str;
    }
}
