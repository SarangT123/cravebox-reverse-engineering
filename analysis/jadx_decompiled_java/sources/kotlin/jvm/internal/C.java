package kotlin.jvm.internal;

import k5.InterfaceC1643c;
import k5.InterfaceC1644d;
import k5.InterfaceC1645e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class C {
    public InterfaceC1643c b(Class cls) {
        return new f(cls);
    }

    public InterfaceC1644d c(Class cls, String str) {
        return new r(cls, str);
    }

    public String g(i iVar) {
        String string = iVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String h(n nVar) {
        return g(nVar);
    }

    public InterfaceC1645e a(j jVar) {
        return jVar;
    }

    public k5.f d(o oVar) {
        return oVar;
    }

    public k5.g e(s sVar) {
        return sVar;
    }

    public k5.i f(u uVar) {
        return uVar;
    }
}
