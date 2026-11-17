package u3;

import u3.AbstractC1979d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1976a extends AbstractC1979d {

    /* renamed from: a, reason: collision with root package name */
    private final String f17480a;

    /* renamed from: b, reason: collision with root package name */
    private final String f17481b;

    /* renamed from: c, reason: collision with root package name */
    private final String f17482c;

    /* renamed from: d, reason: collision with root package name */
    private final AbstractC1981f f17483d;

    /* renamed from: e, reason: collision with root package name */
    private final AbstractC1979d.b f17484e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: u3.a$b */
    static final class b extends AbstractC1979d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f17485a;

        /* renamed from: b, reason: collision with root package name */
        private String f17486b;

        /* renamed from: c, reason: collision with root package name */
        private String f17487c;

        /* renamed from: d, reason: collision with root package name */
        private AbstractC1981f f17488d;

        /* renamed from: e, reason: collision with root package name */
        private AbstractC1979d.b f17489e;

        b() {
        }

        @Override // u3.AbstractC1979d.a
        public AbstractC1979d a() {
            return new C1976a(this.f17485a, this.f17486b, this.f17487c, this.f17488d, this.f17489e);
        }

        @Override // u3.AbstractC1979d.a
        public AbstractC1979d.a b(AbstractC1981f abstractC1981f) {
            this.f17488d = abstractC1981f;
            return this;
        }

        @Override // u3.AbstractC1979d.a
        public AbstractC1979d.a c(String str) {
            this.f17486b = str;
            return this;
        }

        @Override // u3.AbstractC1979d.a
        public AbstractC1979d.a d(String str) {
            this.f17487c = str;
            return this;
        }

        @Override // u3.AbstractC1979d.a
        public AbstractC1979d.a e(AbstractC1979d.b bVar) {
            this.f17489e = bVar;
            return this;
        }

        @Override // u3.AbstractC1979d.a
        public AbstractC1979d.a f(String str) {
            this.f17485a = str;
            return this;
        }
    }

    @Override // u3.AbstractC1979d
    public AbstractC1981f b() {
        return this.f17483d;
    }

    @Override // u3.AbstractC1979d
    public String c() {
        return this.f17481b;
    }

    @Override // u3.AbstractC1979d
    public String d() {
        return this.f17482c;
    }

    @Override // u3.AbstractC1979d
    public AbstractC1979d.b e() {
        return this.f17484e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1979d) {
            AbstractC1979d abstractC1979d = (AbstractC1979d) obj;
            String str = this.f17480a;
            if (str != null ? str.equals(abstractC1979d.f()) : abstractC1979d.f() == null) {
                String str2 = this.f17481b;
                if (str2 != null ? str2.equals(abstractC1979d.c()) : abstractC1979d.c() == null) {
                    String str3 = this.f17482c;
                    if (str3 != null ? str3.equals(abstractC1979d.d()) : abstractC1979d.d() == null) {
                        AbstractC1981f abstractC1981f = this.f17483d;
                        if (abstractC1981f != null ? abstractC1981f.equals(abstractC1979d.b()) : abstractC1979d.b() == null) {
                            AbstractC1979d.b bVar = this.f17484e;
                            if (bVar != null ? bVar.equals(abstractC1979d.e()) : abstractC1979d.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // u3.AbstractC1979d
    public String f() {
        return this.f17480a;
    }

    public int hashCode() {
        String str = this.f17480a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f17481b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f17482c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AbstractC1981f abstractC1981f = this.f17483d;
        int iHashCode4 = (iHashCode3 ^ (abstractC1981f == null ? 0 : abstractC1981f.hashCode())) * 1000003;
        AbstractC1979d.b bVar = this.f17484e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f17480a + ", fid=" + this.f17481b + ", refreshToken=" + this.f17482c + ", authToken=" + this.f17483d + ", responseCode=" + this.f17484e + "}";
    }

    private C1976a(String str, String str2, String str3, AbstractC1981f abstractC1981f, AbstractC1979d.b bVar) {
        this.f17480a = str;
        this.f17481b = str2;
        this.f17482c = str3;
        this.f17483d = abstractC1981f;
        this.f17484e = bVar;
    }
}
