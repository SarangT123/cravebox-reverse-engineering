package D3;

import D3.d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends d {

    /* renamed from: b, reason: collision with root package name */
    private final String f376b;

    /* renamed from: c, reason: collision with root package name */
    private final String f377c;

    /* renamed from: d, reason: collision with root package name */
    private final String f378d;

    /* renamed from: e, reason: collision with root package name */
    private final String f379e;

    /* renamed from: f, reason: collision with root package name */
    private final long f380f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: D3.b$b, reason: collision with other inner class name */
    static final class C0015b extends d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f381a;

        /* renamed from: b, reason: collision with root package name */
        private String f382b;

        /* renamed from: c, reason: collision with root package name */
        private String f383c;

        /* renamed from: d, reason: collision with root package name */
        private String f384d;

        /* renamed from: e, reason: collision with root package name */
        private long f385e;

        /* renamed from: f, reason: collision with root package name */
        private byte f386f;

        C0015b() {
        }

        @Override // D3.d.a
        public d a() {
            if (this.f386f == 1 && this.f381a != null && this.f382b != null && this.f383c != null && this.f384d != null) {
                return new b(this.f381a, this.f382b, this.f383c, this.f384d, this.f385e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f381a == null) {
                sb.append(" rolloutId");
            }
            if (this.f382b == null) {
                sb.append(" variantId");
            }
            if (this.f383c == null) {
                sb.append(" parameterKey");
            }
            if (this.f384d == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f386f) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // D3.d.a
        public d.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f383c = str;
            return this;
        }

        @Override // D3.d.a
        public d.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f384d = str;
            return this;
        }

        @Override // D3.d.a
        public d.a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f381a = str;
            return this;
        }

        @Override // D3.d.a
        public d.a e(long j6) {
            this.f385e = j6;
            this.f386f = (byte) (this.f386f | 1);
            return this;
        }

        @Override // D3.d.a
        public d.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f382b = str;
            return this;
        }
    }

    @Override // D3.d
    public String b() {
        return this.f378d;
    }

    @Override // D3.d
    public String c() {
        return this.f379e;
    }

    @Override // D3.d
    public String d() {
        return this.f376b;
    }

    @Override // D3.d
    public long e() {
        return this.f380f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f376b.equals(dVar.d()) && this.f377c.equals(dVar.f()) && this.f378d.equals(dVar.b()) && this.f379e.equals(dVar.c()) && this.f380f == dVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // D3.d
    public String f() {
        return this.f377c;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f376b.hashCode() ^ 1000003) * 1000003) ^ this.f377c.hashCode()) * 1000003) ^ this.f378d.hashCode()) * 1000003) ^ this.f379e.hashCode()) * 1000003;
        long j6 = this.f380f;
        return iHashCode ^ ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.f376b + ", variantId=" + this.f377c + ", parameterKey=" + this.f378d + ", parameterValue=" + this.f379e + ", templateVersion=" + this.f380f + "}";
    }

    private b(String str, String str2, String str3, String str4, long j6) {
        this.f376b = str;
        this.f377c = str2;
        this.f378d = str3;
        this.f379e = str4;
        this.f380f = j6;
    }
}
