package D3;

import k3.C1626b;
import l3.InterfaceC1666a;
import l3.InterfaceC1667b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements InterfaceC1666a {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1666a f369a = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: D3.a$a, reason: collision with other inner class name */
    private static final class C0014a implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final C0014a f370a = new C0014a();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f371b = C1626b.d("rolloutId");

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f372c = C1626b.d("variantId");

        /* renamed from: d, reason: collision with root package name */
        private static final C1626b f373d = C1626b.d("parameterKey");

        /* renamed from: e, reason: collision with root package name */
        private static final C1626b f374e = C1626b.d("parameterValue");

        /* renamed from: f, reason: collision with root package name */
        private static final C1626b f375f = C1626b.d("templateVersion");

        private C0014a() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(d dVar, k3.d dVar2) {
            dVar2.f(f371b, dVar.d());
            dVar2.f(f372c, dVar.f());
            dVar2.f(f373d, dVar.b());
            dVar2.f(f374e, dVar.c());
            dVar2.b(f375f, dVar.e());
        }
    }

    private a() {
    }

    @Override // l3.InterfaceC1666a
    public void a(InterfaceC1667b interfaceC1667b) {
        C0014a c0014a = C0014a.f370a;
        interfaceC1667b.a(d.class, c0014a);
        interfaceC1667b.a(b.class, c0014a);
    }
}
