package Z2;

import Z2.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class t extends F.e.d.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f6429a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6430b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6431c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f6432d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.c.AbstractC0126a {

        /* renamed from: a, reason: collision with root package name */
        private String f6433a;

        /* renamed from: b, reason: collision with root package name */
        private int f6434b;

        /* renamed from: c, reason: collision with root package name */
        private int f6435c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6436d;

        /* renamed from: e, reason: collision with root package name */
        private byte f6437e;

        b() {
        }

        @Override // Z2.F.e.d.a.c.AbstractC0126a
        public F.e.d.a.c a() {
            String str;
            if (this.f6437e == 7 && (str = this.f6433a) != null) {
                return new t(str, this.f6434b, this.f6435c, this.f6436d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6433a == null) {
                sb.append(" processName");
            }
            if ((this.f6437e & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.f6437e & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.f6437e & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.c.AbstractC0126a
        public F.e.d.a.c.AbstractC0126a b(boolean z6) {
            this.f6436d = z6;
            this.f6437e = (byte) (this.f6437e | 4);
            return this;
        }

        @Override // Z2.F.e.d.a.c.AbstractC0126a
        public F.e.d.a.c.AbstractC0126a c(int i6) {
            this.f6435c = i6;
            this.f6437e = (byte) (this.f6437e | 2);
            return this;
        }

        @Override // Z2.F.e.d.a.c.AbstractC0126a
        public F.e.d.a.c.AbstractC0126a d(int i6) {
            this.f6434b = i6;
            this.f6437e = (byte) (this.f6437e | 1);
            return this;
        }

        @Override // Z2.F.e.d.a.c.AbstractC0126a
        public F.e.d.a.c.AbstractC0126a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f6433a = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.c
    public int b() {
        return this.f6431c;
    }

    @Override // Z2.F.e.d.a.c
    public int c() {
        return this.f6430b;
    }

    @Override // Z2.F.e.d.a.c
    public String d() {
        return this.f6429a;
    }

    @Override // Z2.F.e.d.a.c
    public boolean e() {
        return this.f6432d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.c) {
            F.e.d.a.c cVar = (F.e.d.a.c) obj;
            if (this.f6429a.equals(cVar.d()) && this.f6430b == cVar.c() && this.f6431c == cVar.b() && this.f6432d == cVar.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f6429a.hashCode() ^ 1000003) * 1000003) ^ this.f6430b) * 1000003) ^ this.f6431c) * 1000003) ^ (this.f6432d ? 1231 : 1237);
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f6429a + ", pid=" + this.f6430b + ", importance=" + this.f6431c + ", defaultProcess=" + this.f6432d + "}";
    }

    private t(String str, int i6, int i7, boolean z6) {
        this.f6429a = str;
        this.f6430b = i6;
        this.f6431c = i7;
        this.f6432d = z6;
    }
}
