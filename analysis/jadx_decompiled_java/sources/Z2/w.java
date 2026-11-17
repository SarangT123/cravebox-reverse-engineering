package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class w extends F.e.d.AbstractC0128e {

    /* renamed from: a, reason: collision with root package name */
    private final F.e.d.AbstractC0128e.b f6453a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6454b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6455c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6456d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.AbstractC0128e.a {

        /* renamed from: a, reason: collision with root package name */
        private F.e.d.AbstractC0128e.b f6457a;

        /* renamed from: b, reason: collision with root package name */
        private String f6458b;

        /* renamed from: c, reason: collision with root package name */
        private String f6459c;

        /* renamed from: d, reason: collision with root package name */
        private long f6460d;

        /* renamed from: e, reason: collision with root package name */
        private byte f6461e;

        b() {
        }

        @Override // Z2.F.e.d.AbstractC0128e.a
        public F.e.d.AbstractC0128e a() {
            F.e.d.AbstractC0128e.b bVar;
            String str;
            String str2;
            if (this.f6461e == 1 && (bVar = this.f6457a) != null && (str = this.f6458b) != null && (str2 = this.f6459c) != null) {
                return new w(bVar, str, str2, this.f6460d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6457a == null) {
                sb.append(" rolloutVariant");
            }
            if (this.f6458b == null) {
                sb.append(" parameterKey");
            }
            if (this.f6459c == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f6461e) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.AbstractC0128e.a
        public F.e.d.AbstractC0128e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f6458b = str;
            return this;
        }

        @Override // Z2.F.e.d.AbstractC0128e.a
        public F.e.d.AbstractC0128e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f6459c = str;
            return this;
        }

        @Override // Z2.F.e.d.AbstractC0128e.a
        public F.e.d.AbstractC0128e.a d(F.e.d.AbstractC0128e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f6457a = bVar;
            return this;
        }

        @Override // Z2.F.e.d.AbstractC0128e.a
        public F.e.d.AbstractC0128e.a e(long j6) {
            this.f6460d = j6;
            this.f6461e = (byte) (this.f6461e | 1);
            return this;
        }
    }

    @Override // Z2.F.e.d.AbstractC0128e
    public String b() {
        return this.f6454b;
    }

    @Override // Z2.F.e.d.AbstractC0128e
    public String c() {
        return this.f6455c;
    }

    @Override // Z2.F.e.d.AbstractC0128e
    public F.e.d.AbstractC0128e.b d() {
        return this.f6453a;
    }

    @Override // Z2.F.e.d.AbstractC0128e
    public long e() {
        return this.f6456d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.AbstractC0128e) {
            F.e.d.AbstractC0128e abstractC0128e = (F.e.d.AbstractC0128e) obj;
            if (this.f6453a.equals(abstractC0128e.d()) && this.f6454b.equals(abstractC0128e.b()) && this.f6455c.equals(abstractC0128e.c()) && this.f6456d == abstractC0128e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.f6453a.hashCode() ^ 1000003) * 1000003) ^ this.f6454b.hashCode()) * 1000003) ^ this.f6455c.hashCode()) * 1000003;
        long j6 = this.f6456d;
        return iHashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f6453a + ", parameterKey=" + this.f6454b + ", parameterValue=" + this.f6455c + ", templateVersion=" + this.f6456d + "}";
    }

    private w(F.e.d.AbstractC0128e.b bVar, String str, String str2, long j6) {
        this.f6453a = bVar;
        this.f6454b = str;
        this.f6455c = str2;
        this.f6456d = j6;
    }
}
