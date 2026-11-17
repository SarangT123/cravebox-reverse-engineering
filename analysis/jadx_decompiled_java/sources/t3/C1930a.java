package t3;

import t3.AbstractC1933d;
import t3.C1932c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1930a extends AbstractC1933d {

    /* renamed from: b, reason: collision with root package name */
    private final String f17343b;

    /* renamed from: c, reason: collision with root package name */
    private final C1932c.a f17344c;

    /* renamed from: d, reason: collision with root package name */
    private final String f17345d;

    /* renamed from: e, reason: collision with root package name */
    private final String f17346e;

    /* renamed from: f, reason: collision with root package name */
    private final long f17347f;

    /* renamed from: g, reason: collision with root package name */
    private final long f17348g;

    /* renamed from: h, reason: collision with root package name */
    private final String f17349h;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: t3.a$b */
    static final class b extends AbstractC1933d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f17350a;

        /* renamed from: b, reason: collision with root package name */
        private C1932c.a f17351b;

        /* renamed from: c, reason: collision with root package name */
        private String f17352c;

        /* renamed from: d, reason: collision with root package name */
        private String f17353d;

        /* renamed from: e, reason: collision with root package name */
        private long f17354e;

        /* renamed from: f, reason: collision with root package name */
        private long f17355f;

        /* renamed from: g, reason: collision with root package name */
        private String f17356g;

        /* renamed from: h, reason: collision with root package name */
        private byte f17357h;

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d a() {
            if (this.f17357h == 3 && this.f17351b != null) {
                return new C1930a(this.f17350a, this.f17351b, this.f17352c, this.f17353d, this.f17354e, this.f17355f, this.f17356g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f17351b == null) {
                sb.append(" registrationStatus");
            }
            if ((this.f17357h & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((this.f17357h & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a b(String str) {
            this.f17352c = str;
            return this;
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a c(long j6) {
            this.f17354e = j6;
            this.f17357h = (byte) (this.f17357h | 1);
            return this;
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a d(String str) {
            this.f17350a = str;
            return this;
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a e(String str) {
            this.f17356g = str;
            return this;
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a f(String str) {
            this.f17353d = str;
            return this;
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a g(C1932c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f17351b = aVar;
            return this;
        }

        @Override // t3.AbstractC1933d.a
        public AbstractC1933d.a h(long j6) {
            this.f17355f = j6;
            this.f17357h = (byte) (this.f17357h | 2);
            return this;
        }

        b() {
        }

        private b(AbstractC1933d abstractC1933d) {
            this.f17350a = abstractC1933d.d();
            this.f17351b = abstractC1933d.g();
            this.f17352c = abstractC1933d.b();
            this.f17353d = abstractC1933d.f();
            this.f17354e = abstractC1933d.c();
            this.f17355f = abstractC1933d.h();
            this.f17356g = abstractC1933d.e();
            this.f17357h = (byte) 3;
        }
    }

    @Override // t3.AbstractC1933d
    public String b() {
        return this.f17345d;
    }

    @Override // t3.AbstractC1933d
    public long c() {
        return this.f17347f;
    }

    @Override // t3.AbstractC1933d
    public String d() {
        return this.f17343b;
    }

    @Override // t3.AbstractC1933d
    public String e() {
        return this.f17349h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1933d) {
            AbstractC1933d abstractC1933d = (AbstractC1933d) obj;
            String str4 = this.f17343b;
            if (str4 != null ? str4.equals(abstractC1933d.d()) : abstractC1933d.d() == null) {
                if (this.f17344c.equals(abstractC1933d.g()) && ((str = this.f17345d) != null ? str.equals(abstractC1933d.b()) : abstractC1933d.b() == null) && ((str2 = this.f17346e) != null ? str2.equals(abstractC1933d.f()) : abstractC1933d.f() == null) && this.f17347f == abstractC1933d.c() && this.f17348g == abstractC1933d.h() && ((str3 = this.f17349h) != null ? str3.equals(abstractC1933d.e()) : abstractC1933d.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // t3.AbstractC1933d
    public String f() {
        return this.f17346e;
    }

    @Override // t3.AbstractC1933d
    public C1932c.a g() {
        return this.f17344c;
    }

    @Override // t3.AbstractC1933d
    public long h() {
        return this.f17348g;
    }

    public int hashCode() {
        String str = this.f17343b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f17344c.hashCode()) * 1000003;
        String str2 = this.f17345d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f17346e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j6 = this.f17347f;
        int i6 = (iHashCode3 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f17348g;
        int i7 = (i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        String str4 = this.f17349h;
        return i7 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // t3.AbstractC1933d
    public AbstractC1933d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f17343b + ", registrationStatus=" + this.f17344c + ", authToken=" + this.f17345d + ", refreshToken=" + this.f17346e + ", expiresInSecs=" + this.f17347f + ", tokenCreationEpochInSecs=" + this.f17348g + ", fisError=" + this.f17349h + "}";
    }

    private C1930a(String str, C1932c.a aVar, String str2, String str3, long j6, long j7, String str4) {
        this.f17343b = str;
        this.f17344c = aVar;
        this.f17345d = str2;
        this.f17346e = str3;
        this.f17347f = j6;
        this.f17348g = j7;
        this.f17349h = str4;
    }
}
