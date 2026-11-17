package F1;

import F1.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f extends p {

    /* renamed from: a, reason: collision with root package name */
    private final s f1055a;

    /* renamed from: b, reason: collision with root package name */
    private final p.b f1056b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends p.a {

        /* renamed from: a, reason: collision with root package name */
        private s f1057a;

        /* renamed from: b, reason: collision with root package name */
        private p.b f1058b;

        b() {
        }

        @Override // F1.p.a
        public p a() {
            return new f(this.f1057a, this.f1058b);
        }

        @Override // F1.p.a
        public p.a b(s sVar) {
            this.f1057a = sVar;
            return this;
        }

        @Override // F1.p.a
        public p.a c(p.b bVar) {
            this.f1058b = bVar;
            return this;
        }
    }

    @Override // F1.p
    public s b() {
        return this.f1055a;
    }

    @Override // F1.p
    public p.b c() {
        return this.f1056b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            s sVar = this.f1055a;
            if (sVar != null ? sVar.equals(pVar.b()) : pVar.b() == null) {
                p.b bVar = this.f1056b;
                if (bVar != null ? bVar.equals(pVar.c()) : pVar.c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        s sVar = this.f1055a;
        int iHashCode = ((sVar == null ? 0 : sVar.hashCode()) ^ 1000003) * 1000003;
        p.b bVar = this.f1056b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f1055a + ", productIdOrigin=" + this.f1056b + "}";
    }

    private f(s sVar, p.b bVar) {
        this.f1055a = sVar;
        this.f1056b = bVar;
    }
}
