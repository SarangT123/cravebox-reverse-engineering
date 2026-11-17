package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e0 extends c0 {
    e0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public d0 g(Object obj) {
        return ((AbstractC0603s) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(d0 d0Var) {
        return d0Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(d0 d0Var) {
        return d0Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public d0 k(d0 d0Var, d0 d0Var2) {
        return d0.c().equals(d0Var2) ? d0Var : d0.c().equals(d0Var) ? d0.j(d0Var, d0Var2) : d0Var.i(d0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public d0 n() {
        return d0.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, d0 d0Var) {
        p(obj, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, d0 d0Var) {
        ((AbstractC0603s) obj).unknownFields = d0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public d0 r(d0 d0Var) {
        d0Var.h();
        return d0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(d0 d0Var, i0 i0Var) {
        d0Var.p(i0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(d0 d0Var, i0 i0Var) {
        d0Var.r(i0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    void j(Object obj) {
        g(obj).h();
    }

    @Override // androidx.datastore.preferences.protobuf.c0
    boolean q(V v6) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(d0 d0Var, int i6, int i7) {
        d0Var.n(h0.c(i6, 5), Integer.valueOf(i7));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(d0 d0Var, int i6, long j6) {
        d0Var.n(h0.c(i6, 1), Long.valueOf(j6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(d0 d0Var, int i6, d0 d0Var2) {
        d0Var.n(h0.c(i6, 3), d0Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(d0 d0Var, int i6, AbstractC0591f abstractC0591f) {
        d0Var.n(h0.c(i6, 2), abstractC0591f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(d0 d0Var, int i6, long j6) {
        d0Var.n(h0.c(i6, 0), Long.valueOf(j6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.c0
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public d0 f(Object obj) {
        d0 d0VarG = g(obj);
        if (d0VarG != d0.c()) {
            return d0VarG;
        }
        d0 d0VarK = d0.k();
        p(obj, d0VarK);
        return d0VarK;
    }
}
