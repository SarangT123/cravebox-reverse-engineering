package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0481c extends F.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f6253a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6254b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6255c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6256d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6257e;

    /* renamed from: f, reason: collision with root package name */
    private final long f6258f;

    /* renamed from: g, reason: collision with root package name */
    private final long f6259g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6260h;

    /* renamed from: i, reason: collision with root package name */
    private final List f6261i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z2.c$b */
    static final class b extends F.a.b {

        /* renamed from: a, reason: collision with root package name */
        private int f6262a;

        /* renamed from: b, reason: collision with root package name */
        private String f6263b;

        /* renamed from: c, reason: collision with root package name */
        private int f6264c;

        /* renamed from: d, reason: collision with root package name */
        private int f6265d;

        /* renamed from: e, reason: collision with root package name */
        private long f6266e;

        /* renamed from: f, reason: collision with root package name */
        private long f6267f;

        /* renamed from: g, reason: collision with root package name */
        private long f6268g;

        /* renamed from: h, reason: collision with root package name */
        private String f6269h;

        /* renamed from: i, reason: collision with root package name */
        private List f6270i;

        /* renamed from: j, reason: collision with root package name */
        private byte f6271j;

        b() {
        }

        @Override // Z2.F.a.b
        public F.a a() {
            String str;
            if (this.f6271j == 63 && (str = this.f6263b) != null) {
                return new C0481c(this.f6262a, str, this.f6264c, this.f6265d, this.f6266e, this.f6267f, this.f6268g, this.f6269h, this.f6270i);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f6271j & 1) == 0) {
                sb.append(" pid");
            }
            if (this.f6263b == null) {
                sb.append(" processName");
            }
            if ((this.f6271j & 2) == 0) {
                sb.append(" reasonCode");
            }
            if ((this.f6271j & 4) == 0) {
                sb.append(" importance");
            }
            if ((this.f6271j & 8) == 0) {
                sb.append(" pss");
            }
            if ((this.f6271j & 16) == 0) {
                sb.append(" rss");
            }
            if ((this.f6271j & 32) == 0) {
                sb.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.a.b
        public F.a.b b(List list) {
            this.f6270i = list;
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b c(int i6) {
            this.f6265d = i6;
            this.f6271j = (byte) (this.f6271j | 4);
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b d(int i6) {
            this.f6262a = i6;
            this.f6271j = (byte) (this.f6271j | 1);
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f6263b = str;
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b f(long j6) {
            this.f6266e = j6;
            this.f6271j = (byte) (this.f6271j | 8);
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b g(int i6) {
            this.f6264c = i6;
            this.f6271j = (byte) (this.f6271j | 2);
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b h(long j6) {
            this.f6267f = j6;
            this.f6271j = (byte) (this.f6271j | 16);
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b i(long j6) {
            this.f6268g = j6;
            this.f6271j = (byte) (this.f6271j | 32);
            return this;
        }

        @Override // Z2.F.a.b
        public F.a.b j(String str) {
            this.f6269h = str;
            return this;
        }
    }

    @Override // Z2.F.a
    public List b() {
        return this.f6261i;
    }

    @Override // Z2.F.a
    public int c() {
        return this.f6256d;
    }

    @Override // Z2.F.a
    public int d() {
        return this.f6253a;
    }

    @Override // Z2.F.a
    public String e() {
        return this.f6254b;
    }

    public boolean equals(Object obj) {
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.a) {
            F.a aVar = (F.a) obj;
            if (this.f6253a == aVar.d() && this.f6254b.equals(aVar.e()) && this.f6255c == aVar.g() && this.f6256d == aVar.c() && this.f6257e == aVar.f() && this.f6258f == aVar.h() && this.f6259g == aVar.i() && ((str = this.f6260h) != null ? str.equals(aVar.j()) : aVar.j() == null) && ((list = this.f6261i) != null ? list.equals(aVar.b()) : aVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.a
    public long f() {
        return this.f6257e;
    }

    @Override // Z2.F.a
    public int g() {
        return this.f6255c;
    }

    @Override // Z2.F.a
    public long h() {
        return this.f6258f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f6253a ^ 1000003) * 1000003) ^ this.f6254b.hashCode()) * 1000003) ^ this.f6255c) * 1000003) ^ this.f6256d) * 1000003;
        long j6 = this.f6257e;
        int i6 = (iHashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f6258f;
        int i7 = (i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        long j8 = this.f6259g;
        int i8 = (i7 ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003;
        String str = this.f6260h;
        int iHashCode2 = (i8 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f6261i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // Z2.F.a
    public long i() {
        return this.f6259g;
    }

    @Override // Z2.F.a
    public String j() {
        return this.f6260h;
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.f6253a + ", processName=" + this.f6254b + ", reasonCode=" + this.f6255c + ", importance=" + this.f6256d + ", pss=" + this.f6257e + ", rss=" + this.f6258f + ", timestamp=" + this.f6259g + ", traceFile=" + this.f6260h + ", buildIdMappingForArch=" + this.f6261i + "}";
    }

    private C0481c(int i6, String str, int i7, int i8, long j6, long j7, long j8, String str2, List list) {
        this.f6253a = i6;
        this.f6254b = str;
        this.f6255c = i7;
        this.f6256d = i8;
        this.f6257e = j6;
        this.f6258f = j7;
        this.f6259g = j8;
        this.f6260h = str2;
        this.f6261i = list;
    }
}
