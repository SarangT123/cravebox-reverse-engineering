package h1;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r implements InterfaceC1512i {
    @Override // t0.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i6) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i6 / 2.0d), Bitmap.Config.RGB_565);
        kotlin.jvm.internal.m.e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // t0.f, u0.g
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap value) {
        kotlin.jvm.internal.m.f(value, "value");
        value.recycle();
    }
}
