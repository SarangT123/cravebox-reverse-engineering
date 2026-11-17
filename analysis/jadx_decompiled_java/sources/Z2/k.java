package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class k extends F.e.c {

    /* renamed from: a, reason: collision with root package name */
    private final int f6327a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6328b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6329c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6330d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6331e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f6332f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6333g;

    /* renamed from: h, reason: collision with root package name */
    private final String f6334h;

    /* renamed from: i, reason: collision with root package name */
    private final String f6335i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.c.a {

        /* renamed from: a, reason: collision with root package name */
        private int f6336a;

        /* renamed from: b, reason: collision with root package name */
        private String f6337b;

        /* renamed from: c, reason: collision with root package name */
        private int f6338c;

        /* renamed from: d, reason: collision with root package name */
        private long f6339d;

        /* renamed from: e, reason: collision with root package name */
        private long f6340e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f6341f;

        /* renamed from: g, reason: collision with root package name */
        private int f6342g;

        /* renamed from: h, reason: collision with root package name */
        private String f6343h;

        /* renamed from: i, reason: collision with root package name */
        private String f6344i;

        /* renamed from: j, reason: collision with root package name */
        private byte f6345j;

        b() {
        }

        @Override // Z2.F.e.c.a
        public F.e.c a() {
            String str;
            String str2;
            String str3;
            if (this.f6345j == 63 && (str = this.f6337b) != null && (str2 = this.f6343h) != null && (str3 = this.f6344i) != null) {
                return new k(this.f6336a, str, this.f6338c, this.f6339d, this.f6340e, this.f6341f, this.f6342g, str2, str3);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f6345j & 1) == 0) {
                sb.append(" arch");
            }
            if (this.f6337b == null) {
                sb.append(" model");
            }
            if ((this.f6345j & 2) == 0) {
                sb.append(" cores");
            }
            if ((this.f6345j & 4) == 0) {
                sb.append(" ram");
            }
            if ((this.f6345j & 8) == 0) {
                sb.append(" diskSpace");
            }
            if ((this.f6345j & 16) == 0) {
                sb.append(" simulator");
            }
            if ((this.f6345j & 32) == 0) {
                sb.append(" state");
            }
            if (this.f6343h == null) {
                sb.append(" manufacturer");
            }
            if (this.f6344i == null) {
                sb.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a b(int i6) {
            this.f6336a = i6;
            this.f6345j = (byte) (this.f6345j | 1);
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a c(int i6) {
            this.f6338c = i6;
            this.f6345j = (byte) (this.f6345j | 2);
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a d(long j6) {
            this.f6340e = j6;
            this.f6345j = (byte) (this.f6345j | 8);
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.f6343h = str;
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.f6337b = str;
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a g(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.f6344i = str;
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a h(long j6) {
            this.f6339d = j6;
            this.f6345j = (byte) (this.f6345j | 4);
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a i(boolean z6) {
            this.f6341f = z6;
            this.f6345j = (byte) (this.f6345j | 16);
            return this;
        }

        @Override // Z2.F.e.c.a
        public F.e.c.a j(int i6) {
            this.f6342g = i6;
            this.f6345j = (byte) (this.f6345j | 32);
            return this;
        }
    }

    @Override // Z2.F.e.c
    public int b() {
        return this.f6327a;
    }

    @Override // Z2.F.e.c
    public int c() {
        return this.f6329c;
    }

    @Override // Z2.F.e.c
    public long d() {
        return this.f6331e;
    }

    @Override // Z2.F.e.c
    public String e() {
        return this.f6334h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.c) {
            F.e.c cVar = (F.e.c) obj;
            if (this.f6327a == cVar.b() && this.f6328b.equals(cVar.f()) && this.f6329c == cVar.c() && this.f6330d == cVar.h() && this.f6331e == cVar.d() && this.f6332f == cVar.j() && this.f6333g == cVar.i() && this.f6334h.equals(cVar.e()) && this.f6335i.equals(cVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.e.c
    public String f() {
        return this.f6328b;
    }

    @Override // Z2.F.e.c
    public String g() {
        return this.f6335i;
    }

    @Override // Z2.F.e.c
    public long h() {
        return this.f6330d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f6327a ^ 1000003) * 1000003) ^ this.f6328b.hashCode()) * 1000003) ^ this.f6329c) * 1000003;
        long j6 = this.f6330d;
        int i6 = (iHashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f6331e;
        return ((((((((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ (this.f6332f ? 1231 : 1237)) * 1000003) ^ this.f6333g) * 1000003) ^ this.f6334h.hashCode()) * 1000003) ^ this.f6335i.hashCode();
    }

    @Override // Z2.F.e.c
    public int i() {
        return this.f6333g;
    }

    @Override // Z2.F.e.c
    public boolean j() {
        return this.f6332f;
    }

    public String toString() {
        return "Device{arch=" + this.f6327a + ", model=" + this.f6328b + ", cores=" + this.f6329c + ", ram=" + this.f6330d + ", diskSpace=" + this.f6331e + ", simulator=" + this.f6332f + ", state=" + this.f6333g + ", manufacturer=" + this.f6334h + ", modelClass=" + this.f6335i + "}";
    }

    private k(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
        this.f6327a = i6;
        this.f6328b = str;
        this.f6329c = i7;
        this.f6330d = j6;
        this.f6331e = j7;
        this.f6332f = z6;
        this.f6333g = i8;
        this.f6334h = str2;
        this.f6335i = str3;
    }
}
