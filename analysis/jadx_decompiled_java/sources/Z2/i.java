package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i extends F.e.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f6315a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6316b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6317c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6318d;

    /* renamed from: e, reason: collision with root package name */
    private final String f6319e;

    /* renamed from: f, reason: collision with root package name */
    private final String f6320f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.a.AbstractC0114a {

        /* renamed from: a, reason: collision with root package name */
        private String f6321a;

        /* renamed from: b, reason: collision with root package name */
        private String f6322b;

        /* renamed from: c, reason: collision with root package name */
        private String f6323c;

        /* renamed from: d, reason: collision with root package name */
        private String f6324d;

        /* renamed from: e, reason: collision with root package name */
        private String f6325e;

        /* renamed from: f, reason: collision with root package name */
        private String f6326f;

        b() {
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a a() {
            String str;
            String str2 = this.f6321a;
            if (str2 != null && (str = this.f6322b) != null) {
                return new i(str2, str, this.f6323c, null, this.f6324d, this.f6325e, this.f6326f);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6321a == null) {
                sb.append(" identifier");
            }
            if (this.f6322b == null) {
                sb.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a.AbstractC0114a b(String str) {
            this.f6325e = str;
            return this;
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a.AbstractC0114a c(String str) {
            this.f6326f = str;
            return this;
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a.AbstractC0114a d(String str) {
            this.f6323c = str;
            return this;
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a.AbstractC0114a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f6321a = str;
            return this;
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a.AbstractC0114a f(String str) {
            this.f6324d = str;
            return this;
        }

        @Override // Z2.F.e.a.AbstractC0114a
        public F.e.a.AbstractC0114a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f6322b = str;
            return this;
        }
    }

    @Override // Z2.F.e.a
    public String b() {
        return this.f6319e;
    }

    @Override // Z2.F.e.a
    public String c() {
        return this.f6320f;
    }

    @Override // Z2.F.e.a
    public String d() {
        return this.f6317c;
    }

    @Override // Z2.F.e.a
    public String e() {
        return this.f6315a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.a) {
            F.e.a aVar = (F.e.a) obj;
            if (this.f6315a.equals(aVar.e()) && this.f6316b.equals(aVar.h()) && ((str = this.f6317c) != null ? str.equals(aVar.d()) : aVar.d() == null)) {
                aVar.g();
                String str2 = this.f6318d;
                if (str2 != null ? str2.equals(aVar.f()) : aVar.f() == null) {
                    String str3 = this.f6319e;
                    if (str3 != null ? str3.equals(aVar.b()) : aVar.b() == null) {
                        String str4 = this.f6320f;
                        if (str4 != null ? str4.equals(aVar.c()) : aVar.c() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // Z2.F.e.a
    public String f() {
        return this.f6318d;
    }

    @Override // Z2.F.e.a
    public F.e.a.b g() {
        return null;
    }

    @Override // Z2.F.e.a
    public String h() {
        return this.f6316b;
    }

    public int hashCode() {
        int iHashCode = (((this.f6315a.hashCode() ^ 1000003) * 1000003) ^ this.f6316b.hashCode()) * 1000003;
        String str = this.f6317c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        String str2 = this.f6318d;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f6319e;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f6320f;
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f6315a + ", version=" + this.f6316b + ", displayVersion=" + this.f6317c + ", organization=" + ((Object) null) + ", installationUuid=" + this.f6318d + ", developmentPlatform=" + this.f6319e + ", developmentPlatformVersion=" + this.f6320f + "}";
    }

    private i(String str, String str2, String str3, F.e.a.b bVar, String str4, String str5, String str6) {
        this.f6315a = str;
        this.f6316b = str2;
        this.f6317c = str3;
        this.f6318d = str4;
        this.f6319e = str5;
        this.f6320f = str6;
    }
}
