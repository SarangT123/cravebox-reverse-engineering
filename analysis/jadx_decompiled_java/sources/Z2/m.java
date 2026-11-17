package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class m extends F.e.d.a {

    /* renamed from: a, reason: collision with root package name */
    private final F.e.d.a.b f6359a;

    /* renamed from: b, reason: collision with root package name */
    private final List f6360b;

    /* renamed from: c, reason: collision with root package name */
    private final List f6361c;

    /* renamed from: d, reason: collision with root package name */
    private final Boolean f6362d;

    /* renamed from: e, reason: collision with root package name */
    private final F.e.d.a.c f6363e;

    /* renamed from: f, reason: collision with root package name */
    private final List f6364f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6365g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.a.AbstractC0115a {

        /* renamed from: a, reason: collision with root package name */
        private F.e.d.a.b f6366a;

        /* renamed from: b, reason: collision with root package name */
        private List f6367b;

        /* renamed from: c, reason: collision with root package name */
        private List f6368c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f6369d;

        /* renamed from: e, reason: collision with root package name */
        private F.e.d.a.c f6370e;

        /* renamed from: f, reason: collision with root package name */
        private List f6371f;

        /* renamed from: g, reason: collision with root package name */
        private int f6372g;

        /* renamed from: h, reason: collision with root package name */
        private byte f6373h;

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a a() {
            F.e.d.a.b bVar;
            if (this.f6373h == 1 && (bVar = this.f6366a) != null) {
                return new m(bVar, this.f6367b, this.f6368c, this.f6369d, this.f6370e, this.f6371f, this.f6372g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6366a == null) {
                sb.append(" execution");
            }
            if ((1 & this.f6373h) == 0) {
                sb.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a b(List list) {
            this.f6371f = list;
            return this;
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a c(Boolean bool) {
            this.f6369d = bool;
            return this;
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a d(F.e.d.a.c cVar) {
            this.f6370e = cVar;
            return this;
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a e(List list) {
            this.f6367b = list;
            return this;
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a f(F.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.f6366a = bVar;
            return this;
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a g(List list) {
            this.f6368c = list;
            return this;
        }

        @Override // Z2.F.e.d.a.AbstractC0115a
        public F.e.d.a.AbstractC0115a h(int i6) {
            this.f6372g = i6;
            this.f6373h = (byte) (this.f6373h | 1);
            return this;
        }

        b() {
        }

        private b(F.e.d.a aVar) {
            this.f6366a = aVar.f();
            this.f6367b = aVar.e();
            this.f6368c = aVar.g();
            this.f6369d = aVar.c();
            this.f6370e = aVar.d();
            this.f6371f = aVar.b();
            this.f6372g = aVar.h();
            this.f6373h = (byte) 1;
        }
    }

    @Override // Z2.F.e.d.a
    public List b() {
        return this.f6364f;
    }

    @Override // Z2.F.e.d.a
    public Boolean c() {
        return this.f6362d;
    }

    @Override // Z2.F.e.d.a
    public F.e.d.a.c d() {
        return this.f6363e;
    }

    @Override // Z2.F.e.d.a
    public List e() {
        return this.f6360b;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        F.e.d.a.c cVar;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.a) {
            F.e.d.a aVar = (F.e.d.a) obj;
            if (this.f6359a.equals(aVar.f()) && ((list = this.f6360b) != null ? list.equals(aVar.e()) : aVar.e() == null) && ((list2 = this.f6361c) != null ? list2.equals(aVar.g()) : aVar.g() == null) && ((bool = this.f6362d) != null ? bool.equals(aVar.c()) : aVar.c() == null) && ((cVar = this.f6363e) != null ? cVar.equals(aVar.d()) : aVar.d() == null) && ((list3 = this.f6364f) != null ? list3.equals(aVar.b()) : aVar.b() == null) && this.f6365g == aVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // Z2.F.e.d.a
    public F.e.d.a.b f() {
        return this.f6359a;
    }

    @Override // Z2.F.e.d.a
    public List g() {
        return this.f6361c;
    }

    @Override // Z2.F.e.d.a
    public int h() {
        return this.f6365g;
    }

    public int hashCode() {
        int iHashCode = (this.f6359a.hashCode() ^ 1000003) * 1000003;
        List list = this.f6360b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f6361c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f6362d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        F.e.d.a.c cVar = this.f6363e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        List list3 = this.f6364f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f6365g;
    }

    @Override // Z2.F.e.d.a
    public F.e.d.a.AbstractC0115a i() {
        return new b(this);
    }

    public String toString() {
        return "Application{execution=" + this.f6359a + ", customAttributes=" + this.f6360b + ", internalKeys=" + this.f6361c + ", background=" + this.f6362d + ", currentProcessDetails=" + this.f6363e + ", appProcessDetails=" + this.f6364f + ", uiOrientation=" + this.f6365g + "}";
    }

    private m(F.e.d.a.b bVar, List list, List list2, Boolean bool, F.e.d.a.c cVar, List list3, int i6) {
        this.f6359a = bVar;
        this.f6360b = list;
        this.f6361c = list2;
        this.f6362d = bool;
        this.f6363e = cVar;
        this.f6364f = list3;
        this.f6365g = i6;
    }
}
