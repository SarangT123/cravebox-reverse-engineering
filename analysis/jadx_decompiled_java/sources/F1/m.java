package F1;

import F1.w;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class m extends w {

    /* renamed from: a, reason: collision with root package name */
    private final w.c f1100a;

    /* renamed from: b, reason: collision with root package name */
    private final w.b f1101b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends w.a {

        /* renamed from: a, reason: collision with root package name */
        private w.c f1102a;

        /* renamed from: b, reason: collision with root package name */
        private w.b f1103b;

        b() {
        }

        @Override // F1.w.a
        public w a() {
            return new m(this.f1102a, this.f1103b);
        }

        @Override // F1.w.a
        public w.a b(w.b bVar) {
            this.f1103b = bVar;
            return this;
        }

        @Override // F1.w.a
        public w.a c(w.c cVar) {
            this.f1102a = cVar;
            return this;
        }
    }

    @Override // F1.w
    public w.b b() {
        return this.f1101b;
    }

    @Override // F1.w
    public w.c c() {
        return this.f1100a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            w.c cVar = this.f1100a;
            if (cVar != null ? cVar.equals(wVar.c()) : wVar.c() == null) {
                w.b bVar = this.f1101b;
                if (bVar != null ? bVar.equals(wVar.b()) : wVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        w.c cVar = this.f1100a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        w.b bVar = this.f1101b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f1100a + ", mobileSubtype=" + this.f1101b + "}";
    }

    private m(w.c cVar, w.b bVar) {
        this.f1100a = cVar;
        this.f1101b = bVar;
    }
}
