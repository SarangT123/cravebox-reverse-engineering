package k4;

import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class G implements InterfaceC1630D {

    /* renamed from: a, reason: collision with root package name */
    private final C1694F f16077a;

    /* renamed from: b, reason: collision with root package name */
    private final C1637g f16078b;

    /* renamed from: c, reason: collision with root package name */
    private final C1627A f16079c;

    /* renamed from: d, reason: collision with root package name */
    private final C1632b f16080d;

    G(C1694F c1694f, C1637g c1637g, C1627A c1627a, C1632b c1632b) {
        this.f16077a = c1694f;
        this.f16078b = c1637g;
        this.f16079c = c1627a;
        this.f16080d = c1632b;
    }

    @Override // k4.InterfaceC1630D
    public C1629C a(n4.g gVar, n4.d... dVarArr) {
        return new C1629C(new j4.s(this.f16077a, this.f16078b, this.f16080d, gVar, new C1636f(dVarArr), null), this.f16079c.a(gVar.b()));
    }
}
