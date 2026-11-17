package W2;

import F3.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0413n implements F3.c {

    /* renamed from: a, reason: collision with root package name */
    private final H f5195a;

    /* renamed from: b, reason: collision with root package name */
    private final C0412m f5196b;

    public C0413n(H h6, c3.g gVar) {
        this.f5195a = h6;
        this.f5196b = new C0412m(gVar);
    }

    @Override // F3.c
    public boolean a() {
        return this.f5195a.d();
    }

    @Override // F3.c
    public c.a b() {
        return c.a.f1183m;
    }

    @Override // F3.c
    public void c(c.b bVar) {
        T2.g.f().b("App Quality Sessions session changed: " + bVar);
        this.f5196b.f(bVar.a());
    }

    public String d(String str) {
        return this.f5196b.c(str);
    }

    public void e(String str) {
        this.f5196b.g(str);
    }
}
