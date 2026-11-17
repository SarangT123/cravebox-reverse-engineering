package kotlin.jvm.internal;

import k5.InterfaceC1642b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s extends w implements k5.g {
    public s(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, i6);
    }

    @Override // kotlin.jvm.internal.AbstractC1649d
    protected InterfaceC1642b computeReflected() {
        return B.e(this);
    }

    @Override // g5.InterfaceC1490a
    public Object invoke() {
        return get();
    }
}
