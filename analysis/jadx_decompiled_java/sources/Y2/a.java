package Y2;

import k3.C1626b;
import l3.InterfaceC1666a;
import l3.InterfaceC1667b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements InterfaceC1666a {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1666a f5570a = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Y2.a$a, reason: collision with other inner class name */
    private static final class C0108a implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final C0108a f5571a = new C0108a();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f5572b = C1626b.d("rolloutId");

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f5573c = C1626b.d("parameterKey");

        /* renamed from: d, reason: collision with root package name */
        private static final C1626b f5574d = C1626b.d("parameterValue");

        /* renamed from: e, reason: collision with root package name */
        private static final C1626b f5575e = C1626b.d("variantId");

        /* renamed from: f, reason: collision with root package name */
        private static final C1626b f5576f = C1626b.d("templateVersion");

        private C0108a() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, k3.d dVar) {
            dVar.f(f5572b, jVar.e());
            dVar.f(f5573c, jVar.c());
            dVar.f(f5574d, jVar.d());
            dVar.f(f5575e, jVar.g());
            dVar.b(f5576f, jVar.f());
        }
    }

    private a() {
    }

    @Override // l3.InterfaceC1666a
    public void a(InterfaceC1667b interfaceC1667b) {
        C0108a c0108a = C0108a.f5571a;
        interfaceC1667b.a(j.class, c0108a);
        interfaceC1667b.a(b.class, c0108a);
    }
}
