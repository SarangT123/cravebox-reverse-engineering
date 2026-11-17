package kotlin.jvm.internal;

import k5.InterfaceC1642b;
import k5.i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class u extends w implements k5.i {
    public u(Class cls, String str, String str2, int i6) {
        super(AbstractC1649d.NO_RECEIVER, cls, str, str2, i6);
    }

    @Override // k5.i
    public i.a a() {
        ((k5.i) getReflected()).a();
        return null;
    }

    @Override // kotlin.jvm.internal.AbstractC1649d
    protected InterfaceC1642b computeReflected() {
        return B.f(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return n(obj, obj2);
    }
}
