package o5;

import t5.AbstractC1946k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class C0 extends H {
    public abstract C0 A0();

    protected final String B0() {
        C0 c0A0;
        C0 c0C = Z.c();
        if (this == c0C) {
            return "Dispatchers.Main";
        }
        try {
            c0A0 = c0C.A0();
        } catch (UnsupportedOperationException unused) {
            c0A0 = null;
        }
        if (this == c0A0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // o5.H
    public H y0(int i6, String str) {
        AbstractC1946k.a(i6);
        return AbstractC1946k.b(this, str);
    }
}
