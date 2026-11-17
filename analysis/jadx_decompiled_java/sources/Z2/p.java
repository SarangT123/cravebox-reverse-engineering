package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class p extends F.e.d.a.b.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f6393a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6394b;

    /* renamed from: c, reason: collision with root package name */
    private final List f6395c;

    /* renamed from: d, reason: collision with root package name */
    private final F.e.d.a.b.c f6396d;

    /* renamed from: e, reason: collision with root package name */
    private final int f6397e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.b.c.AbstractC0119a {

        /* renamed from: a, reason: collision with root package name */
        private String f6398a;

        /* renamed from: b, reason: collision with root package name */
        private String f6399b;

        /* renamed from: c, reason: collision with root package name */
        private List f6400c;

        /* renamed from: d, reason: collision with root package name */
        private F.e.d.a.b.c f6401d;

        /* renamed from: e, reason: collision with root package name */
        private int f6402e;

        /* renamed from: f, reason: collision with root package name */
        private byte f6403f;

        b() {
        }

        @Override // Z2.F.e.d.a.b.c.AbstractC0119a
        public F.e.d.a.b.c a() {
            String str;
            List list;
            if (this.f6403f == 1 && (str = this.f6398a) != null && (list = this.f6400c) != null) {
                return new p(str, this.f6399b, list, this.f6401d, this.f6402e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6398a == null) {
                sb.append(" type");
            }
            if (this.f6400c == null) {
                sb.append(" frames");
            }
            if ((1 & this.f6403f) == 0) {
                sb.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.b.c.AbstractC0119a
        public F.e.d.a.b.c.AbstractC0119a b(F.e.d.a.b.c cVar) {
            this.f6401d = cVar;
            return this;
        }

        @Override // Z2.F.e.d.a.b.c.AbstractC0119a
        public F.e.d.a.b.c.AbstractC0119a c(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f6400c = list;
            return this;
        }

        @Override // Z2.F.e.d.a.b.c.AbstractC0119a
        public F.e.d.a.b.c.AbstractC0119a d(int i6) {
            this.f6402e = i6;
            this.f6403f = (byte) (this.f6403f | 1);
            return this;
        }

        @Override // Z2.F.e.d.a.b.c.AbstractC0119a
        public F.e.d.a.b.c.AbstractC0119a e(String str) {
            this.f6399b = str;
            return this;
        }

        @Override // Z2.F.e.d.a.b.c.AbstractC0119a
        public F.e.d.a.b.c.AbstractC0119a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f6398a = str;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.b.c
    public F.e.d.a.b.c b() {
        return this.f6396d;
    }

    @Override // Z2.F.e.d.a.b.c
    public List c() {
        return this.f6395c;
    }

    @Override // Z2.F.e.d.a.b.c
    public int d() {
        return this.f6397e;
    }

    @Override // Z2.F.e.d.a.b.c
    public String e() {
        return this.f6394b;
    }

    public boolean equals(Object obj) {
        String str;
        F.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.b.c) {
            F.e.d.a.b.c cVar2 = (F.e.d.a.b.c) obj;
            if (this.f6393a.equals(cVar2.f()) && ((str = this.f6394b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.f6395c.equals(cVar2.c()) && ((cVar = this.f6396d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f6397e == cVar2.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.e.d.a.b.c
    public String f() {
        return this.f6393a;
    }

    public int hashCode() {
        int iHashCode = (this.f6393a.hashCode() ^ 1000003) * 1000003;
        String str = this.f6394b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f6395c.hashCode()) * 1000003;
        F.e.d.a.b.c cVar = this.f6396d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f6397e;
    }

    public String toString() {
        return "Exception{type=" + this.f6393a + ", reason=" + this.f6394b + ", frames=" + this.f6395c + ", causedBy=" + this.f6396d + ", overflowCount=" + this.f6397e + "}";
    }

    private p(String str, String str2, List list, F.e.d.a.b.c cVar, int i6) {
        this.f6393a = str;
        this.f6394b = str2;
        this.f6395c = list;
        this.f6396d = cVar;
        this.f6397e = i6;
    }
}
