package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class o extends F.e.d.a.b.AbstractC0116a {

    /* renamed from: a, reason: collision with root package name */
    private final long f6384a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6385b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6386c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6387d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.b.AbstractC0116a.AbstractC0117a {

        /* renamed from: a, reason: collision with root package name */
        private long f6388a;

        /* renamed from: b, reason: collision with root package name */
        private long f6389b;

        /* renamed from: c, reason: collision with root package name */
        private String f6390c;

        /* renamed from: d, reason: collision with root package name */
        private String f6391d;

        /* renamed from: e, reason: collision with root package name */
        private byte f6392e;

        b() {
        }

        @Override // Z2.F.e.d.a.b.AbstractC0116a.AbstractC0117a
        public F.e.d.a.b.AbstractC0116a a() {
            String str;
            if (this.f6392e == 3 && (str = this.f6390c) != null) {
                return new o(this.f6388a, this.f6389b, str, this.f6391d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f6392e & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.f6392e & 2) == 0) {
                sb.append(" size");
            }
            if (this.f6390c == null) {
                sb.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.b.AbstractC0116a.AbstractC0117a
        public F.e.d.a.b.AbstractC0116a.AbstractC0117a b(long j6) {
            this.f6388a = j6;
            this.f6392e = (byte) (this.f6392e | 1);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0116a.AbstractC0117a
        public F.e.d.a.b.AbstractC0116a.AbstractC0117a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f6390c = str;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0116a.AbstractC0117a
        public F.e.d.a.b.AbstractC0116a.AbstractC0117a d(long j6) {
            this.f6389b = j6;
            this.f6392e = (byte) (this.f6392e | 2);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0116a.AbstractC0117a
        public F.e.d.a.b.AbstractC0116a.AbstractC0117a e(String str) {
            this.f6391d = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.b.AbstractC0116a
    public long b() {
        return this.f6384a;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0116a
    public String c() {
        return this.f6386c;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0116a
    public long d() {
        return this.f6385b;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0116a
    public String e() {
        return this.f6387d;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.b.AbstractC0116a) {
            F.e.d.a.b.AbstractC0116a abstractC0116a = (F.e.d.a.b.AbstractC0116a) obj;
            if (this.f6384a == abstractC0116a.b() && this.f6385b == abstractC0116a.d() && this.f6386c.equals(abstractC0116a.c()) && ((str = this.f6387d) != null ? str.equals(abstractC0116a.e()) : abstractC0116a.e() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f6384a;
        long j7 = this.f6385b;
        int iHashCode = (((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003) ^ this.f6386c.hashCode()) * 1000003;
        String str = this.f6387d;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f6384a + ", size=" + this.f6385b + ", name=" + this.f6386c + ", uuid=" + this.f6387d + "}";
    }

    private o(long j6, long j7, String str, String str2) {
        this.f6384a = j6;
        this.f6385b = j7;
        this.f6386c = str;
        this.f6387d = str2;
    }
}
