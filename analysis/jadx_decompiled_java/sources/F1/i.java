package F1;

import F1.s;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i extends s {

    /* renamed from: a, reason: collision with root package name */
    private final r f1065a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends s.a {

        /* renamed from: a, reason: collision with root package name */
        private r f1066a;

        b() {
        }

        @Override // F1.s.a
        public s a() {
            return new i(this.f1066a);
        }

        @Override // F1.s.a
        public s.a b(r rVar) {
            this.f1066a = rVar;
            return this;
        }
    }

    @Override // F1.s
    public r b() {
        return this.f1065a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        r rVar = this.f1065a;
        r rVarB = ((s) obj).b();
        return rVar == null ? rVarB == null : rVar.equals(rVarB);
    }

    public int hashCode() {
        r rVar = this.f1065a;
        return (rVar == null ? 0 : rVar.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f1065a + "}";
    }

    private i(r rVar) {
        this.f1065a = rVar;
    }
}
