package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0480b extends F {

    /* renamed from: b, reason: collision with root package name */
    private final String f6228b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6229c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6230d;

    /* renamed from: e, reason: collision with root package name */
    private final String f6231e;

    /* renamed from: f, reason: collision with root package name */
    private final String f6232f;

    /* renamed from: g, reason: collision with root package name */
    private final String f6233g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6234h;

    /* renamed from: i, reason: collision with root package name */
    private final String f6235i;

    /* renamed from: j, reason: collision with root package name */
    private final String f6236j;

    /* renamed from: k, reason: collision with root package name */
    private final F.e f6237k;

    /* renamed from: l, reason: collision with root package name */
    private final F.d f6238l;

    /* renamed from: m, reason: collision with root package name */
    private final F.a f6239m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z2.b$b, reason: collision with other inner class name */
    static final class C0131b extends F.b {

        /* renamed from: a, reason: collision with root package name */
        private String f6240a;

        /* renamed from: b, reason: collision with root package name */
        private String f6241b;

        /* renamed from: c, reason: collision with root package name */
        private int f6242c;

        /* renamed from: d, reason: collision with root package name */
        private String f6243d;

        /* renamed from: e, reason: collision with root package name */
        private String f6244e;

        /* renamed from: f, reason: collision with root package name */
        private String f6245f;

        /* renamed from: g, reason: collision with root package name */
        private String f6246g;

        /* renamed from: h, reason: collision with root package name */
        private String f6247h;

        /* renamed from: i, reason: collision with root package name */
        private String f6248i;

        /* renamed from: j, reason: collision with root package name */
        private F.e f6249j;

        /* renamed from: k, reason: collision with root package name */
        private F.d f6250k;

        /* renamed from: l, reason: collision with root package name */
        private F.a f6251l;

        /* renamed from: m, reason: collision with root package name */
        private byte f6252m;

        @Override // Z2.F.b
        public F a() {
            if (this.f6252m == 1 && this.f6240a != null && this.f6241b != null && this.f6243d != null && this.f6247h != null && this.f6248i != null) {
                return new C0480b(this.f6240a, this.f6241b, this.f6242c, this.f6243d, this.f6244e, this.f6245f, this.f6246g, this.f6247h, this.f6248i, this.f6249j, this.f6250k, this.f6251l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6240a == null) {
                sb.append(" sdkVersion");
            }
            if (this.f6241b == null) {
                sb.append(" gmpAppId");
            }
            if ((1 & this.f6252m) == 0) {
                sb.append(" platform");
            }
            if (this.f6243d == null) {
                sb.append(" installationUuid");
            }
            if (this.f6247h == null) {
                sb.append(" buildVersion");
            }
            if (this.f6248i == null) {
                sb.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.b
        public F.b b(F.a aVar) {
            this.f6251l = aVar;
            return this;
        }

        @Override // Z2.F.b
        public F.b c(String str) {
            this.f6246g = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b d(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f6247h = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f6248i = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b f(String str) {
            this.f6245f = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b g(String str) {
            this.f6244e = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f6241b = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f6243d = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b j(F.d dVar) {
            this.f6250k = dVar;
            return this;
        }

        @Override // Z2.F.b
        public F.b k(int i6) {
            this.f6242c = i6;
            this.f6252m = (byte) (this.f6252m | 1);
            return this;
        }

        @Override // Z2.F.b
        public F.b l(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f6240a = str;
            return this;
        }

        @Override // Z2.F.b
        public F.b m(F.e eVar) {
            this.f6249j = eVar;
            return this;
        }

        C0131b() {
        }

        private C0131b(F f6) {
            this.f6240a = f6.m();
            this.f6241b = f6.i();
            this.f6242c = f6.l();
            this.f6243d = f6.j();
            this.f6244e = f6.h();
            this.f6245f = f6.g();
            this.f6246g = f6.d();
            this.f6247h = f6.e();
            this.f6248i = f6.f();
            this.f6249j = f6.n();
            this.f6250k = f6.k();
            this.f6251l = f6.c();
            this.f6252m = (byte) 1;
        }
    }

    @Override // Z2.F
    public F.a c() {
        return this.f6239m;
    }

    @Override // Z2.F
    public String d() {
        return this.f6234h;
    }

    @Override // Z2.F
    public String e() {
        return this.f6235i;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        F.e eVar;
        F.d dVar;
        F.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F) {
            F f6 = (F) obj;
            if (this.f6228b.equals(f6.m()) && this.f6229c.equals(f6.i()) && this.f6230d == f6.l() && this.f6231e.equals(f6.j()) && ((str = this.f6232f) != null ? str.equals(f6.h()) : f6.h() == null) && ((str2 = this.f6233g) != null ? str2.equals(f6.g()) : f6.g() == null) && ((str3 = this.f6234h) != null ? str3.equals(f6.d()) : f6.d() == null) && this.f6235i.equals(f6.e()) && this.f6236j.equals(f6.f()) && ((eVar = this.f6237k) != null ? eVar.equals(f6.n()) : f6.n() == null) && ((dVar = this.f6238l) != null ? dVar.equals(f6.k()) : f6.k() == null) && ((aVar = this.f6239m) != null ? aVar.equals(f6.c()) : f6.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F
    public String f() {
        return this.f6236j;
    }

    @Override // Z2.F
    public String g() {
        return this.f6233g;
    }

    @Override // Z2.F
    public String h() {
        return this.f6232f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f6228b.hashCode() ^ 1000003) * 1000003) ^ this.f6229c.hashCode()) * 1000003) ^ this.f6230d) * 1000003) ^ this.f6231e.hashCode()) * 1000003;
        String str = this.f6232f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f6233g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f6234h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f6235i.hashCode()) * 1000003) ^ this.f6236j.hashCode()) * 1000003;
        F.e eVar = this.f6237k;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        F.d dVar = this.f6238l;
        int iHashCode6 = (iHashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        F.a aVar = this.f6239m;
        return iHashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // Z2.F
    public String i() {
        return this.f6229c;
    }

    @Override // Z2.F
    public String j() {
        return this.f6231e;
    }

    @Override // Z2.F
    public F.d k() {
        return this.f6238l;
    }

    @Override // Z2.F
    public int l() {
        return this.f6230d;
    }

    @Override // Z2.F
    public String m() {
        return this.f6228b;
    }

    @Override // Z2.F
    public F.e n() {
        return this.f6237k;
    }

    @Override // Z2.F
    protected F.b o() {
        return new C0131b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f6228b + ", gmpAppId=" + this.f6229c + ", platform=" + this.f6230d + ", installationUuid=" + this.f6231e + ", firebaseInstallationId=" + this.f6232f + ", firebaseAuthenticationToken=" + this.f6233g + ", appQualitySessionId=" + this.f6234h + ", buildVersion=" + this.f6235i + ", displayVersion=" + this.f6236j + ", session=" + this.f6237k + ", ndkPayload=" + this.f6238l + ", appExitInfo=" + this.f6239m + "}";
    }

    private C0480b(String str, String str2, int i6, String str3, String str4, String str5, String str6, String str7, String str8, F.e eVar, F.d dVar, F.a aVar) {
        this.f6228b = str;
        this.f6229c = str2;
        this.f6230d = i6;
        this.f6231e = str3;
        this.f6232f = str4;
        this.f6233g = str5;
        this.f6234h = str6;
        this.f6235i = str7;
        this.f6236j = str8;
        this.f6237k = eVar;
        this.f6238l = dVar;
        this.f6239m = aVar;
    }
}
