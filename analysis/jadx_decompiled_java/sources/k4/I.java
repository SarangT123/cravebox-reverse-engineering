package k4;

import m4.AbstractC1692D;
import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class I implements InterfaceC1630D {

    /* renamed from: a, reason: collision with root package name */
    private final C1694F f16085a;

    /* renamed from: b, reason: collision with root package name */
    private final C1637g f16086b;

    /* renamed from: c, reason: collision with root package name */
    private final C1627A f16087c;

    /* renamed from: d, reason: collision with root package name */
    private final C1632b f16088d;

    I(C1694F c1694f, C1637g c1637g, C1627A c1627a, C1632b c1632b) {
        this.f16085a = c1694f;
        this.f16086b = c1637g;
        this.f16087c = c1627a;
        this.f16088d = c1632b;
    }

    private static boolean b(n4.d[] dVarArr) {
        boolean zB = true;
        for (n4.d dVar : dVarArr) {
            zB &= dVar.b();
        }
        return !zB;
    }

    @Override // k4.InterfaceC1630D
    public C1629C a(n4.g gVar, n4.d... dVarArr) {
        boolean zB = b(dVarArr);
        boolean z6 = gVar.b() != 1;
        u4.p pVarA = AbstractC1692D.a();
        if (z6 && !zB) {
            f4.p.b("ScanSettings.callbackType != CALLBACK_TYPE_ALL_MATCHES but no (or only empty) filters are specified. Falling back to callbackType emulation.", new Object[0]);
            pVarA = this.f16087c.a(gVar.b());
            gVar = gVar.a(1);
        }
        return new C1629C(new j4.s(this.f16085a, this.f16086b, this.f16088d, gVar, new C1636f(new r[0]), dVarArr), pVarA);
    }
}
