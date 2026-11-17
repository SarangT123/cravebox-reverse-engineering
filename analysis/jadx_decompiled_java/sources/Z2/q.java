package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class q extends F.e.d.a.b.AbstractC0120d {

    /* renamed from: a, reason: collision with root package name */
    private final String f6404a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6405b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6406c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.b.AbstractC0120d.AbstractC0121a {

        /* renamed from: a, reason: collision with root package name */
        private String f6407a;

        /* renamed from: b, reason: collision with root package name */
        private String f6408b;

        /* renamed from: c, reason: collision with root package name */
        private long f6409c;

        /* renamed from: d, reason: collision with root package name */
        private byte f6410d;

        b() {
        }

        @Override // Z2.F.e.d.a.b.AbstractC0120d.AbstractC0121a
        public F.e.d.a.b.AbstractC0120d a() {
            String str;
            String str2;
            if (this.f6410d == 1 && (str = this.f6407a) != null && (str2 = this.f6408b) != null) {
                return new q(str, str2, this.f6409c);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6407a == null) {
                sb.append(" name");
            }
            if (this.f6408b == null) {
                sb.append(" code");
            }
            if ((1 & this.f6410d) == 0) {
                sb.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.b.AbstractC0120d.AbstractC0121a
        public F.e.d.a.b.AbstractC0120d.AbstractC0121a b(long j6) {
            this.f6409c = j6;
            this.f6410d = (byte) (this.f6410d | 1);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0120d.AbstractC0121a
        public F.e.d.a.b.AbstractC0120d.AbstractC0121a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f6408b = str;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0120d.AbstractC0121a
        public F.e.d.a.b.AbstractC0120d.AbstractC0121a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f6407a = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.b.AbstractC0120d
    public long b() {
        return this.f6406c;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0120d
    public String c() {
        return this.f6405b;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0120d
    public String d() {
        return this.f6404a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.b.AbstractC0120d) {
            F.e.d.a.b.AbstractC0120d abstractC0120d = (F.e.d.a.b.AbstractC0120d) obj;
            if (this.f6404a.equals(abstractC0120d.d()) && this.f6405b.equals(abstractC0120d.c()) && this.f6406c == abstractC0120d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f6404a.hashCode() ^ 1000003) * 1000003) ^ this.f6405b.hashCode()) * 1000003;
        long j6 = this.f6406c;
        return iHashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f6404a + ", code=" + this.f6405b + ", address=" + this.f6406c + "}";
    }

    private q(String str, String str2, long j6) {
        this.f6404a = str;
        this.f6405b = str2;
        this.f6406c = j6;
    }
}
