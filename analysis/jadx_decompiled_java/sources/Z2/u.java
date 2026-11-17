package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class u extends F.e.d.c {

    /* renamed from: a, reason: collision with root package name */
    private final Double f6438a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6439b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6440c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6441d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6442e;

    /* renamed from: f, reason: collision with root package name */
    private final long f6443f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.c.a {

        /* renamed from: a, reason: collision with root package name */
        private Double f6444a;

        /* renamed from: b, reason: collision with root package name */
        private int f6445b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6446c;

        /* renamed from: d, reason: collision with root package name */
        private int f6447d;

        /* renamed from: e, reason: collision with root package name */
        private long f6448e;

        /* renamed from: f, reason: collision with root package name */
        private long f6449f;

        /* renamed from: g, reason: collision with root package name */
        private byte f6450g;

        b() {
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c a() {
            if (this.f6450g == 31) {
                return new u(this.f6444a, this.f6445b, this.f6446c, this.f6447d, this.f6448e, this.f6449f);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f6450g & 1) == 0) {
                sb.append(" batteryVelocity");
            }
            if ((this.f6450g & 2) == 0) {
                sb.append(" proximityOn");
            }
            if ((this.f6450g & 4) == 0) {
                sb.append(" orientation");
            }
            if ((this.f6450g & 8) == 0) {
                sb.append(" ramUsed");
            }
            if ((this.f6450g & 16) == 0) {
                sb.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c.a b(Double d6) {
            this.f6444a = d6;
            return this;
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c.a c(int i6) {
            this.f6445b = i6;
            this.f6450g = (byte) (this.f6450g | 1);
            return this;
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c.a d(long j6) {
            this.f6449f = j6;
            this.f6450g = (byte) (this.f6450g | 16);
            return this;
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c.a e(int i6) {
            this.f6447d = i6;
            this.f6450g = (byte) (this.f6450g | 4);
            return this;
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c.a f(boolean z6) {
            this.f6446c = z6;
            this.f6450g = (byte) (this.f6450g | 2);
            return this;
        }

        @Override // Z2.F.e.d.c.a
        public F.e.d.c.a g(long j6) {
            this.f6448e = j6;
            this.f6450g = (byte) (this.f6450g | 8);
            return this;
        }
    }

    @Override // Z2.F.e.d.c
    public Double b() {
        return this.f6438a;
    }

    @Override // Z2.F.e.d.c
    public int c() {
        return this.f6439b;
    }

    @Override // Z2.F.e.d.c
    public long d() {
        return this.f6443f;
    }

    @Override // Z2.F.e.d.c
    public int e() {
        return this.f6441d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.c) {
            F.e.d.c cVar = (F.e.d.c) obj;
            Double d6 = this.f6438a;
            if (d6 != null ? d6.equals(cVar.b()) : cVar.b() == null) {
                if (this.f6439b == cVar.c() && this.f6440c == cVar.g() && this.f6441d == cVar.e() && this.f6442e == cVar.f() && this.f6443f == cVar.d()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Z2.F.e.d.c
    public long f() {
        return this.f6442e;
    }

    @Override // Z2.F.e.d.c
    public boolean g() {
        return this.f6440c;
    }

    public int hashCode() {
        Double d6 = this.f6438a;
        int iHashCode = ((((((((d6 == null ? 0 : d6.hashCode()) ^ 1000003) * 1000003) ^ this.f6439b) * 1000003) ^ (this.f6440c ? 1231 : 1237)) * 1000003) ^ this.f6441d) * 1000003;
        long j6 = this.f6442e;
        long j7 = this.f6443f;
        return ((iHashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "Device{batteryLevel=" + this.f6438a + ", batteryVelocity=" + this.f6439b + ", proximityOn=" + this.f6440c + ", orientation=" + this.f6441d + ", ramUsed=" + this.f6442e + ", diskUsed=" + this.f6443f + "}";
    }

    private u(Double d6, int i6, boolean z6, int i7, long j6, long j7) {
        this.f6438a = d6;
        this.f6439b = i6;
        this.f6440c = z6;
        this.f6441d = i7;
        this.f6442e = j6;
        this.f6443f = j7;
    }
}
