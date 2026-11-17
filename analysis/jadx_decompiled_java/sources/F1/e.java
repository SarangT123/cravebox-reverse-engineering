package F1;

import F1.o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e extends o {

    /* renamed from: a, reason: collision with root package name */
    private final o.b f1051a;

    /* renamed from: b, reason: collision with root package name */
    private final F1.a f1052b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends o.a {

        /* renamed from: a, reason: collision with root package name */
        private o.b f1053a;

        /* renamed from: b, reason: collision with root package name */
        private F1.a f1054b;

        b() {
        }

        @Override // F1.o.a
        public o a() {
            return new e(this.f1053a, this.f1054b);
        }

        @Override // F1.o.a
        public o.a b(F1.a aVar) {
            this.f1054b = aVar;
            return this;
        }

        @Override // F1.o.a
        public o.a c(o.b bVar) {
            this.f1053a = bVar;
            return this;
        }
    }

    @Override // F1.o
    public F1.a b() {
        return this.f1052b;
    }

    @Override // F1.o
    public o.b c() {
        return this.f1051a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.b bVar = this.f1051a;
            if (bVar != null ? bVar.equals(oVar.c()) : oVar.c() == null) {
                F1.a aVar = this.f1052b;
                if (aVar != null ? aVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        o.b bVar = this.f1051a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        F1.a aVar = this.f1052b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f1051a + ", androidClientInfo=" + this.f1052b + "}";
    }

    private e(o.b bVar, F1.a aVar) {
        this.f1051a = bVar;
        this.f1052b = aVar;
    }
}
