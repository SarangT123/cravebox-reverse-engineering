package kotlin.jvm.internal;

import k5.InterfaceC1642b;
import k5.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o extends q implements k5.f {
    public o(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, i6);
    }

    @Override // k5.h
    public h.a a() {
        ((k5.f) getReflected()).a();
        return null;
    }

    @Override // kotlin.jvm.internal.AbstractC1649d
    protected InterfaceC1642b computeReflected() {
        return B.d(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object d(Object obj) {
        return get(obj);
    }
}
