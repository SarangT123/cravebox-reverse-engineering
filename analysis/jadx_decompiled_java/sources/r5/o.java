package r5;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class o extends AbstractC1870a {

    /* renamed from: m, reason: collision with root package name */
    private final Function2 f17165m;

    public o(Function2 function2) {
        this.f17165m = function2;
    }

    @Override // r5.AbstractC1870a
    public Object d(InterfaceC1873d interfaceC1873d, X4.e eVar) {
        Object objInvoke = this.f17165m.invoke(interfaceC1873d, eVar);
        return objInvoke == Y4.b.e() ? objInvoke : S4.v.f4429a;
    }
}
