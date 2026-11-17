package W0;

import android.graphics.Bitmap;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {
    public AbstractC1951a a(int i6, int i7) {
        return b(i6, i7, Bitmap.Config.ARGB_8888);
    }

    public AbstractC1951a b(int i6, int i7, Bitmap.Config config) {
        return c(i6, i7, config, null);
    }

    public AbstractC1951a c(int i6, int i7, Bitmap.Config config, Object obj) {
        return d(i6, i7, config);
    }

    public abstract AbstractC1951a d(int i6, int i7, Bitmap.Config config);
}
