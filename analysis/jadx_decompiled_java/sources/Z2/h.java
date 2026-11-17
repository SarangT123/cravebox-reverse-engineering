package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class h extends F.e {

    /* renamed from: a, reason: collision with root package name */
    private final String f6290a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6291b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6292c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6293d;

    /* renamed from: e, reason: collision with root package name */
    private final Long f6294e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f6295f;

    /* renamed from: g, reason: collision with root package name */
    private final F.e.a f6296g;

    /* renamed from: h, reason: collision with root package name */
    private final F.e.f f6297h;

    /* renamed from: i, reason: collision with root package name */
    private final F.e.AbstractC0129e f6298i;

    /* renamed from: j, reason: collision with root package name */
    private final F.e.c f6299j;

    /* renamed from: k, reason: collision with root package name */
    private final List f6300k;

    /* renamed from: l, reason: collision with root package name */
    private final int f6301l;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.b {

        /* renamed from: a, reason: collision with root package name */
        private String f6302a;

        /* renamed from: b, reason: collision with root package name */
        private String f6303b;

        /* renamed from: c, reason: collision with root package name */
        private String f6304c;

        /* renamed from: d, reason: collision with root package name */
        private long f6305d;

        /* renamed from: e, reason: collision with root package name */
        private Long f6306e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f6307f;

        /* renamed from: g, reason: collision with root package name */
        private F.e.a f6308g;

        /* renamed from: h, reason: collision with root package name */
        private F.e.f f6309h;

        /* renamed from: i, reason: collision with root package name */
        private F.e.AbstractC0129e f6310i;

        /* renamed from: j, reason: collision with root package name */
        private F.e.c f6311j;

        /* renamed from: k, reason: collision with root package name */
        private List f6312k;

        /* renamed from: l, reason: collision with root package name */
        private int f6313l;

        /* renamed from: m, reason: collision with root package name */
        private byte f6314m;

        @Override // Z2.F.e.b
        public F.e a() {
            String str;
            String str2;
            F.e.a aVar;
            if (this.f6314m == 7 && (str = this.f6302a) != null && (str2 = this.f6303b) != null && (aVar = this.f6308g) != null) {
                return new h(str, str2, this.f6304c, this.f6305d, this.f6306e, this.f6307f, aVar, this.f6309h, this.f6310i, this.f6311j, this.f6312k, this.f6313l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6302a == null) {
                sb.append(" generator");
            }
            if (this.f6303b == null) {
                sb.append(" identifier");
            }
            if ((this.f6314m & 1) == 0) {
                sb.append(" startedAt");
            }
            if ((this.f6314m & 2) == 0) {
                sb.append(" crashed");
            }
            if (this.f6308g == null) {
                sb.append(" app");
            }
            if ((this.f6314m & 4) == 0) {
                sb.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.b
        public F.e.b b(F.e.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.f6308g = aVar;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b c(String str) {
            this.f6304c = str;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b d(boolean z6) {
            this.f6307f = z6;
            this.f6314m = (byte) (this.f6314m | 2);
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b e(F.e.c cVar) {
            this.f6311j = cVar;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b f(Long l6) {
            this.f6306e = l6;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b g(List list) {
            this.f6312k = list;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b h(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f6302a = str;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b i(int i6) {
            this.f6313l = i6;
            this.f6314m = (byte) (this.f6314m | 4);
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b j(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f6303b = str;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b l(F.e.AbstractC0129e abstractC0129e) {
            this.f6310i = abstractC0129e;
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b m(long j6) {
            this.f6305d = j6;
            this.f6314m = (byte) (this.f6314m | 1);
            return this;
        }

        @Override // Z2.F.e.b
        public F.e.b n(F.e.f fVar) {
            this.f6309h = fVar;
            return this;
        }

        b() {
        }

        private b(F.e eVar) {
            this.f6302a = eVar.g();
            this.f6303b = eVar.i();
            this.f6304c = eVar.c();
            this.f6305d = eVar.l();
            this.f6306e = eVar.e();
            this.f6307f = eVar.n();
            this.f6308g = eVar.b();
            this.f6309h = eVar.m();
            this.f6310i = eVar.k();
            this.f6311j = eVar.d();
            this.f6312k = eVar.f();
            this.f6313l = eVar.h();
            this.f6314m = (byte) 7;
        }
    }

    @Override // Z2.F.e
    public F.e.a b() {
        return this.f6296g;
    }

    @Override // Z2.F.e
    public String c() {
        return this.f6292c;
    }

    @Override // Z2.F.e
    public F.e.c d() {
        return this.f6299j;
    }

    @Override // Z2.F.e
    public Long e() {
        return this.f6294e;
    }

    public boolean equals(Object obj) {
        String str;
        Long l6;
        F.e.f fVar;
        F.e.AbstractC0129e abstractC0129e;
        F.e.c cVar;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e) {
            F.e eVar = (F.e) obj;
            if (this.f6290a.equals(eVar.g()) && this.f6291b.equals(eVar.i()) && ((str = this.f6292c) != null ? str.equals(eVar.c()) : eVar.c() == null) && this.f6293d == eVar.l() && ((l6 = this.f6294e) != null ? l6.equals(eVar.e()) : eVar.e() == null) && this.f6295f == eVar.n() && this.f6296g.equals(eVar.b()) && ((fVar = this.f6297h) != null ? fVar.equals(eVar.m()) : eVar.m() == null) && ((abstractC0129e = this.f6298i) != null ? abstractC0129e.equals(eVar.k()) : eVar.k() == null) && ((cVar = this.f6299j) != null ? cVar.equals(eVar.d()) : eVar.d() == null) && ((list = this.f6300k) != null ? list.equals(eVar.f()) : eVar.f() == null) && this.f6301l == eVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.e
    public List f() {
        return this.f6300k;
    }

    @Override // Z2.F.e
    public String g() {
        return this.f6290a;
    }

    @Override // Z2.F.e
    public int h() {
        return this.f6301l;
    }

    public int hashCode() {
        int iHashCode = (((this.f6290a.hashCode() ^ 1000003) * 1000003) ^ this.f6291b.hashCode()) * 1000003;
        String str = this.f6292c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j6 = this.f6293d;
        int i6 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        Long l6 = this.f6294e;
        int iHashCode3 = (((((i6 ^ (l6 == null ? 0 : l6.hashCode())) * 1000003) ^ (this.f6295f ? 1231 : 1237)) * 1000003) ^ this.f6296g.hashCode()) * 1000003;
        F.e.f fVar = this.f6297h;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        F.e.AbstractC0129e abstractC0129e = this.f6298i;
        int iHashCode5 = (iHashCode4 ^ (abstractC0129e == null ? 0 : abstractC0129e.hashCode())) * 1000003;
        F.e.c cVar = this.f6299j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List list = this.f6300k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f6301l;
    }

    @Override // Z2.F.e
    public String i() {
        return this.f6291b;
    }

    @Override // Z2.F.e
    public F.e.AbstractC0129e k() {
        return this.f6298i;
    }

    @Override // Z2.F.e
    public long l() {
        return this.f6293d;
    }

    @Override // Z2.F.e
    public F.e.f m() {
        return this.f6297h;
    }

    @Override // Z2.F.e
    public boolean n() {
        return this.f6295f;
    }

    @Override // Z2.F.e
    public F.e.b o() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f6290a + ", identifier=" + this.f6291b + ", appQualitySessionId=" + this.f6292c + ", startedAt=" + this.f6293d + ", endedAt=" + this.f6294e + ", crashed=" + this.f6295f + ", app=" + this.f6296g + ", user=" + this.f6297h + ", os=" + this.f6298i + ", device=" + this.f6299j + ", events=" + this.f6300k + ", generatorType=" + this.f6301l + "}";
    }

    private h(String str, String str2, String str3, long j6, Long l6, boolean z6, F.e.a aVar, F.e.f fVar, F.e.AbstractC0129e abstractC0129e, F.e.c cVar, List list, int i6) {
        this.f6290a = str;
        this.f6291b = str2;
        this.f6292c = str3;
        this.f6293d = j6;
        this.f6294e = l6;
        this.f6295f = z6;
        this.f6296g = aVar;
        this.f6297h = fVar;
        this.f6298i = abstractC0129e;
        this.f6299j = cVar;
        this.f6300k = list;
        this.f6301l = i6;
    }
}
