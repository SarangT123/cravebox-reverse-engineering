package s5;

import S4.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q5.EnumC1853a;
import r5.InterfaceC1872c;
import r5.InterfaceC1873d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1916g extends AbstractC1915f {
    public /* synthetic */ C1916g(InterfaceC1872c interfaceC1872c, X4.i iVar, int i6, EnumC1853a enumC1853a, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1872c, (i7 & 2) != 0 ? X4.j.f5475m : iVar, (i7 & 4) != 0 ? -3 : i6, (i7 & 8) != 0 ? EnumC1853a.f17010m : enumC1853a);
    }

    @Override // s5.AbstractC1913d
    protected AbstractC1913d g(X4.i iVar, int i6, EnumC1853a enumC1853a) {
        return new C1916g(this.f17292p, iVar, i6, enumC1853a);
    }

    @Override // s5.AbstractC1915f
    protected Object n(InterfaceC1873d interfaceC1873d, X4.e eVar) {
        Object objC = this.f17292p.c(interfaceC1873d, eVar);
        return objC == Y4.b.e() ? objC : v.f4429a;
    }

    public C1916g(InterfaceC1872c interfaceC1872c, X4.i iVar, int i6, EnumC1853a enumC1853a) {
        super(interfaceC1872c, iVar, i6, enumC1853a);
    }
}
