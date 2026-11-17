package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class n extends F.e.d.a.b {

    /* renamed from: a, reason: collision with root package name */
    private final List f6374a;

    /* renamed from: b, reason: collision with root package name */
    private final F.e.d.a.b.c f6375b;

    /* renamed from: c, reason: collision with root package name */
    private final F.a f6376c;

    /* renamed from: d, reason: collision with root package name */
    private final F.e.d.a.b.AbstractC0120d f6377d;

    /* renamed from: e, reason: collision with root package name */
    private final List f6378e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.b.AbstractC0118b {

        /* renamed from: a, reason: collision with root package name */
        private List f6379a;

        /* renamed from: b, reason: collision with root package name */
        private F.e.d.a.b.c f6380b;

        /* renamed from: c, reason: collision with root package name */
        private F.a f6381c;

        /* renamed from: d, reason: collision with root package name */
        private F.e.d.a.b.AbstractC0120d f6382d;

        /* renamed from: e, reason: collision with root package name */
        private List f6383e;

        b() {
        }

        @Override // Z2.F.e.d.a.b.AbstractC0118b
        public F.e.d.a.b a() {
            List list;
            F.e.d.a.b.AbstractC0120d abstractC0120d = this.f6382d;
            if (abstractC0120d != null && (list = this.f6383e) != null) {
                return new n(this.f6379a, this.f6380b, this.f6381c, abstractC0120d, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6382d == null) {
                sb.append(" signal");
            }
            if (this.f6383e == null) {
                sb.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.b.AbstractC0118b
        public F.e.d.a.b.AbstractC0118b b(F.a aVar) {
            this.f6381c = aVar;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0118b
        public F.e.d.a.b.AbstractC0118b c(List list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f6383e = list;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0118b
        public F.e.d.a.b.AbstractC0118b d(F.e.d.a.b.c cVar) {
            this.f6380b = cVar;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0118b
        public F.e.d.a.b.AbstractC0118b e(F.e.d.a.b.AbstractC0120d abstractC0120d) {
            if (abstractC0120d == null) {
                throw new NullPointerException("Null signal");
            }
            this.f6382d = abstractC0120d;
            return this;
        }

        @Override // Z2.F.e.d.a.b.AbstractC0118b
        public F.e.d.a.b.AbstractC0118b f(List list) {
            this.f6379a = list;
            return this;
        }
    }

    @Override // Z2.F.e.d.a.b
    public F.a b() {
        return this.f6376c;
    }

    @Override // Z2.F.e.d.a.b
    public List c() {
        return this.f6378e;
    }

    @Override // Z2.F.e.d.a.b
    public F.e.d.a.b.c d() {
        return this.f6375b;
    }

    @Override // Z2.F.e.d.a.b
    public F.e.d.a.b.AbstractC0120d e() {
        return this.f6377d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a.b) {
            F.e.d.a.b bVar = (F.e.d.a.b) obj;
            List list = this.f6374a;
            if (list != null ? list.equals(bVar.f()) : bVar.f() == null) {
                F.e.d.a.b.c cVar = this.f6375b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    F.a aVar = this.f6376c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.f6377d.equals(bVar.e()) && this.f6378e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // Z2.F.e.d.a.b
    public List f() {
        return this.f6374a;
    }

    public int hashCode() {
        List list = this.f6374a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        F.e.d.a.b.c cVar = this.f6375b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        F.a aVar = this.f6376c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.f6377d.hashCode()) * 1000003) ^ this.f6378e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f6374a + ", exception=" + this.f6375b + ", appExitInfo=" + this.f6376c + ", signal=" + this.f6377d + ", binaries=" + this.f6378e + "}";
    }

    private n(List list, F.e.d.a.b.c cVar, F.a aVar, F.e.d.a.b.AbstractC0120d abstractC0120d, List list2) {
        this.f6374a = list;
        this.f6375b = cVar;
        this.f6376c = aVar;
        this.f6377d = abstractC0120d;
        this.f6378e = list2;
    }
}
