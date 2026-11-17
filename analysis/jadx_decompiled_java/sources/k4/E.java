package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class E implements InterfaceC1630D {

    /* renamed from: a, reason: collision with root package name */
    private final C1694F f16068a;

    /* renamed from: b, reason: collision with root package name */
    private final C1637g f16069b;

    /* renamed from: c, reason: collision with root package name */
    private final C1627A f16070c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements u4.p {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u4.p f16071a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ u4.p f16072b;

        a(u4.p pVar, u4.p pVar2) {
            this.f16071a = pVar;
            this.f16072b = pVar2;
        }

        @Override // u4.p
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4.l a(u4.l lVar) {
            return lVar.k(this.f16071a).k(this.f16072b);
        }
    }

    E(C1694F c1694f, C1637g c1637g, C1627A c1627a) {
        this.f16068a = c1694f;
        this.f16069b = c1637g;
        this.f16070c = c1627a;
    }

    @Override // k4.InterfaceC1630D
    public C1629C a(n4.g gVar, n4.d... dVarArr) {
        return new C1629C(new j4.r(this.f16068a, this.f16069b, new C1636f(dVarArr)), new a(this.f16070c.b(gVar.g()), this.f16070c.a(gVar.b())));
    }
}
