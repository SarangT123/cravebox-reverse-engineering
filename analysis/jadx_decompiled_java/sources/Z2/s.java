package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class s extends F.e.d.a.b.AbstractC0122e.AbstractC0124b {

    /* renamed from: a, reason: collision with root package name */
    private final long f6418a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6419b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6420c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6421d;

    /* renamed from: e, reason: collision with root package name */
    private final int f6422e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a {

        /* renamed from: a, reason: collision with root package name */
        private long f6423a;

        /* renamed from: b, reason: collision with root package name */
        private String f6424b;

        /* renamed from: c, reason: collision with root package name */
        private String f6425c;

        /* renamed from: d, reason: collision with root package name */
        private long f6426d;

        /* renamed from: e, reason: collision with root package name */
        private int f6427e;

        /* renamed from: f, reason: collision with root package name */
        private byte f6428f;

        b() {
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a
        public F.e.d.a.b.AbstractC0122e.AbstractC0124b a() {
            String str;
            if (this.f6428f == 7 && (str = this.f6424b) != null) {
                return new s(this.f6423a, str, this.f6425c, this.f6426d, this.f6427e);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f6428f & 1) == 0) {
                sb.append(" pc");
            }
            if (this.f6424b == null) {
                sb.append(" symbol");
            }
            if ((this.f6428f & 2) == 0) {
                sb.append(" offset");
            }
            if ((this.f6428f & 4) == 0) {
                sb.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a
        public F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a b(String str) {
            this.f6425c = str;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a
        public F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a c(int i6) {
            this.f6427e = i6;
            this.f6428f = (byte) (this.f6428f | 4);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a
        public F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a d(long j6) {
            this.f6426d = j6;
            this.f6428f = (byte) (this.f6428f | 2);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a
        public F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a e(long j6) {
            this.f6423a = j6;
            this.f6428f = (byte) (this.f6428f | 1);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a
        public F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f6424b = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b
    public String b() {
        return this.f6420c;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b
    public int c() {
        return this.f6422e;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b
    public long d() {
        return this.f6421d;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b
    public long e() {
        return this.f6418a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.b.AbstractC0122e.AbstractC0124b) {
            F.e.d.a.b.AbstractC0122e.AbstractC0124b abstractC0124b = (F.e.d.a.b.AbstractC0122e.AbstractC0124b) obj;
            if (this.f6418a == abstractC0124b.e() && this.f6419b.equals(abstractC0124b.f()) && ((str = this.f6420c) != null ? str.equals(abstractC0124b.b()) : abstractC0124b.b() == null) && this.f6421d == abstractC0124b.d() && this.f6422e == abstractC0124b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0124b
    public String f() {
        return this.f6419b;
    }

    public int hashCode() {
        long j6 = this.f6418a;
        int iHashCode = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f6419b.hashCode()) * 1000003;
        String str = this.f6420c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j7 = this.f6421d;
        return ((iHashCode2 ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003) ^ this.f6422e;
    }

    public String toString() {
        return "Frame{pc=" + this.f6418a + ", symbol=" + this.f6419b + ", file=" + this.f6420c + ", offset=" + this.f6421d + ", importance=" + this.f6422e + "}";
    }

    private s(long j6, String str, String str2, long j7, int i6) {
        this.f6418a = j6;
        this.f6419b = str;
        this.f6420c = str2;
        this.f6421d = j7;
        this.f6422e = i6;
    }
}
