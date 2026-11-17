package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class v extends F.e.d.AbstractC0127d {

    /* renamed from: a, reason: collision with root package name */
    private final String f6451a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.AbstractC0127d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6452a;

        b() {
        }

        @Override // Z2.F.e.d.AbstractC0127d.a
        public F.e.d.AbstractC0127d a() {
            String str = this.f6452a;
            if (str != null) {
                return new v(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // Z2.F.e.d.AbstractC0127d.a
        public F.e.d.AbstractC0127d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f6452a = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.AbstractC0127d
    public String b() {
        return this.f6451a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.AbstractC0127d) {
            return this.f6451a.equals(((F.e.d.AbstractC0127d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f6451a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f6451a + "}";
    }

    private v(String str) {
        this.f6451a = str;
    }
}
