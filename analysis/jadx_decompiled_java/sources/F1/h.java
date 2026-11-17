package F1;

import F1.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class h extends r {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f1063a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends r.a {

        /* renamed from: a, reason: collision with root package name */
        private Integer f1064a;

        b() {
        }

        @Override // F1.r.a
        public r a() {
            return new h(this.f1064a);
        }

        @Override // F1.r.a
        public r.a b(Integer num) {
            this.f1064a = num;
            return this;
        }
    }

    @Override // F1.r
    public Integer b() {
        return this.f1063a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        Integer num = this.f1063a;
        Integer numB = ((r) obj).b();
        return num == null ? numB == null : num.equals(numB);
    }

    public int hashCode() {
        Integer num = this.f1063a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f1063a + "}";
    }

    private h(Integer num) {
        this.f1063a = num;
    }
}
