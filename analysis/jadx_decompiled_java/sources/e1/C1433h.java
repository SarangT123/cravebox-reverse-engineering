package e1;

import android.graphics.Bitmap;
import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1433h extends C1427b {
    protected C1433h(AbstractC1951a abstractC1951a, o oVar, int i6, int i7) {
        super(abstractC1951a, oVar, i6, i7);
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        AbstractC1855a.K("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    protected C1433h(Bitmap bitmap, u0.g gVar, o oVar, int i6, int i7) {
        super(bitmap, gVar, oVar, i6, i7);
    }
}
