package kotlin.jvm.internal;

import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class n implements i, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final int f16174m;

    public n(int i6) {
        this.f16174m = i6;
    }

    @Override // kotlin.jvm.internal.i
    public int getArity() {
        return this.f16174m;
    }

    public String toString() {
        String strH = B.h(this);
        m.e(strH, "renderLambdaToString(...)");
        return strH;
    }
}
