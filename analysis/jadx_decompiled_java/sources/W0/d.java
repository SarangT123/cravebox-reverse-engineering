package W0;

import android.graphics.Bitmap;
import u0.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements g {

    /* renamed from: a, reason: collision with root package name */
    private static d f5042a;

    private d() {
    }

    public static d a() {
        if (f5042a == null) {
            f5042a = new d();
        }
        return f5042a;
    }

    @Override // u0.g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap bitmap) {
        bitmap.recycle();
    }
}
