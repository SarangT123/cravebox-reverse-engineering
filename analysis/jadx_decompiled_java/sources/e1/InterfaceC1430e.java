package e1;

import android.graphics.Bitmap;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1430e extends InterfaceC1428c {
    static InterfaceC1430e A(Bitmap bitmap, u0.g gVar, o oVar, int i6) {
        return v(bitmap, gVar, oVar, i6, 0);
    }

    static InterfaceC1430e l(AbstractC1951a abstractC1951a, o oVar, int i6, int i7) {
        return C1427b.h0() ? new C1427b(abstractC1951a, oVar, i6, i7) : new C1433h(abstractC1951a, oVar, i6, i7);
    }

    static InterfaceC1430e v(Bitmap bitmap, u0.g gVar, o oVar, int i6, int i7) {
        return C1427b.h0() ? new C1427b(bitmap, gVar, oVar, i6, i7) : new C1433h(bitmap, gVar, oVar, i6, i7);
    }

    int q();

    int v0();
}
