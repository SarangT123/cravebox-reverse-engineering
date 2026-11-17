package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0482d extends F.a.AbstractC0112a {

    /* renamed from: a, reason: collision with root package name */
    private final String f6272a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6273b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6274c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z2.d$b */
    static final class b extends F.a.AbstractC0112a.AbstractC0113a {

        /* renamed from: a, reason: collision with root package name */
        private String f6275a;

        /* renamed from: b, reason: collision with root package name */
        private String f6276b;

        /* renamed from: c, reason: collision with root package name */
        private String f6277c;

        b() {
        }

        @Override // Z2.F.a.AbstractC0112a.AbstractC0113a
        public F.a.AbstractC0112a a() {
            String str;
            String str2;
            String str3 = this.f6275a;
            if (str3 != null && (str = this.f6276b) != null && (str2 = this.f6277c) != null) {
                return new C0482d(str3, str, str2);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6275a == null) {
                sb.append(" arch");
            }
            if (this.f6276b == null) {
                sb.append(" libraryName");
            }
            if (this.f6277c == null) {
                sb.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.a.AbstractC0112a.AbstractC0113a
        public F.a.AbstractC0112a.AbstractC0113a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f6275a = str;
            return this;
        }

        @Override // Z2.F.a.AbstractC0112a.AbstractC0113a
        public F.a.AbstractC0112a.AbstractC0113a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f6277c = str;
            return this;
        }

        @Override // Z2.F.a.AbstractC0112a.AbstractC0113a
        public F.a.AbstractC0112a.AbstractC0113a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f6276b = str;
            return this;
        }
    }

    @Override // Z2.F.a.AbstractC0112a
    public String b() {
        return this.f6272a;
    }

    @Override // Z2.F.a.AbstractC0112a
    public String c() {
        return this.f6274c;
    }

    @Override // Z2.F.a.AbstractC0112a
    public String d() {
        return this.f6273b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.a.AbstractC0112a) {
            F.a.AbstractC0112a abstractC0112a = (F.a.AbstractC0112a) obj;
            if (this.f6272a.equals(abstractC0112a.b()) && this.f6273b.equals(abstractC0112a.d()) && this.f6274c.equals(abstractC0112a.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6272a.hashCode() ^ 1000003) * 1000003) ^ this.f6273b.hashCode()) * 1000003) ^ this.f6274c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f6272a + ", libraryName=" + this.f6273b + ", buildId=" + this.f6274c + "}";
    }

    private C0482d(String str, String str2, String str3) {
        this.f6272a = str;
        this.f6273b = str2;
        this.f6274c = str3;
    }
}
