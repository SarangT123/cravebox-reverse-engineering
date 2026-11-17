package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class r extends F.e.d.a.b.AbstractC0122e {

    /* renamed from: a, reason: collision with root package name */
    private final String f6411a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6412b;

    /* renamed from: c, reason: collision with root package name */
    private final List f6413c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.b.AbstractC0122e.AbstractC0123a {

        /* renamed from: a, reason: collision with root package name */
        private String f6414a;

        /* renamed from: b, reason: collision with root package name */
        private int f6415b;

        /* renamed from: c, reason: collision with root package name */
        private List f6416c;

        /* renamed from: d, reason: collision with root package name */
        private byte f6417d;

        b() {
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0123a
        public F.e.d.a.b.AbstractC0122e a() {
            String str;
            List list;
            if (this.f6417d == 1 && (str = this.f6414a) != null && (list = this.f6416c) != null) {
                return new r(str, this.f6415b, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6414a == null) {
                sb.append(" name");
            }
            if ((1 & this.f6417d) == 0) {
                sb.append(" importance");
            }
            if (this.f6416c == null) {
                sb.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0123a
        public F.e.d.a.b.AbstractC0122e.AbstractC0123a b(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f6416c = list;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0123a
        public F.e.d.a.b.AbstractC0122e.AbstractC0123a c(int i6) {
            this.f6415b = i6;
            this.f6417d = (byte) (this.f6417d | 1);
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0122e.AbstractC0123a
        public F.e.d.a.b.AbstractC0122e.AbstractC0123a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f6414a = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e
    public List b() {
        return this.f6413c;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e
    public int c() {
        return this.f6412b;
    }

    @Override // Z2.F.e.d.a.b.AbstractC0122e
    public String d() {
        return this.f6411a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.b.AbstractC0122e) {
            F.e.d.a.b.AbstractC0122e abstractC0122e = (F.e.d.a.b.AbstractC0122e) obj;
            if (this.f6411a.equals(abstractC0122e.d()) && this.f6412b == abstractC0122e.c() && this.f6413c.equals(abstractC0122e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6411a.hashCode() ^ 1000003) * 1000003) ^ this.f6412b) * 1000003) ^ this.f6413c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f6411a + ", importance=" + this.f6412b + ", frames=" + this.f6413c + "}";
    }

    private r(String str, int i6, List list) {
        this.f6411a = str;
        this.f6412b = i6;
        this.f6413c = list;
    }
}
