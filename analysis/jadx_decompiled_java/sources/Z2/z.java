package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class z extends F.e.AbstractC0129e {

    /* renamed from: a, reason: collision with root package name */
    private final int f6468a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6469b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6470c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f6471d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.AbstractC0129e.a {

        /* renamed from: a, reason: collision with root package name */
        private int f6472a;

        /* renamed from: b, reason: collision with root package name */
        private String f6473b;

        /* renamed from: c, reason: collision with root package name */
        private String f6474c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6475d;

        /* renamed from: e, reason: collision with root package name */
        private byte f6476e;

        b() {
        }

        @Override // Z2.F.e.AbstractC0129e.a
        public F.e.AbstractC0129e a() {
            String str;
            String str2;
            if (this.f6476e == 3 && (str = this.f6473b) != null && (str2 = this.f6474c) != null) {
                return new z(this.f6472a, str, str2, this.f6475d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f6476e & 1) == 0) {
                sb.append(" platform");
            }
            if (this.f6473b == null) {
                sb.append(" version");
            }
            if (this.f6474c == null) {
                sb.append(" buildVersion");
            }
            if ((this.f6476e & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.AbstractC0129e.a
        public F.e.AbstractC0129e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f6474c = str;
            return this;
        }

        @Override // Z2.F.e.AbstractC0129e.a
        public F.e.AbstractC0129e.a c(boolean z6) {
            this.f6475d = z6;
            this.f6476e = (byte) (this.f6476e | 2);
            return this;
        }

        @Override // Z2.F.e.AbstractC0129e.a
        public F.e.AbstractC0129e.a d(int i6) {
            this.f6472a = i6;
            this.f6476e = (byte) (this.f6476e | 1);
            return this;
        }

        @Override // Z2.F.e.AbstractC0129e.a
        public F.e.AbstractC0129e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f6473b = str;
            return this;
        }
    }

    @Override // Z2.F.e.AbstractC0129e
    public String b() {
        return this.f6470c;
    }

    @Override // Z2.F.e.AbstractC0129e
    public int c() {
        return this.f6468a;
    }

    @Override // Z2.F.e.AbstractC0129e
    public String d() {
        return this.f6469b;
    }

    @Override // Z2.F.e.AbstractC0129e
    public boolean e() {
        return this.f6471d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.AbstractC0129e) {
            F.e.AbstractC0129e abstractC0129e = (F.e.AbstractC0129e) obj;
            if (this.f6468a == abstractC0129e.c() && this.f6469b.equals(abstractC0129e.d()) && this.f6470c.equals(abstractC0129e.b()) && this.f6471d == abstractC0129e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f6468a ^ 1000003) * 1000003) ^ this.f6469b.hashCode()) * 1000003) ^ this.f6470c.hashCode()) * 1000003) ^ (this.f6471d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f6468a + ", version=" + this.f6469b + ", buildVersion=" + this.f6470c + ", jailbroken=" + this.f6471d + "}";
    }

    private z(int i6, String str, String str2, boolean z6) {
        this.f6468a = i6;
        this.f6469b = str;
        this.f6470c = str2;
        this.f6471d = z6;
    }
}
